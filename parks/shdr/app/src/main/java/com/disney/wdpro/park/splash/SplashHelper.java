package com.disney.wdpro.park.splash;

import com.disney.wdpro.analytics.AnalyticsHelper;
import com.disney.wdpro.commons.utils.SharedPreferenceUtility;
import com.disney.wdpro.park.activities.FinderActivity;
import com.disney.wdpro.support.AppConfiguration;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public class SplashHelper {
    private static final String KEY_NORMAL_LAUNCH = "normalLaunch";
    private final SplashStrategy splashStrategy;

    private class FirstLaunch implements SplashStrategy {
        private FinderActivity activity;

        public FirstLaunch(FinderActivity finderActivity) {
            this.activity = finderActivity;
        }

        @Override // com.disney.wdpro.park.splash.SplashHelper.SplashStrategy
        public void execute() {
            onEnd(this.activity, true, false);
            SharedPreferenceUtility.putBoolean(this.activity, SplashHelper.KEY_NORMAL_LAUNCH, true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    class NormalLaunch implements SplashStrategy {
        private final SplashAnimMediator splashAnimMediator;

        public NormalLaunch(final FinderActivity finderActivity, SplashAnimationHelper splashAnimationHelper, AnalyticsHelper analyticsHelper) {
            this.splashAnimMediator = new SplashAnimMediator.Builder(finderActivity).withSplashAnimationHelper(splashAnimationHelper).withAnalyticsHelper(analyticsHelper).withSplashAnimMediatorListener(new SplashAnimMediator.SplashAnimMediatorListener() { // from class: com.disney.wdpro.park.splash.SplashHelper$NormalLaunch$$ExternalSyntheticLambda0
                @Override // com.disney.wdpro.park.splash.SplashAnimMediator.SplashAnimMediatorListener
                public final void onAnimationEnd(boolean z) {
                    this.f$0.onEnd(finderActivity, false, z);
                }
            }).build();
        }

        @Override // com.disney.wdpro.park.splash.SplashHelper.SplashStrategy
        public void execute() {
            this.splashAnimMediator.startSplashAnimation();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @FunctionalInterface
    interface SplashStrategy {
        void execute();

        /* JADX WARN: Multi-variable type inference failed */
        default void onEnd(FinderActivity finderActivity, boolean z, boolean z2) {
            if (finderActivity == 0 || finderActivity.isDestroyed()) {
                return;
            }
            finderActivity.onSplashFinished(z, z2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public SplashHelper(FinderActivity finderActivity, AppConfiguration appConfiguration, SplashAnimationHelper splashAnimationHelper, AnalyticsHelper analyticsHelper) {
        this.splashStrategy = SharedPreferenceUtility.getBoolean(finderActivity, KEY_NORMAL_LAUNCH, false) ? new NormalLaunch(finderActivity, splashAnimationHelper, analyticsHelper) : new FirstLaunch(finderActivity);
    }

    public void execute() {
        this.splashStrategy.execute();
    }
}
