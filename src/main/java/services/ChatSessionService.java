package services;

import entities.ChatSession;
import utils.MyDB;

import java.sql.*;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class ChatSessionService implements ICRUD<ChatSession> {

    private final Connection cnx;
    private final MessageService messageService = new MessageService();

    public ChatSessionService() {
        this.cnx = MyDB.getInstance().getConnection();
    }

    private String listToString(List<String> list) {
        if (list == null || list.isEmpty()) return "";
        return String.join(",", list);
    }

    private List<String> stringToList(String str) {
        if (str == null || str.isBlank()) return new ArrayList<>();
        return new ArrayList<>(Arrays.asList(str.split(",")));
    }

    @Override
    public ChatSession create(ChatSession cs) {
        String sql = "INSERT INTO chatsession (members) VALUES (?)";
        try (PreparedStatement ps = cnx.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, listToString(cs.getMembers()));
            ps.executeUpdate();
            ResultSet keys = ps.getGeneratedKeys();
            if (keys.next()) cs.setId(keys.getLong(1));
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
        return cs;
    }

    @Override
    public ChatSession update(ChatSession cs) {
        String sql = "UPDATE chatsession SET members=? WHERE id=?";
        try (PreparedStatement ps = cnx.prepareStatement(sql)) {
            ps.setString(1, listToString(cs.getMembers()));
            ps.setLong(2, cs.getId());
            ps.executeUpdate();
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
        return cs;
    }

    @Override
    public boolean delete(Long id) {
        // messages deleted automatically via ON DELETE CASCADE
        String sql = "DELETE FROM chatsession WHERE id=?";
        try (PreparedStatement ps = cnx.prepareStatement(sql)) {
            ps.setLong(1, id);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
        return false;
    }

    @Override
    public ChatSession findById(Long id) {
        String sql = "SELECT * FROM chatsession WHERE id=?";
        try (PreparedStatement ps = cnx.prepareStatement(sql)) {
            ps.setLong(1, id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) return mapRow(rs);
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
        return null;
    }

    // Loads session AND its messages
    public ChatSession findByIdWithMessages(Long id) {
        ChatSession cs = findById(id);
        if (cs != null) {
            cs.setMessages(messageService.findBySessionId(id));
        }
        return cs;
    }

    @Override
    public List<ChatSession> findAll() {
        List<ChatSession> list = new ArrayList<>();
        String sql = "SELECT * FROM chatsession";
        try (Statement st = cnx.createStatement(); ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) list.add(mapRow(rs));
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
        return list;
    }

    private ChatSession mapRow(ResultSet rs) throws SQLException {
        return new ChatSession(
                rs.getLong("id"),
                stringToList(rs.getString("members")),
                new ArrayList<>()
        );
    }
}