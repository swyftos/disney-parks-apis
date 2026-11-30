package com.baidu.sec.privacy.d;

import android.content.Context;
import android.content.SharedPreferences;
import com.baidu.mshield.ac.F;
import com.baidu.sec.privacy.f.c;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public class b {
    public static boolean a = false;
    public static String b = "";
    public static String c = "";

    public static boolean a() {
        try {
            SharedPreferences sharedPreferencesC = c();
            if (sharedPreferencesC == null) {
                sharedPreferencesC = com.baidu.sec.privacy.b.b.a().getSharedPreferences("leroadcfg", 0);
            }
            return sharedPreferencesC.getBoolean("s_a_pl", false);
        } catch (Throwable th2) {
            c.a(th2);
            return false;
        }
    }

    public static boolean b(String str) {
        try {
            if (a) {
                return true;
            }
            if (com.baidu.sec.privacy.b.b.d()) {
                com.baidu.sec.privacy.c cVarC = com.baidu.sec.privacy.b.b.c();
                if (cVarC != null) {
                    a = cVarC.a();
                }
                return a;
            }
            com.baidu.sec.privacy.a aVarB = com.baidu.sec.privacy.b.b.b();
            if (aVarB != null) {
                boolean zA = aVarB.a();
                a = zA;
                return zA;
            }
            try {
                Class<?> cls = Class.forName("com.baidu." + str + ".ac.F");
                Method method = null;
                Object objInvoke = cls.getDeclaredMethod("getInstance", null).invoke(cls, null);
                for (Method method2 : Class.forName("com.baidu." + str + ".ac.FI").getDeclaredMethods()) {
                    if ("cp".equals(method2.getName())) {
                        method = method2;
                        break;
                    }
                }
                if (method == null) {
                    a = a();
                } else {
                    a = ((Boolean) method.invoke(objInvoke, com.baidu.sec.privacy.b.b.a())).booleanValue();
                }
            } catch (Throwable unused) {
                a = a();
            }
        } catch (Throwable th2) {
            c.a(th2);
        }
        return a;
    }

    public static SharedPreferences c() {
        return a("getPlatformSharedSharedPreferences");
    }

    public static String a(String str, SharedPreferences.OnSharedPreferenceChangeListener onSharedPreferenceChangeListener) {
        try {
            SharedPreferences sharedPreferencesB = b();
            if (sharedPreferencesB == null) {
                sharedPreferencesB = com.baidu.sec.privacy.b.b.a().getSharedPreferences(c, 0);
            }
            sharedPreferencesB.registerOnSharedPreferenceChangeListener(onSharedPreferenceChangeListener);
            return sharedPreferencesB.getString(b, "");
        } catch (Throwable th2) {
            c.a(th2);
            return "";
        }
    }

    public static void a(String str, boolean z, com.baidu.sec.privacy.c cVar) {
        try {
            if (z) {
                if (cVar == null) {
                    return;
                }
                c = cVar.b();
                b = cVar.c();
                return;
            }
            if ("sofire".equals(str)) {
                str = "";
            }
            c = "leroad" + str + "cfg";
            b = "p_s_p_c";
        } catch (Throwable th2) {
            c.a(th2);
        }
    }

    public static SharedPreferences a(String str) {
        try {
            return (SharedPreferences) F.class.getDeclaredMethod(str, Context.class).invoke(F.class.getDeclaredMethod("getInstance", null).invoke(F.class, null), com.baidu.sec.privacy.b.b.a());
        } catch (Throwable th2) {
            c.a(th2);
            return null;
        }
    }

    public static SharedPreferences b() {
        return a("getPlatformPrivateSharedPreferences");
    }
}
