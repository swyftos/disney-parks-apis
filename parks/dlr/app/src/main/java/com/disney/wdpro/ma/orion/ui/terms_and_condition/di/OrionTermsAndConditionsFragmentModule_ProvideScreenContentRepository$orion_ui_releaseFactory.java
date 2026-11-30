package com.disney.wdpro.ma.orion.ui.terms_and_condition.di;

import com.disney.wdpro.ma.orion.cms.dynamicdata.oneclick.payment.order_confirmed.v2.OrionPaymentOrderConfirmedV2ScreenContent;
import com.disney.wdpro.ma.orion.cms.dynamicdata.oneclick.payment.order_confirmed.v2.PaymentConfirmedV2ScreenContentRepository;
import com.disney.wdpro.ma.support.couchbase.MAScreenContentSuspendRepository;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionTermsAndConditionsFragmentModule_ProvideScreenContentRepository$orion_ui_releaseFactory implements e<MAScreenContentSuspendRepository<OrionPaymentOrderConfirmedV2ScreenContent>> {
    private final OrionTermsAndConditionsFragmentModule module;
    private final j<PaymentConfirmedV2ScreenContentRepository> screenContentRepositoryProvider;

    private OrionTermsAndConditionsFragmentModule_ProvideScreenContentRepository$orion_ui_releaseFactory(OrionTermsAndConditionsFragmentModule orionTermsAndConditionsFragmentModule, j<PaymentConfirmedV2ScreenContentRepository> jVar) {
        this.module = orionTermsAndConditionsFragmentModule;
        this.screenContentRepositoryProvider = jVar;
    }

    public static OrionTermsAndConditionsFragmentModule_ProvideScreenContentRepository$orion_ui_releaseFactory create(OrionTermsAndConditionsFragmentModule orionTermsAndConditionsFragmentModule, j<PaymentConfirmedV2ScreenContentRepository> jVar) {
        return new OrionTermsAndConditionsFragmentModule_ProvideScreenContentRepository$orion_ui_releaseFactory(orionTermsAndConditionsFragmentModule, jVar);
    }

    public static MAScreenContentSuspendRepository<OrionPaymentOrderConfirmedV2ScreenContent> provideScreenContentRepository$orion_ui_release(OrionTermsAndConditionsFragmentModule orionTermsAndConditionsFragmentModule, PaymentConfirmedV2ScreenContentRepository paymentConfirmedV2ScreenContentRepository) {
        return (MAScreenContentSuspendRepository) i.e(orionTermsAndConditionsFragmentModule.provideScreenContentRepository$orion_ui_release(paymentConfirmedV2ScreenContentRepository));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MAScreenContentSuspendRepository<OrionPaymentOrderConfirmedV2ScreenContent> m965get() {
        return provideScreenContentRepository$orion_ui_release(this.module, (PaymentConfirmedV2ScreenContentRepository) this.screenContentRepositoryProvider.get());
    }
}
