package com.samsung.android.sdk.sinstallreferrer;

/* JADX INFO: loaded from: aulani-dex\classes5.dex */
public class SInstallReferrer {
    public static int getVersionCode() {
        try {
            Integer num = 40;
            return num.intValue();
        } catch (NumberFormatException e) {
            e.printStackTrace();
            return -1;
        }
    }

    public static String getVersionName() {
        return "4.0.0";
    }
}
