package com.microblink.blinkcard.metadata.detection.quad;

import com.microblink.blinkcard.geometry.Quadrilateral;
import com.microblink.blinkcard.metadata.detection.DisplayableDetection;

/* JADX INFO: compiled from: line */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public final class DisplayableQuadDetection extends DisplayableDetection {
    private final Quadrilateral IllIIIllII;
    private Quadrilateral llIIIlllll;

    public DisplayableQuadDetection(int i, float[] fArr, float[] fArr2) {
        super(i, fArr);
        this.IllIIIllII = new Quadrilateral(fArr2);
    }

    public Quadrilateral getDisplayLocation() {
        return this.IllIIIllII;
    }

    public Quadrilateral getTransformedDisplayLocation() {
        if (this.llIIIlllll == null) {
            float[] fArr = new float[8];
            this.IllIIIllII.toFloatArray(fArr);
            this.llIIlIlIIl.mapPoints(fArr);
            this.llIIIlllll = new Quadrilateral(fArr);
        }
        return this.llIIIlllll;
    }
}
