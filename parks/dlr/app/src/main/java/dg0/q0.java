package dg0;

import android.graphics.Rect;
import android.hardware.Camera;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes8.dex */
public final class q0 implements s5 {
    public Camera a;
    public lf0.b b;
    public boolean c = false;
    public Rect[] d = null;
    public boolean e = false;
    public boolean f = false;
    public q4 g;
    public final boolean h;

    public q0(lf0.b bVar, q4 q4Var, boolean z) {
        this.b = bVar;
        this.g = q4Var;
        if (q4Var.a == null) {
            throw new IllegalArgumentException("Device manager needs to have device lists loaded");
        }
        this.h = z;
    }

    @Override // dg0.s5
    public final boolean a() {
        return true;
    }

    @Override // dg0.s5
    public final boolean b() {
        return this.f;
    }

    @Override // dg0.s5
    public final void c() {
        Camera camera = this.a;
        if (camera == null || !this.e) {
            return;
        }
        try {
            camera.cancelAutoFocus();
            Camera.Parameters parameters = this.a.getParameters();
            parameters.setFocusMode("continuous-picture");
            this.a.setParameters(parameters);
        } catch (RuntimeException e) {
            com.microblink.blinkcard.util.b.m(this, e, "Failed to resume continuous autofocus because attempt to modify camera parameters failed or because autofocus cancelling has failed.", new Object[0]);
        }
    }

    @Override // dg0.s5
    public final void d() {
    }

    @Override // dg0.s5
    public final void dispose() {
        this.a = null;
        this.b = null;
        this.d = null;
        this.g = null;
    }

    @Override // dg0.s5
    public final void e() {
    }

    @Override // dg0.s5
    public final void f() {
    }

    @Override // dg0.s5
    public final boolean g() {
        com.microblink.blinkcard.util.b.k(this, "Focus in progress: {}, full autofocus in progress: {}", Boolean.valueOf(this.c), Boolean.valueOf(this.e));
        return this.c || this.e;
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
                this.d = rectArr;
            } catch (RuntimeException unused) {
                com.microblink.blinkcard.util.b.b(this, "Failed to apply new camera parameters!", new Object[0]);
            }
        } catch (RuntimeException e) {
            com.microblink.blinkcard.util.b.m(this, e, "Failed to obtain camera paremeters. Cannot set metering areas!", new Object[0]);
        }
    }

    @Override // dg0.s5
    public final boolean i() {
        return true;
    }

    @Override // dg0.s5
    public final void j() {
        this.f = false;
    }

    @Override // dg0.s5
    public final void k(Camera camera) {
        if (camera == null) {
            return;
        }
        this.a = camera;
        camera.setAutoFocusMoveCallback(new y2(this));
    }

    @Override // dg0.s5
    public final void l(boolean z) {
        if ((!z && this.f) || this.e || this.a == null) {
            return;
        }
        com.microblink.blinkcard.util.b.k(this, "Performing full autofocus cycle", new Object[0]);
        try {
            o3 o3Var = new o3(this.a);
            if (this.h) {
                o3Var.f(o3.d);
            } else {
                o3Var.f(o3.e);
            }
            try {
                this.a.setParameters(o3Var.a);
            } catch (RuntimeException e) {
                com.microblink.blinkcard.util.b.m(this, e, "Failed to transfer camera into autofocus mode from continuous autofocus. Focus may fail! This is a device issue!", new Object[0]);
            }
            lf0.b bVar = this.b;
            if (bVar != null) {
                bVar.b(this.d);
            }
            this.e = true;
            this.c = true;
            try {
                this.a.autoFocus(new b4(this));
            } catch (RuntimeException e2) {
                com.microblink.blinkcard.util.b.m(this, e2, "A runtime exception occurred while attempting to perform autofocus", new Object[0]);
                this.e = false;
                this.c = false;
                this.f = false;
                lf0.b bVar2 = this.b;
                if (bVar2 != null) {
                    bVar2.f(this.d);
                }
                Camera camera = this.a;
                if (camera != null) {
                    try {
                        Camera.Parameters parameters = camera.getParameters();
                        parameters.setFocusMode("continuous-picture");
                        this.a.setParameters(parameters);
                    } catch (RuntimeException e3) {
                        com.microblink.blinkcard.util.b.m(this, e3, "Failed to transfer camera back into continuous autofocus mode! This is a device issue!", new Object[0]);
                    }
                }
            }
        } catch (RuntimeException e4) {
            com.microblink.blinkcard.util.b.m(this, e4, "Failed to obtain parameters from camera! Cannot perform autofocus cycle.", new Object[0]);
        }
    }
}
