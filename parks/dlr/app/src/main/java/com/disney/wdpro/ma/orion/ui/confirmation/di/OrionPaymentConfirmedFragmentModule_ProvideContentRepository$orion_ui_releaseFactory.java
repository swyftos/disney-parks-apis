package com.disney.wdpro.ma.orion.ui.confirmation.di;

import com.disney.wdpro.ma.orion.cms.dynamicdata.OrionScreenContentRepository;
import com.disney.wdpro.ma.orion.cms.dynamicdata.oneclick.payment.order_confirmed.OrionPaymentOrderConfirmedScreenContent;
import com.disney.wdpro.ma.orion.cms.dynamicdata.oneclick.payment.order_confirmed.OrionPaymentOrderConfirmedScreenContentRepository;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionPaymentConfirmedFragmentModule_ProvideContentRepository$orion_ui_releaseFactory implements e<OrionScreenContentRepository<OrionPaymentOrderConfirmedScreenContent>> {
    private final OrionPaymentConfirmedFragmentModule module;
    private final j<OrionPaymentOrderConfirmedScreenContentRepository> repositoryProvider;

    private OrionPaymentConfirmedFragmentModule_ProvideContentRepository$orion_ui_releaseFactory(OrionPaymentConfirmedFragmentModule orionPaymentConfirmedFragmentModule, j<OrionPaymentOrderConfirmedScreenContentRepository> jVar) {
        this.module = orionPaymentConfirmedFragmentModule;
        this.repositoryProvider = jVar;
    }

    public static OrionPaymentConfirmedFragmentModule_ProvideContentRepository$orion_ui_releaseFactory create(OrionPaymentConfirmedFragmentModule orionPaymentConfirmedFragmentModule, j<OrionPaymentOrderConfirmedScreenContentRepository> jVar) {
        return new OrionPaymentConfirmedFragmentModule_ProvideContentRepository$orion_ui_releaseFactory(orionPaymentConfirmedFragmentModule, jVar);
    }

    public static OrionScreenContentRepository<OrionPaymentOrderConfirmedScreenContent> provideContentRepository$orion_ui_release(OrionPaymentConfirmedFragmentModule orionPaymentConfirmedFragmentModule, OrionPaymentOrderConfirmedScreenContentRepository orionPaymentOrderConfirmedScreenContentRepository) {
        return (OrionScreenContentRepository) i.e(orionPaymentConfirmedFragmentModule.provideContentRepository$orion_ui_release(orionPaymentOrderConfirmedScreenContentRepository));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionScreenContentRepository<OrionPaymentOrderConfirmedScreenContent> m78get() {
        return provideContentRepository$orion_ui_release(this.module, (OrionPaymentOrderConfirmedScreenContentRepository) this.repositoryProvider.get());
    }
}
