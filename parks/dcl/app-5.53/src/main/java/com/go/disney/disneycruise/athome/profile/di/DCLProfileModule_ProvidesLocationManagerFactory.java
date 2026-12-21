package com.go.disney.disneycruise.athome.profile.di;

import android.content.Context;
import android.location.LocationManager;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class DCLProfileModule_ProvidesLocationManagerFactory implements Factory<LocationManager> {
    private final Provider<Context> contextProvider;
    private final DCLProfileModule module;

    private DCLProfileModule_ProvidesLocationManagerFactory(DCLProfileModule module, Provider<Context> contextProvider) {
        this.module = module;
        this.contextProvider = contextProvider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public LocationManager m444get() {
        return providesLocationManager(this.module, (Context) this.contextProvider.get());
    }

    public static DCLProfileModule_ProvidesLocationManagerFactory create(DCLProfileModule module, Provider<Context> contextProvider) {
        return new DCLProfileModule_ProvidesLocationManagerFactory(module, contextProvider);
    }

    public static LocationManager providesLocationManager(DCLProfileModule instance, Context context) {
        return (LocationManager) Preconditions.checkNotNullFromProvides(instance.providesLocationManager(context));
    }
}
