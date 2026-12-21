package M4;

import D6.C0763c;
import D6.C0767g;
import W4.AbstractC2002j;
import android.content.Context;
import android.content.res.Resources;
import android.os.SystemClock;
import com.google.android.gms.common.internal.C2605j;
import com.google.android.gms.dynamite.DynamiteModule;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: M4.x5, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.mlkit:vision-common@@17.3.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class C1640x5 {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static N5 f8689k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final P5 f8690l = P5.c("optional-module-barcode", "com.google.android.gms.vision.barcode");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f8691a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f8692b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final InterfaceC1592q5 f8693c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final D6.n f8694d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final AbstractC2002j f8695e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final AbstractC2002j f8696f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final String f8697g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final int f8698h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final Map f8699i = new HashMap();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final Map f8700j = new HashMap();

    public C1640x5(Context context, final D6.n nVar, InterfaceC1592q5 interfaceC1592q5, String str) {
        this.f8691a = context.getPackageName();
        this.f8692b = C0763c.a(context);
        this.f8694d = nVar;
        this.f8693c = interfaceC1592q5;
        K5.a();
        this.f8697g = str;
        this.f8695e = C0767g.a().b(new Callable() { // from class: M4.u5
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.f8613a.a();
            }
        });
        C0767g c0767gA = C0767g.a();
        nVar.getClass();
        this.f8696f = c0767gA.b(new Callable() { // from class: M4.v5
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return nVar.a();
            }
        });
        P5 p10 = f8690l;
        this.f8698h = p10.containsKey(str) ? DynamiteModule.c(context, (String) p10.get(str)) : -1;
    }

    private static synchronized N5 d() {
        try {
            N5 n10 = f8689k;
            if (n10 != null) {
                return n10;
            }
            p106i0.h hVarA = p106i0.f.a(Resources.getSystem().getConfiguration());
            C1571n5 c1571n5 = new C1571n5();
            for (int i10 = 0; i10 < hVarA.f(); i10++) {
                c1571n5.c(C0763c.b(hVarA.c(i10)));
            }
            N5 n5D = c1571n5.d();
            f8689k = n5D;
            return n5D;
        } catch (Throwable th) {
            throw th;
        }
    }

    final /* synthetic */ String a() throws Exception {
        return C2605j.a().b(this.f8697g);
    }

    final /* synthetic */ void b(InterfaceC1585p5 interfaceC1585p5, F3 f10, String str) {
        interfaceC1585p5.f(f10);
        String strC = interfaceC1585p5.c();
        K4 k10 = new K4();
        k10.b(this.f8691a);
        k10.c(this.f8692b);
        k10.h(d());
        k10.g(Boolean.TRUE);
        k10.l(strC);
        k10.j(str);
        k10.i(this.f8696f.r() ? (String) this.f8696f.n() : this.f8694d.a());
        k10.d(10);
        k10.k(Integer.valueOf(this.f8698h));
        interfaceC1585p5.e(k10);
        this.f8693c.a(interfaceC1585p5);
    }

    public final void c(H5 h10, final F3 f10) {
        EnumC1603s3 enumC1603s3;
        EnumC1645y3 enumC1645y3;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (this.f8699i.get(f10) != null && jElapsedRealtime - ((Long) this.f8699i.get(f10)).longValue() <= TimeUnit.SECONDS.toMillis(30L)) {
            return;
        }
        this.f8699i.put(f10, Long.valueOf(jElapsedRealtime));
        int i10 = h10.f7938a;
        int i11 = h10.f7939b;
        int i12 = h10.f7940c;
        int i13 = h10.f7941d;
        int i14 = h10.f7942e;
        long j10 = h10.f7943f;
        int i15 = h10.f7944g;
        C1638x3 c1638x3 = new C1638x3();
        if (i10 == -1) {
            enumC1603s3 = EnumC1603s3.BITMAP;
        } else if (i10 == 35) {
            enumC1603s3 = EnumC1603s3.YUV_420_888;
        } else if (i10 == 842094169) {
            enumC1603s3 = EnumC1603s3.YV12;
        } else if (i10 != 16) {
            enumC1603s3 = i10 != 17 ? EnumC1603s3.UNKNOWN_FORMAT : EnumC1603s3.NV21;
        } else {
            enumC1603s3 = EnumC1603s3.NV16;
        }
        c1638x3.d(enumC1603s3);
        if (i11 == 1) {
            enumC1645y3 = EnumC1645y3.BITMAP;
        } else if (i11 == 2) {
            enumC1645y3 = EnumC1645y3.BYTEARRAY;
        } else if (i11 != 3) {
            enumC1645y3 = i11 != 4 ? EnumC1645y3.ANDROID_MEDIA_IMAGE : EnumC1645y3.FILEPATH;
        } else {
            enumC1645y3 = EnumC1645y3.BYTEBUFFER;
        }
        c1638x3.f(enumC1645y3);
        c1638x3.c(Integer.valueOf(i12));
        c1638x3.e(Integer.valueOf(i13));
        c1638x3.g(Integer.valueOf(i14));
        c1638x3.b(Long.valueOf(j10));
        c1638x3.h(Integer.valueOf(i15));
        A3 a3J = c1638x3.j();
        G3 g10 = new G3();
        g10.d(a3J);
        final InterfaceC1585p5 interfaceC1585p5A = y5.a(g10);
        final String strB = this.f8695e.r() ? (String) this.f8695e.n() : C2605j.a().b(this.f8697g);
        C0767g.d().execute(new Runnable() { // from class: M4.w5
            @Override // java.lang.Runnable
            public final void run() {
                this.f8654a.b(interfaceC1585p5A, f10, strB);
            }
        });
    }
}
