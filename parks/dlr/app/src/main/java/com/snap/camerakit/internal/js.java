package com.snap.camerakit.internal;

import com.looksery.sdk.facedetector.FaceDetector;
import com.venuenext.vncoredata.data.storage.StorageUtil;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class js implements FaceDetector {
    public final w40 a;

    public js(w40 w40Var) {
        vc0.j(w40Var, "mobileServicesFaceDetector");
        this.a = w40Var;
    }

    public final void close() throws IOException {
        this.a.close();
    }

    public final float[] detectFacesOnImage(int i, int i2, ByteBuffer byteBuffer) {
        vc0.j(byteBuffer, StorageUtil.StorageKeyNames.IMAGE);
        List<o9> listJ = this.a.j(new uv1(i, i2, byteBuffer));
        ArrayList arrayList = new ArrayList();
        for (o9 o9Var : listJ) {
            wt.f(ss5.c(Float.valueOf(o9Var.a), Float.valueOf(o9Var.b), Float.valueOf(o9Var.c), Float.valueOf(o9Var.d)), arrayList);
        }
        float[] fArr = new float[arrayList.size()];
        Iterator it = arrayList.iterator();
        int i3 = 0;
        while (it.hasNext()) {
            fArr[i3] = ((Number) it.next()).floatValue();
            i3++;
        }
        return fArr;
    }

    public final boolean isOperational() {
        return this.a.l();
    }
}
