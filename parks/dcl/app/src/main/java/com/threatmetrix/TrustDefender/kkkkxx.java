package com.threatmetrix.TrustDefender;

import com.threatmetrix.TrustDefender.internal.gdddgd;
import com.threatmetrix.TrustDefender.internal.wjjjjj;
import java.lang.reflect.InvocationTargetException;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public class kkkkxx extends HashMap<String, String> {

    /* JADX INFO: renamed from: bь044Cьььь, reason: contains not printable characters */
    private static final String f1504b044C;

    /* JADX INFO: renamed from: b044C044Cьььь, reason: contains not printable characters */
    private int f1505b044C044C = 0;

    /* JADX INFO: renamed from: bьь044Cььь, reason: contains not printable characters */
    private final HashMap<String, Integer> f1506b044C = new HashMap<>();

    static {
        int iM6274b042D042D042D = ((m6274b042D042D042D() + m6277b042D()) * m6274b042D042D042D()) % m6276b042D042D();
        m6275b042D042D();
        f1504b044C = kkmkkk.m6355b041D041D041D(kkkkxx.class);
        int i = 4;
        while (true) {
            try {
                i /= 0;
            } catch (Exception unused) {
                return;
            }
        }
    }

    /* JADX INFO: renamed from: b042D042D042DЭЭЭ, reason: contains not printable characters */
    public static int m6274b042D042D042D() {
        return 70;
    }

    /* JADX INFO: renamed from: b042DЭ042DЭЭЭ, reason: contains not printable characters */
    public static int m6275b042D042D() {
        return 0;
    }

    /* JADX INFO: renamed from: bЭ042D042DЭЭЭ, reason: contains not printable characters */
    public static int m6276b042D042D() {
        return 2;
    }

    /* JADX INFO: renamed from: bЭЭЭ042DЭЭ, reason: contains not printable characters */
    public static int m6277b042D() {
        return 1;
    }

    /* JADX INFO: renamed from: b042D042DЭ042DЭЭ, reason: contains not printable characters */
    public String m6278b042D042D042D() throws Throwable {
        StringBuilder sb = new StringBuilder();
        for (String str : keySet()) {
            String strSubstring = (String) get(str);
            int iM6274b042D042D042D = m6274b042D042D042D();
            int iM6277b042D = (iM6274b042D042D042D * (m6277b042D() + iM6274b042D042D042D)) % m6276b042D042D();
            if (strSubstring != null && !strSubstring.isEmpty()) {
                int length = sb.length();
                Class cls = Character.TYPE;
                if (length > 0) {
                    try {
                        sb.append((String) gdddgd.class.getMethod(wjjjjj.m6266b043704370437("yעףJOPaרשPUVg\u05ee", (char) 202, (char) 1), String.class, cls, cls, cls).invoke(null, "g", '?', (char) 128, (char) 1));
                    } catch (InvocationTargetException e) {
                        throw e.getCause();
                    }
                }
                sb.append(str);
                Integer num = this.f1506b044C.get(str);
                if (num != null && strSubstring.length() > num.intValue()) {
                    int iIntValue = num.intValue();
                    int iM6274b042D042D042D2 = m6274b042D042D042D();
                    int iM6277b042D2 = (iM6274b042D042D042D2 * (m6277b042D() + iM6274b042D042D042D2)) % m6276b042D042D();
                    strSubstring = strSubstring.substring(0, iIntValue);
                }
                if (num == null && this.f1505b044C044C != 0) {
                    int length2 = strSubstring.length();
                    int i = this.f1505b044C044C;
                    if (length2 > i) {
                        strSubstring = strSubstring.substring(0, i);
                    }
                }
                try {
                    sb.append((String) gdddgd.class.getMethod(wjjjjj.m6267b043704370437("Iδγ\u0014\u0017\u0016%ήέ\u000e\u0011\u0010\u001fΨ", 'I', 'O', (char) 2), String.class, cls, cls, cls).invoke(null, "5", (char) 25, (char) 144, (char) 1));
                    sb.append(mkmmkm.m6786b042F(strSubstring));
                } catch (InvocationTargetException e2) {
                    throw e2.getCause();
                }
            }
        }
        return sb.toString();
    }

    /* JADX INFO: renamed from: b042D042DЭЭЭЭ, reason: contains not printable characters */
    public kkkkxx m6279b042D042D(String str, String str2, boolean z) {
        if (z && mkmmkm.m6766b042F042F042F(str2)) {
            int iM6274b042D042D042D = m6274b042D042D042D();
            int iM6277b042D = (iM6274b042D042D042D * (m6277b042D() + iM6274b042D042D042D)) % m6276b042D042D();
            put(str, str2.toLowerCase(Locale.US));
            return this;
        }
        if (mkmmkm.m6766b042F042F042F(str2)) {
            put(str, str2);
            int iM6274b042D042D042D2 = ((m6274b042D042D042D() + m6277b042D()) * m6274b042D042D042D()) % m6276b042D042D();
            m6275b042D042D();
        }
        return this;
    }

    /* JADX INFO: renamed from: b042DЭЭ042DЭЭ, reason: contains not printable characters */
    public Integer m6280b042D042D(String str) {
        HashMap<String, Integer> map = this.f1506b044C;
        int iM6274b042D042D042D = ((m6274b042D042D042D() + m6277b042D()) * m6274b042D042D042D()) % m6276b042D042D();
        m6275b042D042D();
        return map.get(str);
    }

    /* JADX INFO: renamed from: b042DЭЭЭЭЭ, reason: contains not printable characters */
    public kkkkxx m6281b042D(String str, String str2) {
        int iM6274b042D042D042D = ((m6274b042D042D042D() + m6277b042D()) * m6274b042D042D042D()) % m6276b042D042D();
        m6275b042D042D();
        int iM6274b042D042D042D2 = ((m6274b042D042D042D() + m6277b042D()) * m6274b042D042D042D()) % m6276b042D042D();
        m6275b042D042D();
        m6279b042D042D(str, str2, false);
        return this;
    }

    /* JADX INFO: renamed from: bЭ042DЭ042DЭЭ, reason: contains not printable characters */
    public int m6282b042D042D() {
        return this.f1505b044C044C;
    }

    /* JADX INFO: renamed from: bЭ042DЭЭЭЭ, reason: contains not printable characters */
    public kkkkxx m6283b042D(String str, String str2, Integer num) {
        this.f1506b044C.put(str, num);
        int iM6274b042D042D042D = ((m6274b042D042D042D() + m6277b042D()) * m6274b042D042D042D()) % m6276b042D042D();
        m6275b042D042D();
        int iM6274b042D042D042D2 = ((m6274b042D042D042D() + m6277b042D()) * m6274b042D042D042D()) % m6276b042D042D();
        m6275b042D042D();
        m6279b042D042D(str, str2, false);
        return this;
    }

    /* JADX INFO: renamed from: bЭЭ042D042DЭЭ, reason: contains not printable characters */
    public void m6284b042D042D(int i) {
        this.f1505b044C044C = i;
        int iM6274b042D042D042D = ((m6274b042D042D042D() + m6277b042D()) * m6274b042D042D042D()) % m6276b042D042D();
        m6275b042D042D();
        while (true) {
            try {
                int[] iArr = new int[-1];
            } catch (Exception unused) {
                return;
            }
        }
    }

    /* JADX INFO: renamed from: bЭЭ042DЭЭЭ, reason: contains not printable characters */
    public kkkkxx m6285b042D(Map<String, String> map) {
        if (!(map instanceof kkkkxx)) {
            putAll(map);
            return this;
        }
        for (String str : map.keySet()) {
            Integer numM6280b042D042D = ((kkkkxx) map).m6280b042D042D(str);
            if (numM6280b042D042D != null) {
                m6283b042D(str, map.get(str), numM6280b042D042D);
                while (true) {
                    try {
                        int[] iArr = new int[-1];
                    } catch (Exception unused) {
                        while (true) {
                            try {
                                int[] iArr2 = new int[-1];
                            } catch (Exception unused2) {
                                try {
                                    throw null;
                                } catch (Exception unused3) {
                                    continue;
                                }
                            }
                        }
                    }
                }
            } else {
                m6281b042D(str, map.get(str));
            }
        }
        return this;
    }
}
