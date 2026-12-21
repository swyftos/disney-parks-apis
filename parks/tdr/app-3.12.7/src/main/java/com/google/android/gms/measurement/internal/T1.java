package com.google.android.gms.measurement.internal;

import android.os.Process;
import com.google.android.gms.common.internal.C2608m;
import java.util.concurrent.BlockingQueue;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class T1 extends Thread {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f29737a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final BlockingQueue f29738b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f29739c = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final /* synthetic */ U1 f29740d;

    public T1(U1 u10, String str, BlockingQueue blockingQueue) {
        this.f29740d = u10;
        C2608m.l(str);
        C2608m.l(blockingQueue);
        this.f29737a = new Object();
        this.f29738b = blockingQueue;
        setName(str);
    }

    private final void b() {
        synchronized (this.f29740d.f29752i) {
            try {
                if (!this.f29739c) {
                    this.f29740d.f29753j.release();
                    this.f29740d.f29752i.notifyAll();
                    U1 u10 = this.f29740d;
                    if (this == u10.f29746c) {
                        u10.f29746c = null;
                    } else if (this == u10.f29747d) {
                        u10.f29747d = null;
                    } else {
                        u10.f30193a.b().r().a("Current scheduler thread is neither worker nor network");
                    }
                    this.f29739c = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private final void c(InterruptedException interruptedException) {
        this.f29740d.f30193a.b().w().b(String.valueOf(getName()).concat(" was interrupted"), interruptedException);
    }

    public final void a() {
        synchronized (this.f29737a) {
            this.f29737a.notifyAll();
        }
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        boolean z10 = false;
        while (!z10) {
            try {
                this.f29740d.f29753j.acquire();
                z10 = true;
            } catch (InterruptedException e10) {
                c(e10);
            }
        }
        try {
            int threadPriority = Process.getThreadPriority(Process.myTid());
            while (true) {
                S1 s10 = (S1) this.f29738b.poll();
                if (s10 != null) {
                    Process.setThreadPriority(true != s10.f29725b ? 10 : threadPriority);
                    s10.run();
                } else {
                    synchronized (this.f29737a) {
                        if (this.f29738b.peek() == null) {
                            U1.B(this.f29740d);
                            try {
                                this.f29737a.wait(30000L);
                            } catch (InterruptedException e11) {
                                c(e11);
                            }
                        }
                    }
                    synchronized (this.f29740d.f29752i) {
                        if (this.f29738b.peek() == null) {
                            b();
                            b();
                            return;
                        }
                    }
                }
            }
        } catch (Throwable th) {
            b();
            throw th;
        }
    }
}
