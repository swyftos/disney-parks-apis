package xg0;

import android.graphics.Rect;
import android.hardware.Camera;
import java.util.ArrayList;
import java.util.Timer;

/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
public final class f3 implements r5 {
    public Camera a;
    public volatile boolean c;
    public fg0.b g;
    public p4 i;
    public volatile boolean b = false;
    public Timer d = null;
    public volatile boolean e = false;
    public int f = 0;
    public Rect[] h = null;
    public volatile int j = 0;
    public final f4 k = new f4(this);

    public f3(fg0.b bVar, p4 p4Var) {
        this.g = bVar;
        this.i = p4Var;
        if (p4Var.a == null) {
            throw new IllegalArgumentException("Device manager needs to have device lists loaded");
        }
    }

    @Override // xg0.r5
    public final boolean a() {
        return true;
    }

    @Override // xg0.r5
    public final boolean b() {
        return this.b;
    }

    @Override // xg0.r5
    public final void c() {
        if (this.a == null || !this.c) {
            return;
        }
        try {
            this.a.cancelAutoFocus();
        } catch (RuntimeException e) {
            zg0.e.m(this, e, "There has been error in cancelling autofocus cycle. This probably a bug in device", new Object[0]);
        }
        this.c = false;
        this.j--;
    }

    @Override // xg0.r5
    public final void d() {
        l(false);
    }

    @Override // xg0.r5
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

    @Override // xg0.r5
    public final void e() {
        this.e = true;
        this.b = false;
    }

    @Override // xg0.r5
    public final void f() {
        this.e = false;
    }

    @Override // xg0.r5
    public final boolean g() {
        return this.c;
    }

    @Override // xg0.r5
    public final void h(Rect[] rectArr) {
        Camera camera = this.a;
        if (camera == null) {
            zg0.e.l(this, "Cannot set focus area, camera is null", new Object[0]);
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
                    zg0.e.a(this, "Adding focus area {}", rectArr[i]);
                    arrayList.add(new Camera.Area(rectArr[i], 1000));
                }
                ArrayList arrayList2 = new ArrayList();
                for (int i2 = 0; i2 < parameters.getMaxNumMeteringAreas() && i2 < rectArr.length; i2++) {
                    zg0.e.a(this, "Adding metering area {}", rectArr[i2]);
                    arrayList2.add(new Camera.Area(rectArr[i2], 1000));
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
                zg0.e.b(this, "Failed to apply new camera parameters!", new Object[0]);
            }
        } catch (RuntimeException e) {
            zg0.e.m(this, e, "Failed to get camera parameters. Cannot set metering areas!", new Object[0]);
        }
    }

    @Override // xg0.r5
    public final boolean i() {
        return false;
    }

    @Override // xg0.r5
    public final void j() {
        zg0.e.k(this, "invalidating focus", new Object[0]);
        this.b = false;
        Timer timer = this.d;
        if (timer != null) {
            timer.cancel();
        }
        this.d = null;
    }

    @Override // xg0.r5
    public final void k(Camera camera) {
        this.a = camera;
        this.c = false;
        Timer timer = this.d;
        if (timer != null) {
            timer.cancel();
            this.d = null;
        }
    }

    @Override // xg0.r5
    public final void l(boolean z) {
        if (this.a == null || this.e) {
            return;
        }
        if (!this.b || z) {
            if (this.c) {
                zg0.e.k(this, "Autofocus is in progress...", new Object[0]);
                return;
            }
            try {
                this.c = true;
                Timer timer = this.d;
                if (timer != null) {
                    timer.cancel();
                    this.d = null;
                }
                zg0.e.a(this, "requesting autofocus...", new Object[0]);
                this.j++;
                zg0.e.g(this, "Requests count: {}", Integer.valueOf(this.j));
                fg0.b bVar = this.g;
                if (bVar != null) {
                    bVar.b(this.h);
                }
                this.a.autoFocus(this.k);
                zg0.e.a(this, "request issued", new Object[0]);
            } catch (RuntimeException e) {
                zg0.e.m(this, e, "Autofocus call failed!", new Object[0]);
                this.k.onAutoFocus(false, this.a);
            }
        }
    }
}
