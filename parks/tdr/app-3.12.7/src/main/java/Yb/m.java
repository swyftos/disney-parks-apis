package Yb;

import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
import rx.exceptions.MissingBackpressureException;

/* JADX INFO: compiled from: OperatorOnBackpressureBuffer.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
public class m<T> implements Tb.c.b<T, T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Long f13875a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Xb.a f13876b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Tb.a.d f13877c = Tb.a.f11423a;

    /* JADX INFO: compiled from: OperatorOnBackpressureBuffer.java */
    private static final class a<T> extends Tb.g<T> implements bc.b.a {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final AtomicLong f13879f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final Tb.g<? super T> f13880g;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private final bc.b f13882i;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private final Xb.a f13884k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private final Tb.a.d f13885l;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final ConcurrentLinkedQueue<Object> f13878e = new ConcurrentLinkedQueue<>();

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private final AtomicBoolean f13881h = new AtomicBoolean(false);

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private final Yb.b<T> f13883j = Yb.b.e();

        public a(Tb.g<? super T> gVar, Long l10, Xb.a aVar, Tb.a.d dVar) {
            this.f13880g = gVar;
            this.f13879f = l10 != null ? new AtomicLong(l10.longValue()) : null;
            this.f13884k = aVar;
            this.f13882i = new bc.b(this);
            this.f13885l = dVar;
        }

        private boolean k() throws Throwable {
            long j10;
            boolean z10;
            if (this.f13879f == null) {
                return true;
            }
            do {
                j10 = this.f13879f.get();
                if (j10 <= 0) {
                    try {
                        z10 = this.f13885l.a() && poll() != null;
                    } catch (MissingBackpressureException e10) {
                        if (this.f13881h.compareAndSet(false, true)) {
                            d();
                            this.f13880g.onError(e10);
                        }
                    }
                    Xb.a aVar = this.f13884k;
                    if (aVar != null) {
                        try {
                            aVar.call();
                        } catch (Throwable th) {
                            Wb.a.d(th);
                            this.f13882i.c(th);
                            return false;
                        }
                    }
                    if (!z10) {
                        return false;
                    }
                }
            } while (!this.f13879f.compareAndSet(j10, j10 - 1));
            return true;
        }

        @Override // Tb.d
        public void a() throws Throwable {
            if (this.f13881h.get()) {
                return;
            }
            this.f13882i.b();
        }

        @Override // bc.b.a
        public boolean accept(Object obj) {
            return this.f13883j.a(this.f13880g, obj);
        }

        @Override // bc.b.a
        public void c(Throwable th) {
            if (th != null) {
                this.f13880g.onError(th);
            } else {
                this.f13880g.a();
            }
        }

        @Override // Tb.d
        public void e(T t10) throws Throwable {
            if (k()) {
                this.f13878e.offer(this.f13883j.f(t10));
                this.f13882i.a();
            }
        }

        @Override // Tb.g
        public void h() {
            i(Long.MAX_VALUE);
        }

        protected Tb.e l() {
            return this.f13882i;
        }

        @Override // Tb.d
        public void onError(Throwable th) throws Throwable {
            if (this.f13881h.get()) {
                return;
            }
            this.f13882i.c(th);
        }

        @Override // bc.b.a
        public Object peek() {
            return this.f13878e.peek();
        }

        @Override // bc.b.a
        public Object poll() {
            Object objPoll = this.f13878e.poll();
            AtomicLong atomicLong = this.f13879f;
            if (atomicLong != null && objPoll != null) {
                atomicLong.incrementAndGet();
            }
            return objPoll;
        }
    }

    /* JADX INFO: compiled from: OperatorOnBackpressureBuffer.java */
    private static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final m<?> f13886a = new m<>();
    }

    m() {
    }

    public static <T> m<T> c() {
        return (m<T>) b.f13886a;
    }

    @Override // Xb.d
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public Tb.g<? super T> a(Tb.g<? super T> gVar) {
        a aVar = new a(gVar, this.f13875a, this.f13876b, this.f13877c);
        gVar.f(aVar);
        gVar.j(aVar.l());
        return aVar;
    }
}
