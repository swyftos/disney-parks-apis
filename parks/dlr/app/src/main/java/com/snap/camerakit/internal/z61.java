package com.snap.camerakit.internal;

import com.looksery.sdk.touch.TouchConverter;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class z61 extends TouchConverter {
    public final hx0 a;
    public vz2 b;
    public vz2 c;
    public int d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z61(TouchConverter.MotionEventValidationPredicate motionEventValidationPredicate) {
        super(motionEventValidationPredicate);
        vc0.j(motionEventValidationPredicate, "motionEventValidationPredicate");
        this.a = new hx0(motionEventValidationPredicate, this);
        this.b = new vz2(0, 0);
        this.c = new vz2(0, 0);
    }

    public final float[] normalizePosition(Object obj, float f, float f2) {
        vz2 vz2Var = this.b;
        if (vz2Var.a != 0 && vz2Var.b != 0) {
            vz2 vz2Var2 = this.c;
            if (vz2Var2.a != 0 && vz2Var2.b != 0) {
                return this.a.normalizePosition(vz2Var, f, f2);
            }
        }
        return z35.a;
    }
}
