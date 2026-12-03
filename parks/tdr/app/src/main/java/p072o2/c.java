package p072o2;

import android.content.Context;
import java.io.File;
import p047j0.k;
import p115x2.b;
import p115x2.e;
import p115x2.f;
import p115x2.g;
import p115x2.h;

/* JADX INFO: compiled from: L.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static boolean f19138a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static boolean f19139b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static String[] f19140c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static long[] f19141d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static int f19142e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static int f19143f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static f f19144g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static e f19145h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static volatile h f19146i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static volatile g f19147j;

    /* JADX INFO: compiled from: L.java */
    class a implements e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Context f19148a;

        a(Context context) {
            this.f19148a = context;
        }

        @Override // p115x2.e
        public File a() {
            return new File(this.f19148a.getCacheDir(), "lottie_network_cache");
        }
    }

    public static void a(String str) {
        if (f19139b) {
            int i5 = f19142e;
            if (i5 == 20) {
                f19143f++;
                return;
            }
            f19140c[i5] = str;
            f19141d[i5] = System.nanoTime();
            k.a(str);
            f19142e++;
        }
    }

    public static float b(String str) {
        int i5 = f19143f;
        if (i5 > 0) {
            f19143f = i5 - 1;
            return 0.0f;
        }
        if (!f19139b) {
            return 0.0f;
        }
        int i6 = f19142e - 1;
        f19142e = i6;
        if (i6 == -1) {
            throw new IllegalStateException("Can't end trace section. There are none.");
        }
        if (str.equals(f19140c[i6])) {
            k.b();
            return (System.nanoTime() - f19141d[f19142e]) / 1000000.0f;
        }
        throw new IllegalStateException("Unbalanced trace call " + str + ". Expected " + f19140c[f19142e] + ".");
    }

    public static g c(Context context) {
        g gVar;
        Context applicationContext = context.getApplicationContext();
        g gVar2 = f19147j;
        if (gVar2 != null) {
            return gVar2;
        }
        synchronized (g.class) {
            try {
                gVar = f19147j;
                if (gVar == null) {
                    e aVar = f19145h;
                    if (aVar == null) {
                        aVar = new a(applicationContext);
                    }
                    gVar = new g(aVar);
                    f19147j = gVar;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return gVar;
    }

    public static h d(Context context) {
        h hVar;
        h hVar2 = f19146i;
        if (hVar2 != null) {
            return hVar2;
        }
        synchronized (h.class) {
            try {
                hVar = f19146i;
                if (hVar == null) {
                    g gVarC = c(context);
                    f bVar = f19144g;
                    if (bVar == null) {
                        bVar = new b();
                    }
                    hVar = new h(gVarC, bVar);
                    f19146i = hVar;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return hVar;
    }
}
