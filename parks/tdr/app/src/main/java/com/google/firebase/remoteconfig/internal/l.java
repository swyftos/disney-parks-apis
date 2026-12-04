package com.google.firebase.remoteconfig.internal;

import android.util.Log;
import java.nio.charset.Charset;
import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.regex.Pattern;
import org.json.JSONException;

/* JADX INFO: compiled from: ConfigGetParameterHandler.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class l {
    public static final Charset e = Charset.forName("UTF-8");
    static final Pattern f = Pattern.compile("^(1|true|t|yes|y|on)$", 2);
    static final Pattern g = Pattern.compile("^(0|false|f|no|n|off|)$", 2);
    private final Set<B4.d<String, e>> a = new HashSet();
    private final Executor b;
    private final d c;
    private final d d;

    public l(Executor executor, d dVar, d dVar2) {
        this.b = executor;
        this.c = dVar;
        this.d = dVar2;
    }

    private void c(final String str, final e eVar) {
        if (eVar == null) {
            return;
        }
        synchronized (this.a) {
            try {
                for (final B4.d<String, e> dVar : this.a) {
                    this.b.execute(new Runnable() { // from class: com.google.firebase.remoteconfig.internal.k
                        @Override // java.lang.Runnable
                        public final void run() {
                            dVar.a(str, eVar);
                        }
                    });
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private static e e(d dVar) {
        return dVar.f();
    }

    private static String g(d dVar, String str) {
        e eVarE = e(dVar);
        if (eVarE == null) {
            return null;
        }
        try {
            return eVarE.d().getString(str);
        } catch (JSONException unused) {
            return null;
        }
    }

    private static void h(String str, String str2) {
        Log.w("FirebaseRemoteConfig", String.format("No value of type '%s' exists for parameter key '%s'.", str2, str));
    }

    public void b(B4.d<String, e> dVar) {
        synchronized (this.a) {
            this.a.add(dVar);
        }
    }

    public boolean d(String str) {
        String strG = g(this.c, str);
        if (strG != null) {
            if (f.matcher(strG).matches()) {
                c(str, e(this.c));
                return true;
            }
            if (g.matcher(strG).matches()) {
                c(str, e(this.c));
                return false;
            }
        }
        String strG2 = g(this.d, str);
        if (strG2 != null) {
            if (f.matcher(strG2).matches()) {
                return true;
            }
            if (g.matcher(strG2).matches()) {
                return false;
            }
        }
        h(str, "Boolean");
        return false;
    }

    public String f(String str) {
        String strG = g(this.c, str);
        if (strG != null) {
            c(str, e(this.c));
            return strG;
        }
        String strG2 = g(this.d, str);
        if (strG2 != null) {
            return strG2;
        }
        h(str, "String");
        return "";
    }
}
