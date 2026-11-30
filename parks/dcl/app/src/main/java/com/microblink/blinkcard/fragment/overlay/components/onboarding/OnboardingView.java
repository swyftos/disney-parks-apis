package com.microblink.blinkcard.fragment.overlay.components.onboarding;

import android.content.Context;

/* JADX INFO: compiled from: line */
/* JADX INFO: loaded from: classes6.dex */
public interface OnboardingView {
    void attachPresenter(OnboardingPresenter onboardingPresenter);

    void cancelDelayedTooltip();

    void showIntroductionDialog(Context context);

    void showOnboarding();

    void showOnboardingTooltipDelayed(long j, boolean z);
}
