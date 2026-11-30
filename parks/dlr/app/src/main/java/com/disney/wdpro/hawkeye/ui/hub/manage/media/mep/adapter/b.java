package com.disney.wdpro.hawkeye.ui.hub.manage.media.mep.adapter;

import com.disney.wdpro.hawkeye.ui.hub.manage.media.simple.r;
import com.disney.wdpro.ma.support.assets.view.factory.MAAssetTypeRendererFactory;
import com.disney.wdpro.ma.support.images.MADrawable;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class b implements e<a> {
    private final j<r> mepCallbackProvider;
    private final j<MADrawable> placeholderDrawableProvider;
    private final j<MAAssetTypeRendererFactory> renderersFactoryProvider;

    private b(j<MAAssetTypeRendererFactory> jVar, j<MADrawable> jVar2, j<r> jVar3) {
        this.renderersFactoryProvider = jVar;
        this.placeholderDrawableProvider = jVar2;
        this.mepCallbackProvider = jVar3;
    }

    public static b a(j<MAAssetTypeRendererFactory> jVar, j<MADrawable> jVar2, j<r> jVar3) {
        return new b(jVar, jVar2, jVar3);
    }

    public static a c(MAAssetTypeRendererFactory mAAssetTypeRendererFactory, MADrawable mADrawable, r rVar) {
        return new a(mAAssetTypeRendererFactory, mADrawable, rVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public a get() {
        return c((MAAssetTypeRendererFactory) this.renderersFactoryProvider.get(), (MADrawable) this.placeholderDrawableProvider.get(), (r) this.mepCallbackProvider.get());
    }
}
