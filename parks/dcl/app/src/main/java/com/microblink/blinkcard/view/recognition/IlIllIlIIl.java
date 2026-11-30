package com.microblink.blinkcard.view.recognition;

import com.microblink.blinkcard.hardware.accelerometer.ShakeCallback;

/* JADX INFO: compiled from: line */
/* JADX INFO: loaded from: classes6.dex */
public final class IlIllIlIIl implements ShakeCallback {
    public final /* synthetic */ RecognizerRunnerView llIIlIlIIl;

    public IlIllIlIIl(RecognizerRunnerView recognizerRunnerView) {
        this.llIIlIlIIl = recognizerRunnerView;
    }

    @Override // com.microblink.blinkcard.hardware.accelerometer.ShakeCallback
    public final void onShakingStarted() {
    }

    @Override // com.microblink.blinkcard.hardware.accelerometer.ShakeCallback
    public final void onShakingStopped() {
        if (RecognizerRunnerView.llIllIIlll(this.llIIlIlIIl)) {
            return;
        }
        RecognizerRunnerView.llIIlIlIIl(this.llIIlIlIIl, false);
    }
}
