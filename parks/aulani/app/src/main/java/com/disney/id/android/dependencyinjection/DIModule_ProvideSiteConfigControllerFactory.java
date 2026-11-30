package com.disney.id.android.dependencyinjection;

import android.content.Context;
import com.disney.id.android.core.configuration.IdentityConfig;
import com.disney.id.android.core.logging.Stumper;
import com.disney.id.android.core.scalp.SiteConfigController;
import com.disney.id.android.core.scalp.SiteConfigHolder;
import com.disney.id.android.network.OrchestrationService;
import com.disney.id.android.storage.LocalStorage;
import com.disney.id.android.telemetry.Telemetry;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public final class DIModule_ProvideSiteConfigControllerFactory implements Factory<SiteConfigController> {
    private final Provider<Context> appContextProvider;
    private final Provider<CoroutineScope> defaultScopeProvider;
    private final Provider<IdentityConfig> identityConfigProvider;
    private final DIModule module;
    private final Provider<OrchestrationService> orchestrationServiceProvider;
    private final Provider<SiteConfigHolder> siteConfigHolderProvider;
    private final Provider<Stumper> stumperProvider;
    private final Provider<Telemetry> telemetryProvider;
    private final Provider<LocalStorage> unsecureStorageProvider;

    private DIModule_ProvideSiteConfigControllerFactory(DIModule module, Provider<Context> appContextProvider, Provider<LocalStorage> unsecureStorageProvider, Provider<IdentityConfig> identityConfigProvider, Provider<OrchestrationService> orchestrationServiceProvider, Provider<SiteConfigHolder> siteConfigHolderProvider, Provider<Telemetry> telemetryProvider, Provider<Stumper> stumperProvider, Provider<CoroutineScope> defaultScopeProvider) {
        this.module = module;
        this.appContextProvider = appContextProvider;
        this.unsecureStorageProvider = unsecureStorageProvider;
        this.identityConfigProvider = identityConfigProvider;
        this.orchestrationServiceProvider = orchestrationServiceProvider;
        this.siteConfigHolderProvider = siteConfigHolderProvider;
        this.telemetryProvider = telemetryProvider;
        this.stumperProvider = stumperProvider;
        this.defaultScopeProvider = defaultScopeProvider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public SiteConfigController m371get() {
        return provideSiteConfigController(this.module, (Context) this.appContextProvider.get(), (LocalStorage) this.unsecureStorageProvider.get(), (IdentityConfig) this.identityConfigProvider.get(), (OrchestrationService) this.orchestrationServiceProvider.get(), (SiteConfigHolder) this.siteConfigHolderProvider.get(), (Telemetry) this.telemetryProvider.get(), (Stumper) this.stumperProvider.get(), (CoroutineScope) this.defaultScopeProvider.get());
    }

    public static DIModule_ProvideSiteConfigControllerFactory create(DIModule module, Provider<Context> appContextProvider, Provider<LocalStorage> unsecureStorageProvider, Provider<IdentityConfig> identityConfigProvider, Provider<OrchestrationService> orchestrationServiceProvider, Provider<SiteConfigHolder> siteConfigHolderProvider, Provider<Telemetry> telemetryProvider, Provider<Stumper> stumperProvider, Provider<CoroutineScope> defaultScopeProvider) {
        return new DIModule_ProvideSiteConfigControllerFactory(module, appContextProvider, unsecureStorageProvider, identityConfigProvider, orchestrationServiceProvider, siteConfigHolderProvider, telemetryProvider, stumperProvider, defaultScopeProvider);
    }

    public static SiteConfigController provideSiteConfigController(DIModule instance, Context appContext, LocalStorage unsecureStorage, IdentityConfig identityConfig, OrchestrationService orchestrationService, SiteConfigHolder siteConfigHolder, Telemetry telemetry, Stumper stumper, CoroutineScope defaultScope) {
        return (SiteConfigController) Preconditions.checkNotNullFromProvides(instance.provideSiteConfigController(appContext, unsecureStorage, identityConfig, orchestrationService, siteConfigHolder, telemetry, stumper, defaultScope));
    }
}
