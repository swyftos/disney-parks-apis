package com.microblink.blinkcard.metadata;

import android.graphics.Matrix;

/* JADX INFO: compiled from: line */
/* JADX INFO: loaded from: classes6.dex */
public abstract class DisplayableObject {
    protected final Matrix llIIlIlIIl;

    protected DisplayableObject(float[] fArr) {
        Matrix matrix = new Matrix();
        this.llIIlIlIIl = matrix;
        matrix.setValues(fArr);
    }

    public final Matrix getTransformMatrix() {
        return this.llIIlIlIIl;
    }
}
