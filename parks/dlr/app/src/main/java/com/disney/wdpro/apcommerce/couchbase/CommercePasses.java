package com.disney.wdpro.apcommerce.couchbase;

import java.io.Serializable;
import java.util.Map;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
public class CommercePasses implements Serializable {
    private static final long serialVersionUID = -1;
    private Strings strings;

    public static class Strings implements Serializable {
        private static final long serialVersionUID = -1;
        private Map<String, String> addGuest;
        private Map<String, String> admissionCalendarPaths;
        private Map<String, Object> affiliation;
        private Map<String, String> brick;
        private Map<String, String> common;
        private Map<String, String> renewalsAddOptions;
        private Map<String, Object> renewalsLanding;
        private Map<String, String> renewalsPassDetails;
        private Map<String, String> salesAddOptions;
        private Map<String, String> salesAssignGuests;
        private Map<String, Object> salesLanding;
        private Map<String, String> salesPassDetails;
        private Map<String, String> updateAge;
        private Map<String, String> upgradesAddOptions;
        private Map<String, Object> upgradesLanding;
        private Map<String, String> upgradesPassDetails;
        private Map<String, String> upgradesPassesToUpgrade;

        public Map<String, String> getAddGuest() {
            return this.addGuest;
        }

        public Map<String, String> getAdmissionCalendarPaths() {
            return this.admissionCalendarPaths;
        }

        public Map<String, Object> getAffiliation() {
            return this.affiliation;
        }

        public Map<String, String> getBrick() {
            return this.brick;
        }

        public Map<String, String> getCommon() {
            return this.common;
        }

        public Map<String, String> getRenewalsAddOptions() {
            return this.renewalsAddOptions;
        }

        public Map<String, Object> getRenewalsLanding() {
            return this.renewalsLanding;
        }

        public Map<String, String> getRenewalsPassDetails() {
            return this.renewalsPassDetails;
        }

        public Map<String, String> getSalesAddOptions() {
            return this.salesAddOptions;
        }

        public Map<String, String> getSalesAssignGuests() {
            return this.salesAssignGuests;
        }

        public Map<String, Object> getSalesLanding() {
            return this.salesLanding;
        }

        public Map<String, String> getSalesPassDetails() {
            return this.salesPassDetails;
        }

        public Map<String, String> getUpdateAge() {
            return this.updateAge;
        }

        public Map<String, String> getUpgradesAddOptions() {
            return this.upgradesAddOptions;
        }

        public Map<String, Object> getUpgradesLanding() {
            return this.upgradesLanding;
        }

        public Map<String, String> getUpgradesPassDetails() {
            return this.upgradesPassDetails;
        }

        public Map<String, String> getUpgradesPassesToUpgrade() {
            return this.upgradesPassesToUpgrade;
        }
    }

    public Strings getStrings() {
        return this.strings;
    }
}
