package p171n;

import p261u.q0;

/* JADX INFO: compiled from: ZoomStateImpl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
class b2 implements q0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private float f48442a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final float f48443b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final float f48444c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private float f48445d;

    b2(float f10, float f11) {
        this.f48443b = f10;
        this.f48444c = f11;
    }

    private float e(float f10) {
        float f11 = this.f48443b;
        float f12 = this.f48444c;
        if (f11 == f12) {
            return 0.0f;
        }
        if (f10 == f11) {
            return 1.0f;
        }
        if (f10 == f12) {
            return 0.0f;
        }
        float f13 = 1.0f / f12;
        return ((1.0f / f10) - f13) / ((1.0f / f11) - f13);
    }

    @Override // p261u.q0
    public float a() {
        return this.f48443b;
    }

    @Override // p261u.q0
    public float b() {
        return this.f48445d;
    }

    @Override // p261u.q0
    public float c() {
        return this.f48444c;
    }

    @Override // p261u.q0
    public float d() {
        return this.f48442a;
    }

    void f(float f10) throws IllegalArgumentException {
        if (f10 <= this.f48443b && f10 >= this.f48444c) {
            this.f48442a = f10;
            this.f48445d = e(f10);
            return;
        }
        throw new IllegalArgumentException("Requested zoomRatio " + f10 + " is not within valid range [" + this.f48444c + " , " + this.f48443b + "]");
    }
}
