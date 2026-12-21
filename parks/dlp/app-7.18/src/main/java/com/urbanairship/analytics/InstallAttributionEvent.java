package com.urbanairship.analytics;

import com.urbanairship.json.JsonMap;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes4.dex */
class InstallAttributionEvent extends Event {
    private final String referrer;

    public InstallAttributionEvent(String str) {
        this.referrer = str;
    }

    @Override // com.urbanairship.analytics.Event
    public EventType getType() {
        return EventType.INSTALL_ATTRIBUTION;
    }

    @Override // com.urbanairship.analytics.Event
    public JsonMap getEventData(ConversionData conversionData) {
        return JsonMap.newBuilder().put("google_play_referrer", this.referrer).build();
    }
}
