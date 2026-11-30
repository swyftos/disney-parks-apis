package com.microblink.blinkcard.fragment.overlay.blinkcard.reticleui;

import android.animation.Animator;
import android.animation.AnimatorInflater;
import android.animation.AnimatorSet;
import android.content.Context;
import android.widget.ImageView;

/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
class z implements y {
    private AnimatorSet b;

    public class a extends bg0.a {
        final /* synthetic */ ImageView a;
        final /* synthetic */ k b;
        final /* synthetic */ Context c;

        a(ImageView imageView, k kVar, Context context) {
            this.a = imageView;
            this.b = kVar;
            this.c = context;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            z.this.b.removeAllListeners();
            this.a.setImageDrawable(this.b.j);
            z.this.b = (AnimatorSet) AnimatorInflater.loadAnimator(this.c, ig0.b.b);
            z.this.b.setTarget(this.a);
            z.this.b.start();
        }
    }

    z() {
    }

    @Override // com.microblink.blinkcard.fragment.overlay.blinkcard.reticleui.y
    public void a(ImageView imageView, k kVar) {
        Context context = imageView.getContext();
        imageView.setVisibility(0);
        imageView.setImageDrawable(kVar.i);
        imageView.setRotationX(0.0f);
        imageView.setRotationY(0.0f);
        AnimatorSet animatorSet = (AnimatorSet) AnimatorInflater.loadAnimator(context, ig0.b.a);
        this.b = animatorSet;
        animatorSet.setTarget(imageView);
        this.b.start();
        this.b.addListener(new a(imageView, kVar, context));
    }

    @Override // com.microblink.blinkcard.fragment.overlay.blinkcard.reticleui.y
    public void cancel() {
        AnimatorSet animatorSet = this.b;
        if (animatorSet != null) {
            animatorSet.removeAllListeners();
            this.b.end();
            this.b.cancel();
        }
    }
}
