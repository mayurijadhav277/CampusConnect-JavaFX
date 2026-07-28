package com.sairam;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;

import javafx.scene.text.Text;

public class FirebaseAuthController {

    private static final String API_KEY="AIzaSyDefOVBVN_Ky6rzkEBSzFTMs4U69elyWng" ;

    public boolean signInWithEmailAndPassword(String email, String password) {
                try {
                    URL url = new URL("https://identitytoolkit.googleapis.com/v1/accounts:signInWithPassword?key=" + API_KEY);
                    HttpURLConnection conn = (HttpURLConnection) url.openConnection();

                    conn.setRequestMethod("POST");
                    conn.setRequestProperty("Content-Type", "application/json");
                    conn.setDoOutput(true);

                    String payload = String.format("{\"email\":\"%s\",\"password\":\"%s\",\"returnSecureToken\":true}", email, password);

                    OutputStream os = conn.getOutputStream();
                    os.write(payload.getBytes());
                    
                    int responseCode = conn.getResponseCode();
                    if (responseCode == 200) {
                        return true;
                    } else {
                        try (BufferedReader br = new BufferedReader(new InputStreamReader(conn.getErrorStream()))) {
                            String line;
                            while ((line = br.readLine()) != null) {
                                System.out.println(line);
                            }
                        }
                        return false;
                    }
                } catch (Exception ex) {
                    ex.printStackTrace();
                    return false;
                }


    }
    public boolean registerStudent(String email, String password) {
    try {
        URL url = new URL("https://identitytoolkit.googleapis.com/v1/accounts:signUp?key=" + API_KEY);
        HttpURLConnection conn = (HttpURLConnection) url.openConnection();

        conn.setRequestMethod("POST");
        conn.setRequestProperty("Content-Type", "application/json");
        conn.setDoOutput(true);

        String payload = String.format("{\"email\":\"%s\",\"password\":\"%s\",\"returnSecureToken\":true}", email, password);
        OutputStream os = conn.getOutputStream();
        os.write(payload.getBytes());
        os.flush();

        int responseCode = conn.getResponseCode();
        if (responseCode == 200) {
            return true;
        } else {
            BufferedReader br = new BufferedReader(new InputStreamReader(conn.getErrorStream()));
            String line;
            while ((line = br.readLine()) != null) {
                System.out.println(line);
            }
            return false;
        }

    } catch (Exception e) {
        e.printStackTrace();
        return false;
    }
}


       public boolean signInWithEmailAndPassword(Text t5, Text t6) {
                try {
                    URL url = new URL("https://identitytoolkit.googleapis.com/v1/accounts:signInWithPassword?key=" + API_KEY);
                    HttpURLConnection conn = (HttpURLConnection) url.openConnection();

                    conn.setRequestMethod("POST");
                    conn.setRequestProperty("Content-Type", "application/json");
                    conn.setDoOutput(true);

                    String payload = String.format("{\"email\":\"%s\",\"password\":\"%s\",\"returnSecureToken\":true}", t5, t6);

                    OutputStream os = conn.getOutputStream();
                    os.write(payload.getBytes());
                    
                    int responseCode = conn.getResponseCode();
                    if (responseCode == 200) {
                        return true;
                    } else {
                        try (BufferedReader br = new BufferedReader(new InputStreamReader(conn.getErrorStream()))) {
                            String line;
                            while ((line = br.readLine()) != null) {
                                System.out.println(line);
                            }
                        }
                        return false;
                    }
                } catch (Exception ex) {
                    ex.printStackTrace();
                    return false;
                }


    }

    public boolean registerRec(Text t5, Text t6) {
    try {
        URL url = new URL("https://identitytoolkit.googleapis.com/v1/accounts:signUp?key=" + API_KEY);
        HttpURLConnection conn = (HttpURLConnection) url.openConnection();

        conn.setRequestMethod("POST");
        conn.setRequestProperty("Content-Type", "application/json");
        conn.setDoOutput(true);

        String payload = String.format("{\"email\":\"%s\",\"password\":\"%s\",\"returnSecureToken\":true}", t5,t6);
        OutputStream os = conn.getOutputStream();
        os.write(payload.getBytes());
        os.flush();

        int responseCode = conn.getResponseCode();
        if (responseCode == 200) {
            return true;
        } else {
            BufferedReader br = new BufferedReader(new InputStreamReader(conn.getErrorStream()));
            String line;
            while ((line = br.readLine()) != null) {
                System.out.println(line);
            }
            return false;
        }

    } catch (Exception e) {
        e.printStackTrace();
        return false;
    }
}

}
