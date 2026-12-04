package com.urbanairship.android.layout.property;

import androidx.annotation.NonNull;
import com.urbanairship.json.JsonException;
import java.util.Locale;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dlp-dex\classes4.dex */
public enum MediaType {
    IMAGE("image"),
    VIDEO("video"),
    YOUTUBE("youtube"),
    VIMEO("vimeo");

    private final String value;

    MediaType(String str) {
        this.value = str;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.urbanairship.json.JsonException */
    @NonNull
    public static MediaType from(@NonNull String str) throws JsonException {
        for (MediaType mediaType : values()) {
            if (mediaType.value.equals(str.toLowerCase(Locale.ROOT))) {
                return mediaType;
            }
        }
        throw new JsonException("Unknown MediaType value: " + str);
    }

    @Override // java.lang.Enum
    @NonNull
    public String toString() {
        return name().toLowerCase(Locale.ROOT);
    }
}
