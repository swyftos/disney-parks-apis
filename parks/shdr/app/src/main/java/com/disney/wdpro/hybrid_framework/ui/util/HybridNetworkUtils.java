package com.disney.wdpro.hybrid_framework.ui.util;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkCapabilities;
import android.net.NetworkInfo;
import android.telephony.TelephonyManager;
import com.disney.wdpro.hybrid_framework.model.response.NetworkResponse;
import com.disney.wdpro.support.permission.PermissionUtils;
import com.disney.wdpro.support.permission.checker.DoubleChecker;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public class HybridNetworkUtils {
    private HybridNetworkUtils() {
    }

    public static NetworkResponse.NetworkType getNetworkType(Context context) {
        ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
        if (connectivityManager == null || connectivityManager.getActiveNetworkInfo() == null || !connectivityManager.getActiveNetworkInfo().isAvailable()) {
            return NetworkResponse.NetworkType.NA;
        }
        NetworkInfo networkInfo = connectivityManager.getNetworkInfo(1);
        if (networkInfo != null && networkInfo.getState() != null && (networkInfo.getState() == NetworkInfo.State.CONNECTED || networkInfo.getState() == NetworkInfo.State.CONNECTING)) {
            return NetworkResponse.NetworkType.WIFI;
        }
        NetworkResponse.NetworkType networkType = NetworkResponse.NetworkType.WIFI;
        int dataNetworkType = PermissionUtils.readPhoneStateGranted(context, new DoubleChecker()) ? ((TelephonyManager) context.getSystemService("phone")).getDataNetworkType() : 0;
        if (dataNetworkType != 3) {
            if (dataNetworkType == 20) {
                return NetworkResponse.NetworkType.FIVE_G;
            }
            if (dataNetworkType != 5 && dataNetworkType != 6) {
                switch (dataNetworkType) {
                    case 8:
                    case 9:
                    case 10:
                        break;
                    default:
                        switch (dataNetworkType) {
                            case 12:
                            case 14:
                            case 15:
                                break;
                            case 13:
                                return NetworkResponse.NetworkType.FOUR_G;
                            default:
                                return NetworkResponse.NetworkType.NA;
                        }
                        break;
                }
            }
        }
        return NetworkResponse.NetworkType.THREE_G;
    }

    public static boolean isAnyNetworkAvailable(Context context) {
        NetworkCapabilities networkCapabilities;
        ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
        return connectivityManager != null && (networkCapabilities = connectivityManager.getNetworkCapabilities(connectivityManager.getActiveNetwork())) != null && networkCapabilities.hasCapability(12) && networkCapabilities.hasCapability(16);
    }
}
