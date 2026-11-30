package com.microblink.blinkcard.hardware.camera;

import android.graphics.Rect;

/* JADX INFO: compiled from: line */
/* JADX INFO: loaded from: classes6.dex */
public interface AutofocusListener {
    void onAutofocusFailed();

    void onAutofocusStarted(Rect[] rectArr);

    void onAutofocusStopped(Rect[] rectArr);
}
