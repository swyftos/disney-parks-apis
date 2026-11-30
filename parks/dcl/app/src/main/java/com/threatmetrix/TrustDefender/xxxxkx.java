package com.threatmetrix.TrustDefender;

import com.threatmetrix.TrustDefender.internal.gdddgd;
import com.threatmetrix.TrustDefender.internal.wjjjjj;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.InvocationTargetException;
import java.util.Map;
import kotlin.text.Typography;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: loaded from: classes6.dex */
public class xxxxkx extends xkkkxx {

    /* JADX INFO: renamed from: b042FЯ042F042F042F042F, reason: contains not printable characters */
    public static int f2654b042F042F042F042F042F = 98;

    /* JADX INFO: renamed from: b044Cььььь, reason: contains not printable characters */
    public static int f2655b044C = 2;

    /* JADX INFO: renamed from: bЯ042F042F042F042F042F, reason: contains not printable characters */
    public static int f2656b042F042F042F042F042F = 1;

    /* JADX INFO: renamed from: bЯЯ042F042F042F042F, reason: contains not printable characters */
    private static final String f2657b042F042F042F042F;

    /* JADX INFO: renamed from: b042F042FЯ042F042F042F, reason: contains not printable characters */
    private final kkxxkk f2658b042F042F042F042F042F;
    public mmkmmm m_config;

    static {
        int i = f2654b042F042F042F042F042F;
        int i2 = i * (f2656b042F042F042F042F042F + i);
        int i3 = f2655b044C;
        if (i2 % i3 != 0) {
            f2654b042F042F042F042F042F = 50;
            f2656b042F042F042F042F042F = 98;
        }
        int i4 = f2654b042F042F042F042F042F;
        if (((f2656b042F042F042F042F042F + i4) * i4) % i3 != m7080b0428042804280428()) {
            f2654b042F042F042F042F042F = m7078b04280428042804280428();
            f2656b042F042F042F042F042F = m7078b04280428042804280428();
        }
        f2657b042F042F042F042F = kkmkkk.m6355b041D041D041D(xxxxkx.class);
    }

    public xxxxkx(ddgggg ddggggVar, String str, kkkkxx kkkkxxVar, Map<String, String> map, kkxxkk kkxxkkVar) {
        super(ddggggVar, xkkkxx.kxkkxx.POST, str, kkkkxxVar, map, kkxxkkVar);
        this.m_config = null;
        this.f2658b042F042F042F042F042F = kkxxkkVar;
    }

    /* JADX INFO: renamed from: b0428Ш0428042804280428, reason: contains not printable characters */
    public static int m7078b04280428042804280428() {
        return 1;
    }

    /* JADX INFO: renamed from: bШ04280428042804280428, reason: contains not printable characters */
    public static int m7079b04280428042804280428() {
        return 1;
    }

    /* JADX INFO: renamed from: bШШ0428042804280428, reason: contains not printable characters */
    public static int m7080b0428042804280428() {
        return 0;
    }

