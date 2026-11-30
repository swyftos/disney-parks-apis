package com.snap.camerakit.internal;

import com.snap.camerakit.ImageProcessor;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public abstract class wa4 {
    public static final AtomicBoolean a = new AtomicBoolean(false);

    public static final q84 a(ImageProcessor.Input input) {
        return input.c() ? q84.FRONT : q84.BACK;
    }

    public static final jf b(ImageProcessor.Input input) {
        jf jfVarB;
        oy1 oy1Var = input instanceof oy1 ? (oy1) input : null;
        return (oy1Var == null || (jfVarB = oy1Var.b()) == null) ? h5.a : jfVarB;
    }
}
