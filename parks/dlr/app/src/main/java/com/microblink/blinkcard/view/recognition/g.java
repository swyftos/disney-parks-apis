package com.microblink.blinkcard.view.recognition;

import com.microblink.blinkcard.entities.recognizers.RecognizerBundle;
import com.microblink.blinkcard.recognition.callback.RecognitionProcessCallback;
import dg0.i6;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
public final class g {
    public final /* synthetic */ RecognizerRunnerView a;

    public g(RecognizerRunnerView recognizerRunnerView) {
        this.a = recognizerRunnerView;
    }

    public final c a() {
        return this.a.u0;
    }

    public final i6 b() {
        if (this.a.h0.get()) {
            return null;
        }
        return (i6) this.a.q0.getAndSet(null);
    }

    public final RecognitionProcessCallback c() {
        return this.a.Q;
    }

    public final RecognizerBundle d() {
        return this.a.S;
    }

    public final c e() {
        return this.a.u0;
    }
}