    @Override // com.threatmetrix.TrustDefender.xkkkxx
    public THMStatusCode getStatusCode() throws Exception {
        String string;
        String str = f2657b042F042F042F042F;
        StringBuilder sb = new StringBuilder();
        String strM6267b043704370437 = wjjjjj.m6267b043704370437("iѓ587Fюэь.10?ч", (char) 161, (char) 168, (char) 1);
        Class cls = Character.TYPE;
        try {
            try {
                sb.append((String) gdddgd.class.getMethod(strM6267b043704370437, String.class, cls, cls).invoke(null, "z&$\u001bS\u0016!\u001f\u001e\u0014\u0011!\u0015\u001a\u0018H\u001b\u001b\u0007\u0019\u0019\u0016A\n\u0013>", 'H', (char) 2));
                sb.append(this.f2360b044C044C.m6085b044B044B044B());
                try {
                    sb.append((String) gdddgd.class.getMethod(wjjjjj.m6267b043704370437("ZӃ&)(7ҾҽҼ\u001f\"!0ҷ", (char) 25, (char) 144, (char) 1), String.class, cls, cls).invoke(null, "\rYJMXVMOL\u0004LU\u0001", (char) 146, (char) 2));
                    if (this.m_config != null) {
                        StringBuilder sb2 = new StringBuilder();
                        try {
                            sb2.append((String) gdddgd.class.getMethod(wjjjjj.m6267b043704370437("YӄӅ*/0AӊӋ056GӐ", AbstractJsonLexerKt.BEGIN_OBJ, (char) 5, (char) 0), String.class, cls, cls, cls).invoke(null, "\u0017ml[]hb=\u001f", Character.valueOf(AbstractJsonLexerKt.BEGIN_OBJ), (char) 5, (char) 0));
                            sb2.append(this.m_config.m6851b042F042F042F042F());
                            string = sb2.toString();
                        } catch (InvocationTargetException e) {
                            throw e.getCause();
                        }
                    } else {
                        try {
                            string = (String) gdddgd.class.getMethod(wjjjjj.m6267b043704370437("$ҍҌnqp\u007f҇҆hkjyҁ", '?', (char) 128, (char) 1), String.class, cls, cls, cls).invoke(null, "u{qp", (char) 161, (char) 168, (char) 1);
                        } catch (InvocationTargetException e2) {
                            throw e2.getCause();
                        }
                    }
                    sb.append(string);
                    kkmkkk.i(str, sb.toString());
                    THMStatusCode tHMStatusCodeM6085b044B044B044B = this.f2360b044C044C.m6085b044B044B044B();
                    THMStatusCode tHMStatusCode = THMStatusCode.THM_OK;
                    if (tHMStatusCodeM6085b044B044B044B != tHMStatusCode) {
                        return super.getStatusCode();
                    }
                    mmkmmm mmkmmmVar = this.m_config;
                    return (mmkmmmVar == null || !mmkmmmVar.m6851b042F042F042F042F()) ? THMStatusCode.THM_ConfigurationError : tHMStatusCode;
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
        String str = f2657b042F042F042F042F;
        StringBuilder sb = new StringBuilder();
        String strM6266b043704370437 = wjjjjj.m6266b043704370437("\u000eӸӹ^cduӾӿdij{Ԅ", (char) 170, (char) 0);
        Class cls = Character.TYPE;
        try {
            sb.append((String) gdddgd.class.getMethod(strM6266b043704370437, String.class, cls, cls, cls).invoke(null, "XZHZ]SYS\r`Tdc[XjVb1\u0018", Character.valueOf(AbstractJsonLexerKt.END_OBJ), (char) 229, (char) 3));
            sb.append(this.f2359b044C044C044C);
            try {
                sb.append((String) gdddgd.class.getMethod(wjjjjj.m6266b043704370437("vɤBEDSɟɞɝ;>=Lɘ", (char) 244, (char) 5), String.class, cls, cls).invoke(null, "i", Character.valueOf(Typography.copyright), (char) 0));
                sb.append(this.f2363b044C.m6278b042D042D042D());
                kkmkkk.i(str, sb.toString());
                super.run();
                int iM6892b042D042D042D = m6892b042D042D042D();
                int i = f2654b042F042F042F042F042F;
                if (((f2656b042F042F042F042F042F + i) * i) % f2655b044C != m7080b0428042804280428()) {
                    f2654b042F042F042F042F042F = 44;
                    f2656b042F042F042F042F042F = 9;
                }
                if (iM6892b042D042D042D != 200) {
                    StringBuilder sb2 = new StringBuilder();
                    try {
                        sb2.append((String) gdddgd.class.getMethod(wjjjjj.m6266b043704370437("\u001aЄehgvϿϾϽ^a`oϸ", 'H', (char) 2), String.class, cls, cls).invoke(null, "w%%\u001eX|**+#\"4*11c+'04..jC6B7o6DECGu:G=?z", (char) 229, (char) 4));
                        sb2.append(m6892b042D042D042D());
                        kkmkkk.e(str, sb2.toString());
                        return;
                    } catch (InvocationTargetException e) {
                        throw e.getCause();
                    }
                }
                this.m_config = new mmkmmm();
                try {
                    try {
                        InputStream inputStreamMo6074b041D = this.f2360b044C044C.mo6074b041D();
                        try {
                            try {
                                this.m_config.m6852b042F042F042F042F(inputStreamMo6074b041D, this.f2363b044C.get((String) gdddgd.class.getMethod(wjjjjj.m6266b043704370437("Oκ\u001b\u001e\u001d,εδγ\u0014\u0017\u0016%ή", (char) 146, (char) 2), String.class, cls, cls).invoke(null, "\u001b\u001f\u0015\u000e\u0019\u0015", (char) 170, (char) 0)), this.f2363b044C.get((String) gdddgd.class.getMethod(wjjjjj.m6266b043704370437("kї;@ARќѝўBGHYѣ", (char) 3, (char) 4), String.class, cls, cls).invoke(null, "\bx\u0006\u0005y~|luo", (char) 244, (char) 5)));
                                this.f2360b044C044C.mo6080b0413041304130413();
                            } catch (InvocationTargetException e2) {
                                throw e2.getCause();
                            }
                        } catch (InvocationTargetException e3) {
                            throw e3.getCause();
                        }
                    } catch (IOException e4) {
                        if (this.f2658b042F042F042F042F042F.isCancelled()) {
                            try {
                                kkmkkk.i(f2657b042F042F042F042F, (String) gdddgd.class.getMethod(wjjjjj.m6266b043704370437("\u0017۽fkl}܂܃܄mrs\u0005܉", (char) 229, (char) 4), String.class, cls, cls).invoke(null, "MR\"Frqmo(\u001bjkgYWW`l\u0012UeT\u000ea[\u000bMJVJKQ", (char) 168, (char) 3));
                            } catch (InvocationTargetException e5) {
                                throw e5.getCause();
                            }
                        } else {
                            try {
                                kkmkkk.e(f2657b042F042F042F042F, (String) gdddgd.class.getMethod(wjjjjj.m6266b043704370437("fɔ254CɏɎɍ+.-<Ɉ", (char) 168, (char) 3), String.class, cls, cls).invoke(null, "RY+Q\u007f\u0001~\u0003", (char) 3, (char) 4), e4);
                                int i2 = f2654b042F042F042F042F042F;
                                if ((i2 * (m7079b04280428042804280428() + i2)) % f2655b044C != 0) {
                                    f2654b042F042F042F042F042F = m7078b04280428042804280428();
                                    f2656b042F042F042F042F042F = m7078b04280428042804280428();
                                }
                            } catch (InvocationTargetException e6) {
                                throw e6.getCause();
                            }
                        }
                    }
                } catch (Throwable th) {
                    this.f2360b044C044C.mo6080b0413041304130413();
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
