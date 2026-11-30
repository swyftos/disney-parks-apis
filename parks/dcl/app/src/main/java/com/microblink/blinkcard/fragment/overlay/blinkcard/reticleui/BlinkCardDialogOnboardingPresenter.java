package com.microblink.blinkcard.fragment.overlay.blinkcard.reticleui;

import com.microblink.blinkcard.fragment.overlay.BaseOverlayController;
import com.microblink.blinkcard.fragment.overlay.components.onboarding.OnboardingPresenter;
import com.microblink.blinkcard.fragment.overlay.components.onboarding.OnboardingView;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: line */
/* JADX INFO: loaded from: classes6.dex */
public class BlinkCardDialogOnboardingPresenter implements OnboardingPresenter {
    private final OnboardingView IlIllIlIIl;
    private final long IllIIIllII;
    public final AtomicBoolean introductionDialogShown = new AtomicBoolean(false);
    private final BaseOverlayController llIIlIlIIl;

    public BlinkCardDialogOnboardingPresenter(BaseOverlayController baseOverlayController, OnboardingView onboardingView, long j) {
        this.llIIlIlIIl = baseOverlayController;
        this.IlIllIlIIl = onboardingView;
        this.IllIIIllII = j;
        onboardingView.attachPresenter(this);
    }

    @Override // com.microblink.blinkcard.fragment.overlay.components.onboarding.OnboardingPresenter
    public void onFirstSideScanStarted() {
        if (this.introductionDialogShown.getAndSet(true)) {
            return;
        }
        this.IlIllIlIIl.showIntroductionDialog(this.llIIlIlIIl.getContext());
    }

    @Override // com.microblink.blinkcard.fragment.overlay.components.onboarding.OnboardingPresenter
    public void overlayWindowClosed() {
        this.llIIlIlIIl.resumeScanning();
        this.IlIllIlIIl.showOnboardingTooltipDelayed(this.IllIIIllII, false);
    }

    @Override // com.microblink.blinkcard.fragment.overlay.components.onboarding.OnboardingPresenter
    public void overlayWindowDisplayed() {
        this.llIIlIlIIl.pauseScanning();
        this.IlIllIlIIl.cancelDelayedTooltip();
    }

    @Override // com.microblink.blinkcard.fragment.overlay.components.onboarding.OnboardingPresenter
    public void overlayWindowRefused() {
        this.llIIlIlIIl.resumeScanning();
        this.IlIllIlIIl.showOnboardingTooltipDelayed(this.IllIIIllII, false);
    }
}
