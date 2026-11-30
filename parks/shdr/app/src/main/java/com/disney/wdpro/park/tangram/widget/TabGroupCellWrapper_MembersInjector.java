package com.disney.wdpro.park.tangram.widget;

import com.disney.wdpro.facility.dao.ScheduleDAO;
import com.disney.wdpro.support.acp.ACPUtils;
import com.disney.wdpro.support.util.SHDRTime;
import dagger.MembersInjector;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class TabGroupCellWrapper_MembersInjector implements MembersInjector {
    private final Provider<ACPUtils> acpUtilsProvider;
    private final Provider<ScheduleDAO> scheduleDAOProvider;
    private final Provider<SHDRTime> timeProvider;

    public TabGroupCellWrapper_MembersInjector(Provider<SHDRTime> provider, Provider<ACPUtils> provider2, Provider<ScheduleDAO> provider3) {
        this.timeProvider = provider;
        this.acpUtilsProvider = provider2;
        this.scheduleDAOProvider = provider3;
    }

    public static MembersInjector create(Provider<SHDRTime> provider, Provider<ACPUtils> provider2, Provider<ScheduleDAO> provider3) {
        return new TabGroupCellWrapper_MembersInjector(provider, provider2, provider3);
    }

    public static void injectAcpUtils(TabGroupCellWrapper tabGroupCellWrapper, ACPUtils aCPUtils) {
        tabGroupCellWrapper.acpUtils = aCPUtils;
    }

    public static void injectScheduleDAO(TabGroupCellWrapper tabGroupCellWrapper, ScheduleDAO scheduleDAO) {
        tabGroupCellWrapper.scheduleDAO = scheduleDAO;
    }

    public static void injectTime(TabGroupCellWrapper tabGroupCellWrapper, SHDRTime sHDRTime) {
        tabGroupCellWrapper.time = sHDRTime;
    }

    public void injectMembers(TabGroupCellWrapper tabGroupCellWrapper) {
        injectTime(tabGroupCellWrapper, this.timeProvider.get());
        injectAcpUtils(tabGroupCellWrapper, this.acpUtilsProvider.get());
        injectScheduleDAO(tabGroupCellWrapper, this.scheduleDAOProvider.get());
    }
}
