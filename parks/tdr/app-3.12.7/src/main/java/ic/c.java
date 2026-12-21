package ic;

import Tb.h;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: MultipleAssignmentSubscription.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
public final class c implements h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final AtomicReference<a> f34510a = new AtomicReference<>(new a(false, e.b()));

    /* JADX INFO: compiled from: MultipleAssignmentSubscription.java */
    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final boolean f34511a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final h f34512b;

        a(boolean z10, h hVar) {
            this.f34511a = z10;
            this.f34512b = hVar;
        }

        a a(h hVar) {
            return new a(this.f34511a, hVar);
        }

        a b() {
            return new a(true, this.f34512b);
        }
    }

    public void a(h hVar) {
        a aVar;
        if (hVar == null) {
            throw new IllegalArgumentException("Subscription can not be null");
        }
        AtomicReference<a> atomicReference = this.f34510a;
        do {
            aVar = atomicReference.get();
            if (aVar.f34511a) {
                hVar.d();
                return;
            }
        } while (!O.d.a(atomicReference, aVar, aVar.a(hVar)));
    }

    @Override // Tb.h
    public boolean b() {
        return this.f34510a.get().f34511a;
    }

    @Override // Tb.h
    public void d() {
        a aVar;
        AtomicReference<a> atomicReference = this.f34510a;
        do {
            aVar = atomicReference.get();
            if (aVar.f34511a) {
                return;
            }
        } while (!O.d.a(atomicReference, aVar, aVar.b()));
        aVar.f34512b.d();
    }
}
