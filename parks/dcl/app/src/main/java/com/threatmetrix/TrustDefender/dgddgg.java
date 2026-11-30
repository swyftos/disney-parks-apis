package com.threatmetrix.TrustDefender;

import com.adobe.marketing.mobile.internal.CoreConstants;
import com.threatmetrix.TrustDefender.internal.gdddgd;
import com.threatmetrix.TrustDefender.internal.wjjjjj;
import java.lang.reflect.InvocationTargetException;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Hashtable;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes6.dex */
public class dgddgg {

    /* JADX INFO: renamed from: b0434043404340434дд, reason: contains not printable characters */
    private static final String f1201b0434043404340434 = kkmkkk.m6355b041D041D041D(dgddgg.class);

    /* JADX INFO: renamed from: b043404340434д0434д, reason: contains not printable characters */
    public static int f1202b0434043404340434 = 2;

    /* JADX INFO: renamed from: b04340434дд0434д, reason: contains not printable characters */
    private static volatile int f1203b043404340434 = 0;

    /* JADX INFO: renamed from: b0434д0434д0434д, reason: contains not printable characters */
    public static int f1204b043404340434 = 72;

    /* JADX INFO: renamed from: b0434ддд0434д, reason: contains not printable characters */
    private static final int f1205b04340434 = 1000;

    /* JADX INFO: renamed from: bд04340434д0434д, reason: contains not printable characters */
    public static int f1206b043404340434 = 1;

    /* JADX INFO: renamed from: bд0434дд0434д, reason: contains not printable characters */
    private static final boolean f1207b04340434 = false;

    /* JADX INFO: renamed from: bддд04340434д, reason: contains not printable characters */
    public static int f1208b04340434;

    /* JADX INFO: renamed from: bдддд0434д, reason: contains not printable characters */
    private static final Hashtable<String, Long> f1209b0434;

    /* JADX INFO: renamed from: bдд0434д0434д, reason: contains not printable characters */
    private long f1210b04340434 = xxxxkk.xkkkkx.m7024b04350435();

    static {
        Hashtable<String, Long> hashtable = new Hashtable<>();
        int i = f1204b043404340434;
        if ((i * (f1206b043404340434 + i)) % f1202b0434043404340434 != 0) {
            f1204b043404340434 = m6091b044B044B044B044B();
            f1208b04340434 = m6091b044B044B044B044B();
        }
        f1209b0434 = hashtable;
        f1203b043404340434 = 0;
    }

    /* JADX INFO: renamed from: b044B044Bы044B044Bы044B, reason: contains not printable characters */
    public static void m6089b044B044B044B044B044B() {
        f1209b0434.clear();
        int i = f1204b043404340434;
        if ((i * (f1206b043404340434 + i)) % f1202b0434043404340434 != 0) {
            f1204b043404340434 = m6091b044B044B044B044B();
            f1208b04340434 = 4;
        }
    }

