package L4;

import D6.C0763c;
import D6.C0767g;
import W4.AbstractC2002j;
import android.content.Context;
import android.content.res.Resources;
import android.os.SystemClock;
import com.google.android.gms.common.internal.C2605j;
import com.google.android.gms.dynamite.DynamiteModule;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.Callable;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class H9 {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static AbstractC1161d0 f5578k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final AbstractC1184f0 f5579l = AbstractC1184f0.c("optional-module-barcode", "com.google.android.gms.vision.barcode");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f5580a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f5581b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final InterfaceC1390x9 f5582c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final D6.n f5583d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final AbstractC2002j f5584e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final AbstractC2002j f5585f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final String f5586g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final int f5587h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final Map f5588i = new HashMap();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final Map f5589j = new HashMap();

    public H9(Context context, final D6.n nVar, InterfaceC1390x9 interfaceC1390x9, String str) {
        this.f5580a = context.getPackageName();
        this.f5581b = C0763c.a(context);
        this.f5583d = nVar;
        this.f5582c = interfaceC1390x9;
        U9.a();
        this.f5586g = str;
        this.f5584e = C0767g.a().b(new Callable() { // from class: L4.D9
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.f5409a.b();
            }
        });
        C0767g c0767gA = C0767g.a();
        Objects.requireNonNull(nVar);
        this.f5585f = c0767gA.b(new Callable() { // from class: L4.E9
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return nVar.a();
            }
        });
        AbstractC1184f0 abstractC1184f0 = f5579l;
        this.f5587h = abstractC1184f0.containsKey(str) ? DynamiteModule.c(context, (String) abstractC1184f0.get(str)) : -1;
    }

    static long a(List list, double d10) {
        return ((Long) list.get(Math.max(((int) Math.ceil((d10 / 100.0d) * ((double) list.size()))) - 1, 0))).longValue();
    }

    private static synchronized AbstractC1161d0 i() {
        try {
            AbstractC1161d0 abstractC1161d0 = f5578k;
            if (abstractC1161d0 != null) {
                return abstractC1161d0;
            }
            p106i0.h hVarA = p106i0.f.a(Resources.getSystem().getConfiguration());
            C1125a0 c1125a0 = new C1125a0();
            for (int i10 = 0; i10 < hVarA.f(); i10++) {
                c1125a0.e(C0763c.b(hVarA.c(i10)));
            }
            AbstractC1161d0 abstractC1161d0G = c1125a0.g();
            f5578k = abstractC1161d0G;
            return abstractC1161d0G;
        } catch (Throwable th) {
            throw th;
        }
    }

    private final String j() {
        if (this.f5584e.r()) {
            return (String) this.f5584e.n();
        }
        return C2605j.a().b(this.f5586g);
    }

    private final boolean k(T6 t10, long j10, long j11) {
        return this.f5588i.get(t10) == null || j10 - ((Long) this.f5588i.get(t10)).longValue() > TimeUnit.SECONDS.toMillis(30L);
    }

    final /* synthetic */ String b() throws Exception {
        return C2605j.a().b(this.f5586g);
    }

    final /* synthetic */ void c(InterfaceC1379w9 interfaceC1379w9, T6 t10, String str) {
        interfaceC1379w9.f(t10);
        String strD = interfaceC1379w9.d();
        S8 s10 = new S8();
        s10.b(this.f5580a);
        s10.c(this.f5581b);
        s10.h(i());
        s10.g(Boolean.TRUE);
        s10.l(strD);
        s10.j(str);
        s10.i(this.f5585f.r() ? (String) this.f5585f.n() : this.f5583d.a());
        s10.d(10);
        s10.k(Integer.valueOf(this.f5587h));
        interfaceC1379w9.g(s10);
        this.f5582c.a(interfaceC1379w9);
    }

    public final void d(InterfaceC1379w9 interfaceC1379w9, T6 t10) {
        e(interfaceC1379w9, t10, j());
    }

    public final void e(final InterfaceC1379w9 interfaceC1379w9, final T6 t10, final String str) {
        C0767g.d().execute(new Runnable() { // from class: L4.B9
            @Override // java.lang.Runnable
            public final void run() {
                this.f5387a.c(interfaceC1379w9, t10, str);
            }
        });
    }

    public final void f(G9 g10, T6 t10) {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (k(t10, jElapsedRealtime, 30L)) {
            this.f5588i.put(t10, Long.valueOf(jElapsedRealtime));
            e(g10.zza(), t10, j());
        }
    }

    final /* synthetic */ void g(T6 t10, com.google.mlkit.vision.barcode.internal.h hVar) {
        InterfaceC1217i0 interfaceC1217i0 = (InterfaceC1217i0) this.f5589j.get(t10);
        if (interfaceC1217i0 != null) {
            for (Object obj : interfaceC1217i0.q()) {
                ArrayList arrayList = new ArrayList(interfaceC1217i0.a(obj));
                Collections.sort(arrayList);
                C1321r6 c1321r6 = new C1321r6();
                Iterator it = arrayList.iterator();
                long jLongValue = 0;
                while (it.hasNext()) {
                    jLongValue += ((Long) it.next()).longValue();
                }
                c1321r6.a(Long.valueOf(jLongValue / ((long) arrayList.size())));
                c1321r6.c(Long.valueOf(a(arrayList, 100.0d)));
                c1321r6.f(Long.valueOf(a(arrayList, 75.0d)));
                c1321r6.d(Long.valueOf(a(arrayList, 50.0d)));
                c1321r6.b(Long.valueOf(a(arrayList, 25.0d)));
                c1321r6.e(Long.valueOf(a(arrayList, 0.0d)));
                e(hVar.a(obj, arrayList.size(), c1321r6.g()), t10, j());
            }
            this.f5589j.remove(t10);
        }
    }

    final /* synthetic */ void h(final T6 t10, Object obj, long j10, final com.google.mlkit.vision.barcode.internal.h hVar) {
        if (!this.f5589j.containsKey(t10)) {
            this.f5589j.put(t10, F.m());
        }
        ((InterfaceC1217i0) this.f5589j.get(t10)).y(obj, Long.valueOf(j10));
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (k(t10, jElapsedRealtime, 30L)) {
            this.f5588i.put(t10, Long.valueOf(jElapsedRealtime));
            C0767g.d().execute(new Runnable() { // from class: L4.C9
                @Override // java.lang.Runnable
                public final void run() {
                    this.f5402a.g(t10, hVar);
                }
            });
        }
    }
}
