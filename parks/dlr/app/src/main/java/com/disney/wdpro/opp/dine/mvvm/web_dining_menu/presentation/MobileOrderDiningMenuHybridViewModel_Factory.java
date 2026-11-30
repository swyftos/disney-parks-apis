package com.disney.wdpro.opp.dine.mvvm.web_dining_menu.presentation;

import com.disney.wdpro.opp.dine.common.data.copy.MobileOrderCopyProvider;
import com.disney.wdpro.opp.dine.data.services.util.UrlBuilder;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
public final class MobileOrderDiningMenuHybridViewModel_Factory implements e<MobileOrderDiningMenuHybridViewModel> {
    private final j<MobileOrderCopyProvider> copyProvider;
    private final j<UrlBuilder> urlBuilderProvider;

    private MobileOrderDiningMenuHybridViewModel_Factory(j<UrlBuilder> jVar, j<MobileOrderCopyProvider> jVar2) {
        this.urlBuilderProvider = jVar;
        this.copyProvider = jVar2;
    }

    public static MobileOrderDiningMenuHybridViewModel_Factory create(j<UrlBuilder> jVar, j<MobileOrderCopyProvider> jVar2) {
        return new MobileOrderDiningMenuHybridViewModel_Factory(jVar, jVar2);
    }

    public static MobileOrderDiningMenuHybridViewModel newInstance(UrlBuilder urlBuilder, MobileOrderCopyProvider mobileOrderCopyProvider) {
        return new MobileOrderDiningMenuHybridViewModel(urlBuilder, mobileOrderCopyProvider);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MobileOrderDiningMenuHybridViewModel m357get() {
        return newInstance((UrlBuilder) this.urlBuilderProvider.get(), (MobileOrderCopyProvider) this.copyProvider.get());
    }
}
