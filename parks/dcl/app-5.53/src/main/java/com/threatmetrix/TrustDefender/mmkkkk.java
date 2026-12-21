package com.threatmetrix.TrustDefender;

import android.location.Location;
import com.threatmetrix.TrustDefender.internal.gdddgd;
import com.threatmetrix.TrustDefender.internal.wjjjjj;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public class mmkkkk extends dggdgd {

    /* JADX INFO: renamed from: b0422042204220422ТТ, reason: contains not printable characters */
    public static int f2186b0422042204220422 = 0;

    /* JADX INFO: renamed from: b0422Т04220422ТТ, reason: contains not printable characters */
    private static final Method f2187b042204220422;

    /* JADX INFO: renamed from: b0422ТТТ0422Т, reason: contains not printable characters */
    public static int f2188b04220422 = 2;

    /* JADX INFO: renamed from: bТ042204220422ТТ, reason: contains not printable characters */
    private static final String f2189b042204220422 = kkmkkk.m1514b041D041D041D(mmkkkk.class);

    /* JADX INFO: renamed from: bТ0422ТТ0422Т, reason: contains not printable characters */
    public static int f2190b04220422 = 67;

    /* JADX INFO: renamed from: bТТТТ0422Т, reason: contains not printable characters */
    public static int f2191b0422 = 1;

    static {
        String strM1425b043704370437 = wjjjjj.m1425b043704370437("Oйи\u001a\u001d\u001c+гв\u0014\u0017\u0016%Э", (char) 19, (char) 2);
        Class cls = Character.TYPE;
        try {
            String str = (String) gdddgd.class.getMethod(strM1425b043704370437, String.class, cls, cls, cls).invoke(null, "AL MKJ+NCL2US[OKM[", (char) 165, 'N', (char) 0);
            int i = f2190b04220422;
            if ((i * (f2191b0422 + i)) % f2188b04220422 != 0) {
                f2190b04220422 = m1966b041D041D041D();
                f2186b0422042204220422 = 75;
            }
            f2187b042204220422 = dggdgd.m1300b04130413041304130413(Location.class, str, new Class[0]);
        } catch (InvocationTargetException e) {
            throw e.getCause();
        }
    }

    /* JADX INFO: renamed from: b041D041DН041DНН, reason: contains not printable characters */
    public static int m1966b041D041D041D() {
        return 6;
    }

    /* JADX INFO: renamed from: bНН041D041DНН, reason: contains not printable characters */
    public static boolean m1967b041D041D(Location location) {
        if (location == null) {
            String str = f2189b042204220422;
            String strM1426b043704370437 = wjjjjj.m1426b043704370437("\u000fϹZ]\\kϴϳϲSVUdϭ", (char) 177, '^', (char) 1);
            Class cls = Character.TYPE;
            try {
                kkmkkk.wtf(str, (String) gdddgd.class.getMethod(strM1426b043704370437, String.class, cls, cls).invoke(null, "x!\u0019\u001aN\u0013  '\u0019-*", '*', (char) 0));
                return false;
            } catch (InvocationTargetException e) {
                throw e.getCause();
            } catch (Exception e2) {
                throw e2;
            }
        }
        if (xxxxkk.xkkkxk.kxkkxk.f2537b04180418041804180418 >= xxxxkk.xkkkxk.xxkkxk.f2566b0416) {
            Method method = f2187b042204220422;
            if (((m1966b041D041D041D() + f2191b0422) * m1966b041D041D041D()) % f2188b04220422 != f2186b0422042204220422) {
                f2186b0422042204220422 = m1966b041D041D041D();
            }
            Boolean bool = (Boolean) dggdgd.m1294b041304130413041304130413(location, method, new Object[0]);
            while (true) {
                try {
                    int[] iArr = new int[-1];
                } catch (Exception unused) {
                    if (bool != null) {
                        return bool.booleanValue();
                    }
                }
            }
        }
        return false;
    }
}
