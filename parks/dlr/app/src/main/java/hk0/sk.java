package hk0;

import java.util.Objects;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public abstract class sk extends AtomicReference implements p4 {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sk(Object obj) {
        super(obj);
        Objects.requireNonNull(obj, "value is null");
    }

    @Override // hk0.p4
    public final void b() {
        Object andSet;
        if (get() == null || (andSet = getAndSet(null)) == null) {
            return;
        }
        ((Runnable) andSet).run();
    }

    public final boolean c() {
        return get() == null;
    }
}
