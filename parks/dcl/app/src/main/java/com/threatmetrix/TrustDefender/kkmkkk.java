package com.threatmetrix.TrustDefender;

import android.util.Log;
import android.util.TimingLogger;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import com.threatmetrix.TrustDefender.internal.gdddgd;
import com.threatmetrix.TrustDefender.internal.wjjjjj;
import java.lang.reflect.InvocationTargetException;
import java.security.InvalidParameterException;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.text.Typography;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: loaded from: classes6.dex */
@Instrumented
public class kkmkkk {

    /* JADX INFO: renamed from: b042204220422Т0422Т, reason: contains not printable characters */
    public static int f1596b0422042204220422 = 1;

    /* JADX INFO: renamed from: b04220422ТТ0422Т, reason: contains not printable characters */
    private static final String f1597b042204220422;

    /* JADX INFO: renamed from: b0422Т0422Т0422Т, reason: contains not printable characters */
    private static final Pattern f1598b042204220422;

    /* JADX INFO: renamed from: b0422ТТ04220422Т, reason: contains not printable characters */
    public static int f1599b042204220422 = 2;

    /* JADX INFO: renamed from: bТ04220422Т0422Т, reason: contains not printable characters */
    private static boolean f1600b042204220422 = false;

    /* JADX INFO: renamed from: bТ0422Т04220422Т, reason: contains not printable characters */
    public static int f1601b042204220422 = 0;

    /* JADX INFO: renamed from: bТТ0422Т0422Т, reason: contains not printable characters */
    private static final boolean f1602b04220422;

    /* JADX INFO: renamed from: bТТТ04220422Т, reason: contains not printable characters */
    public static int f1603b04220422 = 1;

    @Instrumented
    public static class mkmkkk {

        /* JADX INFO: renamed from: b04220422042204220422Т, reason: contains not printable characters */
        public static int f1604b04220422042204220422 = 2;

        /* JADX INFO: renamed from: b04220422Т04220422Т, reason: contains not printable characters */
        private static TimingLogger f1605b0422042204220422 = null;

        /* JADX INFO: renamed from: b0422Т042204220422Т, reason: contains not printable characters */
        public static int f1606b0422042204220422 = 0;

        /* JADX INFO: renamed from: bТ0422042204220422Т, reason: contains not printable characters */
        public static int f1607b0422042204220422 = 1;

        /* JADX INFO: renamed from: bТТ042204220422Т, reason: contains not printable characters */
        public static int f1608b042204220422 = 36;

        /* JADX INFO: renamed from: b041D041D041D041DНН, reason: contains not printable characters */
        public static int m6360b041D041D041D041D() {
            return 0;
        }

        /* JADX INFO: renamed from: b041DН041D041DНН, reason: contains not printable characters */
        public static int m6361b041D041D041D() {
            return 95;
        }

        /* JADX INFO: renamed from: b041DННН041DН, reason: contains not printable characters */
        private static String m6362b041D041D(String str) throws Exception {
            StringBuilder sb = new StringBuilder();
            sb.append(str);
            int i = f1608b042204220422;
            int i2 = f1607b0422042204220422;
            int i3 = (i + i2) * i;
            if ((i * (i2 + i)) % f1604b04220422042204220422 != 0) {
                f1608b042204220422 = m6361b041D041D041D();
                f1606b0422042204220422 = 5;
            }
            if (i3 % f1604b04220422042204220422 != f1606b0422042204220422) {
                f1608b042204220422 = 35;
                f1606b0422042204220422 = 72;
            }
            String strM6266b043704370437 = wjjjjj.m6266b043704370437("Cث\u0013\u0018\u0019*ذرز\u001a\u001f 1ط", (char) 159, (char) 4);
            Class cls = Character.TYPE;
            try {
                sb.append((String) gdddgd.class.getMethod(strM6266b043704370437, String.class, cls, cls).invoke(null, "8OQc", (char) 132, (char) 1));
                return sb.toString();
            } catch (InvocationTargetException e) {
                throw e.getCause();
            } catch (Exception e2) {
                throw e2;
            }
        }

        /* JADX INFO: renamed from: bН041D041D041DНН, reason: contains not printable characters */
        public static int m6363b041D041D041D() {
            return 2;
        }

        /* JADX INFO: renamed from: bНННН041DН, reason: contains not printable characters */
        public static int m6364b041D() {
            return 1;
        }

        public static void d(String str, String str2) {
            if (kkmkkk.m6356b041D041D()) {
                LogInstrumentation.d(m6362b041D041D(str), str2);
                int iM6361b041D041D041D = m6361b041D041D041D();
                if ((iM6361b041D041D041D * (f1607b0422042204220422 + iM6361b041D041D041D)) % f1604b04220422042204220422 != 0) {
                    f1608b042204220422 = 1;
                    f1606b0422042204220422 = m6361b041D041D041D();
                    int i = f1608b042204220422;
                    if ((i * (f1607b0422042204220422 + i)) % f1604b04220422042204220422 != 0) {
                        f1608b042204220422 = 30;
                        f1606b0422042204220422 = m6361b041D041D041D();
                    }
                }
            }
        }

