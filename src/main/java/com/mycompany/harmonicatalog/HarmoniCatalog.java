package com.mycompany.harmonicatalog;

import javafx.application.Application;
import javafx.geometry.*;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.input.KeyCode;
import javafx.scene.layout.*;
import javafx.stage.Stage;

public class HarmoniCatalog extends Application {

    private ManajemenHarmoni harmoniManager;
    private Stage primaryStage;
    private Scene sceneLogin;
    private Scene sceneDashboard;

    private Label lblPetugasAktif;
    private Label lblStatistik;
    private Label lblStatusBar;
    private TextArea taDaftarKarya;
    private TextField tfCari;

    @Override
    public void start(Stage stage) {
        this.primaryStage = stage;

        harmoniManager = new ManajemenHarmoni("Harmoni Music Label & Catalog");
        harmoniManager.bukaLabel();

        boolean berhasilMuat = harmoniManager.muatDataDariFile();
        if (!berhasilMuat) {
            try {
                harmoniManager.tambahKarya(new LaguSingle("Hati-Hati di Jalan", "Tulus", 2022, "Pop", 242, "Spotify"));
                harmoniManager.tambahKarya(new AlbumMusik("Manusia", "Tulus", 2022, "Pop", 10, "Trinity Optima"));
                harmoniManager.tambahKarya(new PodcastMusik("Membuka Pikiran", "Deddy Corbuzier", 2024, "Talkshow", "Deddy Corbuzier", 45));
                harmoniManager.tambahKarya(new LaguSingle("Somewhere Only We Know", "Keane", 2004, "Alternative Rock", 237, "Apple Music"));

                harmoniManager.tambahPendengar(new Pendengar("USER001", "Hadrian Harpin"));
                harmoniManager.tambahPendengar(new Pendengar("USER002", "Budi Santoso"));
                harmoniManager.tambahPendengar(new Pendengar("USER003", "Siti Aminah"));
            } catch (Exception e) {
                System.out.println("Gagal inisialisasi data awal: " + e.getMessage());
            }
        }

        sceneLogin = buatSceneLogin();
        sceneDashboard = buatSceneDashboard();

        primaryStage.setTitle("HarmoniCatalog - Login Admin");
        primaryStage.setScene(sceneLogin);
        primaryStage.setResizable(false);
        primaryStage.setMinWidth(420);
        primaryStage.setMinHeight(320);
        primaryStage.centerOnScreen();

        primaryStage.setOnCloseRequest(event -> {
            harmoniManager.simpanDataKeFile();
            System.out.println("Aplikasi ditutup. Data otomatis tersimpan.");
        });

        primaryStage.show();
    }

