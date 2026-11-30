package com.disney.wdpro.mmdp.landing.di;

import com.disney.wdpro.mmdp.common.lottie.cache_warmer.MmdpLottieAnimationCacheWarmer;
import com.disney.wdpro.mmdp.common.lottie.cache_warmer.task.MmdpEasterEggLottieAssetWarmerTask;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes20.dex */
public final class MmdpLandingFragmentModule_ProvideEasterEggLottieAssetWarmer$mmdp_lib_releaseFactory implements e<MmdpLottieAnimationCacheWarmer.LottieAssetWarmerTask> {
    private final j<MmdpEasterEggLottieAssetWarmerTask> easterEggLottieAssetWarmerTaskProvider;
    private final MmdpLandingFragmentModule module;

    private MmdpLandingFragmentModule_ProvideEasterEggLottieAssetWarmer$mmdp_lib_releaseFactory(MmdpLandingFragmentModule mmdpLandingFragmentModule, j<MmdpEasterEggLottieAssetWarmerTask> jVar) {
        this.module = mmdpLandingFragmentModule;
        this.easterEggLottieAssetWarmerTaskProvider = jVar;
    }

    public static MmdpLandingFragmentModule_ProvideEasterEggLottieAssetWarmer$mmdp_lib_releaseFactory create(MmdpLandingFragmentModule mmdpLandingFragmentModule, j<MmdpEasterEggLottieAssetWarmerTask> jVar) {
        return new MmdpLandingFragmentModule_ProvideEasterEggLottieAssetWarmer$mmdp_lib_releaseFactory(mmdpLandingFragmentModule, jVar);
    }

    public static MmdpLottieAnimationCacheWarmer.LottieAssetWarmerTask provideEasterEggLottieAssetWarmer$mmdp_lib_release(MmdpLandingFragmentModule mmdpLandingFragmentModule, MmdpEasterEggLottieAssetWarmerTask mmdpEasterEggLottieAssetWarmerTask) {
        return (MmdpLottieAnimationCacheWarmer.LottieAssetWarmerTask) i.e(mmdpLandingFragmentModule.provideEasterEggLottieAssetWarmer$mmdp_lib_release(mmdpEasterEggLottieAssetWarmerTask));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MmdpLottieAnimationCacheWarmer.LottieAssetWarmerTask m197get() {
        return provideEasterEggLottieAssetWarmer$mmdp_lib_release(this.module, (MmdpEasterEggLottieAssetWarmerTask) this.easterEggLottieAssetWarmerTaskProvider.get());
    }
}
