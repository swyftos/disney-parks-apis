package com.adobe.marketing.mobile.signal.internal;

import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import com.adobe.marketing.mobile.internal.configuration.ConfigurationExtension;
import com.disney.wdpro.httpclient.HttpStatus;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.ranges.IntRange;

/* JADX INFO: compiled from: SignalConstants.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0015\n\u0002\b\b\bÀ\u0002\u0018\u00002\u00020\u0001:\u0001\u0011B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0006X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0006X\u0086T¢\u0006\u0002\n\u0000R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u000e\u0010\r\u001a\u00020\u0006X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0006X\u0086T¢\u0006\u0002\n\u0000R\u0011\u0010\u000f\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\f¨\u0006\u0012"}, d2 = {"Lcom/adobe/marketing/mobile/signal/internal/SignalConstants;", "", "()V", "DEFAULT_NETWORK_TIMEOUT_SECONDS", "", "DEPRECATED_1X_HIT_DATABASE_FILENAME", "", "EXTENSION_NAME", "FRIENDLY_NAME", "HTTP_SUCCESS_CODES", "", "getHTTP_SUCCESS_CODES", "()[I", "LOG_TAG", "NETWORK_REQUEST_HEATER_CONTENT_TYPE", "RECOVERABLE_ERROR_CODES", "getRECOVERABLE_ERROR_CODES", "EventDataKeys", "signal_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public final class SignalConstants {
    public static final int DEFAULT_NETWORK_TIMEOUT_SECONDS = 2;
    public static final String DEPRECATED_1X_HIT_DATABASE_FILENAME = "ADBMobileSignalDataCache.sqlite";
    public static final String EXTENSION_NAME = "com.adobe.module.signal";
    public static final String FRIENDLY_NAME = "Signal";
    public static final String LOG_TAG = "Signal";
    public static final String NETWORK_REQUEST_HEATER_CONTENT_TYPE = "Content-Type";
    public static final SignalConstants INSTANCE = new SignalConstants();
    private static final int[] RECOVERABLE_ERROR_CODES = {HttpStatus.SC_REQUEST_TIMEOUT, HttpStatus.SC_GATEWAY_TIMEOUT, HttpStatus.SC_SERVICE_UNAVAILABLE};
    private static final int[] HTTP_SUCCESS_CODES = CollectionsKt.toIntArray(CollectionsKt.toList(new IntRange(200, 299)));

    private SignalConstants() {
    }

    public final int[] getRECOVERABLE_ERROR_CODES() {
        return RECOVERABLE_ERROR_CODES;
    }

    public final int[] getHTTP_SUCCESS_CODES() {
        return HTTP_SUCCESS_CODES;
    }

    /* JADX INFO: compiled from: SignalConstants.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\bÀ\u0002\u0018\u00002\u00020\u0001:\u0003\u0003\u0004\u0005B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0006"}, d2 = {"Lcom/adobe/marketing/mobile/signal/internal/SignalConstants$EventDataKeys;", "", "()V", ConfigurationExtension.TAG, "RuleEngine", "Signal", "signal_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
    public static final class EventDataKeys {
        public static final EventDataKeys INSTANCE = new EventDataKeys();

        private EventDataKeys() {
        }

        /* JADX INFO: compiled from: SignalConstants.kt */
        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\bÀ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lcom/adobe/marketing/mobile/signal/internal/SignalConstants$EventDataKeys$Configuration;", "", "()V", "GLOBAL_CONFIG_PRIVACY", "", "MODULE_NAME", "signal_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
        public static final class Configuration {
            public static final String GLOBAL_CONFIG_PRIVACY = "global.privacy";
            public static final Configuration INSTANCE = new Configuration();
            public static final String MODULE_NAME = "com.adobe.module.configuration";

            private Configuration() {
            }
        }

        /* JADX INFO: compiled from: SignalConstants.kt */
        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\t\bÀ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/adobe/marketing/mobile/signal/internal/SignalConstants$EventDataKeys$RuleEngine;", "", "()V", "CONSEQUENCE_TRIGGERED", "", "CONTENT_TYPE", "RULES_RESPONSE_CONSEQUENCE_KEY_DETAIL", "RULES_RESPONSE_CONSEQUENCE_KEY_ID", "RULES_RESPONSE_CONSEQUENCE_KEY_TYPE", "TEMPLATE_BODY", "TEMPLATE_URL", "TIMEOUT", "URL", "signal_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
        public static final class RuleEngine {
            public static final String CONSEQUENCE_TRIGGERED = "triggeredconsequence";
            public static final String CONTENT_TYPE = "contenttype";
            public static final RuleEngine INSTANCE = new RuleEngine();
            public static final String RULES_RESPONSE_CONSEQUENCE_KEY_DETAIL = "detail";
            public static final String RULES_RESPONSE_CONSEQUENCE_KEY_ID = "id";
            public static final String RULES_RESPONSE_CONSEQUENCE_KEY_TYPE = "type";
            public static final String TEMPLATE_BODY = "templatebody";
            public static final String TEMPLATE_URL = "templateurl";
            public static final String TIMEOUT = "timeout";
            public static final String URL = "url";

            private RuleEngine() {
            }
        }

        /* JADX INFO: compiled from: SignalConstants.kt */
        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0007"}, d2 = {"Lcom/adobe/marketing/mobile/signal/internal/SignalConstants$EventDataKeys$Signal;", "", "()V", "RULES_RESPONSE_CONSEQUENCE_TYPE_OPEN_URL", "", "RULES_RESPONSE_CONSEQUENCE_TYPE_PII", "RULES_RESPONSE_CONSEQUENCE_TYPE_POSTBACKS", "signal_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
        public static final class Signal {
            public static final Signal INSTANCE = new Signal();
            public static final String RULES_RESPONSE_CONSEQUENCE_TYPE_OPEN_URL = "url";
            public static final String RULES_RESPONSE_CONSEQUENCE_TYPE_PII = "pii";
            public static final String RULES_RESPONSE_CONSEQUENCE_TYPE_POSTBACKS = "pb";

            private Signal() {
            }
        }
    }
}