    private Scene buatSceneLogin() {
        VBox rootLogin = new VBox(15);
        rootLogin.setPadding(new Insets(25));
        rootLogin.setAlignment(Pos.CENTER);
        rootLogin.setStyle("-fx-background-color: #f4f6f9;");

        Label lblJudul = new Label("HARMONI CATALOG");
        lblJudul.setStyle("-fx-font-size: 20px; -fx-font-weight: bold; -fx-text-fill: #1f3a5f;");

        Label lblSubjudul = new Label("Login akun admin (admin / 1234)");
        lblSubjudul.setStyle("-fx-font-size: 12px; -fx-text-fill: #555555;");

        GridPane gridForm = new GridPane();
        gridForm.setHgap(10);
        gridForm.setVgap(10);
        gridForm.setAlignment(Pos.CENTER);

        Label lblUser = new Label("Username:");
        TextField tfUsername = new TextField();
        tfUsername.setPromptText("Masukkan username...");
        tfUsername.setPrefWidth(210);

        Label lblPass = new Label("Password:");
        PasswordField pfPassword = new PasswordField();
        pfPassword.setPromptText("Masukkan password...");
        pfPassword.setPrefWidth(210);

        gridForm.add(lblUser, 0, 0);
        gridForm.add(tfUsername, 1, 0);
        gridForm.add(lblPass, 0, 1);
        gridForm.add(pfPassword, 1, 1);

        Label lblInfoLogin = new Label("Tips: Tekan Enter untuk masuk, atau ESC untuk reset form.");
        lblInfoLogin.setStyle("-fx-font-size: 11px; -fx-text-fill: #666666;");

        Button btnLogin = new Button("Masuk");
        btnLogin.setStyle("-fx-background-color: #2563eb; -fx-text-fill: white; -fx-font-weight: bold;");
        btnLogin.setPrefWidth(100);

        Button btnReset = new Button("Reset");
        btnReset.setStyle("-fx-background-color: #e2e8f0; -fx-text-fill: #1e293b;");
        btnReset.setPrefWidth(100);

        HBox boxTombol = new HBox(10, btnLogin, btnReset);
        boxTombol.setAlignment(Pos.CENTER);

        rootLogin.getChildren().addAll(lblJudul, lblSubjudul, gridForm, boxTombol, lblInfoLogin);
        Scene scene = new Scene(rootLogin, 420, 310);

        Runnable aksiLogin = () -> {
            String user = tfUsername.getText().trim();
            String pass = pfPassword.getText();

            if (user.equalsIgnoreCase("admin") && pass.equals("1234")) {
                lblPetugasAktif.setText("Admin: " + user);
                perbaruiTampilanKarya();
                lblStatusBar.setText("Berhasil login sebagai " + user + ".");

                primaryStage.setTitle("HarmoniCatalog - Dashboard Utama");
                primaryStage.setScene(sceneDashboard);
                primaryStage.setResizable(true);
                primaryStage.setMinWidth(840);
                primaryStage.setMinHeight(560);
                primaryStage.centerOnScreen();

                tfUsername.clear();
                pfPassword.clear();
                lblInfoLogin.setText("Tips: Tekan Enter untuk masuk, atau ESC untuk reset form.");
                lblInfoLogin.setStyle("-fx-font-size: 11px; -fx-text-fill: #666666;");
            } else {
                lblInfoLogin.setText("Login gagal! Gunakan username 'admin' dan password '1234'.");
                lblInfoLogin.setStyle("-fx-font-size: 11px; -fx-text-fill: #dc2626;");
            }
        };

        btnLogin.setOnAction(event -> aksiLogin.run());
        pfPassword.setOnAction(event -> aksiLogin.run());

        btnReset.setOnAction(event -> {
            tfUsername.clear();
            pfPassword.clear();
            lblInfoLogin.setText("Form login telah dibersihkan.");
            lblInfoLogin.setStyle("-fx-font-size: 11px; -fx-text-fill: #666666;");
        });

        btnLogin.setOnMouseEntered(event ->
                btnLogin.setStyle("-fx-background-color: #1d4ed8; -fx-text-fill: white; -fx-font-weight: bold;"));
        btnLogin.setOnMouseExited(event ->
                btnLogin.setStyle("-fx-background-color: #2563eb; -fx-text-fill: white; -fx-font-weight: bold;"));

        scene.setOnKeyPressed(event -> {
            if (event.getCode() == KeyCode.ESCAPE) {
                tfUsername.clear();
                pfPassword.clear();
                lblInfoLogin.setText("Shortcut [ESC] ditekan: Form direset.");
                lblInfoLogin.setStyle("-fx-font-size: 11px; -fx-text-fill: #0284c7;");
            }
        });

        return scene;
    }

    private Scene buatSceneDashboard() {
        BorderPane rootDashboard = new BorderPane();

        HBox navbar = new HBox(15);
        navbar.setAlignment(Pos.CENTER_LEFT);
        navbar.setPadding(new Insets(12, 20, 12, 20));
        navbar.setStyle("-fx-background-color: #1f3a5f;");

        Label lblAppTitle = new Label("HARMONI CATALOG DASHBOARD");
        lblAppTitle.setStyle("-fx-text-fill: white; -fx-font-size: 16px; -fx-font-weight: bold;");

        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);

        lblPetugasAktif = new Label("Admin: -");
        lblPetugasAktif.setStyle("-fx-text-fill: #e2e8f0; -fx-font-size: 13px;");

        Button btnLogout = new Button("Logout");
        btnLogout.setStyle("-fx-background-color: #ef4444; -fx-text-fill: white; -fx-font-weight: bold;");

        navbar.getChildren().addAll(lblAppTitle, spacer, lblPetugasAktif, btnLogout);
        rootDashboard.setTop(navbar);

        VBox sidebar = new VBox(12);
        sidebar.setPadding(new Insets(15));
        sidebar.setPrefWidth(215);
        sidebar.setStyle("-fx-background-color: #e9eef5; -fx-border-color: #cbd5e1; -fx-border-width: 0 1 0 0;");

        Label lblMenu = new Label("PANEL KONTROL");
        lblMenu.setStyle("-fx-font-weight: bold; -fx-text-fill: #1f3a5f;");

        lblStatistik = new Label();
        lblStatistik.setStyle("-fx-font-size: 12px; -fx-text-fill: #334155;");

        Button btnSimpanFile = new Button("Simpan Data (.dat)");
        btnSimpanFile.setMaxWidth(Double.MAX_VALUE);

        Button btnRefresh = new Button("Muat Ulang Daftar");
        btnRefresh.setMaxWidth(Double.MAX_VALUE);

