package p066n;

import p098u.q0;

/* JADX INFO: compiled from: ZoomStateImpl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
class b2 implements q0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private float f18694a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final float f18695b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final float f18696c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private float f18697d;

    b2(float f5, float f6) {
        this.f18695b = f5;
        this.f18696c = f6;
    }

    private float e(float f5) {
        float f6 = this.f18695b;
        float f7 = this.f18696c;
        if (f6 == f7) {
            return 0.0f;
        }
        if (f5 == f6) {
            return 1.0f;
        }
        if (f5 == f7) {
            return 0.0f;
        }
        float f8 = 1.0f / f7;
        return ((1.0f / f5) - f8) / ((1.0f / f6) - f8);
    }

    @Override // p098u.q0
    public float a() {
        return this.f18695b;
    }

    @Override // p098u.q0
    public float b() {
        return this.f18697d;
    }

    @Override // p098u.q0
    public float c() {
        return this.f18696c;
    }

    @Override // p098u.q0
    public float d() {
        return this.f18694a;
    }

    void f(float f5) throws IllegalArgumentException {
        if (f5 <= this.f18695b && f5 >= this.f18696c) {
            this.f18694a = f5;
            this.f18697d = e(f5);
            return;
        }
        throw new IllegalArgumentException("Requested zoomRatio " + f5 + " is not within valid range [" + this.f18696c + " , " + this.f18695b + "]");
    }
}
