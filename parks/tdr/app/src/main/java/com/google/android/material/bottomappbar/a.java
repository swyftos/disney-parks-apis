package com.google.android.material.bottomappbar;

import p043p5.f;
import p043p5.m;

/* JADX INFO: compiled from: BottomAppBarTopEdgeTreatment.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class a extends f implements Cloneable {
    private float a;
    private float b;
    private float c;
    private float d;
    private float e;
    private float f;

    @Override // p043p5.f
    public void d(float f, float f2, float f3, m mVar) {
        float f4;
        float f9;
        float f10 = this.c;
        if (f10 == 0.0f) {
            mVar.m(f, 0.0f);
            return;
        }
        float f11 = ((this.b * 2.0f) + f10) / 2.0f;
        float f12 = f3 * this.a;
        float f13 = f2 + this.e;
        float f14 = (this.d * f3) + ((1.0f - f3) * f11);
        if (f14 / f11 >= 1.0f) {
            mVar.m(f, 0.0f);
            return;
        }
        float f15 = this.f;
        float f16 = f15 * f3;
        boolean z = f15 == -1.0f || Math.abs((f15 * 2.0f) - f10) < 0.1f;
        if (z) {
            f4 = f14;
            f9 = 0.0f;
        } else {
            f9 = 1.75f;
            f4 = 0.0f;
        }
        float f17 = f11 + f12;
        float f18 = f4 + f12;
        float fSqrt = (float) Math.sqrt((f17 * f17) - (f18 * f18));
        float f19 = f13 - fSqrt;
        float f20 = f13 + fSqrt;
        float degrees = (float) Math.toDegrees(Math.atan(fSqrt / f18));
        float f21 = (90.0f - degrees) + f9;
        mVar.m(f19, 0.0f);
        float f22 = f19 - f12;
        float f23 = f19 + f12;
        float f24 = f12 * 2.0f;
        mVar.a(f22, 0.0f, f23, f24, 270.0f, degrees);
        if (z) {
            mVar.a(f13 - f11, (-f11) - f4, f13 + f11, f11 - f4, 180.0f - f21, (f21 * 2.0f) - 180.0f);
        } else {
            float f25 = this.b;
            float f26 = f16 * 2.0f;
            float f27 = f25 + f26;
            float f28 = f13 - f11;
            mVar.a(f28, -(f16 + f25), f27 + f28, f25 + f16, 180.0f - f21, ((f21 * 2.0f) - 180.0f) / 2.0f);
            float f29 = f13 + f11;
            float f30 = this.b;
            mVar.m(f29 - ((f30 / 2.0f) + f16), f30 + f16);
            float f31 = this.b;
            mVar.a(f29 - (f26 + f31), -(f16 + f31), f29, f31 + f16, 90.0f, f21 - 90.0f);
        }
        mVar.a(f20 - f12, 0.0f, f20 + f12, f24, 270.0f - degrees, degrees);
        mVar.m(f, 0.0f);
    }

    float e() {
        return this.d;
    }

    public float f() {
        return this.f;
    }

    float g() {
        return this.b;
    }

    float j() {
        return this.a;
    }

    public float l() {
        return this.c;
    }

    void m(float f) {
        if (f < 0.0f) {
            throw new IllegalArgumentException("cradleVerticalOffset must be positive.");
        }
        this.d = f;
    }

    public void n(float f) {
        this.f = f;
    }

    void o(float f) {
        this.b = f;
    }

    void p(float f) {
        this.a = f;
    }

    public void q(float f) {
        this.c = f;
    }

    void r(float f) {
        this.e = f;
    }
}
