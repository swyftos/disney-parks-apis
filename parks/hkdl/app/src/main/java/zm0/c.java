package zm0;

import qm0.i;
import qm0.j;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
public final class c<T> extends zm0.a<T, T> {
    final vm0.c<? super T> b;
    final vm0.c<? super Throwable> c;
    final vm0.a d;
    final vm0.a e;

    static final class a<T> implements j<T>, tm0.b {
        final j<? super T> a;
        final vm0.c<? super T> b;
        final vm0.c<? super Throwable> c;
        final vm0.a d;
        final vm0.a e;
        tm0.b f;
        boolean g;

        a(j<? super T> jVar, vm0.c<? super T> cVar, vm0.c<? super Throwable> cVar2, vm0.a aVar, vm0.a aVar2) {
            this.a = jVar;
            this.b = cVar;
            this.c = cVar2;
            this.d = aVar;
            this.e = aVar2;
        }

        @Override // qm0.j
        public void a(tm0.b bVar) {
            if (wm0.b.validate(this.f, bVar)) {
                this.f = bVar;
                this.a.a(this);
            }
        }

        @Override // tm0.b
        public void dispose() {
            this.f.dispose();
        }

        @Override // qm0.j
        public void onComplete() {
            if (this.g) {
                return;
            }
            try {
                this.d.run();
                this.g = true;
                this.a.onComplete();
                try {
                    this.e.run();
                } catch (Throwable th) {
                    um0.b.b(th);
                    dn0.a.l(th);
                }
            } catch (Throwable th2) {
                um0.b.b(th2);
                onError(th2);
            }
        }

        @Override // qm0.j
        public void onError(Throwable th) {
            if (this.g) {
                dn0.a.l(th);
                return;
            }
            this.g = true;
            try {
                this.c.accept(th);
            } catch (Throwable th2) {
                um0.b.b(th2);
                th = new um0.a(th, th2);
            }
            this.a.onError(th);
            try {
                this.e.run();
            } catch (Throwable th3) {
                um0.b.b(th3);
                dn0.a.l(th3);
            }
        }

        @Override // qm0.j
        public void onNext(T t) {
            if (this.g) {
                return;
            }
            try {
                this.b.accept(t);
                this.a.onNext(t);
            } catch (Throwable th) {
                um0.b.b(th);
                this.f.dispose();
                onError(th);
            }
        }
    }

    public c(i<T> iVar, vm0.c<? super T> cVar, vm0.c<? super Throwable> cVar2, vm0.a aVar, vm0.a aVar2) {
        super(iVar);
        this.b = cVar;
        this.c = cVar2;
        this.d = aVar;
        this.e = aVar2;
    }

    @Override // qm0.f
    public void g(j<? super T> jVar) {
        this.a.a(new a(jVar, this.b, this.c, this.d, this.e));
    }
}
