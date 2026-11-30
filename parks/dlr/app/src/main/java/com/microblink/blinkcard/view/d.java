package com.microblink.blinkcard.view;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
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
            baseCameraView.B(new k(this));
        }
    }

    public final void b() {
        this.a.v();
        this.a.v = true;
        BaseCameraView baseCameraView = this.a;
        if (baseCameraView.a != null) {
            baseCameraView.B(new c(this));
        }
    }

    public final void c(int i, int i2) {
        this.a.w.post(new e(this, i, i2));
    }

    public final void d(Throwable th) {
        com.microblink.blinkcard.util.b.c(this.a, th, "Exception caught on camera startup", new Object[0]);
        this.a.v = false;
        BaseCameraView baseCameraView = this.a;
        baseCameraView.b = true;
        baseCameraView.w.post(new m(this, th));
    }
}
