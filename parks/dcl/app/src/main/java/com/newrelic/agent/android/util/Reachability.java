package com.newrelic.agent.android.util;

import android.annotation.SuppressLint;
import android.content.Context;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import com.go.disney.disneycruise.athome.utils.AnalyticsConstants;
import java.net.InetSocketAddress;
import java.net.Socket;

/* JADX INFO: loaded from: classes6.dex */
public class Reachability {
    private static final int REACHABILITY_TIMEOUT = 500;

    @SuppressLint({"NewApi"})
    public static boolean hasReachableNetworkConnection(Context context, String str) {
        NetworkCapabilities networkCapabilities;
        try {
            ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService(AnalyticsConstants.CONNECTIVITY);
            boolean z = true;
            if (connectivityManager != null) {
                Network activeNetwork = connectivityManager.getActiveNetwork();
                if (activeNetwork == null || (networkCapabilities = connectivityManager.getNetworkCapabilities(activeNetwork)) == null || (!networkCapabilities.hasTransport(1) && !networkCapabilities.hasTransport(0) && !networkCapabilities.hasTransport(3) && !networkCapabilities.hasTransport(4))) {
                    z = false;
                }
                if (z && str != null) {
                    Socket socket = new Socket();
                    try {
                        socket.connect(new InetSocketAddress(str, 443), 500);
                        socket.close();
                        return z;
                    } catch (Throwable th) {
                        try {
                            socket.close();
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                        }
                        throw th;
                    }
                }
            }
            return z;
        } catch (Exception unused) {
            return false;
        }
    }
}
