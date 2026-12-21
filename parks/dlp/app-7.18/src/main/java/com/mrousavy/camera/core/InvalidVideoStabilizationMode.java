package com.mrousavy.camera.core;

import com.mrousavy.camera.core.types.VideoStabilizationMode;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes4.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/mrousavy/camera/core/InvalidVideoStabilizationMode;", "Lcom/mrousavy/camera/core/CameraError;", "mode", "Lcom/mrousavy/camera/core/types/VideoStabilizationMode;", "<init>", "(Lcom/mrousavy/camera/core/types/VideoStabilizationMode;)V", "react-native-vision-camera_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class InvalidVideoStabilizationMode extends CameraError {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InvalidVideoStabilizationMode(@NotNull VideoStabilizationMode videoStabilizationMode) {
        super("format", "invalid-video-stabilization-mode", "The given format does not support the videoStabilizationMode \"" + videoStabilizationMode.getUnionValue() + "\"! Select a format that contains " + videoStabilizationMode.getUnionValue() + " in `format.supportedVideoStabilizationModes`.", null, 8, null);
        Intrinsics.checkNotNullParameter(videoStabilizationMode, "mode");
    }
}
