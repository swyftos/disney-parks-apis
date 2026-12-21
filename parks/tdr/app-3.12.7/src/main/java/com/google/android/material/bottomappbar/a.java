package com.google.android.material.bottomappbar;

import p189o5.f;
import p189o5.m;

/* JADX INFO: compiled from: BottomAppBarTopEdgeTreatment.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class a extends f implements Cloneable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private float f30588a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private float f30589b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private float f30590c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private float f30591d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private float f30592e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private float f30593f;

    @Override // p189o5.f
    public void d(float f10, float f11, float f12, m mVar) {
        float f13;
        float f14;
        float f15 = this.f30590c;
        if (f15 == 0.0f) {
            mVar.m(f10, 0.0f);
            return;
        }
        float f16 = ((this.f30589b * 2.0f) + f15) / 2.0f;
        float f17 = f12 * this.f30588a;
        float f18 = f11 + this.f30592e;
        float f19 = (this.f30591d * f12) + ((1.0f - f12) * f16);
        if (f19 / f16 >= 1.0f) {
            mVar.m(f10, 0.0f);
            return;
        }
        float f20 = this.f30593f;
        float f21 = f20 * f12;
        boolean z10 = f20 == -1.0f || Math.abs((f20 * 2.0f) - f15) < 0.1f;
        if (z10) {
            f13 = f19;
            f14 = 0.0f;
        } else {
            f14 = 1.75f;
            f13 = 0.0f;
        }
        float f22 = f16 + f17;
        float f23 = f13 + f17;
        float fSqrt = (float) Math.sqrt((f22 * f22) - (f23 * f23));
        float f24 = f18 - fSqrt;
        float f25 = f18 + fSqrt;
        float degrees = (float) Math.toDegrees(Math.atan(fSqrt / f23));
        float f26 = (90.0f - degrees) + f14;
        mVar.m(f24, 0.0f);
        float f27 = f24 - f17;
        float f28 = f24 + f17;
        float f29 = f17 * 2.0f;
        mVar.a(f27, 0.0f, f28, f29, 270.0f, degrees);
        if (z10) {
            mVar.a(f18 - f16, (-f16) - f13, f18 + f16, f16 - f13, 180.0f - f26, (f26 * 2.0f) - 180.0f);
        } else {
            float f30 = this.f30589b;
            float f31 = f21 * 2.0f;
            float f32 = f30 + f31;
            float f33 = f18 - f16;
            mVar.a(f33, -(f21 + f30), f32 + f33, f30 + f21, 180.0f - f26, ((f26 * 2.0f) - 180.0f) / 2.0f);
            float f34 = f18 + f16;
            float f35 = this.f30589b;
            mVar.m(f34 - ((f35 / 2.0f) + f21), f35 + f21);
            float f36 = this.f30589b;
            mVar.a(f34 - (f31 + f36), -(f21 + f36), f34, f36 + f21, 90.0f, f26 - 90.0f);
        }
        mVar.a(f25 - f17, 0.0f, f25 + f17, f29, 270.0f - degrees, degrees);
        mVar.m(f10, 0.0f);
    }

    float e() {
        return this.f30591d;
    }

    public float f() {
        return this.f30593f;
    }

    float g() {
        return this.f30589b;
    }

    float j() {
        return this.f30588a;
    }

    public float l() {
        return this.f30590c;
    }

    void m(float f10) {
        if (f10 < 0.0f) {
            throw new IllegalArgumentException("cradleVerticalOffset must be positive.");
        }
        this.f30591d = f10;
    }

    public void n(float f10) {
        this.f30593f = f10;
    }

    void o(float f10) {
        this.f30589b = f10;
    }

    void p(float f10) {
        this.f30588a = f10;
    }

    public void q(float f10) {
        this.f30590c = f10;
    }

    void r(float f10) {
        this.f30592e = f10;
    }
}
