package dg0;

import android.graphics.Rect;
import android.hardware.Camera;
import java.util.ArrayList;
import java.util.Timer;

/* JADX INFO: loaded from: classes8.dex */
public final class g3 implements s5 {
    public Camera a;
    public volatile boolean c;
    public lf0.b g;
    public q4 i;
    public volatile boolean b = false;
    public Timer d = null;
    public volatile boolean e = false;
    public int f = 0;
    public Rect[] h = null;
    public volatile int j = 0;
    public final g4 k = new g4(this);

    public g3(lf0.b bVar, q4 q4Var) {
        this.g = bVar;
        this.i = q4Var;
        if (q4Var.a == null) {
            throw new IllegalArgumentException("Device manager needs to have device lists loaded");
        }
    }

    @Override // dg0.s5
    public final boolean a() {
        return true;
    }

    @Override // dg0.s5
    public final boolean b() {
        return this.b;
    }

    @Override // dg0.s5
    public final void c() {
        if (this.a == null || !this.c) {
            return;
        }
        try {
            this.a.cancelAutoFocus();
        } catch (RuntimeException e) {
            com.microblink.blinkcard.util.b.m(this, e, "There has been error in cancelling autofocus cycle. This probably a bug in device", new Object[0]);
        }
        this.c = false;
        this.j--;
    }

    @Override // dg0.s5
    public final void d() {
        l(false);
    }

    @Override // dg0.s5
    public final void dispose() {
        this.a = null;
        Timer timer = this.d;
        if (timer != null) {
            timer.cancel();
        }
        this.d = null;
        this.g = null;
        this.h = null;
        this.i = null;
    }

    @Override // dg0.s5
    public final void e() {
        this.e = true;
        this.b = false;
    }

    @Override // dg0.s5
    public final void f() {
        this.e = false;
    }

    @Override // dg0.s5
    public final boolean g() {
        return this.c;
    }

    @Override // dg0.s5
    public final void h(Rect[] rectArr) {
        Camera camera = this.a;
        if (camera == null) {
            com.microblink.blinkcard.util.b.l(this, "Cannot set focus area, camera is null", new Object[0]);
            return;
        }
        try {
            Camera.Parameters parameters = camera.getParameters();
            if (rectArr == null) {
                parameters.setMeteringAreas(null);
                parameters.setFocusAreas(null);
            } else {
                ArrayList arrayList = new ArrayList();
                for (int i = 0; i < parameters.getMaxNumFocusAreas() && i < rectArr.length; i++) {
                    com.microblink.blinkcard.util.b.a(this, "Adding focus area {}", rectArr[i]);
                    arrayList.add(new Camera.Area(rectArr[i], com.google.protobuf.p.c.EDITION_2023_VALUE));
                }
                ArrayList arrayList2 = new ArrayList();
                for (int i2 = 0; i2 < parameters.getMaxNumMeteringAreas() && i2 < rectArr.length; i2++) {
                    com.microblink.blinkcard.util.b.a(this, "Adding metering area {}", rectArr[i2]);
                    arrayList2.add(new Camera.Area(rectArr[i2], com.google.protobuf.p.c.EDITION_2023_VALUE));
                }
                parameters.setMeteringAreas(arrayList2);
                parameters.setFocusAreas(arrayList);
            }
            try {
                this.a.setParameters(parameters);
                this.h = rectArr;
                j();
                l(false);
            } catch (RuntimeException unused) {
                com.microblink.blinkcard.util.b.b(this, "Failed to apply new camera parameters!", new Object[0]);
            }
        } catch (RuntimeException e) {
            com.microblink.blinkcard.util.b.m(this, e, "Failed to get camera parameters. Cannot set metering areas!", new Object[0]);
        }
    }

    @Override // dg0.s5
    public final boolean i() {
        return false;
    }

    @Override // dg0.s5
    public final void j() {
        com.microblink.blinkcard.util.b.k(this, "invalidating focus", new Object[0]);
        this.b = false;
        Timer timer = this.d;
        if (timer != null) {
            timer.cancel();
        }
        this.d = null;
    }

    @Override // dg0.s5
    public final void k(Camera camera) {
        this.a = camera;
        this.c = false;
        Timer timer = this.d;
        if (timer != null) {
            timer.cancel();
            this.d = null;
        }
    }

    @Override // dg0.s5
    public final void l(boolean z) {
        if (this.a == null || this.e) {
            return;
        }
        if (!this.b || z) {
            if (this.c) {
                com.microblink.blinkcard.util.b.k(this, "Autofocus is in progress...", new Object[0]);
                return;
            }
            try {
                this.c = true;
                Timer timer = this.d;
                if (timer != null) {
                    timer.cancel();
                    this.d = null;
                }
                com.microblink.blinkcard.util.b.a(this, "requesting autofocus...", new Object[0]);
                this.j++;
                com.microblink.blinkcard.util.b.g(this, "Requests count: {}", Integer.valueOf(this.j));
                lf0.b bVar = this.g;
                if (bVar != null) {
                    bVar.b(this.h);
                }
                this.a.autoFocus(this.k);
                com.microblink.blinkcard.util.b.a(this, "request issued", new Object[0]);
            } catch (RuntimeException e) {
                com.microblink.blinkcard.util.b.m(this, e, "Autofocus call failed!", new Object[0]);
                this.k.onAutoFocus(false, this.a);
            }
        }
    }
}
