package com.disney.id.android.dependencyinjection;

import android.content.SharedPreferences;
import com.disney.id.android.core.logging.Stumper;
import com.disney.id.android.storage.LocalStorage;
import com.disney.id.android.telemetry.TelemetryHolder;
import dl0.e;
import dl0.i;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class DIModule_ProvideSecureStorageFactory implements e<LocalStorage> {
    private final DIModule module;
    private final j<SharedPreferences> prefsProvider;
    private final j<Stumper> stumperProvider;
    private final j<TelemetryHolder> telemetryHolderProvider;

    private DIModule_ProvideSecureStorageFactory(DIModule dIModule, j<SharedPreferences> jVar, j<Stumper> jVar2, j<TelemetryHolder> jVar3) {
        this.module = dIModule;
        this.prefsProvider = jVar;
        this.stumperProvider = jVar2;
        this.telemetryHolderProvider = jVar3;
    }

    public static DIModule_ProvideSecureStorageFactory create(DIModule dIModule, j<SharedPreferences> jVar, j<Stumper> jVar2, j<TelemetryHolder> jVar3) {
        return new DIModule_ProvideSecureStorageFactory(dIModule, jVar, jVar2, jVar3);
    }

    public static LocalStorage provideSecureStorage(DIModule dIModule, SharedPreferences sharedPreferences, Stumper stumper, TelemetryHolder telemetryHolder) {
        return (LocalStorage) i.e(dIModule.provideSecureStorage(sharedPreferences, stumper, telemetryHolder));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public LocalStorage m196get() {
        return provideSecureStorage(this.module, (SharedPreferences) this.prefsProvider.get(), (Stumper) this.stumperProvider.get(), (TelemetryHolder) this.telemetryHolderProvider.get());
    }
}
