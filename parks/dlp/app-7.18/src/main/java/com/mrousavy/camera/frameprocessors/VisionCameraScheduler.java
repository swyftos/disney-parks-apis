package com.mrousavy.camera.frameprocessors;

import androidx.annotation.Keep;
import com.facebook.jni.HybridData;
import com.facebook.proguard.annotations.DoNotStrip;
import com.mrousavy.camera.core.CameraQueues;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes4.dex */
public class VisionCameraScheduler {

    @DoNotStrip
    @Keep
    private final HybridData mHybridData = initHybrid();

    private native HybridData initHybrid();

    /* JADX INFO: Access modifiers changed from: private */
    public native void trigger();

    @DoNotStrip
    private void scheduleTrigger() {
        CameraQueues.INSTANCE.getVideoQueue().getHandler().post(new Runnable() { // from class: com.mrousavy.camera.frameprocessors.VisionCameraScheduler$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.trigger();
            }
        });
    }
}