        public static void d(String str, String str2, Object obj) {
            if (kkmkkk.m6356b041D041D()) {
                if (((m6361b041D041D041D() + f1607b0422042204220422) * m6361b041D041D041D()) % f1604b04220422042204220422 != f1606b0422042204220422) {
                    f1608b042204220422 = m6361b041D041D041D();
                    f1606b0422042204220422 = m6361b041D041D041D();
                    int i = f1608b042204220422;
                    if ((i * (f1607b0422042204220422 + i)) % m6363b041D041D041D() != 0) {
                        f1608b042204220422 = m6361b041D041D041D();
                        f1606b0422042204220422 = 55;
                    }
                }
                LogInstrumentation.d(m6362b041D041D(str), kkmkkk.m6353b041D041D041D(str2, obj));
            }
        }

        public static void d(String str, String str2, Object obj, Object obj2) {
            if (kkmkkk.m6356b041D041D()) {
                LogInstrumentation.d(m6362b041D041D(str), kkmkkk.m6353b041D041D041D(str2, obj, obj2));
            }
        }

        public static void d(String str, String str2, Throwable th) {
            if (kkmkkk.m6356b041D041D()) {
                LogInstrumentation.d(m6362b041D041D(str), str2, th);
            }
        }

        public static void e(String str, String str2) throws Exception {
            if (kkmkkk.m6356b041D041D()) {
                String strM6362b041D041D = m6362b041D041D(str);
                int i = f1608b042204220422;
                int i2 = f1607b0422042204220422;
                int i3 = f1604b04220422042204220422;
                if (((i + i2) * i) % i3 != f1606b0422042204220422) {
                    if ((i * (i2 + i)) % i3 != 0) {
                        f1608b042204220422 = m6361b041D041D041D();
                        f1606b0422042204220422 = 69;
                    }
                    f1608b042204220422 = 15;
                    f1606b0422042204220422 = m6361b041D041D041D();
                }
                LogInstrumentation.e(strM6362b041D041D, str2);
            }
        }

        public static void e(String str, String str2, Object obj) throws Exception {
            if (kkmkkk.m6356b041D041D()) {
                String strM6362b041D041D = m6362b041D041D(str);
                String strM6353b041D041D041D = kkmkkk.m6353b041D041D041D(str2, obj);
                int i = f1608b042204220422;
                int i2 = f1607b0422042204220422;
                int i3 = i + i2;
                if ((i * (i2 + i)) % f1604b04220422042204220422 != 0) {
                    f1608b042204220422 = m6361b041D041D041D();
                    f1606b0422042204220422 = 96;
                }
                if ((i3 * f1608b042204220422) % f1604b04220422042204220422 != f1606b0422042204220422) {
                    f1608b042204220422 = 37;
                    f1606b0422042204220422 = 31;
                }
                LogInstrumentation.e(strM6362b041D041D, strM6353b041D041D041D);
            }
        }

        public static void e(String str, String str2, Object obj, Object obj2) throws Exception {
            if (kkmkkk.m6356b041D041D()) {
                String strM6362b041D041D = m6362b041D041D(str);
                Object[] objArr = new Object[2];
                objArr[0] = obj;
                int i = f1608b042204220422;
                int i2 = f1607b0422042204220422;
                int i3 = i * (i + i2);
                int i4 = f1604b04220422042204220422;
                if (i3 % i4 != 0) {
                    f1608b042204220422 = 99;
                    f1606b0422042204220422 = 89;
                }
                objArr[1] = obj2;
                int i5 = f1608b042204220422;
                if (((i2 + i5) * i5) % i4 != f1606b0422042204220422) {
                    f1608b042204220422 = m6361b041D041D041D();
                    f1606b0422042204220422 = m6361b041D041D041D();
                }
                LogInstrumentation.e(strM6362b041D041D, kkmkkk.m6353b041D041D041D(str2, objArr));
            }
        }

        public static void e(String str, String str2, Throwable th) throws Exception {
            if (kkmkkk.m6356b041D041D()) {
                String strM6362b041D041D = m6362b041D041D(str);
                int i = f1608b042204220422;
                if (((f1607b0422042204220422 + i) * i) % f1604b04220422042204220422 != m6360b041D041D041D041D()) {
                    int iM6361b041D041D041D = m6361b041D041D041D();
                    f1608b042204220422 = iM6361b041D041D041D;
                    if ((iM6361b041D041D041D * (f1607b0422042204220422 + iM6361b041D041D041D)) % f1604b04220422042204220422 != 0) {
                        f1608b042204220422 = m6361b041D041D041D();
                        f1606b0422042204220422 = 75;
                    }
                    f1606b0422042204220422 = 64;
                }
                LogInstrumentation.e(strM6362b041D041D, str2, th);
            }
        }

