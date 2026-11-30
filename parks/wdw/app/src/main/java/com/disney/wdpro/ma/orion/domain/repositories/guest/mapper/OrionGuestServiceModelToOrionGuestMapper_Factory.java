package com.disney.wdpro.ma.orion.domain.repositories.guest.mapper;

import com.disney.wdpro.ma.orion.domain.repositories.eligibility.OrionImageAssetHelper;
import jm0.e;
import jm0.j;

/* JADX INFO: loaded from: classes10.dex */
public final class OrionGuestServiceModelToOrionGuestMapper_Factory implements e<OrionGuestServiceModelToOrionGuestMapper> {
    private final j<OrionImageAssetHelper> imageAssetHelperProvider;

    private OrionGuestServiceModelToOrionGuestMapper_Factory(j<OrionImageAssetHelper> jVar) {
        this.imageAssetHelperProvider = jVar;
    }

    public static OrionGuestServiceModelToOrionGuestMapper_Factory create(j<OrionImageAssetHelper> jVar) {
        return new OrionGuestServiceModelToOrionGuestMapper_Factory(jVar);
    }

    public static OrionGuestServiceModelToOrionGuestMapper newInstance(OrionImageAssetHelper orionImageAssetHelper) {
        return new OrionGuestServiceModelToOrionGuestMapper(orionImageAssetHelper);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionGuestServiceModelToOrionGuestMapper m49get() {
        return newInstance((OrionImageAssetHelper) this.imageAssetHelperProvider.get());
    }
}
