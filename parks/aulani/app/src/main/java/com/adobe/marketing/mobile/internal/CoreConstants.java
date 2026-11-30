package com.adobe.marketing.mobile.internal;

import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import com.adobe.marketing.mobile.analytics.internal.AnalyticsConstants;
import com.adobe.marketing.mobile.internal.configuration.ConfigurationExtension;
import com.disney.id.android.error.InternalSDKError;
import kotlin.Metadata;

/* JADX INFO: compiled from: CoreConstants.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÀ\u0002\u0018\u00002\u00020\u0001:\u0003\u0006\u0007\bB\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lcom/adobe/marketing/mobile/internal/CoreConstants;", "", "()V", "LOG_TAG", "", "VERSION", "EventDataKeys", "EventNames", "Wrapper", "core_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public final class CoreConstants {
    public static final CoreConstants INSTANCE = new CoreConstants();
    public static final String LOG_TAG = "MobileCore";
    public static final String VERSION = "3.8.0";

    private CoreConstants() {
    }

    /* JADX INFO: compiled from: CoreConstants.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\b\bÇ\u0002\u0018\u00002\u00020\u0001:\u0006\u0003\u0004\u0005\u0006\u0007\bB\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\t"}, d2 = {"Lcom/adobe/marketing/mobile/internal/CoreConstants$EventDataKeys;", "", "()V", "Analytics", ConfigurationExtension.TAG, "Identity", AnalyticsConstants.LIFECYCLE_INTERNAL_ACTION_NAME, "ProfileAttributes", "Signal", "core_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
    public static final class EventDataKeys {
        public static final int $stable = 0;
        public static final EventDataKeys INSTANCE = new EventDataKeys();

        private EventDataKeys() {
        }

        /* JADX INFO: compiled from: CoreConstants.kt */
        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0007"}, d2 = {"Lcom/adobe/marketing/mobile/internal/CoreConstants$EventDataKeys$Analytics;", "", "()V", "CONTEXT_DATA", "", "TRACK_ACTION", "TRACK_STATE", "core_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
        public static final class Analytics {
            public static final int $stable = 0;
            public static final String CONTEXT_DATA = "contextdata";
            public static final Analytics INSTANCE = new Analytics();
            public static final String TRACK_ACTION = "action";
            public static final String TRACK_STATE = "state";

            private Analytics() {
            }
        }

        /* JADX INFO: compiled from: CoreConstants.kt */
        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/adobe/marketing/mobile/internal/CoreConstants$EventDataKeys$Configuration;", "", "()V", "CONFIGURATION_REQUEST_CONTENT_CLEAR_UPDATED_CONFIG", "", "CONFIGURATION_REQUEST_CONTENT_JSON_APP_ID", "CONFIGURATION_REQUEST_CONTENT_JSON_ASSET_FILE", "CONFIGURATION_REQUEST_CONTENT_JSON_FILE_PATH", "CONFIGURATION_REQUEST_CONTENT_RETRIEVE_CONFIG", "CONFIGURATION_REQUEST_CONTENT_UPDATE_CONFIG", "CONFIGURATION_RESPONSE_IDENTITY_ALL_IDENTIFIERS", "GLOBAL_CONFIG_PRIVACY", "core_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
        public static final class Configuration {
            public static final int $stable = 0;
            public static final String CONFIGURATION_REQUEST_CONTENT_CLEAR_UPDATED_CONFIG = "config.clearUpdates";
            public static final String CONFIGURATION_REQUEST_CONTENT_JSON_APP_ID = "config.appId";
            public static final String CONFIGURATION_REQUEST_CONTENT_JSON_ASSET_FILE = "config.assetFile";
            public static final String CONFIGURATION_REQUEST_CONTENT_JSON_FILE_PATH = "config.filePath";
            public static final String CONFIGURATION_REQUEST_CONTENT_RETRIEVE_CONFIG = "config.getData";
            public static final String CONFIGURATION_REQUEST_CONTENT_UPDATE_CONFIG = "config.update";
            public static final String CONFIGURATION_RESPONSE_IDENTITY_ALL_IDENTIFIERS = "config.allIdentifiers";
            public static final String GLOBAL_CONFIG_PRIVACY = "global.privacy";
            public static final Configuration INSTANCE = new Configuration();

            private Configuration() {
            }
        }

        /* JADX INFO: compiled from: CoreConstants.kt */
        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lcom/adobe/marketing/mobile/internal/CoreConstants$EventDataKeys$Identity;", "", "()V", "ADVERTISING_IDENTIFIER", "", "PUSH_IDENTIFIER", "core_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
        public static final class Identity {
            public static final int $stable = 0;
            public static final String ADVERTISING_IDENTIFIER = "advertisingidentifier";
            public static final Identity INSTANCE = new Identity();
            public static final String PUSH_IDENTIFIER = "pushidentifier";

            private Identity() {
            }
        }

        /* JADX INFO: compiled from: CoreConstants.kt */
        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"Lcom/adobe/marketing/mobile/internal/CoreConstants$EventDataKeys$Lifecycle;", "", "()V", "ADDITIONAL_CONTEXT_DATA", "", "LIFECYCLE_ACTION_KEY", "LIFECYCLE_PAUSE", "LIFECYCLE_START", "core_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
        public static final class Lifecycle {
            public static final int $stable = 0;
            public static final String ADDITIONAL_CONTEXT_DATA = "additionalcontextdata";
            public static final Lifecycle INSTANCE = new Lifecycle();
            public static final String LIFECYCLE_ACTION_KEY = "action";
            public static final String LIFECYCLE_PAUSE = "pause";
            public static final String LIFECYCLE_START = "start";

            private Lifecycle() {
            }
        }

        /* JADX INFO: compiled from: CoreConstants.kt */
        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"Lcom/adobe/marketing/mobile/internal/CoreConstants$EventDataKeys$ProfileAttributes;", "", "()V", "TIMEZONE", "", "core_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
        public static final class ProfileAttributes {
            public static final int $stable = 0;
            public static final ProfileAttributes INSTANCE = new ProfileAttributes();
            public static final String TIMEZONE = "timeZone";

            private ProfileAttributes() {
            }
        }

        /* JADX INFO: compiled from: CoreConstants.kt */
        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"Lcom/adobe/marketing/mobile/internal/CoreConstants$EventDataKeys$Signal;", "", "()V", "SIGNAL_CONTEXT_DATA", "", "core_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
        public static final class Signal {
            public static final int $stable = 0;
            public static final Signal INSTANCE = new Signal();
            public static final String SIGNAL_CONTEXT_DATA = "contextdata";

            private Signal() {
            }
        }
    }

    /* JADX INFO: compiled from: CoreConstants.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001:\u0002\u0003\u0004B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0005"}, d2 = {"Lcom/adobe/marketing/mobile/internal/CoreConstants$Wrapper;", "", "()V", "Name", "Type", "core_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
    public static final class Wrapper {
        public static final int $stable = 0;
        public static final Wrapper INSTANCE = new Wrapper();

        /* JADX INFO: compiled from: CoreConstants.kt */
        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/adobe/marketing/mobile/internal/CoreConstants$Wrapper$Name;", "", "()V", "CORDOVA", "", "FLUTTER", InternalSDKError.ErrorCodeNames.NONE, "REACT_NATIVE", "UNITY", "XAMARIN", "core_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
        public static final class Name {
            public static final int $stable = 0;
            public static final String CORDOVA = "Cordova";
            public static final String FLUTTER = "Flutter";
            public static final Name INSTANCE = new Name();
            public static final String NONE = "None";
            public static final String REACT_NATIVE = "React Native";
            public static final String UNITY = "Unity";
            public static final String XAMARIN = "Xamarin";

            private Name() {
            }
        }

        private Wrapper() {
        }

        /* JADX INFO: compiled from: CoreConstants.kt */
        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/adobe/marketing/mobile/internal/CoreConstants$Wrapper$Type;", "", "()V", "CORDOVA", "", "FLUTTER", InternalSDKError.ErrorCodeNames.NONE, "REACT_NATIVE", "UNITY", "XAMARIN", "core_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
        public static final class Type {
            public static final int $stable = 0;
            public static final String CORDOVA = "C";
            public static final String FLUTTER = "F";
            public static final Type INSTANCE = new Type();
            public static final String NONE = "N";
            public static final String REACT_NATIVE = "R";
            public static final String UNITY = "U";
            public static final String XAMARIN = "X";

            private Type() {
            }
        }
    }

    /* JADX INFO: compiled from: CoreConstants.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0011\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Lcom/adobe/marketing/mobile/internal/CoreConstants$EventNames;", "", "()V", "ANALYTICS_TRACK", "", "CLEAR_UPDATED_CONFIGURATION", "COLLECT_DATA", "COLLECT_PII", "CONFIGURATION_REQUEST", "CONFIGURATION_RESPONSE", "CONFIGURATION_UPDATE", "CONFIGURE_WITH_APP_ID", "CONFIGURE_WITH_FILE_PATH", "GET_SDK_IDENTITIES", "LIFECYCLE_PAUSE", "LIFECYCLE_RESUME", "PRIVACY_STATUS_REQUEST", "RESET_IDENTITIES_REQUEST", "SET_ADVERTISING_IDENTIFIER", "SET_PUSH_IDENTIFIER", "UPDATE_PROFILE_ATTRIBUTES", "core_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
    public static final class EventNames {
        public static final int $stable = 0;
        public static final String ANALYTICS_TRACK = "Analytics Track";
        public static final String CLEAR_UPDATED_CONFIGURATION = "Clear Updated Configuration";
        public static final String COLLECT_DATA = "Collect Data";
        public static final String COLLECT_PII = "Collect PII";
        public static final String CONFIGURATION_REQUEST = "Configuration Request";
        public static final String CONFIGURATION_RESPONSE = "Configuration Response";
        public static final String CONFIGURATION_UPDATE = "Configuration Update";
        public static final String CONFIGURE_WITH_APP_ID = "Configure with App ID";
        public static final String CONFIGURE_WITH_FILE_PATH = "Configure with File Path";
        public static final String GET_SDK_IDENTITIES = "Get SDK Identities";
        public static final EventNames INSTANCE = new EventNames();
        public static final String LIFECYCLE_PAUSE = "Lifecycle Pause";
        public static final String LIFECYCLE_RESUME = "Lifecycle Resume";
        public static final String PRIVACY_STATUS_REQUEST = "Privacy Status Request";
        public static final String RESET_IDENTITIES_REQUEST = "Reset Identities Request";
        public static final String SET_ADVERTISING_IDENTIFIER = "Set Advertising Identifier";
        public static final String SET_PUSH_IDENTIFIER = "Set Push Identifier";
        public static final String UPDATE_PROFILE_ATTRIBUTES = "Update Profile Attributes";

        private EventNames() {
        }
    }
}
