package com.rnmaps.fabric.event;

import androidx.annotation.NonNull;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.uimanager.events.Event;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes4.dex */
public class OnRegionChangeCompleteEvent extends Event<OnRegionChangeCompleteEvent> {
    public static final String EVENT_NAME = "topRegionChangeComplete";
    private final WritableMap payload;

    public OnRegionChangeCompleteEvent(int i, int i2, WritableMap writableMap) {
        super(i, i2);
        this.payload = writableMap;
    }

    @NonNull
    public String getEventName() {
        return EVENT_NAME;
    }

    protected WritableMap getEventData() {
        return this.payload;
    }
}
