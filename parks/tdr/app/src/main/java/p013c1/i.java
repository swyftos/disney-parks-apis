package p013c1;

import N0.C0574a;
import N0.G;
import N0.m;
import android.content.Context;
import android.hardware.display.DisplayManager;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import android.view.Choreographer;
import android.view.Display;
import android.view.Surface;

/* JADX INFO: compiled from: VideoFrameReleaseHelper.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final d f13654a = new d();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final b f13655b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final c f13656c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f13657d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Surface f13658e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private float f13659f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private float f13660g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private float f13661h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private float f13662i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f13663j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private long f13664k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private long f13665l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private long f13666m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private long f13667n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private long f13668o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private long f13669p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private long f13670q;

    /* JADX INFO: compiled from: VideoFrameReleaseHelper.java */
    private static final class a {
        public static void a(Surface surface, float f5) {
            try {
                surface.setFrameRate(f5, f5 == 0.0f ? 0 : 1);
            } catch (IllegalStateException e5) {
                m.d("VideoFrameReleaseHelper", "Failed to call Surface.setFrameRate", e5);
            }
        }
    }

    /* JADX INFO: compiled from: VideoFrameReleaseHelper.java */
    private static final class c implements Choreographer.FrameCallback, Handler.Callback {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static final c f13673f = new c();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public volatile long f13674a = -9223372036854775807L;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Handler f13675b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final HandlerThread f13676c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private Choreographer f13677d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f13678e;

        private c() {
            HandlerThread handlerThread = new HandlerThread("ExoPlayer:FrameReleaseChoreographer");
            this.f13676c = handlerThread;
            handlerThread.start();
            Handler handlerY = G.y(handlerThread.getLooper(), this);
            this.f13675b = handlerY;
            handlerY.sendEmptyMessage(1);
        }

        private void b() {
            Choreographer choreographer = this.f13677d;
            if (choreographer != null) {
                int i5 = this.f13678e + 1;
                this.f13678e = i5;
                if (i5 == 1) {
                    choreographer.postFrameCallback(this);
                }
            }
        }

        private void c() {
            try {
                this.f13677d = Choreographer.getInstance();
            } catch (RuntimeException e5) {
                m.i("VideoFrameReleaseHelper", "Vsync sampling disabled due to platform error", e5);
            }
        }

        public static c d() {
            return f13673f;
        }

        private void f() {
            Choreographer choreographer = this.f13677d;
            if (choreographer != null) {
                int i5 = this.f13678e - 1;
                this.f13678e = i5;
                if (i5 == 0) {
                    choreographer.removeFrameCallback(this);
                    this.f13674a = -9223372036854775807L;
                }
            }
        }

        public void a() {
            this.f13675b.sendEmptyMessage(2);
        }

        @Override // android.view.Choreographer.FrameCallback
        public void doFrame(long j5) {
            this.f13674a = j5;
            ((Choreographer) C0574a.e(this.f13677d)).postFrameCallbackDelayed(this, 500L);
        }

        public void e() {
            this.f13675b.sendEmptyMessage(3);
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            int i5 = message.what;
            if (i5 == 1) {
                c();
                return true;
            }
            if (i5 == 2) {
                b();
                return true;
            }
            if (i5 != 3) {
                return false;
            }
            f();
            return true;
        }
    }

    public i(Context context) {
        b bVarF = f(context);
        this.f13655b = bVarF;
        this.f13656c = bVarF != null ? c.d() : null;
        this.f13664k = -9223372036854775807L;
        this.f13665l = -9223372036854775807L;
        this.f13659f = -1.0f;
        this.f13662i = 1.0f;
        this.f13663j = 0;
    }

    private static boolean c(long j5, long j6) {
        return Math.abs(j5 - j6) <= 20000000;
    }

    private void d() {
        Surface surface;
        if (G.f3052a < 30 || (surface = this.f13658e) == null || this.f13663j == Integer.MIN_VALUE || this.f13661h == 0.0f) {
            return;
        }
        this.f13661h = 0.0f;
        a.a(surface, 0.0f);
    }

    private static long e(long j5, long j6, long j7) {
        long j8;
        long j9 = j6 + (((j5 - j6) / j7) * j7);
        if (j5 <= j9) {
            j8 = j9 - j7;
        } else {
            long j10 = j7 + j9;
            j8 = j9;
            j9 = j10;
        }
        return j9 - j5 < j5 - j8 ? j9 : j8;
    }

    private b f(Context context) {
        DisplayManager displayManager;
        if (context == null || (displayManager = (DisplayManager) context.getSystemService("display")) == null) {
            return null;
        }
        return new b(displayManager);
    }

    private void n() {
        this.f13666m = 0L;
        this.f13669p = -1L;
        this.f13667n = -1L;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void p(Display display) {
        if (display != null) {
            long refreshRate = (long) (1.0E9d / ((double) display.getRefreshRate()));
            this.f13664k = refreshRate;
            this.f13665l = (refreshRate * 80) / 100;
        } else {
            m.h("VideoFrameReleaseHelper", "Unable to query display refresh rate");
            this.f13664k = -9223372036854775807L;
            this.f13665l = -9223372036854775807L;
        }
    }

    private void q() {
        if (G.f3052a < 30 || this.f13658e == null) {
            return;
        }
        float fB = this.f13654a.e() ? this.f13654a.b() : this.f13659f;
        float f5 = this.f13660g;
        if (fB == f5) {
            return;
        }
        if (fB != -1.0f && f5 != -1.0f) {
            if (Math.abs(fB - this.f13660g) < ((!this.f13654a.e() || this.f13654a.d() < 5000000000L) ? 1.0f : 0.02f)) {
                return;
            }
        } else if (fB == -1.0f && this.f13654a.c() < 30) {
            return;
        }
        this.f13660g = fB;
        r(false);
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0021  */
    private void r(boolean z4) {
        Surface surface;
        float f5;
        if (G.f3052a < 30 || (surface = this.f13658e) == null || this.f13663j == Integer.MIN_VALUE) {
            return;
        }
        if (this.f13657d) {
            float f6 = this.f13660g;
            if (f6 != -1.0f) {
                f5 = f6 * this.f13662i;
            } else {
                f5 = 0.0f;
            }
        } else {
            f5 = 0.0f;
        }
        if (z4 || this.f13661h != f5) {
            this.f13661h = f5;
            a.a(surface, f5);
        }
    }

    public long b(long j5) {
        long j6;
        if (this.f13669p == -1 || !this.f13654a.e()) {
            j6 = j5;
        } else {
            long jA = this.f13670q + ((long) ((this.f13654a.a() * (this.f13666m - this.f13669p)) / this.f13662i));
            if (c(j5, jA)) {
                j6 = jA;
            } else {
                n();
                j6 = j5;
            }
        }
        this.f13667n = this.f13666m;
        this.f13668o = j6;
        c cVar = this.f13656c;
        if (cVar != null && this.f13664k != -9223372036854775807L) {
            long j7 = cVar.f13674a;
            if (j7 != -9223372036854775807L) {
                return e(j6, j7, this.f13664k) - this.f13665l;
            }
        }
        return j6;
    }

    public void g(float f5) {
        this.f13659f = f5;
        this.f13654a.g();
        q();
    }

    public void h(long j5) {
        long j6 = this.f13667n;
        if (j6 != -1) {
            this.f13669p = j6;
            this.f13670q = this.f13668o;
        }
        this.f13666m++;
        this.f13654a.f(j5 * 1000);
        q();
    }

    public void i(float f5) {
        this.f13662i = f5;
        n();
        r(false);
    }

    public void j() {
        n();
    }

    public void k() {
        this.f13657d = true;
        n();
        if (this.f13655b != null) {
            ((c) C0574a.e(this.f13656c)).a();
            this.f13655b.b();
        }
        r(false);
    }

    public void l() {
        this.f13657d = false;
        b bVar = this.f13655b;
        if (bVar != null) {
            bVar.c();
            ((c) C0574a.e(this.f13656c)).e();
        }
        d();
    }

    public void m(Surface surface) {
        if (surface instanceof e) {
            surface = null;
        }
        if (this.f13658e == surface) {
            return;
        }
        d();
        this.f13658e = surface;
        r(true);
    }

    public void o(int i5) {
        if (this.f13663j == i5) {
            return;
        }
        this.f13663j = i5;
        r(true);
    }

    /* JADX INFO: compiled from: VideoFrameReleaseHelper.java */
    private final class b implements DisplayManager.DisplayListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final DisplayManager f13671a;

        public b(DisplayManager displayManager) {
            this.f13671a = displayManager;
        }

        private Display a() {
            return this.f13671a.getDisplay(0);
        }

        public void b() {
            this.f13671a.registerDisplayListener(this, G.z());
            i.this.p(a());
        }

        public void c() {
            this.f13671a.unregisterDisplayListener(this);
        }

        @Override // android.hardware.display.DisplayManager.DisplayListener
        public void onDisplayChanged(int i5) {
            if (i5 == 0) {
                i.this.p(a());
            }
        }

        @Override // android.hardware.display.DisplayManager.DisplayListener
        public void onDisplayAdded(int i5) {
        }

        @Override // android.hardware.display.DisplayManager.DisplayListener
        public void onDisplayRemoved(int i5) {
        }
    }
}
