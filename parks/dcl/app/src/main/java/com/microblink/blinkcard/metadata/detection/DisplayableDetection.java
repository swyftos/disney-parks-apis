package com.microblink.blinkcard.metadata.detection;

import com.microblink.blinkcard.metadata.DisplayableObject;
import com.microblink.blinkcard.view.recognition.DetectionStatus;

/* JADX INFO: compiled from: line */
/* JADX INFO: loaded from: classes6.dex */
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
