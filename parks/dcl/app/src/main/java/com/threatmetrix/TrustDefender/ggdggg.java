package com.threatmetrix.TrustDefender;

import android.annotation.SuppressLint;
import android.content.ContentResolver;
import android.content.Context;
import android.content.SharedPreferences;
import android.telephony.TelephonyManager;
import com.threatmetrix.TrustDefender.internal.gdddgd;
import com.threatmetrix.TrustDefender.internal.wjjjjj;
import com.threatmetrix.TrustDefender.xxxxkk.kkxxxk;
import java.lang.reflect.InvocationTargetException;
import java.util.Locale;
import java.util.UUID;
import kotlin.text.Typography;

/* JADX INFO: loaded from: classes6.dex */
public class ggdggg {

    /* JADX INFO: renamed from: b0412041204120412ВВ, reason: contains not printable characters */
    public static int f1364b0412041204120412 = 0;

    /* JADX INFO: renamed from: b04120412В0412ВВ, reason: contains not printable characters */
    private static final String f1365b041204120412;

    /* JADX INFO: renamed from: b0412В04120412ВВ, reason: contains not printable characters */
    private static String f1366b041204120412 = null;

    /* JADX INFO: renamed from: b0412ВВВ0412В, reason: contains not printable characters */
    public static int f1367b04120412 = 2;

    /* JADX INFO: renamed from: bВ041204120412ВВ, reason: contains not printable characters */
    public static int f1368b041204120412 = 31;

    /* JADX INFO: renamed from: bВВ04120412ВВ, reason: contains not printable characters */
    private static final String f1369b04120412;

    /* JADX INFO: renamed from: bВВВВ0412В, reason: contains not printable characters */
    public static int f1370b0412 = 1;

    static {
        int i = f1368b041204120412;
        if (((f1370b0412 + i) * i) % f1367b04120412 != f1364b0412041204120412) {
            f1368b041204120412 = m6192b044B044B044B();
            f1364b0412041204120412 = 12;
        }
        while (true) {
            try {
                int[] iArr = new int[-1];
            } catch (Exception unused) {
                f1368b041204120412 = 6;
                String str = f1369b04120412;
                String strM6266b043704370437 = wjjjjj.m6266b043704370437("3ԝ\u0003\b\t\u001aԢԣԤ\n\u000f\u0010!ԩ", (char) 207, (char) 0);
                Class cls = Character.TYPE;
                try {
                    f1369b04120412 = (String) gdddgd.class.getMethod(strM6266b043704370437, String.class, cls, cls).invoke(null, str, 'n', (char) 4);
                    f1365b041204120412 = kkmkkk.m6355b041D041D041D(ggdggg.class);
                    f1366b041204120412 = null;
                    return;
                } catch (InvocationTargetException e) {
                    throw e.getCause();
                } catch (Exception e2) {
                    throw e2;
                }
            }
        }
    }

    /* JADX INFO: renamed from: b044B044B044B044B044Bыы, reason: contains not printable characters */
    public static String m6186b044B044B044B044B044B(kkxkxx.kkkxxx kkkxxxVar, String str, String str2) throws Exception {
        int iM6195b044B044B044B = f1368b041204120412 + m6195b044B044B044B();
        int i = f1368b041204120412;
        int i2 = f1367b04120412;
        if ((iM6195b044B044B044B * i) % i2 != f1364b0412041204120412) {
            if ((i * (f1370b0412 + i)) % i2 != 0) {
                f1368b041204120412 = 32;
                f1364b0412041204120412 = m6192b044B044B044B();
            }
            f1368b041204120412 = 54;
            f1364b0412041204120412 = m6192b044B044B044B();
        }
        try {
            return xxxxkk.xxxxxk.m7068b041E041E041E041E(kkkxxxVar, str, str2, null);
        } catch (ClassCastException e) {
            String str3 = f1365b041204120412;
            String strM6267b043704370437 = wjjjjj.m6267b043704370437("2О\u0002\u0007\b\u0019УФХ\t\u000e\u000f Ъ", (char) 130, (char) 178, (char) 0);
            Class cls = Character.TYPE;
            try {
                kkmkkk.i(str3, (String) gdddgd.class.getMethod(strM6267b043704370437, String.class, cls, cls).invoke(null, "\u0017AHB9uGJ>@@NBLBE\u0001QI\u0004IOMNN\\PZa\u000eciaW", (char) 207, (char) 0), e);
                return null;
            } catch (InvocationTargetException e2) {
                throw e2.getCause();
            } catch (Exception e3) {
                throw e3;
            }
        } catch (Exception e4) {
            throw e4;
        }
    }

