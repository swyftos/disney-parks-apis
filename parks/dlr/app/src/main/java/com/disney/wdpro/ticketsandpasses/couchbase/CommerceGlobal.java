package com.disney.wdpro.ticketsandpasses.couchbase;

import java.io.Serializable;
import java.util.Map;

/* JADX INFO: loaded from: dlr-dex\classes27.dex */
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

    public static class Strings implements Serializable {
        private static final long serialVersionUID = -1;
        private Map<String, String> admissionCalendarPaths;
        private Hybrid hybrid;

        public static class Hybrid implements Serializable {
            private static final long serialVersionUID = -1;
            private String noInternetErrorMessage;

            public String getNoInternetErrorMessage() {
                return this.noInternetErrorMessage;
            }
        }

        public Map<String, String> getAdmissionCalendarPaths() {
            return this.admissionCalendarPaths;
        }

        public Hybrid getHybrid() {
            return this.hybrid;
        }
    }

    public Config getConfig() {
        return this.config;
    }

    public Strings getStrings() {
        return this.strings;
    }
}
