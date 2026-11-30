package com.disney.wdpro.dine.mvvm.specialrequests.adapter;

import com.disney.wdpro.dine.mvvm.booking.confirm.review.resource.BookingConfirmResourceWrapper;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class AccessibilityRequestsDA_Factory implements tk0.e<AccessibilityRequestsDA> {
    private final j<AccessibilityRequestsDA.ActionsListener> actionsListenerProvider;
    private final j<BookingConfirmResourceWrapper> confirmResourceWrapperProvider;

    private AccessibilityRequestsDA_Factory(j<AccessibilityRequestsDA.ActionsListener> jVar, j<BookingConfirmResourceWrapper> jVar2) {
        this.actionsListenerProvider = jVar;
        this.confirmResourceWrapperProvider = jVar2;
    }

    public static AccessibilityRequestsDA_Factory create(j<AccessibilityRequestsDA.ActionsListener> jVar, j<BookingConfirmResourceWrapper> jVar2) {
        return new AccessibilityRequestsDA_Factory(jVar, jVar2);
    }

    public static AccessibilityRequestsDA newInstance(AccessibilityRequestsDA.ActionsListener actionsListener, BookingConfirmResourceWrapper bookingConfirmResourceWrapper) {
        return new AccessibilityRequestsDA(actionsListener, bookingConfirmResourceWrapper);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public AccessibilityRequestsDA m444get() {
        return newInstance((AccessibilityRequestsDA.ActionsListener) this.actionsListenerProvider.get(), (BookingConfirmResourceWrapper) this.confirmResourceWrapperProvider.get());
    }
}