    /* JADX INFO: renamed from: b044B044B044Bы044Bыы, reason: contains not printable characters */
    public static int m6187b044B044B044B044B() {
        return 2;
    }

    /* JADX INFO: renamed from: b044B044Bы044B044Bыы, reason: contains not printable characters */
    public static String m6188b044B044B044B044B(String str) {
        int i = f1368b041204120412;
        if ((i * (f1370b0412 + i)) % f1367b04120412 != 0) {
            f1368b041204120412 = m6192b044B044B044B();
            f1364b0412041204120412 = 80;
        }
        if (str == null || str.length() == 0) {
            return null;
        }
        if (str.length() == 32) {
            return str;
        }
        if (str.length() >= 32) {
            return mkmmkm.m6782b042F(str);
        }
        int i2 = f1368b041204120412;
        if (((f1370b0412 + i2) * i2) % f1367b04120412 != f1364b0412041204120412) {
            f1368b041204120412 = 87;
            f1364b0412041204120412 = 46;
        }
        String strM6782b042F = mkmmkm.m6782b042F(str);
        if (strM6782b042F == null) {
            return null;
        }
        int length = 32 - str.length();
        if (length > strM6782b042F.length()) {
            length = strM6782b042F.length();
        }
        return str + strM6782b042F.substring(0, length);
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 3 */
    /* JADX INFO: renamed from: b044B044Bыыы044Bы, reason: contains not printable characters */
    public static String m6189b044B044B044B(kkxkxx.kkkxxx kkkxxxVar) throws InterruptedException {
        String lowerCase;
        boolean zM7072b041E041E041E041E = xxxxkk.xxxxxk.m7072b041E041E041E041E();
        Class cls = Character.TYPE;
        try {
            if (!zM7072b041E041E041E041E) {
                try {
                    kkmkkk.mkmkkk.d(f1365b041204120412, (String) gdddgd.class.getMethod(wjjjjj.m6266b043704370437("\tʹTWVeͯͮͭMPO^ͨ", 'H', (char) 3), String.class, cls, cls).invoke(null, "!71C77$G;==K?I?BQ~WBUQ\u000bY\u0006MW^XO\u0018\rUT^VdTh^d^\u0018@OD@", (char) 204, (char) 0));
                    try {
                        try {
                            return ((UUID) UUID.class.getMethod(wjjjjj.m6266b043704370437("\u0004q}r|y`_RL", 'n', (char) 2), null).invoke(null, null)).toString().replace((String) gdddgd.class.getMethod(wjjjjj.m6266b043704370437("Eȳ\u0011\u0014\u0013\"ȮȭȬ\n\r\f\u001bȧ", (char) 179, (char) 3), String.class, cls, cls).invoke(null, ".", (char) 255, (char) 0), "").toLowerCase(Locale.US);
                        } catch (InvocationTargetException e) {
                            throw e.getCause();
                        }
                    } catch (InvocationTargetException e2) {
                        throw e2.getCause();
                    }
                } catch (InvocationTargetException e3) {
                    throw e3.getCause();
                }
            }
            try {
                try {
                    SharedPreferences sharedPreferences = (SharedPreferences) Context.class.getMethod(wjjjjj.m6266b043704370437("=:H&:2B42\u001d>00.:,4()6", '*', (char) 2), String.class, Integer.TYPE).invoke(kkkxxxVar.f1802b041B041B041B, (String) gdddgd.class.getMethod(wjjjjj.m6266b043704370437("(Вsvu\u0005ЍЌЋlon}І", (char) 29, (char) 5), String.class, cls, cls).invoke(null, "z\u000e\u0017\t\u0004\u0016m\u0005\u0013\u0010\u0006\u0014g\tz\u0001\u0003zgW]", 'H', (char) 3), 0);
                    int i = f1368b041204120412;
                    if (((f1370b0412 + i) * i) % f1367b04120412 != f1364b0412041204120412) {
                        f1368b041204120412 = m6192b044B044B044B();
                        f1364b0412041204120412 = m6192b044B044B044B();
                    }
                    try {
                        try {
                            lowerCase = xxxxkk.xxxxxk.m7076b041E041E041E(sharedPreferences, (String) gdddgd.class.getMethod(wjjjjj.m6267b043704370437("\nѳѲTWVeѭѬNQP_ѧ", (char) 164, (char) 203, (char) 1), String.class, cls, cls, cls).invoke(null, "\u001d09+&8\u0010'52(6\n+\u001d#%\u001d\ny\u007f", 'q', 'E', (char) 2), null);
                            try {
                                if (Thread.interrupted()) {
                                    throw new InterruptedException();
                                }
                            } catch (ClassCastException unused) {
                                try {
                                    kkmkkk.mkmkkk.d(f1365b041204120412, (String) gdddgd.class.getMethod(wjjjjj.m6266b043704370437("cՍ389JՒՓՔ:?@Qՙ", (char) 255, (char) 0), String.class, cls, cls).invoke(null, "\u0019?5BAE7KA;F@{QWOE\u0001HRV\u0005-<1-", (char) 238, (char) 4));
                                } catch (InvocationTargetException e4) {
                                    throw e4.getCause();
                                }
                            }
                        } catch (InvocationTargetException e5) {
                            throw e5.getCause();
                        }
                    } catch (ClassCastException unused2) {
                        lowerCase = null;
                    }
                    if (lowerCase == null) {
                        try {
                            kkmkkk.mkmkkk.d(f1365b041204120412, (String) gdddgd.class.getMethod(wjjjjj.m6267b043704370437("+Ζvyx\bΑΐΏorq\u0001Ί", 'q', 'E', (char) 2), String.class, cls, cls).invoke(null, "\u0005/60'c35;0282k6<nC93E99uGJ>@N\b|EDNFTDXNTN\b0?40", Character.valueOf(Typography.half), (char) 0));
                            try {
                                try {
                                    try {
                                        lowerCase = ((UUID) UUID.class.getMethod(wjjjjj.m6266b043704370437("B2@7CB+,!\u001d", (char) 238, (char) 4), null).invoke(null, null)).toString().replace((String) gdddgd.class.getMethod(wjjjjj.m6266b043704370437("Vρ\"%$3μλκ\u001b\u001e\u001d,ε", (char) 139, (char) 2), String.class, cls, cls).invoke(null, "!", (char) 139, (char) 2), "").toLowerCase(Locale.US);
                                        SharedPreferences.Editor editorM7065b041E041E041E041E = xxxxkk.xxxxxk.m7065b041E041E041E041E(sharedPreferences);
                                        if (editorM7065b041E041E041E041E != null) {
                                            try {
                                                String str = (String) gdddgd.class.getMethod(wjjjjj.m6266b043704370437("!ԋԌqvw\tԑԒw|}\u000fԗ", Typography.half, (char) 0), String.class, cls, cls, cls).invoke(null, "Ren`[mE\\jg]k?`RXZR?/5", (char) 173, (char) 210, (char) 2);
                                                int i2 = f1368b041204120412;
                                                if (((f1370b0412 + i2) * i2) % f1367b04120412 != f1364b0412041204120412) {
                                                    f1368b041204120412 = 37;
                                                    f1364b0412041204120412 = 61;
                                                }
                                                xxxxkk.xxxxxk.m7066b041E041E041E041E041E(str, lowerCase, editorM7065b041E041E041E041E);
                                                editorM7065b041E041E041E041E.apply();
                                            } catch (InvocationTargetException e6) {
                                                throw e6.getCause();
                                            }
                                        }
                                    } catch (Exception e7) {
                                        throw e7;
                                    }
                                } catch (InvocationTargetException e8) {
                                    throw e8.getCause();
                                }
                            } catch (InvocationTargetException e9) {
                                throw e9.getCause();
                            }
                        } catch (InvocationTargetException e10) {
                            throw e10.getCause();
                        }
                    }
                    return lowerCase;
                } catch (InvocationTargetException e11) {
                    throw e11.getCause();
                }
            } catch (InvocationTargetException e12) {
                throw e12.getCause();
            }
        } catch (Exception e13) {
            throw e13;
        }
    }

    /* JADX INFO: renamed from: b044Bы044B044B044Bыы, reason: contains not printable characters */
    public static String m6190b044B044B044B044B(String str, String str2, String str3, boolean z, kkxkxx.kkkxxx kkkxxxVar) throws InterruptedException {
        int i = f1368b041204120412;
        if (((f1370b0412 + i) * i) % f1367b04120412 != f1364b0412041204120412) {
            f1368b041204120412 = m6192b044B044B044B();
            f1364b0412041204120412 = m6192b044B044B044B();
        }
        String strM6201b044B044B = m6201b044B044B(str, str2, str3, kkkxxxVar);
        int i2 = f1368b041204120412;
        if (((f1370b0412 + i2) * i2) % f1367b04120412 != f1364b0412041204120412) {
            f1368b041204120412 = m6192b044B044B044B();
            f1364b0412041204120412 = m6192b044B044B044B();
        }
        if (z) {
            strM6201b044B044B = mkmmkm.m6782b042F(strM6201b044B044B);
        }
        return mkmmkm.m6782b042F(strM6201b044B044B);
    }

    /* JADX INFO: renamed from: b044Bы044Bыы044Bы, reason: contains not printable characters */
    private static boolean m6191b044B044B044B(String str) throws Exception {
        boolean zM6766b042F042F042F = mkmmkm.m6766b042F042F042F(str);
        int i = f1368b041204120412;
        if (((f1370b0412 + i) * i) % f1367b04120412 != f1364b0412041204120412) {
            f1368b041204120412 = 29;
            f1364b0412041204120412 = m6192b044B044B044B();
        }
        if (!zM6766b042F042F042F) {
            return false;
        }
        String strM6266b043704370437 = wjjjjj.m6266b043704370437("Tɂ #\"1ȽȼȻ\u0019\u001c\u001b*ȶ", Typography.registered, (char) 3);
        Class cls = Character.TYPE;
        try {
            if (str.equalsIgnoreCase((String) gdddgd.class.getMethod(strM6266b043704370437, String.class, cls, cls).invoke(null, "g_[]]dZ", Character.valueOf(Typography.registered), (char) 3))) {
                return true;
            }
            try {
                return str.equals((String) gdddgd.class.getMethod(wjjjjj.m6267b043704370437(";Ҧ\u000b\u0010\u0011\"ҫҬҭ\u0012\u0017\u0018)Ҳ", 'H', (char) 16, (char) 3), String.class, cls, cls).invoke(null, "\u000b\r\u000f\u0011\u0013\u0015\u0017\u0019\u001b\u0013%')+-/", 'H', (char) 4));
            } catch (InvocationTargetException e) {
                throw e.getCause();
            } catch (Exception e2) {
                throw e2;
            }
        } catch (InvocationTargetException e3) {
            throw e3.getCause();
        } catch (Exception e4) {
            throw e4;
        }
    }

    /* JADX INFO: renamed from: b044Bыы044B044Bыы, reason: contains not printable characters */
    public static int m6192b044B044B044B() {
        return 66;
    }

    /* JADX INFO: renamed from: b044Bыыыы044Bы, reason: contains not printable characters */
    public static String m6193b044B044B(String str, boolean z) throws Throwable {
        if (z) {
            str = mkmmkm.m6782b042F(str);
        }
        String str2 = f1365b041204120412;
        StringBuilder sb = new StringBuilder();
        String strM6266b043704370437 = wjjjjj.m6266b043704370437("<Ԧ\f\u0011\u0012#ԫԬԭ\u0013\u0018\u0019*Բ", 'H', (char) 4);
        Class cls = Character.TYPE;
        try {
            sb.append((String) gdddgd.class.getMethod(strM6266b043704370437, String.class, cls, cls).invoke(null, "A>37/f-*2(4\"4$\"\\\u0005~Y\u001f')U\u0001\u0007uk", 'f', (char) 3));
            sb.append(str);
            int i = f1368b041204120412;
            if (((f1370b0412 + i) * i) % f1367b04120412 != f1364b0412041204120412) {
                f1368b041204120412 = 76;
                f1364b0412041204120412 = m6192b044B044B044B();
            }
            kkmkkk.mkmkkk.d(str2, sb.toString());
            return m6188b044B044B044B044B(str);
        } catch (InvocationTargetException e) {
            throw e.getCause();
        }
    }

    /* JADX WARN: Code duplicated, block: B:42:0x0105 A[Catch: Exception -> 0x00ac, SecurityException -> 0x00af, TRY_LEAVE, TryCatch #0 {Exception -> 0x00ac, blocks: (B:9:0x0066, B:11:0x008d, B:13:0x0093, B:15:0x0099, B:18:0x009f, B:20:0x00a5, B:30:0x00e3, B:32:0x00e9, B:40:0x00ff, B:42:0x0105, B:44:0x0124, B:46:0x012a, B:48:0x012f, B:49:0x0133, B:50:0x0134, B:52:0x0157, B:54:0x015d, B:57:0x016c, B:58:0x0170, B:36:0x00f1, B:37:0x00f5, B:25:0x00b2, B:61:0x0173, B:62:0x0177), top: B:84:0x0066 }] */
    @SuppressLint({"HardwareIds"})
    /* JADX INFO: renamed from: bы044B044B044B044Bыы, reason: contains not printable characters */
    public static String m6194b044B044B044B044B(kkxkxx.kkkxxx kkkxxxVar) {
        char c;
        char c2;
        char c3;
        char c4;
        char c5;
        xxxxkk.kkxxxk kkxxxkVar = new xxxxkk().new kkxxxk(kkkxxxVar.f1802b041B041B041B);
        String strM6266b043704370437 = wjjjjj.m6266b043704370437("-Ҙ|\u0002\u0003\u0014ҝҞҟ\u0004\t\n\u001bҤ", 'J', (char) 0);
        Class cls = Character.TYPE;
        try {
            String str = (String) gdddgd.class.getMethod(strM6266b043704370437, String.class, cls, cls).invoke(null, ",:1@>95\u007fC9GC@KLCJJ\u000b0$!%A3,44,G<>,@2", 'J', (char) 0);
            int i = f1368b041204120412;
            if (((f1370b0412 + i) * i) % f1367b04120412 != f1364b0412041204120412) {
                f1368b041204120412 = m6192b044B044B044B();
                f1364b0412041204120412 = m6192b044B044B044B();
            }
            if (!kkxxxkVar.m6984b041E041E(str, kkkxxxVar.f1802b041B041B041B.getPackageName())) {
                return null;
            }
            try {
                try {
                    c = 'o';
                    try {
                        try {
                            Object systemService = kkkxxxVar.f1802b041B041B041B.getSystemService((String) gdddgd.class.getMethod(wjjjjj.m6267b043704370437("qћњ<?>Mѕє698Gя", (char) 227, (char) 242, (char) 1), String.class, cls, cls, cls).invoke(null, "\u007fv|zp", (char) 227, (char) 242, (char) 1));
                            if (systemService != null && (systemService instanceof TelephonyManager)) {
                                String deviceId = xxxxkk.xkkkxk.kxkkxk.f2578b04180418041804180418 < 26 ? ((TelephonyManager) systemService).getDeviceId() : dgdggg.m6130b044B044B((TelephonyManager) systemService);
                                try {
                                    if (deviceId != null) {
                                        c4 = 5;
                                        c5 = '@';
                                        c2 = '5';
                                        c3 = 208;
                                        try {
                                            if (deviceId.contains((String) gdddgd.class.getMethod(wjjjjj.m6267b043704370437("~өNSTeӮӯӰUZ[lӵ", (char) 208, '5', (char) 0), String.class, cls, cls).invoke(null, "/.-,+*)('&%$#\"", '@', (char) 5))) {
                                            }
                                            if (deviceId.isEmpty()) {
                                                try {
                                                    kkmkkk.mkmkkk.d(f1365b041204120412, (String) gdddgd.class.getMethod(wjjjjj.m6266b043704370437("wӢӣHMN_ӨөNSTeӮ", 'J', (char) 1), String.class, cls, cls, cls).invoke(null, "b~\b\f\u0006\u0006B\u0018\u0014E\u000e\r\u001dI \u001f\u0012\u0014$\u001cP\u001b \u0019\u001e", Character.valueOf(c3), Character.valueOf(c2), (char) 0));
                                                } catch (InvocationTargetException e) {
                                                    throw e.getCause();
                                                }
                                            }
                                            String str2 = f1365b041204120412;
                                            StringBuilder sb = new StringBuilder();
                                            sb.append((String) gdddgd.class.getMethod(wjjjjj.m6266b043704370437("aό-0/>χφυ&)(7π", c5, c4), String.class, cls, cls).invoke(null, "Y^W\\.\u0015", 'o', (char) 0));
                                            sb.append(deviceId);
                                            kkmkkk.mkmkkk.d(str2, sb.toString());
                                            return deviceId;
                                        } catch (InvocationTargetException e2) {
                                            throw e2.getCause();
                                        }
                                    }
                                    c2 = '5';
                                    c3 = 208;
                                    c4 = 5;
                                    c5 = '@';
                                    sb.append((String) gdddgd.class.getMethod(wjjjjj.m6266b043704370437("aό-0/>χφυ&)(7π", c5, c4), String.class, cls, cls).invoke(null, "Y^W\\.\u0015", 'o', (char) 0));
                                    sb.append(deviceId);
                                    kkmkkk.mkmkkk.d(str2, sb.toString());
                                    return deviceId;
                                } catch (InvocationTargetException e3) {
                                    throw e3.getCause();
                                }
                                deviceId = "";
                                if (deviceId.isEmpty()) {
                                    kkmkkk.mkmkkk.d(f1365b041204120412, (String) gdddgd.class.getMethod(wjjjjj.m6266b043704370437("wӢӣHMN_ӨөNSTeӮ", 'J', (char) 1), String.class, cls, cls, cls).invoke(null, "b~\b\f\u0006\u0006B\u0018\u0014E\u000e\r\u001dI \u001f\u0012\u0014$\u001cP\u001b \u0019\u001e", Character.valueOf(c3), Character.valueOf(c2), (char) 0));
                                }
                                String str3 = f1365b041204120412;
                                StringBuilder sb2 = new StringBuilder();
                            }
                            return null;
                        } catch (InvocationTargetException e4) {
                            throw e4.getCause();
                        }
                    } catch (SecurityException e5) {
                        e = e5;
                        try {
                            kkmkkk.mkmkkk.d(f1365b041204120412, (String) gdddgd.class.getMethod(wjjjjj.m6266b043704370437("Rҽ\"'(9ӂӃӄ)./@Ӊ", c, (char) 0), String.class, cls, cls).invoke(null, "^c\\a9\u0001|\u0006\n\u0004\u0004LAw\u0017\n\u0018F\u001a\u000e\u0010 \u001f\u0012M\u0016\"\u0012 '\u001d#\u001dV(\u001e,(%01(//a>A", 'J', (char) 1), e.toString());
                            try {
                                xkxkkx.m6899b04280428((String) gdddgd.class.getMethod(wjjjjj.m6266b043704370437("\u0019҄hmn\u007f҉Ҋҋotu\u0007Ґ", (char) 27, (char) 1), String.class, cls, cls).invoke(null, "v\u0005{\u000b\t\u0004\u007fJ\u000e\u0004\u0012\u000e\u000b\u0016\u0017\u000e\u0015\u0015Uznko\f}v~~v\u0012\u0007\tv\u000b|", (char) 148, (char) 0));
                                return "";
                            } catch (InvocationTargetException e6) {
                                throw e6.getCause();
                            }
                        } catch (InvocationTargetException e7) {
                            throw e7.getCause();
                        }
                    }
                } catch (Exception e8) {
                    kkmkkk.i(f1365b041204120412, e8.toString());
                    int i2 = f1368b041204120412;
                    if ((i2 * (f1370b0412 + i2)) % f1367b04120412 != 0) {
                        f1368b041204120412 = m6192b044B044B044B();
                        f1364b0412041204120412 = m6192b044B044B044B();
                    }
                    return "";
                }
            } catch (SecurityException e9) {
                e = e9;
                c = 'o';
            }
        } catch (InvocationTargetException e10) {
            throw e10.getCause();
        }
    }

    /* JADX INFO: renamed from: bы044B044Bы044Bыы, reason: contains not printable characters */
    public static int m6195b044B044B044B() {
        return 1;
    }

    /* JADX INFO: renamed from: bы044B044Bыы044Bы, reason: contains not printable characters */
    public static void m6196b044B044B044B(kkxkxx.kkkxxx kkkxxxVar, String str, String str2, String str3) throws Exception {
        int i = f1368b041204120412;
        if ((i * (f1370b0412 + i)) % f1367b04120412 != 0) {
            f1368b041204120412 = 37;
            f1364b0412041204120412 = m6192b044B044B044B();
            int i2 = f1368b041204120412;
            if ((i2 * (f1370b0412 + i2)) % f1367b04120412 != 0) {
                f1368b041204120412 = m6192b044B044B044B();
                f1364b0412041204120412 = m6192b044B044B044B();
            }
        }
        xxxxkk.xxxxxk.m7070b041E041E041E041E041E(kkkxxxVar, str, str2, str3);
    }

    /* JADX INFO: renamed from: bы044Bы044B044Bыы, reason: contains not printable characters */
    public static int m6197b044B044B044B() {
        return 0;
    }

    /* JADX INFO: renamed from: bы044Bыыы044Bы, reason: contains not printable characters */
    public static String m6198b044B044B(kkxkxx.kkkxxx kkkxxxVar) {
        String str = xxxxkk.xkkkxk.f2558b0418041804180418;
        if (!m6191b044B044B044B(str)) {
            return str;
        }
        xxxxkk.kkxxxk kkxxxkVar = new xxxxkk().new kkxxxk(kkkxxxVar.f1802b041B041B041B);
        String strM6266b043704370437 = wjjjjj.m6266b043704370437("wӢGLM^ӧӨөNSTeӮ", (char) 148, (char) 0);
        Class cls = Character.TYPE;
        try {
            if (kkxxxkVar.m6984b041E041E((String) gdddgd.class.getMethod(strM6266b043704370437, String.class, cls, cls).invoke(null, "bpgvtok6yo}yv\u0002\u0003y\u0001\u0001AfZW[wibjjb}rtbvh", (char) 1, (char) 0), kkkxxxVar.f1802b041B041B041B.getPackageName())) {
                try {
                    String strM7028b044E044E044E = xxxxkk.xkkkxk.m7028b044E044E044E();
                    if (!m6191b044B044B044B(strM7028b044E044E044E)) {
                        return strM7028b044E044E044E;
                    }
                } catch (SecurityException e) {
                    try {
                        try {
                            kkmkkk.mkmkkk.d(f1365b041204120412, (String) gdddgd.class.getMethod(wjjjjj.m6266b043704370437("oՙ?DEV՞՟ՠFKL]ե", 'Y', (char) 4), String.class, cls, cls).invoke(null, "b\u0002t\u00031\u0005xz\u000b\n|8\u0001\r|\u000b\u0012\b\u000e\bA\u0013\t\u0017\u0013\u0010\u001b\u001c\u0013\u001a\u001aL),", 'Y', (char) 4), e.toString());
                            try {
                                xkxkkx.m6899b04280428((String) gdddgd.class.getMethod(wjjjjj.m6266b043704370437("cяѐ49:Kѕі:?@Qћ", (char) 1, (char) 0), String.class, cls, cls, cls).invoke(null, ":H?NLGC\u000eQGUQNYZQXX\u0019>2/3OA:BB:UJL:N@", 'H', (char) 16, (char) 3));
                                int i = f1368b041204120412;
                                int i2 = f1370b0412;
                                if (((i + i2) * i) % f1367b04120412 != m6197b044B044B044B()) {
                                    f1368b041204120412 = 92;
                                    f1364b0412041204120412 = m6192b044B044B044B();
                                }
                                if (((i + i2) * f1368b041204120412) % f1367b04120412 != f1364b0412041204120412) {
                                    f1368b041204120412 = 84;
                                    f1364b0412041204120412 = m6192b044B044B044B();
                                }
                            } catch (InvocationTargetException e2) {
                                throw e2.getCause();
                            }
                        } catch (Exception e3) {
                            throw e3;
                        }
                    } catch (InvocationTargetException e4) {
                        throw e4.getCause();
                    }
                } catch (Exception e5) {
                    kkmkkk.i(f1365b041204120412, e5.toString());
                }
            }
            return null;
        } catch (InvocationTargetException e6) {
            throw e6.getCause();
        } catch (Exception e7) {
            throw e7;
        }
    }

    /* JADX INFO: renamed from: bыы044B044B044Bыы, reason: contains not printable characters */
    public static String m6199b044B044B044B(String str, boolean z) throws Exception {
        if (str != null) {
            if (z) {
                str = mkmmkm.m6782b042F(str);
            }
            String str2 = f1365b041204120412;
            StringBuilder sb = new StringBuilder();
            if (((m6192b044B044B044B() + f1370b0412) * m6192b044B044B044B()) % m6187b044B044B044B044B() != f1364b0412041204120412) {
                if (((m6192b044B044B044B() + f1370b0412) * m6192b044B044B044B()) % f1367b04120412 != f1364b0412041204120412) {
                    f1368b041204120412 = m6192b044B044B044B();
                    f1364b0412041204120412 = m6192b044B044B044B();
                }
                f1368b041204120412 = m6192b044B044B044B();
                f1364b0412041204120412 = m6192b044B044B044B();
            }
            String strM6266b043704370437 = wjjjjj.m6266b043704370437(".̙̚x{z\n̔̓rut\u0004̎", 'f', (char) 3);
            Class cls = Character.TYPE;
            try {
                sb.append((String) gdddgd.class.getMethod(strM6266b043704370437, String.class, cls, cls, cls).invoke(null, "ED;A;t\u0017%\u001c+)$ <'#\u007fGQU\u000496*\"", (char) 130, (char) 178, (char) 0));
                sb.append(str);
                kkmkkk.mkmkkk.d(str2, sb.toString());
            } catch (InvocationTargetException e) {
                throw e.getCause();
            } catch (Exception e2) {
                throw e2;
            }
        }
        return m6188b044B044B044B044B(str);
    }

    /* JADX INFO: renamed from: bыы044Bыы044Bы, reason: contains not printable characters */
    public static boolean m6200b044B044B(kkxkxx.kkkxxx kkkxxxVar) {
        String str = f1366b041204120412;
        int i = f1368b041204120412;
        int i2 = f1370b0412;
        int i3 = f1367b04120412;
        if (((i + i2) * i) % i3 != f1364b0412041204120412) {
            if ((i * (i2 + i)) % i3 != 0) {
                f1368b041204120412 = m6192b044B044B044B();
                f1364b0412041204120412 = 7;
            }
            f1368b041204120412 = m6192b044B044B044B();
            f1364b0412041204120412 = m6192b044B044B044B();
        }
        if (mkmmkm.m6774b042F042F042F(str)) {
            f1366b041204120412 = m6198b044B044B(kkkxxxVar);
        }
        return m6191b044B044B044B(f1366b041204120412);
    }

    /* JADX INFO: renamed from: bыыы044B044Bыы, reason: contains not printable characters */
    private static String m6201b044B044B(String str, String str2, String str3, kkxkxx.kkkxxx kkkxxxVar) {
        if (mkmmkm.m6774b042F042F042F(f1366b041204120412)) {
            f1366b041204120412 = m6198b044B044B(kkkxxxVar);
        }
        String str4 = f1366b041204120412;
        if (str4 == null) {
            str4 = "";
        }
        int i = f1368b041204120412;
        if (((f1370b0412 + i) * i) % f1367b04120412 != m6197b044B044B044B()) {
            f1368b041204120412 = m6192b044B044B044B();
            f1364b0412041204120412 = m6192b044B044B044B();
        }
        if (mkmmkm.m6766b042F042F042F(str3)) {
            return str4 + str3;
        }
        if (!mkmmkm.m6766b042F042F042F(str)) {
            if (!mkmmkm.m6766b042F042F042F(str2)) {
                return str4;
            }
            return str4 + str2;
        }
        String str5 = str4 + str;
        int i2 = f1368b041204120412;
        if (((f1370b0412 + i2) * i2) % f1367b04120412 != f1364b0412041204120412) {
            f1368b041204120412 = 52;
            f1364b0412041204120412 = 77;
        }
        return str5;
    }

    /* JADX INFO: renamed from: bыыыыы044Bы, reason: contains not printable characters */
    public static String m6202b044B(kkxkxx.kkkxxx kkkxxxVar) {
        ContentResolver contentResolver = kkkxxxVar.f1802b041B041B041B.getContentResolver();
        String strM6267b043704370437 = wjjjjj.m6267b043704370437("gՑ7<=NՖ\u0557\u0558>CDU՝", (char) 143, 't', (char) 3);
        Class cls = Character.TYPE;
        try {
            try {
                String str = (String) gdddgd.class.getMethod(strM6267b043704370437, String.class, cls, cls).invoke(null, ">J?LHA;5>8", (char) 208, (char) 5);
                if (((f1368b041204120412 + m6195b044B044B044B()) * f1368b041204120412) % f1367b04120412 != f1364b0412041204120412) {
                    f1368b041204120412 = 69;
                    f1364b0412041204120412 = m6192b044B044B044B();
                }
                String strM7019b041E041E041E041E = xxxxkk.kxxxxk.m7019b041E041E041E041E(contentResolver, str);
                if (strM7019b041E041E041E041E != null) {
                    try {
                        String str2 = (String) gdddgd.class.getMethod(wjjjjj.m6266b043704370437("?ʬʫ\n\r\f\u001bʦʥ\u0004\u0007\u0006\u0015ʠ", (char) 208, (char) 5), String.class, cls, cls, cls).invoke(null, ">=><m?ApCFAuFFLw", (char) 143, 't', (char) 3);
                        int i = f1368b041204120412;
                        if (((f1370b0412 + i) * i) % f1367b04120412 != f1364b0412041204120412) {
                            f1368b041204120412 = m6192b044B044B044B();
                            f1364b0412041204120412 = m6192b044B044B044B();
                        }
                        if (!strM7019b041E041E041E041E.equals(str2) && strM7019b041E041E041E041E.length() >= 15) {
                            return strM7019b041E041E041E041E;
                        }
                    } catch (InvocationTargetException e) {
                        throw e.getCause();
                    }
                }
                try {
                    kkmkkk.mkmkkk.d(f1365b041204120412, (String) gdddgd.class.getMethod(wjjjjj.m6267b043704370437("`ˍ,/.=ˈˇˆ%('6ˁ", (char) 173, (char) 210, (char) 2), String.class, cls, cls).invoke(null, "w\u0006|\f\n\u0005\u0001\u001d\b\u0004`%229'06<i9;A68>8qHG:<LD", (char) 27, (char) 1));
                    return null;
                } catch (InvocationTargetException e2) {
                    throw e2.getCause();
                } catch (Exception e3) {
                    throw e3;
                }
            } catch (Exception e4) {
                throw e4;
            }
        } catch (InvocationTargetException e5) {
            throw e5.getCause();
        }
    }
}
