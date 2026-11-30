package com.baidu.xclient.gdid;

import android.content.Context;
import android.content.IntentFilter;
import android.os.Build;
import android.text.TextUtils;
import com.baidu.mshield.b.a.g;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import java.util.HashMap;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
@Instrumented
public class d {
    public static volatile d a = null;
    public static Context b = null;
    public static String c = "";
    public static String d = "";
    public static final HashMap<String, String> e = new HashMap<>();
    public com.baidu.xclient.gdid.i.b f;
    public String h;
    public AtomicBoolean g = new AtomicBoolean(false);
    public ConcurrentHashMap<String, String> i = new ConcurrentHashMap<>();

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                d.this.g();
                d.this.a(true, true);
            } catch (Throwable th2) {
                com.baidu.xclient.gdid.k.d.a(th2);
            }
        }
    }

    public class b implements Runnable {
        public b(d dVar) {
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                h.a().a(d.b);
            } catch (Throwable th2) {
                com.baidu.xclient.gdid.k.d.a(th2);
            }
        }
    }

    public static d a() {
        if (a == null) {
            synchronized (d.class) {
                try {
                    if (a == null) {
                        a = new d();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return a;
    }

    public String b(String str) {
        return com.baidu.xclient.gdid.jni.c.a(b).d(str);
    }

    public String c(String str) {
        try {
            HashMap<String, String> map = e;
            if (map.size() <= 0) {
                return "";
            }
            synchronized (map) {
                try {
                    if (!map.containsKey(str)) {
                        return "";
                    }
                    return map.get(str);
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            com.baidu.xclient.gdid.k.d.a(th3);
            return "";
        }
    }

    public synchronized String[] d() {
        String[] strArr = {"", ""};
        String str = this.h;
        if (TextUtils.isEmpty(str)) {
            return strArr;
        }
        String str2 = this.i.get(str);
        strArr[0] = str;
        strArr[1] = str2;
        return strArr;
    }

    public String e() {
        return "";
    }

    public final void f() {
        JSONObject jSONObjectC;
        try {
            if (com.baidu.xclient.gdid.k.d.a(b) && com.baidu.mshield.b.e.a.d(b) && (jSONObjectC = c()) != null) {
                JSONObject jSONObjectA = com.baidu.xclient.gdid.k.d.a(b, jSONObjectC, "1072101");
                if (!new com.baidu.xclient.gdid.g.a(b, null).a(jSONObjectA == null ? jSONObjectA.toString() : JSONObjectInstrumentation.toString(jSONObjectA))) {
                    h.a().a(b);
                    return;
                }
                long jCurrentTimeMillis = System.currentTimeMillis();
                e.e().g(jCurrentTimeMillis);
                e.e().c(jCurrentTimeMillis);
            }
        } catch (Throwable th2) {
            com.baidu.xclient.gdid.k.d.a(th2);
        }
    }

    public final void g() {
        try {
            this.f = new com.baidu.xclient.gdid.i.b();
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction(com.baidu.xclient.gdid.i.b.a);
            if (Build.VERSION.SDK_INT < 33) {
                b.registerReceiver(this.f, intentFilter);
                return;
            }
            try {
                b.registerReceiver(this.f, intentFilter, 4);
            } catch (Throwable th2) {
                com.baidu.xclient.gdid.k.d.a(th2);
            }
        } catch (Throwable th3) {
            com.baidu.xclient.gdid.k.d.a(th3);
        }
    }

    public final void h() {
        try {
            b.unregisterReceiver(this.f);
            this.f = null;
        } catch (Throwable th2) {
            com.baidu.xclient.gdid.k.d.a(th2);
        }
    }

    public final void i() {
        JSONObject jSONObject;
        String strP = e.e().p();
        String strU = e.e().u();
        e.e().t();
        if (TextUtils.isEmpty(strU)) {
            jSONObject = new JSONObject();
        } else {
            try {
                jSONObject = new JSONObject(strU);
            } catch (JSONException unused) {
                jSONObject = new JSONObject();
            }
        }
        if (TextUtils.isEmpty(strP)) {
            return;
        }
        this.i.put(strP, JSONObjectInstrumentation.toString(jSONObject));
        this.h = strP;
    }

    public Object a(int i, Object obj, Object obj2, Object obj3) {
        return com.baidu.xclient.gdid.jni.c.a(b).a(i, obj, obj2, obj3);
    }

    public void b() {
        try {
            h();
            this.g.set(false);
        } catch (Throwable th2) {
            com.baidu.xclient.gdid.k.d.a(th2);
        }
    }

    public JSONObject c() {
        try {
            JSONObject jSONObject = new JSONObject();
            StringBuilder sb = new StringBuilder();
            a(jSONObject, sb);
            a(jSONObject);
            b(jSONObject, sb);
            b(jSONObject);
            jSONObject.put("15057", sb);
            jSONObject.put("15006", TextUtils.isEmpty(com.baidu.xclient.gdid.jni.c.a(b).a()) ? 1 : 0);
            return jSONObject;
        } catch (Throwable th2) {
            com.baidu.xclient.gdid.k.d.a(th2);
            return null;
        }
    }

    public String a(Context context) {
        try {
            String strC = c("p");
            if (!TextUtils.isEmpty(strC)) {
                return strC;
            }
        } catch (Throwable th2) {
            com.baidu.xclient.gdid.k.d.a(th2);
        }
        return context.getPackageName();
    }

    public final void b(JSONObject jSONObject) {
        try {
            jSONObject.put("12006", com.baidu.mshield.b.e.a.c(b, "screen_brightness"));
        } catch (Throwable unused) {
            try {
                jSONObject.put("12006", -1);
            } catch (Throwable th2) {
                try {
                    com.baidu.xclient.gdid.k.d.a(th2);
                } catch (Throwable th3) {
                    com.baidu.xclient.gdid.k.d.a(th3);
                }
            }
        }
    }

    public String a(String str) {
        return com.baidu.xclient.gdid.jni.c.a(b).a(str);
    }

    public final void b(JSONObject jSONObject, StringBuilder sb) {
        StringBuilder sb2;
        String str;
        try {
            a(jSONObject, "02018", com.baidu.xclient.gdid.k.c.a("02018", c("arid"), sb));
            jSONObject.put("02015", c("arv"));
            jSONObject.put("02016", c("arl"));
            jSONObject.put("02002", com.baidu.xclient.gdid.jni.c.a(b).f());
            jSONObject.put("02003", c("mod"));
            jSONObject.put("02004", com.baidu.xclient.gdid.jni.c.a(b).k());
            jSONObject.put("02005", com.baidu.xclient.gdid.jni.c.a(b).j());
            jSONObject.put("02006", com.baidu.xclient.gdid.jni.c.a(b).i());
            jSONObject.put("02007", com.baidu.xclient.gdid.jni.c.a(b).h());
            jSONObject.put("02008", com.baidu.xclient.gdid.jni.c.a(b).g());
            jSONObject.put("15023", com.baidu.xclient.gdid.j.a.a());
            jSONObject.put("15021", com.baidu.xclient.gdid.j.a.c());
            jSONObject.put("15020", com.baidu.xclient.gdid.j.a.b());
            jSONObject.put("15022", com.baidu.xclient.gdid.j.a.d());
            String strB = g.b(b);
            String strC = g.c(b);
            jSONObject.put("15029", strB);
            jSONObject.put("15030", strC);
            a(jSONObject, "15048", com.baidu.xclient.gdid.jni.b.a(b).a());
            a(jSONObject, "p", com.baidu.mshield.b.a.e.c() ? "1" : "0");
            a(jSONObject, "s", com.baidu.xclient.gdid.jni.c.a(b).a());
            a(jSONObject, "11005", String.valueOf(com.baidu.mshield.b.a.e.b()));
            String strA = com.baidu.mshield.b.a.e.a();
            if (!TextUtils.isEmpty(strA)) {
                if (strA.contains("64")) {
                    sb2 = new StringBuilder();
                    str = "64 ";
                } else {
                    sb2 = new StringBuilder();
                    str = "32 ";
                }
                sb2.append(str);
                sb2.append(strA);
                strA = sb2.toString();
            }
            a(jSONObject, "11003", strA);
            a(jSONObject, "02010", com.baidu.xclient.gdid.j.a.a(b));
            a(jSONObject, "02012", com.baidu.xclient.gdid.j.a.b(b));
            a(jSONObject, "02059", com.baidu.xclient.gdid.jni.c.a(b).e());
            try {
                com.baidu.xclient.gdid.k.e eVar = new com.baidu.xclient.gdid.k.e();
                eVar.a(10, 10);
                String strGlGetString = eVar.f.glGetString(7937);
                a(jSONObject, "20081", eVar.f.glGetString(7936));
                a(jSONObject, "20082", strGlGetString);
                eVar.b();
            } catch (Throwable th2) {
                com.baidu.xclient.gdid.k.d.a(th2);
            }
            a(jSONObject, "12001", com.baidu.xclient.gdid.j.a.c(b));
            a(jSONObject, "12007", String.valueOf(com.baidu.xclient.gdid.j.a.d(b)));
            a(jSONObject, "06011", String.valueOf(com.baidu.xclient.gdid.j.a.e(b)));
            a(jSONObject, "06012", String.valueOf(com.baidu.xclient.gdid.j.a.f(b) ? 1 : 0));
        } catch (Throwable th3) {
            com.baidu.xclient.gdid.k.d.a(th3);
        }
    }

    public void a(Context context, String str, String str2) {
        try {
            if (this.g.get()) {
                return;
            }
            b = context;
            c = str;
            d = str2;
            i();
            this.g.set(true);
            new Thread(new a()).start();
        } catch (Throwable th2) {
            com.baidu.xclient.gdid.k.d.a(th2);
        }
    }

    public final void b(boolean z) {
        if (z) {
            com.baidu.xclient.gdid.k.b.b().postDelayed(new b(this), 65000L);
        } else {
            h.a().a(b);
        }
    }

    public void a(Context context, String str, String str2, HashMap<String, String> map) {
        b = context;
        c = str;
        d = str2;
        if (map != null) {
            HashMap<String, String> map2 = e;
            synchronized (map2) {
                map2.putAll(map);
            }
        }
    }

    public void a(HashMap<String, String> map) {
        if (map != null) {
            try {
                if (map.size() == 0) {
                    return;
                }
                synchronized (e) {
                    try {
                        for (String str : map.keySet()) {
                            e.put(str, map.get(str));
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            } catch (Throwable th3) {
                com.baidu.xclient.gdid.k.d.a(th3);
            }
        }
    }

    public final void a(JSONObject jSONObject) {
        try {
            a(jSONObject, "15027", com.baidu.xclient.gdid.b.a.a(b));
            a(jSONObject, "15003", com.baidu.mshield.b.b.a.a(b));
        } catch (Throwable th2) {
            com.baidu.xclient.gdid.k.d.a(th2);
        }
    }

    public final void a(JSONObject jSONObject, String str, String str2) {
        if (TextUtils.isEmpty(str) || jSONObject == null) {
            return;
        }
        try {
            if (TextUtils.isEmpty(str2)) {
                str2 = "";
            }
            jSONObject.put(str, str2);
        } catch (Throwable th2) {
            com.baidu.xclient.gdid.k.d.a(th2);
        }
    }

    public final void a(JSONObject jSONObject, StringBuilder sb) {
        try {
            a(jSONObject, "15200", "C");
            a(jSONObject, "01001", com.baidu.xclient.gdid.k.a.a(b));
            a(jSONObject, "15017", (String) com.baidu.xclient.gdid.k.d.c(b).first);
        } catch (Throwable th2) {
            com.baidu.xclient.gdid.k.d.a(th2);
        }
    }

    public void a(boolean z) {
        if (e.e().v()) {
            return;
        }
        if (e.e().w()) {
            b(z);
            return;
        }
        long jH = e.e().h();
        if (System.currentTimeMillis() - jH < e.e().i()) {
            b(z);
        } else {
            f();
        }
    }

    public void a(boolean z, boolean z2) {
        try {
            c.a().a(b);
            a(z);
            if (z2) {
                long jL = e.e().l();
                long jM = e.e().m();
                long jCurrentTimeMillis = System.currentTimeMillis();
                long j = jCurrentTimeMillis - jL;
                if (j >= jM) {
                    e.e().e(jCurrentTimeMillis);
                } else {
                    jM -= j;
                }
                com.baidu.xclient.gdid.i.a.a(b, jM);
            }
        } catch (Throwable th2) {
            com.baidu.xclient.gdid.k.d.a(th2);
        }
    }
}
