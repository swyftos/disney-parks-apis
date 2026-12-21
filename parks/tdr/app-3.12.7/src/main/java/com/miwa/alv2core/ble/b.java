package com.miwa.alv2core.ble;

import com.uecc.UEccUtility;
import java.security.MessageDigest;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
abstract class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static UEccUtility f32387a = new UEccUtility();

    public static boolean a(String str) {
        if (str != null && str.length() == 112) {
            try {
                byte[] bArrH = W6.a.h("B13A18B99D6464E246638024CC7C023E53B47A06B02F855D21803B435CDF1CFEF9FF1D43DF1608BC");
                byte[] bArrH2 = W6.a.h(str.substring(0, 32));
                byte[] bArrH3 = W6.a.h(str.substring(32));
                return f32387a.c(bArrH, MessageDigest.getInstance("SHA256").digest(bArrH2), bArrH3);
            } catch (Exception unused) {
            }
        }
        return false;
    }
}
