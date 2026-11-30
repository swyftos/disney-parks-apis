package com.disney.id.android.dagger;

import android.content.Context;
import com.disney.id.android.tracker.Tracker;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public final class OneIDModule_ProvideTrackerFactory implements Factory<Tracker> {
    private final Provider<Context> appContextProvider;
    private final OneIDModule module;

    public OneIDModule_ProvideTrackerFactory(OneIDModule oneIDModule, Provider<Context> provider) {
        this.module = oneIDModule;
        this.appContextProvider = provider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public Tracker m341get() {
        return provideTracker(this.module, (Context) this.appContextProvider.get());
    }

    public static OneIDModule_ProvideTrackerFactory create(OneIDModule oneIDModule, Provider<Context> provider) {
        return new OneIDModule_ProvideTrackerFactory(oneIDModule, provider);
    }

    public static Tracker provideTracker(OneIDModule oneIDModule, Context context) {
        return (Tracker) Preconditions.checkNotNullFromProvides(oneIDModule.provideTracker(context));
    }
}
