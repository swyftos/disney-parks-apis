package com.disney.wdpro.ma.orion.ui.confirmation.v2.di;

import com.disney.wdpro.ma.orion.cms.dynamicdata.oneclick.payment.order_confirmed.v2.OrionPaymentOrderConfirmedV2ScreenContent;
import com.disney.wdpro.ma.orion.cms.dynamicdata.oneclick.payment.order_confirmed.v2.PaymentConfirmedV2ScreenContentRepository;
import com.disney.wdpro.ma.support.couchbase.MAScreenContentSuspendRepository;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionGeniePlusV2PaymentConfirmedFragmentModule_ProvideScreenContentRepository$orion_ui_releaseFactory implements e<MAScreenContentSuspendRepository<OrionPaymentOrderConfirmedV2ScreenContent>> {
    private final OrionGeniePlusV2PaymentConfirmedFragmentModule module;
    private final j<PaymentConfirmedV2ScreenContentRepository> screenContentRepositoryProvider;

    private OrionGeniePlusV2PaymentConfirmedFragmentModule_ProvideScreenContentRepository$orion_ui_releaseFactory(OrionGeniePlusV2PaymentConfirmedFragmentModule orionGeniePlusV2PaymentConfirmedFragmentModule, j<PaymentConfirmedV2ScreenContentRepository> jVar) {
        this.module = orionGeniePlusV2PaymentConfirmedFragmentModule;
        this.screenContentRepositoryProvider = jVar;
    }

    public static OrionGeniePlusV2PaymentConfirmedFragmentModule_ProvideScreenContentRepository$orion_ui_releaseFactory create(OrionGeniePlusV2PaymentConfirmedFragmentModule orionGeniePlusV2PaymentConfirmedFragmentModule, j<PaymentConfirmedV2ScreenContentRepository> jVar) {
        return new OrionGeniePlusV2PaymentConfirmedFragmentModule_ProvideScreenContentRepository$orion_ui_releaseFactory(orionGeniePlusV2PaymentConfirmedFragmentModule, jVar);
    }

    public static MAScreenContentSuspendRepository<OrionPaymentOrderConfirmedV2ScreenContent> provideScreenContentRepository$orion_ui_release(OrionGeniePlusV2PaymentConfirmedFragmentModule orionGeniePlusV2PaymentConfirmedFragmentModule, PaymentConfirmedV2ScreenContentRepository paymentConfirmedV2ScreenContentRepository) {
        return (MAScreenContentSuspendRepository) i.e(orionGeniePlusV2PaymentConfirmedFragmentModule.provideScreenContentRepository$orion_ui_release(paymentConfirmedV2ScreenContentRepository));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MAScreenContentSuspendRepository<OrionPaymentOrderConfirmedV2ScreenContent> m102get() {
        return provideScreenContentRepository$orion_ui_release(this.module, (PaymentConfirmedV2ScreenContentRepository) this.screenContentRepositoryProvider.get());
    }
}
