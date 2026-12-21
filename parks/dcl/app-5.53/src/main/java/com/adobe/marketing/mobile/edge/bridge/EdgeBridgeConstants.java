package com.adobe.marketing.mobile.edge.bridge;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
final class EdgeBridgeConstants {
    static final String EXTENSION_NAME = "com.adobe.edge.bridge";
    static final String EXTENSION_VERSION = "3.0.1";
    static final String FRIENDLY_NAME = "Edge Bridge";
    static final String LOG_TAG = "EdgeBridge";

    private EdgeBridgeConstants() {
    }

    final class MobileCoreKeys {
        static final String ACTION = "action";
        static final String CONTEXT_DATA = "contextdata";
        static final String STATE = "state";

        private MobileCoreKeys() {
        }
    }

    final class AnalyticsKeys {
        static final String ADOBE = "__adobe";
        static final String ANALYTICS = "analytics";
        static final String APPLICATION_IDENTIFIER = "a.AppID";
        static final String CONTEXT_DATA = "contextData";
        static final String CUSTOMER_PERSPECTIVE = "cp";
        static final String LINK_NAME = "linkName";
        static final String LINK_TYPE = "linkType";
        static final String PAGE_NAME = "pageName";

        private AnalyticsKeys() {
        }
    }

    final class AnalyticsValues {
        static final String APP_STATE_BACKGROUND = "background";
        static final String APP_STATE_FOREGROUND = "foreground";
        static final String OTHER = "other";
        static final String PREFIX = "&&";

        private AnalyticsValues() {
        }
    }

    final class EventNames {
        static final String EDGE_BRIDGE_REQUEST = "Edge Bridge Request";

        private EventNames() {
        }
    }

    final class JsonValues {
        static final String EVENT_TYPE = "analytics.track";

        private JsonValues() {
        }
    }
}
