package com.disney.wdpro.ma.orion.ui.pam.payments_modal.content.add_payment;

import com.disney.wdpro.ma.orion.cms.dynamicdata.OrionCMSDocument;
import com.disney.wdpro.ma.orion.cms.dynamicdata.PamAddPaymentRaw;
import com.disney.wdpro.ma.orion.pam.payments.data.content.OrionPamAddPaymentContent;
import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import com.disney.wdpro.ma.support.couchbase.dynamicdata.MagicAccessDynamicData;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionPamAddPaymentRepositoryImpl_Factory implements e<OrionPamAddPaymentRepositoryImpl> {
    private final j<MagicAccessDynamicData<OrionCMSDocument>> dynamicDataDaoProvider;
    private final j<ModelMapper<PamAddPaymentRaw, OrionPamAddPaymentContent>> mapperProvider;

    private OrionPamAddPaymentRepositoryImpl_Factory(j<MagicAccessDynamicData<OrionCMSDocument>> jVar, j<ModelMapper<PamAddPaymentRaw, OrionPamAddPaymentContent>> jVar2) {
        this.dynamicDataDaoProvider = jVar;
        this.mapperProvider = jVar2;
    }

    public static OrionPamAddPaymentRepositoryImpl_Factory create(j<MagicAccessDynamicData<OrionCMSDocument>> jVar, j<ModelMapper<PamAddPaymentRaw, OrionPamAddPaymentContent>> jVar2) {
        return new OrionPamAddPaymentRepositoryImpl_Factory(jVar, jVar2);
    }

    public static OrionPamAddPaymentRepositoryImpl newInstance(MagicAccessDynamicData<OrionCMSDocument> magicAccessDynamicData, ModelMapper<PamAddPaymentRaw, OrionPamAddPaymentContent> modelMapper) {
        return new OrionPamAddPaymentRepositoryImpl(magicAccessDynamicData, modelMapper);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionPamAddPaymentRepositoryImpl m567get() {
        return newInstance((MagicAccessDynamicData) this.dynamicDataDaoProvider.get(), (ModelMapper) this.mapperProvider.get());
    }
}
