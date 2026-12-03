package com.miwa.alv2core.ble;

import com.uecc.UEccUtility;
import java.security.MessageDigest;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
abstract class b {
    private static UEccUtility a = new UEccUtility();

    public static boolean a(String str) {
        if (str != null && str.length() == 112) {
            try {
                byte[] bArrH = a7.a.h("B13A18B99D6464E246638024CC7C023E53B47A06B02F855D21803B435CDF1CFEF9FF1D43DF1608BC");
                byte[] bArrH2 = a7.a.h(str.substring(0, 32));
                byte[] bArrH3 = a7.a.h(str.substring(32));
                return a.c(bArrH, MessageDigest.getInstance("SHA256").digest(bArrH2), bArrH3);
            } catch (Exception unused) {
            }
        }
        return false;
    }
}
