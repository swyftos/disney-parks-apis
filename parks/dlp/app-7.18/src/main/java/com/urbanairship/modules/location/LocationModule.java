package com.urbanairship.modules.location;

import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import com.urbanairship.AirshipComponent;
import com.urbanairship.modules.Module;
import java.util.Collections;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes5.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public class LocationModule extends Module {
    private final AirshipLocationClient locationClient;

    public LocationModule(@NonNull AirshipComponent airshipComponent, @NonNull AirshipLocationClient airshipLocationClient) {
        super(Collections.singleton(airshipComponent));
        this.locationClient = airshipLocationClient;
    }

    @NonNull
    public AirshipLocationClient getLocationClient() {
        return this.locationClient;
    }
}
