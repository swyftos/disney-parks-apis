package com.threatmetrix.TrustDefenderMobile;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;
import java.net.UnknownHostException;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
class PutXML implements Runnable {
    private static final String TAG = "com.threatmetrix.TrustDefenderMobile.PutXML";
    private String fp_server;
    private String org_id;
    private String session_id;
    private int timeout;
    private String w;

    public PutXML(String str, String str2, String str3, String str4, int i) {
        this.fp_server = str;
        this.org_id = str2;
        this.session_id = str3;
        this.w = str4;
        this.timeout = i;
    }

    @Override // java.lang.Runnable
    public void run() throws Throwable {
        Socket socket = null;
        try {
            Socket socket2 = new Socket(this.fp_server, 8080);
            try {
                socket2.setSoTimeout(this.timeout);
                BufferedWriter bufferedWriter = new BufferedWriter(new PrintWriter(socket2.getOutputStream()));
                BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(socket2.getInputStream()));
                bufferedWriter.write("<handle sig=FF44EE55 session_id=" + this.session_id + " org_id=" + this.org_id + " w=" + this.w + " />");
                bufferedWriter.flush();
                if (bufferedReader.read() != -1) {
                    char[] cArr = {0};
                    for (int i = 0; i < 15; i++) {
                        bufferedWriter.write(cArr);
                    }
                    bufferedReader.read();
                }
                try {
                    socket2.close();
                } catch (IOException unused) {
                }
            } catch (UnknownHostException unused2) {
                socket = socket2;
                if (socket == null) {
                    return;
                }
                try {
                    socket.close();
                } catch (IOException unused3) {
                }
            } catch (IOException unused4) {
                socket = socket2;
                if (socket == null) {
                    return;
                }
                socket.close();
            } catch (Throwable th) {
                th = th;
                socket = socket2;
                if (socket != null) {
                    try {
                        socket.close();
                    } catch (IOException unused5) {
                    }
                }
                throw th;
            }
        } catch (UnknownHostException unused6) {
        } catch (IOException unused7) {
        } catch (Throwable th2) {
            th = th2;
        }
    }
}
