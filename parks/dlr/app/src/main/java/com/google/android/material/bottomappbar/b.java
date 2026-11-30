package com.google.android.material.bottomappbar;

import com.google.android.gms.maps.model.BitmapDescriptorFactory;
import y90.g;
import y90.p;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
public class b extends g implements Cloneable {
    private float a;
    private float b;
    private float c;
    private float d;
    private float e;
    private float f;

    @Override // y90.g
    public void b(float f, float f2, float f3, p pVar) {
        float f4;
        float f5;
        float f6 = this.c;
        if (f6 == BitmapDescriptorFactory.HUE_RED) {
            pVar.m(f, BitmapDescriptorFactory.HUE_RED);
            return;
        }
        float f7 = ((this.b * 2.0f) + f6) / 2.0f;
        float f8 = f3 * this.a;
        float f9 = f2 + this.e;
        float f10 = (this.d * f3) + ((1.0f - f3) * f7);
        if (f10 / f7 >= 1.0f) {
            pVar.m(f, BitmapDescriptorFactory.HUE_RED);
            return;
        }
        float f11 = this.f;
        float f12 = f11 * f3;
        boolean z = f11 == -1.0f || Math.abs((f11 * 2.0f) - f6) < 0.1f;
        if (z) {
            f4 = f10;
            f5 = 0.0f;
        } else {
            f5 = 1.75f;
            f4 = 0.0f;
        }
        float f13 = f7 + f8;
        float f14 = f4 + f8;
        float fSqrt = (float) Math.sqrt((f13 * f13) - (f14 * f14));
        float f15 = f9 - fSqrt;
        float f16 = f9 + fSqrt;
        float degrees = (float) Math.toDegrees(Math.atan(fSqrt / f14));
        float f17 = (90.0f - degrees) + f5;
        pVar.m(f15, BitmapDescriptorFactory.HUE_RED);
        float f18 = f15 - f8;
        float f19 = f15 + f8;
        float f20 = f8 * 2.0f;
        pVar.a(f18, BitmapDescriptorFactory.HUE_RED, f19, f20, 270.0f, degrees);
        if (z) {
            pVar.a(f9 - f7, (-f7) - f4, f9 + f7, f7 - f4, 180.0f - f17, (f17 * 2.0f) - 180.0f);
        } else {
            float f21 = this.b;
            float f22 = f12 * 2.0f;
            float f23 = f21 + f22;
            float f24 = f9 - f7;
            pVar.a(f24, -(f12 + f21), f23 + f24, f21 + f12, 180.0f - f17, ((f17 * 2.0f) - 180.0f) / 2.0f);
            float f25 = f9 + f7;
            float f26 = this.b;
            pVar.m(f25 - ((f26 / 2.0f) + f12), f26 + f12);
            float f27 = this.b;
            pVar.a(f25 - (f22 + f27), -(f12 + f27), f25, f27 + f12, 90.0f, f17 - 90.0f);
        }
        pVar.a(f16 - f8, BitmapDescriptorFactory.HUE_RED, f16 + f8, f20, 270.0f - degrees, degrees);
        pVar.m(f, BitmapDescriptorFactory.HUE_RED);
    }

    float c() {
        return this.d;
    }

    public float d() {
        return this.f;
    }

    float e() {
        return this.b;
    }

    float f() {
        return this.a;
    }

    public float g() {
        return this.c;
    }

    void h(float f) {
        if (f < BitmapDescriptorFactory.HUE_RED) {
            throw new IllegalArgumentException("cradleVerticalOffset must be positive.");
        }
        this.d = f;
    }

    public void i(float f) {
        this.f = f;
    }

    void j(float f) {
        this.b = f;
    }

    void k(float f) {
        this.a = f;
    }

    public void l(float f) {
        this.c = f;
    }

    void n(float f) {
        this.e = f;
    }
}
