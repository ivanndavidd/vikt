package com.gdn.vikt.controller;

import com.gdn.vikt.model.Notification;
import com.gdn.vikt.util.StringConstant;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.TextArea;


import java.net.URL;
import java.text.Normalizer;
import java.util.ResourceBundle;

/**
 * @author Rendi Januar
 */
public class AboutController implements Initializable {

    @FXML
    TextArea textAreaAbout;

    @FXML
    public void initialize(URL url, ResourceBundle resourceBundle){
        StringBuilder sb=new StringBuilder();
        getTextAbout(sb);
        textAreaAbout.appendText(sb.toString());
    }

    public void setScrollToTop(){
        textAreaAbout.setScrollTop(0);
    }

    private void getTextAbout(StringBuilder sb){
        sb.append("Version 2019.1.0")
        .append(Notification.NEW_LINE)
        .append("Vikt by Stockholm Teams (PT Global Digital Niaga / blibli.com)")
        .append(Notification.NEW_LINE).append(Notification.NEW_LINE)
        .append("Vikt akan mengcapture data dari device melalui COM port (RS-232) dan ")
        .append("mengambil hanya angka yang dikirimkan per barisnya. Data ini akan diproses berdasarkan konfigurasi ")
        .append("yang ada di dalam applikasi dan akan meletakkan data ini di CLIPBOARD. Untuk menggunakan data ini ")
        .append("hanya tinggal paste ke area yang ditunjukkan oleh cursor atau pencet CTRL+V\n")
        .append(Notification.NEW_LINE)
        .append("Usage :\n")
        .append("\t1. Colok device ke PC.\n")
        .append("\t2. Set port dan beberapa koneksi parameter lainnya di Input tab dan save update.\n")
        .append("\t3. Optional: Set proses yang akan dilakukan di process tab dan save update.\n")
        .append("\t4. Set output format di output tab dan save update.\n")
        .append("\t5. Pencet Start button di start/stop tab.\n")
        .append("\t6. Saat Vikt berjalan di background, letakkan cursor di lokasi yang diinginkan.\n")
        .append("\t7. Pencet CTRL+V atau paste.\n")
        .append(Notification.NEW_LINE)
        .append("Parameter Konfigurasi yang digunakan adalah :")
        .append(Notification.NEW_LINE)
        .append("INPUT:\n")
        .append("\t1. Port : Port yang akan dibaca oleh applikasi.\n")
        .append("\t2. Bits/s : Kecepatan data yang dikirimkan oleh device.\n")
        .append("\t3. Data bits : Panjang data yang akan dikirimkan oleh device.\n")
        .append("\t4. Stop bits : Tanda akhir data disetiap baris yang dikirimkan oleh device.\n")
        .append("\t5. Parity : bit yang dikirimkan mempunyai angka satu yang selalu genap atau ganjil.\n")
        .append(Notification.NEW_LINE)
        .append("PROCESS:\n")
        .append("\t1. Interval Speed : Periode data yang akan diproses oleh aplikasi.\n")
        .append("\t2. Repetition : Berapa kali data sama yang diproses akan dimasukkan ke clipboard.\n")
        .append("\t3. Round to : Banyaknya angka dibelakang koma yang dimasukkan ke clipboard.\n")
        .append("\t4. Round Mode : Pilihan mode pembulatan.\n")
        .append("\t\tDOWN : angka dibulatkan ke bawah jika angka desimal terakhir diatas 0.\n")
        .append("\t\tHALF_DOWN : angka dibulatkan ke bawah jika angka desimal terakhir 5.\n")
        .append("\t\tHALP_UP : angka dibulatkan ke atas jika angka diatas terakhir diatas 5.\n")
        .append("\t\tUP : angka dibulatkan ke atas jika angka diatas terakhir diatas 0.\n")
        .append(Notification.NEW_LINE)
        .append("OUTPUT:\n")
        .append("\t1. Template Output : Format yang akan diletakkan ke dalam clipboard.\n")
        .append("\t2. Debug Mode : Mode untuk tulis data masuk dan process ke tab event log.\n")
        .append(Notification.NEW_LINE).append(Notification.NEW_LINE)
        .append("Silahkan hubungi Team Stockholm untuk info lebih lanjut dan update\n")
        .append("Vikt powered by rxtx.qbang.org and Java 8");
    }

}
