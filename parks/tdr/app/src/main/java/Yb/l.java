package Yb;

import java.util.Queue;
import java.util.concurrent.atomic.AtomicLong;
import rx.exceptions.MissingBackpressureException;
import rx.internal.util.unsafe.s;
import rx.internal.util.unsafe.z;

/* JADX INFO: compiled from: OperatorObserveOn.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
public final class l<T> implements Tb.c.b<T, T> {
    private final Tb.f a;
    private final boolean b;
    private final int c;

    /* JADX INFO: compiled from: OperatorObserveOn.java */
    private static final class a<T> extends Tb.g<T> implements Xb.a {
        final Tb.g<? super T> e;
        final Tb.f.a f;
        final boolean h;
        final Queue<Object> i;
        final int j;
        volatile boolean k;
        Throwable n;
        long o;
        final AtomicLong l = new AtomicLong();
        final AtomicLong m = new AtomicLong();
        final b<T> g = b.e();

        /* JADX INFO: renamed from: Yb.l$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: OperatorObserveOn.java */
        class C0058a implements Tb.e {
            C0058a() {
            }

            @Override // Tb.e
            public void f(long j) {
                if (j > 0) {
                    Yb.a.b(a.this.l, j);
                    a.this.m();
                }
            }
        }

        public a(Tb.f fVar, Tb.g<? super T> gVar, boolean z, int i) {
            this.e = gVar;
            this.f = fVar.a();
            this.h = z;
            i = i <= 0 ? bc.g.c : i;
            this.j = i - (i >> 2);
            if (z.b()) {
                this.i = new s(i);
            } else {
                this.i = new cc.b(i);
            }
            i(i);
        }

        @Override // Tb.d
        public void a() {
            if (b() || this.k) {
                return;
            }
            this.k = true;
            m();
        }

        @Override // Xb.a
        public void call() {
            long j = this.o;
            Queue<Object> queue = this.i;
            Tb.g<? super T> gVar = this.e;
            b<T> bVar = this.g;
            long jAddAndGet = 1;
            do {
                long j2 = this.l.get();
                while (j2 != j) {
                    boolean z = this.k;
                    Object objPoll = queue.poll();
                    boolean z2 = objPoll == null;
                    if (k(z, z2, gVar, queue)) {
                        return;
                    }
                    if (z2) {
                        break;
                    }
                    gVar.e(bVar.d(objPoll));
                    j++;
                    if (j == this.j) {
                        long jC = Yb.a.c(this.l, j);
                        i(j);
                        j2 = jC;
                        j = 0;
                    }
                }
                if (j2 == j && k(this.k, queue.isEmpty(), gVar, queue)) {
                    return;
                }
                this.o = j;
                jAddAndGet = this.m.addAndGet(-jAddAndGet);
            } while (jAddAndGet != 0);
        }

        @Override // Tb.d
        public void e(T t) {
            if (b() || this.k) {
                return;
            }
            if (this.i.offer(this.g.f(t))) {
                m();
            } else {
                onError(new MissingBackpressureException());
            }
        }

        boolean k(boolean z, boolean z2, Tb.g<? super T> gVar, Queue<Object> queue) {
            if (gVar.b()) {
                queue.clear();
                return true;
            }
            if (!z) {
                return false;
            }
            if (this.h) {
                if (!z2) {
                    return false;
                }
                Throwable th = this.n;
                try {
                    if (th != null) {
                        gVar.onError(th);
                    } else {
                        gVar.a();
                    }
                    this = (a<T>) this.f;
                    this.d();
                    return false;
                } catch (Throwable th2) {
                    this.f.d();
                    throw th2;
                }
            }
            Throwable th3 = this.n;
            if (th3 != null) {
                queue.clear();
                try {
                    gVar.onError(th3);
                    return true;
                } finally {
                    this.f.d();
                }
            }
            if (!z2) {
                return false;
            }
            try {
                gVar.a();
                return true;
            } finally {
                this.f.d();
            }
        }

        void l() {
            Tb.g<? super T> gVar = this.e;
            gVar.j(new C0058a());
            gVar.f(this.f);
            gVar.f(this);
        }

        protected void m() {
            if (this.m.getAndIncrement() == 0) {
                this.f.c(this);
            }
        }

        @Override // Tb.d
        public void onError(Throwable th) {
            if (b() || this.k) {
                fc.d.b().a().a(th);
                return;
            }
            this.n = th;
            this.k = true;
            m();
        }
    }

    public l(Tb.f fVar, boolean z, int i) {
        this.a = fVar;
        this.b = z;
        this.c = i <= 0 ? bc.g.c : i;
    }

    @Override // Xb.d
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public Tb.g<? super T> a(Tb.g<? super T> gVar) {
        a aVar = new a(this.a, gVar, this.b, this.c);
        aVar.l();
        return aVar;
    }
}
