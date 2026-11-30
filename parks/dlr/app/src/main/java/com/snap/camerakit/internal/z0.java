package com.snap.camerakit.internal;

import com.snap.camerakit.ImageProcessor;
import java.util.Collections;
import java.util.Set;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class z0 implements pq2 {
    public static final z0 a = new z0();

    @Override // com.snap.camerakit.internal.pq2
    public final Object a(Object obj) {
        u41 u41Var = (u41) obj;
        vc0.j(u41Var, "request");
        if (u41Var instanceof mk0) {
            Set setSingleton = Collections.singleton(ImageProcessor.Input.b.SURFACE_TRACKING);
            vc0.i(setSingleton, "singleton(element)");
            return setSingleton;
        }
        if (u41Var instanceof av0) {
            return d30.a;
        }
        throw new IllegalStateException("Unexpected tracking request " + u41Var);
    }
}
