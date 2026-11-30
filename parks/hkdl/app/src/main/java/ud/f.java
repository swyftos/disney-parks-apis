package ud;

import android.content.Context;
import java.io.File;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
public class f {
    public static boolean a = false;
    private static boolean b = false;
    private static boolean c = true;
    private static boolean d = true;
    private static fe.f f;
    private static fe.e g;
    private static volatile fe.h h;
    private static volatile fe.g i;
    private static ThreadLocal<ie.g> j;
    private static a e = a.AUTOMATIC;
    private static zd.b k = new zd.c();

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

    public static zd.b f() {
        return k;
    }

    private static ie.g g() {
        ie.g gVar = j.get();
        if (gVar != null) {
            return gVar;
        }
        ie.g gVar2 = new ie.g();
        j.set(gVar2);
        return gVar2;
    }

    public static boolean h() {
        return b;
    }

    public static fe.g i(Context context) {
        fe.g gVar;
        if (!c) {
            return null;
        }
        final Context applicationContext = context.getApplicationContext();
        fe.g gVar2 = i;
        if (gVar2 != null) {
            return gVar2;
        }
        synchronized (fe.g.class) {
            try {
                gVar = i;
                if (gVar == null) {
                    fe.e eVar = g;
                    if (eVar == null) {
                        eVar = new fe.e() { // from class: ud.e
                            @Override // fe.e
                            public final File g() {
                                return f.a(applicationContext);
                            }
                        };
                    }
                    gVar = new fe.g(eVar);
                    i = gVar;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return gVar;
    }

    public static fe.h j(Context context) {
        fe.h hVar;
        fe.h hVar2 = h;
        if (hVar2 != null) {
            return hVar2;
        }
        synchronized (fe.h.class) {
            try {
                hVar = h;
                if (hVar == null) {
                    fe.g gVarI = i(context);
                    fe.f bVar = f;
                    if (bVar == null) {
                        bVar = new fe.b();
                    }
                    hVar = new fe.h(gVarI, bVar);
                    h = hVar;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return hVar;
    }
}
