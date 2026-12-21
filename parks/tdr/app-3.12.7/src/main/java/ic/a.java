package ic;

import Tb.h;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: BooleanSubscription.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
public final class a implements h {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static final Xb.a f34506b = new C0345a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final AtomicReference<Xb.a> f34507a;

    public a() {
        this.f34507a = new AtomicReference<>();
    }

    public static a a() {
        return new a();
    }

    public static a c(Xb.a aVar) {
        return new a(aVar);
    }

    @Override // Tb.h
    public boolean b() {
        return this.f34507a.get() == f34506b;
    }

    @Override // Tb.h
    public final void d() {
        Xb.a andSet;
        Xb.a aVar = this.f34507a.get();
        Xb.a aVar2 = f34506b;
        if (aVar == aVar2 || (andSet = this.f34507a.getAndSet(aVar2)) == null || andSet == aVar2) {
            return;
        }
        andSet.call();
    }

    private a(Xb.a aVar) {
        this.f34507a = new AtomicReference<>(aVar);
    }

    /* JADX INFO: renamed from: ic.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: BooleanSubscription.java */
    static class C0345a implements Xb.a {
        C0345a() {
        }

        @Override // Xb.a
        public void call() {
        }
    }
}
