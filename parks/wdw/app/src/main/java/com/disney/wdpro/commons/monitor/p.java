package com.disney.wdpro.commons.monitor;

import com.disney.wdpro.commerce_hybrid_ui.universal_checkout.utils.HybridUtilities;
import java.io.IOException;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.net.SocketTimeoutException;
import java.net.URL;
import java.net.UnknownHostException;

/* JADX INFO: loaded from: classes35.dex */
final class p {
    static final int CONNECT_TIMEOUT_MS = 5000;

    public static boolean a(String str) throws Throwable {
        if (str == null || str.isEmpty()) {
            return false;
        }
        Socket socket = null;
        try {
            URL url = new URL(str);
            int i = HybridUtilities.BUNDLE_SCHEME.equalsIgnoreCase(url.getProtocol()) ? 443 : 80;
            InetAddress byName = InetAddress.getByName(url.getHost());
            Socket socket2 = new Socket();
            try {
                socket2.connect(new InetSocketAddress(byName, i), CONNECT_TIMEOUT_MS);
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
