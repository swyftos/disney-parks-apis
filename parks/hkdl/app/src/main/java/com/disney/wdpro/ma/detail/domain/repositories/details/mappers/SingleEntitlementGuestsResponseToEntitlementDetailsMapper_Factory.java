package com.disney.wdpro.ma.detail.domain.repositories.details.mappers;

import dl0.e;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes17.dex */
public final class SingleEntitlementGuestsResponseToEntitlementDetailsMapper_Factory implements e<SingleEntitlementGuestsResponseToEntitlementDetailsMapper> {
    private final j<EntitlementFacilityHelper> entitlementFacilityHelperProvider;
    private final j<EntitlementGuestAvatarMapper> entitlementGuestAvatarMapperProvider;

    private SingleEntitlementGuestsResponseToEntitlementDetailsMapper_Factory(j<EntitlementGuestAvatarMapper> jVar, j<EntitlementFacilityHelper> jVar2) {
        this.entitlementGuestAvatarMapperProvider = jVar;
        this.entitlementFacilityHelperProvider = jVar2;
    }

    public static SingleEntitlementGuestsResponseToEntitlementDetailsMapper_Factory create(j<EntitlementGuestAvatarMapper> jVar, j<EntitlementFacilityHelper> jVar2) {
        return new SingleEntitlementGuestsResponseToEntitlementDetailsMapper_Factory(jVar, jVar2);
    }

    public static SingleEntitlementGuestsResponseToEntitlementDetailsMapper newInstance(EntitlementGuestAvatarMapper entitlementGuestAvatarMapper, EntitlementFacilityHelper entitlementFacilityHelper) {
        return new SingleEntitlementGuestsResponseToEntitlementDetailsMapper(entitlementGuestAvatarMapper, entitlementFacilityHelper);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public SingleEntitlementGuestsResponseToEntitlementDetailsMapper m24get() {
        return newInstance((EntitlementGuestAvatarMapper) this.entitlementGuestAvatarMapperProvider.get(), (EntitlementFacilityHelper) this.entitlementFacilityHelperProvider.get());
    }
}
