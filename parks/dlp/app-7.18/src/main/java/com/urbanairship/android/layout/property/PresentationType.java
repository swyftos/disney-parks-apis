package com.urbanairship.android.layout.property;

import androidx.annotation.NonNull;
import com.urbanairship.json.JsonException;
import java.util.Locale;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes5.dex */
public enum PresentationType {
    BANNER("banner"),
    MODAL("modal"),
    EMBEDDED("embedded");

    private final String value;

    PresentationType(String str) {
        this.value = str;
    }

    @NonNull
    public static PresentationType from(@NonNull String str) throws JsonException {
        for (PresentationType presentationType : values()) {
            if (presentationType.value.equals(str.toLowerCase(Locale.ROOT))) {
                return presentationType;
            }
        }
        throw new JsonException("Unknown PresentationType value: " + str);
    }

    @Override // java.lang.Enum
    @NonNull
    public String toString() {
        return name().toLowerCase(Locale.ROOT);
    }
}
