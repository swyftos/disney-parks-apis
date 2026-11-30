package com.snap.camerakit.internal;

import android.content.Context;
import com.google.android.gms.vision.face.FaceDetector;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class v74 implements gz0 {
    public final Context a;

    public v74(Context context) {
        this.a = context;
    }

    @Override // com.snap.camerakit.internal.gz0
    public final w40 a(fp0 fp0Var) {
        FaceDetector faceDetectorC = c(fp0Var);
        vc0.i(faceDetectorC, "createGmsDetector(settings)");
        return new cx3(faceDetectorC, false);
    }

    @Override // com.snap.camerakit.internal.gz0
    public final w40 b(fp0 fp0Var) {
        FaceDetector faceDetectorC = c(fp0Var);
        vc0.i(faceDetectorC, "createGmsDetector(settings)");
        return new cx3(faceDetectorC, true);
    }

    public final FaceDetector c(fp0 fp0Var) {
        return new FaceDetector.Builder(this.a).setTrackingEnabled(false).setLandmarkType(fp0Var.a() ? 1 : 0).setClassificationType(0).setMode(!fp0Var.c() ? 1 : 0).setProminentFaceOnly(fp0Var.b()).build();
    }
}
