package com.disney.wdpro.mmdp.common.lottie.cache_warmer;

import dl0.e;
import dl0.j;
import java.util.Set;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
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
