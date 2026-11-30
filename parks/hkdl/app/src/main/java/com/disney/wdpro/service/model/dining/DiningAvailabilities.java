package com.disney.wdpro.service.model.dining;

import com.google.common.collect.j0;
import java.io.Serializable;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
public class DiningAvailabilities implements Serializable {
    private static final long serialVersionUID = 1;
    private List<DiningAvailability> available;
    private List<DiningAvailability> toCall;
    private List<DiningAvailability> unavailable;

    public static class DiningAvailability implements Serializable {
        private static final long serialVersionUID = 1;
        private String id;
        private List<Product> products = Collections.EMPTY_LIST;

        public List<Product> getAvailabilities() {
            return this.products;
        }

        public String getId() {
            return this.id;
        }

        public boolean hasBookingAvailability() {
            return !this.products.isEmpty();
        }
    }

    public static class Offer implements Serializable {
        private static final long serialVersionUID = 1;
        private String offer;
        private String time;

        public String getOffer() {
            return this.offer;
        }

        public String getTime() {
            return this.time;
        }
    }

    public static class Product implements Serializable {
        private static final long serialVersionUID = 1;
        private String id;
        private List<Offer> offers = Collections.EMPTY_LIST;

        public String getId() {
            return this.id;
        }

        public List<Offer> getOffers() {
            return j0.q(this.offers);
        }
    }

    public List<DiningAvailability> getAvailable() {
        return this.available;
    }

    public List<DiningAvailability> getToCall() {
        return this.toCall;
    }

    public List<DiningAvailability> getUnavailable() {
        return this.unavailable;
    }
}
