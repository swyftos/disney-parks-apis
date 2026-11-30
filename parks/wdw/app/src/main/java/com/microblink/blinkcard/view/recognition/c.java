package com.microblink.blinkcard.view.recognition;

import com.microblink.blinkcard.entities.recognizers.RecognizerBundle;
import lh0.j6;
import lh0.k0;
import lh0.p0;

/* JADX INFO: loaded from: classes3.dex */
public final class c implements k0, p0, j6 {
    public final /* synthetic */ RecognizerRunnerView a;

    public c(RecognizerRunnerView recognizerRunnerView) {
        this.a = recognizerRunnerView;
    }

    @Override // lh0.p0
    public final void a(Throwable th) {
        this.a.A(new f(this, th));
    }

    @Override // lh0.j6
    public final void b(String str) {
        this.a.m0.set(true);
        this.a.A(new k(this, str));
    }

    @Override // lh0.k0
    public final void c(hh0.b bVar) {
        if (this.a.m0.get()) {
            return;
        }
        com.microblink.blinkcard.util.b.k(this.a, "recognition done", new Object[0]);
        boolean z = bVar == hh0.b.PARTIAL;
        RecognizerRunnerView recognizerRunnerView = this.a;
        com.microblink.blinkcard.util.b.k(recognizerRunnerView, "Is camera active: {}, Should start timer: {}", Boolean.valueOf(recognizerRunnerView.m()), Boolean.valueOf(z));
        if (this.a.m() && z) {
            RecognizerRunnerView recognizerRunnerView2 = this.a;
            recognizerRunnerView2.setRecognitionTimeout(recognizerRunnerView2.S.j());
        } else {
            RecognizerRunnerView.g0(this.a);
        }
        if (this.a.R != null) {
            this.a.R.a(bVar);
        }
        if (this.a.S.k() != RecognizerBundle.c.RECOGNITION) {
            RecognizerRunnerView.p0(this.a, true);
            this.a.w0();
        } else if (bVar == hh0.b.SUCCESSFUL) {
            RecognizerRunnerView.n0(this.a, bVar);
        } else {
            this.a.w0();
        }
    }

    @Override // lh0.k0
    public final void d(hh0.b bVar) {
        if (this.a.m0.get()) {
            return;
        }
        com.microblink.blinkcard.util.b.a(this.a, "recognition done with timeout", new Object[0]);
        if (this.a.S.k() == RecognizerBundle.c.RECOGNITION) {
            RecognizerRunnerView.n0(this.a, bVar);
        } else {
            RecognizerRunnerView.p0(this.a, true);
            this.a.w0();
        }
    }
}