        public static void i(String str, String str2) {
            int i = f1608b042204220422;
            if (((f1607b0422042204220422 + i) * i) % f1604b04220422042204220422 != f1606b0422042204220422) {
                f1608b042204220422 = 69;
                f1606b0422042204220422 = 76;
            }
            if (((m6361b041D041D041D() + f1607b0422042204220422) * m6361b041D041D041D()) % f1604b04220422042204220422 != f1606b0422042204220422) {
                f1608b042204220422 = m6361b041D041D041D();
                f1606b0422042204220422 = m6361b041D041D041D();
            }
            if (kkmkkk.m6356b041D041D()) {
                LogInstrumentation.i(m6362b041D041D(str), str2);
            }
        }

        public static void i(String str, String str2, Object obj) throws Exception {
            if (kkmkkk.m6356b041D041D()) {
                String strM6362b041D041D = m6362b041D041D(str);
                Object[] objArr = new Object[1];
                int i = f1608b042204220422;
                if (((f1607b0422042204220422 + i) * i) % m6363b041D041D041D() != f1606b0422042204220422) {
                    f1608b042204220422 = m6361b041D041D041D();
                    f1606b0422042204220422 = m6361b041D041D041D();
                    int i2 = f1608b042204220422;
                    if ((i2 * (f1607b0422042204220422 + i2)) % m6363b041D041D041D() != 0) {
                        f1608b042204220422 = 96;
                        f1606b0422042204220422 = 58;
                    }
                }
                objArr[0] = obj;
                LogInstrumentation.i(strM6362b041D041D, kkmkkk.m6353b041D041D041D(str2, objArr));
            }
        }

        public static void i(String str, String str2, Object obj, Object obj2) throws Exception {
            if (!kkmkkk.m6356b041D041D()) {
                return;
            }
            String strM6362b041D041D = m6362b041D041D(str);
            int i = f1608b042204220422;
            if (((f1607b0422042204220422 + i) * i) % f1604b04220422042204220422 != f1606b0422042204220422) {
                f1608b042204220422 = m6361b041D041D041D();
                f1606b0422042204220422 = 7;
            }
            LogInstrumentation.i(strM6362b041D041D, kkmkkk.m6353b041D041D041D(str2, obj, obj2));
            int i2 = 1;
            while (true) {
                try {
                    i2 /= 0;
                } catch (Exception unused) {
                    f1608b042204220422 = 81;
                    return;
                }
            }
        }

        public static void i(String str, String str2, Throwable th) throws Exception {
            if (kkmkkk.m6356b041D041D()) {
                String strM6362b041D041D = m6362b041D041D(str);
                int i = f1608b042204220422;
                if (((f1607b0422042204220422 + i) * i) % f1604b04220422042204220422 != f1606b0422042204220422) {
                    f1608b042204220422 = m6361b041D041D041D();
                    f1606b0422042204220422 = m6361b041D041D041D();
                }
                int i2 = f1608b042204220422;
                if (((f1607b0422042204220422 + i2) * i2) % f1604b04220422042204220422 != m6360b041D041D041D041D()) {
                    f1608b042204220422 = m6361b041D041D041D();
                    f1606b0422042204220422 = m6361b041D041D041D();
                }
                LogInstrumentation.i(strM6362b041D041D, str2, th);
            }
        }

        public static void v(String str, String str2) {
            if (kkmkkk.m6356b041D041D()) {
                LogInstrumentation.v(m6362b041D041D(str), str2);
                int i = f1608b042204220422;
                if (((f1607b0422042204220422 + i) * i) % f1604b04220422042204220422 != f1606b0422042204220422) {
                    f1608b042204220422 = 99;
                    f1606b0422042204220422 = m6361b041D041D041D();
                }
            }
        }

        public static void v(String str, String str2, Object obj) throws Exception {
            if (kkmkkk.m6356b041D041D()) {
                String strM6362b041D041D = m6362b041D041D(str);
                int i = f1608b042204220422;
                if (((f1607b0422042204220422 + i) * i) % f1604b04220422042204220422 != f1606b0422042204220422) {
                    f1608b042204220422 = m6361b041D041D041D();
                    f1606b0422042204220422 = 80;
                }
                if (((f1608b042204220422 + m6364b041D()) * f1608b042204220422) % f1604b04220422042204220422 != f1606b0422042204220422) {
                    f1608b042204220422 = 58;
                    f1606b0422042204220422 = m6361b041D041D041D();
                }
                LogInstrumentation.v(strM6362b041D041D, kkmkkk.m6353b041D041D041D(str2, obj));
            }
        }

