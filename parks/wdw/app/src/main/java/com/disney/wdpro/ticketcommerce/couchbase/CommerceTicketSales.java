package com.disney.wdpro.ticketcommerce.couchbase;

import java.io.Serializable;
import java.util.Map;

/* JADX INFO: loaded from: classes28.dex */
public class CommerceTicketSales implements Serializable {
    private static final long serialVersionUID = -1;
    private Strings strings;

    public static class Strings implements Serializable {
        private static final long serialVersionUID = -1;
        private Map<String, String> importantInfoAlert;
        private Map<String, String> lowestRate;
        private Map<String, String> priceSummary;
        private Map<String, String> selectDate;
        private Map<String, String> selectNumberOfDays;
        private Map<String, String> selectParty;
        private Map<String, String> selectTicketType;
        private Map<String, String> serviceErrors;
        private Map<String, String> ticketDetails;
        private Map<String, String> ticketTypeDetailsMap;
        private Map<String, String> ticketTypeTitleMap;
        private Map<String, Object> urls;

        public Map<String, String> getImportantInfoAlert() {
            return this.importantInfoAlert;
        }

        public Map<String, String> getLowestRate() {
            return this.lowestRate;
        }

        public Map<String, String> getPriceSummary() {
            return this.priceSummary;
        }

        public Map<String, String> getSelectDate() {
            return this.selectDate;
        }

        public Map<String, String> getSelectNumberOfDays() {
            return this.selectNumberOfDays;
        }

        public Map<String, String> getSelectParty() {
            return this.selectParty;
        }

        public Map<String, String> getSelectTicketType() {
            return this.selectTicketType;
        }

        public Map<String, String> getServiceErrors() {
            return this.serviceErrors;
        }

        public Map<String, String> getTicketDetails() {
            return this.ticketDetails;
        }

        public Map<String, String> getTicketTypeDetailsMap() {
            return this.ticketTypeDetailsMap;
        }

        public Map<String, String> getTicketTypeTitleMap() {
            return this.ticketTypeTitleMap;
        }

        public Map<String, Object> getUrls() {
            return this.urls;
        }
    }

    public Strings getStrings() {
        return this.strings;
    }
}
