package com.google.ads.interactivemedia.v3.api;

import androidx.annotation.InspectableProperty;
import java.util.Map;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dlp-dex\classes3.dex */
public abstract class AdEvent {

    public interface AdEventListener {
        void onAdEvent(AdEvent adEvent);
    }

    public abstract Map<String, String> getAdData();

    public abstract InspectableProperty getType();
}
