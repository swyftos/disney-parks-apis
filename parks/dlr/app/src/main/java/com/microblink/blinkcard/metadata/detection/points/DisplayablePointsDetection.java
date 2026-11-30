package com.microblink.blinkcard.metadata.detection.points;

import androidx.annotation.Keep;
import com.microblink.blinkcard.geometry.PointSet;
import rf0.a;
import sf0.b;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
public final class DisplayablePointsDetection extends a {
    private final PointSet c;
    private PointSet d;
    private final b e;

    @Keep
    public DisplayablePointsDetection(int i, float[] fArr, float[] fArr2, int i2) {
        super(i, fArr);
        this.c = new PointSet(fArr2);
        this.e = b.values()[i2];
    }

    public b c() {
        return this.e;
    }

    public PointSet d() {
        if (this.d == null) {
            float[] fArrB = this.c.b();
            this.a.mapPoints(fArrB);
            this.d = new PointSet(fArrB);
        }
        return this.d;
    }
}
