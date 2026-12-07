package com.mycompany.harmonicatalog;

import java.util.*;
import javafx.scene.input.*;
import javafx.scene.control.*;
import javafx.fxml.FXML;
import java.time.LocalDate;
import javafx.event.ActionEvent;
import javafx.scene.control.Alert.AlertType;

public class DashboardController {

    private ManajemenHarmoni harmoniManager;
    private Runnable onLogoutCallback;
    private final List<Integer> indeksTampil = new ArrayList<>();

    @FXML private Label lblJudulLabel;
    @FXML private Label lblPetugasAktif;
    @FXML private Label lblStatusBar;
    @FXML private Label lblStatistik;

    @FXML private ToggleGroup tgJenisKarya;
    @FXML private RadioButton rbSingle;
    @FXML private RadioButton rbAlbum;
    @FXML private RadioButton rbPodcast;

    @FXML private TextField tfJudul;
    @FXML private Label lblErrorJudul;
    @FXML private TextField tfArtis;
    @FXML private Label lblErrorArtis;
    @FXML private ComboBox<String> cbGenre;
    @FXML private Label lblErrorGenre;
    @FXML private TextField tfTahun;
    @FXML private Label lblErrorTahun;
    @FXML private DatePicker dpTanggalMasuk;
    @FXML private Label lblErrorTanggal;
    @FXML private Label lblKhusus1;
    @FXML private TextField tfKhusus1;
    @FXML private Label lblErrorKhusus1;
    @FXML private Label lblKhusus2;
    @FXML private TextField tfKhusus2;
    @FXML private Label lblErrorKhusus2;
    @FXML private TextArea taCatatan;
    @FXML private CheckBox chkTersedia;

    @FXML private TextField tfCariKarya;
    @FXML private ListView<String> lvKarya;

    @FXML private TextField tfIdPendengar;
    @FXML private Label lblErrorIdPendengar;
    @FXML private TextField tfNamaPendengar;
    @FXML private Label lblErrorNamaPendengar;
    @FXML private TextField tfEmailPendengar;
    @FXML private Label lblErrorEmailPendengar;
    @FXML private CheckBox chkSetujuSyarat;
    @FXML private Label lblErrorSyarat;
    @FXML private ListView<String> lvPendengar;

    @FXML private TextField tfIdStreaming;
    @FXML private ComboBox<String> cbPilihKarya;
    @FXML private DatePicker dpTanggalStreaming;
    @FXML private TextArea taLogStreaming;

    @FXML
    public void initialize() {
        cbGenre.getItems().addAll("Pop", "Alternative Rock", "Hip-Hop", "R&B", "Jazz", "Talkshow");
        dpTanggalMasuk.setValue(LocalDate.now());
        dpTanggalStreaming.setValue(LocalDate.now());
    }

    public void initData(ManajemenHarmoni manager, String namaAdmin, Runnable onLogout) {
        this.harmoniManager = manager;
        this.onLogoutCallback = onLogout;
        lblJudulLabel.setText(harmoniManager.getNamaLabel().toUpperCase());
        lblPetugasAktif.setText("Admin: " + namaAdmin);
        refreshSemuaTampilan();
    }

    @FXML
    private void handlePilihJenis(ActionEvent event) {
        if (rbSingle.isSelected()) {
            lblKhusus1.setText("Durasi (detik):");
            tfKhusus1.setPromptText("Contoh: 242");
            lblKhusus2.setText("Platform Eksklusif:");
            tfKhusus2.setPromptText("Contoh: Spotify");
        } else if (rbAlbum.isSelected()) {
            lblKhusus1.setText("Jumlah Track:");
            tfKhusus1.setPromptText("Contoh: 10");
            lblKhusus2.setText("Nama Record Label:");
            tfKhusus2.setPromptText("Contoh: Trinity Optima");
        } else {
            lblKhusus1.setText("Nomor Episode:");
            tfKhusus1.setPromptText("Contoh: 45");
            lblKhusus2.setText("Nama Host:");
            tfKhusus2.setPromptText("Contoh: Deddy Corbuzier");
        }
        lblErrorKhusus1.setText("");
        tfKhusus1.setStyle("");
        lblErrorKhusus2.setText("");
        tfKhusus2.setStyle("");
    }

