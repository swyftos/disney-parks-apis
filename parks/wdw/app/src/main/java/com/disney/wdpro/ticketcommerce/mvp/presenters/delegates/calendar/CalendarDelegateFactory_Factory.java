package com.disney.wdpro.ticketcommerce.mvp.presenters.delegates.calendar;

import jm0.e;
import jm0.j;

/* JADX INFO: loaded from: classes28.dex */
public final class CalendarDelegateFactory_Factory implements e<CalendarDelegateFactory> {
    private final j<CalendarDelegateImpl> calendarDelegateProvider;
    private final j<CalendarFlexDelegateImpl> calendarFlexDelegateProvider;

    private CalendarDelegateFactory_Factory(j<CalendarDelegateImpl> jVar, j<CalendarFlexDelegateImpl> jVar2) {
        this.calendarDelegateProvider = jVar;
        this.calendarFlexDelegateProvider = jVar2;
    }

    public static CalendarDelegateFactory_Factory create(j<CalendarDelegateImpl> jVar, j<CalendarFlexDelegateImpl> jVar2) {
        return new CalendarDelegateFactory_Factory(jVar, jVar2);
    }

    public static CalendarDelegateFactory newInstance(CalendarDelegateImpl calendarDelegateImpl, CalendarFlexDelegateImpl calendarFlexDelegateImpl) {
        return new CalendarDelegateFactory(calendarDelegateImpl, calendarFlexDelegateImpl);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public CalendarDelegateFactory m73get() {
        return newInstance((CalendarDelegateImpl) this.calendarDelegateProvider.get(), (CalendarFlexDelegateImpl) this.calendarFlexDelegateProvider.get());
    }
}
