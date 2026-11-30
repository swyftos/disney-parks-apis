package com.disney.wdpro.ma.orion.ui.party.confirm.v2.factory;

import com.disney.wdpro.commons.x;
import com.disney.wdpro.ma.orion.ui.party.common.OrionPartyCommonTextReplacementHelper;
import com.disney.wdpro.ma.orion.ui.party.common.OrionPartyScreenConfig;
import com.disney.wdpro.ma.orion.ui.party.common.accessibility.OrionPartyAccessibilityEligibleGuestHelper;
import com.disney.wdpro.ma.support.core.configuration.MAParkAppConfiguration;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionConfirmPartyUIStateFactory_Factory implements e<OrionConfirmPartyUIStateFactory> {
    private final j<OrionPartyAccessibilityEligibleGuestHelper> eligibleAccessibilityHelperProvider;
    private final j<MAParkAppConfiguration> parkAppConfigurationProvider;
    private final j<OrionPartyScreenConfig> screenConfigProvider;
    private final j<OrionPartyCommonTextReplacementHelper> textReplacementHelperProvider;
    private final j<x> timeProvider;

    private OrionConfirmPartyUIStateFactory_Factory(j<OrionPartyCommonTextReplacementHelper> jVar, j<OrionPartyAccessibilityEligibleGuestHelper> jVar2, j<OrionPartyScreenConfig> jVar3, j<x> jVar4, j<MAParkAppConfiguration> jVar5) {
        this.textReplacementHelperProvider = jVar;
        this.eligibleAccessibilityHelperProvider = jVar2;
        this.screenConfigProvider = jVar3;
        this.timeProvider = jVar4;
        this.parkAppConfigurationProvider = jVar5;
    }

    public static OrionConfirmPartyUIStateFactory_Factory create(j<OrionPartyCommonTextReplacementHelper> jVar, j<OrionPartyAccessibilityEligibleGuestHelper> jVar2, j<OrionPartyScreenConfig> jVar3, j<x> jVar4, j<MAParkAppConfiguration> jVar5) {
        return new OrionConfirmPartyUIStateFactory_Factory(jVar, jVar2, jVar3, jVar4, jVar5);
    }

    public static OrionConfirmPartyUIStateFactory newInstance(OrionPartyCommonTextReplacementHelper orionPartyCommonTextReplacementHelper, OrionPartyAccessibilityEligibleGuestHelper orionPartyAccessibilityEligibleGuestHelper, OrionPartyScreenConfig orionPartyScreenConfig, x xVar, MAParkAppConfiguration mAParkAppConfiguration) {
        return new OrionConfirmPartyUIStateFactory(orionPartyCommonTextReplacementHelper, orionPartyAccessibilityEligibleGuestHelper, orionPartyScreenConfig, xVar, mAParkAppConfiguration);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionConfirmPartyUIStateFactory m701get() {
        return newInstance((OrionPartyCommonTextReplacementHelper) this.textReplacementHelperProvider.get(), (OrionPartyAccessibilityEligibleGuestHelper) this.eligibleAccessibilityHelperProvider.get(), (OrionPartyScreenConfig) this.screenConfigProvider.get(), (x) this.timeProvider.get(), (MAParkAppConfiguration) this.parkAppConfigurationProvider.get());
    }
}
