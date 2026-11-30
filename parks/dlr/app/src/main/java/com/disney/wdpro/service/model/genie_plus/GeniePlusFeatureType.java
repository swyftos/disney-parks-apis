package com.disney.wdpro.service.model.genie_plus;

import com.google.common.base.y;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
public enum GeniePlusFeatureType {
    AR("AR"),
    AUDIO_TOURS("AUDIO_TOURS"),
    EA("EA"),
    UNKNOWN("UNKNOWN");

    private String value;

    GeniePlusFeatureType(String str) {
        this.value = str;
    }

    public static GeniePlusFeatureType findType(String str) {
        GeniePlusFeatureType geniePlusFeatureType = UNKNOWN;
        if (!y.b(str)) {
            for (GeniePlusFeatureType geniePlusFeatureType2 : values()) {
                if (geniePlusFeatureType2.getValue().equalsIgnoreCase(str)) {
                    return geniePlusFeatureType2;
                }
            }
        }
        return geniePlusFeatureType;
    }

    public String getValue() {
        return this.value;
    }
}
