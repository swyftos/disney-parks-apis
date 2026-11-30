package hk0;

import java.util.Objects;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public enum up implements fq0.c {
    CANCELLED;

    public static void a(AtomicReference atomicReference, AtomicLong atomicLong, fq0.c cVar) {
        Objects.requireNonNull(cVar, "s is null");
        if (a0.d1.a(atomicReference, (Object) null, cVar)) {
            long andSet = atomicLong.getAndSet(0L);
            if (andSet != 0) {
                cVar.request(andSet);
                return;
            }
            return;
        }
        cVar.cancel();
        if (atomicReference.get() != CANCELLED) {
            w.f(new b5("Subscription already set!"));
        }
    }

    public final void cancel() {
    }

    public final void request(long j) {
    }
}
