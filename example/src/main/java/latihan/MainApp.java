package latihan;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.RadioButton;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.control.ToggleGroup;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class MainApp extends Application {

    Stage stage;
    Scene sceneLogin, sceneSewa;

    @Override
    public void start(Stage stage) {
        this.stage = stage;
        sceneLogin = loginScene();
        sceneSewa = sewaScene();

        stage.setTitle("Aplikasi Penyewaan Costume");
        stage.setScene(sceneLogin);
        stage.show();
    }

    // ================= SCENE 1 =================
    private Scene loginScene() {
        Label lbl = new Label("Selamat Datang");
        Button btnMasuk = new Button("Masuk");

        btnMasuk.setOnAction(e -> stage.setScene(sceneSewa));

        VBox root = new VBox(10, lbl, btnMasuk);
        root.setPadding(new Insets(20));

        return new Scene(root, 300, 200);
    }

    // ================= SCENE 2 =================
    @SuppressWarnings({ "UseSpecificCatch", "unchecked" })
    private Scene sewaScene() {

        TextField tfNama = new TextField();
        tfNama.setPromptText("Nama Penyewa");

        TextField tfHari = new TextField();
        tfHari.setPromptText("Jumlah Hari");

        RadioButton rbBiasa = new RadioButton("Costume Biasa");
        RadioButton rbPremium = new RadioButton("Costume Premium");

        ToggleGroup group = new ToggleGroup();
        rbBiasa.setToggleGroup(group);
        rbPremium.setToggleGroup(group);
        rbBiasa.setSelected(true);

        Button btnHitung = new Button("Hitung & Simpan");
        Button btnUpdate = new Button("Update");
        Button btnDelete = new Button("Delete");

        TextArea output = new TextArea();
        output.setEditable(false);

        // ================= TABLE VIEW =================
        TableView<DataModel> tableView = new TableView<>();

        TableColumn<DataModel, Integer> colId = new TableColumn<>("ID");
        colId.setCellValueFactory(new PropertyValueFactory<>("id"));

        TableColumn<DataModel, String> colNama = new TableColumn<>("Nama");
        colNama.setCellValueFactory(new PropertyValueFactory<>("nama"));

        TableColumn<DataModel, Integer> colHari = new TableColumn<>("Hari");
        colHari.setCellValueFactory(new PropertyValueFactory<>("jumlah"));

        TableColumn<DataModel, Double> colTotal = new TableColumn<>("Total");
        colTotal.setCellValueFactory(new PropertyValueFactory<>("totalHarga"));

        TableColumn<DataModel, String> colBarang = new TableColumn<>("Costume");
        colBarang.setCellValueFactory(new PropertyValueFactory<>("namaBarang"));

        tableView.getColumns().addAll(colId, colNama, colHari, colTotal, colBarang);
        tableView.setPrefHeight(150);

        tableView.setItems(DatabaseAkses.getAllAktif());

        // ================= EVENT HITUNG & SIMPAN =================
        btnHitung.setOnAction(e -> {
            try {
                String nama = tfNama.getText();
                int hari = Integer.parseInt(tfHari.getText());

                Costume costume;
                if (rbPremium.isSelected()) {
                    costume = new CostumePremium("Costume Premium", 180000, 50000);
                } else {
                    costume = new Costume("Costume Biasa", 150000);
                }

                costume.setHari(hari);
                double total = costume.hitungBiaya();

                DatabaseAkses db = new DatabaseAkses();
                boolean sukses = db.insertData(
                        nama,
                        hari,
                        (int) total,
                        costume.getNamaKostum()
                );

                output.setText(
                        "Nama Penyewa : " + nama + "\n" +
                        "Jenis Costume : " + costume.getNamaKostum() + "\n" +
                        "Lama Sewa    : " + hari + " hari\n" +
                        "Total Bayar  : Rp " + total + "\n\n" +
                        (sukses ? "Data berhasil disimpan ke database"
                                : "Gagal menyimpan data")
                );

                tableView.setItems(DatabaseAkses.getAllAktif());

            } catch (Exception ex) {
                output.setText("Input tidak valid!");
            }
        });

        // ================= KLIK TABLE -> ISI FORM =================
        tableView.setOnMouseClicked(e -> {
            DataModel selected = tableView.getSelectionModel().getSelectedItem();

            if (selected != null) {
                tfNama.setText(selected.getNama());
                tfHari.setText(String.valueOf(selected.getJumlah()));

                if (selected.getNamaBarang().equals("Costume Premium")) {
                    rbPremium.setSelected(true);
                } else {
                    rbBiasa.setSelected(true);
                }
            }
        });

      btnUpdate.setOnAction(e -> {

    DataModel selected = tableView.getSelectionModel().getSelectedItem();

    if (selected == null) {
        output.setText("❌ Pilih data dulu di tabel");
        return;
    }

    try {
        String nama = tfNama.getText();
        int hari = Integer.parseInt(tfHari.getText());

        Costume costume;
        if (rbPremium.isSelected()) {
            costume = new CostumePremium("Costume Premium", 180000, 50000);
        } else {
            costume = new Costume("Costume Biasa", 150000);
        }

        costume.setHari(hari);
        double total = costume.hitungBiaya();

        boolean sukses = DatabaseAkses.updateData(
                selected.getId(),
                nama,
                hari,
                (int) total,
                costume.getNamaKostum()
        );

        if (sukses) {
            tableView.setItems(DatabaseAkses.getAllAktif());
            output.setText("✅ Data berhasil diupdate");
        } else {
            output.setText("❌ Gagal update data ke database");
        }

    } catch (Exception ex) {
        output.setText("❌ Input tidak valid!");
    }
});


    btnDelete.setOnAction(e -> {

    DataModel selected = tableView.getSelectionModel().getSelectedItem();

    if (selected == null) {
        output.setText("❌ Pilih data dulu di tabel");
        return;
    }

    boolean sukses = DatabaseAkses.deleteData(selected.getId());

    if (sukses) {
        tableView.setItems(DatabaseAkses.getAllAktif());
        output.setText("🗑 Data berhasil dihapus");
        tfNama.clear();
        tfHari.clear();
    } else {
        output.setText("❌ Gagal hapus data ke database");
    }
});


        VBox root = new VBox(10,
                tfNama,
                tfHari,
                rbBiasa,
                rbPremium,
                btnHitung,
                btnUpdate,
                btnDelete,
                output,
                tableView
        );

        root.setPadding(new Insets(20));
        return new Scene(root, 450, 600);
    }

    public static void main(String[] args) {
        launch(args);
    }
}
