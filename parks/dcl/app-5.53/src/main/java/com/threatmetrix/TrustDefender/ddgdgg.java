package com.threatmetrix.TrustDefender;

import com.threatmetrix.TrustDefender.internal.gdddgd;
import com.threatmetrix.TrustDefender.internal.wjjjjj;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.InvocationTargetException;
import java.net.SocketTimeoutException;
import java.net.UnknownHostException;
import java.security.cert.Certificate;
import java.security.cert.CertificateEncodingException;
import java.security.cert.CertificateException;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import javax.net.ssl.SSLPeerUnverifiedException;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public abstract class ddgdgg {

    /* JADX INFO: renamed from: b04340434дддд, reason: contains not printable characters */
    public static int f1144b04340434 = 1;

    /* JADX INFO: renamed from: b0434д0434ддд, reason: contains not printable characters */
    public static int f1145b04340434 = 0;

    /* JADX INFO: renamed from: bд0434дддд, reason: contains not printable characters */
    public static int f1146b0434 = 92;

    /* JADX INFO: renamed from: bдд0434ддд, reason: contains not printable characters */
    public static int f1147b0434 = 2;

    /* JADX INFO: renamed from: b04120412В041204120412, reason: contains not printable characters */
    public kkxxkk f1148b04120412041204120412;

    /* JADX INFO: renamed from: b0434ддддд, reason: contains not printable characters */
    private List<String> f1150b0434;

    /* JADX INFO: renamed from: bВ04120412041204120412, reason: contains not printable characters */
    private List<String> f1151b04120412041204120412;

    /* JADX INFO: renamed from: bВВ0412041204120412, reason: contains not printable characters */
    public ddgggg f1153b0412041204120412;

    /* JADX INFO: renamed from: b0412В0412041204120412, reason: contains not printable characters */
    public Map<String, String> f1149b04120412041204120412 = new HashMap();

    /* JADX INFO: renamed from: bВ0412В041204120412, reason: contains not printable characters */
    public THMStatusCode f1152b0412041204120412 = THMStatusCode.THM_NotYet;

    public ddgdgg(ddgggg ddggggVar, kkxxkk kkxxkkVar, List<String> list, List<String> list2) {
        this.f1151b04120412041204120412 = null;
        this.f1150b0434 = null;
        this.f1148b04120412041204120412 = kkxxkkVar;
        this.f1153b0412041204120412 = ddggggVar;
        this.f1151b04120412041204120412 = list;
        this.f1150b0434 = list2;
    }

    /* JADX INFO: renamed from: b044B044B044Bыыы044B, reason: contains not printable characters */
    public static int m1227b044B044B044B044B() {
        return 81;
    }

    /* JADX INFO: renamed from: bы044B044Bыыы044B, reason: contains not printable characters */
    public static int m1228b044B044B044B() {
        return 2;
    }

    /* JADX INFO: renamed from: bыыы044Bыы044B, reason: contains not printable characters */
    public static int m1229b044B044B() {
        return 1;
    }

    /* JADX INFO: renamed from: b04130413Г041304130413, reason: contains not printable characters */
    public abstract long mo1230b04130413041304130413(String str);

    /* JADX INFO: renamed from: b0413Г0413041304130413, reason: contains not printable characters */
    public abstract String mo1231b04130413041304130413();

    /* JADX INFO: renamed from: b041D041DНННН, reason: contains not printable characters */
    public abstract long mo1232b041D041D(String str, kkkkxx kkkkxxVar);

    /* JADX INFO: renamed from: b041DННННН, reason: contains not printable characters */
    public abstract InputStream mo1233b041D() throws IOException;

    /* JADX INFO: renamed from: b044B044Bы044Bыы044B, reason: contains not printable characters */
    public THMStatusCode m1234b044B044B044B044B(Certificate certificate, String str) throws Throwable {
        String strM1943b042F = mkmmkm.m1943b042F(certificate.getPublicKey().getEncoded());
        StringBuilder sb = new StringBuilder();
        String strM1426b043704370437 = wjjjjj.m1426b043704370437("hӑӐ365DӋӊ-0/>Ӆ", '@', (char) 197, (char) 1);
        Class cls = Character.TYPE;
        try {
            sb.append((String) gdddgd.class.getMethod(strM1426b043704370437, String.class, cls, cls, cls).invoke(null, "Mgdj%Ilz}*[\u0002ozxs1]x\u000eO6", '%', (char) 163, (char) 0));
            int i = f1146b0434;
            if (((f1144b04340434 + i) * i) % f1147b0434 != f1145b04340434) {
                f1146b0434 = 12;
                f1145b04340434 = 8;
            }
            sb.append(strM1943b042F);
            kkmkkk.mkmkkk.d(str, sb.toString());
            if (mkmmkm.m1925b042F042F042F(strM1943b042F) && this.f1150b0434.contains(strM1943b042F.toLowerCase(Locale.US))) {
                return THMStatusCode.THM_OK;
            }
            StringBuilder sb2 = new StringBuilder();
            if (((m1227b044B044B044B044B() + m1229b044B044B()) * m1227b044B044B044B044B()) % f1147b0434 != f1145b04340434) {
                f1146b0434 = m1227b044B044B044B044B();
                f1145b04340434 = 97;
            }
            try {
                sb2.append((String) gdddgd.class.getMethod(wjjjjj.m1426b043704370437("cϐϑ49:Kϖϗ:?@QϜ", '%', (char) 163, (char) 0), String.class, cls, cls, cls).invoke(null, "Oszdnjd\u001fnr^gc\\\u0018b[n\u0014[SdX\u001b\u000eU[^^\tQZ\u0006ZWLPH\u007f", '@', (char) 197, (char) 1));
                sb2.append(strM1943b042F);
                kkmkkk.e(str, sb2.toString());
                return THMStatusCode.THM_Certificate_Mismatch;
            } catch (InvocationTargetException e) {
                throw e.getCause();
            }
        } catch (InvocationTargetException e2) {
            throw e2.getCause();
        }
    }

    /* JADX INFO: renamed from: b044Bы044B044Bыы044B, reason: contains not printable characters */
    public void m1235b044B044B044B044B(Exception exc) {
        if (exc.getCause() instanceof CertificateException) {
            this.f1152b0412041204120412 = THMStatusCode.THM_HostVerification_Error;
            return;
        }
        if (exc instanceof SSLPeerUnverifiedException) {
            this.f1152b0412041204120412 = THMStatusCode.THM_HostVerification_Error;
            return;
        }
        if (exc instanceof UnknownHostException) {
            this.f1152b0412041204120412 = THMStatusCode.THM_HostNotFound_Error;
            return;
        }
        if (exc instanceof SocketTimeoutException) {
            this.f1152b0412041204120412 = THMStatusCode.THM_NetworkTimeout_Error;
            int i = f1146b0434;
            if ((i * (f1144b04340434 + i)) % m1228b044B044B044B() != 0) {
                f1146b0434 = 41;
                f1145b04340434 = 98;
                return;
            }
            return;
        }
        THMStatusCode tHMStatusCode = this.f1152b0412041204120412;
        THMStatusCode tHMStatusCode2 = THMStatusCode.THM_NotYet;
        int iM1227b044B044B044B044B = m1227b044B044B044B044B();
        if ((iM1227b044B044B044B044B * (f1144b04340434 + iM1227b044B044B044B044B)) % f1147b0434 != 0) {
            f1146b0434 = m1227b044B044B044B044B();
            f1145b04340434 = 15;
        }
        if (tHMStatusCode == tHMStatusCode2) {
            this.f1152b0412041204120412 = THMStatusCode.THM_Connection_Error;
        }
    }

    /* JADX INFO: renamed from: b044Bы044Bыыы044B, reason: contains not printable characters */
    public void m1236b044B044B044B(Map<String, String> map) {
        int i = f1146b0434;
        if (((f1144b04340434 + i) * i) % f1147b0434 != f1145b04340434) {
            f1146b0434 = m1227b044B044B044B044B();
            f1145b04340434 = 65;
        }
        this.f1149b04120412041204120412.putAll(map);
        int i2 = f1146b0434;
        if (((f1144b04340434 + i2) * i2) % f1147b0434 != f1145b04340434) {
            f1146b0434 = m1227b044B044B044B044B();
            f1145b04340434 = m1227b044B044B044B044B();
        }
    }

    /* JADX INFO: renamed from: b044Bыы044Bыы044B, reason: contains not printable characters */
    public THMStatusCode m1237b044B044B044B(Certificate certificate, String str) throws Exception {
        String strM1932b042F042F;
        Class cls = Character.TYPE;
        try {
            try {
                try {
                    strM1932b042F042F = this.f1151b04120412041204120412.get(0).length() == 40 ? mkmmkm.m1932b042F042F(certificate.getEncoded()) : mkmmkm.m1943b042F(certificate.getEncoded());
                    int i = f1146b0434;
                    if (((f1144b04340434 + i) * i) % f1147b0434 != f1145b04340434) {
                        f1146b0434 = 29;
                        f1145b04340434 = m1227b044B044B044B044B();
                    }
                } catch (Exception e) {
                    throw e;
                }
            } catch (CertificateEncodingException e2) {
                try {
                    kkmkkk.e(str, (String) gdddgd.class.getMethod(wjjjjj.m1426b043704370437("\u0012ͽͼ\\_^mͷͶVYXgͱ", (char) 5, (char) 202, (char) 2), String.class, cls, cls, cls).invoke(null, "r\u0010\u001cS J \u000e\u001a\u0010\f\u001eC\u0006\u0007\u0013\u0014\b\u0004\u0006~{\u000e}7\u0012\u0013", (char) 5, (char) 202, (char) 2), e2.toString());
                    this.f1152b0412041204120412 = THMStatusCode.THM_Certificate_Mismatch;
                    strM1932b042F042F = null;
                } catch (InvocationTargetException e3) {
                    throw e3.getCause();
                }
            }
            StringBuilder sb = new StringBuilder();
            try {
                sb.append((String) gdddgd.class.getMethod(wjjjjj.m1425b043704370437("EЯЮ\u0010\u0013\u0012!ЩШ\n\r\f\u001bУ", (char) 29, (char) 2), String.class, cls, cls, cls).invoke(null, "\u001a2-1i\f-9:~c", 'm', 'D', (char) 2));
                sb.append(strM1932b042F042F);
                kkmkkk.mkmkkk.d(str, sb.toString());
                if (mkmmkm.m1925b042F042F042F(strM1932b042F042F) && this.f1151b04120412041204120412.contains(strM1932b042F042F.toLowerCase(Locale.US))) {
                    return THMStatusCode.THM_OK;
                }
                StringBuilder sb2 = new StringBuilder();
                if (((f1146b0434 + m1229b044B044B()) * f1146b0434) % f1147b0434 != f1145b04340434) {
                    f1146b0434 = m1227b044B044B044B044B();
                    f1145b04340434 = m1227b044B044B044B044B();
                }
                try {
                    sb2.append((String) gdddgd.class.getMethod(wjjjjj.m1426b043704370437("0Λ{~}\rΖΕΔtwv\u0006Ώ", 'm', 'D', (char) 2), String.class, cls, cls).invoke(null, ",PWAKGA{>?KL@<>74F6{n6<??i2;f;8-1)`", (char) 29, (char) 2));
                    sb2.append(strM1932b042F042F);
                    kkmkkk.e(str, sb2.toString());
                    return THMStatusCode.THM_Certificate_Mismatch;
                } catch (InvocationTargetException e4) {
                    throw e4.getCause();
                }
            } catch (InvocationTargetException e5) {
                throw e5.getCause();
            }
        } catch (Exception e6) {
            throw e6;
        }
    }

    /* JADX INFO: renamed from: bГ04130413041304130413, reason: contains not printable characters */
    public abstract int mo1238b04130413041304130413();

    /* JADX INFO: renamed from: bГ0413Г041304130413, reason: contains not printable characters */
    public abstract void mo1239b0413041304130413();

    /* JADX INFO: renamed from: bГГ0413Г04130413, reason: contains not printable characters */
    public abstract void mo1240b041304130413();

    /* JADX INFO: renamed from: bН041DНННН, reason: contains not printable characters */
    public abstract String mo1241b041D();

    /* JADX INFO: renamed from: bНН041DННН, reason: contains not printable characters */
    public abstract void mo1242b041D();

    /* JADX INFO: renamed from: bы044Bы044Bыы044B, reason: contains not printable characters */
    public THMStatusCode m1243b044B044B044B(boolean z, List<Certificate> list, String str) throws Exception {
        List<String> list2;
        List<String> list3;
        List<String> list4 = this.f1151b04120412041204120412;
        if ((list4 == null || list4.isEmpty()) && ((list2 = this.f1150b0434) == null || list2.isEmpty())) {
            return THMStatusCode.THM_OK;
        }
        Class cls = Character.TYPE;
        try {
            if (!z) {
                try {
                    kkmkkk.e(str, (String) gdddgd.class.getMethod(wjjjjj.m1426b043704370437("eяю032Aщш*-,;у", (char) 222, (char) 225, (char) 1), String.class, cls, cls, cls).invoke(null, "Kcodrf^g`\u001a_Y`bZX", (char) 222, (char) 225, (char) 1));
                    return THMStatusCode.THM_Certificate_Mismatch;
                } catch (InvocationTargetException e) {
                    throw e.getCause();
                }
            }
            if (list == null || list.size() == 0) {
                try {
                    kkmkkk.e(str, (String) gdddgd.class.getMethod(wjjjjj.m1426b043704370437("h͖͗9>?P͜͝?DEV͢", (char) 5, (char) 253, (char) 0), String.class, cls, cls, cls).invoke(null, "Ihv0~+~r\u0003\u0002yv\tx4x{\n\r\u0003\u0001\u0005\u007f~\u0013\u0005", (char) 5, (char) 253, (char) 0));
                    THMStatusCode tHMStatusCode = THMStatusCode.THM_Certificate_Mismatch;
                    int iM1227b044B044B044B044B = m1227b044B044B044B044B();
                    if ((iM1227b044B044B044B044B * (f1144b04340434 + iM1227b044B044B044B044B)) % f1147b0434 != 0) {
                        f1146b0434 = m1227b044B044B044B044B();
                        f1145b04340434 = 33;
                    }
                    return tHMStatusCode;
                } catch (InvocationTargetException e2) {
                    throw e2.getCause();
                }
            }
            Certificate certificate = list.get(0);
            THMStatusCode tHMStatusCodeM1234b044B044B044B044B = THMStatusCode.THM_Certificate_Mismatch;
            List<String> list5 = this.f1150b0434;
            if (list5 != null && !list5.isEmpty()) {
                tHMStatusCodeM1234b044B044B044B044B = m1234b044B044B044B044B(certificate, str);
            }
            if (tHMStatusCodeM1234b044B044B044B044B == THMStatusCode.THM_OK || (list3 = this.f1151b04120412041204120412) == null || list3.isEmpty()) {
                return tHMStatusCodeM1234b044B044B044B044B;
            }
            THMStatusCode tHMStatusCodeM1237b044B044B044B = m1237b044B044B044B(certificate, str);
            if (((m1227b044B044B044B044B() + f1144b04340434) * m1227b044B044B044B044B()) % f1147b0434 != f1145b04340434) {
                f1146b0434 = m1227b044B044B044B044B();
                f1145b04340434 = 67;
            }
            return tHMStatusCodeM1237b044B044B044B;
        } catch (Exception e3) {
            throw e3;
        }
    }

    /* JADX INFO: renamed from: bыы044B044Bыы044B, reason: contains not printable characters */
    public THMStatusCode m1244b044B044B044B() {
        int i = 5;
        while (true) {
            try {
                i /= 0;
                int i2 = f1146b0434;
                if ((i2 * (f1144b04340434 + i2)) % f1147b0434 != 0) {
                    f1146b0434 = m1227b044B044B044B044B();
                    f1144b04340434 = m1227b044B044B044B044B();
                }
            } catch (Exception unused) {
                return this.f1152b0412041204120412;
            }
        }
    }
}
