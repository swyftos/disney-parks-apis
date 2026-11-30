package xg0;

import android.graphics.Rect;
import android.hardware.Camera;
import java.util.ArrayList;

/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
public final class q0 implements r5 {
    public Camera a;
    public fg0.b b;
    public boolean c = false;
    public Rect[] d = null;
    public boolean e = false;
    public boolean f = false;
    public p4 g;
    public final boolean h;

    public q0(fg0.b bVar, p4 p4Var, boolean z) {
        this.b = bVar;
        this.g = p4Var;
        if (p4Var.a == null) {
            throw new IllegalArgumentException("Device manager needs to have device lists loaded");
        }
        this.h = z;
    }

    @Override // xg0.r5
    public final boolean a() {
        return true;
    }

    @Override // xg0.r5
    public final boolean b() {
        return this.f;
    }

    @Override // xg0.r5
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
            zg0.e.m(this, e, "Failed to resume continuous autofocus because attempt to modify camera parameters failed or because autofocus cancelling has failed.", new Object[0]);
        }
    }

    @Override // xg0.r5
    public final void d() {
    }

    @Override // xg0.r5
    public final void dispose() {
        this.a = null;
        this.b = null;
        this.d = null;
        this.g = null;
    }

    @Override // xg0.r5
    public final void e() {
    }

    @Override // xg0.r5
    public final void f() {
    }

    @Override // xg0.r5
    public final boolean g() {
        zg0.e.k(this, "Focus in progress: {}, full autofocus in progress: {}", Boolean.valueOf(this.c), Boolean.valueOf(this.e));
        return this.c || this.e;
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
                this.d = rectArr;
            } catch (RuntimeException unused) {
                zg0.e.b(this, "Failed to apply new camera parameters!", new Object[0]);
            }
        } catch (RuntimeException e) {
            zg0.e.m(this, e, "Failed to obtain camera paremeters. Cannot set metering areas!", new Object[0]);
        }
    }

    @Override // xg0.r5
    public final boolean i() {
        return true;
    }

    @Override // xg0.r5
    public final void j() {
        this.f = false;
    }

    @Override // xg0.r5
    public final void k(Camera camera) {
        if (camera == null) {
            return;
        }
        this.a = camera;
        camera.setAutoFocusMoveCallback(new x2(this));
    }

    @Override // xg0.r5
    public final void l(boolean z) {
        if ((!z && this.f) || this.e || this.a == null) {
            return;
        }
        zg0.e.k(this, "Performing full autofocus cycle", new Object[0]);
        try {
            n3 n3Var = new n3(this.a);
            if (this.h) {
                n3Var.e(n3.d);
            } else {
                n3Var.e(n3.e);
            }
            try {
                this.a.setParameters(n3Var.a);
            } catch (RuntimeException e) {
                zg0.e.m(this, e, "Failed to transfer camera into autofocus mode from continuous autofocus. Focus may fail! This is a device issue!", new Object[0]);
            }
            fg0.b bVar = this.b;
            if (bVar != null) {
                bVar.b(this.d);
            }
            this.e = true;
            this.c = true;
            try {
                this.a.autoFocus(new a4(this));
            } catch (RuntimeException e2) {
                zg0.e.m(this, e2, "A runtime exception occurred while attempting to perform autofocus", new Object[0]);
                this.e = false;
                this.c = false;
                this.f = false;
                fg0.b bVar2 = this.b;
                if (bVar2 != null) {
                    bVar2.e(this.d);
                }
                Camera camera = this.a;
                if (camera != null) {
                    try {
                        Camera.Parameters parameters = camera.getParameters();
                        parameters.setFocusMode("continuous-picture");
                        this.a.setParameters(parameters);
                    } catch (RuntimeException e3) {
                        zg0.e.m(this, e3, "Failed to transfer camera back into continuous autofocus mode! This is a device issue!", new Object[0]);
                    }
                }
            }
        } catch (RuntimeException e4) {
            zg0.e.m(this, e4, "Failed to obtain parameters from camera! Cannot perform autofocus cycle.", new Object[0]);
        }
    }
}
