package com.disney.wdpro.ma.das.domain.repositories.party.mapper;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.ma.das.domain.repositories.party.DasGuestImageAssetHelper;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
public final class PartyResponseToDasPrimaryPartyListMapper_Factory implements e<PartyResponseToDasPrimaryPartyListMapper> {
    private final j<o> crashHelperProvider;
    private final j<DasGuestImageAssetHelper> imageAssetHelperProvider;

    private PartyResponseToDasPrimaryPartyListMapper_Factory(j<DasGuestImageAssetHelper> jVar, j<o> jVar2) {
        this.imageAssetHelperProvider = jVar;
        this.crashHelperProvider = jVar2;
    }

    public static PartyResponseToDasPrimaryPartyListMapper_Factory create(j<DasGuestImageAssetHelper> jVar, j<o> jVar2) {
        return new PartyResponseToDasPrimaryPartyListMapper_Factory(jVar, jVar2);
    }

    public static PartyResponseToDasPrimaryPartyListMapper newInstance(DasGuestImageAssetHelper dasGuestImageAssetHelper, o oVar) {
        return new PartyResponseToDasPrimaryPartyListMapper(dasGuestImageAssetHelper, oVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public PartyResponseToDasPrimaryPartyListMapper m279get() {
        return newInstance((DasGuestImageAssetHelper) this.imageAssetHelperProvider.get(), (o) this.crashHelperProvider.get());
    }
}
