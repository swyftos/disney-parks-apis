package com.disney.id.android.dagger;

import android.content.Context;
import com.disney.id.android.tracker.Tracker;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dcl-dex\classes3.dex */
public final class OneIDModule_ProvideTrackerFactory implements Factory<Tracker> {
    private final Provider<Context> appContextProvider;
    private final OneIDModule module;

    public OneIDModule_ProvideTrackerFactory(OneIDModule oneIDModule, Provider<Context> provider) {
        this.module = oneIDModule;
        this.appContextProvider = provider;
    }

    @Override // javax.inject.Provider
    public Tracker get() {
        return provideTracker(this.module, this.appContextProvider.get());
    }

    public static OneIDModule_ProvideTrackerFactory create(OneIDModule oneIDModule, Provider<Context> provider) {
        return new OneIDModule_ProvideTrackerFactory(oneIDModule, provider);
    }

    public static Tracker provideTracker(OneIDModule oneIDModule, Context context) {
        return (Tracker) Preconditions.checkNotNullFromProvides(oneIDModule.provideTracker(context));
    }
}
