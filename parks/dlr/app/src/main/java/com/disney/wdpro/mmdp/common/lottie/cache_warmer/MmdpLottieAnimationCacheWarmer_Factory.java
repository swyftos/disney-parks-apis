package com.disney.wdpro.mmdp.common.lottie.cache_warmer;

import java.util.Set;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes20.dex */
public final class MmdpLottieAnimationCacheWarmer_Factory implements e<MmdpLottieAnimationCacheWarmer> {
    private final j<Set<MmdpLottieAnimationCacheWarmer.LottieAssetWarmerTask>> preCachingTasksProvider;

    private MmdpLottieAnimationCacheWarmer_Factory(j<Set<MmdpLottieAnimationCacheWarmer.LottieAssetWarmerTask>> jVar) {
        this.preCachingTasksProvider = jVar;
    }

    public static MmdpLottieAnimationCacheWarmer_Factory create(j<Set<MmdpLottieAnimationCacheWarmer.LottieAssetWarmerTask>> jVar) {
        return new MmdpLottieAnimationCacheWarmer_Factory(jVar);
    }

    public static MmdpLottieAnimationCacheWarmer newInstance(Set<MmdpLottieAnimationCacheWarmer.LottieAssetWarmerTask> set) {
        return new MmdpLottieAnimationCacheWarmer(set);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MmdpLottieAnimationCacheWarmer m58get() {
        return newInstance((Set) this.preCachingTasksProvider.get());
    }
}
