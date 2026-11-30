package com.go.disney.disneycruise.di;

import android.app.Application;
import android.location.LocationManager;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* JADX INFO: loaded from: classes5.dex */
public final class DclCommonsModule_ProvideLocationManagerFactory implements Factory<LocationManager> {
    public static LocationManager provideLocationManager(DclCommonsModule dclCommonsModule, Application application) {
        return (LocationManager) Preconditions.checkNotNullFromProvides(dclCommonsModule.provideLocationManager(application));
    }
}
