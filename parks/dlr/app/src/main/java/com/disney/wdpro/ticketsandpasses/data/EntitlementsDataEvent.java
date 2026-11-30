package com.disney.wdpro.ticketsandpasses.data;

import com.disney.wdpro.ticketsandpasses.data.entitlements.features.Entitlement;
import com.disney.wdpro.ticketsandpasses.service.model.evas.ListOfEntitlementsResponse;
import com.google.common.collect.v0;
import java.io.Serializable;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes27.dex */
public class EntitlementsDataEvent implements Serializable {
    private final transient CalendarData calendarData;
    private final boolean containsCalendars;
    private final v0<Entitlement> entitlements;
    private final Throwable error;
    private final boolean hideErrorBanner;
    private final boolean isContentComplete;
    private final boolean isEmptyAccount;
    private final boolean isOfflineCopy;
    private final ListOfEntitlementsResponse listOfEntitlementsResponse;
    private final Long offlineCopyTimeStamp;

    public static class Builder {
        private transient CalendarData calendarData;
        private boolean containsCalendars;
        private v0<Entitlement> entitlements;
        private Throwable error;
        private boolean hideErrorBanner;
        private boolean isContentComplete;
        private boolean isEmptyAccount;
        private boolean isOfflineCopy = false;
        private ListOfEntitlementsResponse listOfEntitlementsResponse;
        private Long offlineCopyTimeStamp;

        public EntitlementsDataEvent build() {
            return new EntitlementsDataEvent(this);
        }

        public Builder setCalendarData(CalendarData calendarData) {
            this.calendarData = calendarData;
            return this;
        }

        public Builder setContainsCalendars(boolean z) {
            this.containsCalendars = z;
            return this;
        }

        public Builder setEntitlements(List<Entitlement> list) {
            this.entitlements = v0.r(list);
            return this;
        }

        public Builder setError(Throwable th) {
            this.error = th;
            return this;
        }

        public Builder setHideErrorBanner(boolean z) {
            this.hideErrorBanner = z;
            return this;
        }

        public Builder setIsContentComplete(boolean z) {
            this.isContentComplete = z;
            return this;
        }

        public Builder setIsEmptyAccount(boolean z) {
            this.isEmptyAccount = z;
            return this;
        }

        public Builder setIsOfflineCopy(boolean z) {
            this.isOfflineCopy = z;
            return this;
        }

        public Builder setListOfEntitlementsResponse(ListOfEntitlementsResponse listOfEntitlementsResponse) {
            this.listOfEntitlementsResponse = listOfEntitlementsResponse;
            return this;
        }

        public Builder setOfflineCopyStamp(Long l) {
            this.offlineCopyTimeStamp = l;
            return this;
        }
    }

    public EntitlementsDataEvent(Builder builder) {
        this.isContentComplete = builder.isContentComplete;
        this.isEmptyAccount = builder.isEmptyAccount;
        this.calendarData = builder.calendarData;
        this.containsCalendars = builder.containsCalendars;
        this.entitlements = builder.entitlements;
        this.isOfflineCopy = builder.isOfflineCopy;
        this.offlineCopyTimeStamp = builder.offlineCopyTimeStamp;
        this.error = builder.error;
        this.hideErrorBanner = builder.hideErrorBanner;
        this.listOfEntitlementsResponse = builder.listOfEntitlementsResponse;
    }

    public boolean containsCalendars() {
        return this.containsCalendars;
    }

    public EntitlementsDataEvent createEventFromFailedResponse(EntitlementsDataEvent entitlementsDataEvent) {
        Builder isContentComplete = new Builder().setEntitlements(entitlementsDataEvent.entitlements).setCalendarData(this.calendarData).setContainsCalendars(entitlementsDataEvent.containsCalendars).setError(this.error).setIsOfflineCopy(true).setOfflineCopyStamp(entitlementsDataEvent.offlineCopyTimeStamp).setIsContentComplete(entitlementsDataEvent.isContentComplete);
        ListOfEntitlementsResponse listOfEntitlementsResponse = entitlementsDataEvent.listOfEntitlementsResponse;
        return isContentComplete.setListOfEntitlementsResponse(listOfEntitlementsResponse == null ? null : new ListOfEntitlementsResponse(listOfEntitlementsResponse)).build();
    }

    public EntitlementsDataEvent createOfflineCopy() {
        Builder hideErrorBanner = new Builder().setEntitlements(this.entitlements).setCalendarData(this.calendarData).setContainsCalendars(this.containsCalendars).setError(this.error).setIsOfflineCopy(true).setOfflineCopyStamp(Long.valueOf(System.currentTimeMillis())).setIsContentComplete(this.isContentComplete).setHideErrorBanner(true);
        ListOfEntitlementsResponse listOfEntitlementsResponse = this.listOfEntitlementsResponse;
        return hideErrorBanner.setListOfEntitlementsResponse(listOfEntitlementsResponse == null ? null : new ListOfEntitlementsResponse(listOfEntitlementsResponse)).build();
    }

    public CalendarData getCalendarData() {
        return this.calendarData;
    }

    public List<Entitlement> getEntitlements() {
        return this.entitlements;
    }

    public Throwable getError() {
        return this.error;
    }

    public ListOfEntitlementsResponse getListOfEntitlementsResponse() {
        return this.listOfEntitlementsResponse;
    }

    public Long getOfflineCopyTimeStamp() {
        return this.offlineCopyTimeStamp;
    }

    public boolean isContentComplete() {
        return this.isContentComplete;
    }

    public boolean isEmptyAccount() {
        return this.isEmptyAccount;
    }

    public boolean isHideErrorBanner() {
        return this.hideErrorBanner;
    }

    public boolean isOfflineCopy() {
        return this.isOfflineCopy;
    }

    public boolean isSuccess() {
        return this.error == null;
    }
}
