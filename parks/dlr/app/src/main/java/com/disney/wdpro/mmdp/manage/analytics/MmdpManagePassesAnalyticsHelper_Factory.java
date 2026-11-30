package com.disney.wdpro.mmdp.manage.analytics;

import com.disney.wdpro.analytics.k;
import com.disney.wdpro.ma.support.banner.datasource.BannerMessagesDataSource;
import com.disney.wdpro.mmdp.common.analytics.affiliations.MmdpDigitalPassInformationAnalyticsAffiliationsMapper;
import com.disney.wdpro.mmdp.errors.banner.MmdpUiErrors;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes20.dex */
public final class MmdpManagePassesAnalyticsHelper_Factory implements e<MmdpManagePassesAnalyticsHelper> {
    private final j<k> analyticsHelperProvider;
    private final j<BannerMessagesDataSource<MmdpUiErrors>> bannerMessagesDataSourceProvider;
    private final j<String> callingClassProvider;
    private final j<MmdpDigitalPassInformationAnalyticsAffiliationsMapper> mapAnalyticsAffiliationsProvider;

    private MmdpManagePassesAnalyticsHelper_Factory(j<String> jVar, j<MmdpDigitalPassInformationAnalyticsAffiliationsMapper> jVar2, j<BannerMessagesDataSource<MmdpUiErrors>> jVar3, j<k> jVar4) {
        this.callingClassProvider = jVar;
        this.mapAnalyticsAffiliationsProvider = jVar2;
        this.bannerMessagesDataSourceProvider = jVar3;
        this.analyticsHelperProvider = jVar4;
    }

    public static MmdpManagePassesAnalyticsHelper_Factory create(j<String> jVar, j<MmdpDigitalPassInformationAnalyticsAffiliationsMapper> jVar2, j<BannerMessagesDataSource<MmdpUiErrors>> jVar3, j<k> jVar4) {
        return new MmdpManagePassesAnalyticsHelper_Factory(jVar, jVar2, jVar3, jVar4);
    }

    public static MmdpManagePassesAnalyticsHelper newInstance(String str, MmdpDigitalPassInformationAnalyticsAffiliationsMapper mmdpDigitalPassInformationAnalyticsAffiliationsMapper, BannerMessagesDataSource<MmdpUiErrors> bannerMessagesDataSource, k kVar) {
        return new MmdpManagePassesAnalyticsHelper(str, mmdpDigitalPassInformationAnalyticsAffiliationsMapper, bannerMessagesDataSource, kVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MmdpManagePassesAnalyticsHelper m230get() {
        return newInstance((String) this.callingClassProvider.get(), (MmdpDigitalPassInformationAnalyticsAffiliationsMapper) this.mapAnalyticsAffiliationsProvider.get(), (BannerMessagesDataSource) this.bannerMessagesDataSourceProvider.get(), (k) this.analyticsHelperProvider.get());
    }
}
