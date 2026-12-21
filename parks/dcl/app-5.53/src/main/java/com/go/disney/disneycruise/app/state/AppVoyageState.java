package com.go.disney.disneycruise.app.state;

import com.go.disney.disneycruise.onboard.analytics.AnalyticsConstants;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public enum AppVoyageState {
    PRE_VOYAGE("Pre-Voyage"),
    ROLLOVER("Roll-Over"),
    IN_VOYAGE(AnalyticsConstants.IN_VOYAGE_STATE),
    POST_VOYAGE("Post-Voyage");

    private final String userFriendlyName;

    AppVoyageState(String str) {
        this.userFriendlyName = str;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.userFriendlyName;
    }
}
