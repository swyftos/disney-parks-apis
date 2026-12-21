package com.go.disney.disneycruise.onboard.legacyfolio.analytics;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public class FolioMetricsConstants {
    static final String KEY_EVENT_INFO = "eventInfo";

    @Retention(RetentionPolicy.SOURCE)
    public @interface EventName {
        public static final String FAILURE = "failure";
        public static final String RESPONSE_ERROR = "responseError";
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface EventType {
        public static final String GET_FOLIO_FAILED = "getFolioFailed";
        public static final String GET_GUEST_FOLIO_DOWNLOAD_FAILED = "getGuestFolioDownloadFailed";
    }

    protected FolioMetricsConstants() {
    }
}
