package p016b1;

import M0.C1466a;
import M0.G;
import M0.m;
import android.content.Context;
import android.hardware.display.DisplayManager;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import android.view.Choreographer;
import android.view.Display;
import android.view.Surface;

/* JADX INFO: compiled from: VideoFrameReleaseHelper.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final d f22537a = new d();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final b f22538b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final c f22539c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f22540d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Surface f22541e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private float f22542f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private float f22543g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private float f22544h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private float f22545i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f22546j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private long f22547k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private long f22548l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private long f22549m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private long f22550n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private long f22551o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private long f22552p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private long f22553q;

    /* JADX INFO: compiled from: VideoFrameReleaseHelper.java */
    private static final class a {
        public static void a(Surface surface, float f10) {
            try {
                surface.setFrameRate(f10, f10 == 0.0f ? 0 : 1);
            } catch (IllegalStateException e10) {
                m.d("VideoFrameReleaseHelper", "Failed to call Surface.setFrameRate", e10);
            }
        }
    }

    /* JADX INFO: compiled from: VideoFrameReleaseHelper.java */
    private static final class c implements Choreographer.FrameCallback, Handler.Callback {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static final c f22556f = new c();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public volatile long f22557a = -9223372036854775807L;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Handler f22558b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final HandlerThread f22559c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private Choreographer f22560d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f22561e;

        private c() {
            HandlerThread handlerThread = new HandlerThread("ExoPlayer:FrameReleaseChoreographer");
            this.f22559c = handlerThread;
            handlerThread.start();
            Handler handlerY = G.y(handlerThread.getLooper(), this);
            this.f22558b = handlerY;
            handlerY.sendEmptyMessage(1);
        }

        private void b() {
            Choreographer choreographer = this.f22560d;
            if (choreographer != null) {
                int i10 = this.f22561e + 1;
                this.f22561e = i10;
                if (i10 == 1) {
                    choreographer.postFrameCallback(this);
                }
            }
        }

        private void c() {
            try {
                this.f22560d = Choreographer.getInstance();
            } catch (RuntimeException e10) {
                m.i("VideoFrameReleaseHelper", "Vsync sampling disabled due to platform error", e10);
            }
        }

        public static c d() {
            return f22556f;
        }

        private void f() {
            Choreographer choreographer = this.f22560d;
            if (choreographer != null) {
                int i10 = this.f22561e - 1;
                this.f22561e = i10;
                if (i10 == 0) {
                    choreographer.removeFrameCallback(this);
                    this.f22557a = -9223372036854775807L;
                }
            }
        }

        public void a() {
            this.f22558b.sendEmptyMessage(2);
        }

        @Override // android.view.Choreographer.FrameCallback
        public void doFrame(long j10) {
            this.f22557a = j10;
            ((Choreographer) C1466a.e(this.f22560d)).postFrameCallbackDelayed(this, 500L);
        }

        public void e() {
            this.f22558b.sendEmptyMessage(3);
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            int i10 = message.what;
            if (i10 == 1) {
                c();
                return true;
            }
            if (i10 == 2) {
                b();
                return true;
            }
            if (i10 != 3) {
                return false;
            }
            f();
            return true;
        }
    }

    public i(Context context) {
        b bVarF = f(context);
        this.f22538b = bVarF;
        this.f22539c = bVarF != null ? c.d() : null;
        this.f22547k = -9223372036854775807L;
        this.f22548l = -9223372036854775807L;
        this.f22542f = -1.0f;
        this.f22545i = 1.0f;
        this.f22546j = 0;
    }

    private static boolean c(long j10, long j11) {
        return Math.abs(j10 - j11) <= 20000000;
    }

    private void d() {
        Surface surface;
        if (G.f7399a < 30 || (surface = this.f22541e) == null || this.f22546j == Integer.MIN_VALUE || this.f22544h == 0.0f) {
            return;
        }
        this.f22544h = 0.0f;
        a.a(surface, 0.0f);
    }

    private static long e(long j10, long j11, long j12) {
        long j13;
        long j14 = j11 + (((j10 - j11) / j12) * j12);
        if (j10 <= j14) {
            j13 = j14 - j12;
        } else {
            long j15 = j12 + j14;
            j13 = j14;
            j14 = j15;
        }
        return j14 - j10 < j10 - j13 ? j14 : j13;
    }

    private b f(Context context) {
        DisplayManager displayManager;
        if (context == null || (displayManager = (DisplayManager) context.getSystemService("display")) == null) {
            return null;
        }
        return new b(displayManager);
    }

    private void n() {
        this.f22549m = 0L;
        this.f22552p = -1L;
        this.f22550n = -1L;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void p(Display display) {
        if (display != null) {
            long refreshRate = (long) (1.0E9d / ((double) display.getRefreshRate()));
            this.f22547k = refreshRate;
            this.f22548l = (refreshRate * 80) / 100;
        } else {
            m.h("VideoFrameReleaseHelper", "Unable to query display refresh rate");
            this.f22547k = -9223372036854775807L;
            this.f22548l = -9223372036854775807L;
        }
    }

    private void q() {
        if (G.f7399a < 30 || this.f22541e == null) {
            return;
        }
        float fB = this.f22537a.e() ? this.f22537a.b() : this.f22542f;
        float f10 = this.f22543g;
        if (fB == f10) {
            return;
        }
        if (fB != -1.0f && f10 != -1.0f) {
            if (Math.abs(fB - this.f22543g) < ((!this.f22537a.e() || this.f22537a.d() < 5000000000L) ? 1.0f : 0.02f)) {
                return;
            }
        } else if (fB == -1.0f && this.f22537a.c() < 30) {
            return;
        }
        this.f22543g = fB;
        r(false);
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0021  */
    private void r(boolean z10) {
        Surface surface;
        float f10;
        if (G.f7399a < 30 || (surface = this.f22541e) == null || this.f22546j == Integer.MIN_VALUE) {
            return;
        }
        if (this.f22540d) {
            float f11 = this.f22543g;
            if (f11 != -1.0f) {
                f10 = f11 * this.f22545i;
            } else {
                f10 = 0.0f;
            }
        } else {
            f10 = 0.0f;
        }
        if (z10 || this.f22544h != f10) {
            this.f22544h = f10;
            a.a(surface, f10);
        }
    }

    public long b(long j10) {
        long j11;
        if (this.f22552p == -1 || !this.f22537a.e()) {
            j11 = j10;
        } else {
            long jA = this.f22553q + ((long) ((this.f22537a.a() * (this.f22549m - this.f22552p)) / this.f22545i));
            if (c(j10, jA)) {
                j11 = jA;
            } else {
                n();
                j11 = j10;
            }
        }
        this.f22550n = this.f22549m;
        this.f22551o = j11;
        c cVar = this.f22539c;
        if (cVar != null && this.f22547k != -9223372036854775807L) {
            long j12 = cVar.f22557a;
            if (j12 != -9223372036854775807L) {
                return e(j11, j12, this.f22547k) - this.f22548l;
            }
        }
        return j11;
    }

    public void g(float f10) {
        this.f22542f = f10;
        this.f22537a.g();
        q();
    }

    public void h(long j10) {
        long j11 = this.f22550n;
        if (j11 != -1) {
            this.f22552p = j11;
            this.f22553q = this.f22551o;
        }
        this.f22549m++;
        this.f22537a.f(j10 * 1000);
        q();
    }

    public void i(float f10) {
        this.f22545i = f10;
        n();
        r(false);
    }

    public void j() {
        n();
    }

    public void k() {
        this.f22540d = true;
        n();
        if (this.f22538b != null) {
            ((c) C1466a.e(this.f22539c)).a();
            this.f22538b.b();
        }
        r(false);
    }

    public void l() {
        this.f22540d = false;
        b bVar = this.f22538b;
        if (bVar != null) {
            bVar.c();
            ((c) C1466a.e(this.f22539c)).e();
        }
        d();
    }

    public void m(Surface surface) {
        if (surface instanceof e) {
            surface = null;
        }
        if (this.f22541e == surface) {
            return;
        }
        d();
        this.f22541e = surface;
        r(true);
    }

    public void o(int i10) {
        if (this.f22546j == i10) {
            return;
        }
        this.f22546j = i10;
        r(true);
    }

    /* JADX INFO: compiled from: VideoFrameReleaseHelper.java */
    private final class b implements DisplayManager.DisplayListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final DisplayManager f22554a;

        public b(DisplayManager displayManager) {
            this.f22554a = displayManager;
        }

        private Display a() {
            return this.f22554a.getDisplay(0);
        }

        public void b() {
            this.f22554a.registerDisplayListener(this, G.z());
            i.this.p(a());
        }

        public void c() {
            this.f22554a.unregisterDisplayListener(this);
        }

        @Override // android.hardware.display.DisplayManager.DisplayListener
        public void onDisplayChanged(int i10) {
            if (i10 == 0) {
                i.this.p(a());
            }
        }

        @Override // android.hardware.display.DisplayManager.DisplayListener
        public void onDisplayAdded(int i10) {
        }

        @Override // android.hardware.display.DisplayManager.DisplayListener
        public void onDisplayRemoved(int i10) {
        }
    }
}
