package com.microblink.blinkcard.view.recognition;

import com.microblink.blinkcard.hardware.accelerometer.ShakeCallback;

/* JADX INFO: compiled from: line */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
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
