package com.disney.wdpro.ticketsandpasses.di;

import com.disney.wdpro.ticketsandpasses.ui.managers.CalendarDataManager;
import com.disney.wdpro.ticketsandpasses.ui.managers.CalendarDataManagerImpl;
import jm0.j;

/* JADX INFO: loaded from: classes28.dex */
public final class TicketsAndPassesModule_ProvideCalendarDataManagerFactory implements jm0.e<CalendarDataManager> {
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
        return (CalendarDataManager) jm0.i.e(ticketsAndPassesModule.provideCalendarDataManager(calendarDataManagerImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public CalendarDataManager m140get() {
        return provideCalendarDataManager(this.module, (CalendarDataManagerImpl) this.calendarDataManagerProvider.get());
    }
}