    @FXML
    private void handleAksiKarya(ActionEvent event) {
        Button sumber = (Button) event.getSource();
        if ("btnTambahKarya".equals(sumber.getId())) {
            prosesTambahKarya();
        } else if ("btnResetKarya".equals(sumber.getId())) {
            resetFormKarya();
            lblStatusBar.setText("Form karya musik dibersihkan.");
        }
    }

    @FXML
    private void handleKeyFormKarya(KeyEvent event) {
        if (event.getCode() == KeyCode.ENTER) {
            prosesTambahKarya();
        }
    }

    private void prosesTambahKarya() {
        bersihkanErrorKarya();
        boolean isValid = true;

        String judul = tfJudul.getText().trim();
        String artis = tfArtis.getText().trim();
        String genre = cbGenre.getValue();
        String teksTahun = tfTahun.getText().trim();
        LocalDate tglMasuk = dpTanggalMasuk.getValue();
        String khusus1 = tfKhusus1.getText().trim();
        String khusus2 = tfKhusus2.getText().trim();

        if (judul.isEmpty()) {
            setErrorField(tfJudul, lblErrorJudul, "Judul wajib diisi.");
            isValid = false;
        } else if (judul.length() < 3) {
            setErrorField(tfJudul, lblErrorJudul, "Judul minimal 3 karakter.");
            isValid = false;
        }

        if (artis.isEmpty()) {
            setErrorField(tfArtis, lblErrorArtis, "Artis/Band wajib diisi.");
            isValid = false;
        }

        if (genre == null) {
            cbGenre.setStyle("-fx-border-color: #dc2626;");
            lblErrorGenre.setText("Pilih salah satu genre.");
            isValid = false;
        }

        if (teksTahun.isEmpty()) {
            setErrorField(tfTahun, lblErrorTahun, "Tahun rilis wajib diisi.");
            isValid = false;
        }

        if (tglMasuk == null) {
            dpTanggalMasuk.setStyle("-fx-border-color: #dc2626;");
            lblErrorTanggal.setText("Tanggal masuk wajib dipilih.");
            isValid = false;
        } else if (tglMasuk.isAfter(LocalDate.now())) {
            dpTanggalMasuk.setStyle("-fx-border-color: #dc2626;");
            lblErrorTanggal.setText("Tanggal masuk tidak boleh melebihi hari ini.");
            isValid = false;
        }

        if (khusus1.isEmpty()) {
            setErrorField(tfKhusus1, lblErrorKhusus1, "Kolom ini wajib diisi.");
            isValid = false;
        }

        if (khusus2.isEmpty()) {
            setErrorField(tfKhusus2, lblErrorKhusus2, "Kolom ini wajib diisi.");
            isValid = false;
        }

        if (!isValid) {
            DialogHelper.tampilkanAlert(
                    AlertType.WARNING,
                    "Validasi Gagal",
                    "Data Karya Belum Lengkap",
                    "Periksa kembali kolom yang ditandai merah sebelum menyimpan."
            );
            return;
        }

        try {
            int tahun = Integer.parseInt(teksTahun);
            KaryaMusik karyaBaru;

            if (rbSingle.isSelected()) {
                int durasi = Integer.parseInt(khusus1);
                karyaBaru = new LaguSingle(judul, artis, tahun, genre, durasi, khusus2);
            } else if (rbAlbum.isSelected()) {
                int jumlahTrack = Integer.parseInt(khusus1);
                karyaBaru = new AlbumMusik(judul, artis, tahun, genre, jumlahTrack, khusus2);
            } else {
                int eps = Integer.parseInt(khusus1);
                karyaBaru = new PodcastMusik(judul, artis, tahun, genre, khusus2, eps);
            }

            karyaBaru.setKategori(genre);
            karyaBaru.setTanggalMasuk(tglMasuk);
            karyaBaru.setCatatan(taCatatan.getText().trim());
            karyaBaru.setTersedia(chkTersedia.isSelected());

            harmoniManager.tambahKarya(karyaBaru);
            resetFormKarya();
            refreshSemuaTampilan();
            lblStatusBar.setText("Karya \"" + judul + "\" berhasil ditambahkan.");
            DialogHelper.tampilkanAlert(
                    AlertType.INFORMATION,
                    "Berhasil",
                    "Karya berhasil ditambahkan ke " + harmoniManager.getNamaLabel() + "."
            );
        } catch (NumberFormatException e) {
            setErrorField(tfTahun, lblErrorTahun, "Pastikan tahun & field angka berupa bilangan bulat.");
            DialogHelper.tampilkanAlert(
                    AlertType.ERROR,
                    "Kesalahan Tipe Data",
                    "NumberFormatException Terdeteksi",
                    "Tahun rilis dan field angka harus diisi angka bulat."
            );
        } catch (Exception e) {
            DialogHelper.tampilkanAlert(
                    AlertType.ERROR,
                    "Kesalahan Input / Aturan Bisnis",
                    "Gagal Menambahkan Karya",
                    e.getMessage()
            );
        }
    }

