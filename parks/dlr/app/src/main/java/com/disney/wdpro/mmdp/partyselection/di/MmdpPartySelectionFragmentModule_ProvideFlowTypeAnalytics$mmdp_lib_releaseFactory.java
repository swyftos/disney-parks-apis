package com.disney.wdpro.mmdp.partyselection.di;

import com.disney.wdpro.analytics.k;
import com.disney.wdpro.ma.support.banner.datasource.BannerMessagesDataSource;
import com.disney.wdpro.mmdp.common.analytics.affiliations.MmdpAnalyticsAffiliationsMapper;
import com.disney.wdpro.mmdp.common.mapper.MmdpUiPassToAnalyticsPassMapper;
import com.disney.wdpro.mmdp.errors.banner.MmdpUiErrors;
import com.disney.wdpro.mmdp.partyselection.analytics.MmdpPartySelectionAnalyticsHelper;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes20.dex */
public final class MmdpPartySelectionFragmentModule_ProvideFlowTypeAnalytics$mmdp_lib_releaseFactory implements e<MmdpPartySelectionAnalyticsHelper> {
    private final j<k> analyticsHelperProvider;
    private final j<MmdpUiPassToAnalyticsPassMapper> analyticsPassMapperProvider;
    private final j<BannerMessagesDataSource<MmdpUiErrors>> bannerMessagesDataSourceProvider;
    private final j<String> callingClassProvider;
    private final j<MmdpAnalyticsAffiliationsMapper> mapAnalyticsAffiliationsProvider;
    private final MmdpPartySelectionFragmentModule module;

    private MmdpPartySelectionFragmentModule_ProvideFlowTypeAnalytics$mmdp_lib_releaseFactory(MmdpPartySelectionFragmentModule mmdpPartySelectionFragmentModule, j<String> jVar, j<MmdpAnalyticsAffiliationsMapper> jVar2, j<BannerMessagesDataSource<MmdpUiErrors>> jVar3, j<k> jVar4, j<MmdpUiPassToAnalyticsPassMapper> jVar5) {
        this.module = mmdpPartySelectionFragmentModule;
        this.callingClassProvider = jVar;
        this.mapAnalyticsAffiliationsProvider = jVar2;
        this.bannerMessagesDataSourceProvider = jVar3;
        this.analyticsHelperProvider = jVar4;
        this.analyticsPassMapperProvider = jVar5;
    }

    public static MmdpPartySelectionFragmentModule_ProvideFlowTypeAnalytics$mmdp_lib_releaseFactory create(MmdpPartySelectionFragmentModule mmdpPartySelectionFragmentModule, j<String> jVar, j<MmdpAnalyticsAffiliationsMapper> jVar2, j<BannerMessagesDataSource<MmdpUiErrors>> jVar3, j<k> jVar4, j<MmdpUiPassToAnalyticsPassMapper> jVar5) {
        return new MmdpPartySelectionFragmentModule_ProvideFlowTypeAnalytics$mmdp_lib_releaseFactory(mmdpPartySelectionFragmentModule, jVar, jVar2, jVar3, jVar4, jVar5);
    }

    public static MmdpPartySelectionAnalyticsHelper provideFlowTypeAnalytics$mmdp_lib_release(MmdpPartySelectionFragmentModule mmdpPartySelectionFragmentModule, String str, MmdpAnalyticsAffiliationsMapper mmdpAnalyticsAffiliationsMapper, BannerMessagesDataSource<MmdpUiErrors> bannerMessagesDataSource, k kVar, MmdpUiPassToAnalyticsPassMapper mmdpUiPassToAnalyticsPassMapper) {
        return (MmdpPartySelectionAnalyticsHelper) i.e(mmdpPartySelectionFragmentModule.provideFlowTypeAnalytics$mmdp_lib_release(str, mmdpAnalyticsAffiliationsMapper, bannerMessagesDataSource, kVar, mmdpUiPassToAnalyticsPassMapper));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MmdpPartySelectionAnalyticsHelper m264get() {
        return provideFlowTypeAnalytics$mmdp_lib_release(this.module, (String) this.callingClassProvider.get(), (MmdpAnalyticsAffiliationsMapper) this.mapAnalyticsAffiliationsProvider.get(), (BannerMessagesDataSource) this.bannerMessagesDataSourceProvider.get(), (k) this.analyticsHelperProvider.get(), (MmdpUiPassToAnalyticsPassMapper) this.analyticsPassMapperProvider.get());
    }
}
