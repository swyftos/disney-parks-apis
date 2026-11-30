package xg0;

import android.os.Handler;
import android.os.Looper;
import com.coroutines.MMEConstants;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
public final class w4 extends Thread implements i {
    public s2 a;
    public Looper b;
    public final String d;
    public final AtomicBoolean c = new AtomicBoolean(false);
    public final AtomicBoolean e = new AtomicBoolean(false);
    public final CountDownLatch f = new CountDownLatch(1);
    public final CountDownLatch g = new CountDownLatch(1);

    public w4(String str) {
        this.d = MMEConstants.EMPTY;
        this.d = str;
        setName(str);
    }

    @Override // xg0.i
    public final Handler a() {
        e();
        return this.a;
    }

    @Override // xg0.i
    public final void b(Runnable runnable) {
        e();
        if (this.e.get()) {
            zg0.e.l(this, "Processing queue {} is exiting, unable to post job to it", this.d);
        } else {
            this.a.post(runnable);
        }
    }

    public final /* synthetic */ void c() {
        this.b.quitSafely();
    }

    public final void d() {
        if (this.e.getAndSet(true)) {
            return;
        }
        this.a.post(new Runnable() { // from class: xg0.v4
            @Override // java.lang.Runnable
            public final void run() {
                this.a.c();
            }
        });
        this.a = null;
    }

    public final void e() {
        try {
            this.f.await();
        } catch (InterruptedException e) {
            zg0.e.c(this, e, "Interrupted while waiting for processing queue {} to start", this.d);
        }
    }

    public final /* synthetic */ void f(Throwable th) {
        throw new RuntimeException("Processing queue " + this.d + " halted due to an error. " + th.getMessage(), th);
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        try {
            Looper.prepare();
            zg0.e.k(this, "Booting processing queue {}", this.d);
            this.b = Looper.myLooper();
            this.a = new s2(this.b);
            this.f.countDown();
            Looper.loop();
            this.c.set(true);
            this.g.countDown();
            zg0.e.a(this, "Processing queue {} terminated gracefully", this.d);
        } catch (Throwable th) {
            new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: xg0.u4
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.f(th);
                }
            });
        }
    }
}
