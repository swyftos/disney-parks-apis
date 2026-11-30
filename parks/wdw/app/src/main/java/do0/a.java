package do0;

import java.util.concurrent.CountDownLatch;
import xn0.b;
import xn0.g;

/* JADX INFO: loaded from: classes31.dex */
public final class a<T> extends CountDownLatch implements g<T>, xn0.a, b<T> {
    T a;
    Throwable b;
    yn0.b c;
    volatile boolean d;

    public a() {
        super(1);
    }

    @Override // xn0.g, xn0.a, xn0.b
    public void a(yn0.b bVar) {
        this.c = bVar;
        if (this.d) {
            bVar.dispose();
        }
    }

    public T b() {
        if (getCount() != 0) {
            try {
                ho0.a.a();
                await();
            } catch (InterruptedException e) {
                c();
                throw ho0.b.a(e);
            }
        }
        Throwable th = this.b;
        if (th == null) {
            return this.a;
        }
        throw ho0.b.a(th);
    }

    void c() {
        this.d = true;
        yn0.b bVar = this.c;
        if (bVar != null) {
            bVar.dispose();
        }
    }

    @Override // xn0.a, xn0.b
    public void onComplete() {
        countDown();
    }

    @Override // xn0.g, xn0.a, xn0.b
    public void onError(Throwable th) {
        this.b = th;
        countDown();
    }

    @Override // xn0.g
    public void onSuccess(T t) {
        this.a = t;
        countDown();
    }
}
