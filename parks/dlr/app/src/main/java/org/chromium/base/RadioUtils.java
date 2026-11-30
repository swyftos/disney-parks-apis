package org.chromium.base;

import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.os.Process;
import android.telephony.SignalStrength;
import android.telephony.TelephonyManager;
import internal.org.jni_zero.CalledByNative;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
public class RadioUtils {
    private static Boolean a;
    private static Boolean b;

    private RadioUtils() {
    }

    private static boolean a() {
        if (a == null) {
            a = Boolean.valueOf(b.a(f.d(), "android.permission.ACCESS_NETWORK_STATE", Process.myPid(), Process.myUid()) == 0);
        }
        return a.booleanValue();
    }

    private static boolean b() {
        if (b == null) {
            b = Boolean.valueOf(b.a(f.d(), "android.permission.ACCESS_WIFI_STATE", Process.myPid(), Process.myUid()) == 0);
        }
        return b.booleanValue();
    }

    @CalledByNative
    private static int getCellDataActivity() {
        TraceEvent traceEventW = TraceEvent.W("RadioUtils::getCellDataActivity");
        try {
            try {
                int dataActivity = ((TelephonyManager) f.d().getSystemService("phone")).getDataActivity();
                if (traceEventW != null) {
                    traceEventW.close();
                }
                return dataActivity;
            } catch (SecurityException unused) {
                if (traceEventW == null) {
                    return -1;
                }
                traceEventW.close();
                return -1;
            }
        } catch (Throwable th) {
            if (traceEventW != null) {
                try {
                    traceEventW.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    @CalledByNative
    private static int getCellSignalLevel() {
        TraceEvent traceEventW = TraceEvent.W("RadioUtils::getCellSignalLevel");
        try {
            int level = -1;
            try {
                SignalStrength signalStrength = ((TelephonyManager) f.d().getSystemService("phone")).getSignalStrength();
                if (signalStrength != null) {
                    level = signalStrength.getLevel();
                }
            } catch (SecurityException unused) {
            }
            if (traceEventW != null) {
                traceEventW.close();
            }
            return level;
        } catch (Throwable th) {
            if (traceEventW != null) {
                try {
                    traceEventW.close();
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
        TraceEvent traceEventW = TraceEvent.W("RadioUtils::isWifiConnected");
        try {
            ConnectivityManager connectivityManager = (ConnectivityManager) f.d().getSystemService("connectivity");
            Network activeNetwork = connectivityManager.getActiveNetwork();
            if (activeNetwork == null) {
                if (traceEventW != null) {
                    traceEventW.close();
                }
                return false;
            }
            NetworkCapabilities networkCapabilities = connectivityManager.getNetworkCapabilities(activeNetwork);
            if (networkCapabilities == null) {
                if (traceEventW != null) {
                    traceEventW.close();
                }
                return false;
            }
            boolean zHasTransport = networkCapabilities.hasTransport(1);
            if (traceEventW != null) {
                traceEventW.close();
            }
            return zHasTransport;
        } catch (Throwable th) {
            if (traceEventW != null) {
                try {
                    traceEventW.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }
}
