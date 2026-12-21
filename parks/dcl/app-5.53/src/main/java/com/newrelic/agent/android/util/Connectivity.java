package com.newrelic.agent.android.util;

import android.annotation.SuppressLint;
import android.content.Context;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.os.Build;
import android.telephony.TelephonyManager;
import com.newrelic.agent.android.api.common.CarrierType;
import com.newrelic.agent.android.api.common.WanType;
import com.newrelic.agent.android.logging.AgentLog;
import com.newrelic.agent.android.logging.AgentLogManager;
import com.onetrust.otpublishers.headless.Public.Response.OTResponseCode;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public final class Connectivity {
    private static final String ANDROID = "Android";
    private static AgentLog log = AgentLogManager.getAgentLog();

    public static String carrierNameFromContext(Context context) {
        return getCarrierName(context);
    }

    public static String wanType(Context context) {
        return getWanType(context);
    }

    private static String getCarrierName(Context context) {
        ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
        if (connectivityManager == null) {
            return "unknown";
        }
        try {
            Network activeNetwork = connectivityManager.getActiveNetwork();
            if (activeNetwork == null) {
                return "none";
            }
            NetworkCapabilities networkCapabilities = connectivityManager.getNetworkCapabilities(activeNetwork);
            if (networkCapabilities == null) {
                return "unknown";
            }
            if (networkCapabilities.hasTransport(3)) {
                return CarrierType.ETHERNET;
            }
            if (networkCapabilities.hasTransport(0)) {
                return carrierNameFromTelephonyManager(context);
            }
            if (networkCapabilities.hasTransport(1)) {
                return "wifi";
            }
            if (!networkCapabilities.hasTransport(2)) {
                return "unknown";
            }
            return CarrierType.BLUETOOTH;
        } catch (SecurityException unused) {
            log.warn("Cannot determine network state. Enable android.permission.ACCESS_NETWORK_STATE in your manifest.");
            return "unknown";
        }
    }

    private static String getWanType(Context context) {
        ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
        if (connectivityManager == null) {
            return "unknown";
        }
        try {
            Network activeNetwork = connectivityManager.getActiveNetwork();
            if (activeNetwork == null) {
                return "none";
            }
            NetworkCapabilities networkCapabilities = connectivityManager.getNetworkCapabilities(activeNetwork);
            if (networkCapabilities == null) {
                return "unknown";
            }
            if (networkCapabilities.hasTransport(1)) {
                return "wifi";
            }
            if (networkCapabilities.hasTransport(0)) {
                TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService("phone");
                if (telephonyManager != null) {
                    return connectionNameFromNetworkSubtype(getNetworkType(telephonyManager));
                }
            } else if (networkCapabilities.hasTransport(3)) {
                return WanType.ETHERNET;
            }
            return "unknown";
        } catch (SecurityException unused) {
            log.audit("Cannot determine network state. Enable android.permission.ACCESS_NETWORK_STATE in your manifest.");
            return "unknown";
        }
    }

    private static String carrierNameFromTelephonyManager(Context context) {
        String networkOperatorName;
        TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService("phone");
        if (telephonyManager == null || (networkOperatorName = telephonyManager.getNetworkOperatorName()) == null || networkOperatorName.isEmpty()) {
            return "unknown";
        }
        String str = Build.PRODUCT;
        return (networkOperatorName.equals(ANDROID) && (str.equals("google_sdk") || str.equals("sdk") || str.equals("sdk_x86") || Build.FINGERPRINT.startsWith("generic"))) ? "wifi" : networkOperatorName;
    }

    private static String connectionNameFromNetworkSubtype(int i) {
        switch (i) {
            case 1:
                return WanType.GPRS;
            case 2:
                return WanType.EDGE;
            case 3:
                return WanType.UMTS;
            case 4:
                return WanType.CDMA;
            case 5:
                return WanType.EVDO_REV_0;
            case 6:
                return WanType.EVDO_REV_A;
            case 7:
                return WanType.RTT;
            case 8:
                return WanType.HSDPA;
            case 9:
                return WanType.HSUPA;
            case 10:
                return WanType.HSPA;
            case 11:
                return WanType.IDEN;
            case OTResponseCode.MULTI_PROFILE_SWITCH_PROFILE_NOT_ALLOWED /* 12 */:
                return WanType.EVDO_REV_B;
            case OTResponseCode.MULTI_PROFILE_PROFILE_DELETE_FAILED /* 13 */:
                return WanType.LTE;
            case OTResponseCode.MULTI_PROFILE_PROFILE_DELETED_SUCCESSFULLY /* 14 */:
                return WanType.HRPD;
            case OTResponseCode.MULTI_PROFILE_PROFILE_RENAME_FAILED /* 15 */:
                return WanType.HSPAP;
            default:
                return "unknown";
        }
    }

    @SuppressLint({"MissingPermission"})
    private static int getNetworkType(TelephonyManager telephonyManager) {
        try {
            return telephonyManager.getDataNetworkType();
        } catch (SecurityException unused) {
            log.audit("Cannot determine network type. Enable android.permission.READ_PHONE_STATE in your manifest.");
            return telephonyManager.getNetworkType();
        }
    }
}
