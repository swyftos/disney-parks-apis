package com.disney.wdpro.ma.orion.ui.booked_experiences.view_factory;

import com.disney.wdpro.ma.orion.ui.experiences.helper.CustomAssetColorHelper;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionVirtualQueueBookedExperienceOptionItemsFactory_Factory implements e<OrionVirtualQueueBookedExperienceOptionItemsFactory> {
    private final j<CustomAssetColorHelper> customAssetColorHelperProvider;
    private final j<OrionBookedExperienceOptionViewTypeProvider> optionViewTypeProvider;

    private OrionVirtualQueueBookedExperienceOptionItemsFactory_Factory(j<OrionBookedExperienceOptionViewTypeProvider> jVar, j<CustomAssetColorHelper> jVar2) {
        this.optionViewTypeProvider = jVar;
        this.customAssetColorHelperProvider = jVar2;
    }

    public static OrionVirtualQueueBookedExperienceOptionItemsFactory_Factory create(j<OrionBookedExperienceOptionViewTypeProvider> jVar, j<CustomAssetColorHelper> jVar2) {
        return new OrionVirtualQueueBookedExperienceOptionItemsFactory_Factory(jVar, jVar2);
    }

    public static OrionVirtualQueueBookedExperienceOptionItemsFactory newInstance(OrionBookedExperienceOptionViewTypeProvider orionBookedExperienceOptionViewTypeProvider, CustomAssetColorHelper customAssetColorHelper) {
        return new OrionVirtualQueueBookedExperienceOptionItemsFactory(orionBookedExperienceOptionViewTypeProvider, customAssetColorHelper);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionVirtualQueueBookedExperienceOptionItemsFactory m31get() {
        return newInstance((OrionBookedExperienceOptionViewTypeProvider) this.optionViewTypeProvider.get(), (CustomAssetColorHelper) this.customAssetColorHelperProvider.get());
    }
}
