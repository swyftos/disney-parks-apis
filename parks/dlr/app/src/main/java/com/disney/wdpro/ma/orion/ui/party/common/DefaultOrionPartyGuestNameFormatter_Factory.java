package com.disney.wdpro.ma.orion.ui.party.common;

import com.disney.wdpro.ma.orion.cms.dynamicdata.OrionCMSDocument;
import com.disney.wdpro.ma.support.couchbase.dynamicdata.MagicAccessDynamicData;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class DefaultOrionPartyGuestNameFormatter_Factory implements e<DefaultOrionPartyGuestNameFormatter> {
    private final j<MagicAccessDynamicData<OrionCMSDocument>> dynamicDataProvider;

    private DefaultOrionPartyGuestNameFormatter_Factory(j<MagicAccessDynamicData<OrionCMSDocument>> jVar) {
        this.dynamicDataProvider = jVar;
    }

    public static DefaultOrionPartyGuestNameFormatter_Factory create(j<MagicAccessDynamicData<OrionCMSDocument>> jVar) {
        return new DefaultOrionPartyGuestNameFormatter_Factory(jVar);
    }

    public static DefaultOrionPartyGuestNameFormatter newInstance(MagicAccessDynamicData<OrionCMSDocument> magicAccessDynamicData) {
        return new DefaultOrionPartyGuestNameFormatter(magicAccessDynamicData);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DefaultOrionPartyGuestNameFormatter m642get() {
        return newInstance((MagicAccessDynamicData) this.dynamicDataProvider.get());
    }
}
