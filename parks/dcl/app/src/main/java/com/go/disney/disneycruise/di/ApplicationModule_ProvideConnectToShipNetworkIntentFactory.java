package com.go.disney.disneycruise.di;

import android.content.Intent;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* JADX INFO: loaded from: classes5.dex */
public final class ApplicationModule_ProvideConnectToShipNetworkIntentFactory implements Factory<Intent> {
    public static Intent provideConnectToShipNetworkIntent(ApplicationModule applicationModule) {
        return (Intent) Preconditions.checkNotNullFromProvides(applicationModule.provideConnectToShipNetworkIntent());
    }
}
