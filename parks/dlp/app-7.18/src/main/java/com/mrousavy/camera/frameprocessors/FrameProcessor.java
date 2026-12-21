package com.mrousavy.camera.frameprocessors;

import androidx.annotation.Keep;
import com.facebook.jni.HybridData;
import com.facebook.proguard.annotations.DoNotStrip;
import dalvik.annotation.optimization.FastNative;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes4.dex */
public final class FrameProcessor {

    @DoNotStrip
    @Keep
    private final HybridData mHybridData;

    @FastNative
    public native void call(Frame frame);

    @DoNotStrip
    @Keep
    public FrameProcessor(HybridData hybridData) {
        this.mHybridData = hybridData;
    }
}
