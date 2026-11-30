package com.disney.wdpro.ma.orion.ui.booked_experiences.view_factory;

import com.disney.wdpro.commons.n;
import com.disney.wdpro.ma.orion.ui.experiences.helper.CustomAssetColorHelper;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionIndividualLLBookedExperienceOptionItemsFactory_Factory implements e<OrionIndividualLLBookedExperienceOptionItemsFactory> {
    private final j<CustomAssetColorHelper> customAssetColorHelperProvider;
    private final j<OrionBookedExperienceOptionViewTypeProvider> optionViewTypeProvider;
    private final j<n> parkAppConfigurationProvider;

    private OrionIndividualLLBookedExperienceOptionItemsFactory_Factory(j<OrionBookedExperienceOptionViewTypeProvider> jVar, j<CustomAssetColorHelper> jVar2, j<n> jVar3) {
        this.optionViewTypeProvider = jVar;
        this.customAssetColorHelperProvider = jVar2;
        this.parkAppConfigurationProvider = jVar3;
    }

    public static OrionIndividualLLBookedExperienceOptionItemsFactory_Factory create(j<OrionBookedExperienceOptionViewTypeProvider> jVar, j<CustomAssetColorHelper> jVar2, j<n> jVar3) {
        return new OrionIndividualLLBookedExperienceOptionItemsFactory_Factory(jVar, jVar2, jVar3);
    }

    public static OrionIndividualLLBookedExperienceOptionItemsFactory newInstance(OrionBookedExperienceOptionViewTypeProvider orionBookedExperienceOptionViewTypeProvider, CustomAssetColorHelper customAssetColorHelper, n nVar) {
        return new OrionIndividualLLBookedExperienceOptionItemsFactory(orionBookedExperienceOptionViewTypeProvider, customAssetColorHelper, nVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionIndividualLLBookedExperienceOptionItemsFactory m30get() {
        return newInstance((OrionBookedExperienceOptionViewTypeProvider) this.optionViewTypeProvider.get(), (CustomAssetColorHelper) this.customAssetColorHelperProvider.get(), (n) this.parkAppConfigurationProvider.get());
    }
}
