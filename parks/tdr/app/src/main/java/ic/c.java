package ic;

import Tb.h;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: MultipleAssignmentSubscription.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
public final class c implements h {
    final AtomicReference<a> a = new AtomicReference<>(new a(false, e.b()));

    /* JADX INFO: compiled from: MultipleAssignmentSubscription.java */
    private static final class a {
        final boolean a;
        final h b;

        a(boolean z, h hVar) {
            this.a = z;
            this.b = hVar;
        }

        a a(h hVar) {
            return new a(this.a, hVar);
        }

        a b() {
            return new a(true, this.b);
        }
    }

    public void a(h hVar) {
        a aVar;
        if (hVar == null) {
            throw new IllegalArgumentException("Subscription can not be null");
        }
        AtomicReference<a> atomicReference = this.a;
        do {
            aVar = atomicReference.get();
            if (aVar.a) {
                hVar.d();
                return;
            }
        } while (!O.d.a(atomicReference, aVar, aVar.a(hVar)));
    }

    @Override // Tb.h
    public boolean b() {
        return this.a.get().a;
    }

    @Override // Tb.h
    public void d() {
        a aVar;
        AtomicReference<a> atomicReference = this.a;
        do {
            aVar = atomicReference.get();
            if (aVar.a) {
                return;
            }
        } while (!O.d.a(atomicReference, aVar, aVar.b()));
        aVar.b.d();
    }
}
