package com.microblink.blinkcard.view.recognition;

import a0.d1;
import com.microblink.blinkcard.image.highres.HighResImageWrapper;
import com.microblink.blinkcard.view.BaseCameraView;
import dg0.i6;
import dg0.m5;
import dg0.q4;
import dg0.u3;
import dg0.z3;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
public final class i extends BaseCameraView.a {
    public long b;
    public final /* synthetic */ RecognizerRunnerView c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(RecognizerRunnerView recognizerRunnerView) {
        super(recognizerRunnerView);
        this.c = recognizerRunnerView;
        this.b = -1L;
    }

    @Override // dg0.l2
    public final boolean d() {
        RecognizerRunnerView recognizerRunnerView = this.c;
        com.microblink.blinkcard.util.b.k(recognizerRunnerView, "Recognition paused: {}, Analyzing frame: {}, Camera view state: {}", Boolean.valueOf(recognizerRunnerView.h0.get()), Boolean.valueOf(this.c.r0.get()), ((BaseCameraView) this.c).d);
        return (this.c.h0.get() || this.c.r0.get() || ((BaseCameraView) this.c).d != BaseCameraView.d.RESUMED) ? false : true;
    }

    @Override // dg0.l2
    public final void e(i6 i6Var) {
        if (this.c.t0 != null) {
            this.c.t0.a(HighResImageWrapper.a.a(i6Var, this.c.getOrientationForRecognition()));
        }
    }

    /* JADX WARN: Code duplicated, block: B:68:0x021f  */
    @Override // dg0.l2
    public final void i(i6 i6Var) {
        i6 i6Var2;
        if (this.b == -1) {
            this.b = System.currentTimeMillis();
        }
        if (i6Var instanceof u3) {
            u3 u3Var = (u3) i6Var;
            z3 z3Var = new z3(u3Var);
            RecognizerRunnerView recognizerRunnerView = this.c;
            z3Var.f(RecognizerRunnerView.j0(recognizerRunnerView, recognizerRunnerView.getVisiblePart()));
            z3Var.b.f = this.c.getOrientationForRecognition();
            if (z3Var.b.h(this.c.M.a) && this.c.m() && !RecognizerRunnerView.s0(this.c) && this.c.O != null && ((m5) this.c.O.llIIlIlIIl.get()) == m5.READY) {
                this.c.O.llIIlIlIIl(z3Var, this.c.S, this.c.Q, this.c.u0, this.c.u0, false);
                return;
            } else {
                z3Var.b.b();
                u3Var.b();
                return;
            }
        }
        if (q4.c == 1) {
            if (!this.c.m() || RecognizerRunnerView.s0(this.c) || this.c.O == null || ((m5) this.c.O.llIIlIlIIl.get()) != m5.READY) {
                i6Var.b();
                return;
            }
            RecognizerRunnerView recognizerRunnerView2 = this.c;
            i6Var.f(RecognizerRunnerView.j0(recognizerRunnerView2, recognizerRunnerView2.getVisiblePart()));
            i6Var.g(this.c.getOrientationForRecognition());
            if (!i6Var.h(this.c.M.a)) {
                i6Var.b();
                return;
            } else {
                com.microblink.blinkcard.util.b.k(this.c, "Sending frame id {} to recognition", Long.valueOf(i6Var.d()));
                this.c.O.llIIlIlIIl(i6Var, this.c.S, this.c.Q, this.c.u0, this.c.u0, false);
                return;
            }
        }
        if (!this.c.r0.compareAndSet(false, true)) {
            com.microblink.blinkcard.util.b.g(this, "Frame analysis already in progress. Will skip it", new Object[0]);
            i6Var.b();
            return;
        }
        RecognizerRunnerView recognizerRunnerView3 = this.c;
        i6Var.f(RecognizerRunnerView.j0(recognizerRunnerView3, recognizerRunnerView3.getVisiblePart()));
        i6Var.g(this.c.getOrientationForRecognition());
        if (!i6Var.h(this.c.M.a)) {
            i6Var.b();
            this.c.r0.set(false);
            return;
        }
        com.microblink.blinkcard.util.b.k(this.c, "Calculating quality of frame id {}", Long.valueOf(i6Var.d()));
        double dE = i6Var.e();
        com.microblink.blinkcard.util.b.k(this.c, "Finished quality calculation of frame id {}, quality is {}", Long.valueOf(i6Var.d()), Double.valueOf(dE));
        if (dE < 0.0d) {
            i6Var = (i6) this.c.q0.getAndSet(i6Var);
        } else {
            if (dE > 15.0d) {
                this.b = System.currentTimeMillis();
            } else if (System.currentTimeMillis() - this.b > 1500) {
                com.microblink.blinkcard.util.b.l(this.c, "No good quality frame for more than 1.5 sec. Requesting autofocus", new Object[0]);
                this.c.k();
                this.b = System.currentTimeMillis();
            }
            i6 i6Var3 = (i6) this.c.q0.get();
            if (i6Var3 == null) {
                if (d1.a(this.c.q0, (Object) null, i6Var)) {
                    i6Var = null;
                }
            } else if (dE >= i6Var3.e()) {
                if (d1.a(this.c.q0, i6Var3, i6Var)) {
                    i6Var = i6Var3;
                } else if (d1.a(this.c.q0, (Object) null, i6Var)) {
                    i6Var = null;
                }
            }
        }
        if (i6Var != null) {
            i6Var.b();
        }
        if (this.c.O != null) {
            RecognizerRunnerView recognizerRunnerView4 = this.c;
            com.microblink.blinkcard.util.b.k(recognizerRunnerView4, "RecognizerRunner state is {}", (m5) recognizerRunnerView4.O.llIIlIlIIl.get());
        } else {
            com.microblink.blinkcard.util.b.k(this.c, "RecognizerRunner is null", new Object[0]);
        }
        if (RecognizerRunnerView.s0(this.c)) {
            com.microblink.blinkcard.util.b.a(this.c, "Recognition is paused. Invalidating best frame", new Object[0]);
            i6 i6Var4 = (i6) this.c.q0.getAndSet(null);
            if (i6Var4 != null) {
                i6Var4.b();
            }
        } else if (this.c.m() && this.c.O != null && ((m5) this.c.O.llIIlIlIIl.get()) == m5.READY && (i6Var2 = (i6) this.c.q0.getAndSet(null)) != null) {
            com.microblink.blinkcard.util.b.k(this.c, "Sending frame id {} to recognition", Long.valueOf(i6Var2.d()));
            this.c.O.llIIlIlIIl(i6Var2, this.c.S, this.c.Q, this.c.u0, this.c.u0, false);
        }
        this.c.r0.set(false);
    }
}
