package com.disney.id.android.dependencyinjection;

import android.content.Context;
import com.disney.id.android.core.configuration.IdentityConfig;
import com.disney.id.android.core.logging.Stumper;
import com.disney.id.android.core.migration.MigrationHandler;
import com.disney.id.android.network.MigrationService;
import com.disney.id.android.storage.LocalStorage;
import com.disney.id.android.telemetry.Telemetry;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public final class DIModule_ProvideMigrationHandlerFactory implements Factory<MigrationHandler> {
    private final Provider<Context> contextProvider;
    private final Provider<IdentityConfig> identityConfigProvider;
    private final Provider<MigrationService> migrationServiceProvider;
    private final DIModule module;
    private final Provider<LocalStorage> secureStorageProvider;
    private final Provider<Stumper> stumperProvider;
    private final Provider<Telemetry> telemetryProvider;
    private final Provider<LocalStorage> unsecureStorageProvider;

    private DIModule_ProvideMigrationHandlerFactory(DIModule module, Provider<Context> contextProvider, Provider<MigrationService> migrationServiceProvider, Provider<LocalStorage> secureStorageProvider, Provider<LocalStorage> unsecureStorageProvider, Provider<IdentityConfig> identityConfigProvider, Provider<Telemetry> telemetryProvider, Provider<Stumper> stumperProvider) {
        this.module = module;
        this.contextProvider = contextProvider;
        this.migrationServiceProvider = migrationServiceProvider;
        this.secureStorageProvider = secureStorageProvider;
        this.unsecureStorageProvider = unsecureStorageProvider;
        this.identityConfigProvider = identityConfigProvider;
        this.telemetryProvider = telemetryProvider;
        this.stumperProvider = stumperProvider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MigrationHandler m355get() {
        return provideMigrationHandler(this.module, (Context) this.contextProvider.get(), (MigrationService) this.migrationServiceProvider.get(), (LocalStorage) this.secureStorageProvider.get(), (LocalStorage) this.unsecureStorageProvider.get(), (IdentityConfig) this.identityConfigProvider.get(), (Telemetry) this.telemetryProvider.get(), (Stumper) this.stumperProvider.get());
    }

    public static DIModule_ProvideMigrationHandlerFactory create(DIModule module, Provider<Context> contextProvider, Provider<MigrationService> migrationServiceProvider, Provider<LocalStorage> secureStorageProvider, Provider<LocalStorage> unsecureStorageProvider, Provider<IdentityConfig> identityConfigProvider, Provider<Telemetry> telemetryProvider, Provider<Stumper> stumperProvider) {
        return new DIModule_ProvideMigrationHandlerFactory(module, contextProvider, migrationServiceProvider, secureStorageProvider, unsecureStorageProvider, identityConfigProvider, telemetryProvider, stumperProvider);
    }

    public static MigrationHandler provideMigrationHandler(DIModule instance, Context context, MigrationService migrationService, LocalStorage secureStorage, LocalStorage unsecureStorage, IdentityConfig identityConfig, Telemetry telemetry, Stumper stumper) {
        return (MigrationHandler) Preconditions.checkNotNullFromProvides(instance.provideMigrationHandler(context, migrationService, secureStorage, unsecureStorage, identityConfig, telemetry, stumper));
    }
}
