package com.mrousavy.camera.core;

import kotlin.Metadata;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/mrousavy/camera/core/RecordingWhileFrameProcessingUnavailable;", "Lcom/mrousavy/camera/core/CameraError;", "<init>", "()V", "react-native-vision-camera_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class RecordingWhileFrameProcessingUnavailable extends CameraError {
    public RecordingWhileFrameProcessingUnavailable() {
        super("system", "recording-while-frame-processing-unavailable", "Video Recordings are not possible with a Frame Processor running, because the device is running on API 22 or lower and ImageWriters are not available.", null, 8, null);
    }
}
