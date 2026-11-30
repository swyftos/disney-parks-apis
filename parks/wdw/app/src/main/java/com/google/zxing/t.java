package com.google.zxing;

import com.disney.wdpro.dinecheckin.checkin.view.CheckInCollapsibleSectionHeader;

/* JADX INFO: loaded from: classes36.dex */
public class t {
    private final float a;
    private final float b;

    public t(float f, float f2) {
        this.a = f;
        this.b = f2;
    }

    private static float a(t tVar, t tVar2, t tVar3) {
        float f = tVar2.a;
        float f2 = tVar2.b;
        return ((tVar3.a - f) * (tVar.b - f2)) - ((tVar3.b - f2) * (tVar.a - f));
    }

    public static float b(t tVar, t tVar2) {
        return re0.a.a(tVar.a, tVar.b, tVar2.a, tVar2.b);
    }

    public static void e(t[] tVarArr) {
        t tVar;
        t tVar2;
        t tVar3;
        float fB = b(tVarArr[0], tVarArr[1]);
        float fB2 = b(tVarArr[1], tVarArr[2]);
        float fB3 = b(tVarArr[0], tVarArr[2]);
        if (fB2 >= fB && fB2 >= fB3) {
            tVar = tVarArr[0];
            tVar2 = tVarArr[1];
            tVar3 = tVarArr[2];
        } else if (fB3 < fB2 || fB3 < fB) {
            tVar = tVarArr[2];
            tVar2 = tVarArr[0];
            tVar3 = tVarArr[1];
        } else {
            tVar = tVarArr[1];
            tVar2 = tVarArr[0];
            tVar3 = tVarArr[2];
        }
        if (a(tVar2, tVar, tVar3) < CheckInCollapsibleSectionHeader.MASK_ACTIVE_OR_COMPLETE_ALPHA) {
            t tVar4 = tVar3;
            tVar3 = tVar2;
            tVar2 = tVar4;
        }
        tVarArr[0] = tVar2;
        tVarArr[1] = tVar;
        tVarArr[2] = tVar3;
    }

    public final float c() {
        return this.a;
    }

    public final float d() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof t) {
            t tVar = (t) obj;
            if (this.a == tVar.a && this.b == tVar.b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return (Float.floatToIntBits(this.a) * 31) + Float.floatToIntBits(this.b);
    }

    public final String toString() {
        return "(" + this.a + ',' + this.b + ')';
    }
}
