package com.microblink.blinkcard.secured;

import android.os.Handler;
import android.os.Looper;
import com.microblink.blinkcard.util.Log;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: line */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public final class llIlIlllll extends Thread implements IIIIlIlIll {
    public Looper IlIllIlIIl;
    public final String llIIIlllll;
    public lIIIllIlIl llIIlIlIIl;
    public final AtomicBoolean IllIIIllII = new AtomicBoolean(false);
    public final AtomicBoolean IllIIIIllI = new AtomicBoolean(false);
    public final CountDownLatch lIlIIIIlIl = new CountDownLatch(1);
    public final CountDownLatch llIIlIIlll = new CountDownLatch(1);

    public llIlIlllll(String str) {
        this.llIIIlllll = "";
        this.llIIIlllll = str;
        setName(str);
    }

    public final /* synthetic */ void IlIllIlIIl() {
        this.IlIllIlIIl.quitSafely();
    }

    public final void IllIIIllII() {
        if (this.IllIIIIllI.getAndSet(true)) {
            return;
        }
        this.llIIlIlIIl.post(new Runnable() { // from class: com.microblink.blinkcard.secured.llIlIlllll$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.IlIllIlIIl();
            }
        });
        this.llIIlIlIIl = null;
    }

    public final void llIIIlllll() {
        try {
            this.lIlIIIIlIl.await();
        } catch (InterruptedException e) {
            Log.e(this, e, "Interrupted while waiting for processing queue {} to start", this.llIIIlllll);
        }
    }

    public final /* synthetic */ void llIIlIlIIl(Throwable th) {
        throw new RuntimeException("Processing queue " + this.llIIIlllll + " halted due to an error. " + th.getMessage(), th);
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        try {
            Looper.prepare();
            Log.v(this, "Booting processing queue {}", this.llIIIlllll);
            this.IlIllIlIIl = Looper.myLooper();
            this.llIIlIlIIl = new lIIIllIlIl(this.IlIllIlIIl);
            this.lIlIIIIlIl.countDown();
            Looper.loop();
            this.IllIIIllII.set(true);
            this.llIIlIIlll.countDown();
            Log.d(this, "Processing queue {} terminated gracefully", this.llIIIlllll);
        } catch (Throwable th) {
            new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.microblink.blinkcard.secured.llIlIlllll$$ExternalSyntheticLambda1
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.llIIlIlIIl(th);
                }
            });
        }
    }

    @Override // com.microblink.blinkcard.secured.IIIIlIlIll
    public final void llIIlIlIIl(Runnable runnable) {
        llIIIlllll();
        if (this.IllIIIIllI.get()) {
            Log.w(this, "Processing queue {} is exiting, unable to post job to it", this.llIIIlllll);
        } else {
            this.llIIlIlIIl.post(runnable);
        }
    }

    @Override // com.microblink.blinkcard.secured.IIIIlIlIll
    public final Handler llIIlIlIIl() {
        llIIIlllll();
        return this.llIIlIlIIl;
    }
}
