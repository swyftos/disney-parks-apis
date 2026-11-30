package com.disney.wdpro.general_ticket_sales_ui.helpers;

import com.disney.wdpro.commons.config.RemoteConfiguration;
import com.disney.wdpro.commons.utils.a;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
public final class SalesConfigurationHelper_Factory implements e<SalesConfigurationHelper> {
    private final j<a> appVersionUtilsProvider;
    private final j<RemoteConfiguration> remoteConfigurationProvider;

    private SalesConfigurationHelper_Factory(j<RemoteConfiguration> jVar, j<a> jVar2) {
        this.remoteConfigurationProvider = jVar;
        this.appVersionUtilsProvider = jVar2;
    }

    public static SalesConfigurationHelper_Factory create(j<RemoteConfiguration> jVar, j<a> jVar2) {
        return new SalesConfigurationHelper_Factory(jVar, jVar2);
    }

    public static SalesConfigurationHelper newInstance() {
        return new SalesConfigurationHelper();
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public SalesConfigurationHelper m20get() {
        SalesConfigurationHelper salesConfigurationHelperNewInstance = newInstance();
        SalesConfigurationHelper_MembersInjector.injectRemoteConfiguration(salesConfigurationHelperNewInstance, (RemoteConfiguration) this.remoteConfigurationProvider.get());
        SalesConfigurationHelper_MembersInjector.injectAppVersionUtils(salesConfigurationHelperNewInstance, (a) this.appVersionUtilsProvider.get());
        return salesConfigurationHelperNewInstance;
    }
}
