package com.disney.wdpro.ma.orion.ui.party.common.di;

import com.disney.wdpro.analytics.k;
import com.disney.wdpro.ma.orion.ui.errors.OrionErrorBannerMsgsDataSource;
import com.disney.wdpro.ma.orion.ui.party.confirm.v1.analytics.helpers.OrionChoosePartyAlertsAnalyticsHelper;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionPartyFragmentCommonsModule_ProvideOrionChoosePartyAlertsAnalyticsHelper$orion_ui_releaseFactory implements e<OrionChoosePartyAlertsAnalyticsHelper> {
    private final j<k> analyticsHelperProvider;
    private final j<OrionErrorBannerMsgsDataSource> bannerMessagesDataSourceProvider;
    private final OrionPartyFragmentCommonsModule module;

    private OrionPartyFragmentCommonsModule_ProvideOrionChoosePartyAlertsAnalyticsHelper$orion_ui_releaseFactory(OrionPartyFragmentCommonsModule orionPartyFragmentCommonsModule, j<k> jVar, j<OrionErrorBannerMsgsDataSource> jVar2) {
        this.module = orionPartyFragmentCommonsModule;
        this.analyticsHelperProvider = jVar;
        this.bannerMessagesDataSourceProvider = jVar2;
    }

    public static OrionPartyFragmentCommonsModule_ProvideOrionChoosePartyAlertsAnalyticsHelper$orion_ui_releaseFactory create(OrionPartyFragmentCommonsModule orionPartyFragmentCommonsModule, j<k> jVar, j<OrionErrorBannerMsgsDataSource> jVar2) {
        return new OrionPartyFragmentCommonsModule_ProvideOrionChoosePartyAlertsAnalyticsHelper$orion_ui_releaseFactory(orionPartyFragmentCommonsModule, jVar, jVar2);
    }

    public static OrionChoosePartyAlertsAnalyticsHelper provideOrionChoosePartyAlertsAnalyticsHelper$orion_ui_release(OrionPartyFragmentCommonsModule orionPartyFragmentCommonsModule, k kVar, OrionErrorBannerMsgsDataSource orionErrorBannerMsgsDataSource) {
        return (OrionChoosePartyAlertsAnalyticsHelper) i.e(orionPartyFragmentCommonsModule.provideOrionChoosePartyAlertsAnalyticsHelper$orion_ui_release(kVar, orionErrorBannerMsgsDataSource));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionChoosePartyAlertsAnalyticsHelper m656get() {
        return provideOrionChoosePartyAlertsAnalyticsHelper$orion_ui_release(this.module, (k) this.analyticsHelperProvider.get(), (OrionErrorBannerMsgsDataSource) this.bannerMessagesDataSourceProvider.get());
    }
}
