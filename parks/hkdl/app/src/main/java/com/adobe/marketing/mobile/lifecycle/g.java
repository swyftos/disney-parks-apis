package com.adobe.marketing.mobile.lifecycle;

import com.adobe.marketing.mobile.AdobeCallback;
import java.util.Timer;
import java.util.TimerTask;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
class g {
    private TimerTask c;
    private Timer d;
    private AdobeCallback<Boolean> e;
    private final String f;
    private long b = 0;
    private boolean a = false;
    private final Object g = new Object();

    class a extends TimerTask {
        a() {
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            g.this.a = false;
            if (g.this.e != null) {
                g.this.e.b(Boolean.TRUE);
            }
        }
    }

    g(String str) {
        this.f = str;
    }

    void c() {
        synchronized (this.g) {
            Timer timer = this.d;
            if (timer != null) {
                try {
                    timer.cancel();
                    ed.t.e("Lifecycle", "LifecycleTimerState", "%s timer was canceled", this.f);
                } catch (Exception e) {
                    ed.t.f("Lifecycle", "LifecycleTimerState", "Error cancelling %s timer, failed with error: (%s)", this.f, e);
                }
                this.c = null;
                this.a = false;
            } else {
                this.a = false;
            }
            throw th;
        }
    }

    boolean d() {
        boolean z;
        synchronized (this.g) {
            try {
                z = this.c != null && this.a;
            } catch (Throwable th) {
                throw th;
            }
        }
        return z;
    }

    void e(long j, AdobeCallback<Boolean> adobeCallback) {
        synchronized (this.g) {
            try {
                if (this.c != null) {
                    ed.t.a("Lifecycle", "LifecycleTimerState", "Timer has already started.", new Object[0]);
                    return;
                }
                this.b = j;
                this.a = true;
                this.e = adobeCallback;
                try {
                    this.c = new a();
                    Timer timer = new Timer(this.f);
                    this.d = timer;
                    timer.schedule(this.c, j);
                    ed.t.e("Lifecycle", "LifecycleTimerState", "%s timer scheduled having timeout %s ms", this.f, Long.valueOf(this.b));
                } catch (Exception e) {
                    ed.t.f("Lifecycle", "LifecycleTimerState", "Error creating %s timer, failed with error: (%s)", this.f, e);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
