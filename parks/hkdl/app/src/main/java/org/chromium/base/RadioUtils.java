package org.chromium.base;

import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.os.Process;
import android.telephony.SignalStrength;
import android.telephony.TelephonyManager;
import internal.org.jni_zero.CalledByNative;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
public class RadioUtils {
    private static Boolean a;
    private static Boolean b;

    private RadioUtils() {
    }

    private static boolean a() {
        if (a == null) {
            a = Boolean.valueOf(c.a(g.d(), "android.permission.ACCESS_NETWORK_STATE", Process.myPid(), Process.myUid()) == 0);
        }
        return a.booleanValue();
    }

    private static boolean b() {
        if (b == null) {
            b = Boolean.valueOf(c.a(g.d(), "android.permission.ACCESS_WIFI_STATE", Process.myPid(), Process.myUid()) == 0);
        }
        return b.booleanValue();
    }

    @CalledByNative
    private static int getCellDataActivity() {
        TraceEvent traceEventO = TraceEvent.O("RadioUtils::getCellDataActivity");
        try {
            try {
                int dataActivity = ((TelephonyManager) g.d().getSystemService("phone")).getDataActivity();
                if (traceEventO != null) {
                    traceEventO.close();
                }
                return dataActivity;
            } catch (SecurityException unused) {
                if (traceEventO == null) {
                    return -1;
                }
                traceEventO.close();
                return -1;
            }
        } catch (Throwable th) {
            if (traceEventO != null) {
                try {
                    traceEventO.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    @CalledByNative
    private static int getCellSignalLevel() {
        TraceEvent traceEventO = TraceEvent.O("RadioUtils::getCellSignalLevel");
        try {
            int level = -1;
            try {
                SignalStrength signalStrength = ((TelephonyManager) g.d().getSystemService("phone")).getSignalStrength();
                if (signalStrength != null) {
                    level = signalStrength.getLevel();
                }
            } catch (SecurityException unused) {
            }
            if (traceEventO != null) {
                traceEventO.close();
            }
            return level;
        } catch (Throwable th) {
            if (traceEventO != null) {
                try {
                    traceEventO.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    @CalledByNative
    private static boolean isSupported() {
        return a() && b();
    }

    @CalledByNative
    private static boolean isWifiConnected() {
        TraceEvent traceEventO = TraceEvent.O("RadioUtils::isWifiConnected");
        try {
            ConnectivityManager connectivityManager = (ConnectivityManager) g.d().getSystemService("connectivity");
            Network activeNetwork = connectivityManager.getActiveNetwork();
            if (activeNetwork == null) {
                if (traceEventO != null) {
                    traceEventO.close();
                }
                return false;
            }
            NetworkCapabilities networkCapabilities = connectivityManager.getNetworkCapabilities(activeNetwork);
            if (networkCapabilities == null) {
                if (traceEventO != null) {
                    traceEventO.close();
                }
                return false;
            }
            boolean zHasTransport = networkCapabilities.hasTransport(1);
            if (traceEventO != null) {
                traceEventO.close();
            }
            return zHasTransport;
        } catch (Throwable th) {
            if (traceEventO != null) {
                try {
                    traceEventO.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }
}
