package com.disney.wdpro.locationservices.location_regions.di;

import android.content.Context;
import com.disney.wdpro.locationservices.location_core.data.storage.LastSavedGeofencePrefs;
import dl0.e;
import dl0.i;
import dl0.j;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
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
    public LastSavedGeofencePrefs m404get() {
        return provideLastSavedGeofencePrefs(this.module, (WeakReference) this.appContextProvider.get());
    }
}
