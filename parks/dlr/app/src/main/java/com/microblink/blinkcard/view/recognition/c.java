package com.microblink.blinkcard.view.recognition;

import com.microblink.blinkcard.entities.recognizers.RecognizerBundle;
import dg0.j6;
import dg0.k0;
import dg0.p0;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
public final class c implements k0, p0, j6 {
    public final /* synthetic */ RecognizerRunnerView a;

    public c(RecognizerRunnerView recognizerRunnerView) {
        this.a = recognizerRunnerView;
    }

    @Override // dg0.p0
    public final void a(Throwable th) {
        this.a.B(new f(this, th));
    }

    @Override // dg0.k0
    public final void b(zf0.b bVar) {
        if (this.a.m0.get()) {
            return;
        }
        com.microblink.blinkcard.util.b.k(this.a, "recognition done", new Object[0]);
        boolean z = bVar == zf0.b.PARTIAL;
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
        } else if (bVar == zf0.b.SUCCESSFUL) {
            RecognizerRunnerView.o0(this.a, bVar);
        } else {
            this.a.w0();
        }
    }

    @Override // dg0.j6
    public final void c(String str) {
        this.a.m0.set(true);
        this.a.B(new k(this, str));
    }

    @Override // dg0.k0
    public final void d(zf0.b bVar) {
        if (this.a.m0.get()) {
            return;
        }
        com.microblink.blinkcard.util.b.a(this.a, "recognition done with timeout", new Object[0]);
        if (this.a.S.k() == RecognizerBundle.c.RECOGNITION) {
            RecognizerRunnerView.o0(this.a, bVar);
        } else {
            RecognizerRunnerView.p0(this.a, true);
            this.a.w0();
        }
    }
}
