package com.disney.wdpro.ma.orion.ui.party.confirm.v1.mappers;

import com.disney.wdpro.ma.orion.ui.party.common.OrionPartyGuestNameFormatter;
import com.disney.wdpro.ma.orion.ui.party.common.OrionPartyScreenConfig;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionGuestToOrionGuestUi_Factory implements e<OrionGuestToOrionGuestUi> {
    private final j<OrionPartyGuestNameFormatter> nameFormatterProvider;
    private final j<OrionPartyScreenConfig> screenConfigProvider;

    private OrionGuestToOrionGuestUi_Factory(j<OrionPartyGuestNameFormatter> jVar, j<OrionPartyScreenConfig> jVar2) {
        this.nameFormatterProvider = jVar;
        this.screenConfigProvider = jVar2;
    }

    public static OrionGuestToOrionGuestUi_Factory create(j<OrionPartyGuestNameFormatter> jVar, j<OrionPartyScreenConfig> jVar2) {
        return new OrionGuestToOrionGuestUi_Factory(jVar, jVar2);
    }

    public static OrionGuestToOrionGuestUi newInstance(OrionPartyGuestNameFormatter orionPartyGuestNameFormatter, OrionPartyScreenConfig orionPartyScreenConfig) {
        return new OrionGuestToOrionGuestUi(orionPartyGuestNameFormatter, orionPartyScreenConfig);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionGuestToOrionGuestUi m685get() {
        return newInstance((OrionPartyGuestNameFormatter) this.nameFormatterProvider.get(), (OrionPartyScreenConfig) this.screenConfigProvider.get());
    }
}
