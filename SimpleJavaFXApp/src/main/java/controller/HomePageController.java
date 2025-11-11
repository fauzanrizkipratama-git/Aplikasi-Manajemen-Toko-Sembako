package controller;

import java.net.URL;
import java.util.ResourceBundle;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Alert;
import javafx.scene.control.DatePicker;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import model.Barang;

public class HomePageController implements Initializable {
    @FXML
    private TextField inputNama;
    @FXML
    private TextField inputStok;
    @FXML
    private TextField inputHarga;
    @FXML
    private DatePicker inputTanggal;
    @FXML
    private TableView<Barang> tableBarang;
    @FXML
    private TableColumn<Barang, String> colNama;
    @FXML
    private TableColumn<Barang, Integer> colStok;
    @FXML
    private TableColumn<Barang, Double> colHarga;
    @FXML
    private TableColumn<Barang, String> colTanggal;
    
    private ObservableList<Barang> dataBarang;
    
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        dataBarang = FXCollections.observableArrayList();
        dataBarang.add(new Barang("Beras", 8, 13000, "2025-11-11"));
        
        colTanggal.setCellValueFactory(new PropertyValueFactory<>("tanggal"));
        colNama.setCellValueFactory(new PropertyValueFactory<>("namaBarang"));
        colStok.setCellValueFactory(new PropertyValueFactory<>("stokBarang"));
        colHarga.setCellValueFactory(new PropertyValueFactory<>("hargaBarang"));
 
        tableBarang.setItems(dataBarang);

        tableBarang.getSelectionModel().selectedItemProperty().addListener(
            (observable, oldValue, newValue) -> showBarangDetails(newValue));   
    }
    
    private void showBarangDetails(Barang brg) {
        if (brg != null) {
            inputTanggal.setValue(java.time.LocalDate.parse(brg.getTanggal()));
            inputNama.setText(brg.getNamaBarang());
            inputStok.setText(String.valueOf(brg.getStokBarang()));
            inputHarga.setText(String.valueOf(brg.getHargaBarang()));
        } else {
            inputTanggal.setValue(null);
            inputNama.setText("");
            inputStok.setText("");
            inputHarga.setText("");
        }
    }
    
    @FXML
    private void handleAddBarang(ActionEvent event) {
        String namaBarang = inputNama.getText();
        String stokText = inputStok.getText();
        String hargaText = inputHarga.getText();
        String tanggal = inputTanggal.getValue() != null ? inputTanggal.getValue().toString():"";

        if (namaBarang.isEmpty() || stokText.isEmpty() || hargaText.isEmpty() || tanggal.isEmpty()) {
            showAlert(Alert.AlertType.WARNING, "Input Error", "Nama, Stok, Harga, dan Tanggal tidak boleh kosong.");
            return;
        }
        int stokBarang = Integer.parseInt(stokText);
        double hargaBarang = Double.parseDouble(hargaText);

        Barang baru = new Barang(namaBarang, stokBarang, hargaBarang, tanggal);
        dataBarang.add(baru);
        clearFields();
        showAlert(Alert.AlertType.INFORMATION, "Sukses", "Data Barang berhasil ditambahkan.");
    }

    @FXML
    private void handleEditBarang(ActionEvent event) {
        Barang selectedBrg = tableBarang.getSelectionModel().getSelectedItem();

        if (selectedBrg != null) {
            // Update object model menggunakan setter biasa
            selectedBrg.setNamaBarang(inputNama.getText()); 
            selectedBrg.setStokBarang(Integer.parseInt(inputStok.getText())); 
            selectedBrg.setHargaBarang(Double.parseDouble(inputHarga.getText()));
            selectedBrg.setTanggal(inputTanggal.getValue() != null ? inputTanggal.getValue().toString():"");

            tableBarang.refresh();
            
            showAlert(Alert.AlertType.INFORMATION, "Sukses", "Data Barang berhasil diubah.");
        } else {
            showAlert(Alert.AlertType.WARNING, "Peringatan", "Pilih Barang yang ingin diubah.");
        }
    }

    @FXML
    private void handleDeleteBarang(ActionEvent event) {
        Barang selectedBrg = tableBarang.getSelectionModel().getSelectedItem();

        if (selectedBrg != null) {
            dataBarang.remove(selectedBrg);
            clearFields();
            showAlert(Alert.AlertType.INFORMATION, "Sukses", "Data Barang berhasil dihapus.");
        } else {
            showAlert(Alert.AlertType.WARNING, "Peringatan", "Pilih Barang yang ingin dihapus.");
        }
    }
    
    // Utilitas
    private void clearFields() {
        inputNama.clear();
        inputStok.clear();
        inputHarga.clear();
        inputTanggal.setValue(null);
        tableBarang.getSelectionModel().clearSelection();
    }
    
    private void showAlert(Alert.AlertType type, String title, String content) {
        Alert alert = new Alert(type);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(content);
        alert.showAndWait();
    }
    
    
}
