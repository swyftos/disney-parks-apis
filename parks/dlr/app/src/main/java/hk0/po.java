package hk0;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class po implements a1 {
    public final AtomicReference a = new AtomicReference();
    public final AtomicReference b = new AtomicReference();

    public po() {
        nn nnVar = new nn();
        a(nnVar);
        b(nnVar);
    }

    @Override // hk0.a1
    public final boolean a(Object obj) {
        if (obj == null) {
            throw new NullPointerException("Null is not a valid element");
        }
        nn nnVar = new nn(obj);
        b(nnVar).a(nnVar);
        return true;
    }

    public final nn b(nn nnVar) {
        return (nn) this.a.getAndSet(nnVar);
    }

    @Override // hk0.a1
    public final void clear() {
        while (d() != null && !isEmpty()) {
        }
    }

    @Override // hk0.a1
    public final Object d() {
        nn nnVar;
        nn nnVar2 = (nn) this.b.get();
        nn nnVar3 = (nn) nnVar2.get();
        if (nnVar3 != null) {
            Object obj = nnVar3.a;
            nnVar3.a = null;
            this.b.lazySet(nnVar3);
            return obj;
        }
        if (nnVar2 == ((nn) this.a.get())) {
            return null;
        }
        do {
            nnVar = (nn) nnVar2.get();
        } while (nnVar == null);
        Object obj2 = nnVar.a;
        nnVar.a = null;
        this.b.lazySet(nnVar);
        return obj2;
    }

    @Override // hk0.a1
    public final boolean isEmpty() {
        return ((nn) this.b.get()) == ((nn) this.a.get());
    }

    public final void a(nn nnVar) {
        this.b.lazySet(nnVar);
    }
}
