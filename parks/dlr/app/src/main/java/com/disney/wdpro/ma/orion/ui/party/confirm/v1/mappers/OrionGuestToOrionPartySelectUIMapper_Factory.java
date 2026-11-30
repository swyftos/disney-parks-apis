package com.disney.wdpro.ma.orion.ui.party.confirm.v1.mappers;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.ma.orion.ui.party.common.OrionPartyGuestNameFormatter;
import com.disney.wdpro.ma.orion.ui.party.common.OrionPartyNotEligibleGuestTextReplacementHelper;
import com.disney.wdpro.ma.orion.ui.party.common.OrionPartyScreenConfig;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionGuestToOrionPartySelectUIMapper_Factory implements e<OrionGuestToOrionPartySelectUIMapper> {
    private final j<o> crashHelperProvider;
    private final j<OrionPartyGuestNameFormatter> nameFormatterProvider;
    private final j<OrionPartyScreenConfig> screenConfigProvider;
    private final j<OrionPartyNotEligibleGuestTextReplacementHelper> textReplacementHelperProvider;

    private OrionGuestToOrionPartySelectUIMapper_Factory(j<OrionPartyNotEligibleGuestTextReplacementHelper> jVar, j<o> jVar2, j<OrionPartyGuestNameFormatter> jVar3, j<OrionPartyScreenConfig> jVar4) {
        this.textReplacementHelperProvider = jVar;
        this.crashHelperProvider = jVar2;
        this.nameFormatterProvider = jVar3;
        this.screenConfigProvider = jVar4;
    }

    public static OrionGuestToOrionPartySelectUIMapper_Factory create(j<OrionPartyNotEligibleGuestTextReplacementHelper> jVar, j<o> jVar2, j<OrionPartyGuestNameFormatter> jVar3, j<OrionPartyScreenConfig> jVar4) {
        return new OrionGuestToOrionPartySelectUIMapper_Factory(jVar, jVar2, jVar3, jVar4);
    }

    public static OrionGuestToOrionPartySelectUIMapper newInstance(OrionPartyNotEligibleGuestTextReplacementHelper orionPartyNotEligibleGuestTextReplacementHelper, o oVar, OrionPartyGuestNameFormatter orionPartyGuestNameFormatter, OrionPartyScreenConfig orionPartyScreenConfig) {
        return new OrionGuestToOrionPartySelectUIMapper(orionPartyNotEligibleGuestTextReplacementHelper, oVar, orionPartyGuestNameFormatter, orionPartyScreenConfig);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionGuestToOrionPartySelectUIMapper m686get() {
        return newInstance((OrionPartyNotEligibleGuestTextReplacementHelper) this.textReplacementHelperProvider.get(), (o) this.crashHelperProvider.get(), (OrionPartyGuestNameFormatter) this.nameFormatterProvider.get(), (OrionPartyScreenConfig) this.screenConfigProvider.get());
    }
}
