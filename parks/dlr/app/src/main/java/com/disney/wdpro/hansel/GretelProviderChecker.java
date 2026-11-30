package com.disney.wdpro.hansel;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.ProviderInfo;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
public class GretelProviderChecker {
    public static boolean isProviderInstalled(Context context) {
        try {
            String string = context.getString(R.string.gretel_uri_authority);
            if (string.isEmpty()) {
                return false;
            }
            for (PackageInfo packageInfo : context.getPackageManager().getInstalledPackages(8)) {
                ProviderInfo[] providerInfoArr = packageInfo.providers;
                if (string.contains(packageInfo.packageName) && providerInfoArr != null && providerInfoArr.length > 0) {
                    for (ProviderInfo providerInfo : providerInfoArr) {
                        if (string.contains(providerInfo.authority)) {
                            return true;
                        }
                    }
                }
            }
        } catch (Exception unused) {
        }
        return false;
    }
}
