package com.google.android.gms.internal.measurement;

import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class X {
    final C0866b1 a;
    C1 b;
    final C0872c c;
    private final L6 d;

    public X() {
        C0866b1 c0866b1 = new C0866b1();
        this.a = c0866b1;
        this.b = c0866b1.b.a();
        this.c = new C0872c();
        this.d = new L6();
        c0866b1.d.a("internal.registerCallback", new Callable() { // from class: com.google.android.gms.internal.measurement.a
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.a.b();
            }
        });
        c0866b1.d.a("internal.eventLogger", new Callable() { // from class: com.google.android.gms.internal.measurement.B
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return new F3(this.a.c);
            }
        });
    }

    public final C0872c a() {
        return this.c;
    }

    final /* synthetic */ AbstractC0928j b() throws Exception {
        return new H6(this.d);
    }

    public final void c(V1 v1) throws zzd {
        AbstractC0928j abstractC0928j;
        try {
            this.b = this.a.b.a();
            if (this.a.a(this.b, (C0859a2[]) v1.y().toArray(new C0859a2[0])) instanceof C0912h) {
                throw new IllegalStateException("Program loading failed");
            }
            for (T1 t1 : v1.w().z()) {
                List listY = t1.y();
                String strX = t1.x();
                Iterator it = listY.iterator();
                while (it.hasNext()) {
                    InterfaceC0980q interfaceC0980qA = this.a.a(this.b, (C0859a2) it.next());
                    if (!(interfaceC0980qA instanceof C0959n)) {
                        throw new IllegalArgumentException("Invalid rule definition");
                    }
                    C1 c1 = this.b;
                    if (c1.h(strX)) {
                        InterfaceC0980q interfaceC0980qD = c1.d(strX);
                        if (!(interfaceC0980qD instanceof AbstractC0928j)) {
                            throw new IllegalStateException("Invalid function name: ".concat(String.valueOf(strX)));
                        }
                        abstractC0928j = (AbstractC0928j) interfaceC0980qD;
                    } else {
                        abstractC0928j = null;
                    }
                    if (abstractC0928j == null) {
                        throw new IllegalStateException("Rule function is undefined: ".concat(String.valueOf(strX)));
                    }
                    abstractC0928j.c(this.b, Collections.singletonList(interfaceC0980qA));
                }
            }
        } catch (Throwable th) {
            throw new zzd(th);
        }
    }

    public final void d(String str, Callable callable) {
        this.a.d.a(str, callable);
    }

    public final boolean e(C0864b c0864b) throws zzd {
        try {
            this.c.d(c0864b);
            this.a.c.g("runtime.counter", new C0920i(Double.valueOf(0.0d)));
            this.d.b(this.b.a(), this.c);
            return g() || f();
        } catch (Throwable th) {
            throw new zzd(th);
        }
    }

    public final boolean f() {
        return !this.c.c().isEmpty();
    }

    public final boolean g() {
        C0872c c0872c = this.c;
        return !c0872c.b().equals(c0872c.a());
    }
}
