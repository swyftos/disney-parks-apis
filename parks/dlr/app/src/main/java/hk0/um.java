package hk0;

import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.jvm.internal.LongCompanionObject;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class um extends AtomicInteger implements fp, fq0.c {
    public final fq0.b a;
    public final xm b = new xm();
    public final AtomicLong c = new AtomicLong();
    public final AtomicReference d = new AtomicReference();
    public final AtomicBoolean e = new AtomicBoolean();
    public volatile boolean f;

    public um(fq0.b bVar) {
        this.a = bVar;
    }

    public final void a(fq0.c cVar) {
        if (this.e.compareAndSet(false, true)) {
            this.a.a(this);
            up.a(this.d, this.c, cVar);
        } else {
            cVar.cancel();
            cancel();
            onError(new IllegalStateException("§2.12 violated: onSubscribe must be called at most once"));
        }
    }

    public final void cancel() {
        fq0.c cVar;
        if (this.f) {
            return;
        }
        AtomicReference atomicReference = this.d;
        fq0.c cVar2 = (fq0.c) atomicReference.get();
        up upVar = up.CANCELLED;
        if (cVar2 == upVar || (cVar = (fq0.c) atomicReference.getAndSet(upVar)) == upVar || cVar == null) {
            return;
        }
        cVar.cancel();
    }

    public final void onComplete() {
        this.f = true;
        fq0.b bVar = this.a;
        xm xmVar = this.b;
        if (getAndIncrement() == 0) {
            xmVar.a(bVar);
        }
    }

    public final void onError(Throwable th) {
        this.f = true;
        fq0.b bVar = this.a;
        xm xmVar = this.b;
        if (xmVar.d(th) && getAndIncrement() == 0) {
            xmVar.a(bVar);
        }
    }

    public final void request(long j) {
        long j2;
        long j3;
        if (j <= 0) {
            cancel();
            onError(new IllegalArgumentException("§3.9 violated: positive request amount required but it was " + j));
            return;
        }
        AtomicReference atomicReference = this.d;
        AtomicLong atomicLong = this.c;
        fq0.c cVar = (fq0.c) atomicReference.get();
        if (cVar != null) {
            cVar.request(j);
            return;
        }
        if (j <= 0) {
            w.f(new IllegalArgumentException("n > 0 required but it was " + j));
            return;
        }
        do {
            j2 = atomicLong.get();
            j3 = LongCompanionObject.MAX_VALUE;
            if (j2 == LongCompanionObject.MAX_VALUE) {
                break;
            }
            long j4 = j2 + j;
            if (j4 >= 0) {
                j3 = j4;
            }
        } while (!atomicLong.compareAndSet(j2, j3));
        fq0.c cVar2 = (fq0.c) atomicReference.get();
        if (cVar2 != null) {
            long andSet = atomicLong.getAndSet(0L);
            if (andSet != 0) {
                cVar2.request(andSet);
            }
        }
    }
}
