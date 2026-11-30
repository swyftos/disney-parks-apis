package com.microblink.blinkcard.secured;

import android.animation.Animator;
import com.microblink.blinkcard.view.viewfinder.quadview.QuadViewAnimationListener;

/* JADX INFO: compiled from: line */
/* JADX INFO: loaded from: classes6.dex */
public final class lIIllllllI implements Animator.AnimatorListener {
    public final /* synthetic */ IIlIIllIII llIIlIlIIl;

    public lIIllllllI(IIlIIllIII iIlIIllIII) {
        this.llIIlIlIIl = iIlIIllIII;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        QuadViewAnimationListener quadViewAnimationListener = this.llIIlIlIIl.lllIIlIIlI;
        if (quadViewAnimationListener != null) {
            quadViewAnimationListener.onAnimationEnd();
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        QuadViewAnimationListener quadViewAnimationListener = this.llIIlIlIIl.lllIIlIIlI;
        if (quadViewAnimationListener != null) {
            quadViewAnimationListener.onAnimationEnd();
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(Animator animator) {
        QuadViewAnimationListener quadViewAnimationListener = this.llIIlIlIIl.lllIIlIIlI;
        if (quadViewAnimationListener != null) {
            quadViewAnimationListener.onAnimationEnd();
            this.llIIlIlIIl.lllIIlIIlI.onAnimationStart();
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        QuadViewAnimationListener quadViewAnimationListener = this.llIIlIlIIl.lllIIlIIlI;
        if (quadViewAnimationListener != null) {
            quadViewAnimationListener.onAnimationStart();
        }
    }
}
