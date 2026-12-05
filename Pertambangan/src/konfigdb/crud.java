
package konfigdb;

import java.sql.Connection;
import java.sql.Driver;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Timestamp;
import javax.swing.JOptionPane;

public class crud {

    public Connection koneksiDB;
    private String username = "root";
    private String password = "";
    private String jdbcurl = "jdbc:mysql://localhost:3306/pertambangan_2410010248";

    public String varid, varlistunit, varketerangan = null;
    public String varloading, vardumping, varlokasiloading, varlokasihauling, varwaktu = null;

    public boolean cekchecklist = false, cekhauling = false, cektrouble = false;

    public crud() {
        try {
            Driver mysqlDriver = new com.mysql.jdbc.Driver();
            DriverManager.deregisterDriver(mysqlDriver);
            this.koneksiDB = DriverManager.getConnection(jdbcurl, username, password);
            System.out.println("database terkoneksi");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Koneksi gagal: " + e.getMessage());
        }
    }

    // ================= CHECK LIST UNIT =================

    public void simpanChecklist(int id, String listunit) {
        this.cekchecklist = false;
        try {
            String sqlSimpan = "insert into check_list_unit (id, list_unit) value (?, ?)";
            String sqlcari = "select*from check_list_unit where id=?";

            PreparedStatement cari = koneksiDB.prepareStatement(sqlcari);
            cari.setInt(1, id);
            ResultSet data = cari.executeQuery();

            if (data.next()) {
                JOptionPane.showMessageDialog(null, "duplikat id");
                this.cekchecklist = true;
                this.varid = data.getString("id");
                this.varlistunit = data.getString("list_unit");
            } else {
                PreparedStatement ps = koneksiDB.prepareStatement(sqlSimpan);
                ps.setInt(1, id);
                ps.setString(2, listunit);
                ps.executeUpdate();

                JOptionPane.showMessageDialog(null, "data berhasil disimpan");
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }

    public void ubahChecklist(int id, String listUnit) {
        try {
            String sql = "UPDATE check_list_unit SET list_unit=? WHERE id=?";
            PreparedStatement ps = koneksiDB.prepareStatement(sql);
            ps.setString(1, listUnit);
            ps.setInt(2, id);
            ps.executeUpdate();

            JOptionPane.showMessageDialog(null, "Data berhasil diubah");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }

    public void hapusChecklist(int id) {
        try {
            String sql = "DELETE FROM check_list_unit WHERE id=?";
            PreparedStatement ps = koneksiDB.prepareStatement(sql);
            ps.setInt(1, id);
            ps.executeUpdate();

            JOptionPane.showMessageDialog(null, "Data berhasil dihapus");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }

    public String cariChecklist(int id) {
        try {
            String sql = "SELECT list_unit FROM check_list_unit WHERE id=?";
            PreparedStatement ps = koneksiDB.prepareStatement(sql);
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return rs.getString("list_unit");
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
        return null;
    }

    // ================= HAULING =================

    // Format waktu: yyyy-MM-dd HH:mm:ss

    public void simpanHauling(int id, String loading, String dumping,
            String lokasiLoading, String lokasiHauling, String waktu) {

        this.cekhauling = false;
        try {
            Timestamp tgl = Timestamp.valueOf(waktu);

            String sqlSimpan = "insert into hauling (id, loading, dumping, lokasi_loading, lokasi_hauling, waktu)"
                    + "value (?, ?, ?, ?, ?, ?)";

            String sqlcari = "select*from hauling where id=?";

            PreparedStatement cari = koneksiDB.prepareStatement(sqlcari);
            cari.setInt(1, id);
            ResultSet data = cari.executeQuery();

            if (data.next()) {
                JOptionPane.showMessageDialog(null, "duplikat id");
                this.cekhauling = true;

                this.varid = data.getString("id");
                this.varloading = data.getString("loading");
                this.vardumping = data.getString("dumping");
                this.varlokasiloading = data.getString("lokasi_loading");
                this.varlokasihauling = data.getString("lokasi_hauling");
                this.varwaktu = data.getString("waktu").substring(0, 19);
            } else {
                PreparedStatement ps = koneksiDB.prepareStatement(sqlSimpan);
                ps.setInt(1, id);
                ps.setString(2, loading);
                ps.setString(3, dumping);
                ps.setString(4, lokasiLoading);
                ps.setString(5, lokasiHauling);
                ps.setTimestamp(6, tgl);
                ps.executeUpdate();

                JOptionPane.showMessageDialog(null, "data berhasil disimpan");
            }
        } catch (IllegalArgumentException e) {
            JOptionPane.showMessageDialog(null, "Format waktu harus yyyy-MM-dd HH:mm:ss");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }

    public void ubahHauling(int id, String loading, String dumping,
            String lokasiLoading, String lokasiHauling, String waktu) {

        try {
            String sql = "UPDATE hauling SET loading=?, dumping=?, lokasi_loading=?, "
                    + "lokasi_hauling=?, waktu=? WHERE id=?";

            PreparedStatement ps = koneksiDB.prepareStatement(sql);
            ps.setString(1, loading);
            ps.setString(2, dumping);
            ps.setString(3, lokasiLoading);
            ps.setString(4, lokasiHauling);
            ps.setTimestamp(5, Timestamp.valueOf(waktu));
            ps.setInt(6, id);
            ps.executeUpdate();

            JOptionPane.showMessageDialog(null, "Data berhasil diubah");
        } catch (IllegalArgumentException e) {
            JOptionPane.showMessageDialog(null, "Format waktu harus yyyy-MM-dd HH:mm:ss");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }

    public void hapusHauling(int id) {
        try {
            String sql = "DELETE FROM hauling WHERE id=?";
            PreparedStatement ps = koneksiDB.prepareStatement(sql);
            ps.setInt(1, id);
            ps.executeUpdate();

            JOptionPane.showMessageDialog(null, "Data berhasil dihapus");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }

    public String[] cariHauling(int id) {
        try {
            String sql = "SELECT * FROM hauling WHERE id=?";
            PreparedStatement ps = koneksiDB.prepareStatement(sql);
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return new String[]{
                    rs.getString("loading"),
                    rs.getString("dumping"),
                    rs.getString("lokasi_loading"),
                    rs.getString("lokasi_hauling"),
                    rs.getString("waktu")
                };
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
        return null;
    }

    // ================= TROUBLE UNIT =================

    public void simpanTrouble(int id, String keterangan) {
        this.cektrouble = false;
        try {
            String sqlSimpan = "insert into trouble_unit (id, keterangan_unit) value (?, ?)";
            String sqlcari = "select*from trouble_unit where id=?";

            PreparedStatement cari = koneksiDB.prepareStatement(sqlcari);
            cari.setInt(1, id);
            ResultSet data = cari.executeQuery();

            if (data.next()) {
                JOptionPane.showMessageDialog(null, "duplikat id");
                this.cektrouble = true;
                this.varid = data.getString("id");
                this.varketerangan = data.getString("keterangan_unit");
            } else {
                PreparedStatement ps = koneksiDB.prepareStatement(sqlSimpan);
                ps.setInt(1, id);
                ps.setString(2, keterangan);
                ps.executeUpdate();

                JOptionPane.showMessageDialog(null, "data berhasil disimpan");
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }

    public void ubahTrouble(int id, String keterangan) {
        try {
            String sql = "UPDATE trouble_unit SET keterangan_unit=? WHERE id=?";
            PreparedStatement ps = koneksiDB.prepareStatement(sql);
            ps.setString(1, keterangan);
            ps.setInt(2, id);
            ps.executeUpdate();

            JOptionPane.showMessageDialog(null, "Data berhasil diubah");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }

    public void hapusTrouble(int id) {
        try {
            String sql = "DELETE FROM trouble_unit WHERE id=?";
            PreparedStatement ps = koneksiDB.prepareStatement(sql);
            ps.setInt(1, id);
            ps.executeUpdate();

            JOptionPane.showMessageDialog(null, "Data berhasil dihapus");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }

    public String cariTrouble(int id) {
        try {
            String sql = "SELECT keterangan_unit FROM trouble_unit WHERE id=?";
            PreparedStatement ps = koneksiDB.prepareStatement(sql);
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return rs.getString("keterangan_unit");
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
        return null;
    }
}
