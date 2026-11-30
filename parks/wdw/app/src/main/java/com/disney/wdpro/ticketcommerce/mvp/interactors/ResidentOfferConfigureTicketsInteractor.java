package com.disney.wdpro.ticketcommerce.mvp.interactors;

import com.disney.wdpro.ticketcommerce.mvp.presenters.delegates.calendar.CalendarDelegate;

/* JADX INFO: loaded from: classes28.dex */
public interface ResidentOfferConfigureTicketsInteractor {
    CalendarDelegate getCalendarDelegate(boolean z);

    boolean isCalendarShown();

    boolean isResidentOffersEnabled();
}
