package com.disney.wdpro.ma.orion.cms.dynamicdata.di;

import com.disney.wdpro.ma.orion.cms.dynamicdata.oneclick.payment.order_confirmed.v2.OrionPaymentOrderConfirmedV2ScreenContent;
import com.disney.wdpro.ma.orion.cms.dynamicdata.oneclick.payment.order_confirmed.v2.OrionPaymentOrderConfirmedV2ToContentMapper;
import com.disney.wdpro.ma.orion.cms.dynamicdata.v2.raw_content.OrionGenieOrderConfirmedV2RawContent;
import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
public final class OrionScreenContentMappersModule_ProvidePaymentOrderConfirmedV2ContentMapperFactory implements e<ModelMapper<OrionGenieOrderConfirmedV2RawContent, OrionPaymentOrderConfirmedV2ScreenContent>> {
    private final j<OrionPaymentOrderConfirmedV2ToContentMapper> mapperProvider;
    private final OrionScreenContentMappersModule module;

    private OrionScreenContentMappersModule_ProvidePaymentOrderConfirmedV2ContentMapperFactory(OrionScreenContentMappersModule orionScreenContentMappersModule, j<OrionPaymentOrderConfirmedV2ToContentMapper> jVar) {
        this.module = orionScreenContentMappersModule;
        this.mapperProvider = jVar;
    }

    public static OrionScreenContentMappersModule_ProvidePaymentOrderConfirmedV2ContentMapperFactory create(OrionScreenContentMappersModule orionScreenContentMappersModule, j<OrionPaymentOrderConfirmedV2ToContentMapper> jVar) {
        return new OrionScreenContentMappersModule_ProvidePaymentOrderConfirmedV2ContentMapperFactory(orionScreenContentMappersModule, jVar);
    }

    public static ModelMapper<OrionGenieOrderConfirmedV2RawContent, OrionPaymentOrderConfirmedV2ScreenContent> providePaymentOrderConfirmedV2ContentMapper(OrionScreenContentMappersModule orionScreenContentMappersModule, OrionPaymentOrderConfirmedV2ToContentMapper orionPaymentOrderConfirmedV2ToContentMapper) {
        return (ModelMapper) i.e(orionScreenContentMappersModule.providePaymentOrderConfirmedV2ContentMapper(orionPaymentOrderConfirmedV2ToContentMapper));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ModelMapper<OrionGenieOrderConfirmedV2RawContent, OrionPaymentOrderConfirmedV2ScreenContent> m146get() {
        return providePaymentOrderConfirmedV2ContentMapper(this.module, (OrionPaymentOrderConfirmedV2ToContentMapper) this.mapperProvider.get());
    }
}
