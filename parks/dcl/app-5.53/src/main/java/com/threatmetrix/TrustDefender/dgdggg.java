package com.threatmetrix.TrustDefender;

import android.annotation.TargetApi;
import android.telephony.TelephonyManager;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public class dgdggg {

    /* JADX INFO: renamed from: b04120412ВВ0412В, reason: contains not printable characters */
    public static int f1211b041204120412 = 0;

    /* JADX INFO: renamed from: b0412В0412В0412В, reason: contains not printable characters */
    public static int f1212b041204120412 = 2;

    /* JADX INFO: renamed from: bВ0412ВВ0412В, reason: contains not printable characters */
    public static int f1213b04120412 = 5;

    /* JADX INFO: renamed from: bВВ0412В0412В, reason: contains not printable characters */
    public static int f1214b04120412 = 1;

    /* JADX INFO: renamed from: b044B044B044Bыы044Bы, reason: contains not printable characters */
    public static int m1288b044B044B044B044B() {
        return 54;
    }

    @TargetApi(26)
    /* JADX INFO: renamed from: bыыы044Bы044Bы, reason: contains not printable characters */
    public static String m1289b044B044B(TelephonyManager telephonyManager) throws Exception {
        if (((m1288b044B044B044B044B() + f1214b04120412) * m1288b044B044B044B044B()) % f1212b041204120412 != f1211b041204120412) {
            f1213b04120412 = 63;
            f1211b041204120412 = m1288b044B044B044B044B();
        }
        String imei = telephonyManager.getImei();
        if (imei != null) {
            return imei;
        }
        String meid = telephonyManager.getMeid();
        int i = f1213b04120412;
        if (((f1214b04120412 + i) * i) % f1212b041204120412 != f1211b041204120412) {
            f1213b04120412 = m1288b044B044B044B044B();
            f1211b041204120412 = 92;
        }
        return meid;
    }
}
