package com.disney.wdpro.opp.dine.activity;

import com.disney.wdpro.opp.dine.common.OppNavigationConfig;
import com.disney.wdpro.opp.dine.util.OppAnalyticsHelper;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OppDeepLinkDispatcherActivity_MembersInjector implements sk0.b<OppDeepLinkDispatcherActivity> {
    private final j<OppAnalyticsHelper> oppAnalyticsHelperProvider;
    private final j<OppNavigationConfig> oppNavigationConfigProvider;

    private OppDeepLinkDispatcherActivity_MembersInjector(j<OppNavigationConfig> jVar, j<OppAnalyticsHelper> jVar2) {
        this.oppNavigationConfigProvider = jVar;
        this.oppAnalyticsHelperProvider = jVar2;
    }

    public static sk0.b<OppDeepLinkDispatcherActivity> create(j<OppNavigationConfig> jVar, j<OppAnalyticsHelper> jVar2) {
        return new OppDeepLinkDispatcherActivity_MembersInjector(jVar, jVar2);
    }

    public static void injectOppAnalyticsHelper(OppDeepLinkDispatcherActivity oppDeepLinkDispatcherActivity, OppAnalyticsHelper oppAnalyticsHelper) {
        oppDeepLinkDispatcherActivity.oppAnalyticsHelper = oppAnalyticsHelper;
    }

    public static void injectOppNavigationConfig(OppDeepLinkDispatcherActivity oppDeepLinkDispatcherActivity, OppNavigationConfig oppNavigationConfig) {
        oppDeepLinkDispatcherActivity.oppNavigationConfig = oppNavigationConfig;
    }

    public void injectMembers(OppDeepLinkDispatcherActivity oppDeepLinkDispatcherActivity) {
        injectOppNavigationConfig(oppDeepLinkDispatcherActivity, (OppNavigationConfig) this.oppNavigationConfigProvider.get());
        injectOppAnalyticsHelper(oppDeepLinkDispatcherActivity, (OppAnalyticsHelper) this.oppAnalyticsHelperProvider.get());
    }
}
