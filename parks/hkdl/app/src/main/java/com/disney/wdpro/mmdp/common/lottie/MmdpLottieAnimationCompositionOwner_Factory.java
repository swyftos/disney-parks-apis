package com.disney.wdpro.mmdp.common.lottie;

import androidx.lifecycle.u;
import dl0.e;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public final class MmdpLottieAnimationCompositionOwner_Factory implements e<MmdpLottieAnimationCompositionOwner> {
    private final j<u> lifecycleProvider;

    private MmdpLottieAnimationCompositionOwner_Factory(j<u> jVar) {
        this.lifecycleProvider = jVar;
    }

    public static MmdpLottieAnimationCompositionOwner_Factory create(j<u> jVar) {
        return new MmdpLottieAnimationCompositionOwner_Factory(jVar);
    }

    public static MmdpLottieAnimationCompositionOwner newInstance(u uVar) {
        return new MmdpLottieAnimationCompositionOwner(uVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MmdpLottieAnimationCompositionOwner m57get() {
        return newInstance((u) this.lifecycleProvider.get());
    }
}
