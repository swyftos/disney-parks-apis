package com.disney.wdpro.secommerce.couchbase;

import java.io.Serializable;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
public class CommerceGlobal implements Serializable {
    private static final long serialVersionUID = -1;
    private Configurations config;
    private Strings strings;

    public static class Configurations implements Serializable {
        private static final long serialVersionUID = -1;
        private List<ResortId> allowedResortsList;

        public List<ResortId> getAllowedResortsList() {
            return this.allowedResortsList;
        }
    }

    public static class Dfm implements Serializable {
        private static final long serialVersionUID = -1;
        private Map<String, String> specialEvents;

        public Map<String, String> getSpecialEvents() {
            return this.specialEvents;
        }
    }

    public static class ResortId implements Serializable {
        private static final long serialVersionUID = -1;
        private String oneSource;

        public String getOneSource() {
            return this.oneSource;
        }
    }

    public static class Strings implements Serializable {
        private static final long serialVersionUID = -1;
        private Dfm dfm;

        public Dfm getDfm() {
            return this.dfm;
        }
    }

    public Configurations getConfig() {
        return this.config;
    }

    public Strings getStrings() {
        return this.strings;
    }
}