        public static void v(String str, String str2, Object obj, Object obj2) throws Exception {
            if (kkmkkk.m6356b041D041D()) {
                String strM6362b041D041D = m6362b041D041D(str);
                String strM6353b041D041D041D = kkmkkk.m6353b041D041D041D(str2, obj, obj2);
                int i = f1608b042204220422;
                if (((f1607b0422042204220422 + i) * i) % f1604b04220422042204220422 != f1606b0422042204220422) {
                    int iM6361b041D041D041D = m6361b041D041D041D();
                    f1608b042204220422 = iM6361b041D041D041D;
                    if ((iM6361b041D041D041D * (m6364b041D() + iM6361b041D041D041D)) % f1604b04220422042204220422 != 0) {
                        f1608b042204220422 = m6361b041D041D041D();
                        f1606b0422042204220422 = 46;
                    }
                    f1606b0422042204220422 = 51;
                }
                LogInstrumentation.v(strM6362b041D041D, strM6353b041D041D041D);
            }
        }

        public static void v(String str, String str2, Throwable th) {
            if (!kkmkkk.m6356b041D041D()) {
                return;
            }
            int i = f1608b042204220422;
            if (((f1607b0422042204220422 + i) * i) % f1604b04220422042204220422 != f1606b0422042204220422) {
                f1608b042204220422 = m6361b041D041D041D();
                f1606b0422042204220422 = 62;
            }
            LogInstrumentation.v(m6362b041D041D(str), str2, th);
            int i2 = 4;
            while (true) {
                try {
                    i2 /= 0;
                } catch (Exception unused) {
                    f1608b042204220422 = 56;
                    return;
                }
            }
        }

        public static void w(String str, String str2) throws Exception {
            if (kkmkkk.m6356b041D041D()) {
                String strM6362b041D041D = m6362b041D041D(str);
                int i = f1608b042204220422;
                int i2 = f1607b0422042204220422;
                int i3 = f1604b04220422042204220422;
                if (((i + i2) * i) % i3 != 0) {
                    if (((i2 + i) * i) % i3 != f1606b0422042204220422) {
                        f1608b042204220422 = m6361b041D041D041D();
                        f1606b0422042204220422 = 70;
                    }
                    f1608b042204220422 = m6361b041D041D041D();
                    f1606b0422042204220422 = 35;
                }
                LogInstrumentation.w(strM6362b041D041D, str2);
            }
        }

        public static void w(String str, String str2, Object obj) throws Exception {
            if (kkmkkk.m6356b041D041D()) {
                String strM6362b041D041D = m6362b041D041D(str);
                int i = f1608b042204220422;
                int i2 = f1607b0422042204220422;
                int i3 = f1604b04220422042204220422;
                if (((i + i2) * i) % i3 != f1606b0422042204220422) {
                    if ((i * (i2 + i)) % i3 != 0) {
                        f1608b042204220422 = 54;
                        f1606b0422042204220422 = m6361b041D041D041D();
                    }
                    f1608b042204220422 = m6361b041D041D041D();
                    f1606b0422042204220422 = 80;
                }
                LogInstrumentation.w(strM6362b041D041D, kkmkkk.m6353b041D041D041D(str2, obj));
            }
        }

        public static void w(String str, String str2, Object obj, Object obj2) throws Exception {
            if (kkmkkk.m6356b041D041D()) {
                String strM6362b041D041D = m6362b041D041D(str);
                Object[] objArr = new Object[2];
                objArr[0] = obj;
                int i = f1608b042204220422;
                if ((i * (f1607b0422042204220422 + i)) % f1604b04220422042204220422 != 0) {
                    f1608b042204220422 = m6361b041D041D041D();
                    f1606b0422042204220422 = 1;
                }
                objArr[1] = obj2;
                LogInstrumentation.w(strM6362b041D041D, kkmkkk.m6353b041D041D041D(str2, objArr));
                int iM6361b041D041D041D = m6361b041D041D041D();
                if ((iM6361b041D041D041D * (f1607b0422042204220422 + iM6361b041D041D041D)) % f1604b04220422042204220422 != 0) {
                    f1608b042204220422 = 89;
                    f1606b0422042204220422 = m6361b041D041D041D();
                }
            }
        }

        public static void w(String str, String str2, Throwable th) {
            if (!kkmkkk.m6356b041D041D()) {
                return;
            }
            int i = 3;
            while (true) {
                try {
                    i /= 0;
                } catch (Exception unused) {
                    f1608b042204220422 = 80;
                    LogInstrumentation.w(m6362b041D041D(str), str2, th);
                    return;
                }
            }
        }
    }

