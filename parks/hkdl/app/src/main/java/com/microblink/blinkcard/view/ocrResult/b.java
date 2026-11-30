package com.microblink.blinkcard.view.ocrResult;

import android.view.animation.Animation;
import android.widget.ImageView;

/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
class b implements Animation.AnimationListener {
    final /* synthetic */ ImageView a;

    b(ImageView imageView) {
        this.a = imageView;
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationEnd(Animation animation) {
        this.a.setVisibility(4);
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationRepeat(Animation animation) {
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationStart(Animation animation) {
        this.a.setVisibility(0);
    }
}
