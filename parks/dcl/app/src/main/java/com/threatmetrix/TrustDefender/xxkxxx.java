package com.threatmetrix.TrustDefender;

import android.annotation.TargetApi;
import android.content.Context;
import android.telephony.SubscriptionInfo;
import android.telephony.SubscriptionManager;
import com.couchbase.lite.internal.core.C4Replicator;
import com.threatmetrix.TrustDefender.internal.gdddgd;
import com.threatmetrix.TrustDefender.internal.wjjjjj;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.text.Typography;
import org.bouncycastle.pqc.math.linearalgebra.Matrix;

/* JADX INFO: loaded from: classes6.dex */
public class xxkxxx {

    /* JADX INFO: renamed from: b041B041B041BЛ041BЛ, reason: contains not printable characters */
    private static final String f2411b041B041B041B041B;

    /* JADX INFO: renamed from: b041B041BЛ041B041BЛ, reason: contains not printable characters */
    public static int f2412b041B041B041B041B = 2;

    /* JADX INFO: renamed from: b041BЛЛ041B041BЛ, reason: contains not printable characters */
    public static int f2413b041B041B041B = 0;

    /* JADX INFO: renamed from: bЛ041BЛ041B041BЛ, reason: contains not printable characters */
    public static int f2414b041B041B041B = 1;

    /* JADX INFO: renamed from: bЛЛЛ041B041BЛ, reason: contains not printable characters */
    public static int f2415b041B041B = 62;

    static {
        String strM6355b041D041D041D = kkmkkk.m6355b041D041D041D(xxkxxx.class);
        int i = f2415b041B041B;
        int i2 = f2414b041B041B041B;
        int i3 = i * (i + i2);
        int i4 = f2412b041B041B041B041B;
        if (i3 % i4 != 0) {
            f2415b041B041B = 58;
            if (((i2 + 58) * 58) % i4 != f2413b041B041B041B) {
                f2415b041B041B = m6928b04130413();
                f2413b041B041B041B = 38;
            }
            f2413b041B041B041B = m6928b04130413();
        }
        f2411b041B041B041B041B = strM6355b041D041D041D;
    }

    /* JADX INFO: renamed from: b04130413ГГГ0413, reason: contains not printable characters */
    public static int m6927b041304130413() {
        return 1;
    }

    /* JADX INFO: renamed from: b0413ГГГГ0413, reason: contains not printable characters */
    public static int m6928b04130413() {
        return 96;
    }

    /* JADX INFO: renamed from: bГ0413ГГГ0413, reason: contains not printable characters */
    public static int m6929b04130413() {
        return 2;
    }

