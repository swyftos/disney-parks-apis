package com.newrelic.agent.android.sessionReplay;

import com.onetrust.otpublishers.headless.Public.OTBannerHeightRatio;

/* JADX INFO: loaded from: hkdl-dex\classes5.dex */
public enum SessionReplayMode {
    OFF("off"),
    ERROR("error"),
    FULL(OTBannerHeightRatio.FULL);

    private final String value;

    SessionReplayMode(String str) {
        this.value = str;
    }

    public static SessionReplayMode fromString(String str) {
        if (str == null) {
            return ERROR;
        }
        for (SessionReplayMode sessionReplayMode : values()) {
            if (sessionReplayMode.value.equalsIgnoreCase(str)) {
                return sessionReplayMode;
            }
        }
        return ERROR;
    }

    public String getValue() {
        return this.value;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.value;
    }
}
