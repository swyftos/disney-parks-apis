package com.rnmaps.maps;

import com.facebook.react.bridge.WritableMap;
import com.facebook.react.uimanager.events.Event;
import com.rnmaps.fabric.event.OnPressEvent;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes4.dex */
public final /* synthetic */ class MapView$$ExternalSyntheticLambda21 implements MapView.EventCreator {
    @Override // com.rnmaps.maps.MapView.EventCreator
    public final Event create(int i, int i2, WritableMap writableMap) {
        return new OnPressEvent(i, i2, writableMap);
    }
}
