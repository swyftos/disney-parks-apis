package com.disney.wdpro.ma.orion.ui.party.confirm.v1.analytics.helpers;

import com.disney.wdpro.analytics.k;
import com.disney.wdpro.ma.orion.ui.errors.OrionErrorBannerMsgsDataSource;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionChoosePartyAlertsAnalyticsHelper_Factory implements e<OrionChoosePartyAlertsAnalyticsHelper> {
    private final j<k> analyticsHelperProvider;
    private final j<OrionErrorBannerMsgsDataSource> bannerMessagesDataSourceProvider;

    private OrionChoosePartyAlertsAnalyticsHelper_Factory(j<k> jVar, j<OrionErrorBannerMsgsDataSource> jVar2) {
        this.analyticsHelperProvider = jVar;
        this.bannerMessagesDataSourceProvider = jVar2;
    }

    public static OrionChoosePartyAlertsAnalyticsHelper_Factory create(j<k> jVar, j<OrionErrorBannerMsgsDataSource> jVar2) {
        return new OrionChoosePartyAlertsAnalyticsHelper_Factory(jVar, jVar2);
    }

    public static OrionChoosePartyAlertsAnalyticsHelper newInstance(k kVar, OrionErrorBannerMsgsDataSource orionErrorBannerMsgsDataSource) {
        return new OrionChoosePartyAlertsAnalyticsHelper(kVar, orionErrorBannerMsgsDataSource);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionChoosePartyAlertsAnalyticsHelper m673get() {
        return newInstance((k) this.analyticsHelperProvider.get(), (OrionErrorBannerMsgsDataSource) this.bannerMessagesDataSourceProvider.get());
    }
}
