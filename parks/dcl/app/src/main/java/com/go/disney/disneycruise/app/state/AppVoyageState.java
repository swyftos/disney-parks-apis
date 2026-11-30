package com.go.disney.disneycruise.app.state;

import com.go.disney.disneycruise.onboard.analytics.AnalyticsConstants;

/* JADX INFO: loaded from: classes5.dex */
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
