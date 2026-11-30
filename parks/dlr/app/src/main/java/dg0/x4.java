package dg0;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes8.dex */
public final class x4 extends Thread implements i {
    public t2 a;
    public Looper b;
    public final String d;
    public final AtomicBoolean c = new AtomicBoolean(false);
    public final AtomicBoolean e = new AtomicBoolean(false);
    public final CountDownLatch f = new CountDownLatch(1);
    public final CountDownLatch g = new CountDownLatch(1);

    public x4(String str) {
        this.d = "";
        this.d = str;
        setName(str);
    }

    @Override // dg0.i
    public final Handler a() {
        e();
        return this.a;
    }

    @Override // dg0.i
    public final void b(Runnable runnable) {
        e();
        if (this.e.get()) {
            com.microblink.blinkcard.util.b.l(this, "Processing queue {} is exiting, unable to post job to it", this.d);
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
        this.a.post(new Runnable() { // from class: dg0.w4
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
            com.microblink.blinkcard.util.b.c(this, e, "Interrupted while waiting for processing queue {} to start", this.d);
        }
    }

    public final /* synthetic */ void f(Throwable th) {
        throw new RuntimeException("Processing queue " + this.d + " halted due to an error. " + th.getMessage(), th);
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        try {
            Looper.prepare();
            com.microblink.blinkcard.util.b.k(this, "Booting processing queue {}", this.d);
            this.b = Looper.myLooper();
            this.a = new t2(this.b);
            this.f.countDown();
            Looper.loop();
            this.c.set(true);
            this.g.countDown();
            com.microblink.blinkcard.util.b.a(this, "Processing queue {} terminated gracefully", this.d);
        } catch (Throwable th) {
            new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: dg0.v4
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.f(th);
                }
            });
        }
    }
}
