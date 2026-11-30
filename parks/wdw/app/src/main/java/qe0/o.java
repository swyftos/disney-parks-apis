package qe0;

import com.disney.wdpro.dinecheckin.checkin.view.CheckInCollapsibleSectionHeader;

/* JADX INFO: loaded from: classes36.dex */
public final class o {
    private final float a;
    private final float b;
    private final float c;
    private final float d;
    private final float e;
    private final float f;
    private final float g;
    private final float h;
    private final float i;

    private o(float f, float f2, float f3, float f4, float f5, float f6, float f7, float f8, float f9) {
        this.a = f;
        this.b = f4;
        this.c = f7;
        this.d = f2;
        this.e = f5;
        this.f = f8;
        this.g = f3;
        this.h = f6;
        this.i = f9;
    }

    public static o b(float f, float f2, float f3, float f4, float f5, float f6, float f7, float f8, float f9, float f10, float f11, float f12, float f13, float f14, float f15, float f16) {
        return d(f9, f10, f11, f12, f13, f14, f15, f16).e(c(f, f2, f3, f4, f5, f6, f7, f8));
    }

    public static o c(float f, float f2, float f3, float f4, float f5, float f6, float f7, float f8) {
        return d(f, f2, f3, f4, f5, f6, f7, f8).a();
    }

    public static o d(float f, float f2, float f3, float f4, float f5, float f6, float f7, float f8) {
        float f9 = ((f - f3) + f5) - f7;
        float f10 = ((f2 - f4) + f6) - f8;
        if (f9 == CheckInCollapsibleSectionHeader.MASK_ACTIVE_OR_COMPLETE_ALPHA && f10 == CheckInCollapsibleSectionHeader.MASK_ACTIVE_OR_COMPLETE_ALPHA) {
            return new o(f3 - f, f5 - f3, f, f4 - f2, f6 - f4, f2, CheckInCollapsibleSectionHeader.MASK_ACTIVE_OR_COMPLETE_ALPHA, CheckInCollapsibleSectionHeader.MASK_ACTIVE_OR_COMPLETE_ALPHA, 1.0f);
        }
        float f11 = f3 - f5;
        float f12 = f7 - f5;
        float f13 = f4 - f6;
        float f14 = f8 - f6;
        float f15 = (f11 * f14) - (f12 * f13);
        float f16 = ((f14 * f9) - (f12 * f10)) / f15;
        float f17 = ((f11 * f10) - (f9 * f13)) / f15;
        return new o((f3 - f) + (f16 * f3), (f7 - f) + (f17 * f7), f, (f4 - f2) + (f16 * f4), (f8 - f2) + (f17 * f8), f2, f16, f17, 1.0f);
    }

    o a() {
        float f = this.e;
        float f2 = this.i;
        float f3 = this.f;
        float f4 = this.h;
        float f5 = (f * f2) - (f3 * f4);
        float f6 = this.g;
        float f7 = this.d;
        float f8 = (f3 * f6) - (f7 * f2);
        float f9 = (f7 * f4) - (f * f6);
        float f10 = this.c;
        float f11 = this.b;
        float f12 = this.a;
        return new o(f5, f8, f9, (f10 * f4) - (f11 * f2), (f2 * f12) - (f10 * f6), (f6 * f11) - (f4 * f12), (f11 * f3) - (f10 * f), (f10 * f7) - (f3 * f12), (f12 * f) - (f11 * f7));
    }

    o e(o oVar) {
        float f = this.a;
        float f2 = oVar.a;
        float f3 = this.d;
        float f4 = oVar.b;
        float f5 = this.g;
        float f6 = oVar.c;
        float f7 = (f * f2) + (f3 * f4) + (f5 * f6);
        float f8 = oVar.d;
        float f9 = oVar.e;
        float f10 = oVar.f;
        float f11 = (f * f8) + (f3 * f9) + (f5 * f10);
        float f12 = oVar.g;
        float f13 = oVar.h;
        float f14 = oVar.i;
        float f15 = (f * f12) + (f3 * f13) + (f5 * f14);
        float f16 = this.b;
        float f17 = this.e;
        float f18 = (f16 * f2) + (f17 * f4);
        float f19 = this.h;
        float f20 = f18 + (f19 * f6);
        float f21 = (f16 * f8) + (f17 * f9) + (f19 * f10);
        float f22 = (f16 * f12) + (f17 * f13) + (f19 * f14);
        float f23 = this.c;
        float f24 = f2 * f23;
        float f25 = this.f;
        float f26 = this.i;
        return new o(f7, f11, f15, f20, f21, f22, f24 + (f4 * f25) + (f6 * f26), (f23 * f8) + (f9 * f25) + (f10 * f26), (f23 * f12) + (f25 * f13) + (f26 * f14));
    }

    public void f(float[] fArr) {
        float f = this.a;
        float f2 = this.b;
        float f3 = this.c;
        float f4 = this.d;
        float f5 = this.e;
        float f6 = this.f;
        float f7 = this.g;
        float f8 = this.h;
        float f9 = this.i;
        int length = fArr.length - 1;
        for (int i = 0; i < length; i += 2) {
            float f10 = fArr[i];
            int i2 = i + 1;
            float f11 = fArr[i2];
            float f12 = (f3 * f10) + (f6 * f11) + f9;
            fArr[i] = (((f * f10) + (f4 * f11)) + f7) / f12;
            fArr[i2] = (((f10 * f2) + (f11 * f5)) + f8) / f12;
        }
    }
}
