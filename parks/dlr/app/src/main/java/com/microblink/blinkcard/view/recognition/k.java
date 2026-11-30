package com.microblink.blinkcard.view.recognition;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
public final class k implements Runnable {
    public final /* synthetic */ String a;
    public final /* synthetic */ c b;

    public k(c cVar, String str) {
        this.b = cVar;
        this.a = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        RecognizerRunnerView.n0(this.b.a, this.a);
    }
}