    /* JADX INFO: renamed from: b044Bы044B044B044Bы044B, reason: contains not printable characters */
    public static String m6090b044B044B044B044B044B(long j) {
        Character ch = (char) 1;
        long jM7024b04350435 = xxxxkk.xkkkkx.m7024b04350435() - j;
        if (f1203b043404340434 <= 0 || jM7024b04350435 <= TimeUnit.MILLISECONDS.convert(f1203b043404340434, TimeUnit.SECONDS)) {
            int i = f1204b043404340434;
            if ((i * (f1206b043404340434 + i)) % f1202b0434043404340434 != 0) {
                f1204b043404340434 = 31;
                f1208b04340434 = 43;
            }
            return null;
        }
        ArrayList arrayList = new ArrayList(f1209b0434.entrySet());
        int i2 = f1204b043404340434;
        if ((i2 * (f1206b043404340434 + i2)) % f1202b0434043404340434 != 0) {
            f1204b043404340434 = m6091b044B044B044B044B();
            f1208b04340434 = 15;
        }
        Collections.sort(arrayList, new Comparator<Map.Entry<String, Long>>() { // from class: com.threatmetrix.TrustDefender.dgddgg.2

            /* JADX INFO: renamed from: b04340434д04340434д, reason: contains not printable characters */
            public static int f1211b0434043404340434 = 2;

            /* JADX INFO: renamed from: b0434дд04340434д, reason: contains not printable characters */
            public static int f1212b043404340434 = 19;

            /* JADX INFO: renamed from: bд0434д04340434д, reason: contains not printable characters */
            public static int f1213b043404340434 = 1;

            /* JADX INFO: renamed from: b044B044B044Bы044Bы044B, reason: contains not printable characters */
            public static int m6095b044B044B044B044B044B() {
                return 43;
            }

            @Override // java.util.Comparator
            public /* bridge */ /* synthetic */ int compare(Map.Entry<String, Long> entry, Map.Entry<String, Long> entry2) {
                int i3 = f1212b043404340434;
                if ((i3 * (f1213b043404340434 + i3)) % f1211b0434043404340434 != 0) {
                    f1212b043404340434 = 47;
                    int iM6095b044B044B044B044B044B = m6095b044B044B044B044B044B();
                    int i4 = f1212b043404340434;
                    if ((i4 * (f1213b043404340434 + i4)) % f1211b0434043404340434 != 0) {
                        f1212b043404340434 = m6095b044B044B044B044B044B();
                        f1213b043404340434 = m6095b044B044B044B044B044B();
                    }
                    f1213b043404340434 = iM6095b044B044B044B044B044B;
                }
                return compare2(entry, entry2);
            }

            /* JADX INFO: renamed from: compare, reason: avoid collision after fix types in other method */
            public int compare2(Map.Entry<String, Long> entry, Map.Entry<String, Long> entry2) {
                int i3 = f1212b043404340434;
                if ((i3 * (f1213b043404340434 + i3)) % f1211b0434043404340434 != 0) {
                    f1212b043404340434 = 74;
                    f1213b043404340434 = m6095b044B044B044B044B044B();
                }
                int i4 = f1212b043404340434;
                if ((i4 * (f1213b043404340434 + i4)) % f1211b0434043404340434 != 0) {
                    f1212b043404340434 = 2;
                    f1213b043404340434 = m6095b044B044B044B044B044B();
                }
                return entry2.getValue().compareTo(entry.getValue());
            }
        });
        String strM6266b043704370437 = wjjjjj.m6266b043704370437("LԶ\u001c!\"3ԻԼԽ#():Ղ", 't', (char) 1);
        Class cls = Character.TYPE;
        try {
            try {
                DecimalFormat decimalFormat = new DecimalFormat((String) gdddgd.class.getMethod(strM6266b043704370437, String.class, cls, cls).invoke(null, "\r\u0019\u000f\u0010\u0011", 't', ch));
                StringBuilder sb = new StringBuilder();
                char c = 3;
                try {
                    sb.append(String.format((String) gdddgd.class.getMethod(wjjjjj.m6266b043704370437("\u0001ѬѭQVWhѲѳW\\]nѸ", (char) 15, (char) 1), String.class, cls, cls, cls).invoke(null, "kl3\u001fn7", (char) 20, 'b', (char) 3), decimalFormat.format(jM7024b04350435 / 1000.0d)));
                    Iterator it = arrayList.iterator();
                    int i3 = 0;
                    while (it.hasNext()) {
                        Map.Entry entry = (Map.Entry) it.next();
                        String str = (String) entry.getKey();
                        Long l = (Long) entry.getValue();
                        try {
                            try {
                                String[] strArrSplit = str.split((String) gdddgd.class.getMethod(wjjjjj.m6266b043704370437("\u0016\u0381adcrͼͻͺZ]\\k͵", (char) 203, (char) 2), String.class, cls, cls).invoke(null, CoreConstants.Wrapper.Type.XAMARIN, (char) 15, ch));
                                try {
                                    String str2 = (String) gdddgd.class.getMethod(wjjjjj.m6267b043704370437("Yӄ)./@ӉӊӋ056GӐ", (char) 20, 'b', c), String.class, cls, cls).invoke(null, "X&kU#i", (char) 203, (char) 2);
                                    String str3 = strArrSplit[strArrSplit.length - 1];
                                    double dDoubleValue = l.doubleValue();
                                    Iterator it2 = it;
                                    Character ch2 = ch;
                                    sb.append(String.format(str2, str3, decimalFormat.format(dDoubleValue / 1000.0d)));
                                    i3++;
                                    if (i3 >= 10) {
                                        break;
                                    }
                                    ch = ch2;
                                    it = it2;
                                    c = 3;
                                } catch (InvocationTargetException e) {
                                    throw e.getCause();
                                }
                            } catch (Exception e2) {
                                throw e2;
                            }
                        } catch (InvocationTargetException e3) {
                            throw e3.getCause();
                        }
                    }
                    return sb.toString();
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

    /* JADX INFO: renamed from: b044Bыы044B044Bы044B, reason: contains not printable characters */
    public static int m6091b044B044B044B044B() {
        return 58;
    }

    /* JADX INFO: renamed from: bы044Bы044B044Bы044B, reason: contains not printable characters */
    public static int m6092b044B044B044B044B() {
        return 0;
    }

    /* JADX INFO: renamed from: bыы044B044B044Bы044B, reason: contains not printable characters */
    public static void m6093b044B044B044B044B(int i) {
        if (i > 0) {
            f1203b043404340434 = i;
        }
    }

    /* JADX INFO: renamed from: bыыы044B044Bы044B, reason: contains not printable characters */
    public void m6094b044B044B044B(String str, String str2) {
        int i = f1204b043404340434;
        if (((f1206b043404340434 + i) * i) % f1202b0434043404340434 != m6092b044B044B044B044B()) {
            f1204b043404340434 = m6091b044B044B044B044B();
            f1206b043404340434 = m6091b044B044B044B044B();
        }
        long jM7024b04350435 = xxxxkk.xkkkkx.m7024b04350435() - this.f1210b04340434;
        Hashtable<String, Long> hashtable = f1209b0434;
        Locale locale = Locale.getDefault();
        String strM6266b043704370437 = wjjjjj.m6266b043704370437("\u0007հV[\\mյնշ]bctռ", (char) 145, (char) 1);
        Class cls = Character.TYPE;
        try {
            String str3 = (String) gdddgd.class.getMethod(strM6266b043704370437, String.class, cls, cls).invoke(null, "IUY\fbN\u001eeQ!", (char) 145, (char) 1);
            int i2 = f1204b043404340434;
            if ((i2 * (f1206b043404340434 + i2)) % f1202b0434043404340434 != 0) {
                f1204b043404340434 = 13;
                f1206b043404340434 = m6091b044B044B044B044B();
            }
            hashtable.put(String.format(locale, str3, Integer.valueOf(hashtable.size()), str, str2), Long.valueOf(jM7024b04350435));
            this.f1210b04340434 = xxxxkk.xkkkkx.m7024b04350435();
        } catch (InvocationTargetException e) {
            throw e.getCause();
        }
    }
}
