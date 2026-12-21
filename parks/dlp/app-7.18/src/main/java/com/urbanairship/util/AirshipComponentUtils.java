package com.urbanairship.util;

import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import com.urbanairship.AirshipComponent;
import com.urbanairship.UAirship;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes5.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public class AirshipComponentUtils {
    @NonNull
    public static <T extends AirshipComponent> Callable<T> callableForComponent(@NonNull final Class<T> cls) {
        return new Callable() { // from class: com.urbanairship.util.AirshipComponentUtils.1
            @Override // java.util.concurrent.Callable
            public AirshipComponent call() {
                return UAirship.shared().requireComponent(cls);
            }
        };
    }
}
