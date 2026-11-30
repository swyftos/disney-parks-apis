package com.snap.camerakit.internal;

import android.util.SparseBooleanArray;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class zz0 {
    public final SparseBooleanArray a = new SparseBooleanArray();
    public boolean b;

    public final zz0 a(int i) {
        if (this.b) {
            throw new IllegalStateException();
        }
        this.a.append(i, true);
        return this;
    }

    public final x91 b() {
        if (this.b) {
            throw new IllegalStateException();
        }
        this.b = true;
        return new x91(this.a);
    }
}
