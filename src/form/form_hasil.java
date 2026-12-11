/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package form;

import config.koneksi;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import javax.swing.JOptionPane;
import javax.swing.Timer;
import java.util.HashSet;
import java.util.Map;
import javax.swing.JTabbedPane;
import javax.swing.table.DefaultTableModel;

/**
 *
 * @author user
 */
public class form_hasil extends javax.swing.JPanel {

    public form_hasil() {
        initComponents();
        loadIdPendaftaran();
        loadLayanan();
        
    jScrollPane1.getVerticalScrollBar().setUnitIncrement(25);    
     
    id_daftar.addActionListener(new ActionListener() {
    @Override
    public void actionPerformed(ActionEvent e) {
        resetTabHasil();
        tampilkanTabSesuaiLayanan();
        }
    });  
    
    id_daftar.addActionListener(new ActionListener() {
        @Override
    public void actionPerformed(ActionEvent e) {
        ambiliddaftar();
    }
});
    
    String[] kolom = {"Pemeriksaan", "Hasil Pemeriksaan", "Layanan"};
    DefaultTableModel model = new DefaultTableModel(null, kolom);
    tb_rincian.setModel(model);
    }
    private void ambiliddaftar() {
        try {
                Connection kon = koneksi.koneksiDb();
                String idDaftarDipilih = id_daftar.getSelectedItem().toString();

                String sql = "SELECT p.nama AS nama_pasien, d.nama AS nama_dokter " +
                             "FROM pendaftaran pd " +
                             "JOIN pasien p ON pd.No_rm = p.No_rm " +
                             "JOIN dokter d ON pd.id_Dokter = d.id_Dokter " +
                             "WHERE pd.id_pendaftaran = ?";

                PreparedStatement pst = kon.prepareStatement(sql);
                pst.setString(1, idDaftarDipilih);
                ResultSet rs = pst.executeQuery();

                if (rs.next()) {
                    nm_pasien.setText(rs.getString("nama_pasien"));
                    nm_dokter.setText(rs.getString("nama_dokter"));
                }

            } catch (SQLException e) {
                JOptionPane.showMessageDialog(null, "Gagal mengambil data: " + e.getMessage());
            }
    }
    
    public void loadIdPendaftaran() {
    try {
        Connection kon = koneksi.koneksiDb();
        String sql = "SELECT id_pendaftaran FROM pendaftaran WHERE status_hasil ='Belum'";
        PreparedStatement pst = kon.prepareStatement(sql);
        ResultSet rs = pst.executeQuery();

        id_daftar.removeAllItems(); // kosongkan dulu isinya
        while (rs.next()) {
            id_daftar.addItem(rs.getString("id_pendaftaran"));
        }
    } catch (Exception e) {
        JOptionPane.showMessageDialog(null, "Gagal load ID Pendaftaran: " + e.getMessage());
    }
}
    
HashMap<String, String> mapLayanan = new HashMap<>();
HashMap<String, Integer> mapHarga = new HashMap<>();

private void loadLayanan() {
    try {
        Connection kon = koneksi.koneksiDb();
        Statement st = kon.createStatement();
        ResultSet rs = st.executeQuery("SELECT id_layanan, nama_layanan, harga FROM layanan");

        Layanan.removeAllItems();
        mapLayanan.clear();
        mapHarga.clear();

        while (rs.next()) {
            String id = rs.getString("id_layanan");
            String nama = rs.getString("nama_layanan");
            int harga = rs.getInt("harga");

            // isi combo
            Layanan.addItem(nama);

            // isi hashmap
            mapLayanan.put(nama, id);
            mapHarga.put(nama, harga);
        }

    } catch (Exception e) {
        e.printStackTrace();
        JOptionPane.showMessageDialog(null, "Gagal load layanan: " + e.getMessage());
    }
}

    private void tampilkanTabSesuaiLayanan() {
    try {
        // Ambil ID Pendaftaran dari combobox
        String idPendaftaran = id_daftar.getSelectedItem().toString();
         Connection kon = koneksi.koneksiDb();
         
        // Query ambil jenis layanan
        String sql = "SELECT l.nama_layanan FROM pendaftaran_detail pd JOIN layanan l ON pd.id_layanan = l.id_layanan WHERE pd.id_pendaftaran = ?";
        PreparedStatement pst = kon.prepareStatement(sql);
        pst.setString(1, idPendaftaran);
        ResultSet rs = pst.executeQuery();

        // Simpan jenis layanan
        HashSet<String> jenisLayanan = new HashSet<>();
        while (rs.next()) {
            jenisLayanan.add(rs.getString("nama_layanan").toLowerCase());
        }

        // Tampilkan tab sesuai jenis layanan
        for (int i = TabHasil.getTabCount() - 1; i >= 0; i--) {
            String title = TabHasil.getTitleAt(i).toLowerCase();
            if (!jenisLayanan.contains(title)) {
                TabHasil.removeTabAt(i);
            }
        }

    } catch (Exception ex) {
        ex.printStackTrace();
        JOptionPane.showMessageDialog(null, "Gagal mengambil layanan: " + ex.getMessage());
    }
}
    private void resetTabHasil() {
    TabHasil.removeAll();
    TabHasil.addTab("URINE", URINE);
    TabHasil.addTab("HEMATOLOGI", HEMATOLOGI);
    TabHasil.addTab("SEROLOGI", SEROLOGI);
    TabHasil.addTab("KIMIA 1", KIMIA1);
    TabHasil.addTab("KIMIA 2", KIMIA2);
    TabHasil.addTab("TINJA", TINJA);
}
    

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        groupLemak = new javax.swing.ButtonGroup();
        groupEsbach = new javax.swing.ButtonGroup();
        groupBenceJones = new javax.swing.ButtonGroup();
        groupBendaKeton = new javax.swing.ButtonGroup();
        groupDarahSamar = new javax.swing.ButtonGroup();
        groupTesKehamilan = new javax.swing.ButtonGroup();
        groupSilinder = new javax.swing.ButtonGroup();
        groupLendir = new javax.swing.ButtonGroup();
        groupDarah = new javax.swing.ButtonGroup();
        groupNanah = new javax.swing.ButtonGroup();
        groupTPHA = new javax.swing.ButtonGroup();
        groupVDRL = new javax.swing.ButtonGroup();
        groupWR = new javax.swing.ButtonGroup();
        groupHBsAg = new javax.swing.ButtonGroup();
        groupCRP = new javax.swing.ButtonGroup();
        groupRAF = new javax.swing.ButtonGroup();
        groupEcoli = new javax.swing.ButtonGroup();
        groupEhistolytica = new javax.swing.ButtonGroup();
        groupTelor = new javax.swing.ButtonGroup();
        groupAnky = new javax.swing.ButtonGroup();
        groupTrichiuris = new javax.swing.ButtonGroup();
        groupLain = new javax.swing.ButtonGroup();
        groupAmylum = new javax.swing.ButtonGroup();
        groupSerat = new javax.swing.ButtonGroup();
        groupSeratotot = new javax.swing.ButtonGroup();
        groupDasar = new javax.swing.ButtonGroup();
        main_panel = new javax.swing.JPanel();
        jScrollPane3 = new javax.swing.JScrollPane();
        jPanel1 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        TabHasil = new javax.swing.JTabbedPane();
        URINE = new javax.swing.JPanel();
        jPanel10 = new javax.swing.JPanel();
        h1_urine = new javax.swing.JLabel();
        h2_pemeriksaan = new javax.swing.JLabel();
        h2_hasil = new javax.swing.JLabel();
        h2_permeriksaan2 = new javax.swing.JLabel();
        h2_hasil2 = new javax.swing.JLabel();
        jLabel330 = new javax.swing.JLabel();
        cmbWarna = new javax.swing.JComboBox<>();
        jLabel331 = new javax.swing.JLabel();
        cmbKejernihan = new javax.swing.JComboBox<>();
        jLabel332 = new javax.swing.JLabel();
        cmbBeratJenis = new javax.swing.JComboBox<>();
        jLabel333 = new javax.swing.JLabel();
        cmbReaksi = new javax.swing.JComboBox<>();
        jLabel334 = new javax.swing.JLabel();
        cmbProtein = new javax.swing.JComboBox<>();
        jLabel335 = new javax.swing.JLabel();
        pos_PE = new javax.swing.JRadioButton();
        neg_PE = new javax.swing.JRadioButton();
        jLabel336 = new javax.swing.JLabel();
        pos_PBJ = new javax.swing.JRadioButton();
        neg_PBJ = new javax.swing.JRadioButton();
        jLabel337 = new javax.swing.JLabel();
        cmbReduksi = new javax.swing.JComboBox<>();
        jLabel338 = new javax.swing.JLabel();
        jLabel348 = new javax.swing.JLabel();
        cmbSendimenEritrosit = new javax.swing.JComboBox<>();
        jLabel349 = new javax.swing.JLabel();
        cmbLekosit = new javax.swing.JComboBox<>();
        jLabel350 = new javax.swing.JLabel();
        neg_S = new javax.swing.JRadioButton();
        pos_S = new javax.swing.JRadioButton();
        jLabel351 = new javax.swing.JLabel();
        cmbEpitel = new javax.swing.JComboBox<>();
        jLabel352 = new javax.swing.JLabel();
        cmbKristal = new javax.swing.JComboBox<>();
        cmbKristal2 = new javax.swing.JComboBox<>();
        jLabel353 = new javax.swing.JLabel();
        cmbBakteri = new javax.swing.JComboBox<>();
        jLabel354 = new javax.swing.JLabel();
        cmbBilirubin = new javax.swing.JComboBox<>();
        jLabel355 = new javax.swing.JLabel();
        cmbUrobilinogen = new javax.swing.JComboBox<>();
        jLabel356 = new javax.swing.JLabel();
        cmbUrobilin = new javax.swing.JComboBox<>();
        jLabel357 = new javax.swing.JLabel();
        cmbNitrit = new javax.swing.JComboBox<>();
        jLabel4 = new javax.swing.JLabel();
        jLabel346 = new javax.swing.JLabel();
        ru6 = new javax.swing.JCheckBox();
        ru12 = new javax.swing.JCheckBox();
        ru18 = new javax.swing.JCheckBox();
        ru22 = new javax.swing.JCheckBox();
        jLabel339 = new javax.swing.JLabel();
        neg_BK = new javax.swing.JRadioButton();
        pos_BK = new javax.swing.JRadioButton();
        jLabel340 = new javax.swing.JLabel();
        neg_DS = new javax.swing.JRadioButton();
        pos_DS = new javax.swing.JRadioButton();
        jLabel341 = new javax.swing.JLabel();
        neg_TK = new javax.swing.JRadioButton();
        pos_TK = new javax.swing.JRadioButton();
        sv_urine = new javax.swing.JButton();
        cn_urine = new javax.swing.JButton();
        HEMATOLOGI = new javax.swing.JPanel();
        jPanel7 = new javax.swing.JPanel();
        h1_hematologi = new javax.swing.JLabel();
        h2_pemer_hem = new javax.swing.JLabel();
        h2_hasil_hem = new javax.swing.JLabel();
        h2_nilai_hem = new javax.swing.JLabel();
        h2_pemer_hem2 = new javax.swing.JLabel();
        h2_hasil_hem2 = new javax.swing.JLabel();
        h2_nilai_hem2 = new javax.swing.JLabel();
        jLabel183 = new javax.swing.JLabel();
        jLabel199 = new javax.swing.JLabel();
        jLabel184 = new javax.swing.JLabel();
        jLabel185 = new javax.swing.JLabel();
        jLabel186 = new javax.swing.JLabel();
        jLabel187 = new javax.swing.JLabel();
        jLabel188 = new javax.swing.JLabel();
        jLabel189 = new javax.swing.JLabel();
        jLabel190 = new javax.swing.JLabel();
        jLabel191 = new javax.swing.JLabel();
        jLabel192 = new javax.swing.JLabel();
        jLabel193 = new javax.swing.JLabel();
        jLabel194 = new javax.swing.JLabel();
        jLabel195 = new javax.swing.JLabel();
        jLabel196 = new javax.swing.JLabel();
        jLabel200 = new javax.swing.JLabel();
        jLabel201 = new javax.swing.JLabel();
        jLabel202 = new javax.swing.JLabel();
        jLabel203 = new javax.swing.JLabel();
        jLabel204 = new javax.swing.JLabel();
        jLabel205 = new javax.swing.JLabel();
        jLabel206 = new javax.swing.JLabel();
        jLabel207 = new javax.swing.JLabel();
        jLabel208 = new javax.swing.JLabel();
        jLabel209 = new javax.swing.JLabel();
        jLabel210 = new javax.swing.JLabel();
        jLabel211 = new javax.swing.JLabel();
        jLabel212 = new javax.swing.JLabel();
        jLabel214 = new javax.swing.JLabel();
        jLabel217 = new javax.swing.JLabel();
        jLabel218 = new javax.swing.JLabel();
        jLabel219 = new javax.swing.JLabel();
        jLabel220 = new javax.swing.JLabel();
        jLabel221 = new javax.swing.JLabel();
        jLabel222 = new javax.swing.JLabel();
        jLabel223 = new javax.swing.JLabel();
        jLabel224 = new javax.swing.JLabel();
        jLabel225 = new javax.swing.JLabel();
        jLabel226 = new javax.swing.JLabel();
        jLabel227 = new javax.swing.JLabel();
        jLabel228 = new javax.swing.JLabel();
        jLabel229 = new javax.swing.JLabel();
        jLabel230 = new javax.swing.JLabel();
        jLabel232 = new javax.swing.JLabel();
        jLabel234 = new javax.swing.JLabel();
        jLabel236 = new javax.swing.JLabel();
        jLabel238 = new javax.swing.JLabel();
        txtLED = new javax.swing.JTextField();
        txtHemoglobin = new javax.swing.JTextField();
        txtHematokrit = new javax.swing.JTextField();
        txtEritrosit = new javax.swing.JTextField();
        txtVER_MCH = new javax.swing.JTextField();
        txtHER_MCH = new javax.swing.JTextField();
        txtKHER_MCHC = new javax.swing.JTextField();
        txtRetikulosit = new javax.swing.JTextField();
        txtLeukosit = new javax.swing.JTextField();
        txtBasofil = new javax.swing.JTextField();
        txtEosinofil = new javax.swing.JTextField();
        txtBatang = new javax.swing.JTextField();
        txtSegmen = new javax.swing.JTextField();
        txtLimfosit = new javax.swing.JTextField();
        txtMonosit = new javax.swing.JTextField();
        txtWestergren = new javax.swing.JTextField();
        txtTrombosit = new javax.swing.JTextField();
        txtMasaPendarahan = new javax.swing.JTextField();
        txtMasaPembekuan = new javax.swing.JTextField();
        txtPembendungan = new javax.swing.JTextField();
        txtRetraksi = new javax.swing.JTextField();
        txtResistensiOsmotik = new javax.swing.JTextField();
        txtSelLE = new javax.swing.JTextField();
        txtReaksiLE = new javax.swing.JTextField();
        txtMalaria = new javax.swing.JTextField();
        txtGolDarah = new javax.swing.JTextField();
        jLabel5 = new javax.swing.JLabel();
        sv_hematologi = new javax.swing.JButton();
        cn_hematologi = new javax.swing.JButton();
        SEROLOGI = new javax.swing.JPanel();
        jPanel9 = new javax.swing.JPanel();
        judul = new javax.swing.JLabel();
        judul1 = new javax.swing.JLabel();
        pemeriksaan1 = new javax.swing.JLabel();
        tpha = new javax.swing.JLabel();
        vdrl = new javax.swing.JLabel();
        wr = new javax.swing.JLabel();
        HBsAg = new javax.swing.JLabel();
        antihbs = new javax.swing.JLabel();
        HbeAg = new javax.swing.JLabel();
        antiHBe = new javax.swing.JLabel();
        antiHBc = new javax.swing.JLabel();
        antiHA = new javax.swing.JLabel();
        AFP = new javax.swing.JLabel();
        EA = new javax.swing.JLabel();
        IgG = new javax.swing.JLabel();
        IgA = new javax.swing.JLabel();
        IgM = new javax.swing.JLabel();
        IgE = new javax.swing.JLabel();
        hasil1 = new javax.swing.JLabel();
        rbtnTPHANeg = new javax.swing.JRadioButton();
        rbtnTPHAPos = new javax.swing.JRadioButton();
        rbtnVDRLNeg = new javax.swing.JRadioButton();
        rbtnVDRLPos = new javax.swing.JRadioButton();
        rbtnWRNeg = new javax.swing.JRadioButton();
        rbtnWRPos = new javax.swing.JRadioButton();
        rbtnHBsAgNeg = new javax.swing.JRadioButton();
        rbtnHBsAgPos = new javax.swing.JRadioButton();
        cmbAntiHBs = new javax.swing.JComboBox<>();
        cmbHbeAg = new javax.swing.JComboBox<>();
        cmbAntiHBe = new javax.swing.JComboBox<>();
        cmbAntiHBc = new javax.swing.JComboBox<>();
        cmbAntiHA = new javax.swing.JComboBox<>();
        txtAFP = new javax.swing.JTextField();
        txtEA = new javax.swing.JTextField();
        txtIgG = new javax.swing.JTextField();
        txtIgA = new javax.swing.JTextField();
        txtIgM = new javax.swing.JTextField();
        txtIgE = new javax.swing.JTextField();
        ngAFP = new javax.swing.JLabel();
        ugEA = new javax.swing.JLabel();
        mgIgG = new javax.swing.JLabel();
        mgIgA = new javax.swing.JLabel();
        mgIgM = new javax.swing.JLabel();
        mgIgE = new javax.swing.JLabel();
        pemeriksaan2 = new javax.swing.JLabel();
        typhusH = new javax.swing.JLabel();
        paraAH = new javax.swing.JLabel();
        paraBH = new javax.swing.JLabel();
        paraCH = new javax.swing.JLabel();
        typhusO = new javax.swing.JLabel();
        paraAO = new javax.swing.JLabel();
        paraBO = new javax.swing.JLabel();
        asto = new javax.swing.JLabel();
        raf = new javax.swing.JLabel();
        crp = new javax.swing.JLabel();
        t4 = new javax.swing.JLabel();
        t3uptake = new javax.swing.JLabel();
        t3 = new javax.swing.JLabel();
        tsh = new javax.swing.JLabel();
        ft1 = new javax.swing.JLabel();
        cmbTyphusH = new javax.swing.JComboBox<>();
        cmbParatyphusAH = new javax.swing.JComboBox<>();
        cmbParatyphusBH = new javax.swing.JComboBox<>();
        cmbParatyphusCH = new javax.swing.JComboBox<>();
        cmbTyphusO = new javax.swing.JComboBox<>();
        cmbParatyphusAO = new javax.swing.JComboBox<>();
        txtASTO = new javax.swing.JTextField();
        rbtnCRPPos = new javax.swing.JRadioButton();
        rbtnCRPNeg = new javax.swing.JRadioButton();
        rbtnRAfNeg = new javax.swing.JRadioButton();
        rbtnRAfPos = new javax.swing.JRadioButton();
        txtT4 = new javax.swing.JTextField();
        txtT3Uptake = new javax.swing.JTextField();
        txtFTI = new javax.swing.JTextField();
        txtT3 = new javax.swing.JTextField();
        txtTSH = new javax.swing.JTextField();
        jLabelt4 = new javax.swing.JLabel();
        jLabelT3up = new javax.swing.JLabel();
        jLabelFT = new javax.swing.JLabel();
        jLabelT3 = new javax.swing.JLabel();
        jLabelTSH = new javax.swing.JLabel();
        hasil2 = new javax.swing.JLabel();
        sv_serologi = new javax.swing.JButton();
        cn_serologi = new javax.swing.JButton();
        cmbParatyphusBO = new javax.swing.JComboBox<>();
        jLabelASTO = new javax.swing.JLabel();
        KIMIA1 = new javax.swing.JPanel();
        jPanel2 = new javax.swing.JPanel();
        jLabel6 = new javax.swing.JLabel();
        jLabel59 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        jLabel22 = new javax.swing.JLabel();
        jLabel23 = new javax.swing.JLabel();
        jLabel39 = new javax.swing.JLabel();
        jLabel42 = new javax.swing.JLabel();
        jLabel43 = new javax.swing.JLabel();
        jLabel8 = new javax.swing.JLabel();
        jLabel9 = new javax.swing.JLabel();
        jLabel10 = new javax.swing.JLabel();
        jLabel11 = new javax.swing.JLabel();
        jLabel12 = new javax.swing.JLabel();
        jLabel13 = new javax.swing.JLabel();
        jLabel14 = new javax.swing.JLabel();
        jLabel15 = new javax.swing.JLabel();
        jLabel16 = new javax.swing.JLabel();
        jLabel17 = new javax.swing.JLabel();
        jLabel18 = new javax.swing.JLabel();
        jLabel19 = new javax.swing.JLabel();
        jLabel20 = new javax.swing.JLabel();
        jLabel21 = new javax.swing.JLabel();
        jLabel24 = new javax.swing.JLabel();
        jLabel25 = new javax.swing.JLabel();
        jLabel26 = new javax.swing.JLabel();
        jLabel27 = new javax.swing.JLabel();
        jLabel28 = new javax.swing.JLabel();
        jLabel29 = new javax.swing.JLabel();
        jLabel30 = new javax.swing.JLabel();
        jLabel31 = new javax.swing.JLabel();
        jLabel32 = new javax.swing.JLabel();
        jLabel33 = new javax.swing.JLabel();
        jLabel34 = new javax.swing.JLabel();
        jLabel35 = new javax.swing.JLabel();
        jLabel36 = new javax.swing.JLabel();
        jLabel37 = new javax.swing.JLabel();
        jLabel38 = new javax.swing.JLabel();
        jLabel40 = new javax.swing.JLabel();
        jLabel41 = new javax.swing.JLabel();
        jLabel48 = new javax.swing.JLabel();
        jLabel53 = new javax.swing.JLabel();
        jLabel54 = new javax.swing.JLabel();
        jLabel55 = new javax.swing.JLabel();
        jLabel56 = new javax.swing.JLabel();
        jLabel57 = new javax.swing.JLabel();
        jLabel58 = new javax.swing.JLabel();
        txtBilirubinTotal = new javax.swing.JTextField();
        txtBilirubinIndirek = new javax.swing.JTextField();
        txtBilirubinDirek = new javax.swing.JTextField();
        txtFosfataseAlkali = new javax.swing.JTextField();
        txtIndeksIkterus = new javax.swing.JTextField();
        txtFosfatAsamTotal = new javax.swing.JTextField();
        txtProteinTotal = new javax.swing.JTextField();
        txtAlbumin = new javax.swing.JTextField();
        txtGlobulin = new javax.swing.JTextField();
        txtAlfa1Globulin = new javax.swing.JTextField();
        txtAlfa2Globulin = new javax.swing.JTextField();
        txtGamaGlobulin = new javax.swing.JTextField();
        txtElektroAlbumin = new javax.swing.JTextField();
        txtBetaGlobulin = new javax.swing.JTextField();
        jLabel60 = new javax.swing.JLabel();
        jLabel61 = new javax.swing.JLabel();
        txtRetensiBSP = new javax.swing.JTextField();
        jLabel62 = new javax.swing.JLabel();
        jLabel63 = new javax.swing.JLabel();
        jLabel64 = new javax.swing.JLabel();
        txtTTT = new javax.swing.JTextField();
        jLabel44 = new javax.swing.JLabel();
        jLabel45 = new javax.swing.JLabel();
        txtKunkel = new javax.swing.JTextField();
        txtLipidaTotal = new javax.swing.JTextField();
        txtKolesterolTotal = new javax.swing.JTextField();
        txtBetaLipoprotein = new javax.swing.JTextField();
        txtUreum = new javax.swing.JTextField();
        txtKreatinin = new javax.swing.JTextField();
        txtAsamUrat = new javax.swing.JTextField();
        txtCa = new javax.swing.JTextField();
        txtP = new javax.swing.JTextField();
        txtNa = new javax.swing.JTextField();
        txtK = new javax.swing.JTextField();
        txtCl = new javax.swing.JTextField();
        jLabel65 = new javax.swing.JLabel();
        jLabel66 = new javax.swing.JLabel();
        txtHdl = new javax.swing.JTextField();
        txtLdl = new javax.swing.JTextField();
        jLabel67 = new javax.swing.JLabel();
        txtTrigliserida = new javax.swing.JTextField();
        jLabel46 = new javax.swing.JLabel();
        jLabel47 = new javax.swing.JLabel();
        jLabel49 = new javax.swing.JLabel();
        jLabel51 = new javax.swing.JLabel();
        jLabel52 = new javax.swing.JLabel();
        jLabel68 = new javax.swing.JLabel();
        jLabel69 = new javax.swing.JLabel();
        jLabel70 = new javax.swing.JLabel();
        jLabel71 = new javax.swing.JLabel();
        jLabel72 = new javax.swing.JLabel();
        jLabel73 = new javax.swing.JLabel();
        jLabel74 = new javax.swing.JLabel();
        jLabel75 = new javax.swing.JLabel();
        sv_kimia1 = new javax.swing.JButton();
        cn_kimia2 = new javax.swing.JButton();
        KIMIA2 = new javax.swing.JPanel();
        jPanel11 = new javax.swing.JPanel();
        jLabel358 = new javax.swing.JLabel();
        jLabel422 = new javax.swing.JLabel();
        jLabel359 = new javax.swing.JLabel();
        jLabel360 = new javax.swing.JLabel();
        jLabel362 = new javax.swing.JLabel();
        jLabel363 = new javax.swing.JLabel();
        jLabel364 = new javax.swing.JLabel();
        jLabel361 = new javax.swing.JLabel();
        jLabel365 = new javax.swing.JLabel();
        jLabel366 = new javax.swing.JLabel();
        jLabel367 = new javax.swing.JLabel();
        jLabel368 = new javax.swing.JLabel();
        jLabel369 = new javax.swing.JLabel();
        jLabel370 = new javax.swing.JLabel();
        jLabel371 = new javax.swing.JLabel();
        jLabel372 = new javax.swing.JLabel();
        jLabel373 = new javax.swing.JLabel();
        jLabel374 = new javax.swing.JLabel();
        jLabel375 = new javax.swing.JLabel();
        jLabel376 = new javax.swing.JLabel();
        jLabel377 = new javax.swing.JLabel();
        txtPuasa = new javax.swing.JTextField();
        txtPostprandial = new javax.swing.JTextField();
        txtKurvaPuasa = new javax.swing.JTextField();
        txtPk11 = new javax.swing.JTextField();
        txtPk16 = new javax.swing.JTextField();
        txtToleransi = new javax.swing.JTextField();
        txt1Jam = new javax.swing.JTextField();
        txt2Jam = new javax.swing.JTextField();
        txt3Jam = new javax.swing.JTextField();
        txt2Jam1_5 = new javax.swing.JTextField();
        cbReduksi_puasa = new javax.swing.JComboBox<>();
        cbBdKeton_puasa = new javax.swing.JComboBox<>();
        cbReduksi_post = new javax.swing.JComboBox<>();
        cbBdKeton_post = new javax.swing.JComboBox<>();
        cbReduksi_sewaktu = new javax.swing.JComboBox<>();
        cbBdKeton_sewaktu = new javax.swing.JComboBox<>();
        jLabel378 = new javax.swing.JLabel();
        jLabel379 = new javax.swing.JLabel();
        txtAST = new javax.swing.JTextField();
        jLabel380 = new javax.swing.JLabel();
        jLabel381 = new javax.swing.JLabel();
        txtALT = new javax.swing.JTextField();
        jLabel382 = new javax.swing.JLabel();
        jLabel383 = new javax.swing.JLabel();
        txtLDH = new javax.swing.JTextField();
        jLabel384 = new javax.swing.JLabel();
        jLabel385 = new javax.swing.JLabel();
        jLabel386 = new javax.swing.JLabel();
        txtAlfaHBDH = new javax.swing.JTextField();
        jLabel387 = new javax.swing.JLabel();
        txtHbA1c = new javax.swing.JTextField();
        jLabel388 = new javax.swing.JLabel();
        jLabel389 = new javax.swing.JLabel();
        txtCCT = new javax.swing.JTextField();
        jLabel390 = new javax.swing.JLabel();
        jLabel391 = new javax.swing.JLabel();
        txtKreatininDarah = new javax.swing.JTextField();
        jLabel392 = new javax.swing.JLabel();
        jLabel393 = new javax.swing.JLabel();
        jLabel394 = new javax.swing.JLabel();
        txtKreatininUrin = new javax.swing.JTextField();
        jLabel395 = new javax.swing.JLabel();
        txtVolumUrin = new javax.swing.JTextField();
        jLabel396 = new javax.swing.JLabel();
        jLabel397 = new javax.swing.JLabel();
        txtTinggiBadan = new javax.swing.JTextField();
        jLabel398 = new javax.swing.JLabel();
        txtUreaClearance = new javax.swing.JTextField();
        jLabel399 = new javax.swing.JLabel();
        jLabel400 = new javax.swing.JLabel();
        jLabel401 = new javax.swing.JLabel();
        txtUreumDarah = new javax.swing.JTextField();
        txtWaktuUrin = new javax.swing.JTextField();
        jLabel402 = new javax.swing.JLabel();
        jLabel403 = new javax.swing.JLabel();
        txtBeratBadan = new javax.swing.JTextField();
        jLabel404 = new javax.swing.JLabel();
        jLabel405 = new javax.swing.JLabel();
        jLabel406 = new javax.swing.JLabel();
        txtUreumUrin = new javax.swing.JTextField();
        jLabel409 = new javax.swing.JLabel();
        txtVolumUrin2 = new javax.swing.JTextField();
        jLabel410 = new javax.swing.JLabel();
        jLabel411 = new javax.swing.JLabel();
        txtTinggiBadan2 = new javax.swing.JTextField();
        txtWaktuUrin2 = new javax.swing.JTextField();
        jLabel412 = new javax.swing.JLabel();
        jLabel413 = new javax.swing.JLabel();
        txtBeratBadan2 = new javax.swing.JTextField();
        jLabel414 = new javax.swing.JLabel();
        jLabel415 = new javax.swing.JLabel();
        jLabel416 = new javax.swing.JLabel();
        jLabel417 = new javax.swing.JLabel();
        txtCK = new javax.swing.JTextField();
        jLabel418 = new javax.swing.JLabel();
        jLabel419 = new javax.swing.JLabel();
        txtGamaGT = new javax.swing.JTextField();
        jLabel420 = new javax.swing.JLabel();
        txtCHE = new javax.swing.JTextField();
        jLabel421 = new javax.swing.JLabel();
        sv_kimia2 = new javax.swing.JButton();
        cn_kimia3 = new javax.swing.JButton();
        jLabel407 = new javax.swing.JLabel();
        txtPostprandial1 = new javax.swing.JTextField();
        TINJA = new javax.swing.JPanel();
        jPanel8 = new javax.swing.JPanel();
        jLabel293 = new javax.swing.JLabel();
        jLabel318 = new javax.swing.JLabel();
        jLabel294 = new javax.swing.JLabel();
        jLabel295 = new javax.swing.JLabel();
        jLabel296 = new javax.swing.JLabel();
        jLabel297 = new javax.swing.JLabel();
        jLabel298 = new javax.swing.JLabel();
        jLabel299 = new javax.swing.JLabel();
        jLabel300 = new javax.swing.JLabel();
        TWarna = new javax.swing.JTextField();
        TKonsistensi = new javax.swing.JComboBox<>();
        TLendirN = new javax.swing.JRadioButton();
        TDarahN = new javax.swing.JRadioButton();
        TNanahN = new javax.swing.JRadioButton();
        TLendirP = new javax.swing.JRadioButton();
        TDarahP = new javax.swing.JRadioButton();
        TNanahP = new javax.swing.JRadioButton();
        jLabel301 = new javax.swing.JLabel();
        jLabel302 = new javax.swing.JLabel();
        jLabel303 = new javax.swing.JLabel();
        jLabel304 = new javax.swing.JLabel();
        jLabel305 = new javax.swing.JLabel();
        jLabel306 = new javax.swing.JLabel();
        jLabel307 = new javax.swing.JLabel();
        jLabel308 = new javax.swing.JLabel();
        jLabel309 = new javax.swing.JLabel();
        TLekosit = new javax.swing.JTextField();
        TEritrosit = new javax.swing.JTextField();
        TEcoliN = new javax.swing.JRadioButton();
        TEhistolyticaN = new javax.swing.JRadioButton();
        TTelurcacingN = new javax.swing.JRadioButton();
        TAnkylotomaN = new javax.swing.JRadioButton();
        TTrichiurisN = new javax.swing.JRadioButton();
        TLLN = new javax.swing.JRadioButton();
        TEcoliP = new javax.swing.JRadioButton();
        TEhistolyticaP = new javax.swing.JRadioButton();
        TTelurcacingP = new javax.swing.JRadioButton();
        TAnkylotomaP = new javax.swing.JRadioButton();
        TTrichiurisP = new javax.swing.JRadioButton();
        TLLP = new javax.swing.JRadioButton();
        jLabel310 = new javax.swing.JLabel();
        jLabel311 = new javax.swing.JLabel();
        jLabel312 = new javax.swing.JLabel();
        jLabel313 = new javax.swing.JLabel();
        jLabel314 = new javax.swing.JLabel();
        jLabel315 = new javax.swing.JLabel();
        jLabel316 = new javax.swing.JLabel();
        jLabel317 = new javax.swing.JLabel();
        TAmylumN = new javax.swing.JRadioButton();
        TLemakN = new javax.swing.JRadioButton();
        TSeratN = new javax.swing.JRadioButton();
        TSeratototN = new javax.swing.JRadioButton();
        TDarahsamarN = new javax.swing.JRadioButton();
        TAmylumP = new javax.swing.JRadioButton();
        TLemakP = new javax.swing.JRadioButton();
        TSeratP = new javax.swing.JRadioButton();
        TSeratototP = new javax.swing.JRadioButton();
        TDarahsamarP = new javax.swing.JRadioButton();
        sv_tinja = new javax.swing.JButton();
        cn_tinja = new javax.swing.JButton();
        id_daftar = new javax.swing.JComboBox<>();
        jLabel76 = new javax.swing.JLabel();
        nm_pasien = new javax.swing.JLabel();
        nm_dokter = new javax.swing.JLabel();
        jLabel81 = new javax.swing.JLabel();
        jLabel82 = new javax.swing.JLabel();
        jLabel83 = new javax.swing.JLabel();
        jScrollPane2 = new javax.swing.JScrollPane();
        tb_rincian = new javax.swing.JTable();
        sv_hasil = new javax.swing.JButton();
        cancel = new javax.swing.JButton();
        Layanan = new javax.swing.JComboBox<>();
        bt_tambahLayanan = new javax.swing.JButton();
        jLabel77 = new javax.swing.JLabel();

        setLayout(new java.awt.CardLayout());

        main_panel.setLayout(new java.awt.CardLayout());

        jPanel1.setBackground(new java.awt.Color(255, 255, 255));

        jLabel1.setBackground(new java.awt.Color(255, 255, 255));
        jLabel1.setFont(new java.awt.Font("Georgia", 1, 24)); // NOI18N
        jLabel1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel1.setText("INPUT HASIL PEMERIKSAAN");
        jLabel1.setBorder(javax.swing.BorderFactory.createMatteBorder(0, 0, 1, 0, new java.awt.Color(0, 0, 0)));

        jLabel2.setFont(new java.awt.Font("Georgia", 0, 18)); // NOI18N
        jLabel2.setText("Pendaftaran");

        jLabel3.setFont(new java.awt.Font("Georgia", 0, 18)); // NOI18N
        jLabel3.setText("Tambah Layanan");

        jScrollPane1.setAlignmentX(2.0F);
        jScrollPane1.setAlignmentY(2.0F);

        TabHasil.setBackground(new java.awt.Color(255, 255, 255));
        TabHasil.setFont(new java.awt.Font("Georgia", 0, 12)); // NOI18N

        URINE.setBackground(new java.awt.Color(255, 255, 255));

        jPanel10.setBackground(new java.awt.Color(255, 255, 255));

        h1_urine.setBackground(new java.awt.Color(255, 255, 255));
        h1_urine.setFont(new java.awt.Font("Georgia", 1, 24)); // NOI18N
        h1_urine.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        h1_urine.setText("PEMERIKSAAN URINE");

        h2_pemeriksaan.setBackground(new java.awt.Color(255, 255, 255));
        h2_pemeriksaan.setFont(new java.awt.Font("Georgia", 1, 14)); // NOI18N
        h2_pemeriksaan.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        h2_pemeriksaan.setText("PEMERIKSAAN");

        h2_hasil.setBackground(new java.awt.Color(255, 255, 255));
        h2_hasil.setFont(new java.awt.Font("Georgia", 1, 14)); // NOI18N
        h2_hasil.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        h2_hasil.setText("HASIL");

        h2_permeriksaan2.setBackground(new java.awt.Color(255, 255, 255));
        h2_permeriksaan2.setFont(new java.awt.Font("Georgia", 1, 14)); // NOI18N
        h2_permeriksaan2.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        h2_permeriksaan2.setText("PEMERIKSAAN");

        h2_hasil2.setBackground(new java.awt.Color(255, 255, 255));
        h2_hasil2.setFont(new java.awt.Font("Georgia", 1, 14)); // NOI18N
        h2_hasil2.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        h2_hasil2.setText("HASIL");

        jLabel330.setBackground(new java.awt.Color(255, 255, 255));
        jLabel330.setFont(new java.awt.Font("Georgia", 0, 12)); // NOI18N
        jLabel330.setText("<html>&nbsp;Warna</html>");
        jLabel330.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        jLabel330.setFocusable(false);
        jLabel330.setHorizontalTextPosition(javax.swing.SwingConstants.RIGHT);

        cmbWarna.setFont(new java.awt.Font("Georgia", 0, 12)); // NOI18N
        cmbWarna.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { " ", "Kuning Muda", "Kuning Tua" }));

        jLabel331.setBackground(new java.awt.Color(255, 255, 255));
        jLabel331.setFont(new java.awt.Font("Georgia", 0, 12)); // NOI18N
        jLabel331.setText("<html>&nbsp;Kejernihan</html>");
        jLabel331.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        jLabel331.setFocusable(false);
        jLabel331.setHorizontalTextPosition(javax.swing.SwingConstants.RIGHT);

        cmbKejernihan.setFont(new java.awt.Font("Georgia", 0, 12)); // NOI18N
        cmbKejernihan.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { " ", "Jernih", "Agak Keruh", "Keruh" }));

        jLabel332.setBackground(new java.awt.Color(255, 255, 255));
        jLabel332.setFont(new java.awt.Font("Georgia", 0, 12)); // NOI18N
        jLabel332.setText("<html>&nbsp;Berat Jenis</html>");
        jLabel332.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        jLabel332.setFocusable(false);
        jLabel332.setHorizontalTextPosition(javax.swing.SwingConstants.RIGHT);

        cmbBeratJenis.setFont(new java.awt.Font("Georgia", 0, 12)); // NOI18N
        cmbBeratJenis.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { " ", "1.005", "1.010", "1.015", "1.020", "1.025", "1.030" }));

        jLabel333.setBackground(new java.awt.Color(255, 255, 255));
        jLabel333.setFont(new java.awt.Font("Georgia", 0, 12)); // NOI18N
        jLabel333.setText("<html>&nbsp;Reaksi</html>");
        jLabel333.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        jLabel333.setFocusable(false);
        jLabel333.setHorizontalTextPosition(javax.swing.SwingConstants.RIGHT);

        cmbReaksi.setFont(new java.awt.Font("Georgia", 0, 12)); // NOI18N
        cmbReaksi.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { " ", "5.0", "5.5", "6.0", "6.5", "7.0", "7.5", "8.0" }));

        jLabel334.setBackground(new java.awt.Color(255, 255, 255));
        jLabel334.setFont(new java.awt.Font("Georgia", 0, 12)); // NOI18N
        jLabel334.setText("<html>&nbsp;Protein</html>");
        jLabel334.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        jLabel334.setFocusable(false);
        jLabel334.setHorizontalTextPosition(javax.swing.SwingConstants.RIGHT);

        cmbProtein.setFont(new java.awt.Font("Georgia", 0, 12)); // NOI18N
        cmbProtein.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { " ", "[-]/Negative", "[+]/Positif 1", "[++]/Positif 2", "[+++]/Positfi3", "[++++]/Positif 4" }));

        jLabel335.setBackground(new java.awt.Color(255, 255, 255));
        jLabel335.setFont(new java.awt.Font("Georgia", 0, 12)); // NOI18N
        jLabel335.setText("<html>&nbsp;Protein Esbach</html>");
        jLabel335.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        jLabel335.setFocusable(false);
        jLabel335.setHorizontalTextPosition(javax.swing.SwingConstants.RIGHT);

        pos_PE.setBackground(new java.awt.Color(255, 255, 255));
        groupEsbach.add(pos_PE);
        pos_PE.setFont(new java.awt.Font("Georgia", 0, 12)); // NOI18N
        pos_PE.setText("Positive");

        neg_PE.setBackground(new java.awt.Color(255, 255, 255));
        groupEsbach.add(neg_PE);
        neg_PE.setFont(new java.awt.Font("Georgia", 0, 12)); // NOI18N
        neg_PE.setText("Negative");

        jLabel336.setBackground(new java.awt.Color(255, 255, 255));
        jLabel336.setFont(new java.awt.Font("Georgia", 0, 12)); // NOI18N
        jLabel336.setText("<html>&nbsp;Protein Bence Jones</html>");
        jLabel336.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        jLabel336.setFocusable(false);
        jLabel336.setHorizontalTextPosition(javax.swing.SwingConstants.RIGHT);

        pos_PBJ.setBackground(new java.awt.Color(255, 255, 255));
        groupBenceJones.add(pos_PBJ);
        pos_PBJ.setFont(new java.awt.Font("Georgia", 0, 12)); // NOI18N
        pos_PBJ.setText("Positive");

        neg_PBJ.setBackground(new java.awt.Color(255, 255, 255));
        groupBenceJones.add(neg_PBJ);
        neg_PBJ.setFont(new java.awt.Font("Georgia", 0, 12)); // NOI18N
        neg_PBJ.setText("Negative");

        jLabel337.setBackground(new java.awt.Color(255, 255, 255));
        jLabel337.setFont(new java.awt.Font("Georgia", 0, 12)); // NOI18N
        jLabel337.setText("<html>&nbsp;Reduksi</html>");
        jLabel337.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        jLabel337.setFocusable(false);
        jLabel337.setHorizontalTextPosition(javax.swing.SwingConstants.RIGHT);

        cmbReduksi.setFont(new java.awt.Font("Georgia", 0, 12)); // NOI18N
        cmbReduksi.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { " ", "[-]/Negative", "[+]/Positif 1", "[++]/Positif 2", "[+++]/Positfi3", "[++++]/Positif 4" }));

        jLabel338.setBackground(new java.awt.Color(255, 255, 255));
        jLabel338.setFont(new java.awt.Font("Georgia", 0, 12)); // NOI18N
        jLabel338.setText("<html>&nbsp;Reduksi Urin 4 Porsi</html>");
        jLabel338.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        jLabel338.setFocusable(false);
        jLabel338.setHorizontalTextPosition(javax.swing.SwingConstants.RIGHT);

        jLabel348.setBackground(new java.awt.Color(255, 255, 255));
        jLabel348.setFont(new java.awt.Font("Georgia", 0, 12)); // NOI18N
        jLabel348.setText("<html>&nbsp;Sedimen Eritrosit</html>");
        jLabel348.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        jLabel348.setFocusable(false);
        jLabel348.setHorizontalTextPosition(javax.swing.SwingConstants.RIGHT);

        cmbSendimenEritrosit.setFont(new java.awt.Font("Georgia", 0, 12)); // NOI18N
        cmbSendimenEritrosit.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { " ", "1-2", "2-3", "3-4", "4-5", "5-6", "6-7", "7-8", "8-9", "9-10", "Banyak - Penuh" }));

        jLabel349.setBackground(new java.awt.Color(255, 255, 255));
        jLabel349.setFont(new java.awt.Font("Georgia", 0, 12)); // NOI18N
        jLabel349.setText("<html>&nbsp;Lekosi</html>");
        jLabel349.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        jLabel349.setFocusable(false);
        jLabel349.setHorizontalTextPosition(javax.swing.SwingConstants.RIGHT);

        cmbLekosit.setFont(new java.awt.Font("Georgia", 0, 12)); // NOI18N
        cmbLekosit.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { " ", "1-2", "2-3", "3-4", "4-5", "5-6", "6-7", "7-8", "8-9", "9-10", "Banyak - Penuh" }));

        jLabel350.setBackground(new java.awt.Color(255, 255, 255));
        jLabel350.setFont(new java.awt.Font("Georgia", 0, 12)); // NOI18N
        jLabel350.setText("<html>&nbsp;Silinder</html>");
        jLabel350.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        jLabel350.setFocusable(false);
        jLabel350.setHorizontalTextPosition(javax.swing.SwingConstants.RIGHT);

        neg_S.setBackground(new java.awt.Color(255, 255, 255));
        groupSilinder.add(neg_S);
        neg_S.setFont(new java.awt.Font("Georgia", 0, 12)); // NOI18N
        neg_S.setText("Negative");

        pos_S.setBackground(new java.awt.Color(255, 255, 255));
        groupSilinder.add(pos_S);
        pos_S.setFont(new java.awt.Font("Georgia", 0, 12)); // NOI18N
        pos_S.setText("Positive");

        jLabel351.setBackground(new java.awt.Color(255, 255, 255));
        jLabel351.setFont(new java.awt.Font("Georgia", 0, 12)); // NOI18N
        jLabel351.setText("<html>&nbsp;Epitel</html>");
        jLabel351.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        jLabel351.setFocusable(false);
        jLabel351.setHorizontalTextPosition(javax.swing.SwingConstants.RIGHT);

        cmbEpitel.setFont(new java.awt.Font("Georgia", 0, 12)); // NOI18N
        cmbEpitel.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { " ", "[-]/Negative", "[+]/Positif 1", "[++]/Positif 2", "[+++]/Positfi3", "[++++]/Positif 4" }));

        jLabel352.setBackground(new java.awt.Color(255, 255, 255));
        jLabel352.setFont(new java.awt.Font("Georgia", 0, 12)); // NOI18N
        jLabel352.setText("<html>&nbsp;Kristal</html>");
        jLabel352.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        jLabel352.setFocusable(false);
        jLabel352.setHorizontalTextPosition(javax.swing.SwingConstants.RIGHT);

        cmbKristal.setFont(new java.awt.Font("Georgia", 0, 12)); // NOI18N
        cmbKristal.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { " ", "Urat Amorf", "Asam Urat", "Ca. Oxalat", "Tripel Postat" }));

        cmbKristal2.setFont(new java.awt.Font("Georgia", 0, 12)); // NOI18N
        cmbKristal2.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { " ", "[-]/Negative", "[+]/Positif 1", "[++]/Positif 2", "[+++]/Positfi3", "[++++]/Positif 4" }));

        jLabel353.setBackground(new java.awt.Color(255, 255, 255));
        jLabel353.setFont(new java.awt.Font("Georgia", 0, 12)); // NOI18N
        jLabel353.setText("<html>&nbsp;Bakteri</html>");
        jLabel353.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        jLabel353.setFocusable(false);
        jLabel353.setHorizontalTextPosition(javax.swing.SwingConstants.RIGHT);

        cmbBakteri.setFont(new java.awt.Font("Georgia", 0, 12)); // NOI18N
        cmbBakteri.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { " ", "[-]/Negative", "[+]/Positif 1", "[++]/Positif 2", "[+++]/Positfi3", "[++++]/Positif 4" }));

        jLabel354.setBackground(new java.awt.Color(255, 255, 255));
        jLabel354.setFont(new java.awt.Font("Georgia", 0, 12)); // NOI18N
        jLabel354.setText("<html>&nbsp;Bilirubun</html>");
        jLabel354.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        jLabel354.setFocusable(false);
        jLabel354.setHorizontalTextPosition(javax.swing.SwingConstants.RIGHT);

        cmbBilirubin.setFont(new java.awt.Font("Georgia", 0, 12)); // NOI18N
        cmbBilirubin.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "", "[-]/Negative", "[+]/Positif 1", "[++]/Positif 2", "[+++]/Positfi3", "[++++]/Positif 4" }));

        jLabel355.setBackground(new java.awt.Color(255, 255, 255));
        jLabel355.setFont(new java.awt.Font("Georgia", 0, 12)); // NOI18N
        jLabel355.setText("<html>&nbsp;Urobilinogen</html>");
        jLabel355.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        jLabel355.setFocusable(false);
        jLabel355.setHorizontalTextPosition(javax.swing.SwingConstants.RIGHT);

        cmbUrobilinogen.setFont(new java.awt.Font("Georgia", 0, 12)); // NOI18N
        cmbUrobilinogen.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "", "[-]/Negative", "[+]/Positif 1", "[++]/Positif 2", "[+++]/Positfi3", "[++++]/Positif 4" }));

        jLabel356.setBackground(new java.awt.Color(255, 255, 255));
        jLabel356.setFont(new java.awt.Font("Georgia", 0, 12)); // NOI18N
        jLabel356.setText("<html>&nbsp;Urobilin</html>");
        jLabel356.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        jLabel356.setFocusable(false);
        jLabel356.setHorizontalTextPosition(javax.swing.SwingConstants.RIGHT);

        cmbUrobilin.setFont(new java.awt.Font("Georgia", 0, 12)); // NOI18N
        cmbUrobilin.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { " ", "[-]/Negative", "[+]/Positif 1", "[++]/Positif 2", "[+++]/Positfi3", "[++++]/Positif 4" }));

        jLabel357.setBackground(new java.awt.Color(255, 255, 255));
        jLabel357.setFont(new java.awt.Font("Georgia", 0, 12)); // NOI18N
        jLabel357.setText(" Nitrit");
        jLabel357.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        jLabel357.setFocusable(false);
        jLabel357.setHorizontalTextPosition(javax.swing.SwingConstants.RIGHT);

        cmbNitrit.setFont(new java.awt.Font("Georgia", 0, 12)); // NOI18N
        cmbNitrit.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { " ", "[-]/Negative", "[+]/Positif 1", "[++]/Positif 2", "[+++]/Positfi3", "[++++]/Positif 4" }));

        jLabel4.setText("jLabel4");
        jLabel4.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0), 2));

        jLabel346.setBackground(new java.awt.Color(255, 255, 255));
        jLabel346.setFont(new java.awt.Font("Georgia", 0, 12)); // NOI18N
        jLabel346.setText(" ");
        jLabel346.setFocusable(false);
        jLabel346.setHorizontalTextPosition(javax.swing.SwingConstants.RIGHT);

        ru6.setBackground(new java.awt.Color(255, 255, 255));
        ru6.setText("6.00");

        ru12.setBackground(new java.awt.Color(255, 255, 255));
        ru12.setText("12.00");

        ru18.setBackground(new java.awt.Color(255, 255, 255));
        ru18.setText("18.00");

        ru22.setBackground(new java.awt.Color(255, 255, 255));
        ru22.setText("22.00");

        jLabel339.setBackground(new java.awt.Color(255, 255, 255));
        jLabel339.setFont(new java.awt.Font("Georgia", 0, 12)); // NOI18N
        jLabel339.setText("<html>&nbsp;Benda Keton</html>");
        jLabel339.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        jLabel339.setFocusable(false);
        jLabel339.setHorizontalTextPosition(javax.swing.SwingConstants.RIGHT);

        neg_BK.setBackground(new java.awt.Color(255, 255, 255));
        groupBendaKeton.add(neg_BK);
        neg_BK.setFont(new java.awt.Font("Georgia", 0, 12)); // NOI18N
        neg_BK.setText("Negative");

        pos_BK.setBackground(new java.awt.Color(255, 255, 255));
        groupBendaKeton.add(pos_BK);
        pos_BK.setFont(new java.awt.Font("Georgia", 0, 12)); // NOI18N
        pos_BK.setText("Positive");

        jLabel340.setBackground(new java.awt.Color(255, 255, 255));
        jLabel340.setFont(new java.awt.Font("Georgia", 0, 12)); // NOI18N
        jLabel340.setText("<html>&nbsp;Darah Samar</html>");
        jLabel340.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        jLabel340.setFocusable(false);
        jLabel340.setHorizontalTextPosition(javax.swing.SwingConstants.RIGHT);

        neg_DS.setBackground(new java.awt.Color(255, 255, 255));
        groupDarahSamar.add(neg_DS);
        neg_DS.setFont(new java.awt.Font("Georgia", 0, 12)); // NOI18N
        neg_DS.setText("Negative");

        pos_DS.setBackground(new java.awt.Color(255, 255, 255));
        groupDarahSamar.add(pos_DS);
        pos_DS.setFont(new java.awt.Font("Georgia", 0, 12)); // NOI18N
        pos_DS.setText("Positive");

        jLabel341.setBackground(new java.awt.Color(255, 255, 255));
        jLabel341.setFont(new java.awt.Font("Georgia", 0, 12)); // NOI18N
        jLabel341.setText("<html>&nbsp;Test Kehamilan</html>");
        jLabel341.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        jLabel341.setFocusable(false);
        jLabel341.setHorizontalTextPosition(javax.swing.SwingConstants.RIGHT);

        neg_TK.setBackground(new java.awt.Color(255, 255, 255));
        groupTesKehamilan.add(neg_TK);
        neg_TK.setFont(new java.awt.Font("Georgia", 0, 12)); // NOI18N
        neg_TK.setText("Negative");

        pos_TK.setBackground(new java.awt.Color(255, 255, 255));
        groupTesKehamilan.add(pos_TK);
        pos_TK.setFont(new java.awt.Font("Georgia", 0, 12)); // NOI18N
        pos_TK.setText("Positive");

        sv_urine.setBackground(new java.awt.Color(0, 255, 0));
        sv_urine.setFont(new java.awt.Font("Georgia", 1, 14)); // NOI18N
        sv_urine.setText("SAVE");
        sv_urine.setBorder(javax.swing.BorderFactory.createEtchedBorder());
        sv_urine.setBorderPainted(false);
        sv_urine.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                sv_urineActionPerformed(evt);
            }
        });

        cn_urine.setBackground(new java.awt.Color(255, 102, 102));
        cn_urine.setFont(new java.awt.Font("Georgia", 1, 14)); // NOI18N
        cn_urine.setText("CANCEL");
        cn_urine.setBorder(javax.swing.BorderFactory.createEtchedBorder());
        cn_urine.setBorderPainted(false);
        cn_urine.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cn_urineActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel10Layout = new javax.swing.GroupLayout(jPanel10);
        jPanel10.setLayout(jPanel10Layout);
        jPanel10Layout.setHorizontalGroup(
            jPanel10Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jLabel4, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(h1_urine, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(jPanel10Layout.createSequentialGroup()
                .addContainerGap(157, Short.MAX_VALUE)
                .addGroup(jPanel10Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel10Layout.createSequentialGroup()
                        .addComponent(sv_urine, javax.swing.GroupLayout.PREFERRED_SIZE, 80, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(cn_urine, javax.swing.GroupLayout.PREFERRED_SIZE, 80, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addGroup(jPanel10Layout.createSequentialGroup()
                        .addGroup(jPanel10Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel10Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                .addComponent(jLabel331, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.PREFERRED_SIZE, 142, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(jLabel332, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.PREFERRED_SIZE, 142, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(jLabel333, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.PREFERRED_SIZE, 142, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(jLabel335, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.PREFERRED_SIZE, 142, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(jLabel334, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.PREFERRED_SIZE, 142, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(jLabel336, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.PREFERRED_SIZE, 142, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(jLabel337, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.PREFERRED_SIZE, 142, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(jLabel330, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.PREFERRED_SIZE, 142, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGroup(jPanel10Layout.createSequentialGroup()
                                    .addGroup(jPanel10Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                        .addComponent(jLabel339, javax.swing.GroupLayout.PREFERRED_SIZE, 142, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addComponent(jLabel338, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.PREFERRED_SIZE, 142, javax.swing.GroupLayout.PREFERRED_SIZE))
                                    .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                    .addComponent(jLabel346))
                                .addComponent(h2_pemeriksaan, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.PREFERRED_SIZE, 142, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addComponent(jLabel340, javax.swing.GroupLayout.PREFERRED_SIZE, 142, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel341, javax.swing.GroupLayout.PREFERRED_SIZE, 142, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(18, 18, 18)
                        .addGroup(jPanel10Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(h2_hasil, javax.swing.GroupLayout.PREFERRED_SIZE, 215, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(jPanel10Layout.createSequentialGroup()
                                .addComponent(neg_PBJ)
                                .addGap(18, 18, 18)
                                .addComponent(pos_PBJ))
                            .addGroup(jPanel10Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                .addComponent(cmbKejernihan, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(cmbBeratJenis, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(cmbProtein, 0, 215, Short.MAX_VALUE)
                                .addComponent(cmbWarna, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(cmbReaksi, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                            .addGroup(jPanel10Layout.createSequentialGroup()
                                .addComponent(neg_PE)
                                .addGap(18, 18, 18)
                                .addComponent(pos_PE))
                            .addComponent(cmbReduksi, javax.swing.GroupLayout.PREFERRED_SIZE, 215, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(jPanel10Layout.createSequentialGroup()
                                .addGroup(jPanel10Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addGroup(jPanel10Layout.createSequentialGroup()
                                        .addComponent(ru6)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                        .addComponent(ru12))
                                    .addComponent(neg_BK)
                                    .addComponent(neg_DS)
                                    .addComponent(neg_TK))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addGroup(jPanel10Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(pos_TK)
                                    .addComponent(pos_DS)
                                    .addComponent(pos_BK)
                                    .addGroup(jPanel10Layout.createSequentialGroup()
                                        .addComponent(ru18)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                        .addComponent(ru22, javax.swing.GroupLayout.PREFERRED_SIZE, 61, javax.swing.GroupLayout.PREFERRED_SIZE)))))
                        .addGap(18, 18, Short.MAX_VALUE)
                        .addGroup(jPanel10Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(h2_permeriksaan2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(jLabel348)
                            .addComponent(jLabel349)
                            .addComponent(jLabel350)
                            .addComponent(jLabel351)
                            .addComponent(jLabel352)
                            .addComponent(jLabel353)
                            .addComponent(jLabel354)
                            .addComponent(jLabel355)
                            .addComponent(jLabel356)
                            .addComponent(jLabel357, javax.swing.GroupLayout.PREFERRED_SIZE, 145, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(18, 18, 18)
                        .addGroup(jPanel10Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(h2_hasil2, javax.swing.GroupLayout.PREFERRED_SIZE, 214, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(cmbNitrit, javax.swing.GroupLayout.PREFERRED_SIZE, 214, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(cmbUrobilin, javax.swing.GroupLayout.PREFERRED_SIZE, 214, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(cmbUrobilinogen, javax.swing.GroupLayout.PREFERRED_SIZE, 214, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(cmbBilirubin, javax.swing.GroupLayout.PREFERRED_SIZE, 214, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(cmbBakteri, javax.swing.GroupLayout.PREFERRED_SIZE, 214, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(cmbLekosit, javax.swing.GroupLayout.PREFERRED_SIZE, 214, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(cmbSendimenEritrosit, javax.swing.GroupLayout.PREFERRED_SIZE, 214, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(jPanel10Layout.createSequentialGroup()
                                .addComponent(neg_S)
                                .addGap(18, 18, 18)
                                .addComponent(pos_S))
                            .addGroup(jPanel10Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                .addGroup(javax.swing.GroupLayout.Alignment.LEADING, jPanel10Layout.createSequentialGroup()
                                    .addComponent(cmbKristal, javax.swing.GroupLayout.PREFERRED_SIZE, 104, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                    .addComponent(cmbKristal2, javax.swing.GroupLayout.PREFERRED_SIZE, 104, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addComponent(cmbEpitel, javax.swing.GroupLayout.PREFERRED_SIZE, 214, javax.swing.GroupLayout.PREFERRED_SIZE)))
                        .addContainerGap(112, Short.MAX_VALUE))))
        );
        jPanel10Layout.setVerticalGroup(
            jPanel10Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel10Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(h1_urine)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel4, javax.swing.GroupLayout.PREFERRED_SIZE, 4, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel10Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel10Layout.createSequentialGroup()
                        .addGroup(jPanel10Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(h2_hasil, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(jPanel10Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                .addComponent(h2_permeriksaan2, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(h2_hasil2, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel10Layout.createSequentialGroup()
                        .addComponent(h2_pemeriksaan, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)))
                .addGroup(jPanel10Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel10Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(cmbWarna, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(jLabel348, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(cmbSendimenEritrosit, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(jLabel330, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel10Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel331, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(cmbKejernihan, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel349, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(cmbLekosit, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel10Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel332, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(cmbBeratJenis, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel350, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(neg_S, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(pos_S, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel10Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel333, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(cmbReaksi, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel10Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel334, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(cmbProtein, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel351, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(cmbEpitel, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel10Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel335, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(neg_PE, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(pos_PE, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel352, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(cmbKristal, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(cmbKristal2, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel10Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel336, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(neg_PBJ, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(pos_PBJ, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel353, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(cmbBakteri, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel10Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel337, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(cmbReduksi, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel10Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel338, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel354, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(cmbBilirubin, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(ru6, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(ru12, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(ru18, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(ru22, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel10Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel10Layout.createSequentialGroup()
                        .addGroup(jPanel10Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel10Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                .addComponent(jLabel355, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(cmbUrobilinogen, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(jPanel10Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                .addComponent(neg_BK, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(pos_BK, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(jPanel10Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel356, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(cmbUrobilin, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(jPanel10Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel357, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(cmbNitrit, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addComponent(jLabel346, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(jPanel10Layout.createSequentialGroup()
                        .addComponent(jLabel339, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(jPanel10Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel340, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(neg_DS, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(pos_DS, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(jPanel10Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel341, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(neg_TK, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(pos_TK, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE))))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel10Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(sv_urine, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(cn_urine, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap())
        );

        javax.swing.GroupLayout URINELayout = new javax.swing.GroupLayout(URINE);
        URINE.setLayout(URINELayout);
        URINELayout.setHorizontalGroup(
            URINELayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel10, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        URINELayout.setVerticalGroup(
            URINELayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(URINELayout.createSequentialGroup()
                .addComponent(jPanel10, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 151, Short.MAX_VALUE))
        );

        TabHasil.addTab("URINE", URINE);

        HEMATOLOGI.setBackground(new java.awt.Color(255, 255, 255));

        jPanel7.setBackground(java.awt.Color.white);
        jPanel7.setFont(new java.awt.Font("Times New Roman", 1, 24)); // NOI18N

        h1_hematologi.setBackground(new java.awt.Color(255, 255, 255));
        h1_hematologi.setFont(new java.awt.Font("Georgia", 1, 24)); // NOI18N
        h1_hematologi.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        h1_hematologi.setText("PEMERIKSAAN HEMATOLOGI");
        h1_hematologi.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));

        h2_pemer_hem.setBackground(new java.awt.Color(255, 255, 255));
        h2_pemer_hem.setFont(new java.awt.Font("Georgia", 1, 14)); // NOI18N
        h2_pemer_hem.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        h2_pemer_hem.setText(" PEMERIKSAAN");

        h2_hasil_hem.setBackground(new java.awt.Color(255, 255, 255));
        h2_hasil_hem.setFont(new java.awt.Font("Georgia", 1, 14)); // NOI18N
        h2_hasil_hem.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        h2_hasil_hem.setText("HASIL");

        h2_nilai_hem.setBackground(new java.awt.Color(255, 255, 255));
        h2_nilai_hem.setFont(new java.awt.Font("Georgia", 1, 14)); // NOI18N
        h2_nilai_hem.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        h2_nilai_hem.setText(" NILAI NORMAL");

        h2_pemer_hem2.setBackground(new java.awt.Color(255, 255, 255));
        h2_pemer_hem2.setFont(new java.awt.Font("Georgia", 1, 14)); // NOI18N
        h2_pemer_hem2.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        h2_pemer_hem2.setText(" PEMERIKSAAN");

        h2_hasil_hem2.setBackground(new java.awt.Color(255, 255, 255));
        h2_hasil_hem2.setFont(new java.awt.Font("Georgia", 1, 14)); // NOI18N
        h2_hasil_hem2.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        h2_hasil_hem2.setText("HASIL");

        h2_nilai_hem2.setBackground(new java.awt.Color(255, 255, 255));
        h2_nilai_hem2.setFont(new java.awt.Font("Georgia", 1, 14)); // NOI18N
        h2_nilai_hem2.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        h2_nilai_hem2.setText(" NILAI NORMAL");

        jLabel183.setBackground(new java.awt.Color(255, 255, 255));
        jLabel183.setFont(new java.awt.Font("Georgia", 0, 12)); // NOI18N
        jLabel183.setText("<html>&nbsp;&nbsp;Hemoglobin<br>&nbsp;&nbsp;(Foto Elektrik)</html>");
        jLabel183.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        jLabel199.setBackground(new java.awt.Color(255, 255, 255));
        jLabel199.setFont(new java.awt.Font("Georgia", 0, 12)); // NOI18N
        jLabel199.setText("<html>&nbsp;13-16 (Laki)<br>&nbsp;12-14 (Perem) g/dl</html>");
        jLabel199.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        jLabel184.setBackground(new java.awt.Color(255, 255, 255));
        jLabel184.setFont(new java.awt.Font("Georgia", 0, 12)); // NOI18N
        jLabel184.setText("  Hematokrit (PVC)");
        jLabel184.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        jLabel185.setBackground(new java.awt.Color(255, 255, 255));
        jLabel185.setFont(new java.awt.Font("Georgia", 0, 12)); // NOI18N
        jLabel185.setText("  Eritrosit");
        jLabel185.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        jLabel186.setBackground(new java.awt.Color(255, 255, 255));
        jLabel186.setFont(new java.awt.Font("Georgia", 0, 12)); // NOI18N
        jLabel186.setText("  VER (MCH)");
        jLabel186.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        jLabel187.setBackground(new java.awt.Color(255, 255, 255));
        jLabel187.setFont(new java.awt.Font("Georgia", 0, 12)); // NOI18N
        jLabel187.setText("  HER (MCH)");
        jLabel187.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        jLabel188.setBackground(new java.awt.Color(255, 255, 255));
        jLabel188.setFont(new java.awt.Font("Georgia", 0, 12)); // NOI18N
        jLabel188.setText("  KHER (MCHC)");
        jLabel188.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        jLabel189.setBackground(new java.awt.Color(255, 255, 255));
        jLabel189.setFont(new java.awt.Font("Georgia", 0, 12)); // NOI18N
        jLabel189.setText("  Retikulosit");
        jLabel189.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        jLabel190.setBackground(new java.awt.Color(255, 255, 255));
        jLabel190.setFont(new java.awt.Font("Georgia", 0, 12)); // NOI18N
        jLabel190.setText("  Lekosit");
        jLabel190.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        jLabel191.setBackground(new java.awt.Color(255, 255, 255));
        jLabel191.setFont(new java.awt.Font("Georgia", 0, 12)); // NOI18N
        jLabel191.setText("<html>&nbsp;Hitung Jenis : basofil</html>");
        jLabel191.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        jLabel192.setBackground(new java.awt.Color(255, 255, 255));
        jLabel192.setFont(new java.awt.Font("Georgia", 0, 12)); // NOI18N
        jLabel192.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        jLabel192.setText("<html>Eosinofil&nbsp;</html>");
        jLabel192.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        jLabel193.setBackground(new java.awt.Color(255, 255, 255));
        jLabel193.setFont(new java.awt.Font("Georgia", 0, 12)); // NOI18N
        jLabel193.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        jLabel193.setText("<html>&nbsp;Batang&nbsp;</html>");
        jLabel193.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        jLabel194.setBackground(new java.awt.Color(255, 255, 255));
        jLabel194.setFont(new java.awt.Font("Georgia", 0, 12)); // NOI18N
        jLabel194.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        jLabel194.setText("<html>&nbsp;Segmen&nbsp;</html>");
        jLabel194.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        jLabel195.setBackground(new java.awt.Color(255, 255, 255));
        jLabel195.setFont(new java.awt.Font("Georgia", 0, 12)); // NOI18N
        jLabel195.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        jLabel195.setText("<html>&nbsp;Limfosit&nbsp;</html>");
        jLabel195.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        jLabel196.setBackground(new java.awt.Color(255, 255, 255));
        jLabel196.setFont(new java.awt.Font("Georgia", 0, 12)); // NOI18N
        jLabel196.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        jLabel196.setText("<html>&nbsp;Monosit&nbsp;</html>");
        jLabel196.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        jLabel200.setBackground(new java.awt.Color(255, 255, 255));
        jLabel200.setFont(new java.awt.Font("Georgia", 0, 12)); // NOI18N
        jLabel200.setText("<html>&nbsp;40-48 (Laki)<br>&nbsp;37-43 (Perem) Vol%</html>");
        jLabel200.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        jLabel201.setBackground(new java.awt.Color(255, 255, 255));
        jLabel201.setFont(new java.awt.Font("Georgia", 0, 12)); // NOI18N
        jLabel201.setText("<html>&nbsp;4.5-5.5 (Laki)<br>&nbsp;4-5 (Perem) Juta/ul</html>");
        jLabel201.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        jLabel202.setBackground(new java.awt.Color(255, 255, 255));
        jLabel202.setFont(new java.awt.Font("Georgia", 0, 12)); // NOI18N
        jLabel202.setText("<html>&nbsp;82 - 92 u3</html>");
        jLabel202.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        jLabel203.setBackground(new java.awt.Color(255, 255, 255));
        jLabel203.setFont(new java.awt.Font("Georgia", 0, 12)); // NOI18N
        jLabel203.setText("<html>&nbsp;27 - 31 pg</html>");
        jLabel203.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        jLabel204.setBackground(new java.awt.Color(255, 255, 255));
        jLabel204.setFont(new java.awt.Font("Georgia", 0, 12)); // NOI18N
        jLabel204.setText("<html>&nbsp;27 - 31 pg</html>");
        jLabel204.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        jLabel205.setBackground(new java.awt.Color(255, 255, 255));
        jLabel205.setFont(new java.awt.Font("Georgia", 0, 12)); // NOI18N
        jLabel205.setText("<html>&nbsp;5-15/1000 eritrosit<br>&nbsp;25000-75000</html>");
        jLabel205.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        jLabel206.setBackground(new java.awt.Color(255, 255, 255));
        jLabel206.setFont(new java.awt.Font("Georgia", 0, 12)); // NOI18N
        jLabel206.setText("  ul50000-10000/ul");
        jLabel206.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        jLabel207.setBackground(new java.awt.Color(255, 255, 255));
        jLabel207.setFont(new java.awt.Font("Georgia", 0, 12)); // NOI18N
        jLabel207.setText("  0 - 1 %");
        jLabel207.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        jLabel208.setBackground(new java.awt.Color(255, 255, 255));
        jLabel208.setFont(new java.awt.Font("Georgia", 0, 12)); // NOI18N
        jLabel208.setText("  1 - 3 ");
        jLabel208.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        jLabel209.setBackground(new java.awt.Color(255, 255, 255));
        jLabel209.setFont(new java.awt.Font("Georgia", 0, 12)); // NOI18N
        jLabel209.setText("  2 - 6 ");
        jLabel209.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        jLabel210.setBackground(new java.awt.Color(255, 255, 255));
        jLabel210.setFont(new java.awt.Font("Georgia", 0, 12)); // NOI18N
        jLabel210.setText("  50 - 70 ");
        jLabel210.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        jLabel211.setBackground(new java.awt.Color(255, 255, 255));
        jLabel211.setFont(new java.awt.Font("Georgia", 0, 12)); // NOI18N
        jLabel211.setText("  20 - 40 ");
        jLabel211.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        jLabel212.setBackground(new java.awt.Color(255, 255, 255));
        jLabel212.setFont(new java.awt.Font("Georgia", 0, 12)); // NOI18N
        jLabel212.setText("  2 - 8");
        jLabel212.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        jLabel214.setBackground(new java.awt.Color(255, 255, 255));
        jLabel214.setFont(new java.awt.Font("Georgia", 0, 12)); // NOI18N
        jLabel214.setText("<html>&nbsp;Laju endap (LED)<br>&nbsp;Wintrobe</html>");
        jLabel214.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        jLabel217.setBackground(new java.awt.Color(255, 255, 255));
        jLabel217.setFont(new java.awt.Font("Georgia", 0, 12)); // NOI18N
        jLabel217.setText("<html>&nbsp;&lt;<10 mm/setelah (Laki)<br>&nbsp;&lt;<20 1 jam (Per)</html>");
        jLabel217.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        jLabel218.setBackground(new java.awt.Color(255, 255, 255));
        jLabel218.setFont(new java.awt.Font("Georgia", 0, 12)); // NOI18N
        jLabel218.setText("  Westergren");
        jLabel218.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        jLabel219.setBackground(new java.awt.Color(255, 255, 255));
        jLabel219.setFont(new java.awt.Font("Georgia", 0, 12)); // NOI18N
        jLabel219.setText("<html>&nbsp;&lt;<10 mm/setelah (Laki)<br>&nbsp;&lt;<15 1jam (Per)");
        jLabel219.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        jLabel220.setBackground(new java.awt.Color(255, 255, 255));
        jLabel220.setFont(new java.awt.Font("Georgia", 0, 12)); // NOI18N
        jLabel220.setText("  Trombosit");
        jLabel220.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        jLabel221.setBackground(new java.awt.Color(255, 255, 255));
        jLabel221.setFont(new java.awt.Font("Georgia", 0, 12)); // NOI18N
        jLabel221.setText("<html>&nbsp;300-800/100 lapangan<br>&nbsp;150000-350000/ul</html>");
        jLabel221.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        jLabel222.setBackground(new java.awt.Color(255, 255, 255));
        jLabel222.setFont(new java.awt.Font("Georgia", 0, 12)); // NOI18N
        jLabel222.setText("  Masa Pendarahan");
        jLabel222.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        jLabel223.setBackground(new java.awt.Color(255, 255, 255));
        jLabel223.setFont(new java.awt.Font("Georgia", 0, 12)); // NOI18N
        jLabel223.setText("  lvy 1-6 menit");
        jLabel223.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        jLabel224.setBackground(new java.awt.Color(255, 255, 255));
        jLabel224.setFont(new java.awt.Font("Georgia", 0, 12)); // NOI18N
        jLabel224.setText("  Masa Pembekuan");
        jLabel224.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        jLabel225.setBackground(new java.awt.Color(255, 255, 255));
        jLabel225.setFont(new java.awt.Font("Georgia", 0, 12)); // NOI18N
        jLabel225.setText("<html>&nbsp;Ice-While<br>&nbsp;10-15 menit</html>");
        jLabel225.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        jLabel226.setBackground(new java.awt.Color(255, 255, 255));
        jLabel226.setFont(new java.awt.Font("Georgia", 0, 12)); // NOI18N
        jLabel226.setText("<html>&nbsp;Percobaan<br>&nbsp;Pembendungan</html>");
        jLabel226.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        jLabel227.setBackground(new java.awt.Color(255, 255, 255));
        jLabel227.setFont(new java.awt.Font("Georgia", 0, 12)); // NOI18N
        jLabel227.setText("<html>&nbsp;Quick<br>&nbsp;11-14 detik</html>");
        jLabel227.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        jLabel228.setBackground(new java.awt.Color(255, 255, 255));
        jLabel228.setFont(new java.awt.Font("Georgia", 0, 12)); // NOI18N
        jLabel228.setText(" Retraksi bekuan");
        jLabel228.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        jLabel229.setBackground(new java.awt.Color(255, 255, 255));
        jLabel229.setFont(new java.awt.Font("Georgia", 0, 12)); // NOI18N
        jLabel229.setText("<html>&nbsp;Rumpel<br>&nbsp;<10 Poteciae</html>");
        jLabel229.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        jLabel230.setBackground(new java.awt.Color(255, 255, 255));
        jLabel230.setFont(new java.awt.Font("Georgia", 0, 12)); // NOI18N
        jLabel230.setText(" Resistensi osmotik");
        jLabel230.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        jLabel232.setBackground(new java.awt.Color(255, 255, 255));
        jLabel232.setFont(new java.awt.Font("Georgia", 0, 12)); // NOI18N
        jLabel232.setText(" Sel LE");
        jLabel232.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        jLabel234.setBackground(new java.awt.Color(255, 255, 255));
        jLabel234.setFont(new java.awt.Font("Georgia", 0, 12)); // NOI18N
        jLabel234.setText(" Reaksi LE");
        jLabel234.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        jLabel236.setBackground(new java.awt.Color(255, 255, 255));
        jLabel236.setFont(new java.awt.Font("Georgia", 0, 12)); // NOI18N
        jLabel236.setText(" Malaria");
        jLabel236.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        jLabel238.setBackground(new java.awt.Color(255, 255, 255));
        jLabel238.setFont(new java.awt.Font("Georgia", 0, 12)); // NOI18N
        jLabel238.setText(" Gol Darah");
        jLabel238.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        txtLED.setFont(new java.awt.Font("Georgia", 0, 12)); // NOI18N
        txtLED.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        txtHemoglobin.setFont(new java.awt.Font("Georgia", 0, 12)); // NOI18N
        txtHemoglobin.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        txtHematokrit.setFont(new java.awt.Font("Georgia", 0, 12)); // NOI18N
        txtHematokrit.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        txtEritrosit.setFont(new java.awt.Font("Georgia", 0, 12)); // NOI18N
        txtEritrosit.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        txtVER_MCH.setFont(new java.awt.Font("Georgia", 0, 12)); // NOI18N
        txtVER_MCH.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        txtHER_MCH.setFont(new java.awt.Font("Georgia", 0, 12)); // NOI18N
        txtHER_MCH.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        txtKHER_MCHC.setFont(new java.awt.Font("Georgia", 0, 12)); // NOI18N
        txtKHER_MCHC.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        txtRetikulosit.setFont(new java.awt.Font("Georgia", 0, 12)); // NOI18N
        txtRetikulosit.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        txtLeukosit.setFont(new java.awt.Font("Georgia", 0, 12)); // NOI18N
        txtLeukosit.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        txtBasofil.setFont(new java.awt.Font("Georgia", 0, 12)); // NOI18N
        txtBasofil.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        txtEosinofil.setFont(new java.awt.Font("Georgia", 0, 12)); // NOI18N
        txtEosinofil.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        txtBatang.setFont(new java.awt.Font("Georgia", 0, 12)); // NOI18N
        txtBatang.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        txtSegmen.setFont(new java.awt.Font("Georgia", 0, 12)); // NOI18N
        txtSegmen.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        txtLimfosit.setFont(new java.awt.Font("Georgia", 0, 12)); // NOI18N
        txtLimfosit.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        txtMonosit.setFont(new java.awt.Font("Georgia", 0, 12)); // NOI18N
        txtMonosit.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        txtWestergren.setFont(new java.awt.Font("Georgia", 0, 12)); // NOI18N
        txtWestergren.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        txtTrombosit.setFont(new java.awt.Font("Georgia", 0, 12)); // NOI18N
        txtTrombosit.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        txtMasaPendarahan.setFont(new java.awt.Font("Georgia", 0, 12)); // NOI18N
        txtMasaPendarahan.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        txtMasaPembekuan.setFont(new java.awt.Font("Georgia", 0, 12)); // NOI18N
        txtMasaPembekuan.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        txtPembendungan.setFont(new java.awt.Font("Georgia", 0, 12)); // NOI18N
        txtPembendungan.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        txtRetraksi.setFont(new java.awt.Font("Georgia", 0, 12)); // NOI18N
        txtRetraksi.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        txtResistensiOsmotik.setFont(new java.awt.Font("Georgia", 0, 12)); // NOI18N
        txtResistensiOsmotik.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        txtSelLE.setFont(new java.awt.Font("Georgia", 0, 12)); // NOI18N
        txtSelLE.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        txtReaksiLE.setFont(new java.awt.Font("Georgia", 0, 12)); // NOI18N
        txtReaksiLE.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        txtMalaria.setFont(new java.awt.Font("Georgia", 0, 12)); // NOI18N
        txtMalaria.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        txtGolDarah.setFont(new java.awt.Font("Georgia", 0, 12)); // NOI18N
        txtGolDarah.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        jLabel5.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0), 2));

        sv_hematologi.setBackground(new java.awt.Color(0, 255, 0));
        sv_hematologi.setFont(new java.awt.Font("Georgia", 1, 14)); // NOI18N
        sv_hematologi.setText("SAVE");
        sv_hematologi.setBorder(javax.swing.BorderFactory.createEtchedBorder());
        sv_hematologi.setBorderPainted(false);
        sv_hematologi.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                sv_hematologiActionPerformed(evt);
            }
        });

        cn_hematologi.setBackground(new java.awt.Color(255, 102, 102));
        cn_hematologi.setFont(new java.awt.Font("Georgia", 1, 14)); // NOI18N
        cn_hematologi.setText("CANCEL");
        cn_hematologi.setBorder(javax.swing.BorderFactory.createEtchedBorder());
        cn_hematologi.setBorderPainted(false);
        cn_hematologi.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cn_hematologiActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel7Layout = new javax.swing.GroupLayout(jPanel7);
        jPanel7.setLayout(jPanel7Layout);
        jPanel7Layout.setHorizontalGroup(
            jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jLabel5, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(h1_hematologi, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(jPanel7Layout.createSequentialGroup()
                .addContainerGap(110, Short.MAX_VALUE)
                .addGroup(jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel7Layout.createSequentialGroup()
                        .addComponent(sv_hematologi, javax.swing.GroupLayout.PREFERRED_SIZE, 97, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(cn_hematologi, javax.swing.GroupLayout.PREFERRED_SIZE, 108, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addGroup(jPanel7Layout.createSequentialGroup()
                        .addGroup(jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(jLabel188, javax.swing.GroupLayout.PREFERRED_SIZE, 130, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel189, javax.swing.GroupLayout.PREFERRED_SIZE, 130, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel190, javax.swing.GroupLayout.PREFERRED_SIZE, 130, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel191, javax.swing.GroupLayout.PREFERRED_SIZE, 130, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel192, javax.swing.GroupLayout.PREFERRED_SIZE, 130, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel193, javax.swing.GroupLayout.PREFERRED_SIZE, 130, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel194, javax.swing.GroupLayout.PREFERRED_SIZE, 130, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel195, javax.swing.GroupLayout.PREFERRED_SIZE, 130, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel196, javax.swing.GroupLayout.PREFERRED_SIZE, 130, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel183, javax.swing.GroupLayout.PREFERRED_SIZE, 130, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel184, javax.swing.GroupLayout.PREFERRED_SIZE, 130, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel185, javax.swing.GroupLayout.PREFERRED_SIZE, 130, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel186, javax.swing.GroupLayout.PREFERRED_SIZE, 130, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel187, javax.swing.GroupLayout.PREFERRED_SIZE, 130, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(h2_pemer_hem, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(txtHemoglobin, javax.swing.GroupLayout.PREFERRED_SIZE, 130, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(txtHER_MCH, javax.swing.GroupLayout.PREFERRED_SIZE, 130, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(txtVER_MCH, javax.swing.GroupLayout.PREFERRED_SIZE, 130, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(txtKHER_MCHC, javax.swing.GroupLayout.PREFERRED_SIZE, 130, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(txtRetikulosit, javax.swing.GroupLayout.PREFERRED_SIZE, 130, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(txtLeukosit, javax.swing.GroupLayout.PREFERRED_SIZE, 130, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(txtBasofil, javax.swing.GroupLayout.PREFERRED_SIZE, 130, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                .addComponent(txtEosinofil, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 130, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(txtBatang, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 130, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(txtSegmen, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 130, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(txtLimfosit, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 130, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(txtMonosit, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 130, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addComponent(txtEritrosit, javax.swing.GroupLayout.PREFERRED_SIZE, 130, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(txtHematokrit, javax.swing.GroupLayout.PREFERRED_SIZE, 130, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(h2_hasil_hem, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                .addComponent(jLabel209, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(jLabel208, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(jLabel207, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(jLabel206, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(jLabel199, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 130, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(jLabel201, javax.swing.GroupLayout.Alignment.TRAILING)
                                .addComponent(jLabel210, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(jLabel212, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(jLabel211, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(h2_nilai_hem, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                            .addComponent(jLabel204, javax.swing.GroupLayout.PREFERRED_SIZE, 130, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel203, javax.swing.GroupLayout.PREFERRED_SIZE, 130, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel202, javax.swing.GroupLayout.PREFERRED_SIZE, 130, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel205, javax.swing.GroupLayout.PREFERRED_SIZE, 130, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel200, javax.swing.GroupLayout.PREFERRED_SIZE, 130, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 57, Short.MAX_VALUE)
                        .addGroup(jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(jLabel230, javax.swing.GroupLayout.DEFAULT_SIZE, 130, Short.MAX_VALUE)
                            .addComponent(jLabel214, javax.swing.GroupLayout.DEFAULT_SIZE, 130, Short.MAX_VALUE)
                            .addComponent(jLabel218, javax.swing.GroupLayout.DEFAULT_SIZE, 130, Short.MAX_VALUE)
                            .addComponent(jLabel222, javax.swing.GroupLayout.DEFAULT_SIZE, 130, Short.MAX_VALUE)
                            .addComponent(jLabel224, javax.swing.GroupLayout.DEFAULT_SIZE, 130, Short.MAX_VALUE)
                            .addComponent(jLabel226, javax.swing.GroupLayout.DEFAULT_SIZE, 130, Short.MAX_VALUE)
                            .addComponent(jLabel228, javax.swing.GroupLayout.DEFAULT_SIZE, 130, Short.MAX_VALUE)
                            .addComponent(jLabel220, javax.swing.GroupLayout.DEFAULT_SIZE, 130, Short.MAX_VALUE)
                            .addComponent(jLabel232, javax.swing.GroupLayout.DEFAULT_SIZE, 130, Short.MAX_VALUE)
                            .addComponent(jLabel234, javax.swing.GroupLayout.DEFAULT_SIZE, 130, Short.MAX_VALUE)
                            .addComponent(jLabel236, javax.swing.GroupLayout.DEFAULT_SIZE, 130, Short.MAX_VALUE)
                            .addComponent(jLabel238, javax.swing.GroupLayout.DEFAULT_SIZE, 130, Short.MAX_VALUE)
                            .addComponent(h2_pemer_hem2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel7Layout.createSequentialGroup()
                                .addGroup(jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                    .addComponent(txtMalaria, javax.swing.GroupLayout.DEFAULT_SIZE, 130, Short.MAX_VALUE)
                                    .addComponent(txtReaksiLE, javax.swing.GroupLayout.DEFAULT_SIZE, 130, Short.MAX_VALUE)
                                    .addComponent(txtSelLE, javax.swing.GroupLayout.DEFAULT_SIZE, 130, Short.MAX_VALUE)
                                    .addComponent(txtResistensiOsmotik, javax.swing.GroupLayout.DEFAULT_SIZE, 130, Short.MAX_VALUE)
                                    .addComponent(txtPembendungan, javax.swing.GroupLayout.DEFAULT_SIZE, 130, Short.MAX_VALUE)
                                    .addComponent(txtMasaPembekuan, javax.swing.GroupLayout.DEFAULT_SIZE, 130, Short.MAX_VALUE)
                                    .addComponent(txtTrombosit, javax.swing.GroupLayout.DEFAULT_SIZE, 130, Short.MAX_VALUE)
                                    .addComponent(txtWestergren, javax.swing.GroupLayout.DEFAULT_SIZE, 130, Short.MAX_VALUE)
                                    .addComponent(txtLED, javax.swing.GroupLayout.DEFAULT_SIZE, 130, Short.MAX_VALUE)
                                    .addComponent(txtRetraksi, javax.swing.GroupLayout.DEFAULT_SIZE, 130, Short.MAX_VALUE)
                                    .addComponent(txtMasaPendarahan, javax.swing.GroupLayout.DEFAULT_SIZE, 130, Short.MAX_VALUE)
                                    .addComponent(h2_hasil_hem2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addGroup(jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                    .addComponent(h2_nilai_hem2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addComponent(jLabel221, javax.swing.GroupLayout.DEFAULT_SIZE, 150, Short.MAX_VALUE)
                                    .addComponent(jLabel219)
                                    .addComponent(jLabel217)
                                    .addComponent(jLabel223, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addComponent(jLabel225)
                                    .addComponent(jLabel227)
                                    .addComponent(jLabel229)))
                            .addComponent(txtGolDarah, javax.swing.GroupLayout.PREFERRED_SIZE, 130, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addContainerGap(58, Short.MAX_VALUE))))
        );
        jPanel7Layout.setVerticalGroup(
            jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel7Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(h1_hematologi, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel5, javax.swing.GroupLayout.PREFERRED_SIZE, 4, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel7Layout.createSequentialGroup()
                        .addGroup(jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(h2_hasil_hem, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                .addComponent(h2_pemer_hem, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(h2_pemer_hem2, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(h2_hasil_hem2, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(h2_nilai_hem2, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel7Layout.createSequentialGroup()
                                .addComponent(jLabel217, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(jLabel219, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(jLabel221, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(jLabel223, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(jPanel7Layout.createSequentialGroup()
                                .addGroup(jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jLabel183, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(txtHemoglobin, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addGroup(jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                    .addComponent(jLabel184, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(txtHematokrit, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addGroup(jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                    .addComponent(jLabel185, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(txtEritrosit, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addGroup(jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                    .addComponent(jLabel186, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(txtVER_MCH, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(jLabel202, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)))
                            .addGroup(jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                .addGroup(jPanel7Layout.createSequentialGroup()
                                    .addComponent(jLabel214, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                    .addGroup(jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                        .addComponent(jLabel218, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addComponent(txtWestergren, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE))
                                    .addGap(44, 44, 44))
                                .addGroup(jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                    .addComponent(jLabel220, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(txtTrombosit, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)))
                            .addComponent(txtLED, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(6, 6, 6)
                        .addGroup(jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel7Layout.createSequentialGroup()
                                .addGroup(jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addGroup(jPanel7Layout.createSequentialGroup()
                                        .addGroup(jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                            .addComponent(jLabel187, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                                            .addComponent(txtHER_MCH, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                                            .addComponent(jLabel203, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE))
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                        .addGroup(jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                            .addComponent(jLabel188, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                                            .addComponent(txtKHER_MCHC, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                                            .addComponent(jLabel204, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)))
                                    .addGroup(jPanel7Layout.createSequentialGroup()
                                        .addGroup(jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                            .addComponent(jLabel224, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                                            .addComponent(txtMasaPembekuan, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE))
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                        .addComponent(jLabel226, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addGroup(jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                    .addGroup(jPanel7Layout.createSequentialGroup()
                                        .addComponent(txtRetraksi)
                                        .addGap(6, 6, 6))
                                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel7Layout.createSequentialGroup()
                                        .addGroup(jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                            .addComponent(jLabel205, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                                            .addGroup(javax.swing.GroupLayout.Alignment.LEADING, jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                                .addComponent(jLabel189, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                .addComponent(txtRetikulosit, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE))
                                            .addComponent(jLabel228, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)))
                                .addGroup(jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addGroup(jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                        .addComponent(jLabel190, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addComponent(txtLeukosit, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addComponent(jLabel206, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE))
                                    .addGroup(jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                        .addComponent(jLabel230, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addComponent(txtResistensiOsmotik, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addGroup(jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addGroup(jPanel7Layout.createSequentialGroup()
                                        .addGroup(jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                            .addComponent(jLabel232, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                                            .addComponent(txtSelLE, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE))
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                        .addGroup(jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                            .addComponent(jLabel234, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                                            .addComponent(txtReaksiLE, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE))
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                        .addGroup(jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                            .addComponent(jLabel236, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                                            .addComponent(txtMalaria, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE))
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                        .addGroup(jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                            .addComponent(jLabel238, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                                            .addComponent(txtGolDarah, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)))
                                    .addGroup(jPanel7Layout.createSequentialGroup()
                                        .addGroup(jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                            .addComponent(jLabel191, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                                            .addComponent(txtBasofil, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                                            .addComponent(jLabel207, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE))
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                        .addGroup(jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                            .addGroup(jPanel7Layout.createSequentialGroup()
                                                .addGroup(jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                                    .addComponent(jLabel192, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                    .addComponent(jLabel208, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE))
                                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                                .addGroup(jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                                    .addComponent(jLabel193, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                    .addComponent(jLabel209, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE))
                                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                                .addComponent(jLabel210, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                                .addComponent(jLabel211, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                                .addComponent(jLabel212, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE))
                                            .addGroup(jPanel7Layout.createSequentialGroup()
                                                .addComponent(txtEosinofil, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                                .addComponent(txtBatang, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                                .addGroup(jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                                    .addComponent(txtSegmen, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                    .addComponent(jLabel194, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE))
                                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                                .addGroup(jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                                    .addComponent(txtLimfosit, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                    .addComponent(jLabel195, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE))
                                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                                .addGroup(jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                                    .addComponent(txtMonosit, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                    .addComponent(jLabel196, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)))))))
                            .addGroup(jPanel7Layout.createSequentialGroup()
                                .addComponent(jLabel225, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addGroup(jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                    .addComponent(txtPembendungan, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(jLabel227, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(jLabel229, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE))))
                    .addGroup(jPanel7Layout.createSequentialGroup()
                        .addComponent(h2_nilai_hem, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(jLabel199, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jLabel200, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jLabel201, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel222, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(txtMasaPendarahan, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE))))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(sv_hematologi, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(cn_hematologi, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        jLabel191.getAccessibleContext().setAccessibleName("<html> Hitung Jenis : <br> basofil</html>");

        javax.swing.GroupLayout HEMATOLOGILayout = new javax.swing.GroupLayout(HEMATOLOGI);
        HEMATOLOGI.setLayout(HEMATOLOGILayout);
        HEMATOLOGILayout.setHorizontalGroup(
            HEMATOLOGILayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel7, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        HEMATOLOGILayout.setVerticalGroup(
            HEMATOLOGILayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(HEMATOLOGILayout.createSequentialGroup()
                .addComponent(jPanel7, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 117, Short.MAX_VALUE))
        );

        TabHasil.addTab("HEMATOLOGI", HEMATOLOGI);

        SEROLOGI.setBackground(new java.awt.Color(255, 255, 255));

        jPanel9.setBackground(new java.awt.Color(255, 255, 255));
        jPanel9.setForeground(new java.awt.Color(204, 204, 255));
        jPanel9.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));

        judul.setBackground(new java.awt.Color(255, 255, 255));
        judul.setFont(new java.awt.Font("Georgia", 1, 24)); // NOI18N
        judul.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        judul.setText("PEMERIKSAAN SEROLOGI/IMUNOLOGI");

        judul1.setBackground(new java.awt.Color(255, 255, 255));
        judul1.setFont(new java.awt.Font("Georgia", 0, 14)); // NOI18N
        judul1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        judul1.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0), 2));

        pemeriksaan1.setBackground(new java.awt.Color(255, 255, 255));
        pemeriksaan1.setFont(new java.awt.Font("Georgia", 1, 14)); // NOI18N
        pemeriksaan1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        pemeriksaan1.setText("PEMERIKSAAN");
        pemeriksaan1.setAutoscrolls(true);

        tpha.setBackground(new java.awt.Color(255, 255, 255));
        tpha.setFont(new java.awt.Font("Georgia", 0, 12)); // NOI18N
        tpha.setText("  TPHA");
        tpha.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        vdrl.setBackground(new java.awt.Color(255, 255, 255));
        vdrl.setFont(new java.awt.Font("Georgia", 0, 12)); // NOI18N
        vdrl.setText("  VDRL");
        vdrl.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        wr.setBackground(new java.awt.Color(255, 255, 255));
        wr.setFont(new java.awt.Font("Georgia", 0, 12)); // NOI18N
        wr.setText("  WR");
        wr.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        HBsAg.setBackground(new java.awt.Color(255, 255, 255));
        HBsAg.setFont(new java.awt.Font("Georgia", 0, 12)); // NOI18N
        HBsAg.setText("  HBsAg");
        HBsAg.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        antihbs.setBackground(new java.awt.Color(255, 255, 255));
        antihbs.setFont(new java.awt.Font("Georgia", 0, 12)); // NOI18N
        antihbs.setText("  Anti - HBs");
        antihbs.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        HbeAg.setBackground(new java.awt.Color(255, 255, 255));
        HbeAg.setFont(new java.awt.Font("Georgia", 0, 12)); // NOI18N
        HbeAg.setText("  Hbe Ag");
        HbeAg.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        antiHBe.setBackground(new java.awt.Color(255, 255, 255));
        antiHBe.setFont(new java.awt.Font("Georgia", 0, 12)); // NOI18N
        antiHBe.setText("  Anti - HBe");
        antiHBe.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        antiHBc.setBackground(new java.awt.Color(255, 255, 255));
        antiHBc.setFont(new java.awt.Font("Georgia", 0, 12)); // NOI18N
        antiHBc.setText("  Anti - HBc");
        antiHBc.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        antiHA.setBackground(new java.awt.Color(255, 255, 255));
        antiHA.setFont(new java.awt.Font("Georgia", 0, 12)); // NOI18N
        antiHA.setText("  Anti - HA");
        antiHA.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        AFP.setBackground(new java.awt.Color(255, 255, 255));
        AFP.setFont(new java.awt.Font("Georgia", 0, 12)); // NOI18N
        AFP.setText("  AFP (alfa-fetoprotein)");
        AFP.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        EA.setBackground(new java.awt.Color(255, 255, 255));
        EA.setFont(new java.awt.Font("Georgia", 0, 12)); // NOI18N
        EA.setText("  EA (carcing-embryonic Ag)");
        EA.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        IgG.setBackground(new java.awt.Color(255, 255, 255));
        IgG.setFont(new java.awt.Font("Georgia", 0, 12)); // NOI18N
        IgG.setText("  Imunoglobulin :                  IgG");
        IgG.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        IgA.setBackground(new java.awt.Color(255, 255, 255));
        IgA.setFont(new java.awt.Font("Georgia", 0, 12)); // NOI18N
        IgA.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        IgA.setText("<html>IgA&nbsp;</html>");
        IgA.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        IgM.setBackground(new java.awt.Color(255, 255, 255));
        IgM.setFont(new java.awt.Font("Georgia", 0, 12)); // NOI18N
        IgM.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        IgM.setText("<html>IgM&nbsp;</html>");
        IgM.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        IgE.setBackground(new java.awt.Color(255, 255, 255));
        IgE.setFont(new java.awt.Font("Georgia", 0, 12)); // NOI18N
        IgE.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        IgE.setText("<html>IgE&nbsp;</html>");
        IgE.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        hasil1.setBackground(new java.awt.Color(255, 255, 255));
        hasil1.setFont(new java.awt.Font("Georgia", 1, 14)); // NOI18N
        hasil1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        hasil1.setText("HASIL");

        rbtnTPHANeg.setBackground(new java.awt.Color(255, 255, 255));
        groupTPHA.add(rbtnTPHANeg);
        rbtnTPHANeg.setFont(new java.awt.Font("Georgia", 0, 12)); // NOI18N
        rbtnTPHANeg.setText("Negative");

        rbtnTPHAPos.setBackground(new java.awt.Color(255, 255, 255));
        groupTPHA.add(rbtnTPHAPos);
        rbtnTPHAPos.setFont(new java.awt.Font("Georgia", 0, 12)); // NOI18N
        rbtnTPHAPos.setText("Positive");

        rbtnVDRLNeg.setBackground(new java.awt.Color(255, 255, 255));
        groupVDRL.add(rbtnVDRLNeg);
        rbtnVDRLNeg.setFont(new java.awt.Font("Georgia", 0, 12)); // NOI18N
        rbtnVDRLNeg.setText("Negative");

        rbtnVDRLPos.setBackground(new java.awt.Color(255, 255, 255));
        groupVDRL.add(rbtnVDRLPos);
        rbtnVDRLPos.setFont(new java.awt.Font("Georgia", 0, 12)); // NOI18N
        rbtnVDRLPos.setText("Positive");

        rbtnWRNeg.setBackground(new java.awt.Color(255, 255, 255));
        groupWR.add(rbtnWRNeg);
        rbtnWRNeg.setFont(new java.awt.Font("Georgia", 0, 12)); // NOI18N
        rbtnWRNeg.setText("Negative");

        rbtnWRPos.setBackground(new java.awt.Color(255, 255, 255));
        groupWR.add(rbtnWRPos);
        rbtnWRPos.setFont(new java.awt.Font("Georgia", 0, 12)); // NOI18N
        rbtnWRPos.setText("Positive");

        rbtnHBsAgNeg.setBackground(new java.awt.Color(255, 255, 255));
        groupHBsAg.add(rbtnHBsAgNeg);
        rbtnHBsAgNeg.setFont(new java.awt.Font("Georgia", 0, 12)); // NOI18N
        rbtnHBsAgNeg.setText("Negative");

        rbtnHBsAgPos.setBackground(new java.awt.Color(255, 255, 255));
        groupHBsAg.add(rbtnHBsAgPos);
        rbtnHBsAgPos.setFont(new java.awt.Font("Georgia", 0, 12)); // NOI18N
        rbtnHBsAgPos.setText("Positive");

        cmbAntiHBs.setFont(new java.awt.Font("Georgia", 0, 12)); // NOI18N
        cmbAntiHBs.setMaximumRowCount(40);
        cmbAntiHBs.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { " ", "[-]/Negative", "[+]1/1", "[+]1/2", "[+]1/3", "[+]1/4", "[+]1/5", "[+]1/6", "[+]1/7", "[+]1/8", "[+]1/9", "[+]1/10", "[+]1/11", "[+]1/12", "[+]1/13", "[+]1/14", "[+]1/15", "[+]1/16", "[+]1/100", "[+]1/200", "[+]1/300", "[+]1/400", "[+]1/500", "[+]1/600", "[+]1/700", "[+]1/800", "[+]1/1900", "[+]1/1000", "[+]1/1100", "[+]1/1200", "[+]1/1300", "[+]1/1400", "[+]1/1500", "[+]1/1600", "[+]1/1700", "[+]1/1800", "[+]1/1900", "[+]1/2000" }));
        cmbAntiHBs.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.LOWERED));

        cmbHbeAg.setFont(new java.awt.Font("Georgia", 0, 12)); // NOI18N
        cmbHbeAg.setMaximumRowCount(40);
        cmbHbeAg.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { " ", "[-]/Negative", "[+]1/1", "[+]1/2", "[+]1/3", "[+]1/4", "[+]1/5", "[+]1/6", "[+]1/7", "[+]1/8", "[+]1/9", "[+]1/10", "[+]1/11", "[+]1/12", "[+]1/13", "[+]1/14", "[+]1/15", "[+]1/16", "[+]1/100", "[+]1/200", "[+]1/300", "[+]1/400", "[+]1/500", "[+]1/600", "[+]1/700", "[+]1/800", "[+]1/1900", "[+]1/1000", "[+]1/1100", "[+]1/1200", "[+]1/1300", "[+]1/1400", "[+]1/1500", "[+]1/1600", "[+]1/1700", "[+]1/1800", "[+]1/1900", "[+]1/2000" }));
        cmbHbeAg.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.LOWERED));

        cmbAntiHBe.setFont(new java.awt.Font("Georgia", 0, 12)); // NOI18N
        cmbAntiHBe.setMaximumRowCount(40);
        cmbAntiHBe.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { " ", "[-]/Negative", "[+]1/1", "[+]1/2", "[+]1/3", "[+]1/4", "[+]1/5", "[+]1/6", "[+]1/7", "[+]1/8", "[+]1/9", "[+]1/10", "[+]1/11", "[+]1/12", "[+]1/13", "[+]1/14", "[+]1/15", "[+]1/16", "[+]1/100", "[+]1/200", "[+]1/300", "[+]1/400", "[+]1/500", "[+]1/600", "[+]1/700", "[+]1/800", "[+]1/1900", "[+]1/1000", "[+]1/1100", "[+]1/1200", "[+]1/1300", "[+]1/1400", "[+]1/1500", "[+]1/1600", "[+]1/1700", "[+]1/1800", "[+]1/1900", "[+]1/2000" }));
        cmbAntiHBe.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.LOWERED));

        cmbAntiHBc.setFont(new java.awt.Font("Georgia", 0, 12)); // NOI18N
        cmbAntiHBc.setMaximumRowCount(40);
        cmbAntiHBc.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { " ", "[-]/Negative", "[+]1/1", "[+]1/2", "[+]1/3", "[+]1/4", "[+]1/5", "[+]1/6", "[+]1/7", "[+]1/8", "[+]1/9", "[+]1/10", "[+]1/11", "[+]1/12", "[+]1/13", "[+]1/14", "[+]1/15", "[+]1/16", "[+]1/100", "[+]1/200", "[+]1/300", "[+]1/400", "[+]1/500", "[+]1/600", "[+]1/700", "[+]1/800", "[+]1/1900", "[+]1/1000", "[+]1/1100", "[+]1/1200", "[+]1/1300", "[+]1/1400", "[+]1/1500", "[+]1/1600", "[+]1/1700", "[+]1/1800", "[+]1/1900", "[+]1/2000" }));
        cmbAntiHBc.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.LOWERED));

        cmbAntiHA.setFont(new java.awt.Font("Georgia", 0, 12)); // NOI18N
        cmbAntiHA.setMaximumRowCount(40);
        cmbAntiHA.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { " ", "[-]/Negative", "[+]1/1", "[+]1/2", "[+]1/3", "[+]1/4", "[+]1/5", "[+]1/6", "[+]1/7", "[+]1/8", "[+]1/9", "[+]1/10", "[+]1/11", "[+]1/12", "[+]1/13", "[+]1/14", "[+]1/15", "[+]1/16", "[+]1/100", "[+]1/200", "[+]1/300", "[+]1/400", "[+]1/500", "[+]1/600", "[+]1/700", "[+]1/800", "[+]1/1900", "[+]1/1000", "[+]1/1100", "[+]1/1200", "[+]1/1300", "[+]1/1400", "[+]1/1500", "[+]1/1600", "[+]1/1700", "[+]1/1800", "[+]1/1900", "[+]1/2000" }));
        cmbAntiHA.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.LOWERED));

        txtAFP.setFont(new java.awt.Font("Georgia", 0, 12)); // NOI18N
        txtAFP.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        txtEA.setFont(new java.awt.Font("Georgia", 0, 12)); // NOI18N
        txtEA.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        txtIgG.setFont(new java.awt.Font("Georgia", 0, 12)); // NOI18N
        txtIgG.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        txtIgA.setFont(new java.awt.Font("Georgia", 0, 12)); // NOI18N
        txtIgA.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        txtIgM.setFont(new java.awt.Font("Georgia", 0, 12)); // NOI18N
        txtIgM.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        txtIgE.setFont(new java.awt.Font("Georgia", 0, 12)); // NOI18N
        txtIgE.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        ngAFP.setBackground(new java.awt.Color(255, 255, 255));
        ngAFP.setFont(new java.awt.Font("Georgia", 0, 12)); // NOI18N
        ngAFP.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        ngAFP.setText("N : < 15 ng/ml");
        ngAFP.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        ugEA.setBackground(new java.awt.Color(255, 255, 255));
        ugEA.setFont(new java.awt.Font("Georgia", 0, 12)); // NOI18N
        ugEA.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        ugEA.setText("< 7.5 ug/l");
        ugEA.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        mgIgG.setBackground(new java.awt.Color(255, 255, 255));
        mgIgG.setFont(new java.awt.Font("Georgia", 0, 12)); // NOI18N
        mgIgG.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        mgIgG.setText("N:800-1800 mg/dl");
        mgIgG.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        mgIgA.setBackground(new java.awt.Color(255, 255, 255));
        mgIgA.setFont(new java.awt.Font("Georgia", 0, 12)); // NOI18N
        mgIgA.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        mgIgA.setText("90-450 mg/dl ");
        mgIgA.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        mgIgM.setBackground(new java.awt.Color(255, 255, 255));
        mgIgM.setFont(new java.awt.Font("Georgia", 0, 12)); // NOI18N
        mgIgM.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        mgIgM.setText("80-280 md/dl ");
        mgIgM.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        mgIgE.setBackground(new java.awt.Color(255, 255, 255));
        mgIgE.setFont(new java.awt.Font("Georgia", 0, 12)); // NOI18N
        mgIgE.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        mgIgE.setText("<700 IU/ml ");
        mgIgE.setToolTipText("");
        mgIgE.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        pemeriksaan2.setBackground(new java.awt.Color(255, 255, 255));
        pemeriksaan2.setFont(new java.awt.Font("Georgia", 1, 14)); // NOI18N
        pemeriksaan2.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        pemeriksaan2.setText("PEMERIKSAAN");

        typhusH.setBackground(new java.awt.Color(255, 255, 255));
        typhusH.setFont(new java.awt.Font("Georgia", 0, 12)); // NOI18N
        typhusH.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        typhusH.setText("  Widel :           Typhus              H  ");
        typhusH.setToolTipText("");
        typhusH.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        paraAH.setBackground(new java.awt.Color(255, 255, 255));
        paraAH.setFont(new java.awt.Font("Georgia", 0, 12)); // NOI18N
        paraAH.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        paraAH.setText("Paratyphus A H  ");
        paraAH.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        paraBH.setBackground(new java.awt.Color(255, 255, 255));
        paraBH.setFont(new java.awt.Font("Georgia", 0, 12)); // NOI18N
        paraBH.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        paraBH.setText("Paratyphus B H  ");
        paraBH.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        paraCH.setBackground(new java.awt.Color(255, 255, 255));
        paraCH.setFont(new java.awt.Font("Georgia", 0, 12)); // NOI18N
        paraCH.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        paraCH.setText("Paratyphus C H  ");
        paraCH.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        typhusO.setBackground(new java.awt.Color(255, 255, 255));
        typhusO.setFont(new java.awt.Font("Georgia", 0, 12)); // NOI18N
        typhusO.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        typhusO.setText("Typhus        O  ");
        typhusO.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        paraAO.setBackground(new java.awt.Color(255, 255, 255));
        paraAO.setFont(new java.awt.Font("Georgia", 0, 12)); // NOI18N
        paraAO.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        paraAO.setText("Paratyphus A O  ");
        paraAO.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        paraBO.setBackground(new java.awt.Color(255, 255, 255));
        paraBO.setFont(new java.awt.Font("Georgia", 0, 12)); // NOI18N
        paraBO.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        paraBO.setText("Paratyphus B O  ");
        paraBO.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        asto.setBackground(new java.awt.Color(255, 255, 255));
        asto.setFont(new java.awt.Font("Georgia", 0, 12)); // NOI18N
        asto.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        asto.setText("  ASTO");
        asto.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        raf.setBackground(new java.awt.Color(255, 255, 255));
        raf.setFont(new java.awt.Font("Georgia", 0, 12)); // NOI18N
        raf.setText("  RAF (factor-rheumatoid)");
        raf.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        crp.setBackground(new java.awt.Color(255, 255, 255));
        crp.setFont(new java.awt.Font("Georgia", 0, 12)); // NOI18N
        crp.setText("  CRP (C-reactive protein)");
        crp.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        t4.setBackground(new java.awt.Color(255, 255, 255));
        t4.setFont(new java.awt.Font("Georgia", 0, 12)); // NOI18N
        t4.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        t4.setText("  T4");
        t4.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        t3uptake.setBackground(new java.awt.Color(255, 255, 255));
        t3uptake.setFont(new java.awt.Font("Georgia", 0, 12)); // NOI18N
        t3uptake.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        t3uptake.setText("  T3 up-take");
        t3uptake.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        t3.setBackground(new java.awt.Color(255, 255, 255));
        t3.setFont(new java.awt.Font("Georgia", 0, 12)); // NOI18N
        t3.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        t3.setText("  T3");
        t3.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        tsh.setBackground(new java.awt.Color(255, 255, 255));
        tsh.setFont(new java.awt.Font("Georgia", 0, 12)); // NOI18N
        tsh.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        tsh.setText("  TSH");
        tsh.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        ft1.setBackground(new java.awt.Color(255, 255, 255));
        ft1.setFont(new java.awt.Font("Georgia", 0, 12)); // NOI18N
        ft1.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        ft1.setText("  FT I (free thyroxine index)");
        ft1.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        cmbTyphusH.setFont(new java.awt.Font("Georgia", 0, 12)); // NOI18N
        cmbTyphusH.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { " ", "[-]Negatif", "[+]1/80", "[+]1/160", "[+]1/240", "[+]1/320" }));
        cmbTyphusH.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.LOWERED));

        cmbParatyphusAH.setFont(new java.awt.Font("Georgia", 0, 12)); // NOI18N
        cmbParatyphusAH.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { " ", "[-]Negatif", "[+]1/80", "[+]1/160", "[+]1/240", "[+]1/320" }));
        cmbParatyphusAH.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.LOWERED));

        cmbParatyphusBH.setFont(new java.awt.Font("Georgia", 0, 12)); // NOI18N
        cmbParatyphusBH.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { " ", "[-]Negatif", "[+]1/80", "[+]1/160", "[+]1/240", "[+]1/320" }));
        cmbParatyphusBH.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.LOWERED));

        cmbParatyphusCH.setFont(new java.awt.Font("Georgia", 0, 12)); // NOI18N
        cmbParatyphusCH.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { " ", "[-]Negatif", "[+]1/80", "[+]1/160", "[+]1/240", "[+]1/320" }));
        cmbParatyphusCH.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.LOWERED));

        cmbTyphusO.setFont(new java.awt.Font("Georgia", 0, 12)); // NOI18N
        cmbTyphusO.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { " ", "[-]Negatif", "[+]1/80", "[+]1/160", "[+]1/240", "[+]1/320" }));
        cmbTyphusO.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.LOWERED));

        cmbParatyphusAO.setFont(new java.awt.Font("Georgia", 0, 12)); // NOI18N
        cmbParatyphusAO.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { " ", "[-]Negatif", "[+]1/80", "[+]1/160", "[+]1/240", "[+]1/320" }));
        cmbParatyphusAO.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.LOWERED));

        txtASTO.setFont(new java.awt.Font("Georgia", 0, 12)); // NOI18N
        txtASTO.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        rbtnCRPPos.setBackground(new java.awt.Color(255, 255, 255));
        groupCRP.add(rbtnCRPPos);
        rbtnCRPPos.setFont(new java.awt.Font("Georgia", 0, 12)); // NOI18N
        rbtnCRPPos.setText("Positive");

        rbtnCRPNeg.setBackground(new java.awt.Color(255, 255, 255));
        groupCRP.add(rbtnCRPNeg);
        rbtnCRPNeg.setFont(new java.awt.Font("Georgia", 0, 12)); // NOI18N
        rbtnCRPNeg.setText("Negative");

        rbtnRAfNeg.setBackground(new java.awt.Color(255, 255, 255));
        groupRAF.add(rbtnRAfNeg);
        rbtnRAfNeg.setFont(new java.awt.Font("Georgia", 0, 12)); // NOI18N
        rbtnRAfNeg.setText("Negative");

        rbtnRAfPos.setBackground(new java.awt.Color(255, 255, 255));
        groupRAF.add(rbtnRAfPos);
        rbtnRAfPos.setFont(new java.awt.Font("Georgia", 0, 12)); // NOI18N
        rbtnRAfPos.setText("Positive");

        txtT4.setFont(new java.awt.Font("Georgia", 0, 12)); // NOI18N
        txtT4.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        txtT3Uptake.setFont(new java.awt.Font("Georgia", 0, 12)); // NOI18N
        txtT3Uptake.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        txtFTI.setFont(new java.awt.Font("Georgia", 0, 12)); // NOI18N
        txtFTI.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        txtT3.setFont(new java.awt.Font("Georgia", 0, 12)); // NOI18N
        txtT3.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        txtTSH.setFont(new java.awt.Font("Georgia", 0, 12)); // NOI18N
        txtTSH.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        jLabelt4.setBackground(new java.awt.Color(255, 255, 255));
        jLabelt4.setFont(new java.awt.Font("Georgia", 0, 12)); // NOI18N
        jLabelt4.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabelt4.setText("  N : 5 - 13 ug/dl");
        jLabelt4.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        jLabelT3up.setBackground(new java.awt.Color(255, 255, 255));
        jLabelT3up.setFont(new java.awt.Font("Georgia", 0, 12)); // NOI18N
        jLabelT3up.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabelT3up.setText("  23 - 32 %");
        jLabelT3up.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        jLabelFT.setBackground(new java.awt.Color(255, 255, 255));
        jLabelFT.setFont(new java.awt.Font("Georgia", 0, 12)); // NOI18N
        jLabelFT.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabelFT.setText("  1.2 - 4.2");
        jLabelFT.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        jLabelT3.setBackground(new java.awt.Color(255, 255, 255));
        jLabelT3.setFont(new java.awt.Font("Georgia", 0, 12)); // NOI18N
        jLabelT3.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabelT3.setText("  0.6 - 2.4 ng/ml");
        jLabelT3.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        jLabelTSH.setBackground(new java.awt.Color(255, 255, 255));
        jLabelTSH.setFont(new java.awt.Font("Georgia", 0, 12)); // NOI18N
        jLabelTSH.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabelTSH.setText("  <7 ulu/ml");
        jLabelTSH.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        hasil2.setBackground(new java.awt.Color(255, 255, 255));
        hasil2.setFont(new java.awt.Font("Georgia", 1, 14)); // NOI18N
        hasil2.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        hasil2.setText("HASIL");

        sv_serologi.setBackground(new java.awt.Color(0, 255, 0));
        sv_serologi.setFont(new java.awt.Font("Georgia", 1, 14)); // NOI18N
        sv_serologi.setText("SAVE");
        sv_serologi.setBorder(javax.swing.BorderFactory.createEtchedBorder());
        sv_serologi.setBorderPainted(false);
        sv_serologi.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                sv_serologiActionPerformed(evt);
            }
        });

        cn_serologi.setBackground(new java.awt.Color(255, 102, 102));
        cn_serologi.setFont(new java.awt.Font("Georgia", 1, 14)); // NOI18N
        cn_serologi.setText("CANCEL");
        cn_serologi.setBorder(javax.swing.BorderFactory.createEtchedBorder());
        cn_serologi.setBorderPainted(false);
        cn_serologi.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cn_serologiActionPerformed(evt);
            }
        });

        cmbParatyphusBO.setFont(new java.awt.Font("Georgia", 0, 14)); // NOI18N
        cmbParatyphusBO.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { " ", "[-]Negatif", "[+]1/80", "[+]1/160", "[+]1/240", "[+]1/320" }));
        cmbParatyphusBO.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.LOWERED));

        jLabelASTO.setBackground(new java.awt.Color(255, 255, 255));
        jLabelASTO.setFont(new java.awt.Font("Georgia", 0, 12)); // NOI18N
        jLabelASTO.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        jLabelASTO.setText("N : <2000 S Todd  ");
        jLabelASTO.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        javax.swing.GroupLayout jPanel9Layout = new javax.swing.GroupLayout(jPanel9);
        jPanel9.setLayout(jPanel9Layout);
        jPanel9Layout.setHorizontalGroup(
            jPanel9Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel9Layout.createSequentialGroup()
                .addContainerGap(117, Short.MAX_VALUE)
                .addGroup(jPanel9Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel9Layout.createSequentialGroup()
                        .addGroup(jPanel9Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel9Layout.createSequentialGroup()
                                .addGroup(jPanel9Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                    .addComponent(tpha, javax.swing.GroupLayout.PREFERRED_SIZE, 180, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(vdrl, javax.swing.GroupLayout.PREFERRED_SIZE, 180, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(pemeriksaan1, javax.swing.GroupLayout.PREFERRED_SIZE, 180, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addGroup(jPanel9Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(hasil1, javax.swing.GroupLayout.PREFERRED_SIZE, 182, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addGroup(jPanel9Layout.createSequentialGroup()
                                        .addGroup(jPanel9Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                            .addComponent(rbtnTPHANeg, javax.swing.GroupLayout.PREFERRED_SIZE, 90, javax.swing.GroupLayout.PREFERRED_SIZE)
                                            .addComponent(rbtnVDRLNeg, javax.swing.GroupLayout.PREFERRED_SIZE, 90, javax.swing.GroupLayout.PREFERRED_SIZE))
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                        .addGroup(jPanel9Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                            .addComponent(rbtnVDRLPos, javax.swing.GroupLayout.PREFERRED_SIZE, 90, javax.swing.GroupLayout.PREFERRED_SIZE)
                                            .addComponent(rbtnTPHAPos, javax.swing.GroupLayout.PREFERRED_SIZE, 90, javax.swing.GroupLayout.PREFERRED_SIZE)))))
                            .addGroup(jPanel9Layout.createSequentialGroup()
                                .addComponent(wr, javax.swing.GroupLayout.PREFERRED_SIZE, 180, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(rbtnWRNeg, javax.swing.GroupLayout.PREFERRED_SIZE, 90, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(rbtnWRPos, javax.swing.GroupLayout.PREFERRED_SIZE, 90, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(jPanel9Layout.createSequentialGroup()
                                .addComponent(HBsAg, javax.swing.GroupLayout.PREFERRED_SIZE, 180, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(rbtnHBsAgNeg, javax.swing.GroupLayout.PREFERRED_SIZE, 90, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(rbtnHBsAgPos, javax.swing.GroupLayout.PREFERRED_SIZE, 90, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(jPanel9Layout.createSequentialGroup()
                                .addGroup(jPanel9Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(antihbs, javax.swing.GroupLayout.PREFERRED_SIZE, 180, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(HbeAg, javax.swing.GroupLayout.PREFERRED_SIZE, 180, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(antiHBe, javax.swing.GroupLayout.PREFERRED_SIZE, 180, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(antiHBc, javax.swing.GroupLayout.PREFERRED_SIZE, 180, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addGroup(jPanel9Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(cmbAntiHBc, javax.swing.GroupLayout.PREFERRED_SIZE, 182, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(cmbAntiHBe, javax.swing.GroupLayout.PREFERRED_SIZE, 182, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(cmbHbeAg, javax.swing.GroupLayout.PREFERRED_SIZE, 182, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(cmbAntiHBs, javax.swing.GroupLayout.PREFERRED_SIZE, 184, javax.swing.GroupLayout.PREFERRED_SIZE)))
                            .addGroup(jPanel9Layout.createSequentialGroup()
                                .addGroup(jPanel9Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(IgG, javax.swing.GroupLayout.PREFERRED_SIZE, 180, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(IgA, javax.swing.GroupLayout.PREFERRED_SIZE, 180, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addGroup(jPanel9Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                    .addGroup(jPanel9Layout.createSequentialGroup()
                                        .addComponent(txtIgA, javax.swing.GroupLayout.PREFERRED_SIZE, 43, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                        .addComponent(mgIgA, javax.swing.GroupLayout.PREFERRED_SIZE, 135, javax.swing.GroupLayout.PREFERRED_SIZE))
                                    .addGroup(jPanel9Layout.createSequentialGroup()
                                        .addComponent(txtIgG, javax.swing.GroupLayout.PREFERRED_SIZE, 43, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                        .addComponent(mgIgG, javax.swing.GroupLayout.PREFERRED_SIZE, 135, javax.swing.GroupLayout.PREFERRED_SIZE))))
                            .addGroup(jPanel9Layout.createSequentialGroup()
                                .addComponent(EA, javax.swing.GroupLayout.PREFERRED_SIZE, 180, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(txtEA, javax.swing.GroupLayout.PREFERRED_SIZE, 43, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(ugEA, javax.swing.GroupLayout.PREFERRED_SIZE, 135, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(jPanel9Layout.createSequentialGroup()
                                .addComponent(IgM, javax.swing.GroupLayout.PREFERRED_SIZE, 180, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(txtIgM, javax.swing.GroupLayout.PREFERRED_SIZE, 43, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(mgIgM, javax.swing.GroupLayout.PREFERRED_SIZE, 135, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(jPanel9Layout.createSequentialGroup()
                                .addComponent(antiHA, javax.swing.GroupLayout.PREFERRED_SIZE, 180, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(cmbAntiHA, javax.swing.GroupLayout.PREFERRED_SIZE, 182, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(jPanel9Layout.createSequentialGroup()
                                .addComponent(AFP, javax.swing.GroupLayout.PREFERRED_SIZE, 180, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(txtAFP, javax.swing.GroupLayout.PREFERRED_SIZE, 43, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(ngAFP, javax.swing.GroupLayout.PREFERRED_SIZE, 135, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(jPanel9Layout.createSequentialGroup()
                                .addComponent(IgE, javax.swing.GroupLayout.PREFERRED_SIZE, 180, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(txtIgE, javax.swing.GroupLayout.PREFERRED_SIZE, 42, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(mgIgE, javax.swing.GroupLayout.PREFERRED_SIZE, 135, javax.swing.GroupLayout.PREFERRED_SIZE)))
                        .addGap(75, 75, 75)
                        .addGroup(jPanel9Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel9Layout.createSequentialGroup()
                                .addComponent(paraBO, javax.swing.GroupLayout.PREFERRED_SIZE, 185, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(cmbParatyphusBO, javax.swing.GroupLayout.PREFERRED_SIZE, 182, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(0, 0, Short.MAX_VALUE))
                            .addGroup(jPanel9Layout.createSequentialGroup()
                                .addGroup(jPanel9Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addGroup(jPanel9Layout.createSequentialGroup()
                                        .addComponent(typhusH, javax.swing.GroupLayout.PREFERRED_SIZE, 185, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                        .addComponent(cmbTyphusH, javax.swing.GroupLayout.PREFERRED_SIZE, 182, javax.swing.GroupLayout.PREFERRED_SIZE))
                                    .addGroup(jPanel9Layout.createSequentialGroup()
                                        .addComponent(paraAH, javax.swing.GroupLayout.PREFERRED_SIZE, 185, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                        .addComponent(cmbParatyphusAH, javax.swing.GroupLayout.PREFERRED_SIZE, 182, javax.swing.GroupLayout.PREFERRED_SIZE))
                                    .addGroup(jPanel9Layout.createSequentialGroup()
                                        .addComponent(typhusO, javax.swing.GroupLayout.PREFERRED_SIZE, 185, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                        .addComponent(cmbTyphusO, javax.swing.GroupLayout.PREFERRED_SIZE, 182, javax.swing.GroupLayout.PREFERRED_SIZE))
                                    .addGroup(jPanel9Layout.createSequentialGroup()
                                        .addComponent(paraAO, javax.swing.GroupLayout.PREFERRED_SIZE, 185, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                        .addComponent(cmbParatyphusAO, javax.swing.GroupLayout.PREFERRED_SIZE, 182, javax.swing.GroupLayout.PREFERRED_SIZE))
                                    .addGroup(jPanel9Layout.createSequentialGroup()
                                        .addComponent(paraCH, javax.swing.GroupLayout.PREFERRED_SIZE, 185, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                        .addComponent(cmbParatyphusCH, javax.swing.GroupLayout.PREFERRED_SIZE, 182, javax.swing.GroupLayout.PREFERRED_SIZE))
                                    .addGroup(jPanel9Layout.createSequentialGroup()
                                        .addComponent(paraBH, javax.swing.GroupLayout.PREFERRED_SIZE, 185, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                        .addComponent(cmbParatyphusBH, javax.swing.GroupLayout.PREFERRED_SIZE, 182, javax.swing.GroupLayout.PREFERRED_SIZE))
                                    .addGroup(jPanel9Layout.createSequentialGroup()
                                        .addComponent(pemeriksaan2, javax.swing.GroupLayout.PREFERRED_SIZE, 185, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                        .addComponent(hasil2, javax.swing.GroupLayout.PREFERRED_SIZE, 182, javax.swing.GroupLayout.PREFERRED_SIZE))
                                    .addGroup(jPanel9Layout.createSequentialGroup()
                                        .addComponent(asto, javax.swing.GroupLayout.PREFERRED_SIZE, 185, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                        .addComponent(txtASTO, javax.swing.GroupLayout.PREFERRED_SIZE, 46, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                        .addComponent(jLabelASTO, javax.swing.GroupLayout.PREFERRED_SIZE, 130, javax.swing.GroupLayout.PREFERRED_SIZE))
                                    .addGroup(jPanel9Layout.createSequentialGroup()
                                        .addComponent(crp, javax.swing.GroupLayout.PREFERRED_SIZE, 185, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                        .addComponent(rbtnCRPNeg, javax.swing.GroupLayout.PREFERRED_SIZE, 90, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                        .addComponent(rbtnCRPPos, javax.swing.GroupLayout.PREFERRED_SIZE, 90, javax.swing.GroupLayout.PREFERRED_SIZE))
                                    .addGroup(jPanel9Layout.createSequentialGroup()
                                        .addComponent(raf, javax.swing.GroupLayout.PREFERRED_SIZE, 185, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                        .addComponent(rbtnRAfNeg, javax.swing.GroupLayout.PREFERRED_SIZE, 90, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                        .addComponent(rbtnRAfPos, javax.swing.GroupLayout.PREFERRED_SIZE, 90, javax.swing.GroupLayout.PREFERRED_SIZE))
                                    .addGroup(jPanel9Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                        .addGroup(jPanel9Layout.createSequentialGroup()
                                            .addComponent(t3uptake, javax.swing.GroupLayout.PREFERRED_SIZE, 185, javax.swing.GroupLayout.PREFERRED_SIZE)
                                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                            .addComponent(txtT3Uptake, javax.swing.GroupLayout.PREFERRED_SIZE, 44, javax.swing.GroupLayout.PREFERRED_SIZE)
                                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                            .addComponent(jLabelT3up, javax.swing.GroupLayout.PREFERRED_SIZE, 132, javax.swing.GroupLayout.PREFERRED_SIZE))
                                        .addGroup(jPanel9Layout.createSequentialGroup()
                                            .addComponent(t4, javax.swing.GroupLayout.PREFERRED_SIZE, 185, javax.swing.GroupLayout.PREFERRED_SIZE)
                                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                            .addComponent(txtT4, javax.swing.GroupLayout.PREFERRED_SIZE, 44, javax.swing.GroupLayout.PREFERRED_SIZE)
                                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                            .addComponent(jLabelt4, javax.swing.GroupLayout.PREFERRED_SIZE, 132, javax.swing.GroupLayout.PREFERRED_SIZE))
                                        .addGroup(jPanel9Layout.createSequentialGroup()
                                            .addComponent(ft1, javax.swing.GroupLayout.PREFERRED_SIZE, 185, javax.swing.GroupLayout.PREFERRED_SIZE)
                                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                            .addComponent(txtFTI, javax.swing.GroupLayout.PREFERRED_SIZE, 44, javax.swing.GroupLayout.PREFERRED_SIZE)
                                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                            .addComponent(jLabelFT, javax.swing.GroupLayout.PREFERRED_SIZE, 132, javax.swing.GroupLayout.PREFERRED_SIZE)))
                                    .addGroup(jPanel9Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                        .addGroup(jPanel9Layout.createSequentialGroup()
                                            .addComponent(tsh, javax.swing.GroupLayout.PREFERRED_SIZE, 185, javax.swing.GroupLayout.PREFERRED_SIZE)
                                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                            .addComponent(txtTSH, javax.swing.GroupLayout.PREFERRED_SIZE, 44, javax.swing.GroupLayout.PREFERRED_SIZE)
                                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                            .addComponent(jLabelTSH, javax.swing.GroupLayout.PREFERRED_SIZE, 132, javax.swing.GroupLayout.PREFERRED_SIZE))
                                        .addGroup(jPanel9Layout.createSequentialGroup()
                                            .addComponent(t3, javax.swing.GroupLayout.PREFERRED_SIZE, 185, javax.swing.GroupLayout.PREFERRED_SIZE)
                                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                            .addComponent(txtT3, javax.swing.GroupLayout.PREFERRED_SIZE, 44, javax.swing.GroupLayout.PREFERRED_SIZE)
                                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                            .addComponent(jLabelT3, javax.swing.GroupLayout.PREFERRED_SIZE, 132, javax.swing.GroupLayout.PREFERRED_SIZE))))
                                .addContainerGap(116, Short.MAX_VALUE))))
                    .addGroup(jPanel9Layout.createSequentialGroup()
                        .addComponent(sv_serologi, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(cn_serologi, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(0, 0, Short.MAX_VALUE))))
            .addComponent(judul1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(judul, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        jPanel9Layout.setVerticalGroup(
            jPanel9Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel9Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(judul)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(judul1, javax.swing.GroupLayout.PREFERRED_SIZE, 4, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel9Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(pemeriksaan1, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(hasil1, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(pemeriksaan2, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(hasil2, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel9Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(tpha, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(rbtnTPHANeg, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(rbtnTPHAPos, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(typhusH, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(cmbTyphusH, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel9Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(vdrl, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(rbtnVDRLNeg, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(rbtnVDRLPos, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(paraAH, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(cmbParatyphusAH, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel9Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(wr, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(rbtnWRNeg, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(rbtnWRPos, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(paraBH, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(cmbParatyphusBH, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel9Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(HBsAg, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(rbtnHBsAgNeg, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(rbtnHBsAgPos, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(paraCH, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(cmbParatyphusCH, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(6, 6, 6)
                .addGroup(jPanel9Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(antihbs, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(cmbAntiHBs, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(typhusO, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(cmbTyphusO, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel9Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(HbeAg, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(cmbHbeAg, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(paraAO, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(cmbParatyphusAO, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel9Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(antiHBe, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(cmbAntiHBe, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(paraBO, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(cmbParatyphusBO, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel9Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel9Layout.createSequentialGroup()
                        .addGroup(jPanel9Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(antiHBc, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(cmbAntiHBc, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(jPanel9Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(antiHA, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(cmbAntiHA, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(jPanel9Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(AFP, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(txtAFP, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(ngAFP, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(jPanel9Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(EA, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(txtEA, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(ugEA, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(jPanel9Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(IgG, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(txtIgG, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(mgIgG, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(jPanel9Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(IgA, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(txtIgA, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(mgIgA, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(jPanel9Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(IgM, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(txtIgM, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(mgIgM, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(jPanel9Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(IgE, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(txtIgE, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(mgIgE, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(18, 18, 18)
                        .addGroup(jPanel9Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(sv_serologi, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(cn_serologi, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addGroup(jPanel9Layout.createSequentialGroup()
                        .addGroup(jPanel9Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(asto, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(txtASTO, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabelASTO, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(5, 5, 5)
                        .addGroup(jPanel9Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(crp, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(rbtnCRPNeg, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(rbtnCRPPos, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(jPanel9Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(raf, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(rbtnRAfNeg, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(rbtnRAfPos, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(jPanel9Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(t4, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(txtT4, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabelt4, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(3, 3, 3)
                        .addGroup(jPanel9Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(t3uptake, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(txtT3Uptake, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabelT3up, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(jPanel9Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(ft1, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(txtFTI, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabelFT, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(jPanel9Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(t3, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(txtT3, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabelT3, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(jPanel9Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(tsh, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(txtTSH, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabelTSH, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE))))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout SEROLOGILayout = new javax.swing.GroupLayout(SEROLOGI);
        SEROLOGI.setLayout(SEROLOGILayout);
        SEROLOGILayout.setHorizontalGroup(
            SEROLOGILayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel9, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        SEROLOGILayout.setVerticalGroup(
            SEROLOGILayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(SEROLOGILayout.createSequentialGroup()
                .addComponent(jPanel9, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 70, Short.MAX_VALUE))
        );

        TabHasil.addTab("SEROLOGI", SEROLOGI);

        KIMIA1.setBackground(new java.awt.Color(255, 255, 255));

        jPanel2.setBackground(java.awt.Color.white);

        jLabel6.setBackground(java.awt.Color.white);
        jLabel6.setFont(new java.awt.Font("Georgia", 1, 24)); // NOI18N
        jLabel6.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel6.setText("HASIL PEMERIKSAAN KIMIA I");

        jLabel59.setBackground(java.awt.Color.white);
        jLabel59.setFont(new java.awt.Font("Georgia", 0, 14)); // NOI18N
        jLabel59.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel59.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0), 2));

        jLabel7.setBackground(java.awt.Color.white);
        jLabel7.setFont(new java.awt.Font("Georgia", 1, 14)); // NOI18N
        jLabel7.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel7.setText("PEMERIKSAAN");
        jLabel7.setVerifyInputWhenFocusTarget(false);

        jLabel22.setBackground(java.awt.Color.white);
        jLabel22.setFont(new java.awt.Font("Georgia", 1, 14)); // NOI18N
        jLabel22.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel22.setText("HASIL");
        jLabel22.setVerifyInputWhenFocusTarget(false);

        jLabel23.setBackground(java.awt.Color.white);
        jLabel23.setFont(new java.awt.Font("Georgia", 1, 14)); // NOI18N
        jLabel23.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel23.setText("NILAI NORMAL");
        jLabel23.setVerifyInputWhenFocusTarget(false);

        jLabel39.setBackground(java.awt.Color.white);
        jLabel39.setFont(new java.awt.Font("Georgia", 1, 14)); // NOI18N
        jLabel39.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel39.setText("PEMERIKSAAN");
        jLabel39.setVerifyInputWhenFocusTarget(false);

        jLabel42.setBackground(java.awt.Color.white);
        jLabel42.setFont(new java.awt.Font("Georgia", 1, 14)); // NOI18N
        jLabel42.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel42.setText("HASIL");
        jLabel42.setVerifyInputWhenFocusTarget(false);

        jLabel43.setBackground(java.awt.Color.white);
        jLabel43.setFont(new java.awt.Font("Georgia", 1, 14)); // NOI18N
        jLabel43.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel43.setText("NILAI NORMAL");
        jLabel43.setVerifyInputWhenFocusTarget(false);

        jLabel8.setBackground(java.awt.Color.white);
        jLabel8.setFont(new java.awt.Font("Georgia", 0, 12)); // NOI18N
        jLabel8.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel8.setText("Bilirubin :          Total");
        jLabel8.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        jLabel9.setBackground(java.awt.Color.white);
        jLabel9.setFont(new java.awt.Font("Georgia", 0, 12)); // NOI18N
        jLabel9.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        jLabel9.setText("  Direk    ");
        jLabel9.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        jLabel10.setBackground(java.awt.Color.white);
        jLabel10.setFont(new java.awt.Font("Georgia", 0, 12)); // NOI18N
        jLabel10.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        jLabel10.setText("Inderek ");
        jLabel10.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        jLabel11.setBackground(java.awt.Color.white);
        jLabel11.setFont(new java.awt.Font("Georgia", 0, 12)); // NOI18N
        jLabel11.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel11.setText(" Indeks Ikterus ");
        jLabel11.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        jLabel12.setBackground(java.awt.Color.white);
        jLabel12.setFont(new java.awt.Font("Georgia", 0, 12)); // NOI18N
        jLabel12.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel12.setText(" Fosfatase Alkali");
        jLabel12.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        jLabel13.setBackground(java.awt.Color.white);
        jLabel13.setFont(new java.awt.Font("Georgia", 0, 12)); // NOI18N
        jLabel13.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel13.setText("<html> <table> <tr> <td>Fosfat&nbsp;Asam&nbsp;:  </td> <td> - Total<br> - Prostat </td> </tr> </table> </html>");
        jLabel13.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        jLabel14.setBackground(java.awt.Color.white);
        jLabel14.setFont(new java.awt.Font("Georgia", 0, 12)); // NOI18N
        jLabel14.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel14.setText(" Protein :                Total");
        jLabel14.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        jLabel15.setBackground(java.awt.Color.white);
        jLabel15.setFont(new java.awt.Font("Georgia", 0, 12)); // NOI18N
        jLabel15.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        jLabel15.setText("Globulin ");
        jLabel15.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        jLabel16.setBackground(java.awt.Color.white);
        jLabel16.setFont(new java.awt.Font("Georgia", 0, 12)); // NOI18N
        jLabel16.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        jLabel16.setText("Albumin ");
        jLabel16.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        jLabel17.setBackground(java.awt.Color.white);
        jLabel17.setFont(new java.awt.Font("Georgia", 0, 12)); // NOI18N
        jLabel17.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel17.setText("Elektroforesa Albumin");
        jLabel17.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        jLabel18.setBackground(java.awt.Color.white);
        jLabel18.setFont(new java.awt.Font("Georgia", 0, 12)); // NOI18N
        jLabel18.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        jLabel18.setText("Alfa-1 Globulin ");
        jLabel18.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        jLabel19.setBackground(java.awt.Color.white);
        jLabel19.setFont(new java.awt.Font("Georgia", 0, 12)); // NOI18N
        jLabel19.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        jLabel19.setText("Beta Globulin ");
        jLabel19.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        jLabel20.setBackground(java.awt.Color.white);
        jLabel20.setFont(new java.awt.Font("Georgia", 0, 12)); // NOI18N
        jLabel20.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        jLabel20.setText("Alfa -2 Globulin ");
        jLabel20.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        jLabel21.setBackground(java.awt.Color.white);
        jLabel21.setFont(new java.awt.Font("Georgia", 0, 12)); // NOI18N
        jLabel21.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        jLabel21.setText("Gama Globulin ");
        jLabel21.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        jLabel24.setBackground(java.awt.Color.white);
        jLabel24.setFont(new java.awt.Font("Georgia", 0, 12)); // NOI18N
        jLabel24.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel24.setText(" 0.5-1.5 mg/dl");
        jLabel24.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        jLabel24.setVerifyInputWhenFocusTarget(false);

        jLabel25.setBackground(java.awt.Color.white);
        jLabel25.setFont(new java.awt.Font("Georgia", 0, 12)); // NOI18N
        jLabel25.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel25.setText(" < 0.5 mg/dl");
        jLabel25.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        jLabel25.setVerifyInputWhenFocusTarget(false);

        jLabel26.setBackground(java.awt.Color.white);
        jLabel26.setFont(new java.awt.Font("Georgia", 0, 12)); // NOI18N
        jLabel26.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel26.setText(" < 1.0 mg/dl");
        jLabel26.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        jLabel26.setVerifyInputWhenFocusTarget(false);

        jLabel27.setBackground(java.awt.Color.white);
        jLabel27.setFont(new java.awt.Font("Georgia", 0, 12)); // NOI18N
        jLabel27.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel27.setText("<html>&nbsp;Dewasa 60-170 U/l<br>&nbsp;Anak 150-470 U/l</html> ");
        jLabel27.setToolTipText("");
        jLabel27.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        jLabel27.setName(""); // NOI18N
        jLabel27.setVerifyInputWhenFocusTarget(false);

        jLabel28.setBackground(java.awt.Color.white);
        jLabel28.setFont(new java.awt.Font("Georgia", 0, 12)); // NOI18N
        jLabel28.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel28.setText(" 4 - 7 S");
        jLabel28.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        jLabel28.setVerifyInputWhenFocusTarget(false);

        jLabel29.setBackground(java.awt.Color.white);
        jLabel29.setFont(new java.awt.Font("Georgia", 0, 12)); // NOI18N
        jLabel29.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel29.setText("<html>&nbsp; &lt; < 11 U/I <br> &nbsp; &lt; < 4 U/I</html> ");
        jLabel29.setToolTipText("");
        jLabel29.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        jLabel29.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        jLabel29.setVerifyInputWhenFocusTarget(false);

        jLabel30.setBackground(java.awt.Color.white);
        jLabel30.setFont(new java.awt.Font("Georgia", 0, 12)); // NOI18N
        jLabel30.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel30.setText("<html>&nbsp;6.0 - 7.8 g/dl</html>");
        jLabel30.setToolTipText("");
        jLabel30.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        jLabel30.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        jLabel30.setVerifyInputWhenFocusTarget(false);

        jLabel31.setBackground(java.awt.Color.white);
        jLabel31.setFont(new java.awt.Font("Georgia", 0, 12)); // NOI18N
        jLabel31.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel31.setText("<html>&nbsp;4.0 - 5.2 g/dl</html>");
        jLabel31.setToolTipText("");
        jLabel31.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        jLabel31.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        jLabel31.setVerifyInputWhenFocusTarget(false);

        jLabel32.setBackground(java.awt.Color.white);
        jLabel32.setFont(new java.awt.Font("Georgia", 0, 12)); // NOI18N
        jLabel32.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel32.setText("<html>&nbsp;45 - 67 %</html>");
        jLabel32.setToolTipText("");
        jLabel32.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        jLabel32.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        jLabel32.setVerifyInputWhenFocusTarget(false);

        jLabel33.setBackground(java.awt.Color.white);
        jLabel33.setFont(new java.awt.Font("Georgia", 0, 12)); // NOI18N
        jLabel33.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel33.setText("<html>&nbsp;1.3 - 2.7 g/dl</html>");
        jLabel33.setToolTipText("");
        jLabel33.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        jLabel33.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        jLabel33.setVerifyInputWhenFocusTarget(false);

        jLabel34.setBackground(java.awt.Color.white);
        jLabel34.setFont(new java.awt.Font("Georgia", 0, 12)); // NOI18N
        jLabel34.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel34.setText("<html>&nbsp;2 - 7 %</html>");
        jLabel34.setToolTipText("");
        jLabel34.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        jLabel34.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        jLabel34.setVerifyInputWhenFocusTarget(false);

        jLabel35.setBackground(java.awt.Color.white);
        jLabel35.setFont(new java.awt.Font("Georgia", 0, 12)); // NOI18N
        jLabel35.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel35.setText("<html>&nbsp;7 - 14 %</html>");
        jLabel35.setToolTipText("");
        jLabel35.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        jLabel35.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        jLabel35.setVerifyInputWhenFocusTarget(false);

        jLabel36.setBackground(java.awt.Color.white);
        jLabel36.setFont(new java.awt.Font("Georgia", 0, 12)); // NOI18N
        jLabel36.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel36.setText("<html>&nbsp;5 - 12 %</html>");
        jLabel36.setToolTipText("");
        jLabel36.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        jLabel36.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        jLabel36.setVerifyInputWhenFocusTarget(false);

        jLabel37.setBackground(java.awt.Color.white);
        jLabel37.setFont(new java.awt.Font("Georgia", 0, 12)); // NOI18N
        jLabel37.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel37.setText("<html>&nbsp;14 - 28 %</html>");
        jLabel37.setToolTipText("");
        jLabel37.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        jLabel37.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        jLabel37.setVerifyInputWhenFocusTarget(false);

        jLabel38.setBackground(java.awt.Color.white);
        jLabel38.setFont(new java.awt.Font("Georgia", 0, 12)); // NOI18N
        jLabel38.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel38.setText(" TTT");
        jLabel38.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        jLabel38.setVerifyInputWhenFocusTarget(false);

        jLabel40.setBackground(java.awt.Color.white);
        jLabel40.setFont(new java.awt.Font("Georgia", 0, 12)); // NOI18N
        jLabel40.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel40.setText(" Kunkel");
        jLabel40.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        jLabel40.setVerifyInputWhenFocusTarget(false);

        jLabel41.setBackground(java.awt.Color.white);
        jLabel41.setFont(new java.awt.Font("Georgia", 0, 12)); // NOI18N
        jLabel41.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel41.setText(" Lipida Total");
        jLabel41.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        jLabel41.setVerifyInputWhenFocusTarget(false);

        jLabel48.setBackground(java.awt.Color.white);
        jLabel48.setFont(new java.awt.Font("Georgia", 0, 12)); // NOI18N
        jLabel48.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel48.setText(" Kolesterol :              Total");
        jLabel48.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        jLabel48.setVerifyInputWhenFocusTarget(false);

        jLabel53.setBackground(java.awt.Color.white);
        jLabel53.setFont(new java.awt.Font("Georgia", 0, 12)); // NOI18N
        jLabel53.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel53.setText(" Ureum");
        jLabel53.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        jLabel53.setVerifyInputWhenFocusTarget(false);

        jLabel54.setBackground(java.awt.Color.white);
        jLabel54.setFont(new java.awt.Font("Georgia", 0, 12)); // NOI18N
        jLabel54.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel54.setText(" Beta - Lipoprotein");
        jLabel54.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        jLabel54.setVerifyInputWhenFocusTarget(false);

        jLabel55.setBackground(java.awt.Color.white);
        jLabel55.setFont(new java.awt.Font("Georgia", 0, 12)); // NOI18N
        jLabel55.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel55.setText(" Ca");
        jLabel55.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        jLabel55.setVerifyInputWhenFocusTarget(false);

        jLabel56.setBackground(java.awt.Color.white);
        jLabel56.setFont(new java.awt.Font("Georgia", 0, 12)); // NOI18N
        jLabel56.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel56.setText(" Asam Urat");
        jLabel56.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        jLabel56.setVerifyInputWhenFocusTarget(false);

        jLabel57.setBackground(java.awt.Color.white);
        jLabel57.setFont(new java.awt.Font("Georgia", 0, 12)); // NOI18N
        jLabel57.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel57.setText(" Kreatinin");
        jLabel57.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        jLabel57.setVerifyInputWhenFocusTarget(false);

        jLabel58.setBackground(java.awt.Color.white);
        jLabel58.setFont(new java.awt.Font("Georgia", 0, 12)); // NOI18N
        jLabel58.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel58.setText(" P");
        jLabel58.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        jLabel58.setVerifyInputWhenFocusTarget(false);

        txtBilirubinTotal.setFont(new java.awt.Font("Georgia", 0, 12)); // NOI18N
        txtBilirubinTotal.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        txtBilirubinIndirek.setFont(new java.awt.Font("Georgia", 0, 12)); // NOI18N
        txtBilirubinIndirek.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        txtBilirubinDirek.setFont(new java.awt.Font("Georgia", 0, 12)); // NOI18N
        txtBilirubinDirek.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        txtFosfataseAlkali.setFont(new java.awt.Font("Georgia", 0, 12)); // NOI18N
        txtFosfataseAlkali.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        txtIndeksIkterus.setFont(new java.awt.Font("Georgia", 0, 12)); // NOI18N
        txtIndeksIkterus.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        txtFosfatAsamTotal.setFont(new java.awt.Font("Georgia", 0, 12)); // NOI18N
        txtFosfatAsamTotal.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        txtProteinTotal.setFont(new java.awt.Font("Georgia", 0, 12)); // NOI18N
        txtProteinTotal.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        txtAlbumin.setFont(new java.awt.Font("Georgia", 0, 12)); // NOI18N
        txtAlbumin.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        txtGlobulin.setFont(new java.awt.Font("Georgia", 0, 12)); // NOI18N
        txtGlobulin.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        txtAlfa1Globulin.setFont(new java.awt.Font("Georgia", 0, 12)); // NOI18N
        txtAlfa1Globulin.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        txtAlfa2Globulin.setFont(new java.awt.Font("Georgia", 0, 12)); // NOI18N
        txtAlfa2Globulin.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        txtGamaGlobulin.setFont(new java.awt.Font("Georgia", 0, 12)); // NOI18N
        txtGamaGlobulin.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        txtElektroAlbumin.setFont(new java.awt.Font("Georgia", 0, 12)); // NOI18N
        txtElektroAlbumin.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        txtBetaGlobulin.setFont(new java.awt.Font("Georgia", 0, 12)); // NOI18N
        txtBetaGlobulin.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        txtBetaGlobulin.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtBetaGlobulinActionPerformed(evt);
            }
        });

        jLabel60.setBackground(java.awt.Color.white);
        jLabel60.setFont(new java.awt.Font("Georgia", 0, 12)); // NOI18N
        jLabel60.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel60.setText(" Na");
        jLabel60.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        jLabel60.setVerifyInputWhenFocusTarget(false);

        jLabel61.setBackground(java.awt.Color.white);
        jLabel61.setFont(new java.awt.Font("Georgia", 0, 12)); // NOI18N
        jLabel61.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        jLabel61.setText("Retensi BSP ");
        jLabel61.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        txtRetensiBSP.setFont(new java.awt.Font("Georgia", 0, 12)); // NOI18N
        txtRetensiBSP.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        jLabel62.setBackground(java.awt.Color.white);
        jLabel62.setFont(new java.awt.Font("Georgia", 0, 12)); // NOI18N
        jLabel62.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel62.setText("<html>&nbsp;5 % (45 menit)</html>");
        jLabel62.setToolTipText("");
        jLabel62.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        jLabel62.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        jLabel62.setVerifyInputWhenFocusTarget(false);

        jLabel63.setBackground(java.awt.Color.white);
        jLabel63.setFont(new java.awt.Font("Georgia", 0, 12)); // NOI18N
        jLabel63.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel63.setText(" K");
        jLabel63.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        jLabel63.setVerifyInputWhenFocusTarget(false);

        jLabel64.setBackground(java.awt.Color.white);
        jLabel64.setFont(new java.awt.Font("Georgia", 0, 12)); // NOI18N
        jLabel64.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel64.setText(" Na");
        jLabel64.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        jLabel64.setVerifyInputWhenFocusTarget(false);

        txtTTT.setFont(new java.awt.Font("Georgia", 0, 12)); // NOI18N
        txtTTT.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        jLabel44.setBackground(java.awt.Color.white);
        jLabel44.setFont(new java.awt.Font("Georgia", 0, 12)); // NOI18N
        jLabel44.setText(" <7 S Mc Lagen");
        jLabel44.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        jLabel44.setVerifyInputWhenFocusTarget(false);

        jLabel45.setBackground(java.awt.Color.white);
        jLabel45.setFont(new java.awt.Font("Georgia", 0, 12)); // NOI18N
        jLabel45.setText(" < 12 S");
        jLabel45.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        jLabel45.setVerifyInputWhenFocusTarget(false);

        txtKunkel.setFont(new java.awt.Font("Georgia", 0, 12)); // NOI18N
        txtKunkel.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        txtLipidaTotal.setFont(new java.awt.Font("Georgia", 0, 12)); // NOI18N
        txtLipidaTotal.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        txtKolesterolTotal.setFont(new java.awt.Font("Georgia", 0, 12)); // NOI18N
        txtKolesterolTotal.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        txtBetaLipoprotein.setFont(new java.awt.Font("Georgia", 0, 12)); // NOI18N
        txtBetaLipoprotein.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        txtUreum.setFont(new java.awt.Font("Georgia", 0, 12)); // NOI18N
        txtUreum.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        txtKreatinin.setFont(new java.awt.Font("Georgia", 0, 12)); // NOI18N
        txtKreatinin.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        txtAsamUrat.setFont(new java.awt.Font("Georgia", 0, 12)); // NOI18N
        txtAsamUrat.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        txtCa.setFont(new java.awt.Font("Georgia", 0, 12)); // NOI18N
        txtCa.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        txtP.setFont(new java.awt.Font("Georgia", 0, 12)); // NOI18N
        txtP.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        txtNa.setFont(new java.awt.Font("Georgia", 0, 12)); // NOI18N
        txtNa.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        txtK.setFont(new java.awt.Font("Georgia", 0, 12)); // NOI18N
        txtK.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        txtCl.setFont(new java.awt.Font("Georgia", 0, 12)); // NOI18N
        txtCl.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        jLabel65.setBackground(java.awt.Color.white);
        jLabel65.setFont(new java.awt.Font("Georgia", 0, 12)); // NOI18N
        jLabel65.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        jLabel65.setText("HDL  ");
        jLabel65.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        jLabel65.setVerifyInputWhenFocusTarget(false);

        jLabel66.setBackground(java.awt.Color.white);
        jLabel66.setFont(new java.awt.Font("Georgia", 0, 12)); // NOI18N
        jLabel66.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        jLabel66.setText("LDL  ");
        jLabel66.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        jLabel66.setVerifyInputWhenFocusTarget(false);

        txtHdl.setFont(new java.awt.Font("Georgia", 0, 12)); // NOI18N
        txtHdl.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        txtLdl.setFont(new java.awt.Font("Georgia", 0, 12)); // NOI18N
        txtLdl.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        jLabel67.setBackground(java.awt.Color.white);
        jLabel67.setFont(new java.awt.Font("Georgia", 0, 12)); // NOI18N
        jLabel67.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel67.setText(" Trigliserida");
        jLabel67.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        jLabel67.setVerifyInputWhenFocusTarget(false);

        txtTrigliserida.setFont(new java.awt.Font("Georgia", 0, 12)); // NOI18N
        txtTrigliserida.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        jLabel46.setBackground(java.awt.Color.white);
        jLabel46.setFont(new java.awt.Font("Georgia", 0, 12)); // NOI18N
        jLabel46.setText(" 600 - 1000     mg/dl");
        jLabel46.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        jLabel46.setVerifyInputWhenFocusTarget(false);

        jLabel47.setBackground(java.awt.Color.white);
        jLabel47.setFont(new java.awt.Font("Georgia", 0, 12)); // NOI18N
        jLabel47.setText(" < 220            mg/dl");
        jLabel47.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        jLabel47.setVerifyInputWhenFocusTarget(false);

        jLabel49.setBackground(java.awt.Color.white);
        jLabel49.setFont(new java.awt.Font("Georgia", 0, 12)); // NOI18N
        jLabel49.setText("<html>&nbsp;35-55  45-65<br><br>&nbsp;120 - 190 &nbsp;&nbsp;&nbsp;&nbsp;mg/dl</html>");
        jLabel49.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        jLabel49.setVerifyInputWhenFocusTarget(false);

        jLabel51.setBackground(java.awt.Color.white);
        jLabel51.setFont(new java.awt.Font("Georgia", 0, 12)); // NOI18N
        jLabel51.setText(" < 200            mg/dl");
        jLabel51.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        jLabel51.setVerifyInputWhenFocusTarget(false);

        jLabel52.setBackground(java.awt.Color.white);
        jLabel52.setFont(new java.awt.Font("Georgia", 0, 12)); // NOI18N
        jLabel52.setText(" 360 - 640       mg/dl");
        jLabel52.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        jLabel52.setVerifyInputWhenFocusTarget(false);

        jLabel68.setBackground(java.awt.Color.white);
        jLabel68.setFont(new java.awt.Font("Georgia", 0, 12)); // NOI18N
        jLabel68.setText(" 20 - 40           mg/dl");
        jLabel68.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        jLabel68.setVerifyInputWhenFocusTarget(false);

        jLabel69.setBackground(java.awt.Color.white);
        jLabel69.setFont(new java.awt.Font("Georgia", 0, 12)); // NOI18N
        jLabel69.setText(" 0.5 - 1.5         mg/dl");
        jLabel69.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        jLabel69.setVerifyInputWhenFocusTarget(false);

        jLabel70.setBackground(java.awt.Color.white);
        jLabel70.setFont(new java.awt.Font("Georgia", 0, 12)); // NOI18N
        jLabel70.setText(" 3.0 - 6.0         mg/dl");
        jLabel70.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        jLabel70.setVerifyInputWhenFocusTarget(false);

        jLabel71.setBackground(java.awt.Color.white);
        jLabel71.setFont(new java.awt.Font("Georgia", 0, 12)); // NOI18N
        jLabel71.setText(" 9.0 - 11.0       mg/dl");
        jLabel71.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        jLabel71.setVerifyInputWhenFocusTarget(false);

        jLabel72.setBackground(java.awt.Color.white);
        jLabel72.setFont(new java.awt.Font("Georgia", 0, 12)); // NOI18N
        jLabel72.setText(" 3.0 - 4.5       mg/dl");
        jLabel72.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        jLabel72.setVerifyInputWhenFocusTarget(false);

        jLabel73.setBackground(java.awt.Color.white);
        jLabel73.setFont(new java.awt.Font("Georgia", 0, 12)); // NOI18N
        jLabel73.setText(" 135 - 147       mg/dl");
        jLabel73.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        jLabel73.setVerifyInputWhenFocusTarget(false);

        jLabel74.setBackground(java.awt.Color.white);
        jLabel74.setFont(new java.awt.Font("Georgia", 0, 12)); // NOI18N
        jLabel74.setText(" 3.5 - 5.5        mg/dl");
        jLabel74.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        jLabel74.setVerifyInputWhenFocusTarget(false);

        jLabel75.setBackground(java.awt.Color.white);
        jLabel75.setFont(new java.awt.Font("Georgia", 0, 12)); // NOI18N
        jLabel75.setText(" 100 - 106       mg/dl");
        jLabel75.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        jLabel75.setVerifyInputWhenFocusTarget(false);

        sv_kimia1.setBackground(new java.awt.Color(0, 255, 0));
        sv_kimia1.setFont(new java.awt.Font("Georgia", 1, 14)); // NOI18N
        sv_kimia1.setText("SAVE");
        sv_kimia1.setBorder(javax.swing.BorderFactory.createEtchedBorder());
        sv_kimia1.setBorderPainted(false);
        sv_kimia1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                sv_kimia1ActionPerformed(evt);
            }
        });

        cn_kimia2.setBackground(new java.awt.Color(255, 102, 102));
        cn_kimia2.setFont(new java.awt.Font("Georgia", 1, 14)); // NOI18N
        cn_kimia2.setText("CANCEL");
        cn_kimia2.setBorder(javax.swing.BorderFactory.createEtchedBorder());
        cn_kimia2.setBorderPainted(false);
        cn_kimia2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cn_kimia2ActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jLabel59, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addContainerGap(126, Short.MAX_VALUE)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel6, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.CENTER)
                            .addComponent(jLabel61, javax.swing.GroupLayout.PREFERRED_SIZE, 145, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel7, javax.swing.GroupLayout.PREFERRED_SIZE, 145, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel8, javax.swing.GroupLayout.PREFERRED_SIZE, 145, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel9, javax.swing.GroupLayout.PREFERRED_SIZE, 145, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel10, javax.swing.GroupLayout.PREFERRED_SIZE, 145, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel11, javax.swing.GroupLayout.PREFERRED_SIZE, 145, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel12, javax.swing.GroupLayout.PREFERRED_SIZE, 145, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel13, javax.swing.GroupLayout.PREFERRED_SIZE, 145, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel14, javax.swing.GroupLayout.PREFERRED_SIZE, 145, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel15, javax.swing.GroupLayout.PREFERRED_SIZE, 145, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel16, javax.swing.GroupLayout.PREFERRED_SIZE, 145, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel17, javax.swing.GroupLayout.PREFERRED_SIZE, 145, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel18, javax.swing.GroupLayout.PREFERRED_SIZE, 145, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel19, javax.swing.GroupLayout.PREFERRED_SIZE, 145, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel20, javax.swing.GroupLayout.PREFERRED_SIZE, 145, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel21, javax.swing.GroupLayout.PREFERRED_SIZE, 145, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.CENTER)
                            .addComponent(txtBilirubinIndirek, javax.swing.GroupLayout.PREFERRED_SIZE, 70, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(txtBilirubinDirek, javax.swing.GroupLayout.PREFERRED_SIZE, 70, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(txtIndeksIkterus, javax.swing.GroupLayout.PREFERRED_SIZE, 70, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(txtFosfataseAlkali, javax.swing.GroupLayout.PREFERRED_SIZE, 70, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(txtFosfatAsamTotal, javax.swing.GroupLayout.PREFERRED_SIZE, 70, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(txtProteinTotal, javax.swing.GroupLayout.PREFERRED_SIZE, 70, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(txtAlbumin, javax.swing.GroupLayout.PREFERRED_SIZE, 70, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(txtGlobulin, javax.swing.GroupLayout.PREFERRED_SIZE, 70, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(txtAlfa1Globulin, javax.swing.GroupLayout.PREFERRED_SIZE, 70, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(txtAlfa2Globulin, javax.swing.GroupLayout.PREFERRED_SIZE, 70, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(txtGamaGlobulin, javax.swing.GroupLayout.PREFERRED_SIZE, 70, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(txtElektroAlbumin, javax.swing.GroupLayout.PREFERRED_SIZE, 70, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(txtBetaGlobulin, javax.swing.GroupLayout.PREFERRED_SIZE, 70, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel22, javax.swing.GroupLayout.PREFERRED_SIZE, 70, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(txtBilirubinTotal, javax.swing.GroupLayout.PREFERRED_SIZE, 70, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(txtRetensiBSP, javax.swing.GroupLayout.PREFERRED_SIZE, 70, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.CENTER)
                            .addComponent(jLabel23, javax.swing.GroupLayout.PREFERRED_SIZE, 125, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel24, javax.swing.GroupLayout.PREFERRED_SIZE, 125, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel25, javax.swing.GroupLayout.PREFERRED_SIZE, 125, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel26, javax.swing.GroupLayout.PREFERRED_SIZE, 125, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel28, javax.swing.GroupLayout.PREFERRED_SIZE, 125, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel27, javax.swing.GroupLayout.PREFERRED_SIZE, 125, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel29, javax.swing.GroupLayout.PREFERRED_SIZE, 125, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel30, javax.swing.GroupLayout.PREFERRED_SIZE, 125, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel31, javax.swing.GroupLayout.PREFERRED_SIZE, 125, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel33, javax.swing.GroupLayout.PREFERRED_SIZE, 125, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel32, javax.swing.GroupLayout.PREFERRED_SIZE, 125, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel34, javax.swing.GroupLayout.PREFERRED_SIZE, 125, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel35, javax.swing.GroupLayout.PREFERRED_SIZE, 125, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel36, javax.swing.GroupLayout.PREFERRED_SIZE, 125, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel37, javax.swing.GroupLayout.PREFERRED_SIZE, 125, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel62, javax.swing.GroupLayout.PREFERRED_SIZE, 125, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 104, Short.MAX_VALUE)
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel2Layout.createSequentialGroup()
                                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                                    .addComponent(jLabel48, javax.swing.GroupLayout.PREFERRED_SIZE, 145, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(jLabel41, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.PREFERRED_SIZE, 145, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(jLabel40, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.PREFERRED_SIZE, 145, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(jLabel38, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.PREFERRED_SIZE, 145, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(jLabel39, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.PREFERRED_SIZE, 145, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addGroup(jPanel2Layout.createSequentialGroup()
                                        .addComponent(jLabel42, javax.swing.GroupLayout.PREFERRED_SIZE, 70, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                        .addComponent(jLabel43, javax.swing.GroupLayout.PREFERRED_SIZE, 125, javax.swing.GroupLayout.PREFERRED_SIZE))
                                    .addGroup(jPanel2Layout.createSequentialGroup()
                                        .addComponent(txtTTT, javax.swing.GroupLayout.PREFERRED_SIZE, 70, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                        .addComponent(jLabel44, javax.swing.GroupLayout.PREFERRED_SIZE, 125, javax.swing.GroupLayout.PREFERRED_SIZE))
                                    .addGroup(jPanel2Layout.createSequentialGroup()
                                        .addComponent(txtKunkel, javax.swing.GroupLayout.PREFERRED_SIZE, 70, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                        .addComponent(jLabel45, javax.swing.GroupLayout.PREFERRED_SIZE, 125, javax.swing.GroupLayout.PREFERRED_SIZE))
                                    .addGroup(jPanel2Layout.createSequentialGroup()
                                        .addComponent(txtLipidaTotal, javax.swing.GroupLayout.PREFERRED_SIZE, 70, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                        .addComponent(jLabel46, javax.swing.GroupLayout.PREFERRED_SIZE, 125, javax.swing.GroupLayout.PREFERRED_SIZE))
                                    .addGroup(jPanel2Layout.createSequentialGroup()
                                        .addComponent(txtKolesterolTotal, javax.swing.GroupLayout.PREFERRED_SIZE, 70, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                        .addComponent(jLabel47, javax.swing.GroupLayout.PREFERRED_SIZE, 125, javax.swing.GroupLayout.PREFERRED_SIZE))))
                            .addGroup(jPanel2Layout.createSequentialGroup()
                                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jLabel66, javax.swing.GroupLayout.PREFERRED_SIZE, 145, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(jLabel65, javax.swing.GroupLayout.PREFERRED_SIZE, 145, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(txtHdl, javax.swing.GroupLayout.PREFERRED_SIZE, 70, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(txtLdl, javax.swing.GroupLayout.PREFERRED_SIZE, 70, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(jLabel49, javax.swing.GroupLayout.PREFERRED_SIZE, 125, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(jPanel2Layout.createSequentialGroup()
                                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                                    .addComponent(jLabel58, javax.swing.GroupLayout.Alignment.CENTER, javax.swing.GroupLayout.PREFERRED_SIZE, 145, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(jLabel55, javax.swing.GroupLayout.Alignment.CENTER, javax.swing.GroupLayout.PREFERRED_SIZE, 145, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(jLabel56, javax.swing.GroupLayout.Alignment.CENTER, javax.swing.GroupLayout.PREFERRED_SIZE, 145, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(jLabel57, javax.swing.GroupLayout.Alignment.CENTER, javax.swing.GroupLayout.PREFERRED_SIZE, 145, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(jLabel54, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.PREFERRED_SIZE, 145, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(jLabel53, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.PREFERRED_SIZE, 145, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(jLabel60, javax.swing.GroupLayout.Alignment.CENTER, javax.swing.GroupLayout.PREFERRED_SIZE, 145, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(jLabel63, javax.swing.GroupLayout.Alignment.CENTER, javax.swing.GroupLayout.PREFERRED_SIZE, 145, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(jLabel64, javax.swing.GroupLayout.Alignment.CENTER, javax.swing.GroupLayout.PREFERRED_SIZE, 145, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addGroup(jPanel2Layout.createSequentialGroup()
                                        .addComponent(txtBetaLipoprotein, javax.swing.GroupLayout.PREFERRED_SIZE, 70, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                        .addComponent(jLabel52, javax.swing.GroupLayout.PREFERRED_SIZE, 125, javax.swing.GroupLayout.PREFERRED_SIZE))
                                    .addGroup(jPanel2Layout.createSequentialGroup()
                                        .addComponent(txtUreum, javax.swing.GroupLayout.PREFERRED_SIZE, 70, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                        .addComponent(jLabel68, javax.swing.GroupLayout.PREFERRED_SIZE, 125, javax.swing.GroupLayout.PREFERRED_SIZE))
                                    .addGroup(jPanel2Layout.createSequentialGroup()
                                        .addComponent(txtKreatinin, javax.swing.GroupLayout.PREFERRED_SIZE, 70, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                        .addComponent(jLabel69, javax.swing.GroupLayout.PREFERRED_SIZE, 125, javax.swing.GroupLayout.PREFERRED_SIZE))
                                    .addGroup(jPanel2Layout.createSequentialGroup()
                                        .addComponent(txtAsamUrat, javax.swing.GroupLayout.PREFERRED_SIZE, 70, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                        .addComponent(jLabel70, javax.swing.GroupLayout.PREFERRED_SIZE, 125, javax.swing.GroupLayout.PREFERRED_SIZE))
                                    .addGroup(jPanel2Layout.createSequentialGroup()
                                        .addComponent(txtCa, javax.swing.GroupLayout.PREFERRED_SIZE, 70, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                        .addComponent(jLabel71, javax.swing.GroupLayout.PREFERRED_SIZE, 125, javax.swing.GroupLayout.PREFERRED_SIZE))
                                    .addGroup(jPanel2Layout.createSequentialGroup()
                                        .addComponent(txtP, javax.swing.GroupLayout.PREFERRED_SIZE, 70, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                        .addComponent(jLabel72, javax.swing.GroupLayout.PREFERRED_SIZE, 125, javax.swing.GroupLayout.PREFERRED_SIZE))
                                    .addGroup(jPanel2Layout.createSequentialGroup()
                                        .addComponent(txtNa, javax.swing.GroupLayout.PREFERRED_SIZE, 70, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                        .addComponent(jLabel73, javax.swing.GroupLayout.PREFERRED_SIZE, 125, javax.swing.GroupLayout.PREFERRED_SIZE))
                                    .addGroup(jPanel2Layout.createSequentialGroup()
                                        .addComponent(txtK, javax.swing.GroupLayout.PREFERRED_SIZE, 70, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                        .addComponent(jLabel74, javax.swing.GroupLayout.PREFERRED_SIZE, 125, javax.swing.GroupLayout.PREFERRED_SIZE))
                                    .addGroup(jPanel2Layout.createSequentialGroup()
                                        .addComponent(txtCl, javax.swing.GroupLayout.PREFERRED_SIZE, 70, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                        .addComponent(jLabel75, javax.swing.GroupLayout.PREFERRED_SIZE, 125, javax.swing.GroupLayout.PREFERRED_SIZE))))
                            .addGroup(jPanel2Layout.createSequentialGroup()
                                .addComponent(jLabel67, javax.swing.GroupLayout.PREFERRED_SIZE, 145, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(txtTrigliserida, javax.swing.GroupLayout.PREFERRED_SIZE, 70, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(jLabel51, javax.swing.GroupLayout.PREFERRED_SIZE, 125, javax.swing.GroupLayout.PREFERRED_SIZE)))
                        .addContainerGap(115, Short.MAX_VALUE))
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addComponent(sv_kimia1, javax.swing.GroupLayout.PREFERRED_SIZE, 97, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(cn_kimia2, javax.swing.GroupLayout.PREFERRED_SIZE, 108, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addContainerGap())))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel6)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel59, javax.swing.GroupLayout.PREFERRED_SIZE, 4, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.CENTER)
                    .addComponent(jLabel7, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel22, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel23, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel39, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel42, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel43, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.CENTER)
                    .addComponent(jLabel24, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel8, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtBilirubinTotal, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel38, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtTTT, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel44, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel9, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtBilirubinDirek, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel25, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel40, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel45, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtKunkel, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel10, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtBilirubinIndirek, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel26, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel41, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtLipidaTotal, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel46, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.CENTER)
                    .addComponent(jLabel28, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel11, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtIndeksIkterus, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel48, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtKolesterolTotal, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel47, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.CENTER)
                            .addComponent(jLabel27, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(txtFosfataseAlkali, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel12, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.CENTER)
                            .addComponent(jLabel13, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(txtFosfatAsamTotal, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel29, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.CENTER)
                            .addComponent(jLabel30, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(txtProteinTotal, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel14, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel16, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(txtAlbumin, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel31, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(txtGlobulin, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel33, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel15, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel17, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(txtElektroAlbumin, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel32, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel2Layout.createSequentialGroup()
                                .addGap(4, 4, 4)
                                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                    .addComponent(jLabel18, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(txtAlfa1Globulin, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)))
                            .addGroup(jPanel2Layout.createSequentialGroup()
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(jLabel34, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel20, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(txtAlfa2Globulin, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel35, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel19, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(txtBetaGlobulin, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel36, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel21, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(txtGamaGlobulin, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel37, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel61, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(txtRetensiBSP, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel62, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addGroup(jPanel2Layout.createSequentialGroup()
                                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jLabel65, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(txtHdl, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                    .addComponent(jLabel66, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(txtLdl, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)))
                            .addComponent(jLabel49))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel67, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(txtTrigliserida, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel51, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel54, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(txtBetaLipoprotein, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel52, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel53, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(txtUreum, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel68, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel57, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(txtKreatinin, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel69, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel56, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(txtAsamUrat, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel70, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel55, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(txtCa, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel71, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel58, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(txtP, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel72, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel60, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(txtNa, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel73, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel63, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(txtK, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel74, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel64, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(txtCl, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel75, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE))))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 11, Short.MAX_VALUE)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(cn_kimia2, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(sv_kimia1, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap())
        );

        javax.swing.GroupLayout KIMIA1Layout = new javax.swing.GroupLayout(KIMIA1);
        KIMIA1.setLayout(KIMIA1Layout);
        KIMIA1Layout.setHorizontalGroup(
            KIMIA1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        KIMIA1Layout.setVerticalGroup(
            KIMIA1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(KIMIA1Layout.createSequentialGroup()
                .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
        );

        TabHasil.addTab("KIMIA 1", KIMIA1);

        KIMIA2.setBackground(new java.awt.Color(255, 255, 255));

        jPanel11.setBackground(new java.awt.Color(255, 255, 255));

        jLabel358.setBackground(new java.awt.Color(153, 0, 255));
        jLabel358.setFont(new java.awt.Font("Georgia", 1, 24)); // NOI18N
        jLabel358.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel358.setText("HASIL PEMERIKSAAN KIMIA II");

        jLabel422.setBackground(new java.awt.Color(153, 0, 255));
        jLabel422.setFont(new java.awt.Font("Georgia", 0, 12)); // NOI18N
        jLabel422.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel422.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0), 2));

        jLabel359.setFont(new java.awt.Font("Georgia", 1, 14)); // NOI18N
        jLabel359.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel359.setText("Gula Darah");
        jLabel359.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0), 2));

        jLabel360.setFont(new java.awt.Font("Georgia", 1, 14)); // NOI18N
        jLabel360.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel360.setText("<html>\nDarah<br>[mg/dl]\n</html>");
        jLabel360.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0), 2));

        jLabel362.setFont(new java.awt.Font("Georgia", 1, 14)); // NOI18N
        jLabel362.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel362.setText("<html> Urine </html>");
        jLabel362.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        jLabel363.setFont(new java.awt.Font("Georgia", 1, 14)); // NOI18N
        jLabel363.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel363.setText(" Reduksi");
        jLabel363.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        jLabel364.setFont(new java.awt.Font("Georgia", 1, 14)); // NOI18N
        jLabel364.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel364.setText("bd keton");
        jLabel364.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        jLabel361.setFont(new java.awt.Font("Georgia", 0, 12)); // NOI18N
        jLabel361.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel361.setText("<html> Puasa [N 80-110 mg/dl] </html>");
        jLabel361.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        jLabel365.setFont(new java.awt.Font("Georgia", 0, 12)); // NOI18N
        jLabel365.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel365.setText("<html> &nbsp;Postprandial [N : 140] </html>");
        jLabel365.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        jLabel366.setFont(new java.awt.Font("Georgia", 0, 12)); // NOI18N
        jLabel366.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel366.setText("<html> Kurva harian : Puasa </html>");
        jLabel366.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        jLabel367.setFont(new java.awt.Font("Georgia", 0, 12)); // NOI18N
        jLabel367.setHorizontalAlignment(javax.swing.SwingConstants.TRAILING);
        jLabel367.setText("<html>pk. 11.00&nbsp;</html>");
        jLabel367.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        jLabel368.setFont(new java.awt.Font("Georgia", 0, 12)); // NOI18N
        jLabel368.setHorizontalAlignment(javax.swing.SwingConstants.TRAILING);
        jLabel368.setText("<html> pk. 16.00&nbsp;</html>");
        jLabel368.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        jLabel369.setFont(new java.awt.Font("Georgia", 0, 12)); // NOI18N
        jLabel369.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel369.setText("<html> Kurva toleransi puasa </html>");
        jLabel369.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        jLabel370.setFont(new java.awt.Font("Georgia", 0, 12)); // NOI18N
        jLabel370.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel370.setText("<html> Setelah 1 jam </html>");
        jLabel370.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        jLabel371.setFont(new java.awt.Font("Georgia", 0, 12)); // NOI18N
        jLabel371.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel371.setText("<html> 1/2 jam </html>");
        jLabel371.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        jLabel372.setFont(new java.awt.Font("Georgia", 0, 12)); // NOI18N
        jLabel372.setHorizontalAlignment(javax.swing.SwingConstants.TRAILING);
        jLabel372.setText("2  jam ");
        jLabel372.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        jLabel373.setFont(new java.awt.Font("Georgia", 0, 12)); // NOI18N
        jLabel373.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel373.setText("<html> 1 jam </html>");
        jLabel373.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        jLabel374.setFont(new java.awt.Font("Georgia", 0, 12)); // NOI18N
        jLabel374.setHorizontalAlignment(javax.swing.SwingConstants.TRAILING);
        jLabel374.setText("3 jam ");
        jLabel374.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        jLabel375.setFont(new java.awt.Font("Georgia", 0, 12)); // NOI18N
        jLabel375.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel375.setText("<html> 1.5 jam </html>");
        jLabel375.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        jLabel376.setFont(new java.awt.Font("Georgia", 0, 12)); // NOI18N
        jLabel376.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel376.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        jLabel377.setFont(new java.awt.Font("Georgia", 0, 12)); // NOI18N
        jLabel377.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel377.setText("<html> 2 jam </html>");
        jLabel377.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        txtPuasa.setFont(new java.awt.Font("Georgia", 0, 12)); // NOI18N
        txtPuasa.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        txtPostprandial.setFont(new java.awt.Font("Georgia", 0, 12)); // NOI18N
        txtPostprandial.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        txtKurvaPuasa.setFont(new java.awt.Font("Georgia", 0, 12)); // NOI18N
        txtKurvaPuasa.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        txtPk11.setFont(new java.awt.Font("Georgia", 0, 12)); // NOI18N
        txtPk11.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        txtPk16.setFont(new java.awt.Font("Georgia", 0, 12)); // NOI18N
        txtPk16.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        txtToleransi.setFont(new java.awt.Font("Georgia", 0, 12)); // NOI18N
        txtToleransi.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        txt1Jam.setFont(new java.awt.Font("Georgia", 0, 12)); // NOI18N
        txt1Jam.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        txt2Jam.setFont(new java.awt.Font("Georgia", 0, 12)); // NOI18N
        txt2Jam.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        txt3Jam.setFont(new java.awt.Font("Georgia", 0, 12)); // NOI18N
        txt3Jam.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        txt2Jam1_5.setFont(new java.awt.Font("Georgia", 0, 12)); // NOI18N
        txt2Jam1_5.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        cbReduksi_puasa.setFont(new java.awt.Font("Georgia", 0, 12)); // NOI18N
        cbReduksi_puasa.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { " ", "[-]/Neg", "[+]/Pos", "[++]/Pos", "[+++]/Pos", " " }));

        cbBdKeton_puasa.setFont(new java.awt.Font("Georgia", 0, 12)); // NOI18N
        cbBdKeton_puasa.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { " ", "[-]/Neg", "[+]/Pos", "[++]/Pos", "[+++]/Pos", " " }));

        cbReduksi_post.setFont(new java.awt.Font("Georgia", 0, 12)); // NOI18N
        cbReduksi_post.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { " ", "[-]/Neg", "[+]/Pos", "[++]/Pos", "[+++]/Pos", " " }));

        cbBdKeton_post.setFont(new java.awt.Font("Georgia", 0, 12)); // NOI18N
        cbBdKeton_post.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { " ", "[-]/Neg", "[+]/Pos", "[++]/Pos", "[+++]/Pos", " " }));

        cbReduksi_sewaktu.setFont(new java.awt.Font("Georgia", 0, 12)); // NOI18N
        cbReduksi_sewaktu.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { " ", "[-]/Neg", "[+]/Pos", "[++]/Pos", "[+++]/Pos", " " }));

        cbBdKeton_sewaktu.setFont(new java.awt.Font("Georgia", 0, 12)); // NOI18N
        cbBdKeton_sewaktu.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { " ", "[-]/Neg", "[+]/Pos", "[++]/Pos", "[+++]/Pos", " " }));

        jLabel378.setFont(new java.awt.Font("Georgia", 1, 14)); // NOI18N
        jLabel378.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel378.setText(" ENZIM              Cara Kinetik [optimised UV] 37 Cel\n");
        jLabel378.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0), 2));

        jLabel379.setFont(new java.awt.Font("Georgia", 0, 12)); // NOI18N
        jLabel379.setText("<html>&nbsp;AST [SGOT] </html>");
        jLabel379.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        txtAST.setFont(new java.awt.Font("Georgia", 0, 12)); // NOI18N
        txtAST.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        jLabel380.setFont(new java.awt.Font("Georgia", 0, 12)); // NOI18N
        jLabel380.setText(" <37 u/l [Laki] <31 [Per] ");
        jLabel380.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        jLabel381.setFont(new java.awt.Font("Georgia", 0, 12)); // NOI18N
        jLabel381.setText("<html>&nbsp; ALT [SGPT] </html>");
        jLabel381.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        txtALT.setFont(new java.awt.Font("Georgia", 0, 12)); // NOI18N
        txtALT.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        jLabel382.setFont(new java.awt.Font("Georgia", 0, 12)); // NOI18N
        jLabel382.setText(" <42 u/l [Laki] <32 [Per] ");
        jLabel382.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        jLabel383.setFont(new java.awt.Font("Georgia", 0, 12)); // NOI18N
        jLabel383.setText(" LDH");
        jLabel383.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        txtLDH.setFont(new java.awt.Font("Georgia", 0, 12)); // NOI18N
        txtLDH.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        jLabel384.setFont(new java.awt.Font("Georgia", 0, 12)); // NOI18N
        jLabel384.setText(" 120 - 240 u/l");
        jLabel384.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        jLabel385.setFont(new java.awt.Font("Georgia", 0, 12)); // NOI18N
        jLabel385.setText(" 55 - 140 u/l");
        jLabel385.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        jLabel386.setFont(new java.awt.Font("Georgia", 0, 12)); // NOI18N
        jLabel386.setText(" Alfa HBDH");
        jLabel386.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        txtAlfaHBDH.setFont(new java.awt.Font("Georgia", 0, 12)); // NOI18N
        txtAlfaHBDH.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        jLabel387.setFont(new java.awt.Font("Georgia", 0, 12)); // NOI18N
        jLabel387.setText("<html>&nbsp;Glycosylated Hemaglobin [HbA1] : </html>");
        jLabel387.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        txtHbA1c.setFont(new java.awt.Font("Georgia", 0, 12)); // NOI18N
        txtHbA1c.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        jLabel388.setFont(new java.awt.Font("Georgia", 0, 12)); // NOI18N
        jLabel388.setText(" %[N : 5-9]");
        jLabel388.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        jLabel389.setFont(new java.awt.Font("Georgia", 0, 12)); // NOI18N
        jLabel389.setText("<html>&nbsp;Creatinine Clearance [CCT] </html>");
        jLabel389.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        txtCCT.setFont(new java.awt.Font("Georgia", 0, 12)); // NOI18N
        txtCCT.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        jLabel390.setFont(new java.awt.Font("Georgia", 0, 12)); // NOI18N
        jLabel390.setText(" ml/menit [N:97-137] ");
        jLabel390.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        jLabel391.setFont(new java.awt.Font("Georgia", 0, 12)); // NOI18N
        jLabel391.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel391.setText("Kreatinin darah");
        jLabel391.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        txtKreatininDarah.setFont(new java.awt.Font("Georgia", 0, 12)); // NOI18N
        txtKreatininDarah.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        jLabel392.setFont(new java.awt.Font("Georgia", 0, 12)); // NOI18N
        jLabel392.setText(" mg/dl [N:0.5-1.5]");
        jLabel392.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        jLabel393.setFont(new java.awt.Font("Georgia", 0, 12)); // NOI18N
        jLabel393.setText(" mg/dl");
        jLabel393.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        jLabel394.setFont(new java.awt.Font("Georgia", 0, 12)); // NOI18N
        jLabel394.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel394.setText("Kreatine urine");
        jLabel394.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        txtKreatininUrin.setFont(new java.awt.Font("Georgia", 0, 12)); // NOI18N
        txtKreatininUrin.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        jLabel395.setFont(new java.awt.Font("Georgia", 0, 12)); // NOI18N
        jLabel395.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel395.setText("<html> volum urin </html>");
        jLabel395.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        txtVolumUrin.setFont(new java.awt.Font("Georgia", 0, 12)); // NOI18N
        txtVolumUrin.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        jLabel396.setFont(new java.awt.Font("Georgia", 0, 12)); // NOI18N
        jLabel396.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel396.setText("ml/");
        jLabel396.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        jLabel397.setFont(new java.awt.Font("Georgia", 0, 12)); // NOI18N
        jLabel397.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel397.setText("<html> tinggi badan </html>");
        jLabel397.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        txtTinggiBadan.setFont(new java.awt.Font("Georgia", 0, 12)); // NOI18N
        txtTinggiBadan.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        jLabel398.setFont(new java.awt.Font("Georgia", 0, 12)); // NOI18N
        jLabel398.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel398.setText("Urea Clearance [Cs/Cm]");
        jLabel398.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        txtUreaClearance.setFont(new java.awt.Font("Georgia", 0, 12)); // NOI18N
        txtUreaClearance.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        jLabel399.setFont(new java.awt.Font("Georgia", 0, 12)); // NOI18N
        jLabel399.setText(" %[N : 70-110]");
        jLabel399.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        jLabel400.setFont(new java.awt.Font("Georgia", 0, 12)); // NOI18N
        jLabel400.setText(" mg/dl [N : 20-40]");
        jLabel400.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        jLabel401.setFont(new java.awt.Font("Georgia", 0, 12)); // NOI18N
        jLabel401.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel401.setText("Ureum darah");
        jLabel401.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        txtUreumDarah.setFont(new java.awt.Font("Georgia", 0, 12)); // NOI18N
        txtUreumDarah.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        txtWaktuUrin.setFont(new java.awt.Font("Georgia", 0, 12)); // NOI18N
        txtWaktuUrin.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        jLabel402.setFont(new java.awt.Font("Georgia", 0, 12)); // NOI18N
        jLabel402.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel402.setText("jam");
        jLabel402.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        jLabel403.setFont(new java.awt.Font("Georgia", 0, 12)); // NOI18N
        jLabel403.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel403.setText(" cm, brt ");
        jLabel403.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        txtBeratBadan.setFont(new java.awt.Font("Georgia", 0, 12)); // NOI18N
        txtBeratBadan.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        jLabel404.setFont(new java.awt.Font("Georgia", 0, 12)); // NOI18N
        jLabel404.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel404.setText("kg");
        jLabel404.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        jLabel405.setFont(new java.awt.Font("Georgia", 0, 12)); // NOI18N
        jLabel405.setText(" mg/dl");
        jLabel405.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        jLabel406.setFont(new java.awt.Font("Georgia", 0, 12)); // NOI18N
        jLabel406.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel406.setText("Ureum Urine");
        jLabel406.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        txtUreumUrin.setFont(new java.awt.Font("Georgia", 0, 12)); // NOI18N
        txtUreumUrin.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        jLabel409.setFont(new java.awt.Font("Georgia", 0, 12)); // NOI18N
        jLabel409.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel409.setText("<html> volum urin </html>");
        jLabel409.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        txtVolumUrin2.setFont(new java.awt.Font("Georgia", 0, 12)); // NOI18N
        txtVolumUrin2.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        jLabel410.setFont(new java.awt.Font("Georgia", 0, 12)); // NOI18N
        jLabel410.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel410.setText("ml/");
        jLabel410.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        jLabel411.setFont(new java.awt.Font("Georgia", 0, 12)); // NOI18N
        jLabel411.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel411.setText("<html> tinggi badan </html>");
        jLabel411.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        txtTinggiBadan2.setFont(new java.awt.Font("Georgia", 0, 12)); // NOI18N
        txtTinggiBadan2.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        txtWaktuUrin2.setFont(new java.awt.Font("Georgia", 0, 12)); // NOI18N
        txtWaktuUrin2.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        jLabel412.setFont(new java.awt.Font("Georgia", 0, 12)); // NOI18N
        jLabel412.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel412.setText("jam");
        jLabel412.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        jLabel413.setFont(new java.awt.Font("Georgia", 0, 12)); // NOI18N
        jLabel413.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel413.setText(" cm, brt ");
        jLabel413.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        txtBeratBadan2.setFont(new java.awt.Font("Georgia", 0, 12)); // NOI18N
        txtBeratBadan2.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        jLabel414.setFont(new java.awt.Font("Georgia", 0, 12)); // NOI18N
        jLabel414.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel414.setText("kg");
        jLabel414.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        jLabel415.setFont(new java.awt.Font("Georgia", 1, 14)); // NOI18N
        jLabel415.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel415.setText(" ENZIM         Cara Kinetik [optimised UV] 25 Cel");
        jLabel415.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0), 2));

        jLabel416.setFont(new java.awt.Font("Georgia", 0, 12)); // NOI18N
        jLabel416.setText("<html>&nbsp;80 u/l [Laki] <br>&nbsp;70 u/l [Per] </html>");
        jLabel416.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        jLabel417.setFont(new java.awt.Font("Georgia", 0, 12)); // NOI18N
        jLabel417.setText(" CK [CPK]");
        jLabel417.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        txtCK.setFont(new java.awt.Font("Georgia", 0, 12)); // NOI18N
        txtCK.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        jLabel418.setFont(new java.awt.Font("Georgia", 0, 12)); // NOI18N
        jLabel418.setText("<html>&nbsp;28 u/l [Laki] <br>&nbsp;18 u/l [Per] </html>");
        jLabel418.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        jLabel419.setFont(new java.awt.Font("Georgia", 0, 12)); // NOI18N
        jLabel419.setText(" Gama GT ");
        jLabel419.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        txtGamaGT.setFont(new java.awt.Font("Georgia", 0, 12)); // NOI18N
        txtGamaGT.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        jLabel420.setFont(new java.awt.Font("Georgia", 0, 12)); // NOI18N
        jLabel420.setText(" CHE [cholin estetara]");
        jLabel420.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        txtCHE.setFont(new java.awt.Font("Georgia", 0, 12)); // NOI18N
        txtCHE.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        jLabel421.setFont(new java.awt.Font("Georgia", 0, 12)); // NOI18N
        jLabel421.setText(" 3-9 k -u/l");
        jLabel421.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        sv_kimia2.setBackground(new java.awt.Color(0, 255, 0));
        sv_kimia2.setFont(new java.awt.Font("Georgia", 1, 14)); // NOI18N
        sv_kimia2.setText("SAVE");
        sv_kimia2.setBorder(javax.swing.BorderFactory.createEtchedBorder());
        sv_kimia2.setBorderPainted(false);
        sv_kimia2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                sv_kimia2ActionPerformed(evt);
            }
        });

        cn_kimia3.setBackground(new java.awt.Color(255, 102, 102));
        cn_kimia3.setFont(new java.awt.Font("Georgia", 1, 14)); // NOI18N
        cn_kimia3.setText("CANCEL");
        cn_kimia3.setBorder(javax.swing.BorderFactory.createEtchedBorder());
        cn_kimia3.setBorderPainted(false);
        cn_kimia3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cn_kimia3ActionPerformed(evt);
            }
        });

        jLabel407.setFont(new java.awt.Font("Georgia", 0, 12)); // NOI18N
        jLabel407.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel407.setText(" Sewaktu");
        jLabel407.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        txtPostprandial1.setFont(new java.awt.Font("Georgia", 0, 12)); // NOI18N
        txtPostprandial1.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        javax.swing.GroupLayout jPanel11Layout = new javax.swing.GroupLayout(jPanel11);
        jPanel11.setLayout(jPanel11Layout);
        jPanel11Layout.setHorizontalGroup(
            jPanel11Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jLabel422, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(jPanel11Layout.createSequentialGroup()
                .addContainerGap(75, Short.MAX_VALUE)
                .addGroup(jPanel11Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel11Layout.createSequentialGroup()
                        .addComponent(jLabel383, javax.swing.GroupLayout.PREFERRED_SIZE, 138, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(txtLDH, javax.swing.GroupLayout.PREFERRED_SIZE, 91, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jLabel384, javax.swing.GroupLayout.PREFERRED_SIZE, 158, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel11Layout.createSequentialGroup()
                        .addComponent(jLabel381, javax.swing.GroupLayout.PREFERRED_SIZE, 138, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(txtALT, javax.swing.GroupLayout.PREFERRED_SIZE, 91, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jLabel382, javax.swing.GroupLayout.PREFERRED_SIZE, 158, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel11Layout.createSequentialGroup()
                        .addComponent(jLabel386, javax.swing.GroupLayout.PREFERRED_SIZE, 138, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(txtAlfaHBDH, javax.swing.GroupLayout.PREFERRED_SIZE, 91, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jLabel385, javax.swing.GroupLayout.PREFERRED_SIZE, 158, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(jLabel378, javax.swing.GroupLayout.PREFERRED_SIZE, 395, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(jPanel11Layout.createSequentialGroup()
                        .addComponent(sv_kimia2, javax.swing.GroupLayout.PREFERRED_SIZE, 97, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(cn_kimia3, javax.swing.GroupLayout.PREFERRED_SIZE, 108, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel11Layout.createSequentialGroup()
                        .addComponent(jLabel379, javax.swing.GroupLayout.PREFERRED_SIZE, 138, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(txtAST, javax.swing.GroupLayout.PREFERRED_SIZE, 91, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jLabel380, javax.swing.GroupLayout.PREFERRED_SIZE, 158, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel11Layout.createSequentialGroup()
                        .addGroup(jPanel11Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addGroup(jPanel11Layout.createSequentialGroup()
                                .addGroup(jPanel11Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                                    .addComponent(jLabel370, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.PREFERRED_SIZE, 89, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(jLabel372, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.PREFERRED_SIZE, 89, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addGroup(jPanel11Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jLabel373, javax.swing.GroupLayout.PREFERRED_SIZE, 66, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(jLabel371, javax.swing.GroupLayout.PREFERRED_SIZE, 66, javax.swing.GroupLayout.PREFERRED_SIZE)))
                            .addComponent(jLabel369, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 155, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel368, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 155, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(5, 5, 5)
                        .addGroup(jPanel11Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(txtToleransi, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 91, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(txt1Jam, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 91, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(txt2Jam, javax.swing.GroupLayout.PREFERRED_SIZE, 91, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(txtPk16, javax.swing.GroupLayout.PREFERRED_SIZE, 91, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addGroup(jPanel11Layout.createSequentialGroup()
                        .addGroup(jPanel11Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel11Layout.createSequentialGroup()
                                .addComponent(jLabel376, javax.swing.GroupLayout.PREFERRED_SIZE, 89, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(0, 0, 0)
                                .addComponent(jLabel377, javax.swing.GroupLayout.PREFERRED_SIZE, 66, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(jPanel11Layout.createSequentialGroup()
                                .addComponent(jLabel374, javax.swing.GroupLayout.PREFERRED_SIZE, 89, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(0, 0, 0)
                                .addComponent(jLabel375, javax.swing.GroupLayout.PREFERRED_SIZE, 66, javax.swing.GroupLayout.PREFERRED_SIZE)))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(jPanel11Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(txt2Jam1_5, javax.swing.GroupLayout.PREFERRED_SIZE, 91, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(txt3Jam, javax.swing.GroupLayout.PREFERRED_SIZE, 91, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addGroup(jPanel11Layout.createSequentialGroup()
                        .addGroup(jPanel11Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                            .addComponent(jLabel367, javax.swing.GroupLayout.PREFERRED_SIZE, 155, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel366, javax.swing.GroupLayout.PREFERRED_SIZE, 155, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel365, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.PREFERRED_SIZE, 155, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel361, javax.swing.GroupLayout.PREFERRED_SIZE, 155, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel359, javax.swing.GroupLayout.PREFERRED_SIZE, 155, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel407, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.PREFERRED_SIZE, 155, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGroup(jPanel11Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel11Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                .addGroup(jPanel11Layout.createSequentialGroup()
                                    .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                    .addGroup(jPanel11Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                        .addComponent(txtPuasa, javax.swing.GroupLayout.PREFERRED_SIZE, 91, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addComponent(jLabel360)
                                        .addComponent(txtPostprandial, javax.swing.GroupLayout.PREFERRED_SIZE, 91, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addComponent(txtPostprandial1, javax.swing.GroupLayout.PREFERRED_SIZE, 91, javax.swing.GroupLayout.PREFERRED_SIZE)))
                                .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel11Layout.createSequentialGroup()
                                    .addGap(5, 5, 5)
                                    .addComponent(txtKurvaPuasa, javax.swing.GroupLayout.PREFERRED_SIZE, 91, javax.swing.GroupLayout.PREFERRED_SIZE)))
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel11Layout.createSequentialGroup()
                                .addGap(5, 5, 5)
                                .addComponent(txtPk11, javax.swing.GroupLayout.PREFERRED_SIZE, 91, javax.swing.GroupLayout.PREFERRED_SIZE)))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(jPanel11Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel11Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                .addComponent(jLabel362, javax.swing.GroupLayout.PREFERRED_SIZE, 137, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel11Layout.createSequentialGroup()
                                    .addComponent(jLabel363, javax.swing.GroupLayout.PREFERRED_SIZE, 68, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addGap(0, 0, 0)
                                    .addComponent(jLabel364, javax.swing.GroupLayout.PREFERRED_SIZE, 69, javax.swing.GroupLayout.PREFERRED_SIZE)))
                            .addComponent(cbReduksi_puasa, javax.swing.GroupLayout.PREFERRED_SIZE, 68, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(cbReduksi_post, javax.swing.GroupLayout.PREFERRED_SIZE, 68, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(jPanel11Layout.createSequentialGroup()
                                .addGap(68, 68, 68)
                                .addGroup(jPanel11Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(cbBdKeton_puasa, javax.swing.GroupLayout.PREFERRED_SIZE, 68, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(cbBdKeton_post, javax.swing.GroupLayout.PREFERRED_SIZE, 68, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(cbBdKeton_sewaktu, javax.swing.GroupLayout.PREFERRED_SIZE, 68, javax.swing.GroupLayout.PREFERRED_SIZE)))
                            .addComponent(cbReduksi_sewaktu, javax.swing.GroupLayout.PREFERRED_SIZE, 68, javax.swing.GroupLayout.PREFERRED_SIZE))))
                .addGap(18, 119, Short.MAX_VALUE)
                .addGroup(jPanel11Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel11Layout.createSequentialGroup()
                        .addComponent(jLabel420, javax.swing.GroupLayout.PREFERRED_SIZE, 147, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(txtCHE, javax.swing.GroupLayout.PREFERRED_SIZE, 91, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jLabel421, javax.swing.GroupLayout.PREFERRED_SIZE, 140, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel11Layout.createSequentialGroup()
                        .addComponent(jLabel417, javax.swing.GroupLayout.PREFERRED_SIZE, 147, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(txtCK, javax.swing.GroupLayout.PREFERRED_SIZE, 91, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jLabel416, javax.swing.GroupLayout.PREFERRED_SIZE, 140, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel11Layout.createSequentialGroup()
                        .addComponent(jLabel419, javax.swing.GroupLayout.PREFERRED_SIZE, 147, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(txtGamaGT, javax.swing.GroupLayout.PREFERRED_SIZE, 91, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jLabel418, javax.swing.GroupLayout.PREFERRED_SIZE, 140, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel11Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                        .addGroup(jPanel11Layout.createSequentialGroup()
                            .addComponent(jLabel406, javax.swing.GroupLayout.PREFERRED_SIZE, 147, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                            .addComponent(txtUreumUrin, javax.swing.GroupLayout.PREFERRED_SIZE, 91, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                            .addComponent(jLabel405, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                        .addGroup(jPanel11Layout.createSequentialGroup()
                            .addComponent(jLabel394, javax.swing.GroupLayout.PREFERRED_SIZE, 147, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                            .addComponent(txtKreatininUrin, javax.swing.GroupLayout.PREFERRED_SIZE, 91, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                            .addComponent(jLabel393, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                        .addGroup(jPanel11Layout.createSequentialGroup()
                            .addComponent(jLabel391, javax.swing.GroupLayout.PREFERRED_SIZE, 147, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                            .addComponent(txtKreatininDarah, javax.swing.GroupLayout.PREFERRED_SIZE, 91, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                            .addComponent(jLabel392, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                        .addGroup(jPanel11Layout.createSequentialGroup()
                            .addComponent(jLabel389, javax.swing.GroupLayout.PREFERRED_SIZE, 147, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                            .addComponent(txtCCT, javax.swing.GroupLayout.PREFERRED_SIZE, 91, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                            .addComponent(jLabel390, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                        .addGroup(jPanel11Layout.createSequentialGroup()
                            .addComponent(jLabel387, javax.swing.GroupLayout.PREFERRED_SIZE, 191, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                            .addComponent(txtHbA1c, javax.swing.GroupLayout.PREFERRED_SIZE, 91, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                            .addComponent(jLabel388, javax.swing.GroupLayout.PREFERRED_SIZE, 95, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGroup(jPanel11Layout.createSequentialGroup()
                            .addComponent(jLabel401, javax.swing.GroupLayout.PREFERRED_SIZE, 147, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                            .addComponent(txtUreumDarah, javax.swing.GroupLayout.PREFERRED_SIZE, 91, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                            .addComponent(jLabel400, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                        .addGroup(jPanel11Layout.createSequentialGroup()
                            .addComponent(jLabel398, javax.swing.GroupLayout.PREFERRED_SIZE, 147, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                            .addComponent(txtUreaClearance, javax.swing.GroupLayout.PREFERRED_SIZE, 91, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                            .addComponent(jLabel399, javax.swing.GroupLayout.PREFERRED_SIZE, 139, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGroup(jPanel11Layout.createSequentialGroup()
                            .addGroup(jPanel11Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                .addGroup(jPanel11Layout.createSequentialGroup()
                                    .addComponent(jLabel395, javax.swing.GroupLayout.PREFERRED_SIZE, 147, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                    .addComponent(txtVolumUrin, javax.swing.GroupLayout.PREFERRED_SIZE, 91, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                    .addComponent(jLabel396, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                    .addComponent(txtWaktuUrin, javax.swing.GroupLayout.PREFERRED_SIZE, 56, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addGroup(javax.swing.GroupLayout.Alignment.LEADING, jPanel11Layout.createSequentialGroup()
                                    .addComponent(jLabel397, javax.swing.GroupLayout.PREFERRED_SIZE, 147, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                    .addComponent(txtTinggiBadan, javax.swing.GroupLayout.PREFERRED_SIZE, 91, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                    .addComponent(jLabel403)
                                    .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                    .addComponent(txtBeratBadan, javax.swing.GroupLayout.PREFERRED_SIZE, 42, javax.swing.GroupLayout.PREFERRED_SIZE)))
                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                            .addGroup(jPanel11Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                .addGroup(jPanel11Layout.createSequentialGroup()
                                    .addGap(0, 0, Short.MAX_VALUE)
                                    .addComponent(jLabel402, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addComponent(jLabel404, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))))
                    .addGroup(jPanel11Layout.createSequentialGroup()
                        .addComponent(jLabel409, javax.swing.GroupLayout.PREFERRED_SIZE, 147, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(txtVolumUrin2, javax.swing.GroupLayout.PREFERRED_SIZE, 91, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jLabel410, javax.swing.GroupLayout.PREFERRED_SIZE, 31, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(txtWaktuUrin2, javax.swing.GroupLayout.PREFERRED_SIZE, 56, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jLabel412, javax.swing.GroupLayout.PREFERRED_SIZE, 44, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel11Layout.createSequentialGroup()
                        .addComponent(jLabel411, javax.swing.GroupLayout.PREFERRED_SIZE, 147, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(txtTinggiBadan2, javax.swing.GroupLayout.PREFERRED_SIZE, 91, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jLabel413)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(txtBeratBadan2, javax.swing.GroupLayout.PREFERRED_SIZE, 42, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jLabel414, javax.swing.GroupLayout.PREFERRED_SIZE, 39, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(jLabel415, javax.swing.GroupLayout.PREFERRED_SIZE, 386, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(74, Short.MAX_VALUE))
            .addComponent(jLabel358, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        jPanel11Layout.setVerticalGroup(
            jPanel11Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel11Layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jLabel358)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel422, javax.swing.GroupLayout.PREFERRED_SIZE, 4, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addGroup(jPanel11Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel11Layout.createSequentialGroup()
                        .addGroup(jPanel11Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel11Layout.createSequentialGroup()
                                .addGroup(jPanel11Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                    .addComponent(jLabel360)
                                    .addComponent(jLabel359, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 42, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addGroup(jPanel11Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                    .addGroup(jPanel11Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                        .addComponent(txtPuasa, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addComponent(cbReduksi_puasa, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addComponent(cbBdKeton_puasa, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE))
                                    .addComponent(jLabel361, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addGroup(jPanel11Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                    .addComponent(jLabel365, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(txtPostprandial, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(cbReduksi_post, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(cbBdKeton_post, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addGroup(jPanel11Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                    .addComponent(jLabel407, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(txtPostprandial1, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(cbReduksi_sewaktu, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(cbBdKeton_sewaktu, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addGroup(jPanel11Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                    .addComponent(jLabel366, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(txtKurvaPuasa, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)))
                            .addGroup(jPanel11Layout.createSequentialGroup()
                                .addComponent(jLabel362, javax.swing.GroupLayout.PREFERRED_SIZE, 21, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(0, 0, 0)
                                .addGroup(jPanel11Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                    .addComponent(jLabel363, javax.swing.GroupLayout.PREFERRED_SIZE, 21, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(jLabel364, javax.swing.GroupLayout.PREFERRED_SIZE, 21, javax.swing.GroupLayout.PREFERRED_SIZE))))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addGroup(jPanel11Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel367, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(txtPk11, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(jPanel11Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel368, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(txtPk16, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(jPanel11Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel369, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(txtToleransi, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(jPanel11Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel370, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(jPanel11Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                .addComponent(jLabel371, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(txt1Jam, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(jPanel11Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel11Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                .addComponent(jLabel372, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(jLabel373, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addComponent(txt2Jam, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(jPanel11Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel374, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel375, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(txt3Jam, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(jPanel11Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel376, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel377, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(txt2Jam1_5, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addGroup(jPanel11Layout.createSequentialGroup()
                        .addGroup(jPanel11Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel387, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel11Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                .addComponent(txtHbA1c, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(jLabel388, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(jPanel11Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel389, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(jPanel11Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                .addComponent(txtCCT, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(jLabel390, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(jPanel11Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel391, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(jPanel11Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                .addComponent(txtKreatininDarah, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(jLabel392, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(jPanel11Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel394, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(txtKreatininUrin, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel393, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(jPanel11Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel395, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(jPanel11Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                .addComponent(txtVolumUrin, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(jLabel396, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(txtWaktuUrin, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(jLabel402, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(jPanel11Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel397, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(jPanel11Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                .addComponent(txtTinggiBadan, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(jLabel403, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(txtBeratBadan, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(jLabel404, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(jPanel11Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel398, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(txtUreaClearance, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel399, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(jPanel11Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel401, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(txtUreumDarah, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel400, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(jPanel11Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel406, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(txtUreumUrin, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel405, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(jPanel11Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel409, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(txtVolumUrin2, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel410, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(txtWaktuUrin2, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel412, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(jPanel11Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel411, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(jPanel11Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                .addComponent(txtTinggiBadan2, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(jLabel413, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(txtBeratBadan2, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(jLabel414, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)))))
                .addGap(5, 5, 5)
                .addGroup(jPanel11Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel11Layout.createSequentialGroup()
                        .addGroup(jPanel11Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel378, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel415, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(jPanel11Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(txtAST, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel380, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel379, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(jPanel11Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel381, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(jPanel11Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                .addComponent(txtALT, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(jLabel382, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(jPanel11Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel383, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(jPanel11Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                .addComponent(txtLDH, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(jLabel384, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(jPanel11Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel386, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(txtAlfaHBDH, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel385, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(18, 18, 18)
                        .addGroup(jPanel11Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(cn_kimia3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(sv_kimia2, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addGroup(jPanel11Layout.createSequentialGroup()
                        .addGap(44, 44, 44)
                        .addGroup(jPanel11Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(jLabel416, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(jPanel11Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                .addComponent(txtCK, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(jLabel417, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(jPanel11Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(jLabel418, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(jPanel11Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                .addComponent(txtGamaGT, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(jLabel419, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(jPanel11Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel420, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(txtCHE, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel421, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE))))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout KIMIA2Layout = new javax.swing.GroupLayout(KIMIA2);
        KIMIA2.setLayout(KIMIA2Layout);
        KIMIA2Layout.setHorizontalGroup(
            KIMIA2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel11, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        KIMIA2Layout.setVerticalGroup(
            KIMIA2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(KIMIA2Layout.createSequentialGroup()
                .addComponent(jPanel11, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
        );

        TabHasil.addTab("KIMIA 2", KIMIA2);

        TINJA.setBackground(new java.awt.Color(255, 255, 255));

        jPanel8.setBackground(new java.awt.Color(255, 255, 255));

        jLabel293.setBackground(new java.awt.Color(255, 255, 255));
        jLabel293.setFont(new java.awt.Font("Georgia", 1, 24)); // NOI18N
        jLabel293.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel293.setText("HASIL PEMERIKSAAN TINJA");

        jLabel318.setBackground(new java.awt.Color(255, 255, 255));
        jLabel318.setFont(new java.awt.Font("Georgia", 0, 14)); // NOI18N
        jLabel318.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0), 2));

        jLabel294.setBackground(new java.awt.Color(255, 255, 255));
        jLabel294.setFont(new java.awt.Font("Georgia", 1, 14)); // NOI18N
        jLabel294.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel294.setText("RUTIN");

        jLabel295.setBackground(new java.awt.Color(255, 255, 255));
        jLabel295.setFont(new java.awt.Font("Georgia", 0, 14)); // NOI18N
        jLabel295.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel295.setText("Warna");
        jLabel295.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        jLabel296.setBackground(new java.awt.Color(255, 255, 255));
        jLabel296.setFont(new java.awt.Font("Georgia", 0, 14)); // NOI18N
        jLabel296.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel296.setText("Konsistensi");
        jLabel296.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        jLabel297.setBackground(new java.awt.Color(255, 255, 255));
        jLabel297.setFont(new java.awt.Font("Georgia", 0, 14)); // NOI18N
        jLabel297.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel297.setText("Lendir");
        jLabel297.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        jLabel298.setBackground(new java.awt.Color(255, 255, 255));
        jLabel298.setFont(new java.awt.Font("Georgia", 0, 14)); // NOI18N
        jLabel298.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel298.setText("Darah");
        jLabel298.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        jLabel299.setBackground(new java.awt.Color(255, 255, 255));
        jLabel299.setFont(new java.awt.Font("Georgia", 0, 14)); // NOI18N
        jLabel299.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel299.setText("Nanah");
        jLabel299.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        jLabel300.setBackground(new java.awt.Color(255, 255, 255));
        jLabel300.setFont(new java.awt.Font("Georgia", 1, 14)); // NOI18N
        jLabel300.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel300.setText("MAKROSKOPI");

        TWarna.setFont(new java.awt.Font("Georgia", 0, 14)); // NOI18N
        TWarna.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        TKonsistensi.setFont(new java.awt.Font("Georgia", 0, 14)); // NOI18N
        TKonsistensi.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { " ", "Encer", "Lembek", "Padat" }));

        TLendirN.setBackground(new java.awt.Color(255, 255, 255));
        groupLendir.add(TLendirN);
        TLendirN.setFont(new java.awt.Font("Georgia", 0, 14)); // NOI18N
        TLendirN.setText("Neg");

        TDarahN.setBackground(new java.awt.Color(255, 255, 255));
        groupDarah.add(TDarahN);
        TDarahN.setFont(new java.awt.Font("Georgia", 0, 14)); // NOI18N
        TDarahN.setText("Neg");

        TNanahN.setBackground(new java.awt.Color(255, 255, 255));
        groupNanah.add(TNanahN);
        TNanahN.setFont(new java.awt.Font("Georgia", 0, 14)); // NOI18N
        TNanahN.setText("Neg");

        TLendirP.setBackground(new java.awt.Color(255, 255, 255));
        groupLendir.add(TLendirP);
        TLendirP.setFont(new java.awt.Font("Georgia", 0, 14)); // NOI18N
        TLendirP.setText("Pos");

        TDarahP.setBackground(new java.awt.Color(255, 255, 255));
        groupDarah.add(TDarahP);
        TDarahP.setFont(new java.awt.Font("Georgia", 0, 14)); // NOI18N
        TDarahP.setText("Pos");

        TNanahP.setBackground(new java.awt.Color(255, 255, 255));
        groupNanah.add(TNanahP);
        TNanahP.setFont(new java.awt.Font("Georgia", 0, 14)); // NOI18N
        TNanahP.setText("Pos");

        jLabel301.setBackground(new java.awt.Color(255, 255, 255));
        jLabel301.setFont(new java.awt.Font("Georgia", 1, 14)); // NOI18N
        jLabel301.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel301.setText("PEMERIKSAAN");

        jLabel302.setBackground(new java.awt.Color(255, 255, 255));
        jLabel302.setFont(new java.awt.Font("Georgia", 0, 14)); // NOI18N
        jLabel302.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel302.setText(" Lekosit");
        jLabel302.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        jLabel303.setBackground(new java.awt.Color(255, 255, 255));
        jLabel303.setFont(new java.awt.Font("Georgia", 0, 14)); // NOI18N
        jLabel303.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel303.setText(" Eritrosit");
        jLabel303.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        jLabel304.setBackground(new java.awt.Color(255, 255, 255));
        jLabel304.setFont(new java.awt.Font("Georgia", 0, 14)); // NOI18N
        jLabel304.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel304.setText(" E. Coli");
        jLabel304.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        jLabel305.setBackground(new java.awt.Color(255, 255, 255));
        jLabel305.setFont(new java.awt.Font("Georgia", 0, 14)); // NOI18N
        jLabel305.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel305.setText(" E. Histolytica");
        jLabel305.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        jLabel306.setBackground(new java.awt.Color(255, 255, 255));
        jLabel306.setFont(new java.awt.Font("Georgia", 0, 14)); // NOI18N
        jLabel306.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel306.setText(" Telur cacing Ascaris");
        jLabel306.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        jLabel307.setBackground(new java.awt.Color(255, 255, 255));
        jLabel307.setFont(new java.awt.Font("Georgia", 0, 14)); // NOI18N
        jLabel307.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel307.setText(" Ankylostoma");
        jLabel307.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        jLabel308.setBackground(new java.awt.Color(255, 255, 255));
        jLabel308.setFont(new java.awt.Font("Georgia", 0, 14)); // NOI18N
        jLabel308.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel308.setText(" Trichiuris");
        jLabel308.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        jLabel309.setBackground(new java.awt.Color(255, 255, 255));
        jLabel309.setFont(new java.awt.Font("Georgia", 0, 14)); // NOI18N
        jLabel309.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel309.setText(" Lain-lain");
        jLabel309.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        TLekosit.setFont(new java.awt.Font("Georgia", 0, 14)); // NOI18N
        TLekosit.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        TEritrosit.setFont(new java.awt.Font("Georgia", 0, 14)); // NOI18N
        TEritrosit.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        TEcoliN.setBackground(new java.awt.Color(255, 255, 255));
        groupEcoli.add(TEcoliN);
        TEcoliN.setFont(new java.awt.Font("Georgia", 0, 14)); // NOI18N
        TEcoliN.setText("Neg");

        TEhistolyticaN.setBackground(new java.awt.Color(255, 255, 255));
        groupEhistolytica.add(TEhistolyticaN);
        TEhistolyticaN.setFont(new java.awt.Font("Georgia", 0, 14)); // NOI18N
        TEhistolyticaN.setText("Neg");

        TTelurcacingN.setBackground(new java.awt.Color(255, 255, 255));
        groupTelor.add(TTelurcacingN);
        TTelurcacingN.setFont(new java.awt.Font("Georgia", 0, 14)); // NOI18N
        TTelurcacingN.setText("Neg");

        TAnkylotomaN.setBackground(new java.awt.Color(255, 255, 255));
        groupAnky.add(TAnkylotomaN);
        TAnkylotomaN.setFont(new java.awt.Font("Georgia", 0, 14)); // NOI18N
        TAnkylotomaN.setText("Neg");

        TTrichiurisN.setBackground(new java.awt.Color(255, 255, 255));
        groupTrichiuris.add(TTrichiurisN);
        TTrichiurisN.setFont(new java.awt.Font("Georgia", 0, 14)); // NOI18N
        TTrichiurisN.setText("Neg");

        TLLN.setBackground(new java.awt.Color(255, 255, 255));
        groupLain.add(TLLN);
        TLLN.setFont(new java.awt.Font("Georgia", 0, 14)); // NOI18N
        TLLN.setText("Neg");

        TEcoliP.setBackground(new java.awt.Color(255, 255, 255));
        groupEcoli.add(TEcoliP);
        TEcoliP.setFont(new java.awt.Font("Georgia", 0, 14)); // NOI18N
        TEcoliP.setText("Pos");

        TEhistolyticaP.setBackground(new java.awt.Color(255, 255, 255));
        groupEhistolytica.add(TEhistolyticaP);
        TEhistolyticaP.setFont(new java.awt.Font("Georgia", 0, 14)); // NOI18N
        TEhistolyticaP.setText("Pos");

        TTelurcacingP.setBackground(new java.awt.Color(255, 255, 255));
        groupTelor.add(TTelurcacingP);
        TTelurcacingP.setFont(new java.awt.Font("Georgia", 0, 14)); // NOI18N
        TTelurcacingP.setText("Pos");

        TAnkylotomaP.setBackground(new java.awt.Color(255, 255, 255));
        groupAnky.add(TAnkylotomaP);
        TAnkylotomaP.setFont(new java.awt.Font("Georgia", 0, 14)); // NOI18N
        TAnkylotomaP.setText("Pos");

        TTrichiurisP.setBackground(new java.awt.Color(255, 255, 255));
        groupTrichiuris.add(TTrichiurisP);
        TTrichiurisP.setFont(new java.awt.Font("Georgia", 0, 14)); // NOI18N
        TTrichiurisP.setText("Pos");

        TLLP.setBackground(new java.awt.Color(255, 255, 255));
        groupLain.add(TLLP);
        TLLP.setFont(new java.awt.Font("Georgia", 0, 14)); // NOI18N
        TLLP.setText("Pos");

        jLabel310.setBackground(new java.awt.Color(255, 255, 255));
        jLabel310.setFont(new java.awt.Font("Georgia", 1, 14)); // NOI18N
        jLabel310.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel310.setText("MIKROSKOPI");

        jLabel311.setBackground(new java.awt.Color(255, 255, 255));
        jLabel311.setFont(new java.awt.Font("Georgia", 1, 14)); // NOI18N
        jLabel311.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel311.setText("PEMERIKSAAN");

        jLabel312.setBackground(new java.awt.Color(255, 255, 255));
        jLabel312.setFont(new java.awt.Font("Georgia", 1, 14)); // NOI18N
        jLabel312.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel312.setText("PENCERNAAN");

        jLabel313.setBackground(new java.awt.Color(255, 255, 255));
        jLabel313.setFont(new java.awt.Font("Georgia", 0, 14)); // NOI18N
        jLabel313.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel313.setText("Amylum");
        jLabel313.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        jLabel314.setBackground(new java.awt.Color(255, 255, 255));
        jLabel314.setFont(new java.awt.Font("Georgia", 0, 14)); // NOI18N
        jLabel314.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel314.setText("Lemak");
        jLabel314.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        jLabel315.setBackground(new java.awt.Color(255, 255, 255));
        jLabel315.setFont(new java.awt.Font("Georgia", 0, 14)); // NOI18N
        jLabel315.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel315.setText("Serat Tumbuh-Tumbuhan");
        jLabel315.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        jLabel316.setBackground(new java.awt.Color(255, 255, 255));
        jLabel316.setFont(new java.awt.Font("Georgia", 0, 14)); // NOI18N
        jLabel316.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel316.setText("Serat Otot");
        jLabel316.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        jLabel317.setBackground(new java.awt.Color(255, 255, 255));
        jLabel317.setFont(new java.awt.Font("Georgia", 0, 14)); // NOI18N
        jLabel317.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel317.setText("Darah Samar");
        jLabel317.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        TAmylumN.setBackground(new java.awt.Color(255, 255, 255));
        groupAmylum.add(TAmylumN);
        TAmylumN.setFont(new java.awt.Font("Georgia", 0, 14)); // NOI18N
        TAmylumN.setText("Neg");

        TLemakN.setBackground(new java.awt.Color(255, 255, 255));
        groupLemak.add(TLemakN);
        TLemakN.setFont(new java.awt.Font("Georgia", 0, 14)); // NOI18N
        TLemakN.setText("Neg");

        TSeratN.setBackground(new java.awt.Color(255, 255, 255));
        groupSerat.add(TSeratN);
        TSeratN.setFont(new java.awt.Font("Georgia", 0, 14)); // NOI18N
        TSeratN.setText("Neg");

        TSeratototN.setBackground(new java.awt.Color(255, 255, 255));
        groupSeratotot.add(TSeratototN);
        TSeratototN.setFont(new java.awt.Font("Georgia", 0, 14)); // NOI18N
        TSeratototN.setText("Neg");

        TDarahsamarN.setBackground(new java.awt.Color(255, 255, 255));
        groupDasar.add(TDarahsamarN);
        TDarahsamarN.setFont(new java.awt.Font("Georgia", 0, 14)); // NOI18N
        TDarahsamarN.setText("Neg");

        TAmylumP.setBackground(new java.awt.Color(255, 255, 255));
        groupAmylum.add(TAmylumP);
        TAmylumP.setFont(new java.awt.Font("Georgia", 0, 14)); // NOI18N
        TAmylumP.setText("Pos");

        TLemakP.setBackground(new java.awt.Color(255, 255, 255));
        groupLemak.add(TLemakP);
        TLemakP.setFont(new java.awt.Font("Georgia", 0, 14)); // NOI18N
        TLemakP.setText("Pos");

        TSeratP.setBackground(new java.awt.Color(255, 255, 255));
        groupSerat.add(TSeratP);
        TSeratP.setFont(new java.awt.Font("Georgia", 0, 14)); // NOI18N
        TSeratP.setText("Pos");

        TSeratototP.setBackground(new java.awt.Color(255, 255, 255));
        groupSeratotot.add(TSeratototP);
        TSeratototP.setFont(new java.awt.Font("Georgia", 0, 14)); // NOI18N
        TSeratototP.setText("Pos");

        TDarahsamarP.setBackground(new java.awt.Color(255, 255, 255));
        groupDasar.add(TDarahsamarP);
        TDarahsamarP.setFont(new java.awt.Font("Georgia", 0, 14)); // NOI18N
        TDarahsamarP.setText("Pos");

        sv_tinja.setBackground(new java.awt.Color(0, 255, 0));
        sv_tinja.setFont(new java.awt.Font("Georgia", 1, 14)); // NOI18N
        sv_tinja.setText("SAVE");
        sv_tinja.setBorder(javax.swing.BorderFactory.createEtchedBorder());
        sv_tinja.setBorderPainted(false);
        sv_tinja.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                sv_tinjaActionPerformed(evt);
            }
        });

        cn_tinja.setBackground(new java.awt.Color(255, 102, 102));
        cn_tinja.setFont(new java.awt.Font("Georgia", 1, 14)); // NOI18N
        cn_tinja.setText("CANCEL");
        cn_tinja.setBorder(javax.swing.BorderFactory.createEtchedBorder());
        cn_tinja.setBorderPainted(false);
        cn_tinja.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cn_tinjaActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel8Layout = new javax.swing.GroupLayout(jPanel8);
        jPanel8.setLayout(jPanel8Layout);
        jPanel8Layout.setHorizontalGroup(
            jPanel8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jLabel318, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(jPanel8Layout.createSequentialGroup()
                .addContainerGap(49, Short.MAX_VALUE)
                .addGroup(jPanel8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(javax.swing.GroupLayout.Alignment.LEADING, jPanel8Layout.createSequentialGroup()
                        .addGap(13, 13, 13)
                        .addComponent(sv_tinja, javax.swing.GroupLayout.PREFERRED_SIZE, 97, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(cn_tinja, javax.swing.GroupLayout.PREFERRED_SIZE, 108, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(0, 0, Short.MAX_VALUE))
                    .addGroup(javax.swing.GroupLayout.Alignment.LEADING, jPanel8Layout.createSequentialGroup()
                        .addGroup(jPanel8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addGroup(jPanel8Layout.createSequentialGroup()
                                .addGroup(jPanel8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addGroup(jPanel8Layout.createSequentialGroup()
                                        .addComponent(jLabel296, javax.swing.GroupLayout.PREFERRED_SIZE, 86, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                        .addComponent(TKonsistensi, javax.swing.GroupLayout.PREFERRED_SIZE, 145, javax.swing.GroupLayout.PREFERRED_SIZE))
                                    .addGroup(jPanel8Layout.createSequentialGroup()
                                        .addComponent(jLabel295, javax.swing.GroupLayout.PREFERRED_SIZE, 86, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                        .addComponent(TWarna, javax.swing.GroupLayout.PREFERRED_SIZE, 145, javax.swing.GroupLayout.PREFERRED_SIZE))
                                    .addGroup(jPanel8Layout.createSequentialGroup()
                                        .addComponent(jLabel294, javax.swing.GroupLayout.PREFERRED_SIZE, 86, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                        .addComponent(jLabel300, javax.swing.GroupLayout.PREFERRED_SIZE, 145, javax.swing.GroupLayout.PREFERRED_SIZE)))
                                .addGap(18, 43, Short.MAX_VALUE)
                                .addComponent(jLabel301, javax.swing.GroupLayout.PREFERRED_SIZE, 162, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(jPanel8Layout.createSequentialGroup()
                                .addGroup(jPanel8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addGroup(jPanel8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                        .addGroup(jPanel8Layout.createSequentialGroup()
                                            .addComponent(jLabel297, javax.swing.GroupLayout.PREFERRED_SIZE, 86, javax.swing.GroupLayout.PREFERRED_SIZE)
                                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                            .addComponent(TLendirN, javax.swing.GroupLayout.PREFERRED_SIZE, 72, javax.swing.GroupLayout.PREFERRED_SIZE)
                                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                            .addComponent(TLendirP, javax.swing.GroupLayout.PREFERRED_SIZE, 71, javax.swing.GroupLayout.PREFERRED_SIZE)
                                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 2, javax.swing.GroupLayout.PREFERRED_SIZE))
                                        .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel8Layout.createSequentialGroup()
                                            .addComponent(jLabel299, javax.swing.GroupLayout.PREFERRED_SIZE, 86, javax.swing.GroupLayout.PREFERRED_SIZE)
                                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                            .addComponent(TNanahN, javax.swing.GroupLayout.PREFERRED_SIZE, 72, javax.swing.GroupLayout.PREFERRED_SIZE)
                                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                            .addComponent(TNanahP, javax.swing.GroupLayout.PREFERRED_SIZE, 71, javax.swing.GroupLayout.PREFERRED_SIZE)))
                                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel8Layout.createSequentialGroup()
                                        .addComponent(jLabel298, javax.swing.GroupLayout.PREFERRED_SIZE, 86, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                        .addComponent(TDarahN, javax.swing.GroupLayout.PREFERRED_SIZE, 72, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                        .addComponent(TDarahP, javax.swing.GroupLayout.PREFERRED_SIZE, 71, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addGap(2, 2, 2)))
                                .addGap(18, 18, Short.MAX_VALUE)
                                .addGroup(jPanel8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                    .addComponent(jLabel304, javax.swing.GroupLayout.PREFERRED_SIZE, 162, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(jLabel305, javax.swing.GroupLayout.PREFERRED_SIZE, 162, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(jLabel306, javax.swing.GroupLayout.PREFERRED_SIZE, 162, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(jLabel307, javax.swing.GroupLayout.PREFERRED_SIZE, 162, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(jLabel308, javax.swing.GroupLayout.PREFERRED_SIZE, 162, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(jLabel309, javax.swing.GroupLayout.PREFERRED_SIZE, 162, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(jLabel303, javax.swing.GroupLayout.PREFERRED_SIZE, 162, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(jLabel302, javax.swing.GroupLayout.PREFERRED_SIZE, 162, javax.swing.GroupLayout.PREFERRED_SIZE))))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(jPanel8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel8Layout.createSequentialGroup()
                                .addComponent(TLLN, javax.swing.GroupLayout.PREFERRED_SIZE, 66, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(TLLP, javax.swing.GroupLayout.PREFERRED_SIZE, 69, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addComponent(jLabel310, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 145, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(TLekosit, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 145, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel8Layout.createSequentialGroup()
                                .addComponent(TTrichiurisN, javax.swing.GroupLayout.PREFERRED_SIZE, 66, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(TTrichiurisP, javax.swing.GroupLayout.PREFERRED_SIZE, 69, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel8Layout.createSequentialGroup()
                                .addComponent(TAnkylotomaN, javax.swing.GroupLayout.PREFERRED_SIZE, 66, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(TAnkylotomaP, javax.swing.GroupLayout.PREFERRED_SIZE, 69, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel8Layout.createSequentialGroup()
                                .addComponent(TTelurcacingN, javax.swing.GroupLayout.PREFERRED_SIZE, 66, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(TTelurcacingP, javax.swing.GroupLayout.PREFERRED_SIZE, 69, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel8Layout.createSequentialGroup()
                                .addComponent(TEhistolyticaN, javax.swing.GroupLayout.PREFERRED_SIZE, 66, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(TEhistolyticaP, javax.swing.GroupLayout.PREFERRED_SIZE, 69, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(jPanel8Layout.createSequentialGroup()
                                .addComponent(TEcoliN, javax.swing.GroupLayout.PREFERRED_SIZE, 66, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(TEcoliP, javax.swing.GroupLayout.PREFERRED_SIZE, 69, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addComponent(TEritrosit, javax.swing.GroupLayout.PREFERRED_SIZE, 145, javax.swing.GroupLayout.PREFERRED_SIZE))))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 37, Short.MAX_VALUE)
                .addGroup(jPanel8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel8Layout.createSequentialGroup()
                        .addGroup(jPanel8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel313, javax.swing.GroupLayout.PREFERRED_SIZE, 170, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel311, javax.swing.GroupLayout.PREFERRED_SIZE, 170, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(jPanel8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(jLabel312, javax.swing.GroupLayout.PREFERRED_SIZE, 137, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(jPanel8Layout.createSequentialGroup()
                                .addComponent(TAmylumN, javax.swing.GroupLayout.PREFERRED_SIZE, 66, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addGroup(jPanel8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(TLemakP, javax.swing.GroupLayout.PREFERRED_SIZE, 69, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(TAmylumP, javax.swing.GroupLayout.PREFERRED_SIZE, 69, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(TSeratP, javax.swing.GroupLayout.PREFERRED_SIZE, 69, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(TSeratototP, javax.swing.GroupLayout.PREFERRED_SIZE, 69, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(TDarahsamarP, javax.swing.GroupLayout.PREFERRED_SIZE, 69, javax.swing.GroupLayout.PREFERRED_SIZE)))))
                    .addGroup(jPanel8Layout.createSequentialGroup()
                        .addGroup(jPanel8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel315, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 170, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel316, javax.swing.GroupLayout.PREFERRED_SIZE, 170, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel317, javax.swing.GroupLayout.PREFERRED_SIZE, 170, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel314, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 170, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(jPanel8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(TSeratN, javax.swing.GroupLayout.PREFERRED_SIZE, 66, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(TSeratototN, javax.swing.GroupLayout.PREFERRED_SIZE, 66, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(TDarahsamarN, javax.swing.GroupLayout.PREFERRED_SIZE, 66, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(TLemakN, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 66, javax.swing.GroupLayout.PREFERRED_SIZE))))
                .addContainerGap(53, Short.MAX_VALUE))
            .addComponent(jLabel293, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        jPanel8Layout.setVerticalGroup(
            jPanel8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel8Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel293)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel318)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jLabel300, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel294, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(jPanel8Layout.createSequentialGroup()
                        .addGroup(jPanel8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel310, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel301, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(jPanel8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(TLekosit, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel302, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(TWarna, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel295, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(6, 6, 6)
                        .addGroup(jPanel8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(TEritrosit, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel303, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(TKonsistensi, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel296, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(jPanel8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel297, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(TLendirN, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(TLendirP, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel304, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(TEcoliP, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(TEcoliN, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(jPanel8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel298, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(TDarahN, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(TDarahP, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel305, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(TEhistolyticaN, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(TEhistolyticaP, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(jPanel8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel299, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(TNanahN, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(TNanahP, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel306, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(TTelurcacingN, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(TTelurcacingP, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addGroup(jPanel8Layout.createSequentialGroup()
                        .addGroup(jPanel8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel8Layout.createSequentialGroup()
                                .addGap(44, 44, 44)
                                .addGroup(jPanel8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                    .addComponent(jLabel313, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(TAmylumN, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(TAmylumP, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)))
                            .addGroup(jPanel8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                .addComponent(jLabel311, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(jLabel312, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)))
                        .addGap(6, 6, 6)
                        .addGroup(jPanel8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel314, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(TLemakN, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(TLemakP, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addGroup(jPanel8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel8Layout.createSequentialGroup()
                                .addGap(90, 90, 90)
                                .addGroup(jPanel8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                    .addComponent(jLabel317, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(TDarahsamarN, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(TDarahsamarP, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)))
                            .addGroup(jPanel8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel8Layout.createSequentialGroup()
                                    .addGroup(jPanel8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                        .addComponent(jLabel315, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addComponent(TSeratN, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addComponent(TSeratP, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE))
                                    .addGap(44, 44, 44))
                                .addGroup(jPanel8Layout.createSequentialGroup()
                                    .addGap(44, 44, 44)
                                    .addGroup(jPanel8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                        .addComponent(TSeratototN, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addComponent(jLabel316, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addComponent(TSeratototP, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)))))))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel307, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(TAnkylotomaN, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(TAnkylotomaP, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel308, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(TTrichiurisN, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(TTrichiurisP, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel309, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(TLLN, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(TLLP, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(jPanel8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(cn_tinja, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(sv_tinja, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap())
        );

        javax.swing.GroupLayout TINJALayout = new javax.swing.GroupLayout(TINJA);
        TINJA.setLayout(TINJALayout);
        TINJALayout.setHorizontalGroup(
            TINJALayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel8, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        TINJALayout.setVerticalGroup(
            TINJALayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(TINJALayout.createSequentialGroup()
                .addComponent(jPanel8, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 377, Short.MAX_VALUE))
        );

        TabHasil.addTab("TINJA", TINJA);

        jScrollPane1.setViewportView(TabHasil);

        id_daftar.setFont(new java.awt.Font("Georgia", 0, 14)); // NOI18N
        id_daftar.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));

        jLabel76.setFont(new java.awt.Font("Georgia", 0, 18)); // NOI18N
        jLabel76.setText("Nama Dokter");

        nm_pasien.setFont(new java.awt.Font("Georgia", 0, 18)); // NOI18N
        nm_pasien.setBorder(javax.swing.BorderFactory.createMatteBorder(0, 0, 1, 0, new java.awt.Color(0, 0, 0)));

        nm_dokter.setFont(new java.awt.Font("Georgia", 0, 18)); // NOI18N
        nm_dokter.setBorder(javax.swing.BorderFactory.createMatteBorder(0, 0, 1, 0, new java.awt.Color(0, 0, 0)));

        jLabel81.setFont(new java.awt.Font("Georgia", 0, 18)); // NOI18N
        jLabel81.setText(":");

        jLabel82.setFont(new java.awt.Font("Georgia", 0, 18)); // NOI18N
        jLabel82.setText(":");

        jLabel83.setFont(new java.awt.Font("Georgia", 0, 18)); // NOI18N
        jLabel83.setText(":");

        tb_rincian.setFont(new java.awt.Font("Georgia", 0, 14)); // NOI18N
        tb_rincian.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Title 1", "Title 2", "Title 3", "Title 4"
            }
        ));
        jScrollPane2.setViewportView(tb_rincian);

        sv_hasil.setBackground(new java.awt.Color(0, 255, 0));
        sv_hasil.setFont(new java.awt.Font("Georgia", 1, 14)); // NOI18N
        sv_hasil.setText("SAVE");
        sv_hasil.setBorder(javax.swing.BorderFactory.createEtchedBorder());
        sv_hasil.setBorderPainted(false);
        sv_hasil.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                sv_hasilActionPerformed(evt);
            }
        });

        cancel.setBackground(new java.awt.Color(255, 153, 153));
        cancel.setFont(new java.awt.Font("Georgia", 1, 14)); // NOI18N
        cancel.setText("CANCEL");
        cancel.setBorder(javax.swing.BorderFactory.createEtchedBorder());
        cancel.setBorderPainted(false);
        cancel.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cancelActionPerformed(evt);
            }
        });

        Layanan.setFont(new java.awt.Font("Georgia", 0, 14)); // NOI18N
        Layanan.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));

        bt_tambahLayanan.setFont(new java.awt.Font("Georgia", 0, 14)); // NOI18N
        bt_tambahLayanan.setText("Tambah Layanan");
        bt_tambahLayanan.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                bt_tambahLayananActionPerformed(evt);
            }
        });

        jLabel77.setFont(new java.awt.Font("Georgia", 0, 18)); // NOI18N
        jLabel77.setText("Nama Pasien");

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jLabel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(sv_hasil, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(16, 16, 16)
                        .addComponent(cancel, javax.swing.GroupLayout.PREFERRED_SIZE, 101, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(0, 686, Short.MAX_VALUE))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addComponent(jLabel76, javax.swing.GroupLayout.PREFERRED_SIZE, 113, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(jLabel83))
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                                    .addComponent(jLabel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addComponent(jLabel77, javax.swing.GroupLayout.DEFAULT_SIZE, 113, Short.MAX_VALUE))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                    .addComponent(jLabel81)
                                    .addComponent(jLabel82))))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(id_daftar, 0, 188, Short.MAX_VALUE)
                            .addComponent(nm_pasien, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(nm_dokter, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addComponent(Layanan, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(bt_tambahLayanan, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                                .addComponent(jLabel3)
                                .addGap(86, 86, 86))))
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 0, Short.MAX_VALUE)
                    .addComponent(jScrollPane2))
                .addContainerGap())
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel1)
                .addGap(14, 14, 14)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(jLabel3, javax.swing.GroupLayout.PREFERRED_SIZE, 26, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(2, 2, 2)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(Layanan, javax.swing.GroupLayout.PREFERRED_SIZE, 26, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(bt_tambahLayanan, javax.swing.GroupLayout.PREFERRED_SIZE, 26, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 26, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel81)
                            .addComponent(id_daftar, javax.swing.GroupLayout.PREFERRED_SIZE, 26, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(nm_pasien, javax.swing.GroupLayout.PREFERRED_SIZE, 26, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                .addComponent(jLabel77, javax.swing.GroupLayout.PREFERRED_SIZE, 26, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(jLabel82)))
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(nm_dokter, javax.swing.GroupLayout.PREFERRED_SIZE, 26, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                .addComponent(jLabel76, javax.swing.GroupLayout.PREFERRED_SIZE, 26, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(jLabel83)))))
                .addGap(17, 17, 17)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 451, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 102, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(cancel, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(sv_hasil, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(42, Short.MAX_VALUE))
        );

        jScrollPane3.setViewportView(jPanel1);

        main_panel.add(jScrollPane3, "card3");

        add(main_panel, "card2");
    }// </editor-fold>//GEN-END:initComponents

    private void txtBetaGlobulinActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtBetaGlobulinActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtBetaGlobulinActionPerformed

    private void cn_kimia3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cn_kimia3ActionPerformed
        // TODO add your handling code here:
        resetFormKimia2();
    }//GEN-LAST:event_cn_kimia3ActionPerformed

    private void cn_tinjaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cn_tinjaActionPerformed
        // TODO add your handling code here:
        resetFormTinja();
    }//GEN-LAST:event_cn_tinjaActionPerformed

    private void sv_urineActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_sv_urineActionPerformed
        // TODO add your handling code here:
        Connection kon = koneksi.koneksiDb();
        
        if (id_daftar.getSelectedItem() == null || id_daftar.getSelectedItem().toString().trim().isEmpty()) {
        JOptionPane.showMessageDialog(this, "Pilih ID Pendaftaran terlebih dahulu!", "Peringatan", JOptionPane.WARNING_MESSAGE);
        return;
        }
        
        String sql = "INSERT INTO hasil_urine ("
                + "id_pendaftaran, "
                + "warna, "
                + "kejernihan, "
                + "berat_jenis, "
                + "reaksi, "
                + "protein, "    
                + "protein_esbach, "
                + "protein_bence_jones, "
                + "reduksi, "
                + "reduksi_urin_4_porsi, "
                + "benda_keton, "
                + "darah_samar, "
                + "tes_kehamilan, "
                + "sendimen_eritrosit, "
                + "lekosit, "
                + "silinder, "
                + "epitel, "
                + "kristal_jenis, "
                + "kristal_bentuk, "
                + "bakteri, "
                + "bilirubin, "
                + "urobilinogen, "
                + "urobilin, "
                + "nitrit) "
                + "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
        
        // 1. Siapkan penampung string (gunakan StringBuilder atau ArrayList)
        java.util.List<String> listReduksi = new java.util.ArrayList<>();

        if (ru6.isSelected()) {
            listReduksi.add("6.00");
        }
        if (ru12.isSelected()) {
            listReduksi.add("12.00");
        }
        if (ru18.isSelected()) {
            listReduksi.add("18.00");
        }
        if (ru22.isSelected()) {
            listReduksi.add("22.00");
        }

        // 2. Gabungkan dengan tanda koma (contoh hasil: "6.00, 12.00")
        String hasilReduksi4Porsi = String.join(", ", listReduksi);

        // Opsional: Jika tidak ada yang dicentang, set null atau "-"
        if (hasilReduksi4Porsi.isEmpty()) {
            hasilReduksi4Porsi = null; // atau "-"
        }
        
        try (PreparedStatement ps = kon.prepareStatement(sql)) {
            ps.setString(1, id_daftar.getSelectedItem().toString()); // ID Pendaftaran
            ps.setString(2, cmbWarna.getSelectedItem().toString());
            ps.setString(3, cmbKejernihan.getSelectedItem().toString());
            ps.setString(4, cmbBeratJenis.getSelectedItem().toString());
            ps.setString(5, cmbReaksi.getSelectedItem().toString());
            ps.setString(6, cmbProtein.getSelectedItem().toString());
            ps.setString(7, pos_PE.isSelected() ? "Positive" : "Negative"); // Protein Esbach
            ps.setString(8, pos_PBJ.isSelected() ? "Positive" : "Negative"); // Protein Bence Jones
            ps.setString(9, cmbReduksi.getSelectedItem().toString());
            ps.setString(10, hasilReduksi4Porsi);
            ps.setString(11, pos_BK.isSelected() ? "Positive" : "Negative"); // Benda Keton
            ps.setString(12, pos_DS.isSelected() ? "Positive" : "Negative"); // Darah Samar
            ps.setString(13, pos_TK.isSelected() ? "Positive" : "Negative"); // Tes Kehamilan
            ps.setString(14, cmbSendimenEritrosit.getSelectedItem().toString());
            ps.setString(15, cmbLekosit.getSelectedItem().toString());
            ps.setString(16, pos_S.isSelected() ? "Positive" : "Negative");
            ps.setString(17, cmbEpitel.getSelectedItem().toString());
            ps.setString(18, cmbKristal.getSelectedItem().toString());
            ps.setString(19, cmbKristal2.getSelectedItem().toString());
            ps.setString(20, cmbBakteri.getSelectedItem().toString());
            ps.setString(21, cmbBilirubin.getSelectedItem().toString());
            ps.setString(22, cmbUrobilinogen.getSelectedItem().toString());
            ps.setString(23, cmbUrobilin.getSelectedItem().toString());
            ps.setString(24, cmbNitrit.getSelectedItem().toString());

            ps.executeUpdate();
            JOptionPane.showMessageDialog(null, "Data berhasil disimpan!");
            tampilkanHasilUrineKeTabel();
            resetFormUrin();

            ps.close();
            } catch (SQLException e) {
                JOptionPane.showMessageDialog(null, "Gagal menyimpan: " + e.getMessage());
            }
    }//GEN-LAST:event_sv_urineActionPerformed

    private void sv_hematologiActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_sv_hematologiActionPerformed
        // TODO add your handling code here:
        try {
        String sql = "INSERT INTO hasil_hematologi (id_pendaftaran, hemoglobin, hematokrit, eritrosit, mch, her, mchc, " +
                "retikulosit, leukosit, basofil, eosinofil, batang, segmen, limfosit, monosit, led_wintrobe, westergren, trombosit, " +
                "masa_pendarahan, masa_pembekuan, percobaan_pembendungan, retraksi_bekuan, resistensi_osmotik, " +
                "sel_le, reaksi_le, malaria, gol_darah) " +
                "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
        Connection kon = koneksi.koneksiDb();
        PreparedStatement ps = kon.prepareStatement(sql);
        ps.setString(1, id_daftar.getSelectedItem().toString()); // misal dari TextField ID

        ps.setString(2, txtHemoglobin.getText());
        ps.setString(3, txtHematokrit.getText());
        ps.setString(4, txtEritrosit.getText());
        ps.setString(5, txtVER_MCH.getText());
        ps.setString(6, txtHER_MCH.getText());
        ps.setString(7, txtKHER_MCHC.getText());
        ps.setString(8, txtRetikulosit.getText());
        ps.setString(9, txtLeukosit.getText());
        ps.setString(10, txtBasofil.getText());
        ps.setString(11, txtEosinofil.getText());
        ps.setString(12, txtBatang.getText());
        ps.setString(13, txtSegmen.getText());
        ps.setString(14, txtLimfosit.getText());
        ps.setString(15, txtMonosit.getText());
        ps.setString(16, txtLED.getText());
        ps.setString(17, txtWestergren.getText());
        ps.setString(18, txtTrombosit.getText());
        ps.setString(19, txtMasaPendarahan.getText());
        ps.setString(20, txtMasaPembekuan.getText());
        ps.setString(21, txtPembendungan.getText());
        ps.setString(22, txtRetraksi.getText());
        ps.setString(23, txtResistensiOsmotik.getText());
        ps.setString(24, txtSelLE.getText());
        ps.setString(25, txtReaksiLE.getText());
        ps.setString(26, txtMalaria.getText());
        ps.setString(27, txtGolDarah.getText());

        ps.executeUpdate();
        JOptionPane.showMessageDialog(null, "Data berhasil disimpan ke database!");
        tampilkanHasilHematologiKeTabel();
        resetFormHematologi();
        
          ps.close();
    } catch (SQLException e) {
        JOptionPane.showMessageDialog(null, "Gagal simpan data: " + e.getMessage());
    }
    }//GEN-LAST:event_sv_hematologiActionPerformed

    private void sv_serologiActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_sv_serologiActionPerformed
        // TODO add your handling code here:
          try {
        String sql = "INSERT INTO hasil_serologi (id_pendaftaran, tpha, vdrl, wr, hbs_ag, anti_hbs, hbe_ag, anti_hbe, anti_hbc, anti_ha, " +
                "afp, cea, igg, iga, igm, ige, widal_typhus_h, paratyphus_a_h, paratyphus_b_h, paratyphus_c_h, typhus_o, " +
                "paratyphus_a_o, paratyphus_b_o, asto, crp, raf, t4, t3_uptake, fti, t3, tsh) " +
                "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
        Connection kon = koneksi.koneksiDb();
        PreparedStatement ps = kon.prepareStatement(sql);
        ps.setString(1, id_daftar.getSelectedItem().toString());
        ps.setString(2, rbtnTPHANeg.isSelected() ? "Negative" : "Positive");
        ps.setString(3, rbtnVDRLNeg.isSelected() ? "Negative" : "Positive");
        ps.setString(4, rbtnWRNeg.isSelected() ? "Negative" : "Positive");
        ps.setString(5, rbtnHBsAgNeg.isSelected() ? "Negative" : "Positive");
        ps.setString(6, cmbAntiHBs.getSelectedItem().toString());
        ps.setString(7, cmbHbeAg.getSelectedItem().toString());
        ps.setString(8, cmbAntiHBe.getSelectedItem().toString());
        ps.setString(9, cmbAntiHBc.getSelectedItem().toString());
        ps.setString(10, cmbAntiHA.getSelectedItem().toString());
        ps.setString(11, txtAFP.getText());
        ps.setString(12, txtEA.getText());
        ps.setString(13, txtIgG.getText());
        ps.setString(14, txtIgA.getText());
        ps.setString(15, txtIgM.getText());
        ps.setString(16, txtIgE.getText());
        ps.setString(17, cmbTyphusH.getSelectedItem().toString());
        ps.setString(18, cmbParatyphusAH.getSelectedItem().toString());
        ps.setString(19, cmbParatyphusBH.getSelectedItem().toString());
        ps.setString(20, cmbParatyphusCH.getSelectedItem().toString());
        ps.setString(21, cmbTyphusO.getSelectedItem().toString());
        ps.setString(22, cmbParatyphusAO.getSelectedItem().toString());
        ps.setString(23, cmbParatyphusBO.getSelectedItem().toString());
//        ps.setString(24, cmbParatyphusCO.getSelectedItem().toString());
        ps.setString(24, txtASTO.getText());
        ps.setString(25, rbtnCRPNeg.isSelected() ? "Negative" : "Positive");
        ps.setString(26, rbtnRAfNeg.isSelected() ? "Negative" : "Positive");
        ps.setString(27, txtT4.getText());
        ps.setString(28, txtT3Uptake.getText());
        ps.setString(29, txtFTI.getText());
        ps.setString(30, txtT3.getText());
        ps.setString(31, txtTSH.getText());

        ps.executeUpdate();
        JOptionPane.showMessageDialog(null, "Data serologi berhasil disimpan ke database!");
        tampilkanHasilSerologiKeTabel();
        resetFormSerologi();
        
          ps.close();
    } catch (SQLException e) {
        JOptionPane.showMessageDialog(null, "Gagal menyimpan data serologi: " + e.getMessage());
    }
    }//GEN-LAST:event_sv_serologiActionPerformed

    private void sv_kimia1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_sv_kimia1ActionPerformed
        // TODO add your handling code here:
        try {
        Connection kon = koneksi.koneksiDb();
        String sql = "INSERT INTO hasil_kimia1 (id_pendaftaran, bilirubin_total, bilirubin_direk, bilirubin_indirek, indeks_ikterus, " +
                     "fosfatase_alkali, fosfat_asam_total, protein_total, albumin, globulin, " +
                     "elektro_albumin, alfa1_globulin, alfa2_globulin, beta_globulin, gama_globulin, retensi_bsp, " +
                     "ttt, kunkel, lipida_total, kolesterol_total, kolesterol_hdl, kolesterol_ldl, trigliserida, "+
                     "beta_lipoprotein, ureum, kreatinin, asam_urat, ca, p, na, k, cl) " +
                     "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

        PreparedStatement ps = kon.prepareStatement(sql);
        ps.setString(1, id_daftar.getSelectedItem().toString());
        ps.setString(2, txtBilirubinTotal.getText());
        ps.setString(3, txtBilirubinDirek.getText());
        ps.setString(4, txtBilirubinIndirek.getText());
        ps.setString(5, txtIndeksIkterus.getText());
        ps.setString(6, txtFosfataseAlkali.getText());
        ps.setString(7, txtFosfatAsamTotal.getText());
        ps.setString(8, txtProteinTotal.getText());
        ps.setString(9, txtAlbumin.getText());
        ps.setString(10, txtGlobulin.getText());
        ps.setString(11, txtElektroAlbumin.getText());
        ps.setString(12, txtAlfa1Globulin.getText());
        ps.setString(13, txtAlfa2Globulin.getText());
        ps.setString(14, txtBetaGlobulin.getText());
        ps.setString(15, txtGamaGlobulin.getText());
        ps.setString(16, txtRetensiBSP.getText());
        ps.setString(17, txtTTT.getText());
        ps.setString(18, txtKunkel.getText());
        ps.setString(19, txtLipidaTotal.getText());
        ps.setString(20, txtKolesterolTotal.getText());
        ps.setString(21, txtHdl.getText());
        ps.setString(22, txtLdl.getText());
        ps.setString(23, txtTrigliserida.getText());
        ps.setString(24, txtBetaLipoprotein.getText());
        ps.setString(25, txtUreum.getText());
        ps.setString(26, txtKreatinin.getText());
        ps.setString(27, txtAsamUrat.getText());
        ps.setString(28, txtCa.getText());
        ps.setString(29, txtP.getText());
        ps.setString(30, txtNa.getText());
        ps.setString(31, txtK.getText());
        ps.setString(32, txtCl.getText());

        ps.executeUpdate();
        JOptionPane.showMessageDialog(null, "Data Kimia I berhasil disimpan.");
        tampilkanHasilKimia1KeTabel();
        resetFormKimia1();
        
        ps.close();
    } catch (SQLException e) {
        JOptionPane.showMessageDialog(null, "Gagal menyimpan data Kimia I: " + e.getMessage());
    }
    }//GEN-LAST:event_sv_kimia1ActionPerformed

    private void sv_kimia2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_sv_kimia2ActionPerformed
        // TODO add your handling code here:
         try {
        Connection kon = koneksi.koneksiDb(); // koneksi ke DB
        String sql = "INSERT INTO hasil_kimia2 (" +
                "id_pendaftaran, "
                + "gula_puasa, "
                + "gula_postprandial,"
                + " gula_sewaktu, "
                + "gula_kurva_11, "
                + "gula_kurva_16, " +
                "toleransi_glukosa,"
                + " toleransi_1jam,"
                + " toleransi_2jam, "
                + "toleransi_3jam, "
                + "toleransi_2jam_ulang, " +
                "ast_sgot, "
                + "alt_sgpt, "
                + "ldh, "
                + "alfa_hbdh, "
                + "reduksi, "
                + "bd_keton, " +
                "hba1c, "
                + "cct, "
                + "kreatinin_darah, "
                + "kreatinin_urine, "
                + "volume_urine_cct	"
                + ", waktu_urine_cct,"
                + " tinggi_badan_cct, "
                + "berat_badan_cct, " +
                "urea_clearance, "
                + "ureum_darah, "
                + "ureum_urine, "
                + "volume_urine_cs, "
                + "waktu_urine_cs, "
                + "tinggi_badan_cs, "
                + "berat_badan_cs, " +
                "ck_cpk, "
                + "gamma_gt, "
                + "che) " +
                "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

        PreparedStatement ps = kon.prepareStatement(sql);

        ps.setString(1, id_daftar.getSelectedItem().toString());
        ps.setString(2, txtPuasa.getText());
        ps.setString(3, txtPostprandial.getText());
        ps.setString(4, txtKurvaPuasa.getText());
        ps.setString(5, txtPk11.getText());
        ps.setString(6, txtPk16.getText());
        ps.setString(7, txtToleransi.getText());
        ps.setString(8, txt1Jam.getText());
        ps.setString(9, txt2Jam.getText());
        ps.setString(10, txt3Jam.getText());
        ps.setString(11, txt2Jam1_5.getText());
        ps.setString(12, txtAST.getText());
        ps.setString(13, txtALT.getText());
        ps.setString(14, txtLDH.getText());
        ps.setString(15, txtAlfaHBDH.getText());
        ps.setString(16, cbReduksi_puasa.getSelectedItem().toString());
        ps.setString(17, cbBdKeton_puasa.getSelectedItem().toString());
        ps.setString(18, txtHbA1c.getText());
        ps.setString(19, txtCCT.getText());
        ps.setString(20, txtKreatininDarah.getText());
        ps.setString(21, txtKreatininUrin.getText());
        ps.setString(22, txtVolumUrin.getText());
        ps.setString(23, txtWaktuUrin.getText());
        ps.setString(24, txtTinggiBadan.getText());
        ps.setString(25, txtBeratBadan.getText());
        ps.setString(26, txtUreaClearance.getText());
        ps.setString(27, txtUreumDarah.getText());
        ps.setString(28, txtUreumUrin.getText());
        ps.setString(29, txtVolumUrin2.getText());
        ps.setString(30, txtWaktuUrin2.getText());
        ps.setString(31, txtTinggiBadan2.getText());
        ps.setString(32, txtBeratBadan2.getText());
        ps.setString(33, txtCK.getText());
        ps.setString(34, txtGamaGT.getText());
        ps.setString(35, txtCHE.getText());

        ps.executeUpdate();
        JOptionPane.showMessageDialog(null, "Data pemeriksaan Kimia II berhasil disimpan!");
        tampilkanHasilKimia2KeTabel();
        resetFormKimia2();
                
        ps.close();
    } catch (SQLException e) {
        JOptionPane.showMessageDialog(null, "Gagal menyimpan data: " + e.getMessage());
    }
    }//GEN-LAST:event_sv_kimia2ActionPerformed

    private void sv_tinjaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_sv_tinjaActionPerformed
        // TODO add your handling code here:
        Connection kon = koneksi.koneksiDb();
        String sql = "INSERT INTO hasil_tinja (id_pendaftaran, warna, konsistensi, lendir, darah, nanah, "
        + "leukosit, eritrosit, ecoli, histolytica, "
        + "telur_cacing_ascaris, ankylostoma, trichuris, "
        + "lain_lain, amylum, lemak, serat_tumbuhan, serat_otot, darah_samar)"
        + "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

try (PreparedStatement ps = kon.prepareStatement(sql)) {
    ps.setString(1, id_daftar.getSelectedItem().toString());
    ps.setString(2, TWarna.getText());
    ps.setString(3, TKonsistensi.getSelectedItem().toString());
    ps.setString(4, TLendirP.isSelected() ? "Positive" : "Negative"); 
    ps.setString(5, TDarahP.isSelected() ? "Positive" : "Negative"); 
    ps.setString(6, TNanahP.isSelected() ? "Positive" : "Negative"); 
    ps.setString(7, TLekosit.getText());
    ps.setString(8, TEritrosit.getText());
    ps.setString(9, TEcoliP.isSelected() ? "Positive" : "Negative"); 
    ps.setString(10, TEhistolyticaP.isSelected() ? "Positive" : "Negative"); 
    ps.setString(11, TTelurcacingP.isSelected() ? "Positive" : "Negative"); 
    ps.setString(12, TAnkylotomaP.isSelected() ? "Positive" : "Negative"); 
    ps.setString(13, TTrichiurisP.isSelected() ? "Positive" : "Negative"); 
    ps.setString(14, TLLP.isSelected() ? "Positive" : "Negative"); 
    ps.setString(15, TAmylumP.isSelected() ? "Positive" : "Negative"); 
    ps.setString(16, TLemakP.isSelected() ? "Positive" : "Negative"); 
    ps.setString(17, TSeratP.isSelected() ? "Positive" : "Negative"); 
    ps.setString(18, TSeratototP.isSelected() ? "Positive" : "Negative"); 
    ps.setString(19, TDarahsamarP.isSelected() ? "Positive" : "Negative"); 

    ps.executeUpdate();
    JOptionPane.showMessageDialog(null, "Data berhasil disimpan!");
    tampilkanHasilTinjaKeTabel();
    resetFormTinja();
    
      ps.close();
} catch (SQLException e) {
    JOptionPane.showMessageDialog(null, "Gagal menyimpan: " + e.getMessage());
}
    }//GEN-LAST:event_sv_tinjaActionPerformed

    private void sv_hasilActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_sv_hasilActionPerformed
        // TODO add your handling code here:
        String idPendaftaran = id_daftar.getSelectedItem().toString();
        simpanPreviewKeDatabase(idPendaftaran);
            try {
                Connection kon = koneksi.koneksiDb();
                String update = "UPDATE pendaftaran SET status_hasil = 'sudah' WHERE id_pendaftaran = ?";
                PreparedStatement pstUpdate = kon.prepareStatement(update);
                pstUpdate.setString(1, id_daftar.getSelectedItem().toString());
                pstUpdate.executeUpdate();
                
                // PANGGIL DISINI AGAR TABEL BERSIH SETELAH SIMPAN KE DATABASE
                hapusTabelPreview(); 

                JOptionPane.showMessageDialog(null, "Data Berhasil Diselesaikan!");
                loadIdPendaftaran(); // Refresh list pendaftaran
            }catch (SQLException e) {
                JOptionPane.showMessageDialog(null, "Gagal menyimpan data" + e.getMessage());
            }
        
        DefaultTableModel model = (DefaultTableModel) tb_rincian.getModel();
        model.setRowCount(0);

    }//GEN-LAST:event_sv_hasilActionPerformed

    private void cancelActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cancelActionPerformed
        // TODO add your handling code here:
        int opsi = JOptionPane.showConfirmDialog(null, "Bersihkan semua rincian?", "Konfirmasi", JOptionPane.YES_NO_OPTION);
        if (opsi == JOptionPane.YES_OPTION) {
            hapusTabelPreview();
            nm_pasien.setText("");
            nm_dokter.setText("");
            id_daftar.setSelectedIndex(0);
        }
    }//GEN-LAST:event_cancelActionPerformed

    private void bt_tambahLayananActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_bt_tambahLayananActionPerformed
        // TODO add your handling code here: 
        try {
            Connection kon = koneksi.koneksiDb();
            // Ambil layanan dari combo
            String namaLayanan = Layanan.getSelectedItem().toString();
            String idLayanan = mapLayanan.get(namaLayanan);   // ambil id_layanan dari HashMap
            int harga = mapHarga.get(namaLayanan);            // ambil harga dari HashMap
            String idPendaftaran = id_daftar.getSelectedItem().toString();
            
            // Insert langsung ke database
            PreparedStatement ps = kon.prepareStatement(
                "INSERT INTO pendaftaran_detail (id_pendaftaran, id_layanan, harga) VALUES (?, ?, ?)"
            );

            ps.setString(1, idPendaftaran);  
            ps.setString(2, idLayanan);
            ps.setInt(3, harga);

            ps.executeUpdate();

            JOptionPane.showMessageDialog(null, "Layanan berhasil ditambahkan!");
            TabHasil.removeAll();
            TabHasil.revalidate();
            TabHasil.repaint(); 
        } catch (Exception ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(null, "Error: " + ex.getMessage());
        }
    }//GEN-LAST:event_bt_tambahLayananActionPerformed

    private void cn_urineActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cn_urineActionPerformed
        // TODO add your handling code here:
        resetFormUrin();
    }//GEN-LAST:event_cn_urineActionPerformed

    private void cn_hematologiActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cn_hematologiActionPerformed
        // TODO add your handling code here:
        resetFormHematologi();
    }//GEN-LAST:event_cn_hematologiActionPerformed

    private void cn_serologiActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cn_serologiActionPerformed
        // TODO add your handling code here:
        resetFormSerologi();
    }//GEN-LAST:event_cn_serologiActionPerformed

    private void cn_kimia2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cn_kimia2ActionPerformed
        // TODO add your handling code here:
        resetFormKimia1();
    }//GEN-LAST:event_cn_kimia2ActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel AFP;
    private javax.swing.JLabel EA;
    private javax.swing.JLabel HBsAg;
    private javax.swing.JPanel HEMATOLOGI;
    private javax.swing.JLabel HbeAg;
    private javax.swing.JLabel IgA;
    private javax.swing.JLabel IgE;
    private javax.swing.JLabel IgG;
    private javax.swing.JLabel IgM;
    private javax.swing.JPanel KIMIA1;
    private javax.swing.JPanel KIMIA2;
    private javax.swing.JComboBox<String> Layanan;
    private javax.swing.JPanel SEROLOGI;
    private javax.swing.JRadioButton TAmylumN;
    private javax.swing.JRadioButton TAmylumP;
    private javax.swing.JRadioButton TAnkylotomaN;
    private javax.swing.JRadioButton TAnkylotomaP;
    private javax.swing.JRadioButton TDarahN;
    private javax.swing.JRadioButton TDarahP;
    private javax.swing.JRadioButton TDarahsamarN;
    private javax.swing.JRadioButton TDarahsamarP;
    private javax.swing.JRadioButton TEcoliN;
    private javax.swing.JRadioButton TEcoliP;
    private javax.swing.JRadioButton TEhistolyticaN;
    private javax.swing.JRadioButton TEhistolyticaP;
    private javax.swing.JTextField TEritrosit;
    private javax.swing.JPanel TINJA;
    private javax.swing.JComboBox<String> TKonsistensi;
    private javax.swing.JRadioButton TLLN;
    private javax.swing.JRadioButton TLLP;
    private javax.swing.JTextField TLekosit;
    private javax.swing.JRadioButton TLemakN;
    private javax.swing.JRadioButton TLemakP;
    private javax.swing.JRadioButton TLendirN;
    private javax.swing.JRadioButton TLendirP;
    private javax.swing.JRadioButton TNanahN;
    private javax.swing.JRadioButton TNanahP;
    private javax.swing.JRadioButton TSeratN;
    private javax.swing.JRadioButton TSeratP;
    private javax.swing.JRadioButton TSeratototN;
    private javax.swing.JRadioButton TSeratototP;
    private javax.swing.JRadioButton TTelurcacingN;
    private javax.swing.JRadioButton TTelurcacingP;
    private javax.swing.JRadioButton TTrichiurisN;
    private javax.swing.JRadioButton TTrichiurisP;
    private javax.swing.JTextField TWarna;
    private javax.swing.JTabbedPane TabHasil;
    private javax.swing.JPanel URINE;
    private javax.swing.JLabel antiHA;
    private javax.swing.JLabel antiHBc;
    private javax.swing.JLabel antiHBe;
    private javax.swing.JLabel antihbs;
    private javax.swing.JLabel asto;
    private javax.swing.JButton bt_tambahLayanan;
    private javax.swing.JButton cancel;
    private javax.swing.JComboBox<String> cbBdKeton_post;
    private javax.swing.JComboBox<String> cbBdKeton_puasa;
    private javax.swing.JComboBox<String> cbBdKeton_sewaktu;
    private javax.swing.JComboBox<String> cbReduksi_post;
    private javax.swing.JComboBox<String> cbReduksi_puasa;
    private javax.swing.JComboBox<String> cbReduksi_sewaktu;
    private javax.swing.JComboBox<String> cmbAntiHA;
    private javax.swing.JComboBox<String> cmbAntiHBc;
    private javax.swing.JComboBox<String> cmbAntiHBe;
    private javax.swing.JComboBox<String> cmbAntiHBs;
    private javax.swing.JComboBox<String> cmbBakteri;
    private javax.swing.JComboBox<String> cmbBeratJenis;
    private javax.swing.JComboBox<String> cmbBilirubin;
    private javax.swing.JComboBox<String> cmbEpitel;
    private javax.swing.JComboBox<String> cmbHbeAg;
    private javax.swing.JComboBox<String> cmbKejernihan;
    private javax.swing.JComboBox<String> cmbKristal;
    private javax.swing.JComboBox<String> cmbKristal2;
    private javax.swing.JComboBox<String> cmbLekosit;
    private javax.swing.JComboBox<String> cmbNitrit;
    private javax.swing.JComboBox<String> cmbParatyphusAH;
    private javax.swing.JComboBox<String> cmbParatyphusAO;
    private javax.swing.JComboBox<String> cmbParatyphusBH;
    private javax.swing.JComboBox<String> cmbParatyphusBO;
    private javax.swing.JComboBox<String> cmbParatyphusCH;
    private javax.swing.JComboBox<String> cmbProtein;
    private javax.swing.JComboBox<String> cmbReaksi;
    private javax.swing.JComboBox<String> cmbReduksi;
    private javax.swing.JComboBox<String> cmbSendimenEritrosit;
    private javax.swing.JComboBox<String> cmbTyphusH;
    private javax.swing.JComboBox<String> cmbTyphusO;
    private javax.swing.JComboBox<String> cmbUrobilin;
    private javax.swing.JComboBox<String> cmbUrobilinogen;
    private javax.swing.JComboBox<String> cmbWarna;
    private javax.swing.JButton cn_hematologi;
    private javax.swing.JButton cn_kimia2;
    private javax.swing.JButton cn_kimia3;
    private javax.swing.JButton cn_serologi;
    private javax.swing.JButton cn_tinja;
    private javax.swing.JButton cn_urine;
    private javax.swing.JLabel crp;
    private javax.swing.JLabel ft1;
    private javax.swing.ButtonGroup groupAmylum;
    private javax.swing.ButtonGroup groupAnky;
    private javax.swing.ButtonGroup groupBenceJones;
    private javax.swing.ButtonGroup groupBendaKeton;
    private javax.swing.ButtonGroup groupCRP;
    private javax.swing.ButtonGroup groupDarah;
    private javax.swing.ButtonGroup groupDarahSamar;
    private javax.swing.ButtonGroup groupDasar;
    private javax.swing.ButtonGroup groupEcoli;
    private javax.swing.ButtonGroup groupEhistolytica;
    private javax.swing.ButtonGroup groupEsbach;
    private javax.swing.ButtonGroup groupHBsAg;
    private javax.swing.ButtonGroup groupLain;
    private javax.swing.ButtonGroup groupLemak;
    private javax.swing.ButtonGroup groupLendir;
    private javax.swing.ButtonGroup groupNanah;
    private javax.swing.ButtonGroup groupRAF;
    private javax.swing.ButtonGroup groupSerat;
    private javax.swing.ButtonGroup groupSeratotot;
    private javax.swing.ButtonGroup groupSilinder;
    private javax.swing.ButtonGroup groupTPHA;
    private javax.swing.ButtonGroup groupTelor;
    private javax.swing.ButtonGroup groupTesKehamilan;
    private javax.swing.ButtonGroup groupTrichiuris;
    private javax.swing.ButtonGroup groupVDRL;
    private javax.swing.ButtonGroup groupWR;
    private javax.swing.JLabel h1_hematologi;
    private javax.swing.JLabel h1_urine;
    private javax.swing.JLabel h2_hasil;
    private javax.swing.JLabel h2_hasil2;
    private javax.swing.JLabel h2_hasil_hem;
    private javax.swing.JLabel h2_hasil_hem2;
    private javax.swing.JLabel h2_nilai_hem;
    private javax.swing.JLabel h2_nilai_hem2;
    private javax.swing.JLabel h2_pemer_hem;
    private javax.swing.JLabel h2_pemer_hem2;
    private javax.swing.JLabel h2_pemeriksaan;
    private javax.swing.JLabel h2_permeriksaan2;
    private javax.swing.JLabel hasil1;
    private javax.swing.JLabel hasil2;
    private javax.swing.JComboBox<String> id_daftar;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel12;
    private javax.swing.JLabel jLabel13;
    private javax.swing.JLabel jLabel14;
    private javax.swing.JLabel jLabel15;
    private javax.swing.JLabel jLabel16;
    private javax.swing.JLabel jLabel17;
    private javax.swing.JLabel jLabel18;
    private javax.swing.JLabel jLabel183;
    private javax.swing.JLabel jLabel184;
    private javax.swing.JLabel jLabel185;
    private javax.swing.JLabel jLabel186;
    private javax.swing.JLabel jLabel187;
    private javax.swing.JLabel jLabel188;
    private javax.swing.JLabel jLabel189;
    private javax.swing.JLabel jLabel19;
    private javax.swing.JLabel jLabel190;
    private javax.swing.JLabel jLabel191;
    private javax.swing.JLabel jLabel192;
    private javax.swing.JLabel jLabel193;
    private javax.swing.JLabel jLabel194;
    private javax.swing.JLabel jLabel195;
    private javax.swing.JLabel jLabel196;
    private javax.swing.JLabel jLabel199;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel20;
    private javax.swing.JLabel jLabel200;
    private javax.swing.JLabel jLabel201;
    private javax.swing.JLabel jLabel202;
    private javax.swing.JLabel jLabel203;
    private javax.swing.JLabel jLabel204;
    private javax.swing.JLabel jLabel205;
    private javax.swing.JLabel jLabel206;
    private javax.swing.JLabel jLabel207;
    private javax.swing.JLabel jLabel208;
    private javax.swing.JLabel jLabel209;
    private javax.swing.JLabel jLabel21;
    private javax.swing.JLabel jLabel210;
    private javax.swing.JLabel jLabel211;
    private javax.swing.JLabel jLabel212;
    private javax.swing.JLabel jLabel214;
    private javax.swing.JLabel jLabel217;
    private javax.swing.JLabel jLabel218;
    private javax.swing.JLabel jLabel219;
    private javax.swing.JLabel jLabel22;
    private javax.swing.JLabel jLabel220;
    private javax.swing.JLabel jLabel221;
    private javax.swing.JLabel jLabel222;
    private javax.swing.JLabel jLabel223;
    private javax.swing.JLabel jLabel224;
    private javax.swing.JLabel jLabel225;
    private javax.swing.JLabel jLabel226;
    private javax.swing.JLabel jLabel227;
    private javax.swing.JLabel jLabel228;
    private javax.swing.JLabel jLabel229;
    private javax.swing.JLabel jLabel23;
    private javax.swing.JLabel jLabel230;
    private javax.swing.JLabel jLabel232;
    private javax.swing.JLabel jLabel234;
    private javax.swing.JLabel jLabel236;
    private javax.swing.JLabel jLabel238;
    private javax.swing.JLabel jLabel24;
    private javax.swing.JLabel jLabel25;
    private javax.swing.JLabel jLabel26;
    private javax.swing.JLabel jLabel27;
    private javax.swing.JLabel jLabel28;
    private javax.swing.JLabel jLabel29;
    private javax.swing.JLabel jLabel293;
    private javax.swing.JLabel jLabel294;
    private javax.swing.JLabel jLabel295;
    private javax.swing.JLabel jLabel296;
    private javax.swing.JLabel jLabel297;
    private javax.swing.JLabel jLabel298;
    private javax.swing.JLabel jLabel299;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel30;
    private javax.swing.JLabel jLabel300;
    private javax.swing.JLabel jLabel301;
    private javax.swing.JLabel jLabel302;
    private javax.swing.JLabel jLabel303;
    private javax.swing.JLabel jLabel304;
    private javax.swing.JLabel jLabel305;
    private javax.swing.JLabel jLabel306;
    private javax.swing.JLabel jLabel307;
    private javax.swing.JLabel jLabel308;
    private javax.swing.JLabel jLabel309;
    private javax.swing.JLabel jLabel31;
    private javax.swing.JLabel jLabel310;
    private javax.swing.JLabel jLabel311;
    private javax.swing.JLabel jLabel312;
    private javax.swing.JLabel jLabel313;
    private javax.swing.JLabel jLabel314;
    private javax.swing.JLabel jLabel315;
    private javax.swing.JLabel jLabel316;
    private javax.swing.JLabel jLabel317;
    private javax.swing.JLabel jLabel318;
    private javax.swing.JLabel jLabel32;
    private javax.swing.JLabel jLabel33;
    private javax.swing.JLabel jLabel330;
    private javax.swing.JLabel jLabel331;
    private javax.swing.JLabel jLabel332;
    private javax.swing.JLabel jLabel333;
    private javax.swing.JLabel jLabel334;
    private javax.swing.JLabel jLabel335;
    private javax.swing.JLabel jLabel336;
    private javax.swing.JLabel jLabel337;
    private javax.swing.JLabel jLabel338;
    private javax.swing.JLabel jLabel339;
    private javax.swing.JLabel jLabel34;
    private javax.swing.JLabel jLabel340;
    private javax.swing.JLabel jLabel341;
    private javax.swing.JLabel jLabel346;
    private javax.swing.JLabel jLabel348;
    private javax.swing.JLabel jLabel349;
    private javax.swing.JLabel jLabel35;
    private javax.swing.JLabel jLabel350;
    private javax.swing.JLabel jLabel351;
    private javax.swing.JLabel jLabel352;
    private javax.swing.JLabel jLabel353;
    private javax.swing.JLabel jLabel354;
    private javax.swing.JLabel jLabel355;
    private javax.swing.JLabel jLabel356;
    private javax.swing.JLabel jLabel357;
    private javax.swing.JLabel jLabel358;
    private javax.swing.JLabel jLabel359;
    private javax.swing.JLabel jLabel36;
    private javax.swing.JLabel jLabel360;
    private javax.swing.JLabel jLabel361;
    private javax.swing.JLabel jLabel362;
    private javax.swing.JLabel jLabel363;
    private javax.swing.JLabel jLabel364;
    private javax.swing.JLabel jLabel365;
    private javax.swing.JLabel jLabel366;
    private javax.swing.JLabel jLabel367;
    private javax.swing.JLabel jLabel368;
    private javax.swing.JLabel jLabel369;
    private javax.swing.JLabel jLabel37;
    private javax.swing.JLabel jLabel370;
    private javax.swing.JLabel jLabel371;
    private javax.swing.JLabel jLabel372;
    private javax.swing.JLabel jLabel373;
    private javax.swing.JLabel jLabel374;
    private javax.swing.JLabel jLabel375;
    private javax.swing.JLabel jLabel376;
    private javax.swing.JLabel jLabel377;
    private javax.swing.JLabel jLabel378;
    private javax.swing.JLabel jLabel379;
    private javax.swing.JLabel jLabel38;
    private javax.swing.JLabel jLabel380;
    private javax.swing.JLabel jLabel381;
    private javax.swing.JLabel jLabel382;
    private javax.swing.JLabel jLabel383;
    private javax.swing.JLabel jLabel384;
    private javax.swing.JLabel jLabel385;
    private javax.swing.JLabel jLabel386;
    private javax.swing.JLabel jLabel387;
    private javax.swing.JLabel jLabel388;
    private javax.swing.JLabel jLabel389;
    private javax.swing.JLabel jLabel39;
    private javax.swing.JLabel jLabel390;
    private javax.swing.JLabel jLabel391;
    private javax.swing.JLabel jLabel392;
    private javax.swing.JLabel jLabel393;
    private javax.swing.JLabel jLabel394;
    private javax.swing.JLabel jLabel395;
    private javax.swing.JLabel jLabel396;
    private javax.swing.JLabel jLabel397;
    private javax.swing.JLabel jLabel398;
    private javax.swing.JLabel jLabel399;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel40;
    private javax.swing.JLabel jLabel400;
    private javax.swing.JLabel jLabel401;
    private javax.swing.JLabel jLabel402;
    private javax.swing.JLabel jLabel403;
    private javax.swing.JLabel jLabel404;
    private javax.swing.JLabel jLabel405;
    private javax.swing.JLabel jLabel406;
    private javax.swing.JLabel jLabel407;
    private javax.swing.JLabel jLabel409;
    private javax.swing.JLabel jLabel41;
    private javax.swing.JLabel jLabel410;
    private javax.swing.JLabel jLabel411;
    private javax.swing.JLabel jLabel412;
    private javax.swing.JLabel jLabel413;
    private javax.swing.JLabel jLabel414;
    private javax.swing.JLabel jLabel415;
    private javax.swing.JLabel jLabel416;
    private javax.swing.JLabel jLabel417;
    private javax.swing.JLabel jLabel418;
    private javax.swing.JLabel jLabel419;
    private javax.swing.JLabel jLabel42;
    private javax.swing.JLabel jLabel420;
    private javax.swing.JLabel jLabel421;
    private javax.swing.JLabel jLabel422;
    private javax.swing.JLabel jLabel43;
    private javax.swing.JLabel jLabel44;
    private javax.swing.JLabel jLabel45;
    private javax.swing.JLabel jLabel46;
    private javax.swing.JLabel jLabel47;
    private javax.swing.JLabel jLabel48;
    private javax.swing.JLabel jLabel49;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel51;
    private javax.swing.JLabel jLabel52;
    private javax.swing.JLabel jLabel53;
    private javax.swing.JLabel jLabel54;
    private javax.swing.JLabel jLabel55;
    private javax.swing.JLabel jLabel56;
    private javax.swing.JLabel jLabel57;
    private javax.swing.JLabel jLabel58;
    private javax.swing.JLabel jLabel59;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel60;
    private javax.swing.JLabel jLabel61;
    private javax.swing.JLabel jLabel62;
    private javax.swing.JLabel jLabel63;
    private javax.swing.JLabel jLabel64;
    private javax.swing.JLabel jLabel65;
    private javax.swing.JLabel jLabel66;
    private javax.swing.JLabel jLabel67;
    private javax.swing.JLabel jLabel68;
    private javax.swing.JLabel jLabel69;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel70;
    private javax.swing.JLabel jLabel71;
    private javax.swing.JLabel jLabel72;
    private javax.swing.JLabel jLabel73;
    private javax.swing.JLabel jLabel74;
    private javax.swing.JLabel jLabel75;
    private javax.swing.JLabel jLabel76;
    private javax.swing.JLabel jLabel77;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel81;
    private javax.swing.JLabel jLabel82;
    private javax.swing.JLabel jLabel83;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JLabel jLabelASTO;
    private javax.swing.JLabel jLabelFT;
    private javax.swing.JLabel jLabelT3;
    private javax.swing.JLabel jLabelT3up;
    private javax.swing.JLabel jLabelTSH;
    private javax.swing.JLabel jLabelt4;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel10;
    private javax.swing.JPanel jPanel11;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel7;
    private javax.swing.JPanel jPanel8;
    private javax.swing.JPanel jPanel9;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JScrollPane jScrollPane3;
    private javax.swing.JLabel judul;
    private javax.swing.JLabel judul1;
    private javax.swing.JPanel main_panel;
    private javax.swing.JLabel mgIgA;
    private javax.swing.JLabel mgIgE;
    private javax.swing.JLabel mgIgG;
    private javax.swing.JLabel mgIgM;
    private javax.swing.JRadioButton neg_BK;
    private javax.swing.JRadioButton neg_DS;
    private javax.swing.JRadioButton neg_PBJ;
    private javax.swing.JRadioButton neg_PE;
    private javax.swing.JRadioButton neg_S;
    private javax.swing.JRadioButton neg_TK;
    private javax.swing.JLabel ngAFP;
    private javax.swing.JLabel nm_dokter;
    private javax.swing.JLabel nm_pasien;
    private javax.swing.JLabel paraAH;
    private javax.swing.JLabel paraAO;
    private javax.swing.JLabel paraBH;
    private javax.swing.JLabel paraBO;
    private javax.swing.JLabel paraCH;
    private javax.swing.JLabel pemeriksaan1;
    private javax.swing.JLabel pemeriksaan2;
    private javax.swing.JRadioButton pos_BK;
    private javax.swing.JRadioButton pos_DS;
    private javax.swing.JRadioButton pos_PBJ;
    private javax.swing.JRadioButton pos_PE;
    private javax.swing.JRadioButton pos_S;
    private javax.swing.JRadioButton pos_TK;
    private javax.swing.JLabel raf;
    private javax.swing.JRadioButton rbtnCRPNeg;
    private javax.swing.JRadioButton rbtnCRPPos;
    private javax.swing.JRadioButton rbtnHBsAgNeg;
    private javax.swing.JRadioButton rbtnHBsAgPos;
    private javax.swing.JRadioButton rbtnRAfNeg;
    private javax.swing.JRadioButton rbtnRAfPos;
    private javax.swing.JRadioButton rbtnTPHANeg;
    private javax.swing.JRadioButton rbtnTPHAPos;
    private javax.swing.JRadioButton rbtnVDRLNeg;
    private javax.swing.JRadioButton rbtnVDRLPos;
    private javax.swing.JRadioButton rbtnWRNeg;
    private javax.swing.JRadioButton rbtnWRPos;
    private javax.swing.JCheckBox ru12;
    private javax.swing.JCheckBox ru18;
    private javax.swing.JCheckBox ru22;
    private javax.swing.JCheckBox ru6;
    private javax.swing.JButton sv_hasil;
    private javax.swing.JButton sv_hematologi;
    private javax.swing.JButton sv_kimia1;
    private javax.swing.JButton sv_kimia2;
    private javax.swing.JButton sv_serologi;
    private javax.swing.JButton sv_tinja;
    private javax.swing.JButton sv_urine;
    private javax.swing.JLabel t3;
    private javax.swing.JLabel t3uptake;
    private javax.swing.JLabel t4;
    private javax.swing.JTable tb_rincian;
    private javax.swing.JLabel tpha;
    private javax.swing.JLabel tsh;
    private javax.swing.JTextField txt1Jam;
    private javax.swing.JTextField txt2Jam;
    private javax.swing.JTextField txt2Jam1_5;
    private javax.swing.JTextField txt3Jam;
    private javax.swing.JTextField txtAFP;
    private javax.swing.JTextField txtALT;
    private javax.swing.JTextField txtAST;
    private javax.swing.JTextField txtASTO;
    private javax.swing.JTextField txtAlbumin;
    private javax.swing.JTextField txtAlfa1Globulin;
    private javax.swing.JTextField txtAlfa2Globulin;
    private javax.swing.JTextField txtAlfaHBDH;
    private javax.swing.JTextField txtAsamUrat;
    private javax.swing.JTextField txtBasofil;
    private javax.swing.JTextField txtBatang;
    private javax.swing.JTextField txtBeratBadan;
    private javax.swing.JTextField txtBeratBadan2;
    private javax.swing.JTextField txtBetaGlobulin;
    private javax.swing.JTextField txtBetaLipoprotein;
    private javax.swing.JTextField txtBilirubinDirek;
    private javax.swing.JTextField txtBilirubinIndirek;
    private javax.swing.JTextField txtBilirubinTotal;
    private javax.swing.JTextField txtCCT;
    private javax.swing.JTextField txtCHE;
    private javax.swing.JTextField txtCK;
    private javax.swing.JTextField txtCa;
    private javax.swing.JTextField txtCl;
    private javax.swing.JTextField txtEA;
    private javax.swing.JTextField txtElektroAlbumin;
    private javax.swing.JTextField txtEosinofil;
    private javax.swing.JTextField txtEritrosit;
    private javax.swing.JTextField txtFTI;
    private javax.swing.JTextField txtFosfatAsamTotal;
    private javax.swing.JTextField txtFosfataseAlkali;
    private javax.swing.JTextField txtGamaGT;
    private javax.swing.JTextField txtGamaGlobulin;
    private javax.swing.JTextField txtGlobulin;
    private javax.swing.JTextField txtGolDarah;
    private javax.swing.JTextField txtHER_MCH;
    private javax.swing.JTextField txtHbA1c;
    private javax.swing.JTextField txtHdl;
    private javax.swing.JTextField txtHematokrit;
    private javax.swing.JTextField txtHemoglobin;
    private javax.swing.JTextField txtIgA;
    private javax.swing.JTextField txtIgE;
    private javax.swing.JTextField txtIgG;
    private javax.swing.JTextField txtIgM;
    private javax.swing.JTextField txtIndeksIkterus;
    private javax.swing.JTextField txtK;
    private javax.swing.JTextField txtKHER_MCHC;
    private javax.swing.JTextField txtKolesterolTotal;
    private javax.swing.JTextField txtKreatinin;
    private javax.swing.JTextField txtKreatininDarah;
    private javax.swing.JTextField txtKreatininUrin;
    private javax.swing.JTextField txtKunkel;
    private javax.swing.JTextField txtKurvaPuasa;
    private javax.swing.JTextField txtLDH;
    private javax.swing.JTextField txtLED;
    private javax.swing.JTextField txtLdl;
    private javax.swing.JTextField txtLeukosit;
    private javax.swing.JTextField txtLimfosit;
    private javax.swing.JTextField txtLipidaTotal;
    private javax.swing.JTextField txtMalaria;
    private javax.swing.JTextField txtMasaPembekuan;
    private javax.swing.JTextField txtMasaPendarahan;
    private javax.swing.JTextField txtMonosit;
    private javax.swing.JTextField txtNa;
    private javax.swing.JTextField txtP;
    private javax.swing.JTextField txtPembendungan;
    private javax.swing.JTextField txtPk11;
    private javax.swing.JTextField txtPk16;
    private javax.swing.JTextField txtPostprandial;
    private javax.swing.JTextField txtPostprandial1;
    private javax.swing.JTextField txtProteinTotal;
    private javax.swing.JTextField txtPuasa;
    private javax.swing.JTextField txtReaksiLE;
    private javax.swing.JTextField txtResistensiOsmotik;
    private javax.swing.JTextField txtRetensiBSP;
    private javax.swing.JTextField txtRetikulosit;
    private javax.swing.JTextField txtRetraksi;
    private javax.swing.JTextField txtSegmen;
    private javax.swing.JTextField txtSelLE;
    private javax.swing.JTextField txtT3;
    private javax.swing.JTextField txtT3Uptake;
    private javax.swing.JTextField txtT4;
    private javax.swing.JTextField txtTSH;
    private javax.swing.JTextField txtTTT;
    private javax.swing.JTextField txtTinggiBadan;
    private javax.swing.JTextField txtTinggiBadan2;
    private javax.swing.JTextField txtToleransi;
    private javax.swing.JTextField txtTrigliserida;
    private javax.swing.JTextField txtTrombosit;
    private javax.swing.JTextField txtUreaClearance;
    private javax.swing.JTextField txtUreum;
    private javax.swing.JTextField txtUreumDarah;
    private javax.swing.JTextField txtUreumUrin;
    private javax.swing.JTextField txtVER_MCH;
    private javax.swing.JTextField txtVolumUrin;
    private javax.swing.JTextField txtVolumUrin2;
    private javax.swing.JTextField txtWaktuUrin;
    private javax.swing.JTextField txtWaktuUrin2;
    private javax.swing.JTextField txtWestergren;
    private javax.swing.JLabel typhusH;
    private javax.swing.JLabel typhusO;
    private javax.swing.JLabel ugEA;
    private javax.swing.JLabel vdrl;
    private javax.swing.JLabel wr;
    // End of variables declaration//GEN-END:variables

public void resetFormUrin() {
    // Kolom teks dan combo box
    cmbWarna.setSelectedIndex(0);
    cmbKejernihan.setSelectedIndex(0);
    cmbBeratJenis.setSelectedIndex(0);
    cmbReaksi.setSelectedIndex(0);
    cmbProtein.setSelectedIndex(0);
    cmbReduksi.setSelectedIndex(0);
    cmbSendimenEritrosit.setSelectedIndex(0);
    cmbLekosit.setSelectedIndex(0);
    cmbEpitel.setSelectedIndex(0);
    cmbKristal.setSelectedIndex(0);
    cmbKristal2.setSelectedIndex(0);
    cmbBakteri.setSelectedIndex(0);
    cmbBilirubin.setSelectedIndex(0);
    cmbUrobilinogen.setSelectedIndex(0);
    cmbUrobilin.setSelectedIndex(0);
    cmbNitrit.setSelectedIndex(0);

    // Radio button (clearSelection)
    groupEsbach.clearSelection();
    groupBenceJones.clearSelection();
    groupBendaKeton.clearSelection();
    groupDarahSamar.clearSelection();
    groupTesKehamilan.clearSelection();
    groupSilinder.clearSelection();
    
    // Cek button
    ru6.setSelected(false);
    ru12.setSelected(false);
    ru18.setSelected(false);
    ru22.setSelected(false);
}

public void resetFormHematologi() {
    txtHemoglobin.setText("");
    txtHematokrit.setText("");
    txtEritrosit.setText("");
    txtVER_MCH.setText("");
    txtHER_MCH.setText("");
    txtKHER_MCHC.setText("");
    txtRetikulosit.setText("");
    txtLeukosit.setText("");
    txtBasofil.setText("");
    txtEosinofil.setText("");
    txtBatang.setText("");
    txtSegmen.setText("");
    txtLimfosit.setText("");
    txtMonosit.setText("");
    txtLED.setText("");
    txtWestergren.setText("");
    txtTrombosit.setText("");
    txtMasaPendarahan.setText("");
    txtMasaPembekuan.setText("");
    txtPembendungan.setText("");
    txtRetraksi.setText("");
    txtResistensiOsmotik.setText("");
    txtSelLE.setText("");
    txtReaksiLE.setText("");
    txtMalaria.setText("");
    txtGolDarah.setText("");
}

public void resetFormSerologi() {
    // Text Field
    txtAFP.setText("");
    txtEA.setText("");
    txtIgG.setText("");
    txtIgA.setText("");
    txtIgM.setText("");
    txtIgE.setText("");
    txtASTO.setText("");
    txtT4.setText("");
    txtT3Uptake.setText("");
    txtFTI.setText("");
    txtT3.setText("");
    txtTSH.setText("");

    // ComboBox (set ke indeks pertama)
    cmbAntiHBs.setSelectedIndex(0);
    cmbHbeAg.setSelectedIndex(0);
    cmbAntiHBe.setSelectedIndex(0);
    cmbAntiHBc.setSelectedIndex(0);
    cmbAntiHA.setSelectedIndex(0);

    cmbTyphusH.setSelectedIndex(0);
    cmbParatyphusAH.setSelectedIndex(0);
    cmbParatyphusBH.setSelectedIndex(0);
    cmbParatyphusCH.setSelectedIndex(0);
    cmbTyphusO.setSelectedIndex(0);
    cmbParatyphusAO.setSelectedIndex(0);
    cmbParatyphusBO.setSelectedIndex(0);
//    cmbParatyphusCO.setSelectedIndex(0);

    // Radio Button (kosongkan ButtonGroup)
    groupTPHA.clearSelection();
    groupVDRL.clearSelection();
    groupWR.clearSelection();
    groupHBsAg.clearSelection();
    groupCRP.clearSelection();
    groupRAF.clearSelection();
}

public void resetFormKimia1() {
    txtBilirubinTotal.setText("");
    txtBilirubinDirek.setText("");
    txtBilirubinIndirek.setText("");
    txtIndeksIkterus.setText("");
    txtFosfataseAlkali.setText("");
    txtFosfatAsamTotal.setText("");
    txtProteinTotal.setText("");
    txtAlbumin.setText("");
    txtGlobulin.setText("");
    txtElektroAlbumin.setText("");
    txtAlfa1Globulin.setText("");
    txtAlfa2Globulin.setText("");
    txtBetaGlobulin.setText("");
    txtGamaGlobulin.setText("");
    txtRetensiBSP.setText("");
    
    txtTTT.setText("");
    txtKunkel.setText("");
    txtLipidaTotal.setText("");
    txtKolesterolTotal.setText("");
    txtHdl.setText("");
    txtLdl.setText("");
    txtTrigliserida.setText("");
    txtBetaLipoprotein.setText("");
    txtUreum.setText("");
    txtKreatinin.setText("");
    txtAsamUrat.setText("");
    txtCa.setText("");
    txtP.setText("");
    txtNa.setText("");
    txtK.setText("");
    txtCl.setText("");
}

public void resetFormKimia2() {
    txtPuasa.setText("");
    txtPostprandial.setText("");
    txtKurvaPuasa.setText("");
    txtPk11.setText("");
    txtPk16.setText("");
    txtToleransi.setText("");
    txt1Jam.setText("");
    txt2Jam.setText("");
    txt3Jam.setText("");
    txt2Jam1_5.setText("");
    txtAST.setText("");
    txtALT.setText("");
    txtLDH.setText("");
    txtAlfaHBDH.setText("");
    cbReduksi_puasa.setSelectedIndex(0);
    cbBdKeton_puasa.setSelectedIndex(0);
    txtHbA1c.setText("");
    txtCCT.setText("");
    txtKreatininDarah.setText("");
    txtKreatininUrin.setText("");
    txtVolumUrin.setText("");
    txtWaktuUrin.setText("");
    txtTinggiBadan.setText("");
    txtBeratBadan.setText("");
    txtUreaClearance.setText("");
    txtUreumDarah.setText("");
    txtUreumUrin.setText("");
    txtVolumUrin2.setText("");
    txtWaktuUrin2.setText("");
    txtTinggiBadan2.setText("");
    txtBeratBadan2.setText("");
    txtCK.setText("");
    txtGamaGT.setText("");
    txtCHE.setText("");
}

public void resetFormTinja(){
    TWarna.setText("");
    TLekosit.setText("");
    TEritrosit.setText("");
    TKonsistensi.setSelectedItem(0);
    groupLendir.clearSelection();
    groupDarah.clearSelection();
    groupEcoli.clearSelection();
    groupEhistolytica.clearSelection();
    groupTelor.clearSelection();
    groupAnky.clearSelection();
    groupTrichiuris.clearSelection();
    groupLain.clearSelection();
    groupAmylum.clearSelection();
    groupLemak.clearSelection();
    groupSerat.clearSelection();
    groupSeratotot.clearSelection();
    groupDasar.clearSelection();
}

private void tambahBarisJikaAda(DefaultTableModel model, String namaPemeriksaan, String Hasil, String NamaLayanan) {
    if (Hasil != null && !Hasil.trim().isEmpty()) {
        model.addRow(new Object[]{namaPemeriksaan, Hasil, NamaLayanan});
    }
}

public void tampilkanHasilUrineKeTabel() {
//    // Ambil model tabel
//    DefaultTableModel model = (DefaultTableModel) tb_rincian.getModel();
//
//    // Tambahkan baris hasil pemeriksaan satu per satu
//    tambahBarisJikaAda(model,"Warna", cmbWarna.getSelectedItem().toString(), "Urine");
//    tambahBarisJikaAda(model,"Kejernihan", cmbKejernihan.getSelectedItem().toString(), "Urine");
//    tambahBarisJikaAda(model,"Berat Jenis", cmbBeratJenis.getSelectedItem().toString(), "Urine");
//    tambahBarisJikaAda(model,"Reaksi", cmbReaksi.getSelectedItem().toString(), "Urine");
//    tambahBarisJikaAda(model,"Protein", cmbProtein.getSelectedItem().toString(), "Urine");
//    tambahBarisJikaAda(model,"Reduksi", cmbReduksi.getSelectedItem().toString(), "Urine");
//    tambahBarisJikaAda(model,"Sendimen Eritrosit", cmbSendimenEritrosit.getSelectedItem().toString(), "Urine");
//    tambahBarisJikaAda(model,"Lekosi", cmbLekosit.getSelectedItem().toString(), "Urine");
//    tambahBarisJikaAda(model,"Epitel", cmbEpitel.getSelectedItem().toString(), "Urine");
//    tambahBarisJikaAda(model,"Kristal Jenis", cmbKristal.getSelectedItem().toString(), "Urine");
//    tambahBarisJikaAda(model,"Kristal Bentuk", cmbKristal2.getSelectedItem().toString(), "Urine");
//    tambahBarisJikaAda(model,"Bakteri", cmbBakteri.getSelectedItem().toString(), "Urine");
//    tambahBarisJikaAda(model,"Bilirubin", cmbBilirubin.getSelectedItem().toString(), "Urine");
//    tambahBarisJikaAda(model,"Urobilinogen", cmbUrobilinogen.getSelectedItem().toString(), "Urine");
//    tambahBarisJikaAda(model,"Urobilin", cmbUrobilin.getSelectedItem().toString(), "Urine");
//    tambahBarisJikaAda(model,"Nitrit", cmbNitrit.getSelectedItem().toString(), "Urine");
//
//    // Contoh jika kamu pakai radio button untuk tes kehamilan
//    String hasilPE = pos_PE.isSelected() ? "Positif" : neg_PE.isSelected() ? "Negatif" : "";
//    String hasilPBJ = pos_PBJ.isSelected() ? "Positif" : neg_PBJ.isSelected() ? "Negatif" : "";
//    String hasilBK = pos_BK.isSelected() ? "Positif" : neg_BK.isSelected() ? "Negatif" : "";
//    String hasilDS = pos_DS.isSelected() ? "Positif" : neg_DS.isSelected() ? "Negatif" : "";
//    String hasilTK = pos_TK.isSelected() ? "Positif" : neg_TK.isSelected() ? "Negatif" : "";
//    String hasilS = pos_S.isSelected() ? "Positif" : neg_S.isSelected() ? "Negatif" : "";
//    
//    tambahBarisJikaAda(model,"Protein Esbach", hasilPE, "Urine");
//    tambahBarisJikaAda(model,"Protein Esbach Jones", hasilPBJ, "Urine");
//    tambahBarisJikaAda(model,"Benda Keton", hasilBK, "Urine");
//    tambahBarisJikaAda(model,"Darah Samar", hasilDS, "Urine");
//    tambahBarisJikaAda(model,"Tes Kehamilan", hasilTK, "Urine");
//    tambahBarisJikaAda(model,"Silinder", hasilS, "Urine");
//     


    // Ambil model tabel
    DefaultTableModel model = (DefaultTableModel) tb_rincian.getModel();

    // Tambahkan baris hasil pemeriksaan satu per satu
    tambahBarisJikaAda(model,"Warna", cmbWarna.getSelectedItem().toString(), "Urine");
    tambahBarisJikaAda(model,"Kejernihan", cmbKejernihan.getSelectedItem().toString(), "Urine");
    tambahBarisJikaAda(model,"Berat Jenis", cmbBeratJenis.getSelectedItem().toString(), "Urine");
    tambahBarisJikaAda(model,"Reaksi", cmbReaksi.getSelectedItem().toString(), "Urine");
    tambahBarisJikaAda(model,"Protein", cmbProtein.getSelectedItem().toString(), "Urine");
    tambahBarisJikaAda(model,"Reduksi", cmbReduksi.getSelectedItem().toString(), "Urine");
    tambahBarisJikaAda(model,"Sendimen Eritrosit", cmbSendimenEritrosit.getSelectedItem().toString(), "Urine");
    tambahBarisJikaAda(model,"Lekosi", cmbLekosit.getSelectedItem().toString(), "Urine");
    tambahBarisJikaAda(model,"Epitel", cmbEpitel.getSelectedItem().toString(), "Urine");
    tambahBarisJikaAda(model,"Kristal Jenis", cmbKristal.getSelectedItem().toString(), "Urine");
    tambahBarisJikaAda(model,"Kristal Bentuk", cmbKristal2.getSelectedItem().toString(), "Urine");
    tambahBarisJikaAda(model,"Bakteri", cmbBakteri.getSelectedItem().toString(), "Urine");
    tambahBarisJikaAda(model,"Bilirubin", cmbBilirubin.getSelectedItem().toString(), "Urine");
    tambahBarisJikaAda(model,"Urobilinogen", cmbUrobilinogen.getSelectedItem().toString(), "Urine");
    tambahBarisJikaAda(model,"Urobilin", cmbUrobilin.getSelectedItem().toString(), "Urine");
    tambahBarisJikaAda(model,"Nitrit", cmbNitrit.getSelectedItem().toString(), "Urine");

    // Contoh jika kamu pakai radio button untuk tes kehamilan
    String hasilPE = pos_PE.isSelected() ? "Positif" : neg_PE.isSelected() ? "Negatif" : "";
    String hasilPBJ = pos_PBJ.isSelected() ? "Positif" : neg_PBJ.isSelected() ? "Negatif" : "";
    String hasilBK = pos_BK.isSelected() ? "Positif" : neg_BK.isSelected() ? "Negatif" : "";
    String hasilDS = pos_DS.isSelected() ? "Positif" : neg_DS.isSelected() ? "Negatif" : "";
    String hasilTK = pos_TK.isSelected() ? "Positif" : neg_TK.isSelected() ? "Negatif" : "";
    String hasilS = pos_S.isSelected() ? "Positif" : neg_S.isSelected() ? "Negatif" : "";
    
    tambahBarisJikaAda(model,"Protein Esbach", hasilPE, "Urine");
    tambahBarisJikaAda(model,"Protein Esbach Jones", hasilPBJ, "Urine");
    tambahBarisJikaAda(model,"Benda Keton", hasilBK, "Urine");
    tambahBarisJikaAda(model,"Darah Samar", hasilDS, "Urine");
    tambahBarisJikaAda(model,"Tes Kehamilan", hasilTK, "Urine");
    tambahBarisJikaAda(model,"Silinder", hasilS, "Urine");

    // Tambahan untuk Checkbox Reduksi Urin 4 Porsi
    java.util.List<String> listReduksi4Porsi = new java.util.ArrayList<>();
    if (ru6.isSelected()) listReduksi4Porsi.add("6.00");
    if (ru12.isSelected()) listReduksi4Porsi.add("12.00");
    if (ru18.isSelected()) listReduksi4Porsi.add("18.00");
    if (ru22.isSelected()) listReduksi4Porsi.add("22.00");
    String hasilReduksi4Porsi = String.join(", ", listReduksi4Porsi);

    tambahBarisJikaAda(model, "Reduksi Urin 4 Porsi", hasilReduksi4Porsi, "Urine");

}

public void tampilkanHasilHematologiKeTabel() {
    // Ambil model tabel
    DefaultTableModel model = (DefaultTableModel) tb_rincian.getModel();

    // Tambahkan baris hasil pemeriksaan satu per satu
    tambahBarisJikaAda(model,"Hemoglobin", txtHemoglobin.getText(), "Hematologi");
    tambahBarisJikaAda(model,"Hematokrit", txtHematokrit.getText(), "Hematologi");
    tambahBarisJikaAda(model,"Eritrosit", txtEritrosit.getText(), "Hematologi");
    tambahBarisJikaAda(model,"VER MCH", txtVER_MCH.getText(), "Hematologi");
    tambahBarisJikaAda(model,"HER MCH", txtHER_MCH.getText(), "Hematologi");
    tambahBarisJikaAda(model,"KHER MCHC", txtKHER_MCHC.getText(), "Hematologi");
    tambahBarisJikaAda(model,"Rerikulosit", txtRetikulosit.getText(), "Hematologi");
    tambahBarisJikaAda(model,"Leukosit", txtLeukosit.getText(), "Hematologi");
    tambahBarisJikaAda(model,"Basofil", txtBasofil.getText(), "Hematologi");
    tambahBarisJikaAda(model,"Eosinofil", txtEosinofil.getText(), "Hematologi");
    tambahBarisJikaAda(model,"Batang", txtBatang.getText(), "Hematologi");
    tambahBarisJikaAda(model,"Segmen", txtSegmen.getText(), "Hematologi");
    tambahBarisJikaAda(model,"Limfosit", txtLimfosit.getText(), "Hematologi");
    tambahBarisJikaAda(model,"Monosit", txtMonosit.getText(), "Hematologi");
    tambahBarisJikaAda(model,"LED", txtLED.getText(), "Hematologi");
    tambahBarisJikaAda(model,"Westergren", txtWestergren.getText(), "Hematologi");
    tambahBarisJikaAda(model,"Trombosit", txtTrombosit.getText(), "Hematologi");
    tambahBarisJikaAda(model,"Masa Pendarahan", txtMasaPendarahan.getText(), "Hematologi");
    tambahBarisJikaAda(model,"Masa embekuan", txtMasaPembekuan.getText(), "Hematologi");
    tambahBarisJikaAda(model,"Nitrit", txtPembendungan.getText(), "Hematologi");
    tambahBarisJikaAda(model,"Retraksi", txtRetraksi.getText(), "Hematologi");
    tambahBarisJikaAda(model,"Resistensi Osmotik", txtResistensiOsmotik.getText(), "Hematologi");
    tambahBarisJikaAda(model,"SelLE", txtSelLE.getText(), "Hematologi");
    tambahBarisJikaAda(model,"ReaksiLE", txtReaksiLE.getText(), "Hematologi");
    tambahBarisJikaAda(model,"Malaria", txtMalaria.getText(), "Hematologi");
    tambahBarisJikaAda(model,"GolDarah", txtGolDarah.getText(), "Hematologi");
}

public void tampilkanHasilSerologiKeTabel() {
    DefaultTableModel model = (DefaultTableModel) tb_rincian.getModel();//Ambil Tabel Model

    tambahBarisJikaAda(model,"Anti - HBs", cmbAntiHBs.getSelectedItem().toString(), "Serologi");
    tambahBarisJikaAda(model,"Hbe Ag", cmbHbeAg.getSelectedItem().toString(), "Serologi");
    tambahBarisJikaAda(model,"Anti - HBe", cmbAntiHBe.getSelectedItem().toString(), "Serologi");
    tambahBarisJikaAda(model,"Anti - HBc", cmbAntiHBc.getSelectedItem().toString(), "Serologi");
    tambahBarisJikaAda(model,"Anti - HA", cmbAntiHA.getSelectedItem().toString(), "Serologi");
    tambahBarisJikaAda(model,"Typhus H", cmbTyphusH.getSelectedItem().toString(), "Serologi");
    tambahBarisJikaAda(model,"Paratyphus A H", cmbParatyphusAH.getSelectedItem().toString(), "Serologi");
    tambahBarisJikaAda(model,"Paratyphus B H", cmbParatyphusBH.getSelectedItem().toString(), "Serologi");
    tambahBarisJikaAda(model,"Paratyphus C H", cmbParatyphusCH.getSelectedItem().toString(), "Serologi");
    tambahBarisJikaAda(model,"Typhus O", cmbTyphusO.getSelectedItem().toString(), "Serologi");
    tambahBarisJikaAda(model,"Paratyphus A O", cmbParatyphusAO.getSelectedItem().toString(), "Serologi");
    tambahBarisJikaAda(model,"Paratyphus B O", cmbParatyphusBO.getSelectedItem().toString(), "Serologi");
//    tambahBarisJikaAda(model,"Paratyphus C O", cmbParatyphusCO.getSelectedItem().toString(), "Serologi");

    tambahBarisJikaAda(model,"AFP (alfa-fetoprotein)", txtAFP.getText(), "Serologi");
    tambahBarisJikaAda(model,"EA (carcing-embryonic Ag)", txtEA.getText(), "Serologi");
    tambahBarisJikaAda(model,"Imunoglobulin : IgG", txtIgG.getText(), "Serologi");
    tambahBarisJikaAda(model,"IgA", txtIgA.getText(), "Serologi");
    tambahBarisJikaAda(model,"IgM", txtIgM.getText(), "Serologi");
    tambahBarisJikaAda(model,"IgE", txtIgE.getText(), "Serologi");
    tambahBarisJikaAda(model,"ASTO", txtASTO.getText(), "Serologi");
    tambahBarisJikaAda(model,"T4", txtT4.getText(), "Serologi");
    tambahBarisJikaAda(model,"T3 Uptake", txtT3Uptake.getText(), "Serologi");
    tambahBarisJikaAda(model,"FTI", txtFTI.getText(), "Serologi");
    tambahBarisJikaAda(model,"T3", txtT3.getText(), "Serologi");
    tambahBarisJikaAda(model,"TSH", txtTSH.getText(), "Serologi");

    String hasilTPHA = rbtnTPHAPos.isSelected() ? "Positif" : rbtnTPHANeg.isSelected() ? "Negatif" : "";
    String hasilVDRLN = rbtnVDRLPos.isSelected() ? "Positif" : rbtnVDRLNeg.isSelected() ? "Negatif" : "";
    String hasilWR = rbtnWRPos.isSelected() ? "Positif" : rbtnWRNeg.isSelected() ? "Negatif" : "";
    String hasilHBsAg = rbtnHBsAgPos.isSelected() ? "Positif" : rbtnHBsAgNeg.isSelected() ? "Negatif" : "";
    String hasilCRP = rbtnCRPPos.isSelected() ? "Positif" : rbtnCRPNeg.isSelected() ? "Negatif" : "";
    String hasiRAf = rbtnRAfNeg.isSelected() ? "Positif" : rbtnRAfNeg.isSelected() ? "Negatif" : "";
    
    tambahBarisJikaAda(model,"TPHA", hasilTPHA, "Serologi");
    tambahBarisJikaAda(model,"VDRL", hasilVDRLN, "Serologi");
    tambahBarisJikaAda(model,"WR", hasilWR, "Serologi");
    tambahBarisJikaAda(model,"HBsAg", hasilHBsAg, "Serologi");
    tambahBarisJikaAda(model,"CRP", hasilCRP, "Serologi");
    tambahBarisJikaAda(model,"RAF", hasiRAf, "Serologi");
     
}

public void tampilkanHasilKimia1KeTabel() {
    DefaultTableModel model = (DefaultTableModel) tb_rincian.getModel();//Ambil Tabel Model
    
    tambahBarisJikaAda(model,"Bilirubin Total", txtBilirubinTotal.getText(), "Kimia 1");
    tambahBarisJikaAda(model,"Bilirubin Direk", txtBilirubinDirek.getText(), "Kimia 1");
    tambahBarisJikaAda(model,"Bilirubin Indirek", txtBilirubinIndirek.getText(), "Kimia 1");
    tambahBarisJikaAda(model,"Indeks Ikterus", txtIndeksIkterus.getText(), "Kimia 1");
    tambahBarisJikaAda(model,"Fosfatase Alkali", txtFosfataseAlkali.getText(), "Kimia 1");
    tambahBarisJikaAda(model,"FosfatAsam Total", txtFosfatAsamTotal.getText(), "Kimia 1");
    tambahBarisJikaAda(model,"Protein Total", txtProteinTotal.getText(), "Kimia 1");
    tambahBarisJikaAda(model,"Albumin", txtAlbumin.getText(), "Kimia 1");
    tambahBarisJikaAda(model,"Globulin", txtGlobulin.getText(), "Kimia 1");
    tambahBarisJikaAda(model,"Elektro Albumin", txtElektroAlbumin.getText(), "Kimia 1");
    tambahBarisJikaAda(model,"Alfa 1 Globulin", txtAlfa1Globulin.getText(), "Kimia 1");
    tambahBarisJikaAda(model,"Alfa 2 Globulin", txtAlfa2Globulin.getText(), "Kimia 1");
    tambahBarisJikaAda(model,"Beta Globulin", txtBetaGlobulin.getText(), "Kimia 1");
    tambahBarisJikaAda(model,"Gama Globulin", txtGamaGlobulin.getText(), "Kimia 1");
    tambahBarisJikaAda(model,"Retensi BSP", txtRetensiBSP.getText(), "Kimia 1");
    tambahBarisJikaAda(model,"TTT", txtTTT.getText(), "Kimia 1");
    tambahBarisJikaAda(model,"Kunkel", txtKunkel.getText(), "Kimia 1");
    tambahBarisJikaAda(model,"Lipida Total", txtLipidaTotal.getText(), "Kimia 1");
    tambahBarisJikaAda(model,"Kolesterol Total", txtKolesterolTotal.getText(), "Kimia 1");
    tambahBarisJikaAda(model,"HDL", txtHdl.getText(), "Kimia 1");
    tambahBarisJikaAda(model,"LDL", txtLdl.getText(), "Kimia 1");
    tambahBarisJikaAda(model,"Trigli serida", txtTrigliserida.getText(), "Kimia 1");
    tambahBarisJikaAda(model,"Beta Lipoprotein", txtBetaLipoprotein.getText(), "Kimia 1");
    tambahBarisJikaAda(model,"Ureum", txtUreum.getText(), "Kimia 1");
    tambahBarisJikaAda(model,"Kreatinin", txtKreatinin.getText(), "Kimia 1");
    tambahBarisJikaAda(model,"AsamUrat", txtAsamUrat.getText(), "Kimia 1");
    tambahBarisJikaAda(model,"Ca", txtCa.getText(), "Kimia 1");
    tambahBarisJikaAda(model,"P", txtP.getText(), "Kimia 1");
    tambahBarisJikaAda(model,"Na", txtNa.getText(), "Kimia 1");
    tambahBarisJikaAda(model,"K", txtK.getText(), "Kimia 1");
    tambahBarisJikaAda(model,"Cl", txtCl.getText(), "Kimia 1");
}

public void tampilkanHasilKimia2KeTabel() {
    DefaultTableModel model = (DefaultTableModel) tb_rincian.getModel();//Ambil Tabel Model
    
    tambahBarisJikaAda(model,"Puasa [N 80-110 mg/dl]",txtPuasa.getText(), "Kimia 2");
    tambahBarisJikaAda(model,"Postprandial [N : 140]",txtPostprandial.getText(), "Kimia 2");
    tambahBarisJikaAda(model,"Kurva Puasa",txtKurvaPuasa.getText(), "Kimia 2");
    tambahBarisJikaAda(model,"Puasa Pukul 11",txtPk11.getText(), "Kimia 2");
    tambahBarisJikaAda(model,"Puasa Pukul 16",txtPk16.getText(), "Kimia 2");
    tambahBarisJikaAda(model,"Toleransi Puasa",txtToleransi.getText(), "Kimia 2");
    tambahBarisJikaAda(model,"Toleransi Puasa Setelah 1 Jam | 1/2",txt1Jam.getText(), "Kimia 2");
    tambahBarisJikaAda(model,"Toleransi Puasa Setelah 2 Jam | 1",txt2Jam.getText(), "Kimia 2");
    tambahBarisJikaAda(model,"Toleransi Puasa Setelah 3 Jam | 1,5",txt3Jam.getText(), "Kimia 2");
    tambahBarisJikaAda(model,"Toleransi Puaasa Setelah 2 Jam berulang",txt2Jam1_5.getText(), "Kimia 2");
    tambahBarisJikaAda(model,"AST [SGOT]",txtAST.getText(), "Kimia 2");
    tambahBarisJikaAda(model,"ALT [SGPT]",txtALT.getText(), "Kimia 2");
    tambahBarisJikaAda(model,"LDH",txtLDH.getText(), "Kimia 2");
    tambahBarisJikaAda(model,"Alfa HBDH",txtAlfaHBDH.getText(), "Kimia 2");
    tambahBarisJikaAda(model,"Reduksi",cbReduksi_puasa.getSelectedItem().toString(), "Kimia 2");
    tambahBarisJikaAda(model,"Benda Keton",cbBdKeton_puasa.getSelectedItem().toString(), "Kimia 2");
    tambahBarisJikaAda(model,"Glycosylated Hemaglobin [HbA1]:",txtHbA1c.getText(), "Kimia 2");
    tambahBarisJikaAda(model,"Creatinine Clearance [CCT]",txtCCT.getText(), "Kimia 2");
    tambahBarisJikaAda(model,"Kreatinin Darah",txtKreatininDarah.getText(), "Kimia 2");
    tambahBarisJikaAda(model,"Kreatinin Urin",txtKreatininUrin.getText(), "Kimia 2");
    tambahBarisJikaAda(model,"Volum Urin CCT",txtVolumUrin.getText(), "Kimia 2");
    tambahBarisJikaAda(model,"Waktu Urin CCT",txtWaktuUrin.getText(), "Kimia 2");
    tambahBarisJikaAda(model,"Tinggi Badan CCT",txtTinggiBadan.getText(), "Kimia 2");
    tambahBarisJikaAda(model,"Berat Badan CCT",txtBeratBadan.getText(), "Kimia 2");
    tambahBarisJikaAda(model,"Urea Clearance",txtUreaClearance.getText(), "Kimia 2");
    tambahBarisJikaAda(model,"Ureum Darah",txtUreumDarah.getText(), "Kimia 2");
    tambahBarisJikaAda(model,"Ureum Urin",txtUreumUrin.getText(), "Kimia 2");
    tambahBarisJikaAda(model,"Volume Urin Cs",txtVolumUrin2.getText(), "Kimia 2");
    tambahBarisJikaAda(model,"Waktu Urin Cs",txtWaktuUrin2.getText(), "Kimia 2");
    tambahBarisJikaAda(model,"Tinggi Badan Cs",txtTinggiBadan2.getText(), "Kimia 2");
    tambahBarisJikaAda(model,"Berat Badan Cs",txtBeratBadan2.getText(), "Kimia 2");
    tambahBarisJikaAda(model,"CK [CPK]",txtCK.getText(), "Kimia 2");
    tambahBarisJikaAda(model,"Gama GT",txtGamaGT.getText(), "Kimia 2");
    tambahBarisJikaAda(model,"CH",txtCHE.getText(), "Kimia 2");
}

public void tampilkanHasilTinjaKeTabel() {
    DefaultTableModel model = (DefaultTableModel) tb_rincian.getModel();//Ambil Tabel Model
    
    tambahBarisJikaAda(model,"Warna",TWarna.getText(), "Tinja");
    tambahBarisJikaAda(model,"Lekosi",TLekosit.getText(), "Tinja");
    tambahBarisJikaAda(model,"Eritrosit",TEritrosit.getText(), "Tinja");
    
    String hasilL = TLendirP.isSelected() ? "Positif" : TLendirN.isSelected() ? "Negatif" : "";
    String hasilD = TDarahP.isSelected() ? "Positif" : TDarahN.isSelected() ? "Negatif" : "";
    String hasilN = TNanahP.isSelected() ? "Positif" : TNanahN.isSelected() ? "Negatif" : "";
    String hasilEc = TEcoliP.isSelected() ? "Positif" : TEcoliN.isSelected() ? "Negatif" : "";
    String hasilEh = TEhistolyticaP.isSelected() ? "Positif" : TEhistolyticaN.isSelected() ? "Negatif" : "";
    String hasilT = TTelurcacingP.isSelected() ? "Positif" : TTelurcacingN.isSelected() ? "Negatif" : "";
    String hasilA = TAnkylotomaP.isSelected() ? "Positif" : TAnkylotomaN.isSelected() ? "Negatif" : "";
    String hasilLL = TLLP.isSelected() ? "Positif" : TLLN.isSelected() ? "Negatif" : "";
    String hasilAM = TAmylumP.isSelected() ? "Positif" : TAmylumN.isSelected() ? "Negatif" : "";
    String hasilTri = TTrichiurisP.isSelected() ? "Positif" : TTrichiurisN.isSelected() ? "Negatif" : "";
    
    String hasilLE = TLemakP.isSelected() ? "Positif" : TLemakN.isSelected() ? "Negatif" : "";
    String hasilSe = TSeratP.isSelected() ? "Positif" : TSeratN.isSelected() ? "Negatif" : "";
    String hasilSO = TSeratototP.isSelected() ? "Positif" : TSeratototN.isSelected() ? "Negatif" : "";
    String hasilDS = TDarahsamarP.isSelected() ? "Positif" : TDarahsamarN.isSelected() ? "Negatif" : "";
    
    tambahBarisJikaAda(model,"Lendir", hasilL, "Tinja");
    tambahBarisJikaAda(model,"Darah", hasilD, "Tinja");
    tambahBarisJikaAda(model,"Nanah", hasilN, "Tinja");
    tambahBarisJikaAda(model,"E. Coli", hasilEc, "Tinja");
    tambahBarisJikaAda(model,"E. Histolytica", hasilEh, "Tinja");
    tambahBarisJikaAda(model,"Telur cacing Ascaris", hasilT, "Tinja");
    tambahBarisJikaAda(model,"Ankylotoma", hasilA, "Tinja");
    tambahBarisJikaAda(model,"Trichiuris", hasilTri, "Tinja");
    tambahBarisJikaAda(model,"Amylum", hasilTri, "Tinja");
    tambahBarisJikaAda(model,"Lemak", hasilLE, "Tinja");
    tambahBarisJikaAda(model,"Serat Tumbuh-tumbuhan", hasilSe, "Tinja");
    tambahBarisJikaAda(model,"Serat Otot", hasilSO, "Tinja");
    tambahBarisJikaAda(model,"Darah Samar", hasilDS, "Tinja");
}

private void simpanPreviewKeDatabase(String idPendaftaran) {
    DefaultTableModel model = (DefaultTableModel) tb_rincian.getModel();
    String sql = "INSERT INTO hasil_periksa (id_pendaftaran, nama_pemeriksaan, hasil_pemeriksaan, layanan) VALUES (?, ?, ?, ?)";

    try {
        Connection con = koneksi.koneksiDb(); // Pastikan koneksi sudah siap
        PreparedStatement pst = con.prepareStatement(sql);

        for (int i = 0; i < model.getRowCount(); i++) {
            String nama = model.getValueAt(i, 0).toString();
            String hasil = model.getValueAt(i, 1).toString();
            String layanan = model.getValueAt(i, 2).toString();

            pst.setString(1, idPendaftaran);
            pst.setString(2, nama);
            pst.setString(3, hasil);
            pst.setString(4, layanan);
            pst.addBatch(); // Kumpulkan batch
        }

        pst.executeBatch(); // Jalankan semua sekaligus
        JOptionPane.showMessageDialog(this, "Data hasil berhasil disimpan ke database!");
    } catch (SQLException e) {
        JOptionPane.showMessageDialog(this, "Gagal simpan data: " + e.getMessage());
        e.printStackTrace();
    }
}

private void hapusTabelPreview() {
    // Mengambil model dari tabel rincian
    DefaultTableModel model = (DefaultTableModel) tb_rincian.getModel();
    
    // Mengatur jumlah baris menjadi 0 (menghapus semua baris)
    model.setRowCount(0);
}
}
