package ic;

import Tb.h;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: BooleanSubscription.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
public final class a implements h {
    static final Xb.a b = new C0083a();
    final AtomicReference<Xb.a> a;

    public a() {
        this.a = new AtomicReference<>();
    }

    public static a a() {
        return new a();
    }

    public static a c(Xb.a aVar) {
        return new a(aVar);
    }

    @Override // Tb.h
    public boolean b() {
        return this.a.get() == b;
    }

    @Override // Tb.h
    public final void d() {
        Xb.a andSet;
        Xb.a aVar = this.a.get();
        Xb.a aVar2 = b;
        if (aVar == aVar2 || (andSet = this.a.getAndSet(aVar2)) == null || andSet == aVar2) {
            return;
        }
        andSet.call();
    }

    private a(Xb.a aVar) {
        this.a = new AtomicReference<>(aVar);
    }

    /* JADX INFO: renamed from: ic.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: BooleanSubscription.java */
    static class C0083a implements Xb.a {
        C0083a() {
        }

        @Override // Xb.a
        public void call() {
        }
    }
}
