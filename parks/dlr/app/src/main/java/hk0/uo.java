package hk0;

import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.jvm.internal.LongCompanionObject;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class uo extends AtomicInteger implements fq0.c {
    public fq0.c a;
    public long b;
    public volatile boolean g;
    public boolean h;
    public final boolean f = false;
    public final AtomicReference c = new AtomicReference();
    public final AtomicLong d = new AtomicLong();
    public final AtomicLong e = new AtomicLong();

    public final void a() {
        if (getAndIncrement() != 0) {
            return;
        }
        c();
    }

    public final void b(fq0.c cVar) {
        if (this.g) {
            cVar.cancel();
            return;
        }
        Objects.requireNonNull(cVar, "s is null");
        if (get() != 0 || !compareAndSet(0, 1)) {
            fq0.c cVar2 = (fq0.c) this.c.getAndSet(cVar);
            if (cVar2 != null && this.f) {
                cVar2.cancel();
            }
            a();
            return;
        }
        fq0.c cVar3 = this.a;
        if (cVar3 != null && this.f) {
            cVar3.cancel();
        }
        this.a = cVar;
        long j = this.b;
        if (decrementAndGet() != 0) {
            c();
        }
        if (j != 0) {
            cVar.request(j);
        }
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0086 A[PHI: r14
  0x0086: PHI (r14v5 long) = (r14v4 long), (r14v7 long) binds: [B:25:0x0064, B:27:0x0069] A[DONT_GENERATE, DONT_INLINE]] */
    public final void c() {
        long j;
        int iAddAndGet = 1;
        long j2 = 0;
        long j3 = 0;
        fq0.c cVar = null;
        while (true) {
            fq0.c cVar2 = (fq0.c) this.c.get();
            if (cVar2 != null) {
                cVar2 = (fq0.c) this.c.getAndSet(null);
            }
            long andSet = this.d.get();
            if (andSet != j2) {
                andSet = this.d.getAndSet(j2);
            }
            long andSet2 = this.e.get();
            if (andSet2 != j2) {
                andSet2 = this.e.getAndSet(j2);
            }
            fq0.c cVar3 = this.a;
            if (this.g) {
                if (cVar3 != null) {
                    cVar3.cancel();
                    this.a = null;
                }
                if (cVar2 != null) {
                    cVar2.cancel();
                }
                j = j2;
            } else {
                long j4 = this.b;
                if (j4 != LongCompanionObject.MAX_VALUE) {
                    j4 += andSet;
                    if (j4 < j2) {
                        j4 = Long.MAX_VALUE;
                    }
                    if (j4 != LongCompanionObject.MAX_VALUE) {
                        j4 -= andSet2;
                        if (j4 < j2) {
                            j = j2;
                            w.f(new b5("More produced than requested: " + j4));
                            j4 = j;
                        } else {
                            j = j2;
                        }
                    } else {
                        j = j2;
                    }
                    this.b = j4;
                } else {
                    j = j2;
                }
                if (cVar2 != null) {
                    if (cVar3 != null && this.f) {
                        cVar3.cancel();
                    }
                    this.a = cVar2;
                    if (j4 != j) {
                        j3 += j4;
                        if (j3 < j) {
                            j3 = Long.MAX_VALUE;
                        }
                        cVar = cVar2;
                    }
                } else if (cVar3 != null && andSet != j) {
                    j3 += andSet;
                    if (j3 < j) {
                        j3 = Long.MAX_VALUE;
                    }
                    cVar = cVar3;
                }
            }
            iAddAndGet = addAndGet(-iAddAndGet);
            if (iAddAndGet == 0) {
                break;
            } else {
                j2 = j;
            }
        }
        if (j3 != j) {
            cVar.request(j3);
        }
    }

    public final void cancel() {
        if (this.g) {
            return;
        }
        this.g = true;
        a();
    }

    public final void request(long j) {
        long j2;
        long j3;
        if (j <= 0) {
            w.f(new IllegalArgumentException("n > 0 required but it was " + j));
            return;
        }
        if (this.h) {
            return;
        }
        if (get() != 0 || !compareAndSet(0, 1)) {
            AtomicLong atomicLong = this.d;
            do {
                j2 = atomicLong.get();
                if (j2 == LongCompanionObject.MAX_VALUE) {
                    break;
                }
                j3 = j2 + j;
                if (j3 < 0) {
                    j3 = Long.MAX_VALUE;
                }
            } while (!atomicLong.compareAndSet(j2, j3));
            a();
            return;
        }
        long j4 = this.b;
        if (j4 != LongCompanionObject.MAX_VALUE) {
            long j5 = j4 + j;
            if (j5 < 0) {
                j5 = Long.MAX_VALUE;
            }
            this.b = j5;
            if (j5 == LongCompanionObject.MAX_VALUE) {
                this.h = true;
            }
        }
        fq0.c cVar = this.a;
        if (decrementAndGet() != 0) {
            c();
        }
        if (cVar != null) {
            cVar.request(j);
        }
    }
}
