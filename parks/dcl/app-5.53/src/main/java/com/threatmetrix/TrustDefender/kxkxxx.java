package com.threatmetrix.TrustDefender;

import android.annotation.TargetApi;
import android.content.Context;
import android.os.PowerManager;
import com.threatmetrix.TrustDefender.internal.gdddgd;
import com.threatmetrix.TrustDefender.internal.wjjjjj;
import java.lang.reflect.InvocationTargetException;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public class kxkxxx {

    /* JADX INFO: renamed from: b041B041BЛЛ041BЛ, reason: contains not printable characters */
    public static int f1976b041B041B041B = 44;

    /* JADX INFO: renamed from: b041BЛ041BЛ041BЛ, reason: contains not printable characters */
    public static int f1977b041B041B041B = 1;

    /* JADX INFO: renamed from: bЛ041B041BЛ041BЛ, reason: contains not printable characters */
    public static int f1978b041B041B041B = 2;

    /* JADX INFO: renamed from: bЛ041BЛЛ041BЛ, reason: contains not printable characters */
    private static final String f1979b041B041B;

    /* JADX INFO: renamed from: bЛЛ041BЛ041BЛ, reason: contains not printable characters */
    public static int f1980b041B041B;

    static {
        int i = f1976b041B041B041B;
        if ((i * (f1977b041B041B041B + i)) % m1815b04130413041304130413() != 0) {
            f1976b041B041B041B = m1816b0413041304130413();
            f1980b041B041B = 32;
        }
        f1979b041B041B = kkmkkk.m1514b041D041D041D(kxkxxx.class);
    }

    /* JADX INFO: renamed from: b04130413041304130413Г, reason: contains not printable characters */
    public static int m1815b04130413041304130413() {
        return 2;
    }

    /* JADX INFO: renamed from: bГ0413041304130413Г, reason: contains not printable characters */
    public static int m1816b0413041304130413() {
        return 23;
    }

    @TargetApi(20)
    /* JADX INFO: renamed from: bГГГГГ0413, reason: contains not printable characters */
    public static boolean m1817b0413(Context context) throws Exception {
        Class cls = Character.TYPE;
        if (!xxxxkk.xkxxxk.m2199b041E041E041E()) {
            int i = f1976b041B041B041B;
            if ((i * (f1977b041B041B041B + i)) % m1815b04130413041304130413() != 0) {
                f1976b041B041B041B = 75;
                f1980b041B041B = 99;
            }
            return true;
        }
        if (xxxxkk.xkkkxk.kxkkxk.f2537b04180418041804180418 >= xxxxkk.xkkkxk.xxkkxk.f2560b04160416) {
            try {
                try {
                    Object systemService = context.getSystemService((String) gdddgd.class.getMethod(wjjjjj.m1426b043704370437("'Ғv{|\u000eҗҘҙ}\u0003\u0004\u0015Ҟ", '\t', ';', (char) 3), String.class, cls, cls).invoke(null, "=;B/;", (char) 144, (char) 3));
                    if (systemService != null && (systemService instanceof PowerManager)) {
                        return ((PowerManager) systemService).isInteractive();
                    }
                    return true;
                } catch (InvocationTargetException e) {
                    throw e.getCause();
                }
            } catch (SecurityException e2) {
                String str = f1979b041B041B;
                try {
                    String str2 = (String) gdddgd.class.getMethod(wjjjjj.m1425b043704370437("d͐032A͉͋͊),+:̈́", (char) 252, (char) 2), String.class, cls, cls).invoke(null, "\u00152#/[-\u001f\u001f-*\u001bT\u001b%\u0013\u001f$\u0018\u001c\u0014K\u001b\u000f\u001b\u0015\u0010\u0019\u0018\r\u0012\u0010@\u001b\u001c", (char) 191, (char) 2);
                    int i2 = f1976b041B041B041B;
                    if (((f1977b041B041B041B + i2) * i2) % f1978b041B041B041B != f1980b041B041B) {
                        f1976b041B041B041B = 74;
                        f1980b041B041B = 5;
                    }
                    kkmkkk.mkmkkk.d(str, str2, e2.toString());
                    xkxkkx.m2062b0428(e2);
                } catch (InvocationTargetException e3) {
                    throw e3.getCause();
                } catch (Exception e4) {
                    throw e4;
                }
            } catch (Exception e5) {
                kkmkkk.i(f1979b041B041B, e5.toString());
            }
        }
        return true;
    }
}
