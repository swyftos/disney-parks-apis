package com.disney.wdpro.ma.das.domain.repositories.party.mapper;

import com.disney.wdpro.ma.das.domain.repositories.party.DasGuestImageAssetHelper;
import dl0.e;
import dl0.j;
import qm.n;

/* JADX INFO: loaded from: hkdl-dex\classes16.dex */
public final class PartyResponseToDasPrimaryPartyListMapper_Factory implements e<PartyResponseToDasPrimaryPartyListMapper> {
    private final j<n> crashHelperProvider;
    private final j<DasGuestImageAssetHelper> imageAssetHelperProvider;

    private PartyResponseToDasPrimaryPartyListMapper_Factory(j<DasGuestImageAssetHelper> jVar, j<n> jVar2) {
        this.imageAssetHelperProvider = jVar;
        this.crashHelperProvider = jVar2;
    }

    public static PartyResponseToDasPrimaryPartyListMapper_Factory create(j<DasGuestImageAssetHelper> jVar, j<n> jVar2) {
        return new PartyResponseToDasPrimaryPartyListMapper_Factory(jVar, jVar2);
    }

    public static PartyResponseToDasPrimaryPartyListMapper newInstance(DasGuestImageAssetHelper dasGuestImageAssetHelper, n nVar) {
        return new PartyResponseToDasPrimaryPartyListMapper(dasGuestImageAssetHelper, nVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public PartyResponseToDasPrimaryPartyListMapper m33get() {
        return newInstance((DasGuestImageAssetHelper) this.imageAssetHelperProvider.get(), (n) this.crashHelperProvider.get());
    }
}
