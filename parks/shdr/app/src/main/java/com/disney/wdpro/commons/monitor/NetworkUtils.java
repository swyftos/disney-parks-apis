package com.disney.wdpro.commons.monitor;

import java.io.IOException;
import java.net.InetAddress;
import java.net.Socket;
import java.net.URL;
import java.net.UnknownHostException;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
final class NetworkUtils {
    private NetworkUtils() {
    }

    public static boolean isHostReachable(String str) {
        try {
            URL url = new URL(str);
            try {
                new Socket(InetAddress.getByName(url.getHost()), "https".equalsIgnoreCase(url.getProtocol()) ? 443 : 80).close();
            } catch (IOException unused) {
            }
            return true;
        } catch (UnknownHostException | IOException unused2) {
            return false;
        }
    }
}
