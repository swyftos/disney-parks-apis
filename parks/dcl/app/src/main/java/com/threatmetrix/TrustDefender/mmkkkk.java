package com.threatmetrix.TrustDefender;

import android.location.Location;
import com.threatmetrix.TrustDefender.internal.gdddgd;
import com.threatmetrix.TrustDefender.internal.wjjjjj;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import kotlin.text.Typography;

/* JADX INFO: loaded from: classes6.dex */
public class mmkkkk extends dggdgd {

    /* JADX INFO: renamed from: b0422042204220422ТТ, reason: contains not printable characters */
    public static int f2227b0422042204220422 = 0;

    /* JADX INFO: renamed from: b0422Т04220422ТТ, reason: contains not printable characters */
    private static final Method f2228b042204220422;

    /* JADX INFO: renamed from: b0422ТТТ0422Т, reason: contains not printable characters */
    public static int f2229b04220422 = 2;

    /* JADX INFO: renamed from: bТ042204220422ТТ, reason: contains not printable characters */
    private static final String f2230b042204220422 = kkmkkk.m6355b041D041D041D(mmkkkk.class);

    /* JADX INFO: renamed from: bТ0422ТТ0422Т, reason: contains not printable characters */
    public static int f2231b04220422 = 67;

    /* JADX INFO: renamed from: bТТТТ0422Т, reason: contains not printable characters */
    public static int f2232b0422 = 1;

    static {
        String strM6266b043704370437 = wjjjjj.m6266b043704370437("Oйи\u001a\u001d\u001c+гв\u0014\u0017\u0016%Э", (char) 19, (char) 2);
        Class cls = Character.TYPE;
        try {
            String str = (String) gdddgd.class.getMethod(strM6266b043704370437, String.class, cls, cls, cls).invoke(null, "AL MKJ+NCL2US[OKM[", (char) 165, 'N', (char) 0);
            int i = f2231b04220422;
            if ((i * (f2232b0422 + i)) % f2229b04220422 != 0) {
                f2231b04220422 = m6807b041D041D041D();
                f2227b0422042204220422 = 75;
            }
            f2228b042204220422 = dggdgd.m6141b04130413041304130413(Location.class, str, new Class[0]);
        } catch (InvocationTargetException e) {
            throw e.getCause();
        }
    }

    /* JADX INFO: renamed from: b041D041DН041DНН, reason: contains not printable characters */
    public static int m6807b041D041D041D() {
        return 6;
    }

    /* JADX INFO: renamed from: bНН041D041DНН, reason: contains not printable characters */
    public static boolean m6808b041D041D(Location location) {
        if (location == null) {
            String str = f2230b042204220422;
            String strM6267b043704370437 = wjjjjj.m6267b043704370437("\u000fϹZ]\\kϴϳϲSVUdϭ", Typography.plusMinus, '^', (char) 1);
            Class cls = Character.TYPE;
            try {
                kkmkkk.wtf(str, (String) gdddgd.class.getMethod(strM6267b043704370437, String.class, cls, cls).invoke(null, "x!\u0019\u001aN\u0013  '\u0019-*", '*', (char) 0));
                return false;
            } catch (InvocationTargetException e) {
                throw e.getCause();
            } catch (Exception e2) {
                throw e2;
            }
        }
        if (xxxxkk.xkkkxk.kxkkxk.f2578b04180418041804180418 >= xxxxkk.xkkkxk.xxkkxk.f2607b0416) {
            Method method = f2228b042204220422;
            if (((m6807b041D041D041D() + f2232b0422) * m6807b041D041D041D()) % f2229b04220422 != f2227b0422042204220422) {
                f2227b0422042204220422 = m6807b041D041D041D();
            }
            Boolean bool = (Boolean) dggdgd.m6135b041304130413041304130413(location, method, new Object[0]);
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
