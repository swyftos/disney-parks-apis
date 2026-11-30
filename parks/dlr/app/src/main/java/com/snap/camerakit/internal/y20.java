package com.snap.camerakit.internal;

import com.looksery.sdk.facedetector.ExternalFaceDetectorFactory;
import com.looksery.sdk.facedetector.FaceDetector;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class y20 implements ExternalFaceDetectorFactory {
    public final gz0 a;
    public final lk b;

    public y20(gz0 gz0Var, lk lkVar) {
        vc0.j(gz0Var, "mobileServicesFaceDetectorFactory");
        vc0.j(lkVar, "configurationRepository");
        this.a = gz0Var;
        this.b = lkVar;
    }

    public final FaceDetector create(ExternalFaceDetectorFactory.DetectionQuality detectionQuality) {
        vc0.j(detectionQuality, "quality");
        if (this.b.read().a(ev1.ALLOW_EXTERNAL_FACE_DETECTOR_FOR_CORE)) {
            return new js(this.a.a(new fp0(detectionQuality != ExternalFaceDetectorFactory.DetectionQuality.HIGH)));
        }
        fu0.a.a("MobileServicesExternalFaceDetectorFactory", "External face detector is disabled", new Object[0]);
        FaceDetector faceDetector = FaceDetector.NOOP;
        vc0.i(faceDetector, "{\n            Timber.d(T…ceDetector.NOOP\n        }");
        return faceDetector;
    }
}