    static {
        boolean z;
        String str = f1597b042204220422;
        String strM6266b043704370437 = wjjjjj.m6266b043704370437("\u0006ϰϯPSRaϪϩJML[Ϥ", '.', (char) 5);
        Class cls = Character.TYPE;
        try {
            f1597b042204220422 = (String) gdddgd.class.getMethod(strM6266b043704370437, String.class, cls, cls, cls).invoke(null, str, Character.valueOf(AbstractJsonLexerKt.STRING_ESC), (char) 230, (char) 1);
            int i = f1596b0422042204220422;
            if ((i * (f1603b04220422 + i)) % f1599b042204220422 != 0) {
                f1596b0422042204220422 = 1;
                f1601b042204220422 = m6354b041D041D041D();
            }
            if (ggdggd.numeric.intValue() == -1) {
                if (((m6354b041D041D041D() + m6358b041D041D()) * m6354b041D041D041D()) % f1599b042204220422 != f1601b042204220422) {
                    f1596b0422042204220422 = m6354b041D041D041D();
                    f1601b042204220422 = m6354b041D041D041D();
                }
                z = true;
            } else {
                z = false;
            }
            f1602b04220422 = z;
            try {
                f1598b042204220422 = Pattern.compile((String) gdddgd.class.getMethod(wjjjjj.m6266b043704370437("lՖ<ABS՛՜՝CHIZբ", (char) 132, (char) 1), String.class, cls, cls).invoke(null, "\u00199\u001b=", (char) 187, (char) 0));
                f1600b042204220422 = false;
            } catch (InvocationTargetException e) {
                throw e.getCause();
            }
        } catch (InvocationTargetException e2) {
            throw e2.getCause();
        }
    }

    /* JADX INFO: renamed from: b041D041D041DН041DН, reason: contains not printable characters */
    public static boolean m6349b041D041D041D041D() throws Exception {
        String strM6266b043704370437 = wjjjjj.m6266b043704370437("\u001fԉԊotu\u0007ԏԐuz{\rԕ", (char) 187, (char) 0);
        Class cls = Character.TYPE;
        try {
            String str = (String) gdddgd.class.getMethod(strM6266b043704370437, String.class, cls, cls, cls).invoke(null, "\r*,))w\u0018\u0018\u0016\u001e\u0013\u0013\u001f", '~', Character.valueOf(Typography.paragraph), (char) 1);
            int i = f1596b0422042204220422;
            if (((f1603b04220422 + i) * i) % f1599b042204220422 != f1601b042204220422) {
                f1596b0422042204220422 = 55;
                f1601b042204220422 = m6354b041D041D041D();
            }
            if (!m6357b041D041D041D(str, 2)) {
                kmmkkk.m6567b041D041D041D041D().m6573b04190419(0);
                return false;
            }
            kmmkkk kmmkkkVarM6567b041D041D041D041D = kmmkkk.m6567b041D041D041D041D();
            int i2 = f1596b0422042204220422;
            if ((i2 * (f1603b04220422 + i2)) % f1599b042204220422 != 0) {
                f1596b0422042204220422 = m6354b041D041D041D();
                f1601b042204220422 = 96;
            }
            kmmkkkVarM6567b041D041D041D041D.m6573b04190419(1);
            return true;
        } catch (InvocationTargetException e) {
            throw e.getCause();
        } catch (Exception e2) {
            throw e2;
        }
    }

    /* JADX INFO: renamed from: b041D041DН041D041DН, reason: contains not printable characters */
    public static boolean m6350b041D041D041D041D() {
        boolean z = f1602b04220422;
        int i = f1596b0422042204220422;
        int i2 = f1603b04220422;
        int i3 = (i + i2) * i;
        int i4 = f1599b042204220422;
        if (i3 % i4 != f1601b042204220422) {
            f1596b0422042204220422 = 7;
            f1601b042204220422 = 72;
            if ((7 * (i2 + 7)) % i4 != 0) {
                f1596b0422042204220422 = m6354b041D041D041D();
                f1601b042204220422 = m6354b041D041D041D();
            }
        }
        return z;
    }

    /* JADX INFO: renamed from: b041D041DНН041DН, reason: contains not printable characters */
    public static int m6351b041D041D041D() {
        return 2;
    }

    /* JADX INFO: renamed from: b041DН041DН041DН, reason: contains not printable characters */
    public static int m6352b041D041D041D() {
        return 0;
    }

