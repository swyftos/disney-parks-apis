package com.urbanairship.json;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes5.dex */
public class JsonException extends Exception {
    public JsonException(@NonNull String str) {
        super(str);
    }

    public JsonException(@NonNull String str, @Nullable Throwable th) {
        super(str, th);
    }
}