    @FXML
    private void handleLiveSearch(KeyEvent event) {
        muatListKarya(tfCariKarya.getText());
        lblStatusBar.setText("Filter aktif: \"" + tfCariKarya.getText() + "\"");
    }

    @FXML
    private void handleKlikDaftarKarya(MouseEvent event) {
        int idxList = lvKarya.getSelectionModel().getSelectedIndex();
        if (idxList < 0 || idxList >= indeksTampil.size()) {
            return;
        }
        KaryaMusik terpilih = harmoniManager.getKaryaInt(indeksTampil.get(idxList));

        if (event.getButton() == MouseButton.PRIMARY && event.getClickCount() == 2) {
            DialogHelper.tampilkanAlert(
                    AlertType.INFORMATION,
                    "Detail Karya Musik",
                    terpilih.getJudul(),
                    terpilih.getDetailLengkap()
            );
        } else if (event.getButton() == MouseButton.SECONDARY) {
            lblStatusBar.setText(String.format(
                    "Klik kanan pada '%s' di (%.0f, %.0f)",
                    terpilih.getJudul(), event.getX(), event.getY()
            ));
        }
    }

    @FXML
    private void handleCariExact(ActionEvent event) {
        Optional<String> hasil = DialogHelper.tampilkanInputTeks(
                "Cari Karya (Exact)",
                "Pencarian Judul Tepat",
                "Masukkan judul lengkap karya:",
                ""
        );
        hasil.ifPresent(judulCari -> {
            if (judulCari.trim().isEmpty()) {
                DialogHelper.tampilkanAlert(AlertType.WARNING, "Input Kosong", "Judul pencarian tidak boleh kosong.");
                return;
            }
            try {
                KaryaMusik ditemukan = harmoniManager.cariKaryaObjek(judulCari);
                DialogHelper.tampilkanAlert(
                        AlertType.INFORMATION,
                        "Karya Ditemukan",
                        ditemukan.getJudul(),
                        ditemukan.getDetailLengkap()
                );
            } catch (KaryaMusikTidakDitemukanException e) {
                DialogHelper.tampilkanAlert(
                        AlertType.WARNING,
                        "Tidak Ditemukan",
                        "Custom Exception Tertangkap",
                        e.getMessage()
                );
            }
        });
    }

