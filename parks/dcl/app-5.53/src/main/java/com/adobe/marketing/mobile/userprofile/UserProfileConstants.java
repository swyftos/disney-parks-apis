package com.adobe.marketing.mobile.userprofile;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes.dex */
final class UserProfileConstants {
    static final String FRIENDLY_NAME = "UserProfile";
    static final String LOG_TAG = "UserProfile";
    static final String MODULE_NAME = "com.adobe.module.userProfile";

    private UserProfileConstants() {
    }

    static final class EventDataKeys {
        private EventDataKeys() {
        }

        static final class RuleEngine {
            static final String CONSEQUENCE_JSON_DETAIL = "detail";
            static final String CONSEQUENCE_JSON_ID = "id";
            static final String CONSEQUENCE_JSON_TYPE = "type";
            static final String CONSEQUENCE_OPERATION_DELETE = "delete";
            static final String CONSEQUENCE_OPERATION_WRITE = "write";
            static final String CONSEQUENCE_TRIGGERED = "triggeredconsequence";
            static final String RULES_CONSEQUENCE_KEY_CSP = "csp";

            private RuleEngine() {
            }
        }

        static final class UserProfile {
            static final String CONSEQUENCE_KEY = "key";
            static final String CONSEQUENCE_OPERATION = "operation";
            static final String CONSEQUENCE_VALUE = "value";
            static final String GET_DATA_ATTRIBUTES = "userprofilegetattributes";
            static final String REMOVE_DATA_KEYS = "userprofileremovekeys";
            static final String UPDATE_DATA_KEY = "userprofileupdatekey";
            static final String USER_PROFILE_DATA_KEY = "userprofiledata";

            private UserProfile() {
            }
        }
    }

    static class AggregatedKeys {
        static final String ADOBE_MESSAGE_CLICKED = "a.clicked";
        static final String ADOBE_MESSAGE_TRIGGERED = "a.triggered";
        static final String ADOBE_MESSAGE_VIEWED = "a.viewed";

        private AggregatedKeys() {
        }
    }
}
