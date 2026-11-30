package com.disney.wdpro.ma.support.assets.view.renderer;

import com.disney.wdpro.ma.support.core.graphics.MACrossFadeAnimator;
import dl0.e;
import dl0.j;
import qm.n;

/* JADX INFO: loaded from: hkdl-dex\classes18.dex */
public final class MADefaultLottieAssetRenderer_Factory implements e<MADefaultLottieAssetRenderer> {
    private final j<n> crashHelperProvider;
    private final j<MACrossFadeAnimator> crossFadeAnimatorProvider;

    private MADefaultLottieAssetRenderer_Factory(j<n> jVar, j<MACrossFadeAnimator> jVar2) {
        this.crashHelperProvider = jVar;
        this.crossFadeAnimatorProvider = jVar2;
    }

    public static MADefaultLottieAssetRenderer_Factory create(j<n> jVar, j<MACrossFadeAnimator> jVar2) {
        return new MADefaultLottieAssetRenderer_Factory(jVar, jVar2);
    }

    public static MADefaultLottieAssetRenderer newInstance(n nVar, MACrossFadeAnimator mACrossFadeAnimator) {
        return new MADefaultLottieAssetRenderer(nVar, mACrossFadeAnimator);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MADefaultLottieAssetRenderer m91get() {
        return newInstance((n) this.crashHelperProvider.get(), (MACrossFadeAnimator) this.crossFadeAnimatorProvider.get());
    }
}
