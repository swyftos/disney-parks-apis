package com.disney.wdpro.apcommerce.couchbase;

import java.io.Serializable;
import java.util.Map;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
public class CommerceGlobal implements Serializable {
    private static final long serialVersionUID = -1;
    private Config config;
    private Strings strings;

    public static class Config implements Serializable {
        private static final long serialVersionUID = -1;
        private Map<String, String> minAppVersions;

        public Map<String, String> getMinAppVersions() {
            return this.minAppVersions;
        }
    }

    public static class DfmSection implements Serializable {
        private static final long serialVersionUID = -1;
        private String buttonText;
        private String icon;
        private String message;
        private String title;
        private String url;

        public String getButtonText() {
            return this.buttonText;
        }

        public String getIcon() {
            return this.icon;
        }

        public String getMessage() {
            return this.message;
        }

        public String getTitle() {
            return this.title;
        }

        public String getUrl() {
            return this.url;
        }

        public void setButtonText(String str) {
            this.buttonText = str;
        }

        public void setIcon(String str) {
            this.icon = str;
        }

        public void setMessage(String str) {
            this.message = str;
        }

        public void setTitle(String str) {
            this.title = str;
        }

        public void setUrl(String str) {
            this.url = str;
        }
    }

    public static class ReservationTransferScreen implements Serializable {
        private static final long serialVersionUID = -1;
        private String button;
        private String description;
        private String helpDeskNumber;
        private String helpPhoneNumberLink;
        private String navigationTitle;

        public String getButton() {
            return this.button;
        }

        public String getDescription() {
            return this.description;
        }

        public String getHelpDeskNumber() {
            return this.helpDeskNumber;
        }

        public String getHelpPhoneNumberLink() {
            return this.helpPhoneNumberLink;
        }

        public String getNavigationTitle() {
            return this.navigationTitle;
        }

        public void setButton(String str) {
            this.button = str;
        }

        public void setDescription(String str) {
            this.description = str;
        }

        public void setHelpDeskNumber(String str) {
            this.helpDeskNumber = str;
        }

        public void setHelpPhoneNumberLink(String str) {
            this.helpPhoneNumberLink = str;
        }

        public void setNavigationTitle(String str) {
            this.navigationTitle = str;
        }
    }

    public static class Strings implements Serializable {
        private static final long serialVersionUID = -1;
        private Map<String, String> admissionCalendarPaths;
        private Map<String, DfmSection> dfm;
        private ReservationTransferScreen reservationTransferScreen;

        public Map<String, String> getAdmissionCalendarPaths() {
            return this.admissionCalendarPaths;
        }

        public Map<String, DfmSection> getDfm() {
            return this.dfm;
        }

        public ReservationTransferScreen getReservationTransferScreen() {
            return this.reservationTransferScreen;
        }
    }

    public Config getConfig() {
        return this.config;
    }

    public Strings getStrings() {
        return this.strings;
    }
}
