package com.mrousavy.camera.frameprocessors;

import androidx.annotation.Keep;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.facebook.proguard.annotations.DoNotStrip;
import java.util.Map;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes4.dex */
@DoNotStrip
@Keep
public abstract class FrameProcessorPlugin {
    @DoNotStrip
    @Keep
    @Nullable
    public abstract Object callback(@NonNull Frame frame, @Nullable Map<String, Object> map) throws Throwable;
}
