package ym0;

import qm0.e;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
public final class c<T, R> extends ym0.a<T, R> {
    final vm0.d<? super T, ? extends R> b;

    static final class a<T, R> implements qm0.d<T>, tm0.b {
        final qm0.d<? super R> a;
        final vm0.d<? super T, ? extends R> b;
        tm0.b c;

        a(qm0.d<? super R> dVar, vm0.d<? super T, ? extends R> dVar2) {
            this.a = dVar;
            this.b = dVar2;
        }

        @Override // qm0.d
        public void a(tm0.b bVar) {
            if (wm0.b.validate(this.c, bVar)) {
                this.c = bVar;
                this.a.a(this);
            }
        }

        @Override // tm0.b
        public void dispose() {
            tm0.b bVar = this.c;
            this.c = wm0.b.DISPOSED;
            bVar.dispose();
        }

        @Override // qm0.d
        public void onComplete() {
            this.a.onComplete();
        }

        @Override // qm0.d
        public void onError(Throwable th) {
            this.a.onError(th);
        }

        @Override // qm0.d
        public void onSuccess(T t) {
            try {
                this.a.onSuccess(xm0.b.c(this.b.apply(t), "The mapper returned a null item"));
            } catch (Throwable th) {
                um0.b.b(th);
                this.a.onError(th);
            }
        }
    }

    public c(e<T> eVar, vm0.d<? super T, ? extends R> dVar) {
        super(eVar);
        this.b = dVar;
    }

    @Override // qm0.c
    protected void e(qm0.d<? super R> dVar) {
        this.a.a(new a(dVar, this.b));
    }
}
