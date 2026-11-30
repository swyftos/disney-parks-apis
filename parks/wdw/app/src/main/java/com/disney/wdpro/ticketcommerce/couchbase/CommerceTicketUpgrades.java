package com.disney.wdpro.ticketcommerce.couchbase;

import java.io.Serializable;
import java.util.Map;

/* JADX INFO: loaded from: classes28.dex */
public class CommerceTicketUpgrades implements Serializable {
    private static final long serialVersionUID = -1;
    private Strings strings;

    public static class Strings implements Serializable {
        private static final long serialVersionUID = -1;
        private Map<String, String> blockoutConfiguration;
        private Map<String, String> changeDate;
        private Map<String, Object> changeGeniePlus;
        private Map<String, String> changeNumOfDays;
        private Map<String, String> changeOffer;
        private Map<String, String> changeThemePark;
        private Map<String, Object> changeTicketType;
        private Map<String, String> confirmPurchase;
        private Map<String, String> confirmation;
        private Map<String, String> daysRemaining;
        private Map<String, String> hub;
        private Map<String, String> partySelect;
        private Map<String, String> validityDates;
        private Map<String, String> willCall;

        public Map<String, String> getBlockoutConfiguration() {
            return this.blockoutConfiguration;
        }

        public Map<String, String> getChangeDate() {
            return this.changeDate;
        }

        public Map<String, Object> getChangeGeniePlus() {
            return this.changeGeniePlus;
        }

        public Map<String, String> getChangeNumOfDays() {
            return this.changeNumOfDays;
        }

        public Map<String, String> getChangeOffer() {
            return this.changeOffer;
        }

        public Map<String, String> getChangeThemePark() {
            return this.changeThemePark;
        }

        public Map<String, Object> getChangeTicketType() {
            return this.changeTicketType;
        }

        public Map<String, String> getConfirmPurchase() {
            return this.confirmPurchase;
        }

        public Map<String, String> getConfirmation() {
            return this.confirmation;
        }

        public Map<String, String> getDaysRemaining() {
            return this.daysRemaining;
        }

        public Map<String, String> getHub() {
            return this.hub;
        }

        public Map<String, String> getPartySelect() {
            return this.partySelect;
        }

        public Map<String, String> getValidityDates() {
            return this.validityDates;
        }

        public Map<String, String> getWillCall() {
            return this.willCall;
        }
    }

    public Strings getStrings() {
        return this.strings;
    }
}
