package com.disney.id.android;

import com.disney.id.android.core.configuration.IdentityConfig;
import com.disney.id.android.core.deviceregistration.RegisteredDeviceHolder;
import com.disney.id.android.core.guest.GuestHolder;
import com.disney.id.android.core.logging.Stumper;
import com.disney.id.android.core.scalp.SiteConfigController;
import com.disney.id.android.core.scalp.SiteConfigHolder;
import com.disney.id.android.dependencyinjection.DIModule;
import com.disney.id.android.storage.LocalStorage;
import com.disney.id.android.telemetry.Telemetry;
import com.disney.id.android.telemetry.TelemetryHolder;
import dagger.MembersInjector;
import dagger.internal.Provider;
import javax.inject.Named;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public final class Identity_MembersInjector implements MembersInjector<Identity> {
    private final Provider<CoroutineScope> defaultScopeProvider;
    private final Provider<RegisteredDeviceHolder> deviceHolderProvider;
    private final Provider<GuestHolder> guestHolderProvider;
    private final Provider<IdentityConfig> identityConfigProvider;
    private final Provider<com.disney.id.android.core.migration.MigrationHandler> migrationHandlerProvider;
    private final Provider<com.disney.id.android.session.Session> sessionProvider;
    private final Provider<SiteConfigController> siteConfigControllerProvider;
    private final Provider<SiteConfigHolder> siteConfigHolderProvider;
    private final Provider<Stumper> stumperProvider;
    private final Provider<com.disney.id.android.core.swid.SWID> swidProvider;
    private final Provider<TelemetryHolder> telemetryHolderProvider;
    private final Provider<Telemetry> telemetryProvider;
    private final Provider<LocalStorage> unsecureStorageProvider;

    private Identity_MembersInjector(Provider<com.disney.id.android.core.swid.SWID> swidProvider, Provider<GuestHolder> guestHolderProvider, Provider<SiteConfigController> siteConfigControllerProvider, Provider<com.disney.id.android.session.Session> sessionProvider, Provider<SiteConfigHolder> siteConfigHolderProvider, Provider<Telemetry> telemetryProvider, Provider<CoroutineScope> defaultScopeProvider, Provider<Stumper> stumperProvider, Provider<IdentityConfig> identityConfigProvider, Provider<TelemetryHolder> telemetryHolderProvider, Provider<com.disney.id.android.core.migration.MigrationHandler> migrationHandlerProvider, Provider<RegisteredDeviceHolder> deviceHolderProvider, Provider<LocalStorage> unsecureStorageProvider) {
        this.swidProvider = swidProvider;
        this.guestHolderProvider = guestHolderProvider;
        this.siteConfigControllerProvider = siteConfigControllerProvider;
        this.sessionProvider = sessionProvider;
        this.siteConfigHolderProvider = siteConfigHolderProvider;
        this.telemetryProvider = telemetryProvider;
        this.defaultScopeProvider = defaultScopeProvider;
        this.stumperProvider = stumperProvider;
        this.identityConfigProvider = identityConfigProvider;
        this.telemetryHolderProvider = telemetryHolderProvider;
        this.migrationHandlerProvider = migrationHandlerProvider;
        this.deviceHolderProvider = deviceHolderProvider;
        this.unsecureStorageProvider = unsecureStorageProvider;
    }

    public static MembersInjector<Identity> create(Provider<com.disney.id.android.core.swid.SWID> swidProvider, Provider<GuestHolder> guestHolderProvider, Provider<SiteConfigController> siteConfigControllerProvider, Provider<com.disney.id.android.session.Session> sessionProvider, Provider<SiteConfigHolder> siteConfigHolderProvider, Provider<Telemetry> telemetryProvider, Provider<CoroutineScope> defaultScopeProvider, Provider<Stumper> stumperProvider, Provider<IdentityConfig> identityConfigProvider, Provider<TelemetryHolder> telemetryHolderProvider, Provider<com.disney.id.android.core.migration.MigrationHandler> migrationHandlerProvider, Provider<RegisteredDeviceHolder> deviceHolderProvider, Provider<LocalStorage> unsecureStorageProvider) {
        return new Identity_MembersInjector(swidProvider, guestHolderProvider, siteConfigControllerProvider, sessionProvider, siteConfigHolderProvider, telemetryProvider, defaultScopeProvider, stumperProvider, identityConfigProvider, telemetryHolderProvider, migrationHandlerProvider, deviceHolderProvider, unsecureStorageProvider);
    }

    public void injectMembers(Identity instance) {
        injectSwid(instance, (com.disney.id.android.core.swid.SWID) this.swidProvider.get());
        injectGuestHolder(instance, (GuestHolder) this.guestHolderProvider.get());
        injectSiteConfigController(instance, (SiteConfigController) this.siteConfigControllerProvider.get());
        injectSession(instance, (com.disney.id.android.session.Session) this.sessionProvider.get());
        injectSiteConfigHolder(instance, (SiteConfigHolder) this.siteConfigHolderProvider.get());
        injectTelemetry(instance, (Telemetry) this.telemetryProvider.get());
        injectDefaultScope(instance, (CoroutineScope) this.defaultScopeProvider.get());
        injectStumper(instance, (Stumper) this.stumperProvider.get());
        injectIdentityConfig(instance, (IdentityConfig) this.identityConfigProvider.get());
        injectTelemetryHolder(instance, (TelemetryHolder) this.telemetryHolderProvider.get());
        injectMigrationHandler(instance, (com.disney.id.android.core.migration.MigrationHandler) this.migrationHandlerProvider.get());
        injectDeviceHolder(instance, (RegisteredDeviceHolder) this.deviceHolderProvider.get());
        injectUnsecureStorage(instance, (LocalStorage) this.unsecureStorageProvider.get());
    }

    public static void injectSwid(Identity instance, com.disney.id.android.core.swid.SWID swid) {
        instance.swid = swid;
    }

    public static void injectGuestHolder(Identity instance, GuestHolder guestHolder) {
        instance.guestHolder = guestHolder;
    }

    public static void injectSiteConfigController(Identity instance, SiteConfigController siteConfigController) {
        instance.siteConfigController = siteConfigController;
    }

    public static void injectSession(Identity instance, com.disney.id.android.session.Session session) {
        instance.session = session;
    }

    public static void injectSiteConfigHolder(Identity instance, SiteConfigHolder siteConfigHolder) {
        instance.siteConfigHolder = siteConfigHolder;
    }

    public static void injectTelemetry(Identity instance, Telemetry telemetry) {
        instance.telemetry = telemetry;
    }

    public static void injectDefaultScope(Identity instance, CoroutineScope defaultScope) {
        instance.defaultScope = defaultScope;
    }

    public static void injectStumper(Identity instance, Stumper stumper) {
        instance.stumper = stumper;
    }

    public static void injectIdentityConfig(Identity instance, IdentityConfig identityConfig) {
        instance.identityConfig = identityConfig;
    }

    public static void injectTelemetryHolder(Identity instance, TelemetryHolder telemetryHolder) {
        instance.telemetryHolder = telemetryHolder;
    }

    public static void injectMigrationHandler(Identity instance, com.disney.id.android.core.migration.MigrationHandler migrationHandler) {
        instance.migrationHandler = migrationHandler;
    }

    public static void injectDeviceHolder(Identity instance, RegisteredDeviceHolder deviceHolder) {
        instance.deviceHolder = deviceHolder;
    }

    @Named(DIModule.UNSECURE_STORAGE)
    public static void injectUnsecureStorage(Identity instance, LocalStorage unsecureStorage) {
        instance.unsecureStorage = unsecureStorage;
    }
}
