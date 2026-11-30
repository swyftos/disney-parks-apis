package com.microblink.blinkcard.fragment.overlay.reticle;

import android.animation.Animator;
import android.graphics.drawable.Drawable;

/* JADX INFO: loaded from: classes3.dex */
class c extends pg0.a {
    final /* synthetic */ Drawable a;
    final /* synthetic */ ReticleView b;

    public class a extends pg0.a {
        a() {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            c.this.b.animate().alpha(0.0f).setDuration(100L).setListener(null).start();
        }
    }

    c(ReticleView reticleView, Drawable drawable) {
        this.b = reticleView;
        this.a = drawable;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        this.b.setImageDrawable(this.a);
        this.b.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(400L).setListener(new a()).start();
    }
}
