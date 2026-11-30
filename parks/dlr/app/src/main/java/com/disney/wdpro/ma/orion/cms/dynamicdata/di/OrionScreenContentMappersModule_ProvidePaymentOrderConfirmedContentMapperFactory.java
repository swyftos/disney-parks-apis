package com.disney.wdpro.ma.orion.cms.dynamicdata.di;

import com.disney.wdpro.ma.orion.cms.dynamicdata.PaymentConfirmed;
import com.disney.wdpro.ma.orion.cms.dynamicdata.oneclick.payment.order_confirmed.OrionPaymentOrderConfirmedContentMapper;
import com.disney.wdpro.ma.orion.cms.dynamicdata.oneclick.payment.order_confirmed.OrionPaymentOrderConfirmedScreenContent;
import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
public final class OrionScreenContentMappersModule_ProvidePaymentOrderConfirmedContentMapperFactory implements e<ModelMapper<PaymentConfirmed, OrionPaymentOrderConfirmedScreenContent>> {
    private final j<OrionPaymentOrderConfirmedContentMapper> mapperProvider;
    private final OrionScreenContentMappersModule module;

    private OrionScreenContentMappersModule_ProvidePaymentOrderConfirmedContentMapperFactory(OrionScreenContentMappersModule orionScreenContentMappersModule, j<OrionPaymentOrderConfirmedContentMapper> jVar) {
        this.module = orionScreenContentMappersModule;
        this.mapperProvider = jVar;
    }

    public static OrionScreenContentMappersModule_ProvidePaymentOrderConfirmedContentMapperFactory create(OrionScreenContentMappersModule orionScreenContentMappersModule, j<OrionPaymentOrderConfirmedContentMapper> jVar) {
        return new OrionScreenContentMappersModule_ProvidePaymentOrderConfirmedContentMapperFactory(orionScreenContentMappersModule, jVar);
    }

    public static ModelMapper<PaymentConfirmed, OrionPaymentOrderConfirmedScreenContent> providePaymentOrderConfirmedContentMapper(OrionScreenContentMappersModule orionScreenContentMappersModule, OrionPaymentOrderConfirmedContentMapper orionPaymentOrderConfirmedContentMapper) {
        return (ModelMapper) i.e(orionScreenContentMappersModule.providePaymentOrderConfirmedContentMapper(orionPaymentOrderConfirmedContentMapper));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ModelMapper<PaymentConfirmed, OrionPaymentOrderConfirmedScreenContent> m145get() {
        return providePaymentOrderConfirmedContentMapper(this.module, (OrionPaymentOrderConfirmedContentMapper) this.mapperProvider.get());
    }
}
