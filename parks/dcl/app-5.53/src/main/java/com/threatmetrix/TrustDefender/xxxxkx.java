package com.threatmetrix.TrustDefender;

import com.threatmetrix.TrustDefender.internal.gdddgd;
import com.threatmetrix.TrustDefender.internal.wjjjjj;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.InvocationTargetException;
import java.util.Map;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public class xxxxkx extends xkkkxx {

    /* JADX INFO: renamed from: b042FЯ042F042F042F042F, reason: contains not printable characters */
    public static int f2613b042F042F042F042F042F = 98;

    /* JADX INFO: renamed from: b044Cььььь, reason: contains not printable characters */
    public static int f2614b044C = 2;

    /* JADX INFO: renamed from: bЯ042F042F042F042F042F, reason: contains not printable characters */
    public static int f2615b042F042F042F042F042F = 1;

    /* JADX INFO: renamed from: bЯЯ042F042F042F042F, reason: contains not printable characters */
    private static final String f2616b042F042F042F042F;

    /* JADX INFO: renamed from: b042F042FЯ042F042F042F, reason: contains not printable characters */
    private final kkxxkk f2617b042F042F042F042F042F;
    public mmkmmm m_config;

    static {
        int i = f2613b042F042F042F042F042F;
        int i2 = i * (f2615b042F042F042F042F042F + i);
        int i3 = f2614b044C;
        if (i2 % i3 != 0) {
            f2613b042F042F042F042F042F = 50;
            f2615b042F042F042F042F042F = 98;
        }
        int i4 = f2613b042F042F042F042F042F;
        if (((f2615b042F042F042F042F042F + i4) * i4) % i3 != m2239b0428042804280428()) {
            f2613b042F042F042F042F042F = m2237b04280428042804280428();
            f2615b042F042F042F042F042F = m2237b04280428042804280428();
        }
        f2616b042F042F042F042F = kkmkkk.m1514b041D041D041D(xxxxkx.class);
    }

    public xxxxkx(ddgggg ddggggVar, String str, kkkkxx kkkkxxVar, Map<String, String> map, kkxxkk kkxxkkVar) {
        super(ddggggVar, xkkkxx.kxkkxx.POST, str, kkkkxxVar, map, kkxxkkVar);
        this.m_config = null;
        this.f2617b042F042F042F042F042F = kkxxkkVar;
    }

    /* JADX INFO: renamed from: b0428Ш0428042804280428, reason: contains not printable characters */
    public static int m2237b04280428042804280428() {
        return 1;
    }

    /* JADX INFO: renamed from: bШ04280428042804280428, reason: contains not printable characters */
    public static int m2238b04280428042804280428() {
        return 1;
    }

    /* JADX INFO: renamed from: bШШ0428042804280428, reason: contains not printable characters */
    public static int m2239b0428042804280428() {
        return 0;
    }

    @Override // com.threatmetrix.TrustDefender.xkkkxx
    public THMStatusCode getStatusCode() throws Exception {
        String string;
        String str = f2616b042F042F042F042F;
        StringBuilder sb = new StringBuilder();
        String strM1426b043704370437 = wjjjjj.m1426b043704370437("iѓ587Fюэь.10?ч", (char) 161, (char) 168, (char) 1);
        Class cls = Character.TYPE;
        try {
            try {
                sb.append((String) gdddgd.class.getMethod(strM1426b043704370437, String.class, cls, cls).invoke(null, "z&$\u001bS\u0016!\u001f\u001e\u0014\u0011!\u0015\u001a\u0018H\u001b\u001b\u0007\u0019\u0019\u0016A\n\u0013>", 'H', (char) 2));
                sb.append(this.f2319b044C044C.m1244b044B044B044B());
                try {
                    sb.append((String) gdddgd.class.getMethod(wjjjjj.m1426b043704370437("ZӃ&)(7ҾҽҼ\u001f\"!0ҷ", (char) 25, (char) 144, (char) 1), String.class, cls, cls).invoke(null, "\rYJMXVMOL\u0004LU\u0001", (char) 146, (char) 2));
                    if (this.m_config != null) {
                        StringBuilder sb2 = new StringBuilder();
                        try {
                            sb2.append((String) gdddgd.class.getMethod(wjjjjj.m1426b043704370437("YӄӅ*/0AӊӋ056GӐ", '{', (char) 5, (char) 0), String.class, cls, cls, cls).invoke(null, "\u0017ml[]hb=\u001f", '{', (char) 5, (char) 0));
                            sb2.append(this.m_config.m2010b042F042F042F042F());
                            string = sb2.toString();
                        } catch (InvocationTargetException e) {
                            throw e.getCause();
                        }
                    } else {
                        try {
                            string = (String) gdddgd.class.getMethod(wjjjjj.m1426b043704370437("$ҍҌnqp\u007f҇҆hkjyҁ", '?', (char) 128, (char) 1), String.class, cls, cls, cls).invoke(null, "u{qp", (char) 161, (char) 168, (char) 1);
                        } catch (InvocationTargetException e2) {
                            throw e2.getCause();
                        }
                    }
                    sb.append(string);
                    kkmkkk.i(str, sb.toString());
                    THMStatusCode tHMStatusCodeM1244b044B044B044B = this.f2319b044C044C.m1244b044B044B044B();
                    THMStatusCode tHMStatusCode = THMStatusCode.THM_OK;
                    if (tHMStatusCodeM1244b044B044B044B != tHMStatusCode) {
                        return super.getStatusCode();
                    }
                    mmkmmm mmkmmmVar = this.m_config;
                    return (mmkmmmVar == null || !mmkmmmVar.m2010b042F042F042F042F()) ? THMStatusCode.THM_ConfigurationError : tHMStatusCode;
                } catch (InvocationTargetException e3) {
                    throw e3.getCause();
                }
            } catch (InvocationTargetException e4) {
                throw e4.getCause();
            }
        } catch (Exception e5) {
            throw e5;
        }
    }

    @Override // com.threatmetrix.TrustDefender.xkkkxx, java.lang.Runnable
    public void run() throws Throwable {
        this.m_config = null;
        String str = f2616b042F042F042F042F;
        StringBuilder sb = new StringBuilder();
        String strM1425b043704370437 = wjjjjj.m1425b043704370437("\u000eӸӹ^cduӾӿdij{Ԅ", (char) 170, (char) 0);
        Class cls = Character.TYPE;
        try {
            sb.append((String) gdddgd.class.getMethod(strM1425b043704370437, String.class, cls, cls, cls).invoke(null, "XZHZ]SYS\r`Tdc[XjVb1\u0018", '}', (char) 229, (char) 3));
            sb.append(this.f2318b044C044C044C);
            try {
                sb.append((String) gdddgd.class.getMethod(wjjjjj.m1425b043704370437("vɤBEDSɟɞɝ;>=Lɘ", (char) 244, (char) 5), String.class, cls, cls).invoke(null, "i", (char) 169, (char) 0));
                sb.append(this.f2322b044C.m1437b042D042D042D());
                kkmkkk.i(str, sb.toString());
                super.run();
                int iM2051b042D042D042D = m2051b042D042D042D();
                int i = f2613b042F042F042F042F042F;
                if (((f2615b042F042F042F042F042F + i) * i) % f2614b044C != m2239b0428042804280428()) {
                    f2613b042F042F042F042F042F = 44;
                    f2615b042F042F042F042F042F = 9;
                }
                if (iM2051b042D042D042D != 200) {
                    StringBuilder sb2 = new StringBuilder();
                    try {
                        sb2.append((String) gdddgd.class.getMethod(wjjjjj.m1425b043704370437("\u001aЄehgvϿϾϽ^a`oϸ", 'H', (char) 2), String.class, cls, cls).invoke(null, "w%%\u001eX|**+#\"4*11c+'04..jC6B7o6DECGu:G=?z", (char) 229, (char) 4));
                        sb2.append(m2051b042D042D042D());
                        kkmkkk.e(str, sb2.toString());
                        return;
                    } catch (InvocationTargetException e) {
                        throw e.getCause();
                    }
                }
                this.m_config = new mmkmmm();
                try {
                    try {
                        InputStream inputStreamMo1233b041D = this.f2319b044C044C.mo1233b041D();
                        try {
                            try {
                                this.m_config.m2011b042F042F042F042F(inputStreamMo1233b041D, this.f2322b044C.get((String) gdddgd.class.getMethod(wjjjjj.m1425b043704370437("Oκ\u001b\u001e\u001d,εδγ\u0014\u0017\u0016%ή", (char) 146, (char) 2), String.class, cls, cls).invoke(null, "\u001b\u001f\u0015\u000e\u0019\u0015", (char) 170, (char) 0)), this.f2322b044C.get((String) gdddgd.class.getMethod(wjjjjj.m1425b043704370437("kї;@ARќѝўBGHYѣ", (char) 3, (char) 4), String.class, cls, cls).invoke(null, "\bx\u0006\u0005y~|luo", (char) 244, (char) 5)));
                                this.f2319b044C044C.mo1239b0413041304130413();
                            } catch (InvocationTargetException e2) {
                                throw e2.getCause();
                            }
                        } catch (InvocationTargetException e3) {
                            throw e3.getCause();
                        }
                    } catch (IOException e4) {
                        if (this.f2617b042F042F042F042F042F.isCancelled()) {
                            try {
                                kkmkkk.i(f2616b042F042F042F042F, (String) gdddgd.class.getMethod(wjjjjj.m1425b043704370437("\u0017۽fkl}܂܃܄mrs\u0005܉", (char) 229, (char) 4), String.class, cls, cls).invoke(null, "MR\"Frqmo(\u001bjkgYWW`l\u0012UeT\u000ea[\u000bMJVJKQ", (char) 168, (char) 3));
                            } catch (InvocationTargetException e5) {
                                throw e5.getCause();
                            }
                        } else {
                            try {
                                kkmkkk.e(f2616b042F042F042F042F, (String) gdddgd.class.getMethod(wjjjjj.m1425b043704370437("fɔ254CɏɎɍ+.-<Ɉ", (char) 168, (char) 3), String.class, cls, cls).invoke(null, "RY+Q\u007f\u0001~\u0003", (char) 3, (char) 4), e4);
                                int i2 = f2613b042F042F042F042F042F;
                                if ((i2 * (m2238b04280428042804280428() + i2)) % f2614b044C != 0) {
                                    f2613b042F042F042F042F042F = m2237b04280428042804280428();
                                    f2615b042F042F042F042F042F = m2237b04280428042804280428();
                                }
                            } catch (InvocationTargetException e6) {
                                throw e6.getCause();
                            }
                        }
                    }
                } catch (Throwable th) {
                    this.f2319b044C044C.mo1239b0413041304130413();
                    throw th;
                }
            } catch (InvocationTargetException e7) {
                throw e7.getCause();
            }
        } catch (InvocationTargetException e8) {
            throw e8.getCause();
        }
    }
}
