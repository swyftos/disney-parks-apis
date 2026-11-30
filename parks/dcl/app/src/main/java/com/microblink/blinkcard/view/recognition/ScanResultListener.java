package com.microblink.blinkcard.view.recognition;

import com.microblink.blinkcard.recognition.RecognitionSuccessType;

/* JADX INFO: compiled from: line */
/* JADX INFO: loaded from: classes6.dex */
public interface ScanResultListener {
    void onScanningDone(RecognitionSuccessType recognitionSuccessType);

    void onUnrecoverableError(Throwable th);
}
