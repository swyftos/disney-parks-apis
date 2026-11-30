package com.microblink.blinkcard.fragment.overlay.blinkcard.reticleui;

import android.app.Activity;
import android.graphics.drawable.Drawable;

/* JADX INFO: loaded from: classes3.dex */
class k extends gg0.d {
    final Drawable A;
    final Drawable c;
    final Drawable d;
    final Drawable e;
    final Drawable f;
    final Drawable g;
    final Drawable h;
    final Drawable i;
    final Drawable j;
    final Drawable k;
    final int l;
    final Drawable m;
    final int n;
    final int o;
    final int p;
    final int q;
    final int r;
    final int s;
    final int t;
    final int u;
    final int v;
    final int w;
    final int x;
    final int y;
    final Drawable z;

    k(Activity activity, int i) {
        super(activity, i, wg0.j.MB_blinkcard_reticle_overlay_style);
        this.c = a(wg0.k.BlinkCardReticleOverlay_mb_reticleDefaultDrawable);
        this.d = a(wg0.k.BlinkCardReticleOverlay_mb_reticleSuccessDrawable);
        this.e = a(wg0.k.BlinkCardReticleOverlay_mb_reticleErrorDrawable);
        this.f = a(wg0.k.BlinkCardReticleOverlay_mb_torchOnDrawable);
        this.g = a(wg0.k.BlinkCardReticleOverlay_mb_torchOffDrawable);
        this.h = a(wg0.k.BlinkCardReticleOverlay_mb_exitScanDrawable);
        this.i = a(wg0.k.BlinkCardReticleOverlay_mb_cardFrontDrawable);
        this.j = a(wg0.k.BlinkCardReticleOverlay_mb_cardBackDrawable);
        this.k = a(wg0.k.BlinkCardReticleOverlay_mb_instructionsBackgroundDrawable);
        this.l = c(wg0.k.BlinkCardReticleOverlay_mb_instructionsTextAppearance);
        this.q = d(wg0.k.BlinkCardReticleOverlay_mb_reticleColor);
        d(wg0.k.BlinkCardReticleOverlay_mb_successFlashColor);
        this.r = d(wg0.k.BlinkCardReticleOverlay_mb_onboardingPageIndicatorColor);
        this.m = a(wg0.k.BlinkCardReticleOverlay_mb_flashlightWarningBackgroundDrawable);
        this.n = c(wg0.k.BlinkCardReticleOverlay_mb_flashlightWarningTextAppearance);
        this.z = a(wg0.k.BlinkCardReticleOverlay_mb_helpButtonDrawable);
        this.o = c(wg0.k.BlinkCardReticleOverlay_mb_helpTooltipTextAppearance);
        this.p = d(wg0.k.BlinkCardReticleOverlay_mb_helpTooltipColor);
        a(wg0.k.BlinkCardReticleOverlay_mb_helpTooltipBackground);
        this.s = c(wg0.k.BlinkCardReticleOverlay_mb_onboardingTitleTextAppearance);
        this.t = c(wg0.k.BlinkCardReticleOverlay_mb_onboardingMessageTextAppearance);
        this.u = c(wg0.k.BlinkCardReticleOverlay_mb_onboardingButtonTextAppearance);
        this.v = c(wg0.k.BlinkCardReticleOverlay_mb_introductionTitleTextAppearance);
        this.w = c(wg0.k.BlinkCardReticleOverlay_mb_introductionMessageTextAppearance);
        d(wg0.k.BlinkCardReticleOverlay_mb_introductionImageColor);
        this.x = d(wg0.k.BlinkCardReticleOverlay_mb_onboardingBackgroundColor);
        this.y = d(wg0.k.BlinkCardReticleOverlay_mb_introductionBackgroundColor);
        this.A = a(wg0.k.BlinkCardReticleOverlay_mb_introductionImage);
        e();
    }

    @Override // gg0.d
    protected final int[] b() {
        return wg0.k.BlinkCardReticleOverlay;
    }
}
