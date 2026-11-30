package com.looksery.sdk.facedetector;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
public interface ExternalFaceDetectorFactory {

    public enum DetectionQuality {
        LOW,
        MEDIUM,
        HIGH,
        DEFAULT
    }

    FaceDetector create(DetectionQuality detectionQuality);
}
