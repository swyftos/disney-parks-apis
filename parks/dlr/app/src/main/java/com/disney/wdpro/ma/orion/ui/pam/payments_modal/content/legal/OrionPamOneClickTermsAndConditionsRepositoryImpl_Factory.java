package com.disney.wdpro.ma.orion.ui.pam.payments_modal.content.legal;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.ma.orion.pam.payments.data.content.OrionPamOneClickTermsAndConditions;
import com.disney.wdpro.ma.orion.ui.pam.payments_modal.content.legal.helper.PamHalfStackRawDataDocumentProvider;
import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionPamOneClickTermsAndConditionsRepositoryImpl_Factory implements e<OrionPamOneClickTermsAndConditionsRepositoryImpl> {
    private final j<o> crashHelperProvider;
    private final j<ModelMapper<OrionPamOneClickTermsAndConditionsRepositoryImpl.PamOneClickHalfStackRawData, OrionPamOneClickTermsAndConditions>> mapperProvider;
    private final j<PamHalfStackRawDataDocumentProvider> pamDocumentProvider;

    private OrionPamOneClickTermsAndConditionsRepositoryImpl_Factory(j<PamHalfStackRawDataDocumentProvider> jVar, j<ModelMapper<OrionPamOneClickTermsAndConditionsRepositoryImpl.PamOneClickHalfStackRawData, OrionPamOneClickTermsAndConditions>> jVar2, j<o> jVar3) {
        this.pamDocumentProvider = jVar;
        this.mapperProvider = jVar2;
        this.crashHelperProvider = jVar3;
    }

    public static OrionPamOneClickTermsAndConditionsRepositoryImpl_Factory create(j<PamHalfStackRawDataDocumentProvider> jVar, j<ModelMapper<OrionPamOneClickTermsAndConditionsRepositoryImpl.PamOneClickHalfStackRawData, OrionPamOneClickTermsAndConditions>> jVar2, j<o> jVar3) {
        return new OrionPamOneClickTermsAndConditionsRepositoryImpl_Factory(jVar, jVar2, jVar3);
    }

    public static OrionPamOneClickTermsAndConditionsRepositoryImpl newInstance(PamHalfStackRawDataDocumentProvider pamHalfStackRawDataDocumentProvider, ModelMapper<OrionPamOneClickTermsAndConditionsRepositoryImpl.PamOneClickHalfStackRawData, OrionPamOneClickTermsAndConditions> modelMapper, o oVar) {
        return new OrionPamOneClickTermsAndConditionsRepositoryImpl(pamHalfStackRawDataDocumentProvider, modelMapper, oVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionPamOneClickTermsAndConditionsRepositoryImpl m572get() {
        return newInstance((PamHalfStackRawDataDocumentProvider) this.pamDocumentProvider.get(), (ModelMapper) this.mapperProvider.get(), (o) this.crashHelperProvider.get());
    }
}
