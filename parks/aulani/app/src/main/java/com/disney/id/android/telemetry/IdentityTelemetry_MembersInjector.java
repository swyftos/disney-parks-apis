package com.disney.id.android.telemetry;

import android.content.Context;
import com.disney.id.android.core.configuration.IdentityConfig;
import com.disney.id.android.core.deviceregistration.RegisteredDeviceHolder;
import com.disney.id.android.core.scalp.SiteConfigHolder;
import com.disney.id.android.core.swid.SWID;
import com.disney.id.android.dependencyinjection.DIModule;
import com.disney.id.android.storage.LocalStorage;
import dagger.MembersInjector;
import dagger.internal.Provider;
import javax.inject.Named;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public final class IdentityTelemetry_MembersInjector implements MembersInjector<IdentityTelemetry> {
    private final Provider<Context> contextProvider;
    private final Provider<EventQueue> eventQueueProvider;
    private final Provider<IdentityConfig> identityConfigProvider;
    private final Provider<RegisteredDeviceHolder> registeredDeviceHolderProvider;
    private final Provider<SiteConfigHolder> siteConfigHolderProvider;
    private final Provider<SWID> swidProvider;
    private final Provider<LocalStorage> unsecureStorageProvider;

    private IdentityTelemetry_MembersInjector(Provider<LocalStorage> unsecureStorageProvider, Provider<RegisteredDeviceHolder> registeredDeviceHolderProvider, Provider<SWID> swidProvider, Provider<Context> contextProvider, Provider<EventQueue> eventQueueProvider, Provider<IdentityConfig> identityConfigProvider, Provider<SiteConfigHolder> siteConfigHolderProvider) {
        this.unsecureStorageProvider = unsecureStorageProvider;
        this.registeredDeviceHolderProvider = registeredDeviceHolderProvider;
        this.swidProvider = swidProvider;
        this.contextProvider = contextProvider;
        this.eventQueueProvider = eventQueueProvider;
        this.identityConfigProvider = identityConfigProvider;
        this.siteConfigHolderProvider = siteConfigHolderProvider;
    }

    public static MembersInjector<IdentityTelemetry> create(Provider<LocalStorage> unsecureStorageProvider, Provider<RegisteredDeviceHolder> registeredDeviceHolderProvider, Provider<SWID> swidProvider, Provider<Context> contextProvider, Provider<EventQueue> eventQueueProvider, Provider<IdentityConfig> identityConfigProvider, Provider<SiteConfigHolder> siteConfigHolderProvider) {
        return new IdentityTelemetry_MembersInjector(unsecureStorageProvider, registeredDeviceHolderProvider, swidProvider, contextProvider, eventQueueProvider, identityConfigProvider, siteConfigHolderProvider);
    }

    public void injectMembers(IdentityTelemetry instance) {
        injectUnsecureStorage(instance, (LocalStorage) this.unsecureStorageProvider.get());
        injectRegisteredDeviceHolder(instance, (RegisteredDeviceHolder) this.registeredDeviceHolderProvider.get());
        injectSwid(instance, (SWID) this.swidProvider.get());
        injectContext(instance, (Context) this.contextProvider.get());
        injectEventQueue(instance, (EventQueue) this.eventQueueProvider.get());
        injectIdentityConfig(instance, (IdentityConfig) this.identityConfigProvider.get());
        injectSiteConfigHolder(instance, (SiteConfigHolder) this.siteConfigHolderProvider.get());
    }

    @Named(DIModule.UNSECURE_STORAGE)
    public static void injectUnsecureStorage(IdentityTelemetry instance, LocalStorage unsecureStorage) {
        instance.unsecureStorage = unsecureStorage;
    }

    public static void injectRegisteredDeviceHolder(IdentityTelemetry instance, RegisteredDeviceHolder registeredDeviceHolder) {
        instance.registeredDeviceHolder = registeredDeviceHolder;
    }

    public static void injectSwid(IdentityTelemetry instance, SWID swid) {
        instance.swid = swid;
    }

    public static void injectContext(IdentityTelemetry instance, Context context) {
        instance.context = context;
    }

    public static void injectEventQueue(IdentityTelemetry instance, EventQueue eventQueue) {
        instance.eventQueue = eventQueue;
    }

    public static void injectIdentityConfig(IdentityTelemetry instance, IdentityConfig identityConfig) {
        instance.identityConfig = identityConfig;
    }

    public static void injectSiteConfigHolder(IdentityTelemetry instance, SiteConfigHolder siteConfigHolder) {
        instance.siteConfigHolder = siteConfigHolder;
    }
}
