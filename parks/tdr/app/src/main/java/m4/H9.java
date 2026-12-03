package M4;

import H6.C0183c;
import H6.C0187g;
import X4.AbstractC0766j;
import android.content.Context;
import android.content.res.Resources;
import android.os.SystemClock;
import com.google.android.gms.common.internal.C0816j;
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
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class H9 {
    private static AbstractC0263d0 k;
    private static final AbstractC0286f0 l = AbstractC0286f0.c("optional-module-barcode", "com.google.android.gms.vision.barcode");
    private final String a;
    private final String b;
    private final InterfaceC0492x9 c;
    private final H6.n d;
    private final AbstractC0766j e;
    private final AbstractC0766j f;
    private final String g;
    private final int h;
    private final Map i = new HashMap();
    private final Map j = new HashMap();

    public H9(Context context, final H6.n nVar, InterfaceC0492x9 interfaceC0492x9, String str) {
        this.a = context.getPackageName();
        this.b = C0183c.a(context);
        this.d = nVar;
        this.c = interfaceC0492x9;
        U9.a();
        this.g = str;
        this.e = C0187g.a().b(new Callable() { // from class: M4.D9
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.a.b();
            }
        });
        C0187g c0187gA = C0187g.a();
        Objects.requireNonNull(nVar);
        this.f = c0187gA.b(new Callable() { // from class: M4.E9
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return nVar.a();
            }
        });
        AbstractC0286f0 abstractC0286f0 = l;
        this.h = abstractC0286f0.containsKey(str) ? DynamiteModule.c(context, (String) abstractC0286f0.get(str)) : -1;
    }

    static long a(List list, double d) {
        return ((Long) list.get(Math.max(((int) Math.ceil((d / 100.0d) * ((double) list.size()))) - 1, 0))).longValue();
    }

    private static synchronized AbstractC0263d0 i() {
        try {
            AbstractC0263d0 abstractC0263d0 = k;
            if (abstractC0263d0 != null) {
                return abstractC0263d0;
            }
            j0.h hVarA = j0.f.a(Resources.getSystem().getConfiguration());
            C0227a0 c0227a0 = new C0227a0();
            for (int i = 0; i < hVarA.f(); i++) {
                c0227a0.e(C0183c.b(hVarA.c(i)));
            }
            AbstractC0263d0 abstractC0263d0G = c0227a0.g();
            k = abstractC0263d0G;
            return abstractC0263d0G;
        } catch (Throwable th) {
            throw th;
        }
    }

    private final String j() {
        if (this.e.r()) {
            return (String) this.e.n();
        }
        return C0816j.a().b(this.g);
    }

    private final boolean k(T6 t9, long j, long j2) {
        return this.i.get(t9) == null || j - ((Long) this.i.get(t9)).longValue() > TimeUnit.SECONDS.toMillis(30L);
    }

    final /* synthetic */ String b() throws Exception {
        return C0816j.a().b(this.g);
    }

    final /* synthetic */ void c(InterfaceC0481w9 interfaceC0481w9, T6 t9, String str) {
        interfaceC0481w9.g(t9);
        String strD = interfaceC0481w9.d();
        S8 s9 = new S8();
        s9.b(this.a);
        s9.c(this.b);
        s9.h(i());
        s9.g(Boolean.TRUE);
        s9.l(strD);
        s9.j(str);
        s9.i(this.f.r() ? (String) this.f.n() : this.d.a());
        s9.d(10);
        s9.k(Integer.valueOf(this.h));
        interfaceC0481w9.e(s9);
        this.c.a(interfaceC0481w9);
    }

    public final void d(InterfaceC0481w9 interfaceC0481w9, T6 t9) {
        e(interfaceC0481w9, t9, j());
    }

    public final void e(final InterfaceC0481w9 interfaceC0481w9, final T6 t9, final String str) {
        C0187g.d().execute(new Runnable() { // from class: M4.B9
            @Override // java.lang.Runnable
            public final void run() {
                this.a.c(interfaceC0481w9, t9, str);
            }
        });
    }

    public final void f(G9 g9, T6 t9) {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (k(t9, jElapsedRealtime, 30L)) {
            this.i.put(t9, Long.valueOf(jElapsedRealtime));
            e(g9.zza(), t9, j());
        }
    }

    final /* synthetic */ void g(T6 t9, com.google.mlkit.vision.barcode.internal.h hVar) {
        InterfaceC0319i0 interfaceC0319i0 = (InterfaceC0319i0) this.j.get(t9);
        if (interfaceC0319i0 != null) {
            for (Object obj : interfaceC0319i0.q()) {
                ArrayList arrayList = new ArrayList(interfaceC0319i0.a(obj));
                Collections.sort(arrayList);
                C0423r6 c0423r6 = new C0423r6();
                Iterator it = arrayList.iterator();
                long jLongValue = 0;
                while (it.hasNext()) {
                    jLongValue += ((Long) it.next()).longValue();
                }
                c0423r6.a(Long.valueOf(jLongValue / ((long) arrayList.size())));
                c0423r6.c(Long.valueOf(a(arrayList, 100.0d)));
                c0423r6.f(Long.valueOf(a(arrayList, 75.0d)));
                c0423r6.d(Long.valueOf(a(arrayList, 50.0d)));
                c0423r6.b(Long.valueOf(a(arrayList, 25.0d)));
                c0423r6.e(Long.valueOf(a(arrayList, 0.0d)));
                e(hVar.a(obj, arrayList.size(), c0423r6.g()), t9, j());
            }
            this.j.remove(t9);
        }
    }

    final /* synthetic */ void h(final T6 t9, Object obj, long j, final com.google.mlkit.vision.barcode.internal.h hVar) {
        if (!this.j.containsKey(t9)) {
            this.j.put(t9, F.m());
        }
        ((InterfaceC0319i0) this.j.get(t9)).y(obj, Long.valueOf(j));
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (k(t9, jElapsedRealtime, 30L)) {
            this.i.put(t9, Long.valueOf(jElapsedRealtime));
            C0187g.d().execute(new Runnable() { // from class: M4.C9
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.g(t9, hVar);
                }
            });
        }
    }
}