    /* JADX INFO: renamed from: b041DНН041D041DН, reason: contains not printable characters */
    public static String m6353b041D041D041D(String str, Object... objArr) throws Exception {
        if (str == null || objArr == null) {
            return "";
        }
        Matcher matcher = f1598b042204220422.matcher(str);
        StringBuffer stringBuffer = new StringBuffer();
        int length = objArr.length;
        int i = 0;
        while (true) {
            Class cls = Character.TYPE;
            if (i >= length) {
                if (!matcher.find()) {
                    return matcher.appendTail(stringBuffer).toString();
                }
                try {
                    throw new InvalidParameterException((String) gdddgd.class.getMethod(wjjjjj.m6267b043704370437("YՃ)./@ՈՉՊ056GՏ", (char) 214, (char) 31, (char) 3), String.class, cls, cls).invoke(null, "\u001cB8EIJ>=O{KSLBFT\u0003SK\u0006HZP_XQ[bb\u0010Wae\u0014i^`k\u0019`jnj_s tvumsm", (char) 239, (char) 4));
                } catch (InvocationTargetException e) {
                    throw e.getCause();
                } catch (Exception e2) {
                    throw e2;
                }
            }
            Object obj = objArr[i];
            if (!matcher.find()) {
                try {
                    throw new InvalidParameterException((String) gdddgd.class.getMethod(wjjjjj.m6267b043704370437("\u001b҄҃ehgvѾѽ_bapѸ", '~', Typography.paragraph, (char) 1), String.class, cls, cls, cls).invoke(null, "@f\\imnbas owpfjx'wo*l~t\u0004|u\u007f\u0007\u00074{\u0006\n8\u000e\u0003\u0005\u0010=\u0005\u000f\u0013\u000f\u0004\u0018D\u0019\u001b\u001a\u0012\u0018\u0012", (char) 214, (char) 31, (char) 3));
                } catch (InvocationTargetException e3) {
                    throw e3.getCause();
                }
            }
            if (obj != null) {
                matcher.appendReplacement(stringBuffer, String.valueOf(obj));
                int i2 = f1596b0422042204220422;
                if (((f1603b04220422 + i2) * i2) % m6351b041D041D041D() != f1601b042204220422) {
                    f1596b0422042204220422 = m6354b041D041D041D();
                    f1601b042204220422 = 95;
                }
            } else {
                try {
                    try {
                        matcher.appendReplacement(stringBuffer, (String) gdddgd.class.getMethod(wjjjjj.m6266b043704370437("5ܛܜ\u0006\u000b\f\u001dܡܢ\f\u0011\u0012#ܧ", (char) 239, (char) 4), String.class, cls, cls, cls).invoke(null, "+3+,", (char) 197, 'u', (char) 3));
                    } catch (InvocationTargetException e4) {
                        throw e4.getCause();
                    }
                } catch (Exception e5) {
                    throw e5;
                }
            }
            i++;
            throw e5;
        }
    }

    /* JADX INFO: renamed from: bН041D041DН041DН, reason: contains not printable characters */
    public static int m6354b041D041D041D() {
        return 23;
    }

    /* JADX INFO: renamed from: bН041DН041D041DН, reason: contains not printable characters */
    public static String m6355b041D041D041D(Class cls) throws Throwable {
        StringBuilder sb = new StringBuilder();
        int i = f1596b0422042204220422;
        if (((f1603b04220422 + i) * i) % f1599b042204220422 != f1601b042204220422) {
            f1596b0422042204220422 = m6354b041D041D041D();
            f1601b042204220422 = 80;
        }
        String strM6266b043704370437 = wjjjjj.m6266b043704370437("JҵҶ\u001b !2һҼ!&'8Ӂ", 'g', (char) 0);
        Class cls2 = Character.TYPE;
        try {
            sb.append((String) gdddgd.class.getMethod(strM6266b043704370437, String.class, cls2, cls2, cls2).invoke(null, "\u0002K\u0011I\u000f}\u0006E", (char) 229, (char) 132, (char) 1));
            sb.append(cls.getSimpleName());
            String string = sb.toString();
            return string.length() > 23 ? string.substring(0, 23) : string;
        } catch (InvocationTargetException e) {
            throw e.getCause();
        }
    }

    /* JADX INFO: renamed from: bН041DНН041DН, reason: contains not printable characters */
    public static /* synthetic */ boolean m6356b041D041D() {
        boolean z = f1602b04220422;
        int i = f1596b0422042204220422;
        if (((f1603b04220422 + i) * i) % f1599b042204220422 != f1601b042204220422) {
            f1596b0422042204220422 = 43;
            f1601b042204220422 = 95;
        }
        return z;
    }

    /* JADX INFO: renamed from: bНН041D041D041DН, reason: contains not printable characters */
    private static final boolean m6357b041D041D041D(String str, int i) {
        if (f1600b042204220422 || !Log.isLoggable(str, i)) {
            return false;
        }
        int i2 = f1596b0422042204220422;
        if ((i2 * (f1603b04220422 + i2)) % m6351b041D041D041D() != 0) {
            int iM6354b041D041D041D = m6354b041D041D041D();
            int i3 = f1596b0422042204220422;
            if ((i3 * (f1603b04220422 + i3)) % f1599b042204220422 != 0) {
                f1596b0422042204220422 = m6354b041D041D041D();
                f1603b04220422 = 80;
            }
            f1596b0422042204220422 = iM6354b041D041D041D;
            f1603b04220422 = 27;
        }
        return true;
    }

    /* JADX INFO: renamed from: bНН041DН041DН, reason: contains not printable characters */
    public static int m6358b041D041D() {
        return 1;
    }