    @FXML
    private void handlePilihPlatform(ActionEvent event) {
        int idxList = lvKarya.getSelectionModel().getSelectedIndex();
        if (idxList < 0 || idxList >= indeksTampil.size()) {
            DialogHelper.tampilkanAlert(AlertType.WARNING, "Belum Dipilih", "Pilih salah satu karya pada daftar terlebih dahulu.");
            return;
        }
        KaryaMusik terpilih = harmoniManager.getKaryaInt(indeksTampil.get(idxList));
        if (!(terpilih instanceof LaguSingle)) {
            DialogHelper.tampilkanAlert(
                    AlertType.WARNING,
                    "Bukan Lagu Single",
                    "Hanya objek LaguSingle yang memiliki atribut platform eksklusif."
            );
            return;
        }

        LaguSingle single = (LaguSingle) terpilih;
        List<String> opsiPlatform = List.of("Spotify", "Apple Music", "YouTube Music", "TIDAL");
        Optional<String> pilihan = DialogHelper.tampilkanPilihan(
                "Ubah Platform Eksklusif",
                "Karya: " + single.getJudul(),
                "Pilih platform streaming:",
                single.getPlatformEksklusif(),
                opsiPlatform
        );
        pilihan.ifPresent(platformBaru -> {
            single.setPlatformEksklusif(platformBaru);
            refreshSemuaTampilan();
            lblStatusBar.setText("Platform '" + single.getJudul() + "' diubah ke " + platformBaru + ".");
            DialogHelper.tampilkanAlert(AlertType.INFORMATION, "Berhasil", "Platform diperbarui menjadi " + platformBaru + ".");
        });
    }

    @FXML
    private void handleHapusKarya(ActionEvent event) {
        int idxList = lvKarya.getSelectionModel().getSelectedIndex();
        if (idxList < 0 || idxList >= indeksTampil.size()) {
            DialogHelper.tampilkanAlert(AlertType.WARNING, "Belum Dipilih", "Pilih karya yang ingin dihapus terlebih dahulu.");
            return;
        }

        int idxAsli = indeksTampil.get(idxList);
        KaryaMusik target = harmoniManager.getKaryaInt(idxAsli);
        boolean setuju = DialogHelper.tampilkanKonfirmasi(
                "Konfirmasi Penghapusan",
                "Hapus Karya: " + target.getJudul(),
                "Apakah Anda yakin ingin menghapus karya ini dari katalog?"
        );

        if (setuju) {
            harmoniManager.hapusKarya(idxAsli);
            refreshSemuaTampilan();
            lblStatusBar.setText("Karya \"" + target.getJudul() + "\" telah dihapus.");
            DialogHelper.tampilkanAlert(AlertType.INFORMATION, "Terhapus", "Data karya berhasil dihapus.");
        }
    }

