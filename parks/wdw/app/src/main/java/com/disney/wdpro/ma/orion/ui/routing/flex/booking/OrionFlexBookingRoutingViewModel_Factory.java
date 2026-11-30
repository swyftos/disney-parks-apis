package com.disney.wdpro.ma.orion.ui.routing.flex.booking;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.ma.orion.cms.dynamicdata.OrionCMSDocument;
import com.disney.wdpro.ma.orion.cms.dynamicdata.common.OrionCommonContentRepository;
import com.disney.wdpro.ma.orion.domain.repositories.guest.usecase.OrionGetGuestsWithGeniePlusStatus;
import com.disney.wdpro.ma.orion.ui.routing.flex.booking.navigation.OrionFlexBookingRoutingNavOutputs;
import com.disney.wdpro.ma.support.couchbase.dynamicdata.MagicAccessDynamicData;
import com.disney.wdpro.ma.support.facility.MAFacilityRepository;
import jm0.e;
import jm0.j;

/* JADX INFO: loaded from: classes14.dex */
public final class OrionFlexBookingRoutingViewModel_Factory implements e<OrionFlexBookingRoutingViewModel> {
    private final j<AuthenticationManager> authenticationManagerProvider;
    private final j<MagicAccessDynamicData<OrionCMSDocument>> cmsDynamicDataProvider;
    private final j<o> crashHelperProvider;
    private final j<MAFacilityRepository> facilityRepositoryProvider;
    private final j<OrionCommonContentRepository> orionCommonContentRepositoryProvider;
    private final j<OrionFlexBookingRoutingNavOutputs> orionFlexBookingNavOutputsProvider;
    private final j<OrionGetGuestsWithGeniePlusStatus> orionGetGuestsWithGeniePlusStatusProvider;

    private OrionFlexBookingRoutingViewModel_Factory(j<o> jVar, j<AuthenticationManager> jVar2, j<MAFacilityRepository> jVar3, j<OrionCommonContentRepository> jVar4, j<MagicAccessDynamicData<OrionCMSDocument>> jVar5, j<OrionFlexBookingRoutingNavOutputs> jVar6, j<OrionGetGuestsWithGeniePlusStatus> jVar7) {
        this.crashHelperProvider = jVar;
        this.authenticationManagerProvider = jVar2;
        this.facilityRepositoryProvider = jVar3;
        this.orionCommonContentRepositoryProvider = jVar4;
        this.cmsDynamicDataProvider = jVar5;
        this.orionFlexBookingNavOutputsProvider = jVar6;
        this.orionGetGuestsWithGeniePlusStatusProvider = jVar7;
    }

    public static OrionFlexBookingRoutingViewModel_Factory create(j<o> jVar, j<AuthenticationManager> jVar2, j<MAFacilityRepository> jVar3, j<OrionCommonContentRepository> jVar4, j<MagicAccessDynamicData<OrionCMSDocument>> jVar5, j<OrionFlexBookingRoutingNavOutputs> jVar6, j<OrionGetGuestsWithGeniePlusStatus> jVar7) {
        return new OrionFlexBookingRoutingViewModel_Factory(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7);
    }

    public static OrionFlexBookingRoutingViewModel newInstance(o oVar, AuthenticationManager authenticationManager, MAFacilityRepository mAFacilityRepository, OrionCommonContentRepository orionCommonContentRepository, MagicAccessDynamicData<OrionCMSDocument> magicAccessDynamicData, OrionFlexBookingRoutingNavOutputs orionFlexBookingRoutingNavOutputs, OrionGetGuestsWithGeniePlusStatus orionGetGuestsWithGeniePlusStatus) {
        return new OrionFlexBookingRoutingViewModel(oVar, authenticationManager, mAFacilityRepository, orionCommonContentRepository, magicAccessDynamicData, orionFlexBookingRoutingNavOutputs, orionGetGuestsWithGeniePlusStatus);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionFlexBookingRoutingViewModel m914get() {
        return newInstance((o) this.crashHelperProvider.get(), (AuthenticationManager) this.authenticationManagerProvider.get(), (MAFacilityRepository) this.facilityRepositoryProvider.get(), (OrionCommonContentRepository) this.orionCommonContentRepositoryProvider.get(), (MagicAccessDynamicData) this.cmsDynamicDataProvider.get(), (OrionFlexBookingRoutingNavOutputs) this.orionFlexBookingNavOutputsProvider.get(), (OrionGetGuestsWithGeniePlusStatus) this.orionGetGuestsWithGeniePlusStatusProvider.get());
    }
}
