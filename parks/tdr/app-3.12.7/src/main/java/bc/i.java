package bc;

import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: ScalarSynchronousObservable.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
public final class i<T> extends Tb.c<T> {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    static fc.b f22937d = fc.d.b().c();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    static final boolean f22938e = Boolean.valueOf(System.getProperty("rx.just.strong-mode", "false")).booleanValue();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final T f22939c;

    /* JADX INFO: compiled from: ScalarSynchronousObservable.java */
    class a implements Xb.d<Xb.a, Tb.h> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ac.b f22940a;

        a(ac.b bVar) {
            this.f22940a = bVar;
        }

        @Override // Xb.d
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public Tb.h a(Xb.a aVar) {
            return this.f22940a.b(aVar);
        }
    }

    /* JADX INFO: compiled from: ScalarSynchronousObservable.java */
    class b implements Xb.d<Xb.a, Tb.h> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Tb.f f22942a;

        /* JADX INFO: compiled from: ScalarSynchronousObservable.java */
        class a implements Xb.a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ Xb.a f22944a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ Tb.f.a f22945b;

            a(Xb.a aVar, Tb.f.a aVar2) {
                this.f22944a = aVar;
                this.f22945b = aVar2;
            }

            @Override // Xb.a
            public void call() {
                try {
                    this.f22944a.call();
                } finally {
                    this.f22945b.d();
                }
            }
        }

        b(Tb.f fVar) {
            this.f22942a = fVar;
        }

        @Override // Xb.d
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public Tb.h a(Xb.a aVar) {
            Tb.f.a aVarA = this.f22942a.a();
            aVarA.c(new a(aVar, aVarA));
            return aVarA;
        }
    }

    /* JADX INFO: compiled from: ScalarSynchronousObservable.java */
    static final class c<T> implements Tb.c.a<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final T f22947a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final Xb.d<Xb.a, Tb.h> f22948b;

        c(T t10, Xb.d<Xb.a, Tb.h> dVar) {
            this.f22947a = t10;
            this.f22948b = dVar;
        }

        @Override // Xb.b
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(Tb.g<? super T> gVar) {
            gVar.j(new d(gVar, this.f22947a, this.f22948b));
        }
    }

    /* JADX INFO: compiled from: ScalarSynchronousObservable.java */
    static final class d<T> extends AtomicBoolean implements Tb.e, Xb.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Tb.g<? super T> f22949a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final T f22950b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final Xb.d<Xb.a, Tb.h> f22951c;

        public d(Tb.g<? super T> gVar, T t10, Xb.d<Xb.a, Tb.h> dVar) {
            this.f22949a = gVar;
            this.f22950b = t10;
            this.f22951c = dVar;
        }

        @Override // Xb.a
        public void call() {
            Tb.g<? super T> gVar = this.f22949a;
            if (gVar.b()) {
                return;
            }
            T t10 = this.f22950b;
            try {
                gVar.e(t10);
                if (gVar.b()) {
                    return;
                }
                gVar.a();
            } catch (Throwable th) {
                Wb.a.f(th, gVar, t10);
            }
        }

        @Override // Tb.e
        public void f(long j10) {
            if (j10 < 0) {
                throw new IllegalArgumentException("n >= 0 required but it was " + j10);
            }
            if (j10 == 0 || !compareAndSet(false, true)) {
                return;
            }
            this.f22949a.f(this.f22951c.a(this));
        }

        @Override // java.util.concurrent.atomic.AtomicBoolean
        public String toString() {
            return "ScalarAsyncProducer[" + this.f22950b + ", " + get() + "]";
        }
    }

    public Tb.c<T> B(Tb.f fVar) {
        return Tb.c.g(new c(this.f22939c, fVar instanceof ac.b ? new a((ac.b) fVar) : new b(fVar)));
    }
}
