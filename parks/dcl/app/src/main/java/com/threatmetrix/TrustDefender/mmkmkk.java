package com.threatmetrix.TrustDefender;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.NetworkInfo;
import android.net.wifi.ScanResult;
import android.net.wifi.WifiInfo;
import android.net.wifi.WifiManager;
import android.os.Bundle;
import android.telephony.TelephonyManager;
import com.adobe.marketing.mobile.internal.CoreConstants;
import com.threatmetrix.TrustDefender.internal.gdddgd;
import com.threatmetrix.TrustDefender.internal.wjjjjj;
import com.threatmetrix.TrustDefender.xxxxkk.kkxxxk;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Modifier;
import java.util.List;
import java.util.Locale;
import kotlin.text.Typography;
import org.bouncycastle.pqc.math.linearalgebra.Matrix;

/* JADX INFO: loaded from: classes6.dex */
public class mmkmkk {

    /* JADX INFO: renamed from: b044A044Aъъъ044A, reason: contains not printable characters */
    public static int f2242b044A044A044A = 77;

    /* JADX INFO: renamed from: b044Aъ044Aъъ044A, reason: contains not printable characters */
    public static int f2243b044A044A044A = 1;

    /* JADX INFO: renamed from: bъ044A044Aъъ044A, reason: contains not printable characters */
    public static int f2244b044A044A044A = 2;

    /* JADX INFO: renamed from: bъ044Aъъъ044A, reason: contains not printable characters */
    private static final String f2245b044A044A = kkmkkk.m6355b041D041D041D(mmkmkk.class);

    /* JADX INFO: renamed from: bъъ044Aъъ044A, reason: contains not printable characters */
    public static int f2246b044A044A;

    static {
        if (((m6826b04190419() + f2243b044A044A044A) * m6826b04190419()) % m6822b041904190419() != f2246b044A044A) {
            f2242b044A044A044A = 21;
            f2246b044A044A = m6826b04190419();
        }
    }

