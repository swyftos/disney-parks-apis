package com.google.android.gms.internal.measurement;

import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class X {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final C2655b1 f27311a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    C1 f27312b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final C2661c f27313c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final L6 f27314d;

    public X() {
        C2655b1 c2655b1 = new C2655b1();
        this.f27311a = c2655b1;
        this.f27312b = c2655b1.f27363b.a();
        this.f27313c = new C2661c();
        this.f27314d = new L6();
        c2655b1.f27365d.a("internal.registerCallback", new Callable() { // from class: com.google.android.gms.internal.measurement.a
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.f27348a.b();
            }
        });
        c2655b1.f27365d.a("internal.eventLogger", new Callable() { // from class: com.google.android.gms.internal.measurement.B
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return new F3(this.f26994a.f27313c);
            }
        });
    }

    public final C2661c a() {
        return this.f27313c;
    }

    final /* synthetic */ AbstractC2717j b() throws Exception {
        return new H6(this.f27314d);
    }

    public final void c(V1 v10) throws zzd {
        AbstractC2717j abstractC2717j;
        try {
            this.f27312b = this.f27311a.f27363b.a();
            if (this.f27311a.a(this.f27312b, (C2648a2[]) v10.y().toArray(new C2648a2[0])) instanceof C2701h) {
                throw new IllegalStateException("Program loading failed");
            }
            for (T1 t10 : v10.w().z()) {
                List listY = t10.y();
                String strX = t10.x();
                Iterator it = listY.iterator();
                while (it.hasNext()) {
                    InterfaceC2769q interfaceC2769qA = this.f27311a.a(this.f27312b, (C2648a2) it.next());
                    if (!(interfaceC2769qA instanceof C2748n)) {
                        throw new IllegalArgumentException("Invalid rule definition");
                    }
                    C1 c10 = this.f27312b;
                    if (c10.h(strX)) {
                        InterfaceC2769q interfaceC2769qD = c10.d(strX);
                        if (!(interfaceC2769qD instanceof AbstractC2717j)) {
                            throw new IllegalStateException("Invalid function name: ".concat(String.valueOf(strX)));
                        }
                        abstractC2717j = (AbstractC2717j) interfaceC2769qD;
                    } else {
                        abstractC2717j = null;
                    }
                    if (abstractC2717j == null) {
                        throw new IllegalStateException("Rule function is undefined: ".concat(String.valueOf(strX)));
                    }
                    abstractC2717j.c(this.f27312b, Collections.singletonList(interfaceC2769qA));
                }
            }
        } catch (Throwable th) {
            throw new zzd(th);
        }
    }

    public final void d(String str, Callable callable) {
        this.f27311a.f27365d.a(str, callable);
    }

    public final boolean e(C2653b c2653b) throws zzd {
        try {
            this.f27313c.d(c2653b);
            this.f27311a.f27364c.g("runtime.counter", new C2709i(Double.valueOf(0.0d)));
            this.f27314d.b(this.f27312b.a(), this.f27313c);
            return g() || f();
        } catch (Throwable th) {
            throw new zzd(th);
        }
    }

    public final boolean f() {
        return !this.f27313c.c().isEmpty();
    }

    public final boolean g() {
        C2661c c2661c = this.f27313c;
        return !c2661c.b().equals(c2661c.a());
    }
}
