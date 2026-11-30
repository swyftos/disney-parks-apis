package com.disney.wdpro.locationservices.location_regions.di;

import android.content.Context;
import dl0.e;
import dl0.i;
import dl0.j;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class LocationRegionsModule_ProvideAppContextWeakReferenceFactory implements e<WeakReference<Context>> {
    private final j<Context> contextProvider;
    private final LocationRegionsModule module;

    private LocationRegionsModule_ProvideAppContextWeakReferenceFactory(LocationRegionsModule locationRegionsModule, j<Context> jVar) {
        this.module = locationRegionsModule;
        this.contextProvider = jVar;
    }

    public static LocationRegionsModule_ProvideAppContextWeakReferenceFactory create(LocationRegionsModule locationRegionsModule, j<Context> jVar) {
        return new LocationRegionsModule_ProvideAppContextWeakReferenceFactory(locationRegionsModule, jVar);
    }

    public static WeakReference<Context> provideAppContextWeakReference(LocationRegionsModule locationRegionsModule, Context context) {
        return (WeakReference) i.e(locationRegionsModule.provideAppContextWeakReference(context));
    }

    public WeakReference<Context> get() {
        return provideAppContextWeakReference(this.module, (Context) this.contextProvider.get());
    }
}
