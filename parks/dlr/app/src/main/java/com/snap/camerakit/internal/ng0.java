package com.snap.camerakit.internal;

import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class ng0 extends y01 {
    public final long b;
    public final ArrayList c;
    public final ArrayList d;

    public ng0(int i, long j) {
        super(i);
        this.b = j;
        this.c = new ArrayList();
        this.d = new ArrayList();
    }

    public final ng0 b(int i) {
        int size = this.d.size();
        for (int i2 = 0; i2 < size; i2++) {
            ng0 ng0Var = (ng0) this.d.get(i2);
            if (ng0Var.a == i) {
                return ng0Var;
            }
        }
        return null;
    }

    public final ar0 c(int i) {
        int size = this.c.size();
        for (int i2 = 0; i2 < size; i2++) {
            ar0 ar0Var = (ar0) this.c.get(i2);
            if (ar0Var.a == i) {
                return ar0Var;
            }
        }
        return null;
    }

    @Override // com.snap.camerakit.internal.y01
    public final String toString() {
        return y01.a(this.a) + " leaves: " + Arrays.toString(this.c.toArray()) + " containers: " + Arrays.toString(this.d.toArray());
    }
}
