package com.microblink.blinkcard.view.recognition;

/* JADX INFO: loaded from: classes3.dex */
public final class h implements Runnable {
    public final /* synthetic */ RecognizerRunnerView a;

    public h(RecognizerRunnerView recognizerRunnerView) {
        this.a = recognizerRunnerView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.a.p0.setVisibility(0);
    }
}
