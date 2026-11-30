package vd0;

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
public class s {
    private final float a;
    private final float b;

    public s(float f, float f2) {
        this.a = f;
        this.b = f2;
    }

    private static float a(s sVar, s sVar2, s sVar3) {
        float f = sVar2.a;
        float f2 = sVar2.b;
        return ((sVar3.a - f) * (sVar.b - f2)) - ((sVar3.b - f2) * (sVar.a - f));
    }

    public static float b(s sVar, s sVar2) {
        return de0.a.a(sVar.a, sVar.b, sVar2.a, sVar2.b);
    }

    public static void e(s[] sVarArr) {
        s sVar;
        s sVar2;
        s sVar3;
        float fB = b(sVarArr[0], sVarArr[1]);
        float fB2 = b(sVarArr[1], sVarArr[2]);
        float fB3 = b(sVarArr[0], sVarArr[2]);
        if (fB2 >= fB && fB2 >= fB3) {
            sVar = sVarArr[0];
            sVar2 = sVarArr[1];
            sVar3 = sVarArr[2];
        } else if (fB3 < fB2 || fB3 < fB) {
            sVar = sVarArr[2];
            sVar2 = sVarArr[0];
            sVar3 = sVarArr[1];
        } else {
            sVar = sVarArr[1];
            sVar2 = sVarArr[0];
            sVar3 = sVarArr[2];
        }
        if (a(sVar2, sVar, sVar3) < 0.0f) {
            s sVar4 = sVar3;
            sVar3 = sVar2;
            sVar2 = sVar4;
        }
        sVarArr[0] = sVar2;
        sVarArr[1] = sVar;
        sVarArr[2] = sVar3;
    }

    public final float c() {
        return this.a;
    }

    public final float d() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof s) {
            s sVar = (s) obj;
            if (this.a == sVar.a && this.b == sVar.b) {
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
