package com.dylanvann.fastimage.events;

import androidx.annotation.NonNull;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.uimanager.events.Event;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes3.dex */
public class FastImageProgressEvent extends Event<FastImageProgressEvent> {
    private final int mBytesRead;
    private final int mExpectedLength;

    public FastImageProgressEvent(int i, int i2, int i3, int i4) {
        super(i, i2);
        this.mBytesRead = i3;
        this.mExpectedLength = i4;
    }

    @Override // com.facebook.react.uimanager.events.Event
    @NonNull
    public String getEventName() {
        return "onFastImageProgress";
    }

    @Override // com.facebook.react.uimanager.events.Event
    protected WritableMap getEventData() {
        WritableMap writableMapCreateMap = Arguments.createMap();
        writableMapCreateMap.putInt("loaded", this.mBytesRead);
        writableMapCreateMap.putInt("total", this.mExpectedLength);
        return writableMapCreateMap;
    }
}
