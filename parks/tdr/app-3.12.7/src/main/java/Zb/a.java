package Zb;

import Tb.e;
import Tb.g;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: SingleDelayedProducer.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
public final class a<T> extends AtomicInteger implements e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final g<? super T> f14314a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    T f14315b;

    public a(g<? super T> gVar) {
        this.f14314a = gVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static <T> void a(g<? super T> gVar, T t10) {
        if (gVar.b()) {
            return;
        }
        try {
            gVar.e(t10);
            if (gVar.b()) {
                return;
            }
            gVar.a();
        } catch (Throwable th) {
            Wb.a.f(th, gVar, t10);
        }
    }

    public void b(T t10) {
        do {
            int i10 = get();
            if (i10 != 0) {
                if (i10 == 2 && compareAndSet(2, 3)) {
                    a(this.f14314a, t10);
                    return;
                }
                return;
            }
            this.f14315b = t10;
        } while (!compareAndSet(0, 1));
    }

    @Override // Tb.e
    public void f(long j10) {
        if (j10 < 0) {
            throw new IllegalArgumentException("n >= 0 required");
        }
        if (j10 == 0) {
            return;
        }
        do {
            int i10 = get();
            if (i10 != 0) {
                if (i10 == 1 && compareAndSet(1, 3)) {
                    a(this.f14314a, this.f14315b);
                    return;
                }
                return;
            }
        } while (!compareAndSet(0, 2));
    }
}
