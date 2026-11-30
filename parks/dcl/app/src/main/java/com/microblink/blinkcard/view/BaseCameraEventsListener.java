package com.microblink.blinkcard.view;

import com.microblink.blinkcard.hardware.camera.AutofocusListener;

/* JADX INFO: compiled from: line */
/* JADX INFO: loaded from: classes6.dex */
public interface BaseCameraEventsListener extends AutofocusListener {
    void onCameraPreviewStarted();

    void onCameraPreviewStopped();

    void onError(Throwable th);
}
