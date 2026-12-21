package ic;

import Tb.h;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: SerialSubscription.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
public final class d implements h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final AtomicReference<a> f34513a = new AtomicReference<>(new a(false, e.b()));

    /* JADX INFO: compiled from: SerialSubscription.java */
    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final boolean f34514a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final h f34515b;

        a(boolean z10, h hVar) {
            this.f34514a = z10;
            this.f34515b = hVar;
        }

        a a(h hVar) {
            return new a(this.f34514a, hVar);
        }

        a b() {
            return new a(true, this.f34515b);
        }
    }

    public void a(h hVar) {
        a aVar;
        if (hVar == null) {
            throw new IllegalArgumentException("Subscription can not be null");
        }
        AtomicReference<a> atomicReference = this.f34513a;
        do {
            aVar = atomicReference.get();
            if (aVar.f34514a) {
                hVar.d();
                return;
            }
        } while (!O.d.a(atomicReference, aVar, aVar.a(hVar)));
        aVar.f34515b.d();
    }

    @Override // Tb.h
    public boolean b() {
        return this.f34513a.get().f34514a;
    }

    @Override // Tb.h
    public void d() {
        a aVar;
        AtomicReference<a> atomicReference = this.f34513a;
        do {
            aVar = atomicReference.get();
            if (aVar.f34514a) {
                return;
            }
        } while (!O.d.a(atomicReference, aVar, aVar.b()));
        aVar.f34515b.d();
    }
}
