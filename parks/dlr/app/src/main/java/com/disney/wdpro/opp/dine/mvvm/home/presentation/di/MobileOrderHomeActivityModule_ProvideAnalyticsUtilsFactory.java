package com.disney.wdpro.opp.dine.mvvm.home.presentation.di;

import com.disney.wdpro.opp.dine.mvvm.home.reporting.utils.MobileOrderHomeAnalyticsUtils;
import com.disney.wdpro.opp.dine.mvvm.home.reporting.utils.MobileOrderHomeAnalyticsUtilsImpl;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
public final class MobileOrderHomeActivityModule_ProvideAnalyticsUtilsFactory implements e<MobileOrderHomeAnalyticsUtils> {
    private final j<MobileOrderHomeAnalyticsUtilsImpl> implProvider;
    private final MobileOrderHomeActivityModule module;

    private MobileOrderHomeActivityModule_ProvideAnalyticsUtilsFactory(MobileOrderHomeActivityModule mobileOrderHomeActivityModule, j<MobileOrderHomeAnalyticsUtilsImpl> jVar) {
        this.module = mobileOrderHomeActivityModule;
        this.implProvider = jVar;
    }

    public static MobileOrderHomeActivityModule_ProvideAnalyticsUtilsFactory create(MobileOrderHomeActivityModule mobileOrderHomeActivityModule, j<MobileOrderHomeAnalyticsUtilsImpl> jVar) {
        return new MobileOrderHomeActivityModule_ProvideAnalyticsUtilsFactory(mobileOrderHomeActivityModule, jVar);
    }

    public static MobileOrderHomeAnalyticsUtils provideAnalyticsUtils(MobileOrderHomeActivityModule mobileOrderHomeActivityModule, MobileOrderHomeAnalyticsUtilsImpl mobileOrderHomeAnalyticsUtilsImpl) {
        return (MobileOrderHomeAnalyticsUtils) i.e(mobileOrderHomeActivityModule.provideAnalyticsUtils(mobileOrderHomeAnalyticsUtilsImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MobileOrderHomeAnalyticsUtils m163get() {
        return provideAnalyticsUtils(this.module, (MobileOrderHomeAnalyticsUtilsImpl) this.implProvider.get());
    }
}
