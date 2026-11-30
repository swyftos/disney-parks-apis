package com.disney.wdpro.commercecheckout.ui.couchbase;

import java.io.Serializable;
import java.util.Map;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public class PricingModal implements Serializable {
    private static final long serialVersionUID = 1;
    private Strings strings;

    public static class Strings implements Serializable {
        private static final long serialVersionUID = 1;
        private Map<String, String> apNativeDefaultItemBody;
        private Map<String, String> apNativeModalBody;
        private Map<String, String> modsNativeDefaultItemBody;
        private Map<String, String> modsNativeModalBody;

        public Map<String, String> getApNativeDefaultItemBody() {
            return this.apNativeDefaultItemBody;
        }

        public Map<String, String> getApNativeModalBody() {
            return this.apNativeModalBody;
        }

        public Map<String, String> getModsNativeDefaultItemBody() {
            return this.modsNativeDefaultItemBody;
        }

        public Map<String, String> getModsNativeModalBody() {
            return this.modsNativeModalBody;
        }
    }

    public Strings getStrings() {
        return this.strings;
    }
}
