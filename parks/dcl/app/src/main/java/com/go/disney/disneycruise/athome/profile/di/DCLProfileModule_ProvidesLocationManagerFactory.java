package com.go.disney.disneycruise.athome.profile.di;

import android.content.Context;
import android.location.LocationManager;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class DCLProfileModule_ProvidesLocationManagerFactory implements Factory<LocationManager> {
    private final Provider<Context> contextProvider;
    private final DCLProfileModule module;

    private DCLProfileModule_ProvidesLocationManagerFactory(DCLProfileModule module, Provider<Context> contextProvider) {
        this.module = module;
        this.contextProvider = contextProvider;
    }

    @Override // javax.inject.Provider
    public LocationManager get() {
        return providesLocationManager(this.module, this.contextProvider.get());
    }

    public static DCLProfileModule_ProvidesLocationManagerFactory create(DCLProfileModule module, Provider<Context> contextProvider) {
        return new DCLProfileModule_ProvidesLocationManagerFactory(module, contextProvider);
    }

    public static LocationManager providesLocationManager(DCLProfileModule instance, Context context) {
        return (LocationManager) Preconditions.checkNotNullFromProvides(instance.providesLocationManager(context));
    }
}
