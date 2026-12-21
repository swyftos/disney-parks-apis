package com.threatmetrix.TrustDefender;

import android.annotation.TargetApi;
import android.app.KeyguardManager;
import android.content.Context;
import android.hardware.fingerprint.FingerprintManager;
import com.threatmetrix.TrustDefender.internal.gdddgd;
import com.threatmetrix.TrustDefender.internal.wjjjjj;
import java.lang.reflect.InvocationTargetException;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public class kkxxxx {

    /* JADX INFO: renamed from: b041B041B041B041B041BЛ, reason: contains not printable characters */
    public static int f1790b041B041B041B041B041B = 1;

    /* JADX INFO: renamed from: b041BЛ041B041B041BЛ, reason: contains not printable characters */
    public static int f1791b041B041B041B041B = 34;

    /* JADX INFO: renamed from: bЛ041B041B041B041BЛ, reason: contains not printable characters */
    public static int f1792b041B041B041B041B = 0;

    /* JADX INFO: renamed from: bЛЛ041B041B041BЛ, reason: contains not printable characters */
    private static final String f1793b041B041B041B;

    /* JADX INFO: renamed from: bЛЛЛЛЛ041B, reason: contains not printable characters */
    public static int f1794b041B = 2;

    static {
        int i = f1791b041B041B041B041B;
        if (((f1790b041B041B041B041B041B + i) * i) % f1794b041B != f1792b041B041B041B041B) {
            f1791b041B041B041B041B = m1714b041304130413();
            f1792b041B041B041B041B = m1714b041304130413();
        }
        f1793b041B041B041B = kkmkkk.m1514b041D041D041D(kkxxxx.class);
        while (true) {
            try {
                int[] iArr = new int[-1];
            } catch (Exception unused) {
                f1791b041B041B041B041B = 44;
                return;
            }
        }
    }

    /* JADX INFO: renamed from: b0413Г0413ГГ0413, reason: contains not printable characters */
    public static int m1714b041304130413() {
        return 45;
    }

    @TargetApi(23)
    /* JADX INFO: renamed from: bГ04130413ГГ0413, reason: contains not printable characters */
    public static String m1715b041304130413(Context context) throws Exception {
        char c;
        char c2;
        char c3;
        String strConcat = "";
        String strM1425b043704370437 = wjjjjj.m1425b043704370437("\u0010ϺϹZ]\\kϴϳTWVeϮ", 'R', (char) 2);
        Class cls = Character.TYPE;
        try {
            try {
                try {
                    Object systemService = context.getSystemService((String) gdddgd.class.getMethod(strM1425b043704370437, String.class, cls, cls, cls).invoke(null, "TVZRO[XYOSX", (char) 130, (char) 142, (char) 2));
                    if (systemService != null) {
                        c = 3;
                        boolean z = systemService instanceof FingerprintManager;
                        int i = f1791b041B041B041B041B;
                        c3 = 'E';
                        int i2 = ((i + f1790b041B041B041B041B041B) * i) % f1794b041B;
                        c2 = 162;
                        if (i2 != f1792b041B041B041B041B) {
                            f1791b041B041B041B041B = 96;
                            f1792b041B041B041B041B = m1714b041304130413();
                        }
                        if (z) {
                            FingerprintManager fingerprintManager = (FingerprintManager) systemService;
                            if (fingerprintManager.isHardwareDetected()) {
                                try {
                                    strConcat = "".concat((String) gdddgd.class.getMethod(wjjjjj.m1426b043704370437("P̼̻\u001b\u001e\u001d,̶̵\u0015\u0018\u0017&̰", (char) 130, (char) 142, (char) 2), String.class, cls, cls, cls).invoke(null, "+", (char) 162, 'E', (char) 3));
                                    try {
                                        if (fingerprintManager.hasEnrolledFingerprints()) {
                                            try {
                                                strConcat = strConcat.concat((String) gdddgd.class.getMethod(wjjjjj.m1426b043704370437("Tοξ\u001f\"!0ιθ\u0019\u001c\u001b*γ", ';', 'R', (char) 2), String.class, cls, cls, cls).invoke(null, "5", ';', 'R', (char) 2));
                                            } catch (InvocationTargetException e) {
                                                throw e.getCause();
                                            }
                                        }
                                    } catch (Exception e2) {
                                        throw e2;
                                    }
                                } catch (InvocationTargetException e3) {
                                    throw e3.getCause();
                                }
                            }
                        }
                    } else {
                        c = 3;
                        c2 = 162;
                        c3 = 'E';
                    }
                    try {
                        Object systemService2 = context.getSystemService((String) gdddgd.class.getMethod(wjjjjj.m1426b043704370437("KԵԶ\u001c!\"3ԻԼ\"'(9Ձ", c2, c3, c), String.class, cls, cls, cls).invoke(null, ";6K:I6H;", (char) 154, (char) 202, (char) 0));
                        if (systemService2 == null || !(systemService2 instanceof KeyguardManager) || !((KeyguardManager) systemService2).isDeviceSecure()) {
                            return strConcat;
                        }
                        int i3 = f1791b041B041B041B041B;
                        if (((f1790b041B041B041B041B041B + i3) * i3) % f1794b041B != f1792b041B041B041B041B) {
                            f1791b041B041B041B041B = 46;
                            f1792b041B041B041B041B = 9;
                        }
                        try {
                            return strConcat.concat((String) gdddgd.class.getMethod(wjjjjj.m1426b043704370437("\u001c̈̇fihŵ́`cbq˼", 'F', (char) 254, (char) 2), String.class, cls, cls, cls).invoke(null, "m", 'e', (char) 187, (char) 0));
                        } catch (InvocationTargetException e4) {
                            throw e4.getCause();
                        }
                    } catch (InvocationTargetException e5) {
                        throw e5.getCause();
                    }
                } catch (SecurityException e6) {
                    xkxkkx.m2062b0428(e6);
                    return "";
                }
            } catch (InvocationTargetException e7) {
                throw e7.getCause();
            }
        } catch (Exception e8) {
            throw e8;
        }
    }
}
