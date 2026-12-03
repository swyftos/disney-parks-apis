package N4;

import H6.C0183c;
import H6.C0187g;
import X4.AbstractC0766j;
import android.content.Context;
import android.content.res.Resources;
import android.os.SystemClock;
import com.google.android.gms.common.internal.C0816j;
import com.google.android.gms.dynamite.DynamiteModule;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: N4.x5, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.mlkit:vision-common@@17.3.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class C0681x5 {
    private static N5 k;
    private static final P5 l = P5.c("optional-module-barcode", "com.google.android.gms.vision.barcode");
    private final String a;
    private final String b;
    private final InterfaceC0633q5 c;
    private final H6.n d;
    private final AbstractC0766j e;
    private final AbstractC0766j f;
    private final String g;
    private final int h;
    private final Map i = new HashMap();
    private final Map j = new HashMap();

    public C0681x5(Context context, final H6.n nVar, InterfaceC0633q5 interfaceC0633q5, String str) {
        this.a = context.getPackageName();
        this.b = C0183c.a(context);
        this.d = nVar;
        this.c = interfaceC0633q5;
        K5.a();
        this.g = str;
        this.e = C0187g.a().b(new Callable() { // from class: N4.u5
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.a.a();
            }
        });
        C0187g c0187gA = C0187g.a();
        nVar.getClass();
        this.f = c0187gA.b(new Callable() { // from class: N4.v5
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return nVar.a();
            }
        });
        P5 p9 = l;
        this.h = p9.containsKey(str) ? DynamiteModule.c(context, (String) p9.get(str)) : -1;
    }

    private static synchronized N5 d() {
        try {
            N5 n9 = k;
            if (n9 != null) {
                return n9;
            }
            j0.h hVarA = j0.f.a(Resources.getSystem().getConfiguration());
            C0612n5 c0612n5 = new C0612n5();
            for (int i = 0; i < hVarA.f(); i++) {
                c0612n5.c(C0183c.b(hVarA.c(i)));
            }
            N5 n5D = c0612n5.d();
            k = n5D;
            return n5D;
        } catch (Throwable th) {
            throw th;
        }
    }

    final /* synthetic */ String a() throws Exception {
        return C0816j.a().b(this.g);
    }

    final /* synthetic */ void b(InterfaceC0626p5 interfaceC0626p5, F3 f3, String str) {
        interfaceC0626p5.d(f3);
        String strC = interfaceC0626p5.c();
        K4 k4 = new K4();
        k4.b(this.a);
        k4.c(this.b);
        k4.h(d());
        k4.g(Boolean.TRUE);
        k4.l(strC);
        k4.j(str);
        k4.i(this.f.r() ? (String) this.f.n() : this.d.a());
        k4.d(10);
        k4.k(Integer.valueOf(this.h));
        interfaceC0626p5.e(k4);
        this.c.a(interfaceC0626p5);
    }

    public final void c(H5 h9, final F3 f3) {
        EnumC0644s3 enumC0644s3;
        EnumC0686y3 enumC0686y3;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (this.i.get(f3) != null && jElapsedRealtime - ((Long) this.i.get(f3)).longValue() <= TimeUnit.SECONDS.toMillis(30L)) {
            return;
        }
        this.i.put(f3, Long.valueOf(jElapsedRealtime));
        int i = h9.a;
        int i2 = h9.b;
        int i3 = h9.c;
        int i4 = h9.d;
        int i9 = h9.e;
        long j = h9.f;
        int i10 = h9.g;
        C0679x3 c0679x3 = new C0679x3();
        if (i == -1) {
            enumC0644s3 = EnumC0644s3.BITMAP;
        } else if (i == 35) {
            enumC0644s3 = EnumC0644s3.YUV_420_888;
        } else if (i == 842094169) {
            enumC0644s3 = EnumC0644s3.YV12;
        } else if (i != 16) {
            enumC0644s3 = i != 17 ? EnumC0644s3.UNKNOWN_FORMAT : EnumC0644s3.NV21;
        } else {
            enumC0644s3 = EnumC0644s3.NV16;
        }
        c0679x3.d(enumC0644s3);
        if (i2 == 1) {
            enumC0686y3 = EnumC0686y3.BITMAP;
        } else if (i2 == 2) {
            enumC0686y3 = EnumC0686y3.BYTEARRAY;
        } else if (i2 != 3) {
            enumC0686y3 = i2 != 4 ? EnumC0686y3.ANDROID_MEDIA_IMAGE : EnumC0686y3.FILEPATH;
        } else {
            enumC0686y3 = EnumC0686y3.BYTEBUFFER;
        }
        c0679x3.f(enumC0686y3);
        c0679x3.c(Integer.valueOf(i3));
        c0679x3.e(Integer.valueOf(i4));
        c0679x3.g(Integer.valueOf(i9));
        c0679x3.b(Long.valueOf(j));
        c0679x3.h(Integer.valueOf(i10));
        A3 a3J = c0679x3.j();
        G3 g3 = new G3();
        g3.d(a3J);
        final InterfaceC0626p5 interfaceC0626p5A = y5.a(g3);
        final String strB = this.e.r() ? (String) this.e.n() : C0816j.a().b(this.g);
        C0187g.d().execute(new Runnable() { // from class: N4.w5
            @Override // java.lang.Runnable
            public final void run() {
                this.a.b(interfaceC0626p5A, f3, strB);
            }
        });
    }
}