        Label lblHintMouse = new Label("Tip: Klik ganda area daftar karya untuk refresh cepat.");
        lblHintMouse.setWrapText(true);
        lblHintMouse.setStyle("-fx-font-size: 11px; -fx-text-fill: #64748b;");

        sidebar.getChildren().addAll(lblMenu, lblStatistik, btnSimpanFile, btnRefresh, lblHintMouse);
        rootDashboard.setLeft(sidebar);

        VBox kontenUtama = new VBox(12);
        kontenUtama.setPadding(new Insets(15));

        Label lblFormHeader = new Label("Tambah Karya Musik Baru");
        lblFormHeader.setStyle("-fx-font-size: 14px; -fx-font-weight: bold; -fx-text-fill: #1f3a5f;");

        GridPane gridKarya = new GridPane();
        gridKarya.setHgap(10);
        gridKarya.setVgap(8);

        ComboBox<String> cbJenis = new ComboBox<>();
        cbJenis.getItems().addAll("Lagu Single", "Album Musik", "Podcast Musik");
        cbJenis.setValue("Lagu Single");
        cbJenis.setPrefWidth(230);

        TextField tfJudul = new TextField();
        tfJudul.setPromptText("Contoh: Hati-Hati di Jalan");
        tfJudul.setPrefWidth(230);

        TextField tfArtis = new TextField();
        tfArtis.setPromptText("Nama artis / band");

        TextField tfTahun = new TextField();
        tfTahun.setPromptText("Contoh: 2022");

        TextField tfGenre = new TextField();
        tfGenre.setPromptText("Contoh: Pop");

        Label lblKhusus1 = new Label("Durasi (detik):");
        TextField tfKhusus1 = new TextField();
        tfKhusus1.setPromptText("Contoh: 242");

        Label lblKhusus2 = new Label("Platform Eksklusif:");
        TextField tfKhusus2 = new TextField();
        tfKhusus2.setPromptText("Contoh: Spotify");

        Button btnTambah = new Button("Tambah Karya");
        btnTambah.setStyle("-fx-background-color: #16a34a; -fx-text-fill: white; -fx-font-weight: bold;");

        gridKarya.add(new Label("Tipe Karya:"), 0, 0);
        gridKarya.add(cbJenis, 1, 0);
        gridKarya.add(new Label("Judul:"), 0, 1);
        gridKarya.add(tfJudul, 1, 1);
        gridKarya.add(new Label("Artis/Band:"), 0, 2);
        gridKarya.add(tfArtis, 1, 2);
        gridKarya.add(new Label("Tahun Rilis:"), 0, 3);
        gridKarya.add(tfTahun, 1, 3);
        gridKarya.add(new Label("Genre:"), 0, 4);
        gridKarya.add(tfGenre, 1, 4);
        gridKarya.add(lblKhusus1, 0, 5);
        gridKarya.add(tfKhusus1, 1, 5);
        gridKarya.add(lblKhusus2, 0, 6);
        gridKarya.add(tfKhusus2, 1, 6);
        gridKarya.add(btnTambah, 1, 7);

        HBox barCari = new HBox(10);
        barCari.setAlignment(Pos.CENTER_LEFT);
        tfCari = new TextField();
        tfCari.setPromptText("Ketik judul atau artis untuk Live Search...");
        HBox.setHgrow(tfCari, Priority.ALWAYS);
        barCari.getChildren().addAll(new Label("Cari Karya:"), tfCari);

        taDaftarKarya = new TextArea();
        taDaftarKarya.setEditable(false);
        taDaftarKarya.setPrefRowCount(8);
        taDaftarKarya.setStyle("-fx-font-family: 'Monospaced'; -fx-font-size: 12px;");
        VBox.setVgrow(taDaftarKarya, Priority.ALWAYS);

        kontenUtama.getChildren().addAll(lblFormHeader, gridKarya, barCari, taDaftarKarya);
        rootDashboard.setCenter(kontenUtama);

        HBox statusBar = new HBox();
        statusBar.setPadding(new Insets(8, 15, 8, 15));
        statusBar.setStyle("-fx-background-color: #f1f5f9; -fx-border-color: #cbd5e1; -fx-border-width: 1 0 0 0;");
        lblStatusBar = new Label("Siap digunakan.");
        lblStatusBar.setStyle("-fx-font-size: 12px; -fx-text-fill: #334155;");
        statusBar.getChildren().add(lblStatusBar);
        rootDashboard.setBottom(statusBar);

