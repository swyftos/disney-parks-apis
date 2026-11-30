package com.disney.wdpro.ticketsandpasses.di;

import com.disney.wdpro.ticketsandpasses.ui.managers.CalendarDataManager;
import com.disney.wdpro.ticketsandpasses.ui.managers.CalendarDataManagerImpl;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes27.dex */
public final class TicketsAndPassesModule_ProvideCalendarDataManagerFactory implements tk0.e<CalendarDataManager> {
    private final j<CalendarDataManagerImpl> calendarDataManagerProvider;
    private final TicketsAndPassesModule module;

    private TicketsAndPassesModule_ProvideCalendarDataManagerFactory(TicketsAndPassesModule ticketsAndPassesModule, j<CalendarDataManagerImpl> jVar) {
        this.module = ticketsAndPassesModule;
        this.calendarDataManagerProvider = jVar;
    }

    public static TicketsAndPassesModule_ProvideCalendarDataManagerFactory create(TicketsAndPassesModule ticketsAndPassesModule, j<CalendarDataManagerImpl> jVar) {
        return new TicketsAndPassesModule_ProvideCalendarDataManagerFactory(ticketsAndPassesModule, jVar);
    }

    public static CalendarDataManager provideCalendarDataManager(TicketsAndPassesModule ticketsAndPassesModule, CalendarDataManagerImpl calendarDataManagerImpl) {
        return (CalendarDataManager) tk0.i.e(ticketsAndPassesModule.provideCalendarDataManager(calendarDataManagerImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public CalendarDataManager m21get() {
        return provideCalendarDataManager(this.module, (CalendarDataManagerImpl) this.calendarDataManagerProvider.get());
    }
}
