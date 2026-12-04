package com.urbanairship.android.layout.property;

import androidx.annotation.NonNull;
import com.google.firebase.messaging.Constants;
import com.urbanairship.json.JsonException;
import java.util.Locale;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dlp-dex\classes4.dex */
public enum WindowSize {
    SMALL("small"),
    MEDIUM(Constants.ScionAnalytics.PARAM_MEDIUM),
    LARGE("large");

    private final String value;

    WindowSize(String str) {
        this.value = str;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.urbanairship.json.JsonException */
    @NonNull
    public static WindowSize from(@NonNull String str) throws JsonException {
        for (WindowSize windowSize : values()) {
            if (windowSize.value.equals(str.toLowerCase(Locale.ROOT))) {
                return windowSize;
            }
        }
        throw new JsonException("Unknown WindowSize value: " + str);
    }

    @Override // java.lang.Enum
    @NonNull
    public String toString() {
        return name().toLowerCase(Locale.ROOT);
    }
}
