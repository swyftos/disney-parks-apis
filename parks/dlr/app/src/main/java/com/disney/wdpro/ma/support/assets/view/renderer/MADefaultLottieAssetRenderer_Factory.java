package com.disney.wdpro.ma.support.assets.view.renderer;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.ma.support.core.graphics.MACrossFadeAnimator;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
public final class MADefaultLottieAssetRenderer_Factory implements e<MADefaultLottieAssetRenderer> {
    private final j<o> crashHelperProvider;
    private final j<MACrossFadeAnimator> crossFadeAnimatorProvider;

    private MADefaultLottieAssetRenderer_Factory(j<o> jVar, j<MACrossFadeAnimator> jVar2) {
        this.crashHelperProvider = jVar;
        this.crossFadeAnimatorProvider = jVar2;
    }

    public static MADefaultLottieAssetRenderer_Factory create(j<o> jVar, j<MACrossFadeAnimator> jVar2) {
        return new MADefaultLottieAssetRenderer_Factory(jVar, jVar2);
    }

    public static MADefaultLottieAssetRenderer newInstance(o oVar, MACrossFadeAnimator mACrossFadeAnimator) {
        return new MADefaultLottieAssetRenderer(oVar, mACrossFadeAnimator);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MADefaultLottieAssetRenderer m1get() {
        return newInstance((o) this.crashHelperProvider.get(), (MACrossFadeAnimator) this.crossFadeAnimatorProvider.get());
    }
}
