package com.disney.id.android.dependencyinjection;

import android.content.SharedPreferences;
import com.disney.id.android.core.logging.Stumper;
import com.disney.id.android.storage.LocalStorage;
import com.disney.id.android.telemetry.TelemetryHolder;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public final class DIModule_ProvideSecureStorageFactory implements Factory<LocalStorage> {
    private final DIModule module;
    private final Provider<SharedPreferences> prefsProvider;
    private final Provider<Stumper> stumperProvider;
    private final Provider<TelemetryHolder> telemetryHolderProvider;

    private DIModule_ProvideSecureStorageFactory(DIModule module, Provider<SharedPreferences> prefsProvider, Provider<Stumper> stumperProvider, Provider<TelemetryHolder> telemetryHolderProvider) {
        this.module = module;
        this.prefsProvider = prefsProvider;
        this.stumperProvider = stumperProvider;
        this.telemetryHolderProvider = telemetryHolderProvider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public LocalStorage m366get() {
        return provideSecureStorage(this.module, (SharedPreferences) this.prefsProvider.get(), (Stumper) this.stumperProvider.get(), (TelemetryHolder) this.telemetryHolderProvider.get());
    }

    public static DIModule_ProvideSecureStorageFactory create(DIModule module, Provider<SharedPreferences> prefsProvider, Provider<Stumper> stumperProvider, Provider<TelemetryHolder> telemetryHolderProvider) {
        return new DIModule_ProvideSecureStorageFactory(module, prefsProvider, stumperProvider, telemetryHolderProvider);
    }

    public static LocalStorage provideSecureStorage(DIModule instance, SharedPreferences prefs, Stumper stumper, TelemetryHolder telemetryHolder) {
        return (LocalStorage) Preconditions.checkNotNullFromProvides(instance.provideSecureStorage(prefs, stumper, telemetryHolder));
    }
}
