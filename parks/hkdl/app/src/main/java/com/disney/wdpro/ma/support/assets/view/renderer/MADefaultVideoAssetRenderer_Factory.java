package com.disney.wdpro.ma.support.assets.view.renderer;

import com.disney.wdpro.ma.support.core.graphics.MACrossFadeAnimator;
import dl0.e;
import dl0.j;
import qm.n;

/* JADX INFO: loaded from: hkdl-dex\classes18.dex */
public final class MADefaultVideoAssetRenderer_Factory implements e<MADefaultVideoAssetRenderer> {
    private final j<n> crashHelperProvider;
    private final j<MACrossFadeAnimator> crossFadeAnimatorProvider;

    private MADefaultVideoAssetRenderer_Factory(j<n> jVar, j<MACrossFadeAnimator> jVar2) {
        this.crashHelperProvider = jVar;
        this.crossFadeAnimatorProvider = jVar2;
    }

    public static MADefaultVideoAssetRenderer_Factory create(j<n> jVar, j<MACrossFadeAnimator> jVar2) {
        return new MADefaultVideoAssetRenderer_Factory(jVar, jVar2);
    }

    public static MADefaultVideoAssetRenderer newInstance(n nVar, MACrossFadeAnimator mACrossFadeAnimator) {
        return new MADefaultVideoAssetRenderer(nVar, mACrossFadeAnimator);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MADefaultVideoAssetRenderer m92get() {
        return newInstance((n) this.crashHelperProvider.get(), (MACrossFadeAnimator) this.crossFadeAnimatorProvider.get());
    }
}
