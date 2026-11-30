package com.disney.wdpro.general_ticket_sales_ui.helpers;

import com.disney.wdpro.commons.config.RemoteConfiguration;
import com.disney.wdpro.commons.utils.a;
import sk0.b;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
public final class SalesConfigurationHelper_MembersInjector implements b<SalesConfigurationHelper> {
    private final j<a> appVersionUtilsProvider;
    private final j<RemoteConfiguration> remoteConfigurationProvider;

    private SalesConfigurationHelper_MembersInjector(j<RemoteConfiguration> jVar, j<a> jVar2) {
        this.remoteConfigurationProvider = jVar;
        this.appVersionUtilsProvider = jVar2;
    }

    public static b<SalesConfigurationHelper> create(j<RemoteConfiguration> jVar, j<a> jVar2) {
        return new SalesConfigurationHelper_MembersInjector(jVar, jVar2);
    }

    public static void injectAppVersionUtils(SalesConfigurationHelper salesConfigurationHelper, a aVar) {
        salesConfigurationHelper.appVersionUtils = aVar;
    }

    public static void injectRemoteConfiguration(SalesConfigurationHelper salesConfigurationHelper, RemoteConfiguration remoteConfiguration) {
        salesConfigurationHelper.remoteConfiguration = remoteConfiguration;
    }

    public void injectMembers(SalesConfigurationHelper salesConfigurationHelper) {
        injectRemoteConfiguration(salesConfigurationHelper, (RemoteConfiguration) this.remoteConfigurationProvider.get());
        injectAppVersionUtils(salesConfigurationHelper, (a) this.appVersionUtilsProvider.get());
    }
}
