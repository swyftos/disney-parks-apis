package com.adobe.marketing.mobile.edge.consent;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
final class ConsentConstants {
    static final String EXTENSION_NAME = "com.adobe.edge.consent";
    static final String EXTENSION_VERSION = "3.0.3";
    static final String FRIENDLY_NAME = "Consent";
    static final String LOG_TAG = "Consent";

    private ConsentConstants() {
    }

    static final class Defaults {
        static final long IGNORE_CONSENT_UPDATE_INTERVAL_MS = 1000;

        Defaults() {
        }
    }

    static final class EventDataKey {
        static final String COLLECT = "collect";
        static final String COLLECT_CONSENT_RESYNC_REQUIRED = "collectConsentResyncRequired";
        static final String CONSENTS = "consents";
        static final String METADATA = "metadata";
        static final String NO = "n";
        static final String PAYLOAD = "payload";
        static final String PENDING = "p";
        static final String TIME = "time";
        static final String VAL = "val";
        static final String YES = "y";

        private EventDataKey() {
        }
    }

    static final class DataStoreKey {
        static final String CONSENT_PREFERENCES = "consent:preferences";
        static final String DATASTORE_NAME = "com.adobe.edge.consent";
        static final String LAST_DEFINITIVE_COLLECT_CONSENT = "consent.lastDefinitiveCollect";

        private DataStoreKey() {
        }
    }

    static final class EventNames {
        static final String CONSENT_PREFERENCES_UPDATED = "Consent Preferences Updated";
        static final String CONSENT_UPDATE_REQUEST = "Consent Update Request";
        static final String EDGE_CONSENT_UPDATE = "Edge Consent Update Request";
        static final String GET_CONSENTS_REQUEST = "Get Consents Request";
        static final String GET_CONSENTS_RESPONSE = "Get Consents Response";

        private EventNames() {
        }
    }

    static final class ConfigurationKey {
        static final String DEFAULT_CONSENT = "consent.default";

        private ConfigurationKey() {
        }
    }
}
