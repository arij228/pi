package services;

import entities.Message;
import utils.MyDB;

import java.sql.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class MessageService implements ICRUD<Message> {

    private final Connection cnx;

    public MessageService() {
        this.cnx = MyDB.getInstance().getConnection();
    }

    @Override
    public Message create(Message m) {
        String sql = "INSERT INTO messages (session_id, sender, receiver, timestamp, content, type) VALUES (?, ?, ?, ?, ?, ?)";
        try (PreparedStatement ps = cnx.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setLong(1, m.getSessionId());
            ps.setString(2, m.getSender());
            ps.setString(3, m.getReceiver());
            ps.setTimestamp(4, Timestamp.valueOf(LocalDateTime.now()));
            ps.setString(5, m.getContent());
            ps.setString(6, m.getType());
            ps.executeUpdate();
            ResultSet keys = ps.getGeneratedKeys();
            if (keys.next()) m.setId(keys.getLong(1));
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
        return m;
    }

    @Override
    public Message update(Message m) {
        String sql = "UPDATE messages SET sender=?, receiver=?, content=?, type=? WHERE id=?";
        try (PreparedStatement ps = cnx.prepareStatement(sql)) {
            ps.setString(1, m.getSender());
            ps.setString(2, m.getReceiver());
            ps.setString(3, m.getContent());
            ps.setString(4, m.getType());
            ps.setLong(5, m.getId());
            ps.executeUpdate();
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
        return m;
    }

    @Override
    public boolean delete(Long id) {
        String sql = "DELETE FROM messages WHERE id=?";
        try (PreparedStatement ps = cnx.prepareStatement(sql)) {
            ps.setLong(1, id);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
        return false;
    }

    @Override
    public Message findById(Long id) {
        String sql = "SELECT * FROM messages WHERE id=?";
        try (PreparedStatement ps = cnx.prepareStatement(sql)) {
            ps.setLong(1, id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) return mapRow(rs);
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
        return null;
    }

    @Override
    public List<Message> findAll() {
        List<Message> list = new ArrayList<>();
        String sql = "SELECT * FROM messages";
        try (Statement st = cnx.createStatement(); ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) list.add(mapRow(rs));
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
        return list;
    }

    public List<Message> findBySessionId(Long sessionId) {
        List<Message> list = new ArrayList<>();
        String sql = "SELECT * FROM messages WHERE session_id=?";
        try (PreparedStatement ps = cnx.prepareStatement(sql)) {
            ps.setLong(1, sessionId);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) list.add(mapRow(rs));
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
        return list;
    }

    private Message mapRow(ResultSet rs) throws SQLException {
        Message m = new Message(
                rs.getLong("id"),
                rs.getLong("session_id"),
                rs.getString("sender"),
                rs.getString("receiver"),
                rs.getTimestamp("timestamp").toLocalDateTime(),
                rs.getString("content"),
                rs.getString("type")
        );
        return m;
    }
}