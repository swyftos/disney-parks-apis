package com.disney.wdpro.locationservices.location_regions.di;

import android.content.Context;
import com.disney.wdpro.locationservices.location_core.data.storage.LastSavedGeofencePrefs;
import java.lang.ref.WeakReference;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
public final class LocationRegionsModule_ProvideLastSavedGeofencePrefsFactory implements e<LastSavedGeofencePrefs> {
    private final j<WeakReference<Context>> appContextProvider;
    private final LocationRegionsModule module;

    private LocationRegionsModule_ProvideLastSavedGeofencePrefsFactory(LocationRegionsModule locationRegionsModule, j<WeakReference<Context>> jVar) {
        this.module = locationRegionsModule;
        this.appContextProvider = jVar;
    }

    public static LocationRegionsModule_ProvideLastSavedGeofencePrefsFactory create(LocationRegionsModule locationRegionsModule, j<WeakReference<Context>> jVar) {
        return new LocationRegionsModule_ProvideLastSavedGeofencePrefsFactory(locationRegionsModule, jVar);
    }

    public static LastSavedGeofencePrefs provideLastSavedGeofencePrefs(LocationRegionsModule locationRegionsModule, WeakReference<Context> weakReference) {
        return (LastSavedGeofencePrefs) i.e(locationRegionsModule.provideLastSavedGeofencePrefs(weakReference));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public LastSavedGeofencePrefs m142get() {
        return provideLastSavedGeofencePrefs(this.module, (WeakReference) this.appContextProvider.get());
    }
}
