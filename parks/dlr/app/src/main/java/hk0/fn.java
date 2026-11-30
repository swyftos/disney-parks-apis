package hk0;

import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.jvm.internal.LongCompanionObject;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class fn extends AtomicInteger implements fp {
    public final fq0.b a;
    public final uo b;
    public final fq0.a c;
    public final ao d;
    public long e;

    public fn(fq0.b bVar, ao aoVar, uo uoVar, fl flVar) {
        this.a = bVar;
        this.b = uoVar;
        this.c = flVar;
        this.d = aoVar;
    }

    public final void a(fq0.c cVar) {
        this.b.b(cVar);
    }

    public final void b() {
        long j;
        long j2;
        if (getAndIncrement() == 0) {
            int iAddAndGet = 1;
            while (!this.b.g) {
                long j3 = this.e;
                long j4 = 0;
                if (j3 != 0) {
                    this.e = 0L;
                    uo uoVar = this.b;
                    if (!uoVar.h) {
                        if (uoVar.get() == 0 && uoVar.compareAndSet(0, 1)) {
                            long j5 = uoVar.b;
                            if (j5 != LongCompanionObject.MAX_VALUE) {
                                long j6 = j5 - j3;
                                if (j6 < 0) {
                                    w.f(new b5("More produced than requested: " + j6));
                                } else {
                                    j4 = j6;
                                }
                                uoVar.b = j4;
                            }
                            if (uoVar.decrementAndGet() != 0) {
                                uoVar.c();
                            }
                        } else {
                            AtomicLong atomicLong = uoVar.e;
                            do {
                                j = atomicLong.get();
                                if (j == LongCompanionObject.MAX_VALUE) {
                                    break;
                                }
                                j2 = j + j3;
                                if (j2 < 0) {
                                    j2 = Long.MAX_VALUE;
                                }
                            } while (!atomicLong.compareAndSet(j, j2));
                            uoVar.a();
                        }
                    }
                }
                this.c.a(this);
                iAddAndGet = addAndGet(-iAddAndGet);
                if (iAddAndGet == 0) {
                    return;
                }
            }
        }
    }

    public final void onComplete() {
        try {
            if (this.d.a()) {
                this.a.onComplete();
            } else {
                b();
            }
        } catch (Throwable th) {
            gd.a(th);
            this.a.onError(th);
        }
    }

    public final void onError(Throwable th) {
        this.a.onError(th);
    }
}
