package com.disney.wdpro.dine.mvvm.common.binder;

import com.disney.wdpro.support.calendar.DisneyCalendarView;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class CalendarViewBinder_Factory implements e<CalendarViewBinder> {
    private final j<CalendarViewBinder.Configuration> configProvider;
    private final j<DisneyCalendarView.e> listenerProvider;

    private CalendarViewBinder_Factory(j<CalendarViewBinder.Configuration> jVar, j<DisneyCalendarView.e> jVar2) {
        this.configProvider = jVar;
        this.listenerProvider = jVar2;
    }

    public static CalendarViewBinder_Factory create(j<CalendarViewBinder.Configuration> jVar, j<DisneyCalendarView.e> jVar2) {
        return new CalendarViewBinder_Factory(jVar, jVar2);
    }

    public static CalendarViewBinder newInstance(CalendarViewBinder.Configuration configuration, DisneyCalendarView.e eVar) {
        return new CalendarViewBinder(configuration, eVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public CalendarViewBinder m241get() {
        return newInstance((CalendarViewBinder.Configuration) this.configProvider.get(), (DisneyCalendarView.e) this.listenerProvider.get());
    }
}