        cbJenis.setOnAction(event -> {
            String jenis = cbJenis.getValue();
            if ("Lagu Single".equals(jenis)) {
                lblKhusus1.setText("Durasi (detik):");
                tfKhusus1.setPromptText("Contoh: 242");
                lblKhusus2.setText("Platform Eksklusif:");
                tfKhusus2.setPromptText("Contoh: Spotify");
            } else if ("Album Musik".equals(jenis)) {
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
        });

        btnTambah.setOnAction(event -> {
            try {
                String jenis = cbJenis.getValue();
                String judul = tfJudul.getText().trim();
                String artis = tfArtis.getText().trim();
                String genre = tfGenre.getText().trim();
                String khusus1Text = tfKhusus1.getText().trim();
                String khusus2Text = tfKhusus2.getText().trim();

                if (judul.isEmpty() || artis.isEmpty() || genre.isEmpty() || khusus1Text.isEmpty() || khusus2Text.isEmpty()) {
                    lblStatusBar.setText("Gagal: Semua kolom wajib diisi!");
                    return;
                }

                int tahun = Integer.parseInt(tfTahun.getText().trim());

                if ("Lagu Single".equals(jenis)) {
                    int durasi = Integer.parseInt(khusus1Text);
                    harmoniManager.tambahKarya(new LaguSingle(judul, artis, tahun, genre, durasi, khusus2Text));
                } else if ("Album Musik".equals(jenis)) {
                    int jumlahTrack = Integer.parseInt(khusus1Text);
                    harmoniManager.tambahKarya(new AlbumMusik(judul, artis, tahun, genre, jumlahTrack, khusus2Text));
                } else {
                    int eps = Integer.parseInt(khusus1Text);
                    harmoniManager.tambahKarya(new PodcastMusik(judul, artis, tahun, genre, khusus2Text, eps));
                }

                tfJudul.clear();
                tfArtis.clear();
                tfTahun.clear();
                tfGenre.clear();
                tfKhusus1.clear();
                tfKhusus2.clear();
                perbaruiTampilanKarya();
                lblStatusBar.setText("Sukses: Karya \"" + judul + "\" berhasil ditambahkan.");
            } catch (NumberFormatException e) {
                lblStatusBar.setText("Error: Tahun rilis dan field angka harus berupa bilangan bulat!");
            } catch (Exception e) {
                lblStatusBar.setText("Error: " + e.getMessage());
            }
        });

        btnSimpanFile.setOnAction(event -> {
            harmoniManager.simpanDataKeFile();
            lblStatusBar.setText("Data katalog & pendengar berhasil disimpan ke data_harmoni.dat.");
        });

        btnRefresh.setOnAction(event -> {
            tfCari.clear();
            perbaruiTampilanKarya();
            lblStatusBar.setText("Daftar karya berhasil dimuat ulang.");
        });

        btnLogout.setOnAction(event -> {
            harmoniManager.simpanDataKeFile();
            primaryStage.setTitle("HarmoniCatalog - Login Admin");
            primaryStage.setScene(sceneLogin);
            primaryStage.setResizable(false);
            primaryStage.setMinWidth(420);
            primaryStage.setMinHeight(320);
            primaryStage.setWidth(420);
            primaryStage.setHeight(330);
            primaryStage.centerOnScreen();
        });

        tfCari.setOnKeyReleased(event -> {
            String kataKunci = tfCari.getText();
            taDaftarKarya.setText(harmoniManager.cariKaryaLiveTeks(kataKunci));
            lblStatusBar.setText("Filter pencarian aktif: \"" + kataKunci + "\"");
        });

        btnTambah.setOnMouseEntered(event -> {
            btnTambah.setStyle("-fx-background-color: #15803d; -fx-text-fill: white; -fx-font-weight: bold;");
            lblStatusBar.setText("Klik untuk menambahkan karya musik baru ke katalog.");
        });
        btnTambah.setOnMouseExited(event ->
                btnTambah.setStyle("-fx-background-color: #16a34a; -fx-text-fill: white; -fx-font-weight: bold;"));

        taDaftarKarya.setOnMouseClicked(event -> {
            if (event.getClickCount() == 2) {
                tfCari.clear();
                perbaruiTampilanKarya();
                lblStatusBar.setText("Double-click terdeteksi: Daftar karya disegarkan.");
            }
        });

        return new Scene(rootDashboard, 880, 620);
    }

    private void perbaruiTampilanKarya() {
        taDaftarKarya.setText(harmoniManager.getSemuaKaryaTeks());
        lblStatistik.setText(
                "Nama: " + harmoniManager.getNamaLabel() + "\n"
                + "Total Karya : " + harmoniManager.getJumlahKarya() + "\n"
                + "Total User  : " + harmoniManager.getJumlahPendengar()
        );
    }

    public static void main(String[] args) {
        launch(args);
    }
}