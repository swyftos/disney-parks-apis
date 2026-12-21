package Yb;

import java.util.Queue;
import java.util.concurrent.atomic.AtomicLong;
import rx.exceptions.MissingBackpressureException;
import rx.internal.util.unsafe.s;
import rx.internal.util.unsafe.z;

/* JADX INFO: compiled from: OperatorObserveOn.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
public final class l<T> implements Tb.c.b<T, T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Tb.f f13860a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f13861b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f13862c;

    /* JADX INFO: compiled from: OperatorObserveOn.java */
    private static final class a<T> extends Tb.g<T> implements Xb.a {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final Tb.g<? super T> f13863e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final Tb.f.a f13864f;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final boolean f13866h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final Queue<Object> f13867i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        final int f13868j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        volatile boolean f13869k;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        Throwable f13872n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        long f13873o;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final AtomicLong f13870l = new AtomicLong();

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        final AtomicLong f13871m = new AtomicLong();

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final b<T> f13865g = b.e();

        /* JADX INFO: renamed from: Yb.l$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: OperatorObserveOn.java */
        class C0157a implements Tb.e {
            C0157a() {
            }

            @Override // Tb.e
            public void f(long j10) {
                if (j10 > 0) {
                    Yb.a.b(a.this.f13870l, j10);
                    a.this.m();
                }
            }
        }

        public a(Tb.f fVar, Tb.g<? super T> gVar, boolean z10, int i10) {
            this.f13863e = gVar;
            this.f13864f = fVar.a();
            this.f13866h = z10;
            i10 = i10 <= 0 ? bc.g.f22932c : i10;
            this.f13868j = i10 - (i10 >> 2);
            if (z.b()) {
                this.f13867i = new s(i10);
            } else {
                this.f13867i = new cc.b(i10);
            }
            i(i10);
        }

        @Override // Tb.d
        public void a() {
            if (b() || this.f13869k) {
                return;
            }
            this.f13869k = true;
            m();
        }

        @Override // Xb.a
        public void call() {
            long j10 = this.f13873o;
            Queue<Object> queue = this.f13867i;
            Tb.g<? super T> gVar = this.f13863e;
            b<T> bVar = this.f13865g;
            long jAddAndGet = 1;
            do {
                long j11 = this.f13870l.get();
                while (j11 != j10) {
                    boolean z10 = this.f13869k;
                    Object objPoll = queue.poll();
                    boolean z11 = objPoll == null;
                    if (k(z10, z11, gVar, queue)) {
                        return;
                    }
                    if (z11) {
                        break;
                    }
                    gVar.e(bVar.d(objPoll));
                    j10++;
                    if (j10 == this.f13868j) {
                        long jC = Yb.a.c(this.f13870l, j10);
                        i(j10);
                        j11 = jC;
                        j10 = 0;
                    }
                }
                if (j11 == j10 && k(this.f13869k, queue.isEmpty(), gVar, queue)) {
                    return;
                }
                this.f13873o = j10;
                jAddAndGet = this.f13871m.addAndGet(-jAddAndGet);
            } while (jAddAndGet != 0);
        }

        @Override // Tb.d
        public void e(T t10) {
            if (b() || this.f13869k) {
                return;
            }
            if (this.f13867i.offer(this.f13865g.f(t10))) {
                m();
            } else {
                onError(new MissingBackpressureException());
            }
        }

        boolean k(boolean z10, boolean z11, Tb.g<? super T> gVar, Queue<Object> queue) {
            if (gVar.b()) {
                queue.clear();
                return true;
            }
            if (!z10) {
                return false;
            }
            if (this.f13866h) {
                if (!z11) {
                    return false;
                }
                Throwable th = this.f13872n;
                try {
                    if (th != null) {
                        gVar.onError(th);
                    } else {
                        gVar.a();
                    }
                    this = (a<T>) this.f13864f;
                    this.d();
                    return false;
                } catch (Throwable th2) {
                    this.f13864f.d();
                    throw th2;
                }
            }
            Throwable th3 = this.f13872n;
            if (th3 != null) {
                queue.clear();
                try {
                    gVar.onError(th3);
                    return true;
                } finally {
                    this.f13864f.d();
                }
            }
            if (!z11) {
                return false;
            }
            try {
                gVar.a();
                return true;
            } finally {
                this.f13864f.d();
            }
        }

        void l() {
            Tb.g<? super T> gVar = this.f13863e;
            gVar.j(new C0157a());
            gVar.f(this.f13864f);
            gVar.f(this);
        }

        protected void m() {
            if (this.f13871m.getAndIncrement() == 0) {
                this.f13864f.c(this);
            }
        }

        @Override // Tb.d
        public void onError(Throwable th) {
            if (b() || this.f13869k) {
                fc.d.b().a().a(th);
                return;
            }
            this.f13872n = th;
            this.f13869k = true;
            m();
        }
    }

    public l(Tb.f fVar, boolean z10, int i10) {
        this.f13860a = fVar;
        this.f13861b = z10;
        this.f13862c = i10 <= 0 ? bc.g.f22932c : i10;
    }

    @Override // Xb.d
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public Tb.g<? super T> a(Tb.g<? super T> gVar) {
        a aVar = new a(this.f13860a, gVar, this.f13861b, this.f13862c);
        aVar.l();
        return aVar;
    }
}
