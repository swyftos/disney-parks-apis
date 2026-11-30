package com.disney.wdpro.ticketcommerce.ui.managers;

import com.disney.wdpro.commons.config.RemoteConfiguration;
import jm0.e;
import jm0.j;

/* JADX INFO: loaded from: classes28.dex */
public final class TicketModsUpgradesDataManagerImpl_Factory implements e<TicketModsUpgradesDataManagerImpl> {
    private final j<com.disney.wdpro.commons.utils.a> appVersionUtilsProvider;
    private final j<ParkHoursScheduleRepository> parkHoursScheduleRepositoryProvider;
    private final j<RemoteConfiguration> remoteConfigurationProvider;

    private TicketModsUpgradesDataManagerImpl_Factory(j<RemoteConfiguration> jVar, j<com.disney.wdpro.commons.utils.a> jVar2, j<ParkHoursScheduleRepository> jVar3) {
        this.remoteConfigurationProvider = jVar;
        this.appVersionUtilsProvider = jVar2;
        this.parkHoursScheduleRepositoryProvider = jVar3;
    }

    public static TicketModsUpgradesDataManagerImpl_Factory create(j<RemoteConfiguration> jVar, j<com.disney.wdpro.commons.utils.a> jVar2, j<ParkHoursScheduleRepository> jVar3) {
        return new TicketModsUpgradesDataManagerImpl_Factory(jVar, jVar2, jVar3);
    }

    public static TicketModsUpgradesDataManagerImpl newInstance(RemoteConfiguration remoteConfiguration, com.disney.wdpro.commons.utils.a aVar, ParkHoursScheduleRepository parkHoursScheduleRepository) {
        return new TicketModsUpgradesDataManagerImpl(remoteConfiguration, aVar, parkHoursScheduleRepository);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public TicketModsUpgradesDataManagerImpl m133get() {
        return newInstance((RemoteConfiguration) this.remoteConfigurationProvider.get(), (com.disney.wdpro.commons.utils.a) this.appVersionUtilsProvider.get(), (ParkHoursScheduleRepository) this.parkHoursScheduleRepositoryProvider.get());
    }
}
