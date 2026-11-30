package com.snap.camerakit.internal;

import io.flutter.embedding.android.KeyboardMap;
import java.util.LinkedHashMap;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class rk3 implements nu3 {
    public final vz2 a;
    public volatile long b;
    public volatile vz2 c;
    public final LinkedHashMap d;

    public rk3(vz2 vz2Var) {
        vc0.j(vz2Var, "defaultSize");
        this.a = vz2Var;
        this.b = (((long) vz2Var.b) & KeyboardMap.kValueMask) | (((long) vz2Var.a) << 32);
        this.c = vz2Var;
        this.d = new LinkedHashMap();
    }

    @Override // com.snap.camerakit.internal.hx
    public final Object a(Object obj) {
        vz2 vz2Var = (vz2) obj;
        vc0.j(vz2Var, "input");
        LinkedHashMap linkedHashMap = this.d;
        Object vz2Var2 = linkedHashMap.get(vz2Var);
        if (vz2Var2 == null) {
            vz2 vz2Var3 = this.c;
            double d = vz2Var3.a * vz2Var3.b;
            double d2 = vz2Var.a * vz2Var.b;
            if (d2 < d) {
                vz2Var2 = vz2Var;
            } else {
                double dSqrt = Math.sqrt(d / d2);
                vz2Var2 = new vz2((((int) (((double) vz2Var.a) * dSqrt)) / 4) * 4, (((int) (((double) vz2Var.b) * dSqrt)) / 4) * 4);
            }
            linkedHashMap.put(vz2Var, vz2Var2);
        }
        return (vz2) vz2Var2;
    }

    public final void c(long j) {
        if (this.b != j) {
            this.d.clear();
            this.b = j;
            int i = (int) (j >> 32);
            int i2 = (int) j;
            if (i > 0 && i2 > 0) {
                this.c = new vz2(i, i2);
                fu0.a.a("MutablePackedProcessingSizeToProcessingSize", "Updated to use max size [" + this.c + "] from packed size input [" + j + ']', new Object[0]);
                return;
            }
            fu0.a.f("MutablePackedProcessingSizeToProcessingSize", "Ignoring unsupported size [" + i + 'x' + i2 + "] passed as a packed size input [" + j + "], continuing to use size [" + this.c + ']', new Object[0]);
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof rk3) && vc0.f(this.a, ((rk3) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "MutablePackedProcessingSizeToProcessingSize(defaultSize=" + this.a + ')';
    }
}
