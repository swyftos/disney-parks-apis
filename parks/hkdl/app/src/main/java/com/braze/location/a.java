package com.braze.location;

import com.braze.storage.GeofenceDataStoreProvider;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class a {
    public final GeofenceDataStoreProvider a;
    public final IBrazeGeofenceApi b;

    public a(GeofenceDataStoreProvider geofenceDataStoreProvider) {
        Intrinsics.checkNotNullParameter(geofenceDataStoreProvider, "geofenceDataStoreProvider");
        this.a = geofenceDataStoreProvider;
        IBrazeGeofenceApi iBrazeGeofenceApi = null;
        try {
            Object objNewInstance = Class.forName("com.braze.location.BrazeInternalGeofenceApi").getDeclaredConstructor(null).newInstance(null);
            Intrinsics.checkNotNull(objNewInstance, "null cannot be cast to non-null type com.braze.location.IBrazeGeofenceApi");
            iBrazeGeofenceApi = (IBrazeGeofenceApi) objNewInstance;
        } catch (Exception unused) {
        }
        this.b = iBrazeGeofenceApi;
    }
}
