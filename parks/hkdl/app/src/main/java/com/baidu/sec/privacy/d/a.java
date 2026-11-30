package com.baidu.sec.privacy.d;

import android.content.SharedPreferences;
import android.text.TextUtils;
import com.baidu.sec.privacy.f.c;
import java.util.HashSet;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public class a {
    public static JSONObject a = null;
    public static boolean b = true;
    public static SharedPreferences c = null;
    public static SharedPreferences.Editor d = null;
    public static String e = "sofire";
    public static HashSet<Integer> f = new HashSet<>();
    public static HashSet<Integer> g = new HashSet<>();
    public static boolean h = true;
    public static SharedPreferences.OnSharedPreferenceChangeListener i = new SharedPreferencesOnSharedPreferenceChangeListenerC0128a();

    /* JADX INFO: renamed from: com.baidu.sec.privacy.d.a$a, reason: collision with other inner class name */
    public class SharedPreferencesOnSharedPreferenceChangeListenerC0128a implements SharedPreferences.OnSharedPreferenceChangeListener {

        /* JADX INFO: renamed from: com.baidu.sec.privacy.d.a$a$a, reason: collision with other inner class name */
        public class RunnableC0129a implements Runnable {
            public final /* synthetic */ SharedPreferences a;
            public final /* synthetic */ String b;

            public RunnableC0129a(SharedPreferencesOnSharedPreferenceChangeListenerC0128a sharedPreferencesOnSharedPreferenceChangeListenerC0128a, SharedPreferences sharedPreferences, String str) {
                this.a = sharedPreferences;
                this.b = str;
            }

            @Override // java.lang.Runnable
            public void run() {
                a.c(this.a.getString(this.b, ""));
            }
        }

        @Override // android.content.SharedPreferences.OnSharedPreferenceChangeListener
        public void onSharedPreferenceChanged(SharedPreferences sharedPreferences, String str) {
            if (b.b.equals(str)) {
                new Thread(new RunnableC0129a(this, sharedPreferences, str)).start();
            }
        }
    }

    public static boolean a() {
        return b;
    }

    public static void b(String str) {
        try {
            SharedPreferences sharedPreferences = com.baidu.sec.privacy.b.b.a().getSharedPreferences("prv_config", 0);
            c = sharedPreferences;
            d = sharedPreferences.edit();
            e = str;
            c(b.a(str, i));
        } catch (Throwable th2) {
            c.a(th2);
        }
    }

    public static void c(String str) {
        try {
            a = null;
            f.clear();
            g.clear();
            h = true;
            try {
                a = new JSONObject(str);
            } catch (Throwable unused) {
                a = new JSONObject();
            }
            c();
        } catch (Throwable th2) {
            c.a(th2);
        }
    }

    public static boolean a(int i2) {
        try {
            return g.contains(Integer.valueOf(i2));
        } catch (Throwable th2) {
            c.a(th2);
            return false;
        }
    }

    public static String a(String str, String str2) {
        try {
            String string = c.getString(str, str2);
            if (TextUtils.isEmpty(string)) {
                return str2;
            }
            try {
                return com.baidu.sec.privacy.f.a.a(string);
            } catch (Exception unused) {
                return str2;
            }
        } catch (Throwable th2) {
            c.a(th2);
            return str2;
        }
    }

    public static boolean b(int i2) {
        try {
            if (b.b(e)) {
                return !f.contains(Integer.valueOf(i2));
            }
            return false;
        } catch (Throwable th2) {
            c.a(th2);
            return false;
        }
    }

    public static boolean a(String str) {
        return c.contains(str);
    }

    public static long a(String str, long j) {
        return c.getLong(str, j);
    }

    public static void c() {
        if (a.optInt("0", 1) == 1) {
            b = true;
        } else {
            b = false;
        }
        JSONArray jSONArrayOptJSONArray = a.optJSONArray("1");
        if (jSONArrayOptJSONArray != null) {
            int length = jSONArrayOptJSONArray.length();
            for (int i2 = 0; i2 < length; i2++) {
                try {
                    f.add(Integer.valueOf(jSONArrayOptJSONArray.getInt(i2)));
                } catch (JSONException unused) {
                }
            }
        }
        JSONArray jSONArrayOptJSONArray2 = a.optJSONArray("3");
        if (jSONArrayOptJSONArray2 != null) {
            int length2 = jSONArrayOptJSONArray2.length();
            for (int i3 = 0; i3 < length2; i3++) {
                try {
                    g.add(Integer.valueOf(jSONArrayOptJSONArray2.getInt(i3)));
                } catch (JSONException unused2) {
                }
            }
        }
        if (a.optInt("4", 1) == 1) {
            h = true;
        } else {
            h = false;
        }
    }

    public static int a(String str, int i2) {
        return c.getInt(str, i2);
    }

    public static void b(String str, String str2) {
        if (TextUtils.isEmpty(str2)) {
            return;
        }
        try {
            d.putString(str, com.baidu.sec.privacy.f.a.a(str2.getBytes()));
            d.putLong(str + "la_in", System.currentTimeMillis());
            d.commit();
        } catch (Throwable th2) {
            c.a(th2);
        }
    }

    public static void b(String str, int i2) {
        try {
            d.putInt(str, i2);
            d.putLong(str + "la_in", System.currentTimeMillis());
            d.commit();
        } catch (Throwable th2) {
            c.a(th2);
        }
    }

    public static boolean b() {
        return h;
    }
}