    /* JADX INFO: renamed from: bННН041D041DН, reason: contains not printable characters */
    public static boolean m6359b041D041D() {
        if (!f1600b042204220422) {
            return true;
        }
        int i = f1596b0422042204220422;
        if (((f1603b04220422 + i) * i) % f1599b042204220422 != f1601b042204220422) {
            f1596b0422042204220422 = m6354b041D041D041D();
            f1601b042204220422 = m6354b041D041D041D();
        }
        return false;
    }

    public static void e(String str, String str2) {
        if (f1602b04220422 || Log.isLoggable(str, 6)) {
            int i = f1596b0422042204220422;
            if ((i * (m6358b041D041D() + i)) % f1599b042204220422 != 0) {
                f1596b0422042204220422 = m6354b041D041D041D();
                f1603b04220422 = 67;
            }
            LogInstrumentation.e(str, str2);
        }
    }

    public static void e(String str, String str2, Throwable th) {
        if (!f1602b04220422) {
            boolean zIsLoggable = Log.isLoggable(str, 6);
            int i = f1596b0422042204220422;
            if (((f1603b04220422 + i) * i) % f1599b042204220422 != m6352b041D041D041D()) {
                f1596b0422042204220422 = 64;
                f1601b042204220422 = 36;
            }
            if (!zIsLoggable) {
                return;
            }
        }
        LogInstrumentation.e(str, str2, th);
        int i2 = f1596b0422042204220422;
        if ((i2 * (f1603b04220422 + i2)) % m6351b041D041D041D() != 0) {
            f1596b0422042204220422 = 44;
            f1601b042204220422 = 42;
        }
    }

    public static void e(String str, String str2, String... strArr) {
        if (f1602b04220422 || Log.isLoggable(str, 6)) {
            if (((m6354b041D041D041D() + f1603b04220422) * m6354b041D041D041D()) % f1599b042204220422 != f1601b042204220422) {
                f1596b0422042204220422 = m6354b041D041D041D();
                f1601b042204220422 = 17;
            }
            String strM6353b041D041D041D = m6353b041D041D041D(str2, strArr);
            int iM6354b041D041D041D = m6354b041D041D041D();
            if ((iM6354b041D041D041D * (f1603b04220422 + iM6354b041D041D041D)) % f1599b042204220422 != 0) {
                f1596b0422042204220422 = 27;
                f1601b042204220422 = 89;
            }
            LogInstrumentation.e(str, strM6353b041D041D041D);
        }
    }

    public static void i(String str, String str2) {
        boolean z = f1602b04220422;
        int i = f1596b0422042204220422;
        if (((f1603b04220422 + i) * i) % m6351b041D041D041D() != f1601b042204220422) {
            f1596b0422042204220422 = m6354b041D041D041D();
            f1601b042204220422 = 2;
        }
        int iM6354b041D041D041D = m6354b041D041D041D();
        if ((iM6354b041D041D041D * (f1603b04220422 + iM6354b041D041D041D)) % f1599b042204220422 != 0) {
            f1596b0422042204220422 = 85;
            f1601b042204220422 = m6354b041D041D041D();
        }
        if (z || m6357b041D041D041D(str, 4)) {
            LogInstrumentation.i(str, str2);
        }
    }

    public static void i(String str, String str2, Throwable th) {
        if (f1602b04220422 || m6357b041D041D041D(str, 4)) {
            int i = f1596b0422042204220422;
            if ((i * (f1603b04220422 + i)) % f1599b042204220422 != 0) {
                int iM6354b041D041D041D = m6354b041D041D041D();
                f1596b0422042204220422 = iM6354b041D041D041D;
                f1601b042204220422 = 72;
                if ((iM6354b041D041D041D * (f1603b04220422 + iM6354b041D041D041D)) % m6351b041D041D041D() != 0) {
                    f1596b0422042204220422 = m6354b041D041D041D();
                    f1601b042204220422 = 31;
                }
            }
            LogInstrumentation.i(str, str2, th);
        }
    }

    public static void i(String str, String str2, String... strArr) {
        if (f1602b04220422 || m6357b041D041D041D(str, 4)) {
            int i = f1596b0422042204220422;
            if (((f1603b04220422 + i) * i) % f1599b042204220422 != f1601b042204220422) {
                f1596b0422042204220422 = m6354b041D041D041D();
                f1601b042204220422 = 72;
            }
            LogInstrumentation.i(str, m6353b041D041D041D(str2, strArr));
            int i2 = f1596b0422042204220422;
            if (((f1603b04220422 + i2) * i2) % f1599b042204220422 != f1601b042204220422) {
                f1596b0422042204220422 = 47;
                f1601b042204220422 = m6354b041D041D041D();
            }
        }
    }

    public static void setSuppressNonFatalLog(boolean z) {
        int iM6354b041D041D041D = m6354b041D041D041D();
        if ((iM6354b041D041D041D * (f1603b04220422 + iM6354b041D041D041D)) % m6351b041D041D041D() != 0) {
            int i = f1596b0422042204220422;
            if ((i * (f1603b04220422 + i)) % f1599b042204220422 != 0) {
                f1596b0422042204220422 = m6354b041D041D041D();
                f1603b04220422 = 79;
            }
            f1596b0422042204220422 = 53;
            f1603b04220422 = m6354b041D041D041D();
        }
        f1600b042204220422 = z;
    }

