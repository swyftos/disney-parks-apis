package com.disney.wdpro.ma.orion.ui.experiences.mods.flex.modify_party.mappers;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.ma.orion.ui.party.common.OrionPartyNotEligibleGuestTextReplacementHelper;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionGuestToOrionFlexModsPartySelectUIMapper_Factory implements e<OrionGuestToOrionFlexModsPartySelectUIMapper> {
    private final j<o> crashHelperProvider;
    private final j<OrionPartyNotEligibleGuestTextReplacementHelper> textReplacementHelperProvider;

    private OrionGuestToOrionFlexModsPartySelectUIMapper_Factory(j<OrionPartyNotEligibleGuestTextReplacementHelper> jVar, j<o> jVar2) {
        this.textReplacementHelperProvider = jVar;
        this.crashHelperProvider = jVar2;
    }

    public static OrionGuestToOrionFlexModsPartySelectUIMapper_Factory create(j<OrionPartyNotEligibleGuestTextReplacementHelper> jVar, j<o> jVar2) {
        return new OrionGuestToOrionFlexModsPartySelectUIMapper_Factory(jVar, jVar2);
    }

    public static OrionGuestToOrionFlexModsPartySelectUIMapper newInstance(OrionPartyNotEligibleGuestTextReplacementHelper orionPartyNotEligibleGuestTextReplacementHelper, o oVar) {
        return new OrionGuestToOrionFlexModsPartySelectUIMapper(orionPartyNotEligibleGuestTextReplacementHelper, oVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionGuestToOrionFlexModsPartySelectUIMapper m347get() {
        return newInstance((OrionPartyNotEligibleGuestTextReplacementHelper) this.textReplacementHelperProvider.get(), (o) this.crashHelperProvider.get());
    }
}
