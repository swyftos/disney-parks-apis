package com.snap.camerakit.internal;

import com.looksery.sdk.touch.TouchConverter;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class hx0 extends TouchConverter {
    public final /* synthetic */ z61 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hx0(TouchConverter.MotionEventValidationPredicate motionEventValidationPredicate, z61 z61Var) {
        super(motionEventValidationPredicate);
        this.a = z61Var;
    }

    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final float[] normalizePosition(vz2 vz2Var, float f, float f2) {
        y56 y56Var;
        vc0.j(vz2Var, "viewResolution");
        int i = this.a.d;
        if (i % n36.MERLIN_AUTH_ERROR_EVENT_FIELD_NUMBER != 0) {
            vz2Var = new vz2(vz2Var.b, vz2Var.a);
        }
        int i2 = i % n36.CHEERIOS_FLIGHT_COMPLETE_FIELD_NUMBER;
        if (i2 == 90) {
            y56Var = new y56(Float.valueOf(f2), Float.valueOf(vz2Var.b - f));
        } else if (i2 != 180) {
            y56Var = i2 != 270 ? new y56(Float.valueOf(f), Float.valueOf(f2)) : new y56(Float.valueOf(vz2Var.a - f2), Float.valueOf(f));
        } else {
            y56Var = new y56(Float.valueOf(vz2Var.a - f), Float.valueOf(vz2Var.b - f2));
        }
        float fFloatValue = ((Number) y56Var.a).floatValue();
        float fFloatValue2 = ((Number) y56Var.b).floatValue();
        vz2 vz2Var2 = this.a.c;
        float f3 = (vz2Var2.a * vz2Var.b) / (vz2Var2.b * vz2Var.a);
        return new float[]{0.5f - ((0.5f - (fFloatValue / vz2Var.a)) * Math.min(1.0f, 1.0f / f3)), 0.5f - ((0.5f - (fFloatValue2 / vz2Var.b)) * Math.min(1.0f, f3))};
    }
}
