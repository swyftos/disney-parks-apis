package com.microblink.blinkcard.view;

import android.annotation.TargetApi;

/* JADX INFO: compiled from: line */
/* JADX INFO: loaded from: classes6.dex */
public interface CameraEventsListener extends BaseCameraEventsListener {
    @TargetApi(23)
    void onCameraPermissionDenied();
}
