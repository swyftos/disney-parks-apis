package com.microblink.blinkcard.view;

/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
public final class d {
    public final /* synthetic */ BaseCameraView a;

    public d(BaseCameraView baseCameraView) {
        this.a = baseCameraView;
    }

    public final void a() {
        this.a.a();
        this.a.v = false;
        BaseCameraView baseCameraView = this.a;
        if (baseCameraView.a != null) {
            baseCameraView.z(new k(this));
        }
    }

    public final void b() {
        this.a.u();
        this.a.v = true;
        BaseCameraView baseCameraView = this.a;
        if (baseCameraView.a != null) {
            baseCameraView.z(new c(this));
        }
    }

    public final void c(int i, int i2) {
        this.a.w.post(new e(this, i, i2));
    }

    public final void d(Throwable th) {
        zg0.e.c(this.a, th, "Exception caught on camera startup", new Object[0]);
        this.a.v = false;
        BaseCameraView baseCameraView = this.a;
        baseCameraView.b = true;
        baseCameraView.w.post(new m(this, th));
    }
}
