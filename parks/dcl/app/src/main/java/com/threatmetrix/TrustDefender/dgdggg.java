package com.threatmetrix.TrustDefender;

import android.annotation.TargetApi;
import android.telephony.TelephonyManager;

/* JADX INFO: loaded from: classes6.dex */
public class dgdggg {

    /* JADX INFO: renamed from: b04120412ВВ0412В, reason: contains not printable characters */
    public static int f1252b041204120412 = 0;

    /* JADX INFO: renamed from: b0412В0412В0412В, reason: contains not printable characters */
    public static int f1253b041204120412 = 2;

    /* JADX INFO: renamed from: bВ0412ВВ0412В, reason: contains not printable characters */
    public static int f1254b04120412 = 5;

    /* JADX INFO: renamed from: bВВ0412В0412В, reason: contains not printable characters */
    public static int f1255b04120412 = 1;

    /* JADX INFO: renamed from: b044B044B044Bыы044Bы, reason: contains not printable characters */
    public static int m6129b044B044B044B044B() {
        return 54;
    }

    @TargetApi(26)
    /* JADX INFO: renamed from: bыыы044Bы044Bы, reason: contains not printable characters */
    public static String m6130b044B044B(TelephonyManager telephonyManager) throws Exception {
        if (((m6129b044B044B044B044B() + f1255b04120412) * m6129b044B044B044B044B()) % f1253b041204120412 != f1252b041204120412) {
            f1254b04120412 = 63;
            f1252b041204120412 = m6129b044B044B044B044B();
        }
        String imei = telephonyManager.getImei();
        if (imei != null) {
            return imei;
        }
        String meid = telephonyManager.getMeid();
        int i = f1254b04120412;
        if (((f1255b04120412 + i) * i) % f1253b041204120412 != f1252b041204120412) {
            f1254b04120412 = m6129b044B044B044B044B();
            f1252b041204120412 = 92;
        }
        return meid;
    }
}
