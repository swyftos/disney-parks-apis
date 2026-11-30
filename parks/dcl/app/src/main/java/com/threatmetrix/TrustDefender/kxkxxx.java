package com.threatmetrix.TrustDefender;

import android.annotation.TargetApi;
import android.content.Context;
import android.os.PowerManager;
import com.threatmetrix.TrustDefender.internal.gdddgd;
import com.threatmetrix.TrustDefender.internal.wjjjjj;
import java.lang.reflect.InvocationTargetException;

/* JADX INFO: loaded from: classes6.dex */
public class kxkxxx {

    /* JADX INFO: renamed from: b041B041BЛЛ041BЛ, reason: contains not printable characters */
    public static int f2017b041B041B041B = 44;

    /* JADX INFO: renamed from: b041BЛ041BЛ041BЛ, reason: contains not printable characters */
    public static int f2018b041B041B041B = 1;

    /* JADX INFO: renamed from: bЛ041B041BЛ041BЛ, reason: contains not printable characters */
    public static int f2019b041B041B041B = 2;

    /* JADX INFO: renamed from: bЛ041BЛЛ041BЛ, reason: contains not printable characters */
    private static final String f2020b041B041B;

    /* JADX INFO: renamed from: bЛЛ041BЛ041BЛ, reason: contains not printable characters */
    public static int f2021b041B041B;

    static {
        int i = f2017b041B041B041B;
        if ((i * (f2018b041B041B041B + i)) % m6656b04130413041304130413() != 0) {
            f2017b041B041B041B = m6657b0413041304130413();
            f2021b041B041B = 32;
        }
        f2020b041B041B = kkmkkk.m6355b041D041D041D(kxkxxx.class);
    }

    /* JADX INFO: renamed from: b04130413041304130413Г, reason: contains not printable characters */
    public static int m6656b04130413041304130413() {
        return 2;
    }

    /* JADX INFO: renamed from: bГ0413041304130413Г, reason: contains not printable characters */
    public static int m6657b0413041304130413() {
        return 23;
    }

    @TargetApi(20)
    /* JADX INFO: renamed from: bГГГГГ0413, reason: contains not printable characters */
    public static boolean m6658b0413(Context context) throws Exception {
        Class cls = Character.TYPE;
        if (!xxxxkk.xkxxxk.m7040b041E041E041E()) {
            int i = f2017b041B041B041B;
            if ((i * (f2018b041B041B041B + i)) % m6656b04130413041304130413() != 0) {
                f2017b041B041B041B = 75;
                f2021b041B041B = 99;
            }
            return true;
        }
        if (xxxxkk.xkkkxk.kxkkxk.f2578b04180418041804180418 >= xxxxkk.xkkkxk.xxkkxk.f2601b04160416) {
            try {
                try {
                    Object systemService = context.getSystemService((String) gdddgd.class.getMethod(wjjjjj.m6267b043704370437("'Ғv{|\u000eҗҘҙ}\u0003\u0004\u0015Ҟ", '\t', ';', (char) 3), String.class, cls, cls).invoke(null, "=;B/;", (char) 144, (char) 3));
                    if (systemService != null && (systemService instanceof PowerManager)) {
                        return ((PowerManager) systemService).isInteractive();
                    }
                    return true;
                } catch (InvocationTargetException e) {
                    throw e.getCause();
                }
            } catch (SecurityException e2) {
                String str = f2020b041B041B;
                try {
                    String str2 = (String) gdddgd.class.getMethod(wjjjjj.m6266b043704370437("d͐032A͉͋͊),+:̈́", (char) 252, (char) 2), String.class, cls, cls).invoke(null, "\u00152#/[-\u001f\u001f-*\u001bT\u001b%\u0013\u001f$\u0018\u001c\u0014K\u001b\u000f\u001b\u0015\u0010\u0019\u0018\r\u0012\u0010@\u001b\u001c", (char) 191, (char) 2);
                    int i2 = f2017b041B041B041B;
                    if (((f2018b041B041B041B + i2) * i2) % f2019b041B041B041B != f2021b041B041B) {
                        f2017b041B041B041B = 74;
                        f2021b041B041B = 5;
                    }
                    kkmkkk.mkmkkk.d(str, str2, e2.toString());
                    xkxkkx.m6903b0428(e2);
                } catch (InvocationTargetException e3) {
                    throw e3.getCause();
                } catch (Exception e4) {
                    throw e4;
                }
            } catch (Exception e5) {
                kkmkkk.i(f2020b041B041B, e5.toString());
            }
        }
        return true;
    }
}
