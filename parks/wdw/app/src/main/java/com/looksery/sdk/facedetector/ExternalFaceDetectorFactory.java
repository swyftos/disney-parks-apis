package com.looksery.sdk.facedetector;

/* JADX INFO: loaded from: classes3.dex */
public interface ExternalFaceDetectorFactory {

    public enum DetectionQuality {
        LOW,
        MEDIUM,
        HIGH,
        DEFAULT
    }

    FaceDetector create(DetectionQuality detectionQuality);
}
