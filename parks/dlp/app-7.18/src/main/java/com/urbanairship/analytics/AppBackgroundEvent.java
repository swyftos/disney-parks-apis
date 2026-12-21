package com.urbanairship.analytics;

import com.urbanairship.json.JsonMap;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes4.dex */
class AppBackgroundEvent extends Event {
    AppBackgroundEvent(long j) {
        super(j);
    }

    @Override // com.urbanairship.analytics.Event
    public final EventType getType() {
        return EventType.APP_BACKGROUND;
    }

    @Override // com.urbanairship.analytics.Event
    public JsonMap getEventData(ConversionData conversionData) {
        return JsonMap.newBuilder().put("connection_type", getConnectionType()).put("connection_subtype", getConnectionSubType()).put("push_id", conversionData.getConversionSendId()).put("metadata", conversionData.getConversionMetadata()).build();
    }
}
