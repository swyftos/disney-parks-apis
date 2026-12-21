package com.microblink.blinkcard.metadata;

import com.microblink.blinkcard.metadata.detection.FailedDetectionCallback;
import com.microblink.blinkcard.metadata.detection.points.PointsDetectionCallback;
import com.microblink.blinkcard.metadata.detection.quad.QuadDetectionCallback;
import com.microblink.blinkcard.metadata.glare.GlareCallback;
import com.microblink.blinkcard.metadata.image.DebugImageCallback;
import com.microblink.blinkcard.metadata.ocr.OcrCallback;
import com.microblink.blinkcard.metadata.recognition.FirstSideRecognitionCallback;
import com.microblink.blinkcard.metadata.text.DebugTextCallback;

/* JADX INFO: compiled from: line */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public final class MetadataCallbacks {
    private FailedDetectionCallback IIlIIIllIl;
    private FirstSideRecognitionCallback IlIllIlIIl;
    private DebugTextCallback IllIIIIllI;
    private GlareCallback IllIIIllII;
    private QuadDetectionCallback lIlIIIIlIl;
    private DebugImageCallback llIIIlllll;
    private PointsDetectionCallback llIIlIIlll;
    private OcrCallback llIIlIlIIl;

    public DebugImageCallback getDebugImageCallback() {
        return this.llIIIlllll;
    }

    public DebugTextCallback getDebugTextCallback() {
        return this.IllIIIIllI;
    }

    public FailedDetectionCallback getFailedDetectionCallback() {
        return this.IIlIIIllIl;
    }

    public FirstSideRecognitionCallback getFirstSideRecognitionCallback() {
        return this.IlIllIlIIl;
    }

    public GlareCallback getGlareCallback() {
        return this.IllIIIllII;
    }

    public OcrCallback getOcrCallback() {
        return this.llIIlIlIIl;
    }

    public PointsDetectionCallback getPointsDetectionCallback() {
        return this.llIIlIIlll;
    }

    public QuadDetectionCallback getQuadDetectionCallback() {
        return this.lIlIIIIlIl;
    }

    public void setDebugImageCallback(DebugImageCallback debugImageCallback) {
        this.llIIIlllll = debugImageCallback;
    }

    public void setDebugTextCallback(DebugTextCallback debugTextCallback) {
        this.IllIIIIllI = debugTextCallback;
    }

    public void setFailedDetectionCallback(FailedDetectionCallback failedDetectionCallback) {
        this.IIlIIIllIl = failedDetectionCallback;
    }

    public void setFirstSideRecognitionCallback(FirstSideRecognitionCallback firstSideRecognitionCallback) {
        this.IlIllIlIIl = firstSideRecognitionCallback;
    }

    public void setGlareCallback(GlareCallback glareCallback) {
        this.IllIIIllII = glareCallback;
    }

    public void setOcrCallback(OcrCallback ocrCallback) {
        this.llIIlIlIIl = ocrCallback;
    }

    public void setPointsDetectionCallback(PointsDetectionCallback pointsDetectionCallback) {
        this.llIIlIIlll = pointsDetectionCallback;
    }

    public void setQuadDetectionCallback(QuadDetectionCallback quadDetectionCallback) {
        this.lIlIIIIlIl = quadDetectionCallback;
    }
}
