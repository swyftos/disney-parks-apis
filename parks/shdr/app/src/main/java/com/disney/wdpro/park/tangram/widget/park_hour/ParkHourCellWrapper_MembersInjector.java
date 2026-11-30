package com.disney.wdpro.park.tangram.widget.park_hour;

import com.disney.wdpro.facility.dao.ScheduleDAO;
import com.disney.wdpro.support.acp.ACPUtils;
import com.disney.wdpro.support.util.SHDRTime;
import dagger.MembersInjector;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class ParkHourCellWrapper_MembersInjector implements MembersInjector {
    private final Provider<ACPUtils> acpUtilsProvider;
    private final Provider<ScheduleDAO> scheduleDAOProvider;
    private final Provider<SHDRTime> timeProvider;

    public ParkHourCellWrapper_MembersInjector(Provider<SHDRTime> provider, Provider<ACPUtils> provider2, Provider<ScheduleDAO> provider3) {
        this.timeProvider = provider;
        this.acpUtilsProvider = provider2;
        this.scheduleDAOProvider = provider3;
    }

    public static MembersInjector create(Provider<SHDRTime> provider, Provider<ACPUtils> provider2, Provider<ScheduleDAO> provider3) {
        return new ParkHourCellWrapper_MembersInjector(provider, provider2, provider3);
    }

    public static void injectAcpUtils(ParkHourCellWrapper parkHourCellWrapper, ACPUtils aCPUtils) {
        parkHourCellWrapper.acpUtils = aCPUtils;
    }

    public static void injectScheduleDAO(ParkHourCellWrapper parkHourCellWrapper, ScheduleDAO scheduleDAO) {
        parkHourCellWrapper.scheduleDAO = scheduleDAO;
    }

    public static void injectTime(ParkHourCellWrapper parkHourCellWrapper, SHDRTime sHDRTime) {
        parkHourCellWrapper.time = sHDRTime;
    }

    public void injectMembers(ParkHourCellWrapper parkHourCellWrapper) {
        injectTime(parkHourCellWrapper, this.timeProvider.get());
        injectAcpUtils(parkHourCellWrapper, this.acpUtilsProvider.get());
        injectScheduleDAO(parkHourCellWrapper, this.scheduleDAOProvider.get());
    }
}
