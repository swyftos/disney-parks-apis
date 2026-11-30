package com.microblink.blinkcard.view.recognition;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
public final class e implements Runnable {
    public final /* synthetic */ RecognizerRunnerView a;

    public e(RecognizerRunnerView recognizerRunnerView) {
        this.a = recognizerRunnerView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.a.p0.setVisibility(8);
    }
}
