package com.microblink.blinkcard.view.recognition;

import com.microblink.blinkcard.entities.recognizers.RecognizerBundle;
import xg0.i6;
import xg0.k0;
import xg0.p0;

/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
public final class c implements k0, p0, i6 {
    public final /* synthetic */ RecognizerRunnerView a;

    public c(RecognizerRunnerView recognizerRunnerView) {
        this.a = recognizerRunnerView;
    }

    @Override // xg0.p0
    public final void a(Throwable th) {
        this.a.z(new f(this, th));
    }

    @Override // xg0.i6
    public final void b(String str) {
        this.a.W.set(true);
        this.a.z(new k(this, str));
    }

    @Override // xg0.k0
    public final void c(tg0.b bVar) {
        if (this.a.W.get()) {
            return;
        }
        zg0.e.k(this.a, "recognition done", new Object[0]);
        boolean z = bVar == tg0.b.PARTIAL;
        RecognizerRunnerView recognizerRunnerView = this.a;
        zg0.e.k(recognizerRunnerView, "Is camera active: {}, Should start timer: {}", Boolean.valueOf(recognizerRunnerView.m()), Boolean.valueOf(z));
        if (this.a.m() && z) {
            RecognizerRunnerView recognizerRunnerView2 = this.a;
            recognizerRunnerView2.setRecognitionTimeout(recognizerRunnerView2.R.k());
        } else {
            RecognizerRunnerView.e0(this.a);
        }
        if (this.a.Q != null) {
            this.a.Q.a(bVar);
        }
        if (this.a.R.l() != RecognizerBundle.c.RECOGNITION) {
            RecognizerRunnerView.n0(this.a, true);
            this.a.u0();
        } else if (bVar == tg0.b.SUCCESSFUL) {
            RecognizerRunnerView.m0(this.a, bVar);
        } else {
            this.a.u0();
        }
    }

    @Override // xg0.k0
    public final void d(tg0.b bVar) {
        if (this.a.W.get()) {
            return;
        }
        zg0.e.a(this.a, "recognition done with timeout", new Object[0]);
        if (this.a.R.l() == RecognizerBundle.c.RECOGNITION) {
            RecognizerRunnerView.m0(this.a, bVar);
        } else {
            RecognizerRunnerView.n0(this.a, true);
            this.a.u0();
        }
    }
}
