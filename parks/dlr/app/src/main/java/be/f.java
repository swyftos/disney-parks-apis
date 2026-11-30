package be;

import android.content.Context;
import java.io.File;

/* JADX INFO: loaded from: classes24.dex */
public class f {
    public static boolean a = false;
    private static boolean b = false;
    private static boolean c = true;
    private static boolean d = true;
    private static me.f f;
    private static me.e g;
    private static volatile me.h h;
    private static volatile me.g i;
    private static ThreadLocal<pe.g> j;
    private static a e = a.AUTOMATIC;
    private static ge.b k = new ge.c();

    public static /* synthetic */ File a(Context context) {
        return new File(context.getCacheDir(), "lottie_network_cache");
    }

    public static void b(String str) {
        if (b) {
            g().a(str);
        }
    }

    public static float c(String str) {
        if (b) {
            return g().b(str);
        }
        return 0.0f;
    }

    public static a d() {
        return e;
    }

    public static boolean e() {
        return d;
    }

    public static ge.b f() {
        return k;
    }

    private static pe.g g() {
        pe.g gVar = j.get();
        if (gVar != null) {
            return gVar;
        }
        pe.g gVar2 = new pe.g();
        j.set(gVar2);
        return gVar2;
    }

    public static boolean h() {
        return b;
    }

    public static me.g i(Context context) {
        me.g gVar;
        if (!c) {
            return null;
        }
        final Context applicationContext = context.getApplicationContext();
        me.g gVar2 = i;
        if (gVar2 != null) {
            return gVar2;
        }
        synchronized (me.g.class) {
            try {
                gVar = i;
                if (gVar == null) {
                    me.e eVar = g;
                    if (eVar == null) {
                        eVar = new me.e() { // from class: be.e
                            @Override // me.e
                            public final File o() {
                                return f.a(applicationContext);
                            }
                        };
                    }
                    gVar = new me.g(eVar);
                    i = gVar;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return gVar;
    }

    public static me.h j(Context context) {
        me.h hVar;
        me.h hVar2 = h;
        if (hVar2 != null) {
            return hVar2;
        }
        synchronized (me.h.class) {
            try {
                hVar = h;
                if (hVar == null) {
                    me.g gVarI = i(context);
                    me.f bVar = f;
                    if (bVar == null) {
                        bVar = new me.b();
                    }
                    hVar = new me.h(gVarI, bVar);
                    h = hVar;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return hVar;
    }
}