    @FXML
    private void handleAksiPendengar(ActionEvent event) {
        Button sumber = (Button) event.getSource();
        if ("btnResetPendengar".equals(sumber.getId())) {
            resetFormPendengar();
            return;
        }

        bersihkanErrorPendengar();
        boolean isValid = true;

        String id = tfIdPendengar.getText().trim().toUpperCase();
        String nama = tfNamaPendengar.getText().trim();
        String email = tfEmailPendengar.getText().trim();

        if (id.isEmpty()) {
            setErrorField(tfIdPendengar, lblErrorIdPendengar, "ID Pendengar wajib diisi.");
            isValid = false;
        } else if (!id.matches("[A-Z]{4}\\d{3}")) {
            setErrorField(tfIdPendengar, lblErrorIdPendengar, "Format ID harus 4 huruf + 3 angka (contoh: USER004).");
            isValid = false;
        } else if (harmoniManager.isIdPendengarTerdaftar(id)) {
            setErrorField(tfIdPendengar, lblErrorIdPendengar, "ID " + id + " sudah terdaftar.");
            isValid = false;
        }

        if (nama.isEmpty()) {
            setErrorField(tfNamaPendengar, lblErrorNamaPendengar, "Nama wajib diisi.");
            isValid = false;
        } else if (nama.length() < 3) {
            setErrorField(tfNamaPendengar, lblErrorNamaPendengar, "Nama minimal 3 karakter.");
            isValid = false;
        }

        if (!email.matches("^[\\w.-]+@[\\w.-]+\\.[a-zA-Z]{2,}$")) {
            setErrorField(tfEmailPendengar, lblErrorEmailPendengar, "Format email tidak valid.");
            isValid = false;
        }

        if (!chkSetujuSyarat.isSelected()) {
            lblErrorSyarat.setText("Wajib menyetujui ketentuan layanan.");
            isValid = false;
        }

        if (!isValid) {
            DialogHelper.tampilkanAlert(
                    AlertType.WARNING,
                    "Validasi Pendengar Gagal",
                    "Periksa kembali isian ID, Nama, Email, dan persetujuan."
            );
            return;
        }

        harmoniManager.tambahPendengar(new Pendengar(id, nama, email));
        resetFormPendengar();
        refreshSemuaTampilan();
        lblStatusBar.setText("Pendengar baru terdaftar: " + nama + " (" + id + ")");
        DialogHelper.tampilkanAlert(AlertType.INFORMATION, "Pendaftaran Berhasil", "Pendengar " + nama + " berhasil ditambahkan.");
    }

    @FXML
    private void handleProsesStreaming(ActionEvent event) {
        String id = tfIdStreaming.getText().trim().toUpperCase();
        int idxKarya = cbPilihKarya.getSelectionModel().getSelectedIndex();
        LocalDate tgl = dpTanggalStreaming.getValue();

        if (id.isEmpty() || idxKarya < 0 || tgl == null) {
            DialogHelper.tampilkanAlert(AlertType.WARNING, "Form Belum Lengkap", "Lengkapi ID Pendengar, pilihan karya, dan tanggal.");
            return;
        }

        Pendengar peminjam = harmoniManager.getPendengar(id);
        if (peminjam == null) {
            DialogHelper.tampilkanAlert(AlertType.ERROR, "Pendengar Tidak Ditemukan", "ID \"" + id + "\" belum terdaftar.");
            return;
        }

        KaryaMusik item = harmoniManager.getKaryaInt(idxKarya);
        String struk = TransaksiStreaming.prosesStreamingGUI(peminjam, item, tgl);
        taLogStreaming.setText(harmoniManager.bacaLogStreamingTeks());
        lblStatusBar.setText("Sesi streaming dicatat untuk " + peminjam.getNama() + ".");
        DialogHelper.tampilkanAlert(AlertType.INFORMATION, "Struk Streaming", "Sesi Berhasil", struk);
    }

    @FXML
    private void handleMuatLog(ActionEvent event) {
        taLogStreaming.setText(harmoniManager.bacaLogStreamingTeks());
        lblStatusBar.setText("File log_streaming.txt berhasil dimuat ulang.");
    }

    @FXML
    private void handleUbahNamaLabel(ActionEvent event) {
        Optional<String> hasil = DialogHelper.tampilkanInputTeks(
                "Ubah Nama Label",
                "Pembaruan Identitas Label",
                "Masukkan nama label baru:",
                harmoniManager.getNamaLabel()
        );
        hasil.ifPresent(namaBaru -> {
            if (namaBaru.trim().length() < 3) {
                DialogHelper.tampilkanAlert(AlertType.WARNING, "Nama Terlalu Pendek", "Nama label minimal 3 karakter.");
                return;
            }
            harmoniManager.setNamaLabel(namaBaru.trim());
            lblJudulLabel.setText(harmoniManager.getNamaLabel().toUpperCase());
            lblStatusBar.setText("Nama label diubah menjadi: " + namaBaru.trim());
        });
    }

