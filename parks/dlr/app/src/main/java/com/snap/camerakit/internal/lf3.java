package com.snap.camerakit.internal;

import android.content.Context;
import android.view.Display;
import android.view.Surface;
import android.view.WindowManager;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import com.wdpr.ee.ra.rahybrid.WebViewBridge;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
@Instrumented
public final class lf3 {
    public final bg4 a = new bg4();
    public final xa2 b;
    public final e53 c;
    public boolean d;
    public Surface e;
    public float f;
    public float g;
    public float h;
    public float i;
    public int j;
    public long k;
    public long l;
    public long m;
    public long n;
    public long o;
    public long p;
    public long q;

    /* JADX WARN: Code duplicated, block: B:12:0x002f  */
    public lf3(Context context) {
        xa2 xa2VarB;
        if (context != null) {
            Context applicationContext = context.getApplicationContext();
            xa2VarB = up3.a >= 17 ? iv2.b(applicationContext) : null;
            if (xa2VarB == null) {
                WindowManager windowManager = (WindowManager) applicationContext.getSystemService(WebViewBridge.JAVASCRIPT_WINDOW_PREFIX);
                if (windowManager != null) {
                    xa2VarB = new yk2(windowManager);
                } else {
                    xa2VarB = null;
                }
            }
        } else {
            xa2VarB = null;
        }
        this.b = xa2VarB;
        this.c = xa2VarB != null ? e53.e : null;
        this.k = -9223372036854775807L;
        this.l = -9223372036854775807L;
        this.f = -1.0f;
        this.i = 1.0f;
        this.j = 0;
    }

    public final void a() {
        if (this.b != null) {
            e53 e53Var = this.c;
            e53Var.getClass();
            e53Var.b.sendEmptyMessage(1);
            this.b.a(new w02() { // from class: com.snap.camerakit.internal.kf3
                @Override // com.snap.camerakit.internal.w02
                public final void a(Display display) {
                    this.a.b(display);
                }
            });
        }
    }

    public final void b(Display display) {
        if (display != null) {
            long refreshRate = (long) (1.0E9d / ((double) display.getRefreshRate()));
            this.k = refreshRate;
            this.l = (refreshRate * 80) / 100;
        } else {
            LogInstrumentation.w("VideoFrameReleaseHelper", "Unable to query display refresh rate");
            this.k = -9223372036854775807L;
            this.l = -9223372036854775807L;
        }
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0021  */
    public final void c(boolean z) {
        Surface surface;
        float f;
        if (up3.a < 30 || (surface = this.e) == null || this.j == Integer.MIN_VALUE) {
            return;
        }
        if (this.d) {
            float f2 = this.g;
            if (f2 != -1.0f) {
                f = f2 * this.i;
            } else {
                f = 0.0f;
            }
        } else {
            f = 0.0f;
        }
        if (z || this.h != f) {
            this.h = f;
            uq1.a(surface, f);
        }
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0077  */
    public final void d() {
        float f;
        float f2;
        if (up3.a < 30 || this.e == null) {
            return;
        }
        if (this.a.a.b()) {
            bg4 bg4Var = this.a;
            if (bg4Var.a.b()) {
                z34 z34Var = bg4Var.a;
                long j = z34Var.e;
                f = (float) (1.0E9d / (j != 0 ? z34Var.f / j : 0L));
            } else {
                f = -1.0f;
            }
        } else {
            f = this.f;
        }
        float f3 = this.g;
        if (f == f3) {
            return;
        }
        if (f != -1.0f && f3 != -1.0f) {
            if (this.a.a.b()) {
                bg4 bg4Var2 = this.a;
                if ((bg4Var2.a.b() ? bg4Var2.a.f : -9223372036854775807L) >= 5000000000L) {
                    f2 = 0.02f;
                } else {
                    f2 = 1.0f;
                }
            } else {
                f2 = 1.0f;
            }
            if (Math.abs(f - this.g) < f2) {
                return;
            }
        } else if (f == -1.0f && this.a.e < 30) {
            return;
        }
        this.g = f;
        c(false);
    }
}
