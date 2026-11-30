package com.disney.wdpro.ma.orion.ui.pam.confirmation.content;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.ma.orion.cms.dynamicdata.OrionCMSDocument;
import com.disney.wdpro.ma.orion.cms.dynamicdata.configuration.OrionRawCmsConfiguration;
import com.disney.wdpro.ma.orion.cms.dynamicdata.v2.raw_content.pre_arrival_common.OrionCMSPreArrivalCommonDocument;
import com.disney.wdpro.ma.orion.cms.dynamicdata.v2.raw_content.prearrival_media.OrionCMSPreArrivalMediaDocument;
import com.disney.wdpro.ma.orion.cms.dynamicdata.v2.raw_content.premier_common.OrionCMSPremierCommonDocument;
import com.disney.wdpro.ma.orion.cms.dynamicdata.v2.raw_content.premier_media.OrionCMSPremierMediaDocument;
import com.disney.wdpro.ma.support.core.configuration.MAParkAppConfiguration;
import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import com.disney.wdpro.ma.support.couchbase.dynamicdata.MagicAccessDynamicData;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionPamPaymentConfirmedScreenContentRepository_Factory implements e<OrionPamPaymentConfirmedScreenContentRepository> {
    private final j<MagicAccessDynamicData<OrionRawCmsConfiguration>> configDaoProvider;
    private final j<o> crashHelperProvider;
    private final j<MagicAccessDynamicData<OrionCMSPreArrivalCommonDocument>> dynamicPreArrivalDataDatasourceProvider;
    private final j<MagicAccessDynamicData<OrionCMSPreArrivalMediaDocument>> dynamicPreArrivalMediaDatasourceProvider;
    private final j<MagicAccessDynamicData<OrionCMSPremierCommonDocument>> dynamicPremierCommonDatasourceProvider;
    private final j<MagicAccessDynamicData<OrionCMSPremierMediaDocument>> dynamicPremierMediaDatasourceProvider;
    private final j<MagicAccessDynamicData<OrionCMSDocument>> orionCmsDynamicDataProvider;
    private final j<MAParkAppConfiguration> parkAppConfigurationProvider;
    private final j<ModelMapper<OrionPamPaymentConfirmedCmsInfo, OrionPamPaymentConfirmedScreenContent>> screenContentMapperProvider;

    private OrionPamPaymentConfirmedScreenContentRepository_Factory(j<o> jVar, j<MagicAccessDynamicData<OrionCMSDocument>> jVar2, j<MagicAccessDynamicData<OrionRawCmsConfiguration>> jVar3, j<MagicAccessDynamicData<OrionCMSPreArrivalCommonDocument>> jVar4, j<MagicAccessDynamicData<OrionCMSPremierCommonDocument>> jVar5, j<MagicAccessDynamicData<OrionCMSPreArrivalMediaDocument>> jVar6, j<MagicAccessDynamicData<OrionCMSPremierMediaDocument>> jVar7, j<MAParkAppConfiguration> jVar8, j<ModelMapper<OrionPamPaymentConfirmedCmsInfo, OrionPamPaymentConfirmedScreenContent>> jVar9) {
        this.crashHelperProvider = jVar;
        this.orionCmsDynamicDataProvider = jVar2;
        this.configDaoProvider = jVar3;
        this.dynamicPreArrivalDataDatasourceProvider = jVar4;
        this.dynamicPremierCommonDatasourceProvider = jVar5;
        this.dynamicPreArrivalMediaDatasourceProvider = jVar6;
        this.dynamicPremierMediaDatasourceProvider = jVar7;
        this.parkAppConfigurationProvider = jVar8;
        this.screenContentMapperProvider = jVar9;
    }

    public static OrionPamPaymentConfirmedScreenContentRepository_Factory create(j<o> jVar, j<MagicAccessDynamicData<OrionCMSDocument>> jVar2, j<MagicAccessDynamicData<OrionRawCmsConfiguration>> jVar3, j<MagicAccessDynamicData<OrionCMSPreArrivalCommonDocument>> jVar4, j<MagicAccessDynamicData<OrionCMSPremierCommonDocument>> jVar5, j<MagicAccessDynamicData<OrionCMSPreArrivalMediaDocument>> jVar6, j<MagicAccessDynamicData<OrionCMSPremierMediaDocument>> jVar7, j<MAParkAppConfiguration> jVar8, j<ModelMapper<OrionPamPaymentConfirmedCmsInfo, OrionPamPaymentConfirmedScreenContent>> jVar9) {
        return new OrionPamPaymentConfirmedScreenContentRepository_Factory(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9);
    }

    public static OrionPamPaymentConfirmedScreenContentRepository newInstance(o oVar, MagicAccessDynamicData<OrionCMSDocument> magicAccessDynamicData, MagicAccessDynamicData<OrionRawCmsConfiguration> magicAccessDynamicData2, MagicAccessDynamicData<OrionCMSPreArrivalCommonDocument> magicAccessDynamicData3, MagicAccessDynamicData<OrionCMSPremierCommonDocument> magicAccessDynamicData4, MagicAccessDynamicData<OrionCMSPreArrivalMediaDocument> magicAccessDynamicData5, MagicAccessDynamicData<OrionCMSPremierMediaDocument> magicAccessDynamicData6, MAParkAppConfiguration mAParkAppConfiguration, ModelMapper<OrionPamPaymentConfirmedCmsInfo, OrionPamPaymentConfirmedScreenContent> modelMapper) {
        return new OrionPamPaymentConfirmedScreenContentRepository(oVar, magicAccessDynamicData, magicAccessDynamicData2, magicAccessDynamicData3, magicAccessDynamicData4, magicAccessDynamicData5, magicAccessDynamicData6, mAParkAppConfiguration, modelMapper);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionPamPaymentConfirmedScreenContentRepository m533get() {
        return newInstance((o) this.crashHelperProvider.get(), (MagicAccessDynamicData) this.orionCmsDynamicDataProvider.get(), (MagicAccessDynamicData) this.configDaoProvider.get(), (MagicAccessDynamicData) this.dynamicPreArrivalDataDatasourceProvider.get(), (MagicAccessDynamicData) this.dynamicPremierCommonDatasourceProvider.get(), (MagicAccessDynamicData) this.dynamicPreArrivalMediaDatasourceProvider.get(), (MagicAccessDynamicData) this.dynamicPremierMediaDatasourceProvider.get(), (MAParkAppConfiguration) this.parkAppConfigurationProvider.get(), (ModelMapper) this.screenContentMapperProvider.get());
    }
}
