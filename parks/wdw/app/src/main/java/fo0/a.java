package fo0;

import java.util.concurrent.atomic.AtomicReference;
import xn0.e;
import xn0.f;
import xn0.g;
import xn0.h;
import yn0.b;

/* JADX INFO: loaded from: classes31.dex */
public final class a<T> extends f<T> {
    final h<? extends T> a;
    final e b;

    /* JADX INFO: renamed from: fo0.a$a, reason: collision with other inner class name */
    static final class RunnableC0012a<T> extends AtomicReference<b> implements g<T>, b, Runnable {
        private static final long serialVersionUID = 7000911171163930287L;
        final g<? super T> a;
        final bo0.e b = new bo0.e();
        final h<? extends T> c;

        RunnableC0012a(g<? super T> gVar, h<? extends T> hVar) {
            this.a = gVar;
            this.c = hVar;
        }

        @Override // xn0.g, xn0.a, xn0.b
        public void a(b bVar) {
            bo0.b.setOnce(this, bVar);
        }

        @Override // yn0.b
        public void dispose() {
            bo0.b.dispose(this);
            this.b.dispose();
        }

        @Override // xn0.g, xn0.a, xn0.b
        public void onError(Throwable th) {
            this.a.onError(th);
        }

        @Override // xn0.g
        public void onSuccess(T t) {
            this.a.onSuccess(t);
        }

        @Override // java.lang.Runnable
        public void run() {
            this.c.a(this);
        }
    }

    public a(h<? extends T> hVar, e eVar) {
        this.a = hVar;
        this.b = eVar;
    }

    @Override // xn0.f
    protected void d(g<? super T> gVar) {
        RunnableC0012a runnableC0012a = new RunnableC0012a(gVar, this.a);
        gVar.a(runnableC0012a);
        runnableC0012a.b.a(this.b.b(runnableC0012a));
    }
}
