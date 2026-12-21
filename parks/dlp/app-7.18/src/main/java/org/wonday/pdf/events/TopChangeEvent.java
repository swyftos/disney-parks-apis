package org.wonday.pdf.events;

import androidx.annotation.Nullable;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.uimanager.events.Event;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes7.dex */
public class TopChangeEvent extends Event<TopChangeEvent> {
    private WritableMap eventData;

    public TopChangeEvent(int i, int i2, WritableMap writableMap) {
        super(i, i2);
        this.eventData = writableMap;
    }

    public String getEventName() {
        return "topChange";
    }

    @Nullable
    protected WritableMap getEventData() {
        return this.eventData;
    }
}
