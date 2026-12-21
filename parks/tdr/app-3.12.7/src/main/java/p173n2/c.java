package p173n2;

import android.content.Context;
import java.io.File;
import p106i0.k;
import p290w2.b;
import p290w2.e;
import p290w2.f;
import p290w2.g;
import p290w2.h;

/* JADX INFO: compiled from: L.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static boolean f48732a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static boolean f48733b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static String[] f48734c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static long[] f48735d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static int f48736e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static int f48737f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static f f48738g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static e f48739h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static volatile h f48740i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static volatile g f48741j;

    /* JADX INFO: compiled from: L.java */
    class a implements e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Context f48742a;

        a(Context context) {
            this.f48742a = context;
        }

        @Override // p290w2.e
        public File a() {
            return new File(this.f48742a.getCacheDir(), "lottie_network_cache");
        }
    }

    public static void a(String str) {
        if (f48733b) {
            int i10 = f48736e;
            if (i10 == 20) {
                f48737f++;
                return;
            }
            f48734c[i10] = str;
            f48735d[i10] = System.nanoTime();
            k.a(str);
            f48736e++;
        }
    }

    public static float b(String str) {
        int i10 = f48737f;
        if (i10 > 0) {
            f48737f = i10 - 1;
            return 0.0f;
        }
        if (!f48733b) {
            return 0.0f;
        }
        int i11 = f48736e - 1;
        f48736e = i11;
        if (i11 == -1) {
            throw new IllegalStateException("Can't end trace section. There are none.");
        }
        if (str.equals(f48734c[i11])) {
            k.b();
            return (System.nanoTime() - f48735d[f48736e]) / 1000000.0f;
        }
        throw new IllegalStateException("Unbalanced trace call " + str + ". Expected " + f48734c[f48736e] + ".");
    }

    public static g c(Context context) {
        g gVar;
        Context applicationContext = context.getApplicationContext();
        g gVar2 = f48741j;
        if (gVar2 != null) {
            return gVar2;
        }
        synchronized (g.class) {
            try {
                gVar = f48741j;
                if (gVar == null) {
                    e aVar = f48739h;
                    if (aVar == null) {
                        aVar = new a(applicationContext);
                    }
                    gVar = new g(aVar);
                    f48741j = gVar;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return gVar;
    }

    public static h d(Context context) {
        h hVar;
        h hVar2 = f48740i;
        if (hVar2 != null) {
            return hVar2;
        }
        synchronized (h.class) {
            try {
                hVar = f48740i;
                if (hVar == null) {
                    g gVarC = c(context);
                    f bVar = f48738g;
                    if (bVar == null) {
                        bVar = new b();
                    }
                    hVar = new h(gVarC, bVar);
                    f48740i = hVar;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return hVar;
    }
}
