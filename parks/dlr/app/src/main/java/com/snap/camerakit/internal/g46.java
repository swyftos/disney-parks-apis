package com.snap.camerakit.internal;

import android.animation.Animator;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class g46 implements Animator.AnimatorListener {
    public final hc a;
    public final hc b;
    public final hc c;
    public final hc d;

    public g46(w34 w34Var, yf4 yf4Var, int i) {
        k05 k05Var = k05.b;
        hc hcVar = (i & 2) != 0 ? ja5.b : w34Var;
        kk5 kk5Var = kk5.b;
        hc hcVar2 = (i & 8) != 0 ? hu5.b : yf4Var;
        vc0.j(hcVar, "onAnimationEnd");
        vc0.j(hcVar2, "onAnimationStart");
        this.a = k05Var;
        this.b = hcVar;
        this.c = kk5Var;
        this.d = hcVar2;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        vc0.j(animator, "animator");
        this.c.a();
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        vc0.j(animator, "animator");
        this.b.a();
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(Animator animator) {
        vc0.j(animator, "animator");
        this.a.a();
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        vc0.j(animator, "animator");
        this.d.a();
    }
}
