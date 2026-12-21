package com.adobe.marketing.mobile;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
final class EdgeConstants {
    static final String EDGE_DATA_STORAGE = "EdgeDataStorage";
    static final String EXTENSION_NAME = "com.adobe.edge";
    static final String EXTENSION_VERSION = "3.0.2";
    static final String FRIENDLY_NAME = "Edge";
    static final String LOG_TAG = "Edge";

    static final class EventName {
        static final String CONTENT_COMPLETE = "AEP Response Complete";
        static final String ERROR_RESPONSE_CONTENT = "AEP Error Response";
        static final String REQUEST_CONTENT = "AEP Request Event";
        static final String REQUEST_LOCATION_HINT = "Edge Request Location Hint";
        static final String RESPONSE_CONTENT = "AEP Response Event Handle";
        static final String RESPONSE_LOCATION_HINT = "Edge Location Hint Response";
        static final String UPDATE_LOCATION_HINT = "Edge Update Location Hint";

        private EventName() {
        }
    }

    static final class Defaults {
        static final long API_CALLBACK_TIMEOUT_MILLIS = 5000;
        static final int LOCATION_HINT_TTL_SEC = 1800;
        static final String REQUEST_CONFIG_LINE_FEED = "\n";
        static final String REQUEST_CONFIG_RECORD_SEPARATOR = "\u0000";
        static final int RETRY_INTERVAL_SECONDS = 5;
        static final ConsentStatus COLLECT_CONSENT_YES = ConsentStatus.YES;
        static final ConsentStatus COLLECT_CONSENT_PENDING = ConsentStatus.PENDING;

        private Defaults() {
        }
    }

    static final class EventDataKeys {
        static final String CONSENTS = "consents";
        static final String DATASET_ID = "datasetId";
        static final String EDGE_REQUEST_ID = "requestId";
        static final String IDENTITY_MAP = "identityMap";
        static final String LOCATION_HINT = "locationHint";
        static final String REQUEST_EVENT_ID = "requestEventId";

        static final class Config {
            static final String DATASTREAM_CONFIG_OVERRIDE = "datastreamConfigOverride";
            static final String DATASTREAM_ID_OVERRIDE = "datastreamIdOverride";
            static final String KEY = "config";

            Config() {
            }
        }

        static final class Request {
            static final String KEY = "request";
            static final String PATH = "path";
            static final String SEND_COMPLETION = "sendCompletion";

            private Request() {
            }
        }

        private EventDataKeys() {
        }
    }

    static final class DataStoreKeys {
        static final String PROPERTY_LOCATION_HINT = "locationHint";
        static final String PROPERTY_LOCATION_HINT_EXPIRY_TIMESTAMP = "locationHintExpiryTimestamp";
        static final String RESET_IDENTITIES_DATE = "resetIdentitiesDate";
        static final String STORE_PAYLOADS = "storePayloads";

        private DataStoreKeys() {
        }
    }

    static final class SharedState {
        static final String ASSURANCE = "com.adobe.assurance";
        static final String CONFIGURATION = "com.adobe.module.configuration";
        static final String CONSENT = "com.adobe.edge.consent";
        static final String HUB = "com.adobe.module.eventhub";
        static final String IDENTITY = "com.adobe.edge.identity";
        static final String STATE_OWNER = "stateowner";

        static final class Edge {
            static final String LOCATION_HINT = "locationHint";

            private Edge() {
            }
        }

        static final class Configuration {
            static final String EDGE_CONFIG_ID = "edge.configId";
            static final String EDGE_DOMAIN = "edge.domain";
            static final String EDGE_REQUEST_ENVIRONMENT = "edge.environment";

            private Configuration() {
            }
        }

        static final class Assurance {
            static final String INTEGRATION_ID = "integrationid";

            private Assurance() {
            }
        }

        static final class Consent {
            static final String COLLECT = "collect";
            static final String CONSENTS = "consents";
            static final String VAL = "val";

            private Consent() {
            }
        }

        static final class Hub {
            static final String EXTENSIONS = "extensions";
            static final String TYPE = "type";
            static final String VERSION = "version";
            static final String WRAPPER = "wrapper";

            private Hub() {
            }
        }

        private SharedState() {
        }
    }

    static final class NetworkKeys {
        static final int DEFAULT_CONNECT_TIMEOUT_SECONDS = 5;
        static final String DEFAULT_DOMAIN = "edge.adobedc.net";
        static final int DEFAULT_READ_TIMEOUT_SECONDS = 5;
        static final String HEADER_KEY_ACCEPT = "accept";
        static final String HEADER_KEY_AEP_VALIDATION_TOKEN = "X-Adobe-AEP-Validation-Token";
        static final String HEADER_KEY_CONTENT_TYPE = "Content-Type";
        static final String HEADER_KEY_RETRY_AFTER = "Retry-After";
        static final String HEADER_VALUE_APPLICATION_JSON = "application/json";
        static final String REQUEST_DOMAIN_INT = "edge-int.adobedc.net";
        static final String REQUEST_PARAMETER_KEY_CONFIG_ID = "configId";
        static final String REQUEST_PARAMETER_KEY_REQUEST_ID = "requestId";
        static final String REQUEST_URL_PRE_PROD_PATH = "/ee-pre-prd";
        static final String REQUEST_URL_PROD_PATH = "/ee";
        static final String REQUEST_URL_VERSION = "/v1";
        static final String SCHEME_HTTPS = "https://";

        private NetworkKeys() {
        }
    }

    private EdgeConstants() {
    }
}
