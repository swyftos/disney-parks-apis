package c7;

import android.content.Context;
import android.hardware.display.DisplayManager;
import android.os.Build;
import android.os.Handler;
import android.view.Choreographer;
import android.view.Display;
import android.view.Surface;
import z5.t0;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class w {
    private final Context b;
    private boolean c;
    private c d;
    private boolean e;
    private Surface f;
    private float h;
    private float i;
    private long l;
    private long m;
    private long n;
    private long o;
    private long p;
    private long q;
    private long r;
    private long s;
    private long t;
    private final i a = new i();
    private float g = -1.0f;
    private float j = 1.0f;
    private int k = 0;

    private static final class b {
        public static void a(Surface surface, float f) {
            try {
                surface.setFrameRate(f, f == 0.0f ? 0 : 1);
            } catch (IllegalStateException e) {
                z5.v.d("VideoFrameReleaseHelper", "Failed to call Surface.setFrameRate", e);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    static abstract class c implements DisplayManager.DisplayListener {
        final Choreographer a;
        final DisplayManager b;
        volatile long c;
        volatile long d;

        /* JADX INFO: Access modifiers changed from: private */
        public static c b(Context context) {
            DisplayManager displayManager = (DisplayManager) context.getSystemService("display");
            if (displayManager == null) {
                return null;
            }
            try {
                Choreographer choreographer = Choreographer.getInstance();
                return Build.VERSION.SDK_INT >= 33 ? new e(choreographer, displayManager) : new d(choreographer, displayManager);
            } catch (RuntimeException e) {
                z5.v.i("VideoFrameReleaseHelper", "Vsync sampling disabled due to platform error", e);
                return null;
            }
        }

        void c() {
            this.b.registerDisplayListener(this, t0.z());
        }

        void d() {
            this.b.unregisterDisplayListener(this);
        }

        @Override // android.hardware.display.DisplayManager.DisplayListener
        public final void onDisplayAdded(int i) {
        }

        @Override // android.hardware.display.DisplayManager.DisplayListener
        public final void onDisplayRemoved(int i) {
        }

        private c(Choreographer choreographer, DisplayManager displayManager) {
            this.a = choreographer;
            this.b = displayManager;
            this.c = -9223372036854775807L;
            this.d = -9223372036854775807L;
        }
    }

    private static final class d extends c implements Choreographer.FrameCallback {
        private static long e(DisplayManager displayManager) {
            Display display = displayManager.getDisplay(0);
            if (display != null) {
                return (long) (1.0E9d / ((double) display.getRefreshRate()));
            }
            z5.v.h("VideoFrameReleaseHelper", "Unable to query display refresh rate");
            return -9223372036854775807L;
        }

        @Override // c7.w.c
        void c() {
            super.c();
            this.a.postFrameCallback(this);
            this.d = e(this.b);
        }

        @Override // c7.w.c
        void d() {
            super.d();
            this.a.removeFrameCallback(this);
            this.c = -9223372036854775807L;
            this.d = -9223372036854775807L;
        }

        @Override // android.view.Choreographer.FrameCallback
        public void doFrame(long j) {
            this.c = j;
            this.a.postFrameCallbackDelayed(this, 500L);
        }

        @Override // android.hardware.display.DisplayManager.DisplayListener
        public void onDisplayChanged(int i) {
            if (i == 0) {
                this.a.postFrameCallback(this);
                this.d = e(this.b);
            }
        }

        private d(Choreographer choreographer, DisplayManager displayManager) {
            super(choreographer, displayManager);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    static final class e extends c implements Choreographer.VsyncCallback {
        private final Handler e;

        @Override // c7.w.c
        void c() {
            super.c();
            this.a.postVsyncCallback(this);
        }

        @Override // c7.w.c
        void d() {
            super.d();
            this.e.removeCallbacksAndMessages(null);
            this.a.removeVsyncCallback(this);
            this.c = -9223372036854775807L;
            this.d = -9223372036854775807L;
        }

        @Override // android.hardware.display.DisplayManager.DisplayListener
        public void onDisplayChanged(int i) {
            if (i == 0) {
                this.a.postVsyncCallback(this);
            }
        }

        @Override // android.view.Choreographer.VsyncCallback
        public void onVsync(Choreographer.FrameData frameData) {
            this.c = frameData.getFrameTimeNanos();
            Choreographer.FrameTimeline[] frameTimelines = frameData.getFrameTimelines();
            if (frameTimelines.length >= 2) {
                long expectedPresentationTimeNanos = frameTimelines[1].getExpectedPresentationTimeNanos() - frameTimelines[0].getExpectedPresentationTimeNanos();
                this.d = expectedPresentationTimeNanos != 0 ? expectedPresentationTimeNanos : -9223372036854775807L;
            } else {
                this.d = -9223372036854775807L;
            }
            this.e.postDelayed(new Runnable() { // from class: c7.x
                @Override // java.lang.Runnable
                public final void run() {
                    w.e eVar = this.a;
                    eVar.a.postVsyncCallback(eVar);
                }
            }, 500L);
        }

        private e(Choreographer choreographer, DisplayManager displayManager) {
            super(choreographer, displayManager);
            this.e = t0.z();
        }
    }

    public w(Context context) {
        this.b = context;
    }

    private static boolean b(long j, long j2) {
        return Math.abs(j - j2) <= 20000000;
    }

    private void c() {
        Surface surface;
        if (Build.VERSION.SDK_INT < 30 || (surface = this.f) == null || this.k == Integer.MIN_VALUE || this.i == 0.0f || !surface.isValid()) {
            return;
        }
        this.i = 0.0f;
        b.a(this.f, 0.0f);
    }

    private long d(long j, long j2, long j3) {
        long j4;
        long j5 = j2 + (((j - j2) / j3) * j3);
        if (j <= j5) {
            j4 = j5 - j3;
        } else {
            j4 = j5;
            j5 += j3;
        }
        long j10 = j5 - j;
        long j11 = j - j4;
        long jAbs = Math.abs(j10 - j11);
        if (jAbs < j3 / 2) {
            long j12 = j3 / 4;
            if (jAbs < j12) {
                long j13 = this.l;
                if (j13 != 0) {
                    this.m = j13;
                } else {
                    if (j10 < j11) {
                        j12 = -j12;
                    }
                    this.m = j12;
                }
            } else {
                this.m = 0L;
            }
        } else {
            this.m = this.l;
        }
        return j10 + this.m < j11 ? j5 : j4;
    }

    private void l() {
        this.n = 0L;
        this.r = -1L;
        this.o = -1L;
        this.l = 0L;
        this.m = 0L;
    }

    private void n() {
        if (Build.VERSION.SDK_INT < 30 || this.f == null) {
            return;
        }
        float fB = this.a.e() ? this.a.b() : this.g;
        float f = this.h;
        if (fB == f) {
            return;
        }
        if (fB != -1.0f && f != -1.0f) {
            if (Math.abs(fB - this.h) < ((!this.a.e() || this.a.d() < 5000000000L) ? 1.0f : 0.1f)) {
                return;
            }
        } else if (fB == -1.0f && this.a.c() < 30) {
            return;
        }
        this.h = fB;
        o(false);
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0027  */
    private void o(boolean z) {
        Surface surface;
        float f;
        if (Build.VERSION.SDK_INT < 30 || (surface = this.f) == null || this.k == Integer.MIN_VALUE || !surface.isValid()) {
            return;
        }
        if (this.e) {
            float f2 = this.h;
            if (f2 != -1.0f) {
                f = f2 * this.j;
            } else {
                f = 0.0f;
            }
        } else {
            f = 0.0f;
        }
        if (z || this.i != f) {
            this.i = f;
            b.a(this.f, f);
        }
    }

    public long a(long j, long j2) {
        long j3;
        float fA;
        float f;
        if (this.r == -1) {
            j3 = j;
        } else {
            if (this.a.e()) {
                fA = this.a.a() * (this.n - this.r);
                f = this.j;
            } else {
                fA = (j2 - this.t) * 1000;
                f = this.j;
            }
            long j4 = this.s + ((long) (fA / f));
            if (b(j, j4)) {
                j3 = j4;
            } else {
                l();
                j3 = j;
            }
        }
        this.o = this.n;
        this.p = j3;
        this.q = j2;
        c cVar = this.d;
        if (cVar != null) {
            long j5 = cVar.c;
            long j10 = this.d.d;
            if (j5 != -9223372036854775807L && j10 != -9223372036854775807L) {
                return d(j3, j5, j10) - ((j10 * 80) / 100);
            }
        }
        return j3;
    }

    public void e(float f) {
        this.g = f;
        this.a.g();
        n();
    }

    public void f(long j) {
        long j2 = this.o;
        if (j2 != -1) {
            this.r = j2;
            this.s = this.p;
            this.t = this.q;
            this.l = this.m;
        }
        this.n++;
        this.a.f(j * 1000);
        n();
    }

    public void g(float f) {
        this.j = f;
        o(false);
    }

    public void h() {
        l();
    }

    public void i() {
        this.e = true;
        l();
        if (!this.c) {
            this.d = c.b(this.b);
        }
        c cVar = this.d;
        if (cVar != null) {
            cVar.c();
        }
        o(false);
    }

    public void j() {
        this.e = false;
        c cVar = this.d;
        if (cVar != null) {
            cVar.d();
        }
        c();
    }

    public void k(Surface surface) {
        if (this.f == surface) {
            return;
        }
        c();
        this.f = surface;
        o(true);
    }

    public void m(int i) {
        if (this.k == i) {
            return;
        }
        this.k = i;
        o(true);
    }
}
