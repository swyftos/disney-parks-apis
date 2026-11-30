package com.disney.id.android.telemetry;

import com.disney.id.android.core.deviceregistration.RegisteredDeviceHolder;
import com.disney.id.android.core.logging.Stumper;
import com.disney.id.android.core.scalp.SiteConfigHolder;
import com.disney.id.android.dependencyinjection.DIModule;
import com.disney.id.android.storage.LocalStorage;
import com.disney.id.android.telemetry.persistence.TelemetryDatabase;
import dagger.MembersInjector;
import dagger.internal.Provider;
import javax.inject.Named;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public final class TelemetryEventQueue_MembersInjector implements MembersInjector<TelemetryEventQueue> {
    private final Provider<TelemetryDatabase> eventDatabaseProvider;
    private final Provider<RegisteredDeviceHolder> registeredDeviceHolderProvider;
    private final Provider<Sender> senderProvider;
    private final Provider<SiteConfigHolder> siteConfigHolderProvider;
    private final Provider<Stumper> stumperProvider;
    private final Provider<LocalStorage> unsecureStorageProvider;

    private TelemetryEventQueue_MembersInjector(Provider<Sender> senderProvider, Provider<TelemetryDatabase> eventDatabaseProvider, Provider<SiteConfigHolder> siteConfigHolderProvider, Provider<Stumper> stumperProvider, Provider<LocalStorage> unsecureStorageProvider, Provider<RegisteredDeviceHolder> registeredDeviceHolderProvider) {
        this.senderProvider = senderProvider;
        this.eventDatabaseProvider = eventDatabaseProvider;
        this.siteConfigHolderProvider = siteConfigHolderProvider;
        this.stumperProvider = stumperProvider;
        this.unsecureStorageProvider = unsecureStorageProvider;
        this.registeredDeviceHolderProvider = registeredDeviceHolderProvider;
    }

    public static MembersInjector<TelemetryEventQueue> create(Provider<Sender> senderProvider, Provider<TelemetryDatabase> eventDatabaseProvider, Provider<SiteConfigHolder> siteConfigHolderProvider, Provider<Stumper> stumperProvider, Provider<LocalStorage> unsecureStorageProvider, Provider<RegisteredDeviceHolder> registeredDeviceHolderProvider) {
        return new TelemetryEventQueue_MembersInjector(senderProvider, eventDatabaseProvider, siteConfigHolderProvider, stumperProvider, unsecureStorageProvider, registeredDeviceHolderProvider);
    }

    public void injectMembers(TelemetryEventQueue instance) {
        injectSender(instance, (Sender) this.senderProvider.get());
        injectEventDatabase(instance, (TelemetryDatabase) this.eventDatabaseProvider.get());
        injectSiteConfigHolder(instance, (SiteConfigHolder) this.siteConfigHolderProvider.get());
        injectStumper(instance, (Stumper) this.stumperProvider.get());
        injectUnsecureStorage(instance, (LocalStorage) this.unsecureStorageProvider.get());
        injectRegisteredDeviceHolder(instance, (RegisteredDeviceHolder) this.registeredDeviceHolderProvider.get());
    }

    public static void injectSender(TelemetryEventQueue instance, Sender sender) {
        instance.sender = sender;
    }

    public static void injectEventDatabase(TelemetryEventQueue instance, TelemetryDatabase eventDatabase) {
        instance.eventDatabase = eventDatabase;
    }

    public static void injectSiteConfigHolder(TelemetryEventQueue instance, SiteConfigHolder siteConfigHolder) {
        instance.siteConfigHolder = siteConfigHolder;
    }

    public static void injectStumper(TelemetryEventQueue instance, Stumper stumper) {
        instance.stumper = stumper;
    }

    @Named(DIModule.UNSECURE_STORAGE)
    public static void injectUnsecureStorage(TelemetryEventQueue instance, LocalStorage unsecureStorage) {
        instance.unsecureStorage = unsecureStorage;
    }

    public static void injectRegisteredDeviceHolder(TelemetryEventQueue instance, RegisteredDeviceHolder registeredDeviceHolder) {
        instance.registeredDeviceHolder = registeredDeviceHolder;
    }
}
