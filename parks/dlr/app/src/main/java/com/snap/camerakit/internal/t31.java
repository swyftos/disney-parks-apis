package com.snap.camerakit.internal;

import android.util.SparseArray;
import android.util.SparseBooleanArray;
import java.util.Map;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class t31 extends y45 {
    public static final t31 M = new t31(new vd1());
    public final boolean A;
    public final boolean B;
    public final boolean C;
    public final boolean D;
    public final boolean E;
    public final boolean F;
    public final boolean G;
    public final boolean H;
    public final boolean I;
    public final boolean J;
    public final SparseArray K;
    public final SparseBooleanArray L;
    public final int z;

    static {
        new jq();
    }

    public t31(vd1 vd1Var) {
        super(vd1Var);
        this.A = vd1Var.y;
        this.B = vd1Var.z;
        this.C = vd1Var.A;
        this.D = vd1Var.B;
        this.E = vd1Var.C;
        this.F = vd1Var.D;
        this.G = vd1Var.E;
        this.z = vd1Var.F;
        this.H = vd1Var.G;
        this.I = vd1Var.H;
        this.J = vd1Var.I;
        this.K = vd1Var.J;
        this.L = vd1Var.K;
    }

    @Override // com.snap.camerakit.internal.y45
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && t31.class == obj.getClass()) {
            t31 t31Var = (t31) obj;
            if (super.equals(t31Var) && this.A == t31Var.A && this.B == t31Var.B && this.C == t31Var.C && this.D == t31Var.D && this.E == t31Var.E && this.F == t31Var.F && this.G == t31Var.G && this.z == t31Var.z && this.H == t31Var.H && this.I == t31Var.I && this.J == t31Var.J) {
                SparseBooleanArray sparseBooleanArray = this.L;
                SparseBooleanArray sparseBooleanArray2 = t31Var.L;
                int size = sparseBooleanArray.size();
                if (sparseBooleanArray2.size() == size) {
                    for (int i = 0; i < size; i++) {
                        if (sparseBooleanArray2.indexOfKey(sparseBooleanArray.keyAt(i)) >= 0) {
                        }
                    }
                    SparseArray sparseArray = this.K;
                    SparseArray sparseArray2 = t31Var.K;
                    int size2 = sparseArray.size();
                    if (sparseArray2.size() == size2) {
                        for (int i2 = 0; i2 < size2; i2++) {
                            int iIndexOfKey = sparseArray2.indexOfKey(sparseArray.keyAt(i2));
                            if (iIndexOfKey >= 0) {
                                Map map = (Map) sparseArray.valueAt(i2);
                                Map map2 = (Map) sparseArray2.valueAt(iIndexOfKey);
                                if (map2.size() == map.size()) {
                                    for (Map.Entry entry : map.entrySet()) {
                                        ct2 ct2Var = (ct2) entry.getKey();
                                        if (!map2.containsKey(ct2Var) || !up3.p(entry.getValue(), map2.get(ct2Var))) {
                                        }
                                    }
                                }
                            }
                        }
                        return true;
                    }
                }
            }
        }
        return false;
    }

    @Override // com.snap.camerakit.internal.y45
    public final int hashCode() {
        return ((((((((((((((((((((((super.hashCode() + 31) * 31) + (this.A ? 1 : 0)) * 31) + (this.B ? 1 : 0)) * 31) + (this.C ? 1 : 0)) * 31) + (this.D ? 1 : 0)) * 31) + (this.E ? 1 : 0)) * 31) + (this.F ? 1 : 0)) * 31) + (this.G ? 1 : 0)) * 31) + this.z) * 31) + (this.H ? 1 : 0)) * 31) + (this.I ? 1 : 0)) * 31) + (this.J ? 1 : 0);
    }
}
