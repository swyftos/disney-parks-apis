package bc;

import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: ScalarSynchronousObservable.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
public final class i<T> extends Tb.c<T> {
    static fc.b d = fc.d.b().c();
    static final boolean e = Boolean.valueOf(System.getProperty("rx.just.strong-mode", "false")).booleanValue();
    final T c;

    /* JADX INFO: compiled from: ScalarSynchronousObservable.java */
    class a implements Xb.d<Xb.a, Tb.h> {
        final /* synthetic */ ac.b a;

        a(ac.b bVar) {
            this.a = bVar;
        }

        @Override // Xb.d
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public Tb.h a(Xb.a aVar) {
            return this.a.b(aVar);
        }
    }

    /* JADX INFO: compiled from: ScalarSynchronousObservable.java */
    class b implements Xb.d<Xb.a, Tb.h> {
        final /* synthetic */ Tb.f a;

        /* JADX INFO: compiled from: ScalarSynchronousObservable.java */
        class a implements Xb.a {
            final /* synthetic */ Xb.a a;
            final /* synthetic */ Tb.f.a b;

            a(Xb.a aVar, Tb.f.a aVar2) {
                this.a = aVar;
                this.b = aVar2;
            }

            @Override // Xb.a
            public void call() {
                try {
                    this.a.call();
                } finally {
                    this.b.d();
                }
            }
        }

        b(Tb.f fVar) {
            this.a = fVar;
        }

        @Override // Xb.d
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public Tb.h a(Xb.a aVar) {
            Tb.f.a aVarA = this.a.a();
            aVarA.c(new a(aVar, aVarA));
            return aVarA;
        }
    }

    /* JADX INFO: compiled from: ScalarSynchronousObservable.java */
    static final class c<T> implements Tb.c.a<T> {
        final T a;
        final Xb.d<Xb.a, Tb.h> b;

        c(T t, Xb.d<Xb.a, Tb.h> dVar) {
            this.a = t;
            this.b = dVar;
        }

        @Override // Xb.b
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(Tb.g<? super T> gVar) {
            gVar.j(new d(gVar, this.a, this.b));
        }
    }

    /* JADX INFO: compiled from: ScalarSynchronousObservable.java */
    static final class d<T> extends AtomicBoolean implements Tb.e, Xb.a {
        final Tb.g<? super T> a;
        final T b;
        final Xb.d<Xb.a, Tb.h> c;

        public d(Tb.g<? super T> gVar, T t, Xb.d<Xb.a, Tb.h> dVar) {
            this.a = gVar;
            this.b = t;
            this.c = dVar;
        }

        @Override // Xb.a
        public void call() {
            Tb.g<? super T> gVar = this.a;
            if (gVar.b()) {
                return;
            }
            T t = this.b;
            try {
                gVar.e(t);
                if (gVar.b()) {
                    return;
                }
                gVar.a();
            } catch (Throwable th) {
                Wb.a.f(th, gVar, t);
            }
        }

        @Override // Tb.e
        public void f(long j) {
            if (j < 0) {
                throw new IllegalArgumentException("n >= 0 required but it was " + j);
            }
            if (j == 0 || !compareAndSet(false, true)) {
                return;
            }
            this.a.f(this.c.a(this));
        }

        @Override // java.util.concurrent.atomic.AtomicBoolean
        public String toString() {
            return "ScalarAsyncProducer[" + this.b + ", " + get() + "]";
        }
    }

    public Tb.c<T> B(Tb.f fVar) {
        return Tb.c.g(new c(this.c, fVar instanceof ac.b ? new a((ac.b) fVar) : new b(fVar)));
    }
}
