package zm0;

import qm0.i;
import qm0.j;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
public final class d<T> extends qm0.c<T> {
    final i<T> a;
    final long b;

    static final class a<T> implements j<T>, tm0.b {
        final qm0.d<? super T> a;
        final long b;
        tm0.b c;
        long d;
        boolean e;

        a(qm0.d<? super T> dVar, long j) {
            this.a = dVar;
            this.b = j;
        }

        @Override // qm0.j
        public void a(tm0.b bVar) {
            if (wm0.b.validate(this.c, bVar)) {
                this.c = bVar;
                this.a.a(this);
            }
        }

        @Override // tm0.b
        public void dispose() {
            this.c.dispose();
        }

        @Override // qm0.j
        public void onComplete() {
            if (this.e) {
                return;
            }
            this.e = true;
            this.a.onComplete();
        }

        @Override // qm0.j
        public void onError(Throwable th) {
            if (this.e) {
                dn0.a.l(th);
            } else {
                this.e = true;
                this.a.onError(th);
            }
        }

        @Override // qm0.j
        public void onNext(T t) {
            if (this.e) {
                return;
            }
            long j = this.d;
            if (j != this.b) {
                this.d = j + 1;
                return;
            }
            this.e = true;
            this.c.dispose();
            this.a.onSuccess(t);
        }
    }

    public d(i<T> iVar, long j) {
        this.a = iVar;
        this.b = j;
    }

    @Override // qm0.c
    public void e(qm0.d<? super T> dVar) {
        this.a.a(new a(dVar, this.b));
    }
}
