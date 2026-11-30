package com.braze.support;

import android.content.Intent;
import android.net.ConnectivityManager;
import android.net.NetworkCapabilities;
import android.net.NetworkInfo;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class c {
    public static final c a = new c();

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final com.braze.enums.d a(Intent intent, ConnectivityManager connectivityManager) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(intent, "intent");
        Intrinsics.checkNotNullParameter(connectivityManager, "connectivityManager");
        final String action = intent.getAction();
        if (!Intrinsics.areEqual("android.net.conn.CONNECTIVITY_CHANGE", action)) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) a, BrazeLogger.Priority.W, (Throwable) null, false, new Function0() { // from class: wf.q2
                public final Object invoke() {
                    return com.braze.support.c.a(action);
                }
            }, 6, (Object) null);
            return com.braze.enums.d.NONE;
        }
        try {
            NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
            boolean booleanExtra = intent.getBooleanExtra("noConnectivity", false);
            if (activeNetworkInfo == null || booleanExtra) {
                return com.braze.enums.d.NONE;
            }
            int type = activeNetworkInfo.getType();
            if (type != 0) {
                if (type == 1 || type == 6) {
                    return com.braze.enums.d.GREAT;
                }
                return type != 9 ? com.braze.enums.d.NONE : com.braze.enums.d.GOOD;
            }
            int subtype = activeNetworkInfo.getSubtype();
            if (subtype != 3) {
                return (subtype == 13 || subtype == 20) ? com.braze.enums.d.GREAT : com.braze.enums.d.BAD;
            }
            return com.braze.enums.d.GOOD;
        } catch (SecurityException e) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) a, BrazeLogger.Priority.E, (Throwable) e, false, new Function0() { // from class: wf.p2
                public final Object invoke() {
                    return com.braze.support.c.a();
                }
            }, 4, (Object) null);
            return com.braze.enums.d.NONE;
        }
    }

    public static final String a() {
        return "Failed to get active network information. Ensure the permission android.permission.ACCESS_NETWORK_STATE is defined in your AndroidManifest.xml";
    }

    public static final String a(String str) {
        return "Unexpected system broadcast received [" + str + "]";
    }

    public static final com.braze.enums.d a(NetworkCapabilities networkCapabilities) {
        if (networkCapabilities == null) {
            return com.braze.enums.d.NONE;
        }
        int iMin = Math.min(networkCapabilities.getLinkDownstreamBandwidthKbps(), networkCapabilities.getLinkUpstreamBandwidthKbps());
        if (iMin > 14000) {
            return com.braze.enums.d.GREAT;
        }
        if (iMin > 4000) {
            return com.braze.enums.d.GOOD;
        }
        return com.braze.enums.d.BAD;
    }
}
