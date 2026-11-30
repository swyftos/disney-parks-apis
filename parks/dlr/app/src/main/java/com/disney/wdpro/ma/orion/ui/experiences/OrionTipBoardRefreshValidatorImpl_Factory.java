package com.disney.wdpro.ma.orion.ui.experiences;

import com.disney.wdpro.ma.orion.cms.dynamicdata.configuration.OrionRawCmsConfiguration;
import com.disney.wdpro.ma.orion.domain.repositories.park.OrionParkPreselectionChannel;
import com.disney.wdpro.ma.support.couchbase.dynamicdata.MagicAccessDynamicData;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionTipBoardRefreshValidatorImpl_Factory implements tk0.e<OrionTipBoardRefreshValidatorImpl> {
    private final tk0.j<MagicAccessDynamicData<OrionRawCmsConfiguration>> dynamicDataProvider;
    private final tk0.j<OrionParkPreselectionChannel> parkPreselectionChannelProvider;
    private final tk0.j<OrionTipBoardLocalTimeProvider> timeProvider;

    private OrionTipBoardRefreshValidatorImpl_Factory(tk0.j<MagicAccessDynamicData<OrionRawCmsConfiguration>> jVar, tk0.j<OrionTipBoardLocalTimeProvider> jVar2, tk0.j<OrionParkPreselectionChannel> jVar3) {
        this.dynamicDataProvider = jVar;
        this.timeProvider = jVar2;
        this.parkPreselectionChannelProvider = jVar3;
    }

    public static OrionTipBoardRefreshValidatorImpl_Factory create(tk0.j<MagicAccessDynamicData<OrionRawCmsConfiguration>> jVar, tk0.j<OrionTipBoardLocalTimeProvider> jVar2, tk0.j<OrionParkPreselectionChannel> jVar3) {
        return new OrionTipBoardRefreshValidatorImpl_Factory(jVar, jVar2, jVar3);
    }

    public static OrionTipBoardRefreshValidatorImpl newInstance(MagicAccessDynamicData<OrionRawCmsConfiguration> magicAccessDynamicData, OrionTipBoardLocalTimeProvider orionTipBoardLocalTimeProvider, OrionParkPreselectionChannel orionParkPreselectionChannel) {
        return new OrionTipBoardRefreshValidatorImpl(magicAccessDynamicData, orionTipBoardLocalTimeProvider, orionParkPreselectionChannel);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionTipBoardRefreshValidatorImpl m236get() {
        return newInstance((MagicAccessDynamicData) this.dynamicDataProvider.get(), (OrionTipBoardLocalTimeProvider) this.timeProvider.get(), (OrionParkPreselectionChannel) this.parkPreselectionChannelProvider.get());
    }
}
