package com.braze.location;

import com.braze.storage.GeofenceDataStoreProvider;
import kotlin.jvm.internal.t;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final GeofenceDataStoreProvider f14527a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final IBrazeGeofenceApi f14528b;

    public a(GeofenceDataStoreProvider geofenceDataStoreProvider) {
        t.f(geofenceDataStoreProvider, "geofenceDataStoreProvider");
        this.f14527a = geofenceDataStoreProvider;
        IBrazeGeofenceApi iBrazeGeofenceApi = null;
        try {
            Object objNewInstance = BrazeInternalGeofenceApi.class.getDeclaredConstructor(null).newInstance(null);
            t.d(objNewInstance, "null cannot be cast to non-null type com.braze.location.IBrazeGeofenceApi");
            iBrazeGeofenceApi = (IBrazeGeofenceApi) objNewInstance;
        } catch (Exception unused) {
        }
        this.f14528b = iBrazeGeofenceApi;
    }
}
