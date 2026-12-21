package com.microblink.blinkcard.fragment.overlay.blinkcard.reticleui;

import android.app.Activity;
import android.graphics.drawable.Drawable;
import com.microblink.blinkcard.fragment.overlay.OverlayResources;
import com.microblink.blinkcard.library.R;

/* JADX INFO: compiled from: line */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
class BlinkCardReticleOverlayResources extends OverlayResources {
    final Drawable IIIIIIIIII;
    final Drawable IIlIIIllIl;
    final Drawable IlIIIIIlll;
    final int IlIIlIIIII;
    final int IlIIlllIIl;
    final int IlIlIlIIlI;
    final Drawable IlIllIlllI;
    final int IlIlllllII;
    final Drawable IllIIIIllI;
    final Drawable IllIIIllII;
    final Drawable IllIIlIIII;
    final int IlllIIIllI;
    final int lIIIIIlIlI;
    final Drawable lIIIIIllll;
    final Drawable lIlIIIIlIl;
    final int lIllIIlIIl;
    final int lIlllIlIlI;
    final Drawable llIIIlllll;
    final int llIIlIIIll;
    final Drawable llIIlIIlll;
    final int llIllIIlll;
    final Drawable lllIIIlIlI;
    final int lllIIlIIlI;
    final int lllIlIlIIl;
    final int lllllIlIll;

    BlinkCardReticleOverlayResources(Activity activity, int i) {
        super(activity, i, R.style.MB_blinkcard_reticle_overlay_style);
        this.IllIIIllII = IlIllIlIIl(R.styleable.BlinkCardReticleOverlay_mb_reticleDefaultDrawable);
        this.llIIIlllll = IlIllIlIIl(R.styleable.BlinkCardReticleOverlay_mb_reticleSuccessDrawable);
        this.IllIIIIllI = IlIllIlIIl(R.styleable.BlinkCardReticleOverlay_mb_reticleErrorDrawable);
        this.lIlIIIIlIl = IlIllIlIIl(R.styleable.BlinkCardReticleOverlay_mb_torchOnDrawable);
        this.llIIlIIlll = IlIllIlIIl(R.styleable.BlinkCardReticleOverlay_mb_torchOffDrawable);
        this.IIlIIIllIl = IlIllIlIIl(R.styleable.BlinkCardReticleOverlay_mb_exitScanDrawable);
        this.lIIIIIllll = IlIllIlIIl(R.styleable.BlinkCardReticleOverlay_mb_cardFrontDrawable);
        this.lllIIIlIlI = IlIllIlIIl(R.styleable.BlinkCardReticleOverlay_mb_cardBackDrawable);
        this.IlIllIlllI = IlIllIlIIl(R.styleable.BlinkCardReticleOverlay_mb_instructionsBackgroundDrawable);
        this.lllIlIlIIl = IllIIIllII(R.styleable.BlinkCardReticleOverlay_mb_instructionsTextAppearance);
        this.IlIIlllIIl = llIIlIlIIl(R.styleable.BlinkCardReticleOverlay_mb_reticleColor);
        llIIlIlIIl(R.styleable.BlinkCardReticleOverlay_mb_successFlashColor);
        this.llIllIIlll = llIIlIlIIl(R.styleable.BlinkCardReticleOverlay_mb_onboardingPageIndicatorColor);
        this.IllIIlIIII = IlIllIlIIl(R.styleable.BlinkCardReticleOverlay_mb_flashlightWarningBackgroundDrawable);
        this.lIIIIIlIlI = IllIIIllII(R.styleable.BlinkCardReticleOverlay_mb_flashlightWarningTextAppearance);
        this.IlIIIIIlll = IlIllIlIIl(R.styleable.BlinkCardReticleOverlay_mb_helpButtonDrawable);
        this.IlIlllllII = IllIIIllII(R.styleable.BlinkCardReticleOverlay_mb_helpTooltipTextAppearance);
        this.llIIlIIIll = llIIlIlIIl(R.styleable.BlinkCardReticleOverlay_mb_helpTooltipColor);
        IlIllIlIIl(R.styleable.BlinkCardReticleOverlay_mb_helpTooltipBackground);
        this.lllllIlIll = IllIIIllII(R.styleable.BlinkCardReticleOverlay_mb_onboardingTitleTextAppearance);
        this.lIlllIlIlI = IllIIIllII(R.styleable.BlinkCardReticleOverlay_mb_onboardingMessageTextAppearance);
        this.lIllIIlIIl = IllIIIllII(R.styleable.BlinkCardReticleOverlay_mb_onboardingButtonTextAppearance);
        this.lllIIlIIlI = IllIIIllII(R.styleable.BlinkCardReticleOverlay_mb_introductionTitleTextAppearance);
        this.IlIIlIIIII = IllIIIllII(R.styleable.BlinkCardReticleOverlay_mb_introductionMessageTextAppearance);
        llIIlIlIIl(R.styleable.BlinkCardReticleOverlay_mb_introductionImageColor);
        this.IlllIIIllI = llIIlIlIIl(R.styleable.BlinkCardReticleOverlay_mb_onboardingBackgroundColor);
        this.IlIlIlIIlI = llIIlIlIIl(R.styleable.BlinkCardReticleOverlay_mb_introductionBackgroundColor);
        this.IIIIIIIIII = IlIllIlIIl(R.styleable.BlinkCardReticleOverlay_mb_introductionImage);
        llIIlIlIIl();
    }

    @Override // com.microblink.blinkcard.fragment.overlay.OverlayResources
    protected final int[] IlIllIlIIl() {
        return R.styleable.BlinkCardReticleOverlay;
    }
}