    /* JADX INFO: renamed from: b0419041904190419Й0419, reason: contains not printable characters */
    private static String m6814b04190419041904190419(String str) throws Exception {
        if (str != null) {
            int i = f2242b044A044A044A;
            if (((f2243b044A044A044A + i) * i) % f2244b044A044A044A != f2246b044A044A) {
                f2242b044A044A044A = m6826b04190419();
                f2246b044A044A = m6826b04190419();
            }
            if (str.length() >= 17) {
                String strM6266b043704370437 = wjjjjj.m6266b043704370437("?ʬ\u000b\u000e\r\u001cʧʦʥ\u0004\u0007\u0006\u0015ʠ", (char) 208, (char) 5);
                Class cls = Character.TYPE;
                try {
                    String str2 = (String) gdddgd.class.getMethod(strM6266b043704370437, String.class, cls, cls).invoke(null, "&%.#\"+ \u001f(\u001d\u001c%\u001a\u0019\"\u0017\u0016", (char) 137, (char) 2);
                    int i2 = f2242b044A044A044A;
                    if ((i2 * (m6818b041904190419() + i2)) % f2244b044A044A044A != 0) {
                        f2242b044A044A044A = m6826b04190419();
                        f2246b044A044A = 40;
                    }
                    if (!str2.equals(str)) {
                        return str.toUpperCase(Locale.US);
                    }
                } catch (InvocationTargetException e) {
                    throw e.getCause();
                } catch (Exception e2) {
                    throw e2;
                }
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: b041904190419ЙЙ0419, reason: contains not printable characters */
    public static int m6815b0419041904190419() {
        return 0;
    }

    /* JADX INFO: renamed from: b04190419Й0419Й0419, reason: contains not printable characters */
    public static String[] m6816b0419041904190419(Context context) throws Exception {
        if (!xxxxkk.kxkxxk.m7008b041E041E()) {
            return null;
        }
        IntentFilter intentFilter = new IntentFilter();
        String strM6266b043704370437 = wjjjjj.m6266b043704370437("cяѐ49:Kѕі:?@Qћ", (char) 1, (char) 0);
        Class cls = Character.TYPE;
        try {
            try {
                intentFilter.addAction((String) gdddgd.class.getMethod(strM6266b043704370437, String.class, cls, cls, cls).invoke(null, "P^Udb]Y$e]m(recg-SUCWIdIOIWQP", Character.valueOf(Typography.copyright), 'D', (char) 3));
                Intent intentRegisterReceiver = context.registerReceiver(null, intentFilter);
                if (intentRegisterReceiver == null) {
                    return null;
                }
                String[] strArr = new String[4];
                try {
                    try {
                        WifiInfo wifiInfo = (WifiInfo) intentRegisterReceiver.getParcelableExtra((String) gdddgd.class.getMethod(wjjjjj.m6266b043704370437("Nڵ\u001e#$5ںڻڼ%*+<ہ", (char) 205, (char) 4), String.class, cls, cls).invoke(null, "|omqRxq{", (char) 193, (char) 1));
                        if (wifiInfo != null) {
                            String strM6814b04190419041904190419 = m6814b04190419041904190419(wifiInfo.getBSSID());
                            String strM6828b04190419 = m6828b04190419(wifiInfo.getSSID());
                            int rssi = wifiInfo.getRssi();
                            int i = f2242b044A044A044A;
                            if (((f2243b044A044A044A + i) * i) % m6822b041904190419() != f2246b044A044A) {
                                f2242b044A044A044A = 91;
                                f2246b044A044A = m6826b04190419();
                            }
                            if (strM6814b04190419041904190419 != null) {
                                strArr[0] = strM6814b04190419041904190419;
                            }
                            if (strM6828b04190419 != null) {
                                strArr[1] = strM6828b04190419;
                            }
                            strArr[2] = String.valueOf(rssi);
                            strArr[3] = kkkmkk.kmkmkk.WIFI.getValue();
                            if (strArr[0] != null && strArr[1] != null) {
                                int i2 = f2242b044A044A044A;
                                if ((i2 * (f2243b044A044A044A + i2)) % f2244b044A044A044A != 0) {
                                    f2242b044A044A044A = m6826b04190419();
                                    f2246b044A044A = 72;
                                }
                                return strArr;
                            }
                        } else {
                            Bundle extras = intentRegisterReceiver.getExtras();
                            try {
                                NetworkInfo networkInfo = (NetworkInfo) extras.get((String) gdddgd.class.getMethod(wjjjjj.m6267b043704370437("K̷\u0017\u001a\u0019(̲̱̰\u0010\u0013\u0012!̫", 'C', (char) 210, (char) 2), String.class, cls, cls).invoke(null, "ogw{txrQwpz", (char) 1, (char) 0));
                                if (networkInfo != null && networkInfo.getState() == NetworkInfo.State.CONNECTED) {
                                    String strM6828b041904110 = m6828b04190419(networkInfo.getExtraInfo());
                                    try {
                                        String strM6814b041904190419041904110 = m6814b04190419041904190419((String) extras.get((String) gdddgd.class.getMethod(wjjjjj.m6266b043704370437("\u0014ʁʀ^a`oɻɺX[Ziɵ", (char) 153, (char) 3), String.class, cls, cls, cls).invoke(null, "K[ZOI", 'C', (char) 210, (char) 2)));
                                        if (strM6814b041904190419041904110 != null) {
                                            strArr[0] = strM6814b041904190419041904110;
                                        }
                                        if (strM6828b041904110 != null) {
                                            strArr[1] = strM6828b041904110;
                                        }
                                        strArr[3] = kkkmkk.kmkmkk.WIFI.getValue();
                                        return strArr;
                                    } catch (InvocationTargetException e) {
                                        throw e.getCause();
                                    }
                                }
                            } catch (InvocationTargetException e2) {
                                throw e2.getCause();
                            }
                        }
                        return strArr;
                    } catch (Exception e3) {
                        throw e3;
                    }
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

    /* JADX INFO: renamed from: b0419Й04190419Й0419, reason: contains not printable characters */
    private static String m6817b0419041904190419(int i) throws Exception {
        Field[] fieldArrM6145b0413041304130413 = dggdgd.m6145b0413041304130413(dggdgd.m6142b0413041304130413(dggdgd.gdgdgd.CONNECTIVITY_MANAGER));
        int i2 = f2242b044A044A044A;
        if ((i2 * (f2243b044A044A044A + i2)) % f2244b044A044A044A != 0) {
            f2242b044A044A044A = m6826b04190419();
            f2246b044A044A = m6826b04190419();
        }
        if (fieldArrM6145b0413041304130413 != null) {
            for (Field field : fieldArrM6145b0413041304130413) {
                if (field.getType() == Integer.TYPE && Modifier.isStatic(field.getModifiers())) {
                    try {
                        if (field.getInt(null) == i) {
                            int iM6826b04190419 = m6826b04190419();
                            if ((iM6826b04190419 * (f2243b044A044A044A + iM6826b04190419)) % f2244b044A044A044A != 0) {
                                f2242b044A044A044A = m6826b04190419();
                                f2246b044A044A = 40;
                            }
                            String name = field.getName();
                            if (mkmmkm.m6766b042F042F042F(name)) {
                                String strM6267b043704370437 = wjjjjj.m6267b043704370437("1Ҝ\u0001\u0006\u0007\u0018ҡҢң\b\r\u000e\u001fҨ", Matrix.MATRIX_TYPE_ZERO, '\f', (char) 0);
                                Class cls = Character.TYPE;
                                try {
                                    if (name.startsWith((String) gdddgd.class.getMethod(strM6267b043704370437, String.class, cls, cls).invoke(null, "@F>4O", (char) 205, (char) 4))) {
                                        return m6827b04190419(name);
                                    }
                                } catch (InvocationTargetException e) {
                                    throw e.getCause();
                                }
                            } else {
                                continue;
                            }
                        } else {
                            continue;
                        }
                    } catch (Throwable unused) {
                        continue;
                    }
                }
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: b0419Й0419ЙЙ0419, reason: contains not printable characters */
    public static int m6818b041904190419() {
        return 1;
    }

    /* JADX INFO: renamed from: b0419ЙЙ0419Й0419, reason: contains not printable characters */
    public static void m6819b041904190419(Context context) throws Throwable {
        int iM6826b04190419;
        xxxxkk.kkxxxk kkxxxkVar = new xxxxkk().new kkxxxk(context);
        if (!xxxxkk.kxkxxk.m7006b041E041E041E()) {
            return;
        }
        int i = 4;
        String strM6266b043704370437 = wjjjjj.m6266b043704370437("\u0005ծTYZkճմյ[`arպ", '`', (char) 4);
        Class cls = Character.TYPE;
        try {
            if (!kkxxxkVar.m6984b041E041E((String) gdddgd.class.getMethod(strM6266b043704370437, String.class, cls, cls).invoke(null, "\u0004\u0010\u0005\u0012\u000e\u0007\u0001I\u000b~\u000b\u0005\u007f\t\b|\u0002\u007f>RVNZROh_PLNcVVBTD", (char) 31, (char) 3), context.getPackageName())) {
                return;
            }
            try {
                WifiManager wifiManagerM6824b041904190419 = m6824b041904190419(context);
                if (wifiManagerM6824b041904190419 == null) {
                    return;
                }
                wifiManagerM6824b041904190419.startScan();
                while (true) {
                    try {
                        int[] iArr = new int[-1];
                    } catch (Exception unused) {
                        f2242b044A044A044A = 15;
                        while (true) {
                            try {
                                i /= 0;
                            } catch (Exception unused2) {
                                iM6826b04190419 = 67;
                                f2242b044A044A044A = iM6826b04190419;
                                return;
                            }
                        }
                    }
                }
            } catch (SecurityException e) {
                try {
                    kkmkkk.mkmkkk.d(f2245b044A044A, (String) gdddgd.class.getMethod(wjjjjj.m6267b043704370437("B̮\u000e\u0011\u0010\u001f̨̧̩\u0007\n\t\u0018̢", 'q', (char) 173, (char) 2), String.class, cls, cls).invoke(null, "\u001d:+7c5''52#\\#-\u001b', $\u001cS#\u0017#\u001d\u0018! \u0015\u001a\u0018H#$", '8', (char) 2), e.toString());
                    try {
                        xkxkkx.m6899b04280428((String) gdddgd.class.getMethod(wjjjjj.m6266b043704370437(">ʫ\n\r\f\u001bʦʥʤ\u0003\u0006\u0005\u0014ʟ", (char) 139, (char) 3), String.class, cls, cls).invoke(null, "=I>KG@:\u0003D8D>9BA6;9w\f\u0010\b\u0014\f\t\"\u0019\n\u0006\b\u001d\u0010\u0010{\u000e}", (char) 139, (char) 3));
                    } catch (InvocationTargetException e2) {
                        throw e2.getCause();
                    }
                } catch (InvocationTargetException e3) {
                    throw e3.getCause();
                }
            } catch (Exception e4) {
                kkmkkk.i(f2245b044A044A, e4.toString());
                int i2 = 5;
                while (true) {
                    try {
                        i2 /= 0;
                    } catch (Exception unused3) {
                        iM6826b04190419 = m6826b04190419();
                        f2242b044A044A044A = iM6826b04190419;
                        return;
                    }
                }
            }
        } catch (InvocationTargetException e5) {
            throw e5.getCause();
        }
    }

    /* JADX INFO: renamed from: b0419ЙЙЙ04190419, reason: contains not printable characters */
    private static String m6820b041904190419(Context context, String str) throws Throwable {
        char c;
        char c2;
        char c3;
        boolean z;
        int i;
        boolean z2 = false;
        char c4 = 2;
        xxxxkk.kkxxxk kkxxxkVar = new xxxxkk().new kkxxxk(context);
        Throwable th = null;
        if (xxxxkk.kxkxxk.m7002b041E041E041E041E()) {
            char c5 = 175;
            char c6 = 'Y';
            String strM6267b043704370437 = wjjjjj.m6267b043704370437("Ẍ́̓#&%4̾̽\u001d \u001f.̸", (char) 175, 'Y', (char) 2);
            Class cls = Character.TYPE;
            try {
                if (kkxxxkVar.m6984b041E041E((String) gdddgd.class.getMethod(strM6267b043704370437, String.class, cls, cls, cls).invoke(null, "iwn}{vr=\u0001v\u0005\u0001}\t\n\u0001\b\bH\\_`crs\u0001yljn\u0006z|j~p", 'Q', (char) 200, (char) 0), context.getPackageName())) {
                    try {
                        try {
                            WifiManager wifiManagerM6824b041904190419 = m6824b041904190419(context);
                            if (wifiManagerM6824b041904190419 == null) {
                                return null;
                            }
                            List<ScanResult> scanResults = wifiManagerM6824b041904190419.getScanResults();
                            int i2 = 30;
                            StringBuilder sb = new StringBuilder(scanResults.size() * 30);
                            boolean z3 = true;
                            for (ScanResult scanResult : scanResults) {
                                c = c5;
                                try {
                                    String strM6814b04190419041904190419 = m6814b04190419041904190419(scanResult.BSSID);
                                    if (strM6814b04190419041904190419 != null) {
                                        c2 = c6;
                                        try {
                                            if (!strM6814b04190419041904190419.equals(str)) {
                                                if (z3) {
                                                    i = i2;
                                                    c3 = 252;
                                                    try {
                                                        throw th;
                                                    } catch (Exception unused) {
                                                        f2242b044A044A044A = i;
                                                        z3 = false;
                                                    }
                                                } else {
                                                    i = i2;
                                                    c3 = 252;
                                                    try {
                                                        try {
                                                            sb.append((String) gdddgd.class.getMethod(wjjjjj.m6266b043704370437("*Дuxw\u0007ЏЎЍnqp\u007fЈ", '8', c4), String.class, cls, cls).invoke(th, "\u0017", (char) 208, (char) 5));
                                                        } catch (SecurityException e) {
                                                            e = e;
                                                        }
                                                    } catch (InvocationTargetException e2) {
                                                        throw e2.getCause();
                                                    }
                                                }
                                                z = false;
                                                try {
                                                    sb.append(strM6814b04190419041904190419.replaceAll((String) gdddgd.class.getMethod(wjjjjj.m6267b043704370437(":ҥ\n\u000f\u0010!ҪҫҬ\u0011\u0016\u0017(ұ", 'p', (char) 25, (char) 0), String.class, cls, cls).invoke(null, "<", Character.valueOf(c3), (char) 2), ""));
                                                    try {
                                                        sb.append((String) gdddgd.class.getMethod(wjjjjj.m6266b043704370437("\u0005ϯϮORQ`ϩϨILKZϣ", (char) 31, (char) 3), String.class, cls, cls, cls).invoke(null, "\u0013", 'p', (char) 25, (char) 0));
                                                        int i3 = f2242b044A044A044A;
                                                        if (((f2243b044A044A044A + i3) * i3) % f2244b044A044A044A != m6815b0419041904190419()) {
                                                            f2242b044A044A044A = m6826b04190419();
                                                            f2246b044A044A = 16;
                                                        }
                                                        sb.append(scanResult.level);
                                                    } catch (InvocationTargetException e3) {
                                                        throw e3.getCause();
                                                    }
                                                } catch (InvocationTargetException e4) {
                                                    throw e4.getCause();
                                                }
                                            }
                                            i2 = i;
                                            z2 = z;
                                            c5 = c;
                                            c6 = c2;
                                            c4 = 2;
                                            th = null;
                                        } catch (SecurityException e5) {
                                            e = e5;
                                            c3 = 252;
                                        }
                                    } else {
                                        c2 = c6;
                                    }
                                    z = z2;
                                    i = i2;
                                    i2 = i;
                                    z2 = z;
                                    c5 = c;
                                    c6 = c2;
                                    c4 = 2;
                                    th = null;
                                } catch (SecurityException e6) {
                                    e = e6;
                                    c2 = c6;
                                }
                            }
                            return sb.toString();
                        } catch (SecurityException e7) {
                            e = e7;
                            c = c5;
                        }
                    } catch (Exception e8) {
                        kkmkkk.i(f2245b044A044A, e8.toString());
                    }
                    c2 = c6;
                    c3 = 252;
                    try {
                        kkmkkk.mkmkkk.d(f2245b044A044A, (String) gdddgd.class.getMethod(wjjjjj.m6266b043704370437("d͐͏/21@͉͊),+:̈́", c3, (char) 2), String.class, cls, cls, cls).invoke(null, "KhYe\u0012cUUc`Q\u000bQ[IUZNRJ\u0002QEQKFONCHFvQR", Character.valueOf(c), Character.valueOf(c2), (char) 2), e.toString());
                        try {
                            xkxkkx.m6899b04280428((String) gdddgd.class.getMethod(wjjjjj.m6266b043704370437("\u0018ٿglm~ڄڅچnst\u0006ڋ", (char) 187, (char) 4), String.class, cls, cls).invoke(null, "\u0017%\u001c+)$ j.$2.+67.55u\n\r\u000e\u0011 !.'\u001a\u0018\u001c3(*\u0018,\u001e", (char) 187, (char) 4));
                            return null;
                        } catch (InvocationTargetException e9) {
                            throw e9.getCause();
                        }
                    } catch (InvocationTargetException e10) {
                        throw e10.getCause();
                    }
                }
            } catch (InvocationTargetException e11) {
                throw e11.getCause();
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: bЙ041904190419Й0419, reason: contains not printable characters */
    public static String[] m6821b0419041904190419(Context context) throws Exception {
        if (!xxxxkk.kxkxxk.m7004b041E041E041E()) {
            return null;
        }
        xxxxkk.kkxxxk kkxxxkVar = new xxxxkk().new kkxxxk(context);
        String strM6267b043704370437 = wjjjjj.m6267b043704370437("&Ԏqts\u0003ԉԈԇjml{Ԃ", (char) 14, (char) 208, (char) 1);
        Class cls = Character.TYPE;
        try {
            try {
                if (!kkxxxkVar.m6984b041E041E((String) gdddgd.class.getMethod(strM6267b043704370437, String.class, cls, cls).invoke(null, "\u001d+\"1/*&p4*841<=4;;{\u0010\u0013\u0014\u0017&'4- \u001e\"9.0\u001e2$", Character.valueOf(Typography.half), (char) 4), context.getPackageName())) {
                    return null;
                }
                try {
                    WifiManager wifiManagerM6824b041904190419 = m6824b041904190419(context);
                    if (wifiManagerM6824b041904190419 == null) {
                        return null;
                    }
                    WifiInfo connectionInfo = wifiManagerM6824b041904190419.getConnectionInfo();
                    String strM6814b04190419041904190419 = m6814b04190419041904190419(connectionInfo.getBSSID());
                    if (strM6814b04190419041904190419 == null) {
                        int i = f2242b044A044A044A;
                        if ((i * (f2243b044A044A044A + i)) % f2244b044A044A044A != 0) {
                            f2242b044A044A044A = m6826b04190419();
                            f2246b044A044A = 71;
                        }
                        return null;
                    }
                    String strM6828b04190419 = m6828b04190419(connectionInfo.getSSID());
                    if (strM6828b04190419 == null) {
                        return null;
                    }
                    int rssi = connectionInfo.getRssi();
                    int i2 = f2242b044A044A044A;
                    if (((f2243b044A044A044A + i2) * i2) % f2244b044A044A044A != m6815b0419041904190419()) {
                        f2242b044A044A044A = 65;
                        f2246b044A044A = 52;
                    }
                    return new String[]{strM6814b04190419041904190419, strM6828b04190419, String.valueOf(rssi), kkkmkk.kmkmkk.WIFI.getValue()};
                } catch (SecurityException e) {
                    try {
                        kkmkkk.mkmkkk.d(f2245b044A044A, (String) gdddgd.class.getMethod(wjjjjj.m6266b043704370437("q˞=@?N˙˘˗698G˒", 'z', (char) 3), String.class, cls, cls).invoke(null, "\u001b8)5a3%%30!Z!+\u0019%*\u001e\"\u001aQ!\u0015!\u001b\u0016\u001f\u001e\u0013\u0018\u0016F!\"", (char) 29, (char) 5), e.toString());
                        try {
                            xkxkkx.m6899b04280428((String) gdddgd.class.getMethod(wjjjjj.m6266b043704370437("Mֶ\u001d\"#4ֻּֽ$)*;ׂ", (char) 180, (char) 1), String.class, cls, cls).invoke(null, "LZQ`^YU cYgc`klcjj+?BCFUVc\\OMQh]_MaS", (char) 180, (char) 1));
                            return null;
                        } catch (InvocationTargetException e2) {
                            throw e2.getCause();
                        }
                    } catch (InvocationTargetException e3) {
                        throw e3.getCause();
                    } catch (Exception e4) {
                        throw e4;
                    }
                } catch (Exception e5) {
                    kkmkkk.i(f2245b044A044A, e5.toString());
                    return null;
                }
            } catch (InvocationTargetException e6) {
                throw e6.getCause();
            }
        } catch (Exception e7) {
            throw e7;
        }
    }

    /* JADX INFO: renamed from: bЙ04190419ЙЙ0419, reason: contains not printable characters */
    public static int m6822b041904190419() {
        return 2;
    }

    /* JADX INFO: renamed from: bЙ0419Й0419Й0419, reason: contains not printable characters */
    public static String[] m6823b041904190419(Context context) throws Exception {
        if (!xxxxkk.kxkxxk.m7001b041E041E041E041E()) {
            return null;
        }
        IntentFilter intentFilter = new IntentFilter();
        String strM6267b043704370437 = wjjjjj.m6267b043704370437("\u001fҊnst\u0006ҏҐґuz{\rҖ", (char) 149, 'Y', (char) 0);
        Class cls = Character.TYPE;
        try {
            try {
                intentFilter.addAction((String) gdddgd.class.getMethod(strM6267b043704370437, String.class, cls, cls).invoke(null, "\u0013\u001f\u0014!\u001d\u0016\u0010X\u0018\u000e\u001cT\t\u0014\u0012\u0011Ocnlka^nbn`jnsVZR^VS", (char) 153, (char) 3));
                Intent intentRegisterReceiver = context.registerReceiver(null, intentFilter);
                if (intentRegisterReceiver == null) {
                    return null;
                }
                String[] strArr = new String[4];
                try {
                    int intExtra = intentRegisterReceiver.getIntExtra((String) gdddgd.class.getMethod(wjjjjj.m6266b043704370437("Mʺʹ\u0018\u001b\u001a)ʴʳ\u0012\u0015\u0014#ʮ", (char) 201, (char) 5), String.class, cls, cls, cls).invoke(null, "=5EIBF@*PH>", Character.valueOf(Matrix.MATRIX_TYPE_ZERO), '\f', (char) 0), -99);
                    Bundle extras = intentRegisterReceiver.getExtras();
                    if (extras != null) {
                        try {
                            NetworkInfo networkInfo = (NetworkInfo) extras.get((String) gdddgd.class.getMethod(wjjjjj.m6266b043704370437("xϣϢCFETϝϜ=@?Nϗ", '#', (char) 3), String.class, cls, cls, cls).invoke(null, "+#3704.\r3,6", (char) 149, 'Y', (char) 0));
                            if (networkInfo != null) {
                                if (networkInfo.getState() != NetworkInfo.State.CONNECTED) {
                                    return null;
                                }
                                if (intExtra == -99) {
                                    try {
                                        intExtra = networkInfo.getType();
                                    } catch (SecurityException e) {
                                        String str = f2245b044A044A;
                                        int i = f2242b044A044A044A;
                                        if ((i * (f2243b044A044A044A + i)) % f2244b044A044A044A != 0) {
                                            f2242b044A044A044A = m6826b04190419();
                                            f2246b044A044A = 96;
                                        }
                                        try {
                                            kkmkkk.mkmkkk.d(str, (String) gdddgd.class.getMethod(wjjjjj.m6267b043704370437("Nַ\u001e#$5ּֽ־%*+<׃", (char) 152, (char) 209, (char) 3), String.class, cls, cls).invoke(null, "k\ty\u00062\u0004uu\u0004\u0001q+q{iuznrj\"qeqkfonchf\u0017qr", '#', (char) 3), e.toString());
                                            xkxkkx.m6903b0428(e);
                                            return null;
                                        } catch (InvocationTargetException e2) {
                                            throw e2.getCause();
                                        }
                                    } catch (Exception e3) {
                                        kkmkkk.i(f2245b044A044A, e3.toString());
                                        return null;
                                    }
                                }
                            }
                            String strM6817b0419041904190419 = m6817b0419041904190419(intExtra);
                            try {
                                if (strM6817b0419041904190419 == null) {
                                    try {
                                        kkmkkk.i(f2245b044A044A, (String) gdddgd.class.getMethod(wjjjjj.m6266b043704370437("\u001eڅmrs\u0005ڊڋڌtyz\fڑ", Typography.half, (char) 4), String.class, cls, cls).invoke(null, "@XN`WKHXHF\u0001CNLKA>NBGEuIMC7p3>22kFG", (char) 201, (char) 5), String.valueOf(intExtra));
                                        return strArr;
                                    } catch (InvocationTargetException e4) {
                                        throw e4.getCause();
                                    }
                                }
                                if (intExtra == 0 || strM6817b0419041904190419.contains(kkkmkk.kmkmkk.MOBILE.getValue())) {
                                    int i2 = f2242b044A044A044A;
                                    if ((i2 * (m6818b041904190419() + i2)) % f2244b044A044A044A != 0) {
                                        f2242b044A044A044A = m6826b04190419();
                                        f2246b044A044A = m6826b04190419();
                                    }
                                    strArr[3] = kkkmkk.kmkmkk.CELLULAR.getValue();
                                    return strArr;
                                }
                                if (intExtra != 1 && !strM6817b0419041904190419.contains(kkkmkk.kmkmkk.WIFI.getValue())) {
                                    if (intExtra == 7 || strM6817b0419041904190419.contains(kkkmkk.kmkmkk.BLUETOOTH.getValue())) {
                                        strArr[3] = kkkmkk.kmkmkk.BLUETOOTH.getValue();
                                        return strArr;
                                    }
                                    if (intExtra == 9 || strM6817b0419041904190419.contains(kkkmkk.kmkmkk.ETHERNET.getValue())) {
                                        strArr[3] = kkkmkk.kmkmkk.ETHERNET.getValue();
                                        return strArr;
                                    }
                                    try {
                                        kkmkkk.i(f2245b044A044A, (String) gdddgd.class.getMethod(wjjjjj.m6267b043704370437("\u0002ˮ˭LON]˨˧FIHWˢ", (char) 197, (char) 153, (char) 2), String.class, cls, cls, cls).invoke(null, "t\r\u0003\u0015\f\u007f|\r|z5w\u0003\u0001\u007fur\u0003v{y*}\u0002wk%\u007f\u0001", (char) 197, (char) 153, (char) 2), strM6817b0419041904190419);
                                        strArr[3] = strM6817b0419041904190419;
                                        return strArr;
                                    } catch (InvocationTargetException e5) {
                                        throw e5.getCause();
                                    }
                                }
                                strArr[3] = kkkmkk.kmkmkk.WIFI.getValue();
                                String strM6828b04190419 = networkInfo == null ? null : m6828b04190419(networkInfo.getExtraInfo());
                                try {
                                    String strM6814b04190419041904190419 = m6814b04190419041904190419((String) extras.get((String) gdddgd.class.getMethod(wjjjjj.m6266b043704370437("p͛͜;>=L͖͕587F͐", 'x', (char) 5), String.class, cls, cls, cls).invoke(null, "N`aXT", (char) 152, (char) 209, (char) 3)));
                                    if (strM6814b04190419041904190419 != null) {
                                        strArr[0] = strM6814b04190419041904190419;
                                    }
                                    if (strM6828b04190419 != null) {
                                        strArr[1] = strM6828b04190419;
                                        return strArr;
                                    }
                                } catch (InvocationTargetException e6) {
                                    throw e6.getCause();
                                }
                            } catch (Exception e7) {
                                throw e7;
                            }
                        } catch (InvocationTargetException e8) {
                            throw e8.getCause();
                        }
                    }
                    return strArr;
                } catch (InvocationTargetException e9) {
                    throw e9.getCause();
                }
            } catch (InvocationTargetException e10) {
                throw e10.getCause();
            }
        } catch (Exception e11) {
            throw e11;
        }
    }

    /* JADX INFO: renamed from: bЙ0419ЙЙ04190419, reason: contains not printable characters */
    private static WifiManager m6824b041904190419(Context context) throws Exception {
        Context applicationContext = context.getApplicationContext();
        String strM6266b043704370437 = wjjjjj.m6266b043704370437("(Вsvu\u0005ЍЌЋlon}І", (char) 29, (char) 5);
        Class cls = Character.TYPE;
        try {
            Object systemService = applicationContext.getSystemService((String) gdddgd.class.getMethod(strM6266b043704370437, String.class, cls, cls).invoke(null, "\u0006vrt", 'x', (char) 5));
            if (systemService != null) {
                int i = f2242b044A044A044A;
                if (((f2243b044A044A044A + i) * i) % f2244b044A044A044A != f2246b044A044A) {
                    f2242b044A044A044A = 32;
                    int iM6826b04190419 = m6826b04190419();
                    int i2 = f2242b044A044A044A;
                    if (((f2243b044A044A044A + i2) * i2) % f2244b044A044A044A != f2246b044A044A) {
                        f2242b044A044A044A = 49;
                        f2246b044A044A = 27;
                    }
                    f2246b044A044A = iM6826b04190419;
                }
                if (systemService instanceof WifiManager) {
                    return (WifiManager) systemService;
                }
            }
            return null;
        } catch (InvocationTargetException e) {
            throw e.getCause();
        } catch (Exception e2) {
            throw e2;
        }
    }

    /* JADX INFO: renamed from: bЙЙ04190419Й0419, reason: contains not printable characters */
    public static kkkmkk m6825b041904190419(Context context) throws Throwable {
        int dataState;
        kkkmkk kkkmkkVar = new kkkmkk();
        boolean zM6293b041904190419 = kkkmkkVar.m6293b041904190419(kmmkkk.m6567b041D041D041D041D().m6604b041D041D041D());
        Class cls = Character.TYPE;
        if (!zM6293b041904190419 && !kkkmkkVar.m6293b041904190419(m6821b0419041904190419(context))) {
            if (!kkkmkkVar.m6293b041904190419(m6816b0419041904190419(context))) {
                kkkmkkVar.m6293b041904190419(m6823b041904190419(context));
            }
            if (kkkmkkVar.m6291b04190419041904190419() == null) {
                try {
                    if (xxxxkk.kxkkkx.m6999b04350435()) {
                        try {
                            try {
                                Object systemService = context.getSystemService((String) gdddgd.class.getMethod(wjjjjj.m6267b043704370437("QԻ!&'8ՀՁՂ(-.?Շ", Typography.copyright, 'D', (char) 3), String.class, cls, cls).invoke(null, "mfnnf", (char) 251, (char) 0));
                                if (systemService != null && (systemService instanceof TelephonyManager) && ((dataState = ((TelephonyManager) systemService).getDataState()) == 2 || dataState == 1 || dataState == 3)) {
                                    kkkmkkVar.m6299b04190419(kkkmkk.kmkmkk.CELLULAR.getValue());
                                }
                            } catch (InvocationTargetException e) {
                                throw e.getCause();
                            }
                        } catch (SecurityException e2) {
                            try {
                                kkmkkk.mkmkkk.d(f2245b044A044A, (String) gdddgd.class.getMethod(wjjjjj.m6267b043704370437(",Ηwzy\tΒΑΐpsr\u0002\u038b", (char) 27, (char) 154, (char) 2), String.class, cls, cls).invoke(null, "Qpcq sgiyxk'o{ky\u0001v|v0\u0002w\u0006\u0002~\n\u000b\u0002\t\t;\u0018\u001b", (char) 252, (char) 1), e2.toString());
                                try {
                                    xkxkkx.m6899b04280428((String) gdddgd.class.getMethod(wjjjjj.m6267b043704370437("xӣӤINO`өӪOTUfӯ", '\n', (char) 139, (char) 3), String.class, cls, cls, cls).invoke(null, ":175+", (char) 27, (char) 154, (char) 2));
                                } catch (InvocationTargetException e3) {
                                    throw e3.getCause();
                                }
                            } catch (InvocationTargetException e4) {
                                throw e4.getCause();
                            }
                        } catch (Exception e5) {
                            kkmkkk.i(f2245b044A044A, e5.toString());
                        }
                        kkkmkkVar.m6302b0419();
                    }
                } catch (Throwable th) {
                    kkkmkkVar.m6302b0419();
                    throw th;
                }
            }
        }
        kkkmkkVar.m6296b04190419(m6820b041904190419(context, kkkmkkVar.m6301b04190419()));
        String str = f2245b044A044A;
        StringBuilder sb = new StringBuilder();
        try {
            sb.append((String) gdddgd.class.getMethod(wjjjjj.m6266b043704370437("Lже\u0017\u001a\u0019(аЯ\u0011\u0014\u0013\"Ъ", (char) 11, (char) 5), String.class, cls, cls, cls).invoke(null, "d|\r\u0011\n\u000e\b=g\u000e\u0007\u0011BKj\u000f\u0015\t\u0015I!\r\u0019#\u0014#YQt\u0007\b~zqX", '\n', (char) 139, (char) 3));
            sb.append(kkkmkkVar.m6301b04190419());
            try {
                sb.append((String) gdddgd.class.getMethod(wjjjjj.m6267b043704370437("Aʮ\r\u0010\u000f\u001eʩʨʧ\u0006\t\b\u0017ʢ", (char) 198, (char) 216, (char) 2), String.class, cls, cls).invoke(null, "9mneaX?", (char) 203, (char) 1));
                sb.append(kkkmkkVar.m6297b0419041904190419());
                try {
                    sb.append((String) gdddgd.class.getMethod(wjjjjj.m6266b043704370437("{פKPQbשת\u05ebRWXiװ", (char) 203, (char) 1), String.class, cls, cls).invoke(null, "\n;;:/\u001f\u0004", (char) 11, (char) 5));
                    sb.append(kkkmkkVar.m6300b041904190419());
                    int i = f2242b044A044A044A;
                    if (((f2243b044A044A044A + i) * i) % m6822b041904190419() != f2246b044A044A) {
                        f2242b044A044A044A = m6826b04190419();
                        f2246b044A044A = m6826b04190419();
                    }
                    try {
                        sb.append((String) gdddgd.class.getMethod(wjjjjj.m6266b043704370437("gאב8=>Oזח>CDUל", (char) 193, (char) 1), String.class, cls, cls, cls).invoke(null, "~2VL@\u0014x", (char) 198, (char) 216, (char) 2));
                        int i2 = f2242b044A044A044A;
                        if (((f2243b044A044A044A + i2) * i2) % f2244b044A044A044A != f2246b044A044A) {
                            f2242b044A044A044A = m6826b04190419();
                            f2246b044A044A = 85;
                        }
                        sb.append(kkkmkkVar.m6291b04190419041904190419());
                        kkmkkk.mkmkkk.d(str, sb.toString());
                        return kkkmkkVar;
                    } catch (InvocationTargetException e6) {
                        throw e6.getCause();
                    }
                } catch (InvocationTargetException e7) {
                    throw e7.getCause();
                }
            } catch (InvocationTargetException e8) {
                throw e8.getCause();
            }
        } catch (InvocationTargetException e9) {
            throw e9.getCause();
        }
    }

    /* JADX INFO: renamed from: bЙЙ0419ЙЙ0419, reason: contains not printable characters */
    public static int m6826b04190419() {
        return 3;
    }

    /* JADX INFO: renamed from: bЙЙЙ0419Й0419, reason: contains not printable characters */
    public static String m6827b04190419(String str) throws Exception {
        if (mkmmkm.m6774b042F042F042F(str)) {
            return null;
        }
        String strTrim = str.trim();
        int i = f2242b044A044A044A;
        if (((f2243b044A044A044A + i) * i) % f2244b044A044A044A != m6815b0419041904190419()) {
            f2242b044A044A044A = 86;
            f2246b044A044A = m6826b04190419();
        }
        if (mkmmkm.m6774b042F042F042F(strTrim)) {
            return null;
        }
        String lowerCase = strTrim.toLowerCase(Locale.US);
        String strM6266b043704370437 = wjjjjj.m6266b043704370437("fђѓ7<=Nјљ=BCTў", (char) 4, (char) 0);
        Class cls = Character.TYPE;
        try {
            try {
                if (lowerCase.startsWith((String) gdddgd.class.getMethod(strM6266b043704370437, String.class, cls, cls, cls).invoke(null, "8<2&", (char) 14, (char) 208, (char) 1))) {
                    int i2 = f2242b044A044A044A;
                    if (((f2243b044A044A044A + i2) * i2) % f2244b044A044A044A != f2246b044A044A) {
                        f2242b044A044A044A = m6826b04190419();
                        f2246b044A044A = 32;
                    }
                    try {
                        lowerCase = lowerCase.replaceFirst((String) gdddgd.class.getMethod(wjjjjj.m6266b043704370437("\u0018ЂcfetϽϼϻ\\_^m϶", '%', (char) 5), String.class, cls, cls).invoke(null, "\u0004\b}q", 'z', (char) 3), "");
                    } catch (InvocationTargetException e) {
                        throw e.getCause();
                    }
                }
                try {
                    try {
                        try {
                            return lowerCase.replaceAll((String) gdddgd.class.getMethod(wjjjjj.m6266b043704370437("\u0013ʀ^a`oɻɺɹWZYhɴ", (char) 230, (char) 5), String.class, cls, cls).invoke(null, "c", (char) 4, (char) 0), (String) gdddgd.class.getMethod(wjjjjj.m6266b043704370437("Xσ$'&5ξνμ\u001d \u001f.η", (char) 137, (char) 2), String.class, cls, cls).invoke(null, CoreConstants.Wrapper.Type.UNITY, '%', (char) 5)).trim();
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
                throw e5;
            }
        } catch (InvocationTargetException e6) {
            throw e6.getCause();
        }
    }

    /* JADX INFO: renamed from: bЙЙЙЙ04190419, reason: contains not printable characters */
    private static String m6828b04190419(String str) throws Exception {
        int i = f2242b044A044A044A;
        if ((i * (f2243b044A044A044A + i)) % f2244b044A044A044A != 0) {
            f2242b044A044A044A = 58;
            f2246b044A044A = 18;
        }
        if (str != null) {
            String strM6267b043704370437 = wjjjjj.m6267b043704370437("jϗ:?@QϜϝϞAFGXϣ", 'Q', (char) 200, (char) 0);
            Class cls = Character.TYPE;
            try {
                if (!str.contains((String) gdddgd.class.getMethod(strM6267b043704370437, String.class, cls, cls).invoke(null, "&\u001e\u001a\u001c\u001c#\u0019I\u001c\u001b\u0010\n", (char) 230, (char) 5)) && str.length() >= 1) {
                    int i2 = f2242b044A044A044A;
                    if (((f2243b044A044A044A + i2) * i2) % f2244b044A044A044A != f2246b044A044A) {
                        f2242b044A044A044A = m6826b04190419();
                        f2246b044A044A = m6826b04190419();
                    }
                    if (str.charAt(0) == '\"') {
                        str = str.substring(1);
                    }
                    if (str.length() >= 1 && str.charAt(str.length() - 1) == '\"') {
                        str = str.substring(0, str.length() - 1);
                    }
                    if (str.isEmpty()) {
                        return null;
                    }
                    return mkmmkm.m6767b042F042F(str);
                }
            } catch (InvocationTargetException e) {
                throw e.getCause();
            } catch (Exception e2) {
                throw e2;
            }
        }
        return null;
    }
}
