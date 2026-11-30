package ym0;

import java.util.concurrent.atomic.AtomicReference;
import qm0.e;
import qm0.k;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
public final class d<T> extends ym0.a<T, T> {
    final k b;

    static final class a<T> extends AtomicReference<tm0.b> implements qm0.d<T>, tm0.b, Runnable {
        private static final long serialVersionUID = 8571289934935992137L;
        final qm0.d<? super T> a;
        final k b;
        T c;
        Throwable d;

        a(qm0.d<? super T> dVar, k kVar) {
            this.a = dVar;
            this.b = kVar;
        }

        @Override // qm0.d
        public void a(tm0.b bVar) {
            if (wm0.b.setOnce(this, bVar)) {
                this.a.a(this);
            }
        }

        @Override // tm0.b
        public void dispose() {
            wm0.b.dispose(this);
        }

        @Override // qm0.d
        public void onComplete() {
            wm0.b.replace(this, this.b.b(this));
        }

        @Override // qm0.d
        public void onError(Throwable th) {
            this.d = th;
            wm0.b.replace(this, this.b.b(this));
        }

        @Override // qm0.d
        public void onSuccess(T t) {
            this.c = t;
            wm0.b.replace(this, this.b.b(this));
        }

        @Override // java.lang.Runnable
        public void run() {
            Throwable th = this.d;
            if (th != null) {
                this.d = null;
                this.a.onError(th);
                return;
            }
            T t = this.c;
            if (t == null) {
                this.a.onComplete();
            } else {
                this.c = null;
                this.a.onSuccess(t);
            }
        }
    }

    public d(e<T> eVar, k kVar) {
        super(eVar);
        this.b = kVar;
    }

    @Override // qm0.c
    protected void e(qm0.d<? super T> dVar) {
        this.a.a(new a(dVar, this.b));
    }
}
