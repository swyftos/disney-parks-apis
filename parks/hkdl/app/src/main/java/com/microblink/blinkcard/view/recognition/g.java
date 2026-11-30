package com.microblink.blinkcard.view.recognition;

import com.microblink.blinkcard.entities.recognizers.RecognizerBundle;
import com.microblink.blinkcard.recognition.callback.RecognitionProcessCallback;
import xg0.h6;

/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
public final class g {
    public final /* synthetic */ RecognizerRunnerView a;

    public g(RecognizerRunnerView recognizerRunnerView) {
        this.a = recognizerRunnerView;
    }

    public final c a() {
        return this.a.h0;
    }

    public final h6 b() {
        if (this.a.V.get()) {
            return null;
        }
        return (h6) this.a.d0.getAndSet(null);
    }

    public final RecognitionProcessCallback c() {
        return this.a.P;
    }

    public final RecognizerBundle d() {
        return this.a.R;
    }

    public final c e() {
        return this.a.h0;
    }
}
