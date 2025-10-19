import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;

public class PerhitunganDiskon extends JFrame {
    private JTextField txtHargaAsli, txtKupon;
    private JLabel lblHargaAkhir, lblHemat;
    private JComboBox<Integer> cbDiskon;
    private JButton btnHitung;
    private JSlider sliderDiskon;
    private JTextArea areaRiwayat;

    // Simpan riwayat perhitungan
    private ArrayList<String> riwayat = new ArrayList<>();

    public PerhitunganDiskon() {
        setTitle("Aplikasi Perhitungan Diskon");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(450, 500);
        setLocationRelativeTo(null);

        JPanel panel = new JPanel(new GridLayout(9, 2, 5, 5));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        // Komponen
        JLabel lblHarga = new JLabel("Harga Asli (Rp):");
        txtHargaAsli = new JTextField();

        JLabel lblDiskon = new JLabel("Persentase Diskon:");
        Integer[] persenDiskon = {5, 10, 15, 20, 25, 30, 40, 50};
        cbDiskon = new JComboBox<>(persenDiskon);

        JLabel lblSlider = new JLabel("Atau pilih via Slider:");
        sliderDiskon = new JSlider(0, 50, 10);
        sliderDiskon.setMajorTickSpacing(10);
        sliderDiskon.setPaintTicks(true);
        sliderDiskon.setPaintLabels(true);

        JLabel lblKupon = new JLabel("Kode Kupon (opsional):");
        txtKupon = new JTextField();

        btnHitung = new JButton("Hitung Diskon");

        lblHargaAkhir = new JLabel("Harga Akhir: Rp -");
        lblHemat = new JLabel("Penghematan: Rp -");

        JLabel lblRiwayat = new JLabel("Riwayat Perhitungan:");
        areaRiwayat = new JTextArea(8, 20);
        areaRiwayat.setEditable(false);
        JScrollPane scroll = new JScrollPane(areaRiwayat);

        // Tambahkan ke panel
        panel.add(lblHarga);
        panel.add(txtHargaAsli);
        panel.add(lblDiskon);
        panel.add(cbDiskon);
        panel.add(lblSlider);
        panel.add(sliderDiskon);
        panel.add(lblKupon);
        panel.add(txtKupon);
        panel.add(btnHitung);
        panel.add(new JLabel("")); // kosong
        panel.add(lblHargaAkhir);
        panel.add(lblHemat);
        panel.add(lblRiwayat);
        panel.add(scroll);

        add(panel);

        // EVENT LISTENER
        cbDiskon.addItemListener(new ItemListener() {
            public void itemStateChanged(ItemEvent e) {
                if (e.getStateChange() == ItemEvent.SELECTED) {
                    sliderDiskon.setValue((Integer) cbDiskon.getSelectedItem());
                }
            }
        });

        sliderDiskon.addChangeListener(e -> {
            int nilai = sliderDiskon.getValue();
            cbDiskon.setSelectedItem(nilai);
        });

        btnHitung.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                hitungDiskon();
            }
        });
    }

    private void hitungDiskon() {
        try {
            double hargaAsli = Double.parseDouble(txtHargaAsli.getText());
            int diskon = (Integer) cbDiskon.getSelectedItem();
            double hargaSetelahDiskon = hargaAsli - (hargaAsli * diskon / 100);

            // Kupon tambahan (contoh: KODE10 → diskon 10%)
            String kupon = txtKupon.getText().trim().toUpperCase();
            if (kupon.equals("KODE10")) {
                hargaSetelahDiskon *= 0.9;
            } else if (kupon.equals("HEMAT5")) {
                hargaSetelahDiskon *= 0.95;
            }

            double hemat = hargaAsli - hargaSetelahDiskon;

            lblHargaAkhir.setText(String.format("Harga Akhir: Rp %.2f", hargaSetelahDiskon));
            lblHemat.setText(String.format("Penghematan: Rp %.2f", hemat));

            String hasil = String.format("Harga: Rp %.2f | Diskon: %d%% | Hemat: Rp %.2f | Akhir: Rp %.2f",
                    hargaAsli, diskon, hemat, hargaSetelahDiskon);
            riwayat.add(hasil);
            tampilkanRiwayat();
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Masukkan harga asli yang valid!", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void tampilkanRiwayat() {
        areaRiwayat.setText("");
        for (String r : riwayat) {
            areaRiwayat.append(r + "\n");
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new PerhitunganDiskon().setVisible(true);
        });
    }
}
