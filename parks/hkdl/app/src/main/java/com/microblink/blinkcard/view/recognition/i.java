package com.microblink.blinkcard.view.recognition;

import com.microblink.blinkcard.image.highres.HighResImageWrapper;
import com.microblink.blinkcard.view.BaseCameraView;
import xg0.h6;
import xg0.l5;
import xg0.p4;
import xg0.t3;
import xg0.y3;

/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
public final class i extends BaseCameraView.a {
    public long b;
    public final /* synthetic */ RecognizerRunnerView c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(RecognizerRunnerView recognizerRunnerView) {
        super(recognizerRunnerView);
        this.c = recognizerRunnerView;
        this.b = -1L;
    }

    @Override // xg0.k2
    public final boolean d() {
        RecognizerRunnerView recognizerRunnerView = this.c;
        zg0.e.k(recognizerRunnerView, "Recognition paused: {}, Analyzing frame: {}, Camera view state: {}", Boolean.valueOf(recognizerRunnerView.V.get()), Boolean.valueOf(this.c.e0.get()), ((BaseCameraView) this.c).d);
        return (this.c.V.get() || this.c.e0.get() || ((BaseCameraView) this.c).d != BaseCameraView.d.RESUMED) ? false : true;
    }

    @Override // xg0.k2
    public final void f(h6 h6Var) {
        if (this.c.g0 != null) {
            this.c.g0.a(HighResImageWrapper.a.a(h6Var, this.c.getOrientationForRecognition()));
        }
    }

    /* JADX WARN: Code duplicated, block: B:68:0x021f  */
    @Override // xg0.k2
    public final void g(h6 h6Var) {
        h6 h6Var2;
        if (this.b == -1) {
            this.b = System.currentTimeMillis();
        }
        if (h6Var instanceof t3) {
            t3 t3Var = (t3) h6Var;
            y3 y3Var = new y3(t3Var);
            RecognizerRunnerView recognizerRunnerView = this.c;
            y3Var.g(RecognizerRunnerView.h0(recognizerRunnerView, recognizerRunnerView.getVisiblePart()));
            y3Var.b.f = this.c.getOrientationForRecognition();
            if (y3Var.b.h(this.c.M.a) && this.c.m() && !RecognizerRunnerView.q0(this.c) && this.c.O != null && ((l5) this.c.O.llIIlIlIIl.get()) == l5.READY) {
                this.c.O.llIIlIlIIl(y3Var, this.c.R, this.c.P, this.c.h0, this.c.h0, false);
                return;
            } else {
                y3Var.b.b();
                t3Var.b();
                return;
            }
        }
        if (p4.c == 1) {
            if (!this.c.m() || RecognizerRunnerView.q0(this.c) || this.c.O == null || ((l5) this.c.O.llIIlIlIIl.get()) != l5.READY) {
                h6Var.b();
                return;
            }
            RecognizerRunnerView recognizerRunnerView2 = this.c;
            h6Var.g(RecognizerRunnerView.h0(recognizerRunnerView2, recognizerRunnerView2.getVisiblePart()));
            h6Var.f(this.c.getOrientationForRecognition());
            if (!h6Var.h(this.c.M.a)) {
                h6Var.b();
                return;
            } else {
                zg0.e.k(this.c, "Sending frame id {} to recognition", Long.valueOf(h6Var.d()));
                this.c.O.llIIlIlIIl(h6Var, this.c.R, this.c.P, this.c.h0, this.c.h0, false);
                return;
            }
        }
        if (!this.c.e0.compareAndSet(false, true)) {
            zg0.e.g(this, "Frame analysis already in progress. Will skip it", new Object[0]);
            h6Var.b();
            return;
        }
        RecognizerRunnerView recognizerRunnerView3 = this.c;
        h6Var.g(RecognizerRunnerView.h0(recognizerRunnerView3, recognizerRunnerView3.getVisiblePart()));
        h6Var.f(this.c.getOrientationForRecognition());
        if (!h6Var.h(this.c.M.a)) {
            h6Var.b();
            this.c.e0.set(false);
            return;
        }
        zg0.e.k(this.c, "Calculating quality of frame id {}", Long.valueOf(h6Var.d()));
        double dE = h6Var.e();
        zg0.e.k(this.c, "Finished quality calculation of frame id {}, quality is {}", Long.valueOf(h6Var.d()), Double.valueOf(dE));
        if (dE < 0.0d) {
            h6Var = (h6) this.c.d0.getAndSet(h6Var);
        } else {
            if (dE > 15.0d) {
                this.b = System.currentTimeMillis();
            } else if (System.currentTimeMillis() - this.b > 1500) {
                zg0.e.l(this.c, "No good quality frame for more than 1.5 sec. Requesting autofocus", new Object[0]);
                this.c.k();
                this.b = System.currentTimeMillis();
            }
            h6 h6Var3 = (h6) this.c.d0.get();
            if (h6Var3 == null) {
                if (androidx.camera.view.i.a(this.c.d0, (Object) null, h6Var)) {
                    h6Var = null;
                }
            } else if (dE >= h6Var3.e()) {
                if (androidx.camera.view.i.a(this.c.d0, h6Var3, h6Var)) {
                    h6Var = h6Var3;
                } else if (androidx.camera.view.i.a(this.c.d0, (Object) null, h6Var)) {
                    h6Var = null;
                }
            }
        }
        if (h6Var != null) {
            h6Var.b();
        }
        if (this.c.O != null) {
            RecognizerRunnerView recognizerRunnerView4 = this.c;
            zg0.e.k(recognizerRunnerView4, "RecognizerRunner state is {}", (l5) recognizerRunnerView4.O.llIIlIlIIl.get());
        } else {
            zg0.e.k(this.c, "RecognizerRunner is null", new Object[0]);
        }
        if (RecognizerRunnerView.q0(this.c)) {
            zg0.e.a(this.c, "Recognition is paused. Invalidating best frame", new Object[0]);
            h6 h6Var4 = (h6) this.c.d0.getAndSet(null);
            if (h6Var4 != null) {
                h6Var4.b();
            }
        } else if (this.c.m() && this.c.O != null && ((l5) this.c.O.llIIlIlIIl.get()) == l5.READY && (h6Var2 = (h6) this.c.d0.getAndSet(null)) != null) {
            zg0.e.k(this.c, "Sending frame id {} to recognition", Long.valueOf(h6Var2.d()));
            this.c.O.llIIlIlIIl(h6Var2, this.c.R, this.c.P, this.c.h0, this.c.h0, false);
        }
        this.c.e0.set(false);
    }
}
