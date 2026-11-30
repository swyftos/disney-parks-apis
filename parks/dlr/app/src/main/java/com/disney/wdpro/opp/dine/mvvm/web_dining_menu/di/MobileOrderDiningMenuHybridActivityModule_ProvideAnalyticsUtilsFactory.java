package com.disney.wdpro.opp.dine.mvvm.web_dining_menu.di;

import com.disney.wdpro.opp.dine.mvvm.home.reporting.utils.MobileOrderHomeAnalyticsUtils;
import com.disney.wdpro.opp.dine.mvvm.home.reporting.utils.MobileOrderHomeAnalyticsUtilsImpl;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
public final class MobileOrderDiningMenuHybridActivityModule_ProvideAnalyticsUtilsFactory implements e<MobileOrderHomeAnalyticsUtils> {
    private final j<MobileOrderHomeAnalyticsUtilsImpl> implProvider;
    private final MobileOrderDiningMenuHybridActivityModule module;

    private MobileOrderDiningMenuHybridActivityModule_ProvideAnalyticsUtilsFactory(MobileOrderDiningMenuHybridActivityModule mobileOrderDiningMenuHybridActivityModule, j<MobileOrderHomeAnalyticsUtilsImpl> jVar) {
        this.module = mobileOrderDiningMenuHybridActivityModule;
        this.implProvider = jVar;
    }

    public static MobileOrderDiningMenuHybridActivityModule_ProvideAnalyticsUtilsFactory create(MobileOrderDiningMenuHybridActivityModule mobileOrderDiningMenuHybridActivityModule, j<MobileOrderHomeAnalyticsUtilsImpl> jVar) {
        return new MobileOrderDiningMenuHybridActivityModule_ProvideAnalyticsUtilsFactory(mobileOrderDiningMenuHybridActivityModule, jVar);
    }

    public static MobileOrderHomeAnalyticsUtils provideAnalyticsUtils(MobileOrderDiningMenuHybridActivityModule mobileOrderDiningMenuHybridActivityModule, MobileOrderHomeAnalyticsUtilsImpl mobileOrderHomeAnalyticsUtilsImpl) {
        return (MobileOrderHomeAnalyticsUtils) i.e(mobileOrderDiningMenuHybridActivityModule.provideAnalyticsUtils(mobileOrderHomeAnalyticsUtilsImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MobileOrderHomeAnalyticsUtils m355get() {
        return provideAnalyticsUtils(this.module, (MobileOrderHomeAnalyticsUtilsImpl) this.implProvider.get());
    }
}
