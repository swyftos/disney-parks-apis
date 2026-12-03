package Yb;

import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
import rx.exceptions.MissingBackpressureException;

/* JADX INFO: compiled from: OperatorOnBackpressureBuffer.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
public class m<T> implements Tb.c.b<T, T> {
    private final Long a = null;
    private final Xb.a b = null;
    private final Tb.a.d c = Tb.a.a;

    /* JADX INFO: compiled from: OperatorOnBackpressureBuffer.java */
    private static final class a<T> extends Tb.g<T> implements bc.b.a {
        private final AtomicLong f;
        private final Tb.g<? super T> g;
        private final bc.b i;
        private final Xb.a k;
        private final Tb.a.d l;
        private final ConcurrentLinkedQueue<Object> e = new ConcurrentLinkedQueue<>();
        private final AtomicBoolean h = new AtomicBoolean(false);
        private final Yb.b<T> j = Yb.b.e();

        public a(Tb.g<? super T> gVar, Long l, Xb.a aVar, Tb.a.d dVar) {
            this.g = gVar;
            this.f = l != null ? new AtomicLong(l.longValue()) : null;
            this.k = aVar;
            this.i = new bc.b(this);
            this.l = dVar;
        }

        private boolean k() throws Throwable {
            long j;
            boolean z;
            if (this.f == null) {
                return true;
            }
            do {
                j = this.f.get();
                if (j <= 0) {
                    try {
                        z = this.l.a() && poll() != null;
                    } catch (MissingBackpressureException e) {
                        if (this.h.compareAndSet(false, true)) {
                            d();
                            this.g.onError(e);
                        }
                    }
                    Xb.a aVar = this.k;
                    if (aVar != null) {
                        try {
                            aVar.call();
                        } catch (Throwable th) {
                            Wb.a.d(th);
                            this.i.c(th);
                            return false;
                        }
                    }
                    if (!z) {
                        return false;
                    }
                }
            } while (!this.f.compareAndSet(j, j - 1));
            return true;
        }

        @Override // Tb.d
        public void a() throws Throwable {
            if (this.h.get()) {
                return;
            }
            this.i.b();
        }

        @Override // bc.b.a
        public boolean accept(Object obj) {
            return this.j.a(this.g, obj);
        }

        @Override // bc.b.a
        public void c(Throwable th) {
            if (th != null) {
                this.g.onError(th);
            } else {
                this.g.a();
            }
        }

        @Override // Tb.d
        public void e(T t) throws Throwable {
            if (k()) {
                this.e.offer(this.j.f(t));
                this.i.a();
            }
        }

        @Override // Tb.g
        public void h() {
            i(Long.MAX_VALUE);
        }

        protected Tb.e l() {
            return this.i;
        }

        @Override // Tb.d
        public void onError(Throwable th) throws Throwable {
            if (this.h.get()) {
                return;
            }
            this.i.c(th);
        }

        @Override // bc.b.a
        public Object peek() {
            return this.e.peek();
        }

        @Override // bc.b.a
        public Object poll() {
            Object objPoll = this.e.poll();
            AtomicLong atomicLong = this.f;
            if (atomicLong != null && objPoll != null) {
                atomicLong.incrementAndGet();
            }
            return objPoll;
        }
    }

    /* JADX INFO: compiled from: OperatorOnBackpressureBuffer.java */
    private static class b {
        static final m<?> a = new m<>();
    }

    m() {
    }

    public static <T> m<T> c() {
        return (m<T>) b.a;
    }

    @Override // Xb.d
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public Tb.g<? super T> a(Tb.g<? super T> gVar) {
        a aVar = new a(gVar, this.a, this.b, this.c);
        gVar.f(aVar);
        gVar.j(aVar.l());
        return aVar;
    }
}
