package com.baidu.platform.comapi.f;

import android.content.Context;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public class a {
    private static int a = 621133959;

    private static int a(Context context) {
        try {
            return (context.getPackageManager().getPackageInfo("com.baidu.BaiduMap", 134217728).signingInfo.hasMultipleSigners() ? context.getPackageManager().getPackageInfo("com.baidu.BaiduMap", 134217728).signingInfo.getApkContentsSigners() : context.getPackageManager().getPackageInfo("com.baidu.BaiduMap", 134217728).signingInfo.getSigningCertificateHistory())[0].hashCode();
        } catch (Exception unused) {
            return 0;
        }
    }

    private static boolean b(Context context) {
        return a(context) == a;
    }

    public static boolean c(Context context) {
        return b(context);
    }
}
