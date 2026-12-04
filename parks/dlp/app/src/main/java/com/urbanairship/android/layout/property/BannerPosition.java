package com.urbanairship.android.layout.property;

import androidx.annotation.NonNull;
import com.urbanairship.json.JsonException;
import java.util.Locale;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dlp-dex\classes4.dex */
public enum BannerPosition {
    TOP("top"),
    BOTTOM("bottom");

    private final String value;

    BannerPosition(String str) {
        this.value = str;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.urbanairship.json.JsonException */
    @NonNull
    public static BannerPosition from(@NonNull String str) throws JsonException {
        for (BannerPosition bannerPosition : values()) {
            if (bannerPosition.value.equals(str.toLowerCase(Locale.ROOT))) {
                return bannerPosition;
            }
        }
        throw new JsonException("Unknown BannerPosition value: " + str);
    }

    @Override // java.lang.Enum
    @NonNull
    public String toString() {
        return name().toLowerCase(Locale.ROOT);
    }
}
