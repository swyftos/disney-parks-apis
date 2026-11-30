package com.disney.wdpro.commons.monitor;

import java.io.IOException;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.net.SocketTimeoutException;
import java.net.URL;
import java.net.UnknownHostException;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
final class p {
    public static boolean a(String str) throws Throwable {
        if (str == null || str.isEmpty()) {
            return false;
        }
        Socket socket = null;
        try {
            URL url = new URL(str);
            int i = "https".equalsIgnoreCase(url.getProtocol()) ? 443 : 80;
            InetAddress byName = InetAddress.getByName(url.getHost());
            Socket socket2 = new Socket();
            try {
                socket2.connect(new InetSocketAddress(byName, i), 5000);
                try {
                    socket2.close();
                } catch (IOException unused) {
                }
                return true;
            } catch (SocketTimeoutException unused2) {
                socket = socket2;
                if (socket == null) {
                    return false;
                }
                try {
                    socket.close();
                    return false;
                } catch (IOException unused3) {
                    return false;
                }
            } catch (UnknownHostException unused4) {
                socket = socket2;
                if (socket == null) {
                    return false;
                }
                socket.close();
                return false;
            } catch (IOException unused5) {
                socket = socket2;
                if (socket == null) {
                    return false;
                }
                socket.close();
                return false;
            } catch (Exception unused6) {
                socket = socket2;
                if (socket == null) {
                    return false;
                }
                socket.close();
                return false;
            } catch (Throwable th) {
                th = th;
                socket = socket2;
                if (socket != null) {
                    try {
                        socket.close();
                    } catch (IOException unused7) {
                    }
                }
                throw th;
            }
        } catch (SocketTimeoutException unused8) {
        } catch (UnknownHostException unused9) {
        } catch (IOException unused10) {
        } catch (Exception unused11) {
        } catch (Throwable th2) {
            th = th2;
        }
    }
}