    public static void w(String str, String str2) {
        if (f1602b04220422 || m6357b041D041D041D(str, 5)) {
            LogInstrumentation.w(str, str2);
            int i = f1596b0422042204220422;
            if (((f1603b04220422 + i) * i) % f1599b042204220422 != f1601b042204220422) {
                f1596b0422042204220422 = 37;
                f1601b042204220422 = m6354b041D041D041D();
                int i2 = f1596b0422042204220422;
                if ((i2 * (f1603b04220422 + i2)) % f1599b042204220422 != 0) {
                    f1596b0422042204220422 = 82;
                    f1601b042204220422 = m6354b041D041D041D();
                }
            }
        }
    }

    public static void w(String str, String str2, Throwable th) {
        try {
            throw null;
        } catch (Exception unused) {
            f1596b0422042204220422 = 56;
            if (f1602b04220422 || m6357b041D041D041D(str, 5)) {
                int i = f1596b0422042204220422;
                if (((f1603b04220422 + i) * i) % f1599b042204220422 != f1601b042204220422) {
                    f1596b0422042204220422 = 18;
                    f1601b042204220422 = 27;
                }
                LogInstrumentation.w(str, str2, th);
            }
        }
    }

    public static void w(String str, String str2, String... strArr) throws Exception {
        if (!f1602b04220422) {
            while (true) {
                try {
                    int[] iArr = new int[-1];
                } catch (Exception unused) {
                    f1596b0422042204220422 = m6354b041D041D041D();
                    if (!m6357b041D041D041D(str, 5)) {
                        return;
                    }
                }
            }
        }
        String strM6353b041D041D041D = m6353b041D041D041D(str2, strArr);
        int i = f1596b0422042204220422;
        if ((i * (m6358b041D041D() + i)) % f1599b042204220422 != 0) {
            f1596b0422042204220422 = m6354b041D041D041D();
            f1601b042204220422 = 8;
        }
        LogInstrumentation.w(str, strM6353b041D041D041D);
    }

    public static void wtf(String str, String str2) throws Exception {
        int i = f1596b0422042204220422;
        if (((f1603b04220422 + i) * i) % f1599b042204220422 != f1601b042204220422) {
            f1596b0422042204220422 = m6354b041D041D041D();
            f1601b042204220422 = 49;
        }
        StringBuilder sb = new StringBuilder();
        String strM6267b043704370437 = wjjjjj.m6267b043704370437("[ՅՆ,12CՋՌ278IՑ", (char) 218, (char) 29, (char) 3);
        Class cls = Character.TYPE;
        try {
            sb.append((String) gdddgd.class.getMethod(strM6267b043704370437, String.class, cls, cls, cls).invoke(null, ">VL^UIFVFD~#/.*,\u0013w", 'p', 'Y', (char) 1));
            if (((f1596b0422042204220422 + m6358b041D041D()) * f1596b0422042204220422) % f1599b042204220422 != f1601b042204220422) {
                f1596b0422042204220422 = 0;
                f1601b042204220422 = m6354b041D041D041D();
            }
            sb.append(str2);
            LogInstrumentation.w(str, sb.toString());
        } catch (InvocationTargetException e) {
            throw e.getCause();
        } catch (Exception e2) {
            throw e2;
        }
    }

    public static void wtf(String str, String str2, String... strArr) throws Throwable {
        int i = f1596b0422042204220422;
        if (((f1603b04220422 + i) * i) % f1599b042204220422 != f1601b042204220422) {
            f1596b0422042204220422 = m6354b041D041D041D();
            f1601b042204220422 = m6354b041D041D041D();
            int i2 = f1596b0422042204220422;
            if ((i2 * (f1603b04220422 + i2)) % f1599b042204220422 != 0) {
                f1596b0422042204220422 = m6354b041D041D041D();
                f1601b042204220422 = m6354b041D041D041D();
            }
        }
        StringBuilder sb = new StringBuilder();
        String strM6266b043704370437 = wjjjjj.m6266b043704370437("<ҧҨ\r\u0012\u0013$ҭҮ\u0013\u0018\u0019*ҳ", 'Y', (char) 0);
        Class cls = Character.TYPE;
        try {
            sb.append((String) gdddgd.class.getMethod(strM6266b043704370437, String.class, cls, cls, cls).invoke(null, "\u0002\u001a\u0010\"\u0019\r\n\u001a\n\bBfrqmoV;", 'a', (char) 240, (char) 2));
            sb.append(str2);
            LogInstrumentation.w(str, m6353b041D041D041D(sb.toString(), strArr));
        } catch (InvocationTargetException e) {
            throw e.getCause();
        }
    }
}
