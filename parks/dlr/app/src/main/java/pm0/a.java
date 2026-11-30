package pm0;

import hm0.e;
import hm0.f;
import hm0.g;
import hm0.h;
import im0.b;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class a<T> extends f<T> {
    final h<? extends T> a;
    final e b;

    /* JADX INFO: renamed from: pm0.a$a, reason: collision with other inner class name */
    static final class RunnableC0043a<T> extends AtomicReference<b> implements g<T>, b, Runnable {
        private static final long serialVersionUID = 7000911171163930287L;
        final g<? super T> a;
        final lm0.e b = new lm0.e();
        final h<? extends T> c;

        RunnableC0043a(g<? super T> gVar, h<? extends T> hVar) {
            this.a = gVar;
            this.c = hVar;
        }

        @Override // hm0.g, hm0.a, hm0.b
        public void a(b bVar) {
            lm0.b.setOnce(this, bVar);
        }

        @Override // im0.b
        public void dispose() {
            lm0.b.dispose(this);
            this.b.dispose();
        }

        @Override // hm0.g, hm0.a, hm0.b
        public void onError(Throwable th) {
            this.a.onError(th);
        }

        @Override // hm0.g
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

    @Override // hm0.f
    protected void d(g<? super T> gVar) {
        RunnableC0043a runnableC0043a = new RunnableC0043a(gVar, this.a);
        gVar.a(runnableC0043a);
        runnableC0043a.b.a(this.b.b(runnableC0043a));
    }
}
