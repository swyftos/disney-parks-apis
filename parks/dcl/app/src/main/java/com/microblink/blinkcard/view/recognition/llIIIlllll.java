package com.microblink.blinkcard.view.recognition;

/* JADX INFO: compiled from: line */
/* JADX INFO: loaded from: classes6.dex */
public final class llIIIlllll implements Runnable {
    public final /* synthetic */ RecognizerRunnerView llIIlIlIIl;

    public llIIIlllll(RecognizerRunnerView recognizerRunnerView) {
        this.llIIlIlIIl = recognizerRunnerView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.llIIlIlIIl.IIIllIIlIl.setVisibility(0);
    }
}