    @FXML
    public void handleSimpanData() {
        harmoniManager.simpanDataKeFile();
        lblStatusBar.setText("Data berhasil disimpan ke data_harmoni.dat.");
        DialogHelper.tampilkanAlert(AlertType.INFORMATION, "Penyimpanan Berhasil", "Seluruh data telah disimpan ke data_harmoni.dat.");
    }

    @FXML
    private void handleLogout(ActionEvent event) {
        boolean setuju = DialogHelper.tampilkanKonfirmasi(
                "Konfirmasi Logout",
                "Keluar dari Dashboard",
                "Data akan disimpan otomatis sebelum kembali ke halaman Login. Lanjutkan?"
        );
        if (setuju && onLogoutCallback != null) {
            harmoniManager.simpanDataKeFile();
            onLogoutCallback.run();
        }
    }

    private void refreshSemuaTampilan() {
        muatListKarya(tfCariKarya.getText());
        lvPendengar.getItems().clear();
        for (Pendengar p : harmoniManager.getDaftarPendengar()) {
            lvPendengar.getItems().add(p.getIdPendengar() + " - " + p.getNama() + " (" + p.getEmail() + ")");
        }
        cbPilihKarya.getItems().clear();
        for (KaryaMusik k : harmoniManager.getDaftarKarya()) {
            cbPilihKarya.getItems().add(k.getJudul() + " - " + k.getArtis());
        }
        taLogStreaming.setText(harmoniManager.bacaLogStreamingTeks());
        lblStatistik.setText("Karya: " + harmoniManager.getJumlahKarya() + " | Pendengar: " + harmoniManager.getJumlahPendengar());
    }

    private void muatListKarya(String filter) {
        lvKarya.getItems().clear();
        indeksTampil.clear();
        String kunci = (filter == null) ? "" : filter.trim().toLowerCase();
        ArrayList<KaryaMusik> semua = harmoniManager.getDaftarKarya();
        for (int i = 0; i < semua.size(); i++) {
            KaryaMusik k = semua.get(i);
            if (kunci.isEmpty() || k.getJudul().toLowerCase().contains(kunci) || k.getArtis().toLowerCase().contains(kunci)) {
                lvKarya.getItems().add((indeksTampil.size() + 1) + ". " + k.getInfoTeks());
                indeksTampil.add(i);
            }
        }
    }

    private void setErrorField(TextField field, Label labelError, String pesan) {
        field.setStyle("-fx-border-color: #dc2626;");
        labelError.setText(pesan);
    }

    private void bersihkanErrorKarya() {
        tfJudul.setStyle(""); lblErrorJudul.setText("");
        tfArtis.setStyle(""); lblErrorArtis.setText("");
        cbGenre.setStyle(""); lblErrorGenre.setText("");
        tfTahun.setStyle(""); lblErrorTahun.setText("");
        dpTanggalMasuk.setStyle(""); lblErrorTanggal.setText("");
        tfKhusus1.setStyle(""); lblErrorKhusus1.setText("");
        tfKhusus2.setStyle(""); lblErrorKhusus2.setText("");
    }

    private void bersihkanErrorPendengar() {
        tfIdPendengar.setStyle(""); lblErrorIdPendengar.setText("");
        tfNamaPendengar.setStyle(""); lblErrorNamaPendengar.setText("");
        tfEmailPendengar.setStyle(""); lblErrorEmailPendengar.setText("");
        lblErrorSyarat.setText("");
    }

    private void resetFormKarya() {
        bersihkanErrorKarya();
        tfJudul.clear();
        tfArtis.clear();
        cbGenre.setValue(null);
        tfTahun.clear();
        dpTanggalMasuk.setValue(LocalDate.now());
        tfKhusus1.clear();
        tfKhusus2.clear();
        taCatatan.clear();
        chkTersedia.setSelected(true);
    }

    private void resetFormPendengar() {
        bersihkanErrorPendengar();
        tfIdPendengar.clear();
        tfNamaPendengar.clear();
        tfEmailPendengar.clear();
        chkSetujuSyarat.setSelected(false);
    }
}