package controller;

import model.Pasien;
import javax.swing.SwingWorker;
import java.net.HttpURLConnection;
import java.net.URI;
import java.net.URL;
import java.io.OutputStream;

public class PasienController {

    private final String API_URL =
        "http://localhost/klinik-app/src/controller/PasienController.php";

    public void simpan(Pasien pasien) {

        SwingWorker<Void, Void> worker = new SwingWorker<>() {
            @Override
            protected Void doInBackground() {
                try {
                    URI uri = URI.create(API_URL);
URL url = uri.toURL();

                    HttpURLConnection conn =
                        (HttpURLConnection) url.openConnection();

                    conn.setRequestMethod("POST");
                    conn.setRequestProperty("Content-Type", "application/json");
                    conn.setDoOutput(true);

                    OutputStream os = conn.getOutputStream();
                    os.write(pasien.toJSON().getBytes());
                    os.close();

                    conn.getResponseCode(); // trigger request
                } catch (Exception e) {
                    System.err.println("Gagal kirim data: " + e.getMessage());
                }
                return null;
            }
        };
        worker.execute();
    }
}
