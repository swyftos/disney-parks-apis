package com.microblink.blinkcard.metadata.detection.points;

import androidx.annotation.Keep;
import com.microblink.blinkcard.geometry.PointSet;
import com.microblink.blinkcard.metadata.detection.DisplayableDetection;

/* JADX INFO: compiled from: line */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public final class DisplayablePointsDetection extends DisplayableDetection {
    private final PointsType IllIIIIllI;
    private final PointSet IllIIIllII;
    private PointSet llIIIlllll;

    @Keep
    public DisplayablePointsDetection(int i, float[] fArr, float[] fArr2, int i2) {
        super(i, fArr);
        this.IllIIIllII = new PointSet(fArr2);
        this.IllIIIIllI = PointsType.values()[i2];
    }

    public PointSet getPointSet() {
        return this.IllIIIllII;
    }

    public PointsType getPointsType() {
        return this.IllIIIIllI;
    }

    public PointSet getTransformedPointSet() {
        if (this.llIIIlllll == null) {
            float[] floatArray = this.IllIIIllII.toFloatArray();
            this.llIIlIlIIl.mapPoints(floatArray);
            this.llIIIlllll = new PointSet(floatArray);
        }
        return this.llIIIlllll;
    }
}