    @TargetApi(22)
    /* JADX INFO: renamed from: bГГ0413ГГ0413, reason: contains not printable characters */
    public static Map<String, String> m6930b04130413(Context context) throws Throwable {
        Object objM6135b041304130413041304130413;
        char c;
        Character ch;
        String str;
        Object objInvoke;
        Class cls = Character.TYPE;
        Character ch2 = (char) 0;
        char c2 = 2;
        HashMap map = new HashMap();
        if (xxxxkk.xkkkxk.kxkkxk.f2578b04180418041804180418 >= 22 && xxxxkk.kxkkkx.m6995b043504350435()) {
            ArrayList arrayList = new ArrayList();
            SubscriptionManager subscriptionManagerFrom = SubscriptionManager.from(context);
            if (subscriptionManagerFrom != null) {
                try {
                    List<SubscriptionInfo> activeSubscriptionInfoList = subscriptionManagerFrom.getActiveSubscriptionInfoList();
                    char c3 = 'A';
                    if (activeSubscriptionInfoList != null && activeSubscriptionInfoList.size() > 0) {
                        for (SubscriptionInfo subscriptionInfo : activeSubscriptionInfoList) {
                            int simSlotIndex = subscriptionInfo.getSimSlotIndex();
                            String string = subscriptionInfo.getCarrierName().toString();
                            StringBuilder sb = new StringBuilder();
                            Character ch3 = ch2;
                            SubscriptionManager subscriptionManager = subscriptionManagerFrom;
                            try {
                                sb.append((String) gdddgd.class.getMethod(wjjjjj.m6266b043704370437("\"\u038dΌlon}·Άfihw\u0381", (char) 191, c2), String.class, cls, cls, cls).invoke(null, "\u0010\u001a\f", (char) 145, 'A', (char) 2));
                                sb.append(simSlotIndex);
                                mkmmkm.m6769b042F042F(string, sb.toString(), map);
                                int i = f2415b041B041B;
                                if (((f2414b041B041B041B + i) * i) % m6929b04130413() != f2413b041B041B041B) {
                                    f2415b041B041B = 35;
                                    f2413b041B041B041B = 43;
                                }
                                String string2 = subscriptionInfo.getDisplayName().toString();
                                StringBuilder sb2 = new StringBuilder();
                                try {
                                    sb2.append((String) gdddgd.class.getMethod(wjjjjj.m6266b043704370437("\\Ն,12CՋՌՍ389JՒ", (char) 248, (char) 0), String.class, cls, cls).invoke(null, "\r\u0016\b", (char) 214, (char) 2));
                                    sb2.append(simSlotIndex);
                                    mkmmkm.m6769b042F042F(string2, sb2.toString(), map);
                                    int i2 = f2415b041B041B;
                                    if ((i2 * (f2414b041B041B041B + i2)) % f2412b041B041B041B041B != 0) {
                                        f2415b041B041B = m6928b04130413();
                                        f2413b041B041B041B = 22;
                                    }
                                    String strValueOf = String.valueOf(subscriptionInfo.getIccId());
                                    StringBuilder sb3 = new StringBuilder();
                                    ArrayList arrayList2 = arrayList;
                                    try {
                                        sb3.append((String) gdddgd.class.getMethod(wjjjjj.m6267b043704370437("`ϋ,/.=φυτ%('6ο", (char) 191, Typography.greater, (char) 1), String.class, cls, cls).invoke(null, "PQ@", 'I', (char) 4));
                                        sb3.append(simSlotIndex);
                                        mkmmkm.m6769b042F042F(strValueOf, sb3.toString(), map);
                                        String number = subscriptionInfo.getNumber();
                                        StringBuilder sb4 = new StringBuilder();
                                        try {
                                            sb4.append((String) gdddgd.class.getMethod(wjjjjj.m6267b043704370437("\u000b˷˶UXWf˱˰ORQ`˫", (char) 221, 'x', (char) 2), String.class, cls, cls, cls).invoke(null, "l^", (char) 191, Character.valueOf(Typography.greater), (char) 1));
                                            sb4.append(simSlotIndex);
                                            mkmmkm.m6769b042F042F(number, sb4.toString(), map);
                                            String countryIso = subscriptionInfo.getCountryIso();
                                            StringBuilder sb5 = new StringBuilder();
                                            try {
                                                sb5.append((String) gdddgd.class.getMethod(wjjjjj.m6266b043704370437("?ԩ\u000f\u0014\u0015&Ԯԯ\u0530\u0016\u001b\u001c-Ե", 'I', (char) 4), String.class, cls, cls).invoke(null, "li", (char) 186, (char) 5));
                                                sb5.append(simSlotIndex);
                                                mkmmkm.m6769b042F042F(countryIso, sb5.toString(), map);
                                                StringBuilder sb6 = new StringBuilder();
                                                try {
                                                    sb6.append((String) gdddgd.class.getMethod(wjjjjj.m6266b043704370437("3ȡȠ}\u0001\u007f\u000fțȚwzy\tȕ", (char) 185, (char) 3), String.class, cls, cls, cls).invoke(null, "\u001b\t", (char) 221, 'x', (char) 2));
                                                    sb6.append(simSlotIndex);
                                                    String string3 = sb6.toString();
                                                    if (subscriptionInfo.getDataRoaming() == 0) {
                                                        try {
                                                            objInvoke = gdddgd.class.getMethod(wjjjjj.m6266b043704370437("\u000bͶVYXgͱͰͯORQ`ͪ", (char) 214, (char) 2), String.class, cls, cls).invoke(null, "tx\u0002nnwom", 'o', (char) 2);
                                                        } catch (InvocationTargetException e) {
                                                            throw e.getCause();
                                                        }
                                                    } else {
                                                        try {
                                                            objInvoke = gdddgd.class.getMethod(wjjjjj.m6266b043704370437("k˘7:9H˓˒ˑ032Aˌ", (char) 186, (char) 5), String.class, cls, cls).invoke(null, "6>0091/", (char) 185, (char) 3);
                                                        } catch (InvocationTargetException e2) {
                                                            throw e2.getCause();
                                                        }
                                                    }
                                                    map.put(string3, (String) objInvoke);
                                                    arrayList2.add(subscriptionInfo.getIccId() + subscriptionInfo.getNumber());
                                                    arrayList = arrayList2;
                                                    ch2 = ch3;
                                                    subscriptionManagerFrom = subscriptionManager;
                                                    c2 = 2;
                                                } catch (InvocationTargetException e3) {
                                                    throw e3.getCause();
                                                }
                                            } catch (InvocationTargetException e4) {
                                                throw e4.getCause();
                                            }
                                        } catch (InvocationTargetException e5) {
                                            throw e5.getCause();
                                        }
                                    } catch (InvocationTargetException e6) {
                                        throw e6.getCause();
                                    }
                                } catch (InvocationTargetException e7) {
                                    throw e7.getCause();
                                }
                            } catch (InvocationTargetException e8) {
                                throw e8.getCause();
                            }
                        }
                    }
                    Character ch4 = ch2;
                    ArrayList arrayList3 = arrayList;
                    SubscriptionManager subscriptionManager2 = subscriptionManagerFrom;
                    char c4 = 145;
                    try {
                        Method methodM6134b04130413041304130413 = dggdgd.m6134b04130413041304130413(SubscriptionManager.class, (String) gdddgd.class.getMethod(wjjjjj.m6266b043704370437("&Ԑԑv{|\u000eԖԗ|\u0002\u0003\u0014Ԝ", (char) 194, (char) 0), String.class, cls, cls, cls).invoke(null, "\t\b\u0018e\u0012\u0013z\u001e\f\u001e\u000f\u001f\u0017\u001f$\u001a!!|#\u001c&\u0004\"-/", 'f', (char) 185, (char) 3), new Class[0]);
                        if (methodM6134b04130413041304130413 != null && (objM6135b041304130413041304130413 = dggdgd.m6135b041304130413041304130413(subscriptionManager2, methodM6134b04130413041304130413, new Object[0])) != null && (objM6135b041304130413041304130413 instanceof List)) {
                            List list = (List) objM6135b041304130413041304130413;
                            if (activeSubscriptionInfoList == null || activeSubscriptionInfoList.size() < list.size()) {
                                Iterator it = list.iterator();
                                int i3 = 0;
                                while (it.hasNext()) {
                                    SubscriptionInfo subscriptionInfo2 = (SubscriptionInfo) it.next();
                                    StringBuilder sb7 = new StringBuilder();
                                    String iccId = subscriptionInfo2.getIccId();
                                    int i4 = f2415b041B041B;
                                    if ((i4 * (m6927b041304130413() + i4)) % m6929b04130413() != 0) {
                                        f2415b041B041B = m6928b04130413();
                                        f2413b041B041B041B = 47;
                                    }
                                    sb7.append(iccId);
                                    sb7.append(subscriptionInfo2.getNumber());
                                    if (arrayList3.contains(sb7.toString())) {
                                        c = c4;
                                        ch = ch4;
                                    } else {
                                        String string4 = subscriptionInfo2.getCarrierName().toString();
                                        StringBuilder sb8 = new StringBuilder();
                                        try {
                                            sb8.append((String) gdddgd.class.getMethod(wjjjjj.m6266b043704370437("rϝ>A@OϘϗϖ7:9Hϑ", 'o', (char) 2), String.class, cls, cls).invoke(null, "y\u0004\u0004", (char) 232, (char) 2));
                                            sb8.append(i3);
                                            mkmmkm.m6769b042F042F(string4, sb8.toString(), map);
                                            String string5 = subscriptionInfo2.getDisplayName().toString();
                                            StringBuilder sb9 = new StringBuilder();
                                            try {
                                                sb9.append((String) gdddgd.class.getMethod(wjjjjj.m6267b043704370437("\u0004խծTYZkճմZ_`qչ", 'f', (char) 185, (char) 3), String.class, cls, cls, cls).invoke(null, "OZ\\", Character.valueOf(Typography.half), (char) 171, (char) 3));
                                                sb9.append(i3);
                                                mkmmkm.m6769b042F042F(string5, sb9.toString(), map);
                                                String strValueOf2 = String.valueOf(subscriptionInfo2.getIccId());
                                                StringBuilder sb10 = new StringBuilder();
                                                ch = ch4;
                                                try {
                                                    sb10.append((String) gdddgd.class.getMethod(wjjjjj.m6267b043704370437("3Ҟ\u0003\b\t\u001aңҤҥ\n\u000f\u0010!Ҫ", (char) 161, 'Q', (char) 0), String.class, cls, cls).invoke(null, "785", (char) 194, ch));
                                                    sb10.append(i3);
                                                    mkmmkm.m6769b042F042F(strValueOf2, sb10.toString(), map);
                                                    String number2 = subscriptionInfo2.getNumber();
                                                    StringBuilder sb11 = new StringBuilder();
                                                    c = c4;
                                                    try {
                                                        sb11.append((String) gdddgd.class.getMethod(wjjjjj.m6267b043704370437("\u000fͺZ]\\k͵ʹͳSVUdͮ", c, c3, (char) 2), String.class, cls, cls).invoke(null, "hj", (char) 248, ch));
                                                        sb11.append(i3);
                                                        mkmmkm.m6769b042F042F(number2, sb11.toString(), map);
                                                        String countryIso2 = subscriptionInfo2.getCountryIso();
                                                        StringBuilder sb12 = new StringBuilder();
                                                        try {
                                                            sb12.append((String) gdddgd.class.getMethod(wjjjjj.m6266b043704370437("/ʜʛy|{\u000bʖʕsvu\u0005ʐ", (char) 144, (char) 3), String.class, cls, cls, cls).invoke(null, "4A", (char) 161, 'Q', ch));
                                                            sb12.append(i3);
                                                            mkmmkm.m6769b042F042F(countryIso2, sb12.toString(), map);
                                                            StringBuilder sb13 = new StringBuilder();
                                                            try {
                                                                sb13.append((String) gdddgd.class.getMethod(wjjjjj.m6267b043704370437("Mֶ\u001d\"#4ֻּֽ$)*;ׂ", Typography.half, (char) 171, (char) 3), String.class, cls, cls).invoke(null, C4Replicator.WEBSOCKET_SCHEME, (char) 210, (char) 3));
                                                                sb13.append(i3);
                                                                String string6 = sb13.toString();
                                                                if (subscriptionInfo2.getDataRoaming() == 0) {
                                                                    try {
                                                                        str = (String) gdddgd.class.getMethod(wjjjjj.m6266b043704370437("xͤDGFU͟͞͝=@?N͘", (char) 232, (char) 2), String.class, cls, cls).invoke(null, "y\u007f\u000by{\u0007\u0001\u0001", (char) 201, (char) 1);
                                                                    } catch (InvocationTargetException e9) {
                                                                        throw e9.getCause();
                                                                    }
                                                                } else {
                                                                    try {
                                                                        str = (String) gdddgd.class.getMethod(wjjjjj.m6266b043704370437("gǖ365DǑǐǏ,/.=Ǌ", (char) 210, (char) 3), String.class, cls, cls).invoke(null, "\u0013\u001b\r\r\u0016\u000e\f", Character.valueOf(Matrix.MATRIX_TYPE_RANDOM_REGULAR), (char) 2);
                                                                    } catch (InvocationTargetException e10) {
                                                                        throw e10.getCause();
                                                                    }
                                                                }
                                                                map.put(string6, str);
                                                                i3++;
                                                            } catch (InvocationTargetException e11) {
                                                                throw e11.getCause();
                                                            }
                                                        } catch (InvocationTargetException e12) {
                                                            throw e12.getCause();
                                                        }
                                                    } catch (InvocationTargetException e13) {
                                                        throw e13.getCause();
                                                    }
                                                } catch (InvocationTargetException e14) {
                                                    throw e14.getCause();
                                                }
                                            } catch (InvocationTargetException e15) {
                                                throw e15.getCause();
                                            }
                                        } catch (InvocationTargetException e16) {
                                            throw e16.getCause();
                                        }
                                    }
                                    ch4 = ch;
                                    c4 = c;
                                    it = it;
                                    arrayList3 = arrayList3;
                                    c3 = 'A';
                                }
                            }
                        }
                    } catch (InvocationTargetException e17) {
                        throw e17.getCause();
                    }
                } catch (SecurityException e18) {
                    try {
                        kkmkkk.mkmkkk.d(f2411b041B041B041B041B, (String) gdddgd.class.getMethod(wjjjjj.m6266b043704370437("wנסHMN_צקNSTe\u05ec", (char) 201, (char) 1), String.class, cls, cls, cls).invoke(null, "\u000f,\u001d)U'\u0019\u0019'$\u0015N\u0015\u001f\r\u0019\u001e\u0012\u0016\u000eE\u0015\t\u0015\u000f\n\u0013\u0012\u0007\f\n:\u0015\u0016", 'F', (char) 254, (char) 2), e18.toString());
                        xkxkkx.m6903b0428(e18);
                    } catch (InvocationTargetException e19) {
                        throw e19.getCause();
                    }
                } catch (Exception e20) {
                    kkmkkk.i(f2411b041B041B041B041B, e20.toString());
                }
            }
        }
        return map;
    }
}
