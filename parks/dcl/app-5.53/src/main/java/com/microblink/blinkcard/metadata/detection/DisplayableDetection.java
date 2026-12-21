package com.microblink.blinkcard.metadata.detection;

import com.microblink.blinkcard.metadata.DisplayableObject;
import com.microblink.blinkcard.view.recognition.DetectionStatus;

/* JADX INFO: compiled from: line */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public abstract class DisplayableDetection extends DisplayableObject {
    protected final DetectionStatus IlIllIlIIl;

    protected DisplayableDetection(int i, float[] fArr) {
        super(fArr);
        this.IlIllIlIIl = DetectionStatus.values()[i];
    }

    public final DetectionStatus getDetectionStatus() {
        return this.IlIllIlIIl;
    }
}
