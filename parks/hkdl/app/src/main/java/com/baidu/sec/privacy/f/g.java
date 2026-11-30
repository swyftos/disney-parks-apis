package com.baidu.sec.privacy.f;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public class g {
    public static String a(String str, String str2) {
        try {
            Class clsA = com.baidu.sec.privacy.b.b.a(com.baidu.sec.privacy.b.b.a()).a(g.class.getClassLoader(), "android.os.SystemProperties");
            return clsA == null ? str2 : (String) clsA.getMethod("get", String.class).invoke(clsA, str);
        } catch (Throwable th2) {
            c.a(th2);
            return str2;
        }
    }
}
