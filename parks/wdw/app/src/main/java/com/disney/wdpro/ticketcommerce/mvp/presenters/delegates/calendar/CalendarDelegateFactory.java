package com.disney.wdpro.ticketcommerce.mvp.presenters.delegates.calendar;

import javax.inject.Inject;

/* JADX INFO: loaded from: classes28.dex */
public class CalendarDelegateFactory {
    private CalendarDelegateImpl calendarDelegate;
    private CalendarFlexDelegateImpl calendarFlexDelegate;

    @Inject
    public CalendarDelegateFactory(CalendarDelegateImpl calendarDelegateImpl, CalendarFlexDelegateImpl calendarFlexDelegateImpl) {
        this.calendarDelegate = calendarDelegateImpl;
        this.calendarFlexDelegate = calendarFlexDelegateImpl;
    }

    public CalendarDelegate getCalendarDelegate(boolean z) {
        return z ? this.calendarDelegate : this.calendarFlexDelegate;
    }
}
