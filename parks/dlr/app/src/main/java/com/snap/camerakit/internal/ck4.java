package com.snap.camerakit.internal;

import android.graphics.PointF;
import com.google.android.gms.vision.Frame;
import com.google.android.gms.vision.face.Face;
import com.google.android.gms.vision.face.Landmark;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public abstract class ck4 {
    public static final Frame c(uv1 uv1Var) {
        Frame frameBuild = new Frame.Builder().setImageData(uv1Var.a(), uv1Var.c(), uv1Var.b(), 17).build();
        vc0.i(frameBuild, "Builder().setImageData(b…th, height, NV21).build()");
        return frameBuild;
    }

    public static final o9 d(Face face) {
        PointF position = null;
        PointF position2 = null;
        PointF position3 = null;
        PointF position4 = null;
        PointF position5 = null;
        for (Landmark landmark : face.getLandmarks()) {
            int type = landmark != null ? landmark.getType() : -1;
            if (type == 4) {
                position = landmark.getPosition();
            } else if (type == 5) {
                position4 = landmark.getPosition();
            } else if (type == 6) {
                position3 = landmark.getPosition();
            } else if (type == 10) {
                position2 = landmark.getPosition();
            } else if (type == 11) {
                position5 = landmark.getPosition();
            }
        }
        return new o9(face.getPosition().x, face.getPosition().y, face.getWidth(), face.getHeight(), position, position2, position3, position4, position5);
    }
}
