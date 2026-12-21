package com.braze.location;

import com.braze.storage.GeofenceDataStoreProvider;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final GeofenceDataStoreProvider f24005a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final IBrazeGeofenceApi f24006b;

    public a(GeofenceDataStoreProvider geofenceDataStoreProvider) {
        C4448t.f(geofenceDataStoreProvider, "geofenceDataStoreProvider");
        this.f24005a = geofenceDataStoreProvider;
        IBrazeGeofenceApi iBrazeGeofenceApi = null;
        try {
            Object objNewInstance = BrazeInternalGeofenceApi.class.getDeclaredConstructor(null).newInstance(null);
            C4448t.d(objNewInstance, "null cannot be cast to non-null type com.braze.location.IBrazeGeofenceApi");
            iBrazeGeofenceApi = (IBrazeGeofenceApi) objNewInstance;
        } catch (Exception unused) {
        }
        this.f24006b = iBrazeGeofenceApi;
    }
}
