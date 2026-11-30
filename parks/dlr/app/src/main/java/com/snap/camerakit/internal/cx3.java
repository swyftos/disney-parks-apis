package com.snap.camerakit.internal;

import android.util.SparseArray;
import com.google.android.gms.vision.face.Face;
import com.google.android.gms.vision.face.FaceDetector;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class cx3 implements w40 {
    public final FaceDetector a;
    public final z30 b;
    public final boolean c;

    public cx3(FaceDetector faceDetector, boolean z) {
        this.a = faceDetector;
        this.b = new z30("FaceDetector", "close()", z);
        this.c = faceDetector.isOperational();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.a.release();
        this.b.a();
    }

    public final void finalize() {
        this.b.c();
    }

    @Override // com.snap.camerakit.internal.w40
    public final List j(uv1 uv1Var) {
        SparseArray sparseArrayDetect = this.a.detect(ck4.c(uv1Var));
        ev2 ev2VarB = qy1.b(0, sparseArrayDetect.size());
        ArrayList arrayList = new ArrayList();
        Iterator it = ev2VarB.iterator();
        while (true) {
            tk2 tk2Var = (tk2) it;
            if (!tk2Var.hasNext()) {
                return arrayList;
            }
            Object objValueAt = sparseArrayDetect.valueAt(tk2Var.a());
            Face face = (Face) objValueAt;
            if (face.getWidth() < 0.0f || face.getHeight() < 0.0f) {
                objValueAt = null;
            }
            Face face2 = (Face) objValueAt;
            o9 o9VarD = face2 != null ? ck4.d(face2) : null;
            if (o9VarD != null) {
                arrayList.add(o9VarD);
            }
        }
    }

    @Override // com.snap.camerakit.internal.w40
    public final boolean l() {
        return this.c;
    }
}
