package com.disney.wdpro.itinerary_cache.domain.interactor.transaction;

import com.disney.wdpro.service.business.ItineraryServiceCallSource;
import tk0.i;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
public class LoadItineraryItemsSyncTransaction {
    private ItineraryServiceCallSource itineraryServiceCallSource;
    private boolean loggedGuestAndFamilyPlansOnly;

    public static class Builder {
        private ItineraryServiceCallSource itineraryServiceCallSource;
        private boolean loggedGuestAndFamilyPlansOnly = true;

        public LoadItineraryItemsSyncTransaction build() {
            i.c(this.itineraryServiceCallSource, "itineraryServiceCallSource id cannot be null. If your team's name is not present on ItineraryServiceCallSource please contact Itinerary Team to add it.");
            return new LoadItineraryItemsSyncTransaction(this);
        }

        public Builder setLoggedGuestAndFamilyPlansOnly(boolean z) {
            this.loggedGuestAndFamilyPlansOnly = z;
            return this;
        }

        public Builder withServiceCallSource(ItineraryServiceCallSource itineraryServiceCallSource) {
            this.itineraryServiceCallSource = itineraryServiceCallSource;
            return this;
        }
    }

    public ItineraryServiceCallSource getItineraryServiceCallSource() {
        return this.itineraryServiceCallSource;
    }

    public boolean isLoggedGuestAndFamilyPlansOnly() {
        return this.loggedGuestAndFamilyPlansOnly;
    }

    private LoadItineraryItemsSyncTransaction(Builder builder) {
        this.loggedGuestAndFamilyPlansOnly = builder.loggedGuestAndFamilyPlansOnly;
        this.itineraryServiceCallSource = builder.itineraryServiceCallSource;
    }
}
