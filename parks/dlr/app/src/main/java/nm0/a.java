package nm0;

import hm0.b;
import hm0.g;
import java.util.concurrent.CountDownLatch;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class a<T> extends CountDownLatch implements g<T>, hm0.a, b<T> {
    T a;
    Throwable b;
    im0.b c;
    volatile boolean d;

    public a() {
        super(1);
    }

    @Override // hm0.g, hm0.a, hm0.b
    public void a(im0.b bVar) {
        this.c = bVar;
        if (this.d) {
            bVar.dispose();
        }
    }

    public T b() {
        if (getCount() != 0) {
            try {
                rm0.a.a();
                await();
            } catch (InterruptedException e) {
                c();
                throw rm0.b.a(e);
            }
        }
        Throwable th = this.b;
        if (th == null) {
            return this.a;
        }
        throw rm0.b.a(th);
    }

    void c() {
        this.d = true;
        im0.b bVar = this.c;
        if (bVar != null) {
            bVar.dispose();
        }
    }

    @Override // hm0.a, hm0.b
    public void onComplete() {
        countDown();
    }

    @Override // hm0.g, hm0.a, hm0.b
    public void onError(Throwable th) {
        this.b = th;
        countDown();
    }

    @Override // hm0.g
    public void onSuccess(T t) {
        this.a = t;
        countDown();
    }
}
