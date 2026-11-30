package zm0;

import java.util.concurrent.atomic.AtomicReference;
import qm0.f;
import qm0.g;
import qm0.h;
import qm0.j;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
public final class b<T> extends f<T> {
    final h<T> a;

    static final class a<T> extends AtomicReference<tm0.b> implements g<T>, tm0.b {
        private static final long serialVersionUID = -3434801548987643227L;
        final j<? super T> a;

        a(j<? super T> jVar) {
            this.a = jVar;
        }

        public boolean a() {
            return wm0.b.isDisposed(get());
        }

        public boolean b(Throwable th) {
            if (th == null) {
                th = new NullPointerException("onError called with null. Null values are generally not allowed in 2.x operators and sources.");
            }
            if (a()) {
                return false;
            }
            try {
                this.a.onError(th);
                return true;
            } finally {
                dispose();
            }
        }

        @Override // tm0.b
        public void dispose() {
            wm0.b.dispose(this);
        }

        @Override // qm0.b
        public void onError(Throwable th) {
            if (b(th)) {
                return;
            }
            dn0.a.l(th);
        }

        @Override // java.util.concurrent.atomic.AtomicReference
        public String toString() {
            return String.format("%s{%s}", a.class.getSimpleName(), super.toString());
        }
    }

    public b(h<T> hVar) {
        this.a = hVar;
    }

    @Override // qm0.f
    protected void g(j<? super T> jVar) {
        a aVar = new a(jVar);
        jVar.a(aVar);
        try {
            this.a.a(aVar);
        } catch (Throwable th) {
            um0.b.b(th);
            aVar.onError(th);
        }
    }
}
