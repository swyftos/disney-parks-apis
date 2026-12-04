package Zb;

import Tb.e;
import Tb.g;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: SingleDelayedProducer.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
public final class a<T> extends AtomicInteger implements e {
    final g<? super T> a;
    T b;

    public a(g<? super T> gVar) {
        this.a = gVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static <T> void a(g<? super T> gVar, T t) {
        if (gVar.b()) {
            return;
        }
        try {
            gVar.e(t);
            if (gVar.b()) {
                return;
            }
            gVar.a();
        } catch (Throwable th) {
            Wb.a.f(th, gVar, t);
        }
    }

    public void b(T t) {
        do {
            int i = get();
            if (i != 0) {
                if (i == 2 && compareAndSet(2, 3)) {
                    a(this.a, t);
                    return;
                }
                return;
            }
            this.b = t;
        } while (!compareAndSet(0, 1));
    }

    @Override // Tb.e
    public void f(long j) {
        if (j < 0) {
            throw new IllegalArgumentException("n >= 0 required");
        }
        if (j == 0) {
            return;
        }
        do {
            int i = get();
            if (i != 0) {
                if (i == 1 && compareAndSet(1, 3)) {
                    a(this.a, this.b);
                    return;
                }
                return;
            }
        } while (!compareAndSet(0, 2));
    }
}
