package com.disney.id.android.dagger;

import android.content.Context;
import com.disney.id.android.tracker.Tracker;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dlp-dex\classes3.dex */
@ScopeMetadata("javax.inject.Singleton")
@DaggerGenerated
@QualifierMetadata
public final class OneIDModule_ProvideTrackerFactory implements Factory<Tracker> {
    private final Provider appContextProvider;
    private final OneIDModule module;

    public OneIDModule_ProvideTrackerFactory(OneIDModule oneIDModule, Provider<Context> provider) {
        this.module = oneIDModule;
        this.appContextProvider = provider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public Tracker m1142get() {
        return provideTracker(this.module, (Context) this.appContextProvider.get());
    }

    public static OneIDModule_ProvideTrackerFactory create(OneIDModule oneIDModule, Provider<Context> provider) {
        return new OneIDModule_ProvideTrackerFactory(oneIDModule, provider);
    }

    public static Tracker provideTracker(OneIDModule oneIDModule, Context context) {
        return (Tracker) Preconditions.checkNotNullFromProvides(oneIDModule.provideTracker(context));
    }
}
