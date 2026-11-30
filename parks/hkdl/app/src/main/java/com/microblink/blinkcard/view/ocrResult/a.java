package com.microblink.blinkcard.view.ocrResult;

import android.view.animation.Animation;

/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
class a implements Animation.AnimationListener {
    final /* synthetic */ OcrResultDotsView a;

    a(OcrResultDotsView ocrResultDotsView) {
        this.a = ocrResultDotsView;
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationEnd(Animation animation) {
        this.a.k = false;
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationRepeat(Animation animation) {
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationStart(Animation animation) {
    }
}
