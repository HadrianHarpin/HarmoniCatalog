package com.mycompany.harmonicatalog;

import java.io.IOException;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.geometry.*;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.input.KeyCode;
import javafx.scene.layout.*;
import javafx.stage.Stage;
import javafx.stage.WindowEvent;

public class HarmoniCatalog extends Application {

    private ManajemenHarmoni harmoniManager;
    private Stage primaryStage;
    private Scene sceneLogin;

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

                harmoniManager.tambahPendengar(new Pendengar("USER001", "Hadrian Harpin", "hadrian@example.com"));
                harmoniManager.tambahPendengar(new Pendengar("USER002", "Budi Santoso", "budi@example.com"));
                harmoniManager.tambahPendengar(new Pendengar("USER003", "Siti Aminah", "siti@example.com"));
            } catch (Exception e) {
                DialogHelper.tampilkanAlert(AlertType.ERROR, "Error Inisialisasi", e.getMessage());
            }
        }

        sceneLogin = buatSceneLogin();

        primaryStage.setTitle("HarmoniCatalog - Login Admin");
        primaryStage.setScene(sceneLogin);
        primaryStage.setResizable(false);
        primaryStage.setMinWidth(420);
        primaryStage.setMinHeight(320);
        primaryStage.centerOnScreen();

        primaryStage.setOnCloseRequest((WindowEvent event) -> {
            boolean yakinKeluar = DialogHelper.tampilkanKonfirmasi(
                    "Keluar Aplikasi",
                    "Simpan & Tutup HarmoniCatalog",
                    "Apakah Anda yakin ingin menutup aplikasi dan menyimpan data?"
            );
            if (!yakinKeluar) {
                event.consume();
            } else {
                harmoniManager.simpanDataKeFile();
            }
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

            if (user.isEmpty() || pass.isEmpty()) {
                lblInfoLogin.setText("Username dan password wajib diisi!");
                lblInfoLogin.setStyle("-fx-font-size: 11px; -fx-text-fill: #dc2626;");
                return;
            }

            if (user.equalsIgnoreCase("admin") && pass.equals("1234")) {
                bukaDashboardFXML(user);
                tfUsername.clear();
                pfPassword.clear();
                lblInfoLogin.setText("Tips: Tekan Enter untuk masuk, atau ESC untuk reset form.");
                lblInfoLogin.setStyle("-fx-font-size: 11px; -fx-text-fill: #666666;");
            } else {
                lblInfoLogin.setText("Login gagal! Gunakan username 'admin' dan password '1234'.");
                lblInfoLogin.setStyle("-fx-font-size: 11px; -fx-text-fill: #dc2626;");
                DialogHelper.tampilkanAlert(AlertType.ERROR, "Login Gagal", "Username atau password salah.");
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

    private void bukaDashboardFXML(String namaAdmin) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/mycompany/harmonicatalog/DashboardView.fxml"));
            Parent rootDashboard = loader.load();

            DashboardController controller = loader.getController();
            controller.initData(harmoniManager, namaAdmin, () -> {
                primaryStage.setTitle("HarmoniCatalog - Login Admin");
                primaryStage.setScene(sceneLogin);
                primaryStage.setResizable(false);
                primaryStage.setMinWidth(420);
                primaryStage.setMinHeight(320);
                primaryStage.setWidth(420);
                primaryStage.setHeight(330);
                primaryStage.centerOnScreen();
            });

            Scene sceneDashboard = new Scene(rootDashboard, 980, 680);
            primaryStage.setTitle("HarmoniCatalog - Dashboard FXML");
            primaryStage.setScene(sceneDashboard);
            primaryStage.setResizable(true);
            primaryStage.setMinWidth(860);
            primaryStage.setMinHeight(580);
            primaryStage.centerOnScreen();
        } catch (IOException e) {
            DialogHelper.tampilkanAlert(
                    AlertType.ERROR,
                    "LoadException / IOException",
                    "Gagal Memuat DashboardView.fxml",
                    e.getMessage()
            );
        }
    }

    public static void main(String[] args) {
        launch(args);
    }
}