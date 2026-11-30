package com.snap.camerakit.internal;

import android.util.SparseBooleanArray;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class x91 {
    public final SparseBooleanArray a;

    public x91(SparseBooleanArray sparseBooleanArray) {
        this.a = sparseBooleanArray;
    }

    public final int a(int i) {
        int size = this.a.size();
        if (i < 0 || i >= size) {
            throw new IndexOutOfBoundsException();
        }
        return this.a.keyAt(i);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof x91)) {
            return false;
        }
        x91 x91Var = (x91) obj;
        if (up3.a >= 24) {
            return this.a.equals(x91Var.a);
        }
        if (this.a.size() != x91Var.a.size()) {
            return false;
        }
        for (int i = 0; i < this.a.size(); i++) {
            if (a(i) != x91Var.a(i)) {
                return false;
            }
        }
        return true;
    }

    public final int hashCode() {
        if (up3.a >= 24) {
            return this.a.hashCode();
        }
        int size = this.a.size();
        for (int i = 0; i < this.a.size(); i++) {
            size = (size * 31) + a(i);
        }
        return size;
    }
}
