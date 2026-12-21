package com.rnmaps.fabric.event;

import com.facebook.react.bridge.WritableMap;
import com.facebook.react.uimanager.events.Event;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes4.dex */
public class OnCalloutPressEvent extends Event<OnCalloutPressEvent> {
    public static final String EVENT_NAME = "topCalloutPress";
    private final WritableMap payload;

    public OnCalloutPressEvent(int i, int i2, WritableMap writableMap) {
        super(i, i2);
        this.payload = writableMap;
    }

    public String getEventName() {
        return EVENT_NAME;
    }

    public WritableMap getEventData() {
        return this.payload;
    }
}
