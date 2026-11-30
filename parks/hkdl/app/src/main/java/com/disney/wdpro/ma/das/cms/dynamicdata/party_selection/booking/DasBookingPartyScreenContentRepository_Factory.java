package com.disney.wdpro.ma.das.cms.dynamicdata.party_selection.booking;

import com.disney.wdpro.ma.das.cms.dynamicdata.CommonContent;
import com.disney.wdpro.ma.das.cms.dynamicdata.DasCMSDocument;
import com.disney.wdpro.ma.das.cms.dynamicdata.SelectGuest;
import com.disney.wdpro.ma.das.cms.dynamicdata.common.content.DasCommonScreenContent;
import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import com.disney.wdpro.ma.support.couchbase.dynamicdata.MagicAccessDynamicData;
import dl0.e;
import dl0.j;
import qm.n;

/* JADX INFO: loaded from: hkdl-dex\classes15.dex */
public final class DasBookingPartyScreenContentRepository_Factory implements e<DasBookingPartyScreenContentRepository> {
    private final j<ModelMapper<CommonContent, DasCommonScreenContent>> commonMapperProvider;
    private final j<n> crashHelperProvider;
    private final j<MagicAccessDynamicData<DasCMSDocument>> dynamicDataDaoProvider;
    private final j<ModelMapper<SelectGuest, DasBookingPartySpecificContent>> selectGuestMapperProvider;

    private DasBookingPartyScreenContentRepository_Factory(j<MagicAccessDynamicData<DasCMSDocument>> jVar, j<ModelMapper<SelectGuest, DasBookingPartySpecificContent>> jVar2, j<ModelMapper<CommonContent, DasCommonScreenContent>> jVar3, j<n> jVar4) {
        this.dynamicDataDaoProvider = jVar;
        this.selectGuestMapperProvider = jVar2;
        this.commonMapperProvider = jVar3;
        this.crashHelperProvider = jVar4;
    }

    public static DasBookingPartyScreenContentRepository_Factory create(j<MagicAccessDynamicData<DasCMSDocument>> jVar, j<ModelMapper<SelectGuest, DasBookingPartySpecificContent>> jVar2, j<ModelMapper<CommonContent, DasCommonScreenContent>> jVar3, j<n> jVar4) {
        return new DasBookingPartyScreenContentRepository_Factory(jVar, jVar2, jVar3, jVar4);
    }

    public static DasBookingPartyScreenContentRepository newInstance(MagicAccessDynamicData<DasCMSDocument> magicAccessDynamicData, ModelMapper<SelectGuest, DasBookingPartySpecificContent> modelMapper, ModelMapper<CommonContent, DasCommonScreenContent> modelMapper2, n nVar) {
        return new DasBookingPartyScreenContentRepository(magicAccessDynamicData, modelMapper, modelMapper2, nVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DasBookingPartyScreenContentRepository m43get() {
        return newInstance((MagicAccessDynamicData) this.dynamicDataDaoProvider.get(), (ModelMapper) this.selectGuestMapperProvider.get(), (ModelMapper) this.commonMapperProvider.get(), (n) this.crashHelperProvider.get());
    }
}
