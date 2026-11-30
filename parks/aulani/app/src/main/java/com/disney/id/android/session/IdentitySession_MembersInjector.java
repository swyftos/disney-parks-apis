package com.disney.id.android.session;

import com.disney.id.android.core.configuration.IdentityConfig;
import com.disney.id.android.core.deviceregistration.RegisteredDeviceHolder;
import com.disney.id.android.core.guest.GuestHolder;
import com.disney.id.android.core.logging.Stumper;
import com.disney.id.android.core.scalp.SiteConfigHolder;
import com.disney.id.android.core.swid.SWID;
import com.disney.id.android.dependencyinjection.DIModule;
import com.disney.id.android.network.IdentityProviderService;
import com.disney.id.android.network.OrchestrationService;
import com.disney.id.android.storage.LocalStorage;
import com.disney.id.android.telemetry.Telemetry;
import dagger.MembersInjector;
import dagger.internal.Provider;
import javax.inject.Named;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public final class IdentitySession_MembersInjector implements MembersInjector<IdentitySession> {
    private final Provider<CoroutineScope> defaultScopeProvider;
    private final Provider<GuestHolder> guestHolderProvider;
    private final Provider<IdentityConfig> identityConfigProvider;
    private final Provider<IdentityProviderService> identityProviderServiceProvider;
    private final Provider<OrchestrationService> orchestrationServiceProvider;
    private final Provider<CoroutineScope> refreshTokenScopeProvider;
    private final Provider<RegisteredDeviceHolder> registeredDeviceHolderProvider;
    private final Provider<LocalStorage> secureStorageProvider;
    private final Provider<SiteConfigHolder> siteConfigHolderProvider;
    private final Provider<Stumper> stumperProvider;
    private final Provider<SWID> swidProvider;
    private final Provider<Telemetry> telemetryProvider;
    private final Provider<LocalStorage> unsecureStorageProvider;

    private IdentitySession_MembersInjector(Provider<GuestHolder> guestHolderProvider, Provider<LocalStorage> secureStorageProvider, Provider<LocalStorage> unsecureStorageProvider, Provider<SWID> swidProvider, Provider<Stumper> stumperProvider, Provider<Telemetry> telemetryProvider, Provider<IdentityConfig> identityConfigProvider, Provider<CoroutineScope> defaultScopeProvider, Provider<IdentityProviderService> identityProviderServiceProvider, Provider<OrchestrationService> orchestrationServiceProvider, Provider<SiteConfigHolder> siteConfigHolderProvider, Provider<CoroutineScope> refreshTokenScopeProvider, Provider<RegisteredDeviceHolder> registeredDeviceHolderProvider) {
        this.guestHolderProvider = guestHolderProvider;
        this.secureStorageProvider = secureStorageProvider;
        this.unsecureStorageProvider = unsecureStorageProvider;
        this.swidProvider = swidProvider;
        this.stumperProvider = stumperProvider;
        this.telemetryProvider = telemetryProvider;
        this.identityConfigProvider = identityConfigProvider;
        this.defaultScopeProvider = defaultScopeProvider;
        this.identityProviderServiceProvider = identityProviderServiceProvider;
        this.orchestrationServiceProvider = orchestrationServiceProvider;
        this.siteConfigHolderProvider = siteConfigHolderProvider;
        this.refreshTokenScopeProvider = refreshTokenScopeProvider;
        this.registeredDeviceHolderProvider = registeredDeviceHolderProvider;
    }

    public static MembersInjector<IdentitySession> create(Provider<GuestHolder> guestHolderProvider, Provider<LocalStorage> secureStorageProvider, Provider<LocalStorage> unsecureStorageProvider, Provider<SWID> swidProvider, Provider<Stumper> stumperProvider, Provider<Telemetry> telemetryProvider, Provider<IdentityConfig> identityConfigProvider, Provider<CoroutineScope> defaultScopeProvider, Provider<IdentityProviderService> identityProviderServiceProvider, Provider<OrchestrationService> orchestrationServiceProvider, Provider<SiteConfigHolder> siteConfigHolderProvider, Provider<CoroutineScope> refreshTokenScopeProvider, Provider<RegisteredDeviceHolder> registeredDeviceHolderProvider) {
        return new IdentitySession_MembersInjector(guestHolderProvider, secureStorageProvider, unsecureStorageProvider, swidProvider, stumperProvider, telemetryProvider, identityConfigProvider, defaultScopeProvider, identityProviderServiceProvider, orchestrationServiceProvider, siteConfigHolderProvider, refreshTokenScopeProvider, registeredDeviceHolderProvider);
    }

    public void injectMembers(IdentitySession instance) {
        injectGuestHolder(instance, (GuestHolder) this.guestHolderProvider.get());
        injectSecureStorage(instance, (LocalStorage) this.secureStorageProvider.get());
        injectUnsecureStorage(instance, (LocalStorage) this.unsecureStorageProvider.get());
        injectSwid(instance, (SWID) this.swidProvider.get());
        injectStumper(instance, (Stumper) this.stumperProvider.get());
        injectTelemetry(instance, (Telemetry) this.telemetryProvider.get());
        injectIdentityConfig(instance, (IdentityConfig) this.identityConfigProvider.get());
        injectDefaultScope(instance, (CoroutineScope) this.defaultScopeProvider.get());
        injectIdentityProviderService(instance, (IdentityProviderService) this.identityProviderServiceProvider.get());
        injectOrchestrationService(instance, (OrchestrationService) this.orchestrationServiceProvider.get());
        injectSiteConfigHolder(instance, (SiteConfigHolder) this.siteConfigHolderProvider.get());
        injectRefreshTokenScope(instance, (CoroutineScope) this.refreshTokenScopeProvider.get());
        injectRegisteredDeviceHolder(instance, (RegisteredDeviceHolder) this.registeredDeviceHolderProvider.get());
    }

    public static void injectGuestHolder(IdentitySession instance, GuestHolder guestHolder) {
        instance.guestHolder = guestHolder;
    }

    @Named(DIModule.SECURE_STORAGE)
    public static void injectSecureStorage(IdentitySession instance, LocalStorage secureStorage) {
        instance.secureStorage = secureStorage;
    }

    @Named(DIModule.UNSECURE_STORAGE)
    public static void injectUnsecureStorage(IdentitySession instance, LocalStorage unsecureStorage) {
        instance.unsecureStorage = unsecureStorage;
    }

    public static void injectSwid(IdentitySession instance, SWID swid) {
        instance.swid = swid;
    }

    public static void injectStumper(IdentitySession instance, Stumper stumper) {
        instance.stumper = stumper;
    }

    public static void injectTelemetry(IdentitySession instance, Telemetry telemetry) {
        instance.telemetry = telemetry;
    }

    public static void injectIdentityConfig(IdentitySession instance, IdentityConfig identityConfig) {
        instance.identityConfig = identityConfig;
    }

    public static void injectDefaultScope(IdentitySession instance, CoroutineScope defaultScope) {
        instance.defaultScope = defaultScope;
    }

    public static void injectIdentityProviderService(IdentitySession instance, IdentityProviderService identityProviderService) {
        instance.identityProviderService = identityProviderService;
    }

    public static void injectOrchestrationService(IdentitySession instance, OrchestrationService orchestrationService) {
        instance.orchestrationService = orchestrationService;
    }

    public static void injectSiteConfigHolder(IdentitySession instance, SiteConfigHolder siteConfigHolder) {
        instance.siteConfigHolder = siteConfigHolder;
    }

    @Named(DIModule.REFRESH_TOKEN_SCOPE)
    public static void injectRefreshTokenScope(IdentitySession instance, CoroutineScope refreshTokenScope) {
        instance.refreshTokenScope = refreshTokenScope;
    }

    public static void injectRegisteredDeviceHolder(IdentitySession instance, RegisteredDeviceHolder registeredDeviceHolder) {
        instance.registeredDeviceHolder = registeredDeviceHolder;
    }
}
