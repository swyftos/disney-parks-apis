package com.disney.wdpro.ticketcommerce.couchbase;

import java.io.Serializable;
import java.util.Map;

/* JADX INFO: loaded from: classes28.dex */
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

    public static class Strings implements Serializable {
        private static final long serialVersionUID = -1;
        private Map<String, DfmSection> dfm;
        private Map<String, String> hybrid;

        public Map<String, DfmSection> getDfm() {
            return this.dfm;
        }

        public Map<String, String> getHybrid() {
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
