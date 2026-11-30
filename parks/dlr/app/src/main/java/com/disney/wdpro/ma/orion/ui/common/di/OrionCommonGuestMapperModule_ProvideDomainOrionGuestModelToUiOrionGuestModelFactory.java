package com.disney.wdpro.ma.orion.ui.common.di;

import com.disney.wdpro.ma.orion.domain.repositories.guest.model.OrionGuestModel;
import com.disney.wdpro.ma.orion.ui.common.transformers.OrionDomainGuestModelToUiGuestModelMapper;
import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionCommonGuestMapperModule_ProvideDomainOrionGuestModelToUiOrionGuestModelFactory implements e<ModelMapper<OrionGuestModel, com.disney.wdpro.ma.orion.ui.common.models.OrionGuestModel>> {
    private final j<OrionDomainGuestModelToUiGuestModelMapper> mapperProvider;
    private final OrionCommonGuestMapperModule module;

    private OrionCommonGuestMapperModule_ProvideDomainOrionGuestModelToUiOrionGuestModelFactory(OrionCommonGuestMapperModule orionCommonGuestMapperModule, j<OrionDomainGuestModelToUiGuestModelMapper> jVar) {
        this.module = orionCommonGuestMapperModule;
        this.mapperProvider = jVar;
    }

    public static OrionCommonGuestMapperModule_ProvideDomainOrionGuestModelToUiOrionGuestModelFactory create(OrionCommonGuestMapperModule orionCommonGuestMapperModule, j<OrionDomainGuestModelToUiGuestModelMapper> jVar) {
        return new OrionCommonGuestMapperModule_ProvideDomainOrionGuestModelToUiOrionGuestModelFactory(orionCommonGuestMapperModule, jVar);
    }

    public static ModelMapper<OrionGuestModel, com.disney.wdpro.ma.orion.ui.common.models.OrionGuestModel> provideDomainOrionGuestModelToUiOrionGuestModel(OrionCommonGuestMapperModule orionCommonGuestMapperModule, OrionDomainGuestModelToUiGuestModelMapper orionDomainGuestModelToUiGuestModelMapper) {
        return (ModelMapper) i.e(orionCommonGuestMapperModule.provideDomainOrionGuestModelToUiOrionGuestModel(orionDomainGuestModelToUiGuestModelMapper));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ModelMapper<OrionGuestModel, com.disney.wdpro.ma.orion.ui.common.models.OrionGuestModel> m54get() {
        return provideDomainOrionGuestModelToUiOrionGuestModel(this.module, (OrionDomainGuestModelToUiGuestModelMapper) this.mapperProvider.get());
    }
}
