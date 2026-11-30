package com.disney.wdpro.dine.util;

import com.disney.wdpro.commons.config.RemoteConfiguration;
import com.disney.wdpro.dine.host.DineConfiguration;
import com.disney.wdpro.service.model.dining.BookingEnvironment;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class DownForMaintenanceContentHelper_Factory implements tk0.e<DownForMaintenanceContentHelper> {
    private final j<com.disney.wdpro.commons.utils.a> appVersionUtilsProvider;
    private final j<BookingEnvironment> bookingEnvironmentProvider;
    private final j<DineConfiguration> dineConfigurationProvider;
    private final j<RemoteConfiguration> remoteConfigurationProvider;

    private DownForMaintenanceContentHelper_Factory(j<DineConfiguration> jVar, j<RemoteConfiguration> jVar2, j<com.disney.wdpro.commons.utils.a> jVar3, j<BookingEnvironment> jVar4) {
        this.dineConfigurationProvider = jVar;
        this.remoteConfigurationProvider = jVar2;
        this.appVersionUtilsProvider = jVar3;
        this.bookingEnvironmentProvider = jVar4;
    }

    public static DownForMaintenanceContentHelper_Factory create(j<DineConfiguration> jVar, j<RemoteConfiguration> jVar2, j<com.disney.wdpro.commons.utils.a> jVar3, j<BookingEnvironment> jVar4) {
        return new DownForMaintenanceContentHelper_Factory(jVar, jVar2, jVar3, jVar4);
    }

    public static DownForMaintenanceContentHelper newInstance(DineConfiguration dineConfiguration, RemoteConfiguration remoteConfiguration, com.disney.wdpro.commons.utils.a aVar, BookingEnvironment bookingEnvironment) {
        return new DownForMaintenanceContentHelper(dineConfiguration, remoteConfiguration, aVar, bookingEnvironment);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DownForMaintenanceContentHelper m594get() {
        return newInstance((DineConfiguration) this.dineConfigurationProvider.get(), (RemoteConfiguration) this.remoteConfigurationProvider.get(), (com.disney.wdpro.commons.utils.a) this.appVersionUtilsProvider.get(), (BookingEnvironment) this.bookingEnvironmentProvider.get());
    }
}
