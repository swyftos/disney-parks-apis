package com.microblink.blinkcard.fragment.overlay.reticle;

import android.animation.Animator;
import android.graphics.drawable.Drawable;

/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
class d extends bg0.a {
    final /* synthetic */ Drawable a;
    final /* synthetic */ ReticleView b;

    d(ReticleView reticleView, Drawable drawable) {
        this.b = reticleView;
        this.a = drawable;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        this.b.setImageDrawable(this.a);
        this.b.animate().alpha(1.0f).setDuration(0L).setListener(null).start();
    }
}
