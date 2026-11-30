package com.disney.wdpro.ma.orion.ui.payments_modal.content.legal;

import com.disney.wdpro.ma.orion.cms.dynamicdata.OneClickPurchaseTermsAndConditionsRaw;
import com.disney.wdpro.ma.orion.cms.dynamicdata.OrionCMSDocument;
import com.disney.wdpro.ma.orion.payments.data.content.OrionOneClickTermsAndConditions;
import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import com.disney.wdpro.ma.support.couchbase.dynamicdata.MagicAccessDynamicData;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionOneClickTermsAndConditionsRepositoryImpl_Factory implements e<OrionOneClickTermsAndConditionsRepositoryImpl> {
    private final j<MagicAccessDynamicData<OrionCMSDocument>> dynamicDataDaoProvider;
    private final j<ModelMapper<OneClickPurchaseTermsAndConditionsRaw, OrionOneClickTermsAndConditions>> mapperProvider;

    private OrionOneClickTermsAndConditionsRepositoryImpl_Factory(j<MagicAccessDynamicData<OrionCMSDocument>> jVar, j<ModelMapper<OneClickPurchaseTermsAndConditionsRaw, OrionOneClickTermsAndConditions>> jVar2) {
        this.dynamicDataDaoProvider = jVar;
        this.mapperProvider = jVar2;
    }

    public static OrionOneClickTermsAndConditionsRepositoryImpl_Factory create(j<MagicAccessDynamicData<OrionCMSDocument>> jVar, j<ModelMapper<OneClickPurchaseTermsAndConditionsRaw, OrionOneClickTermsAndConditions>> jVar2) {
        return new OrionOneClickTermsAndConditionsRepositoryImpl_Factory(jVar, jVar2);
    }

    public static OrionOneClickTermsAndConditionsRepositoryImpl newInstance(MagicAccessDynamicData<OrionCMSDocument> magicAccessDynamicData, ModelMapper<OneClickPurchaseTermsAndConditionsRaw, OrionOneClickTermsAndConditions> modelMapper) {
        return new OrionOneClickTermsAndConditionsRepositoryImpl(magicAccessDynamicData, modelMapper);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionOneClickTermsAndConditionsRepositoryImpl m717get() {
        return newInstance((MagicAccessDynamicData) this.dynamicDataDaoProvider.get(), (ModelMapper) this.mapperProvider.get());
    }
}
