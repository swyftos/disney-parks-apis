package com.disney.id.android.telemetry;

import android.content.Context;
import bl0.b;
import com.disney.id.android.core.configuration.IdentityConfig;
import com.disney.id.android.core.deviceregistration.RegisteredDeviceHolder;
import com.disney.id.android.core.scalp.SiteConfigHolder;
import com.disney.id.android.core.swid.SWID;
import com.disney.id.android.dependencyinjection.DIModule;
import com.disney.id.android.storage.LocalStorage;
import dl0.j;
import javax.inject.Named;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class IdentityTelemetry_MembersInjector implements b<IdentityTelemetry> {
    private final j<Context> contextProvider;
    private final j<EventQueue> eventQueueProvider;
    private final j<IdentityConfig> identityConfigProvider;
    private final j<RegisteredDeviceHolder> registeredDeviceHolderProvider;
    private final j<SiteConfigHolder> siteConfigHolderProvider;
    private final j<SWID> swidProvider;
    private final j<LocalStorage> unsecureStorageProvider;

    private IdentityTelemetry_MembersInjector(j<LocalStorage> jVar, j<RegisteredDeviceHolder> jVar2, j<SWID> jVar3, j<Context> jVar4, j<EventQueue> jVar5, j<IdentityConfig> jVar6, j<SiteConfigHolder> jVar7) {
        this.unsecureStorageProvider = jVar;
        this.registeredDeviceHolderProvider = jVar2;
        this.swidProvider = jVar3;
        this.contextProvider = jVar4;
        this.eventQueueProvider = jVar5;
        this.identityConfigProvider = jVar6;
        this.siteConfigHolderProvider = jVar7;
    }

    public static b<IdentityTelemetry> create(j<LocalStorage> jVar, j<RegisteredDeviceHolder> jVar2, j<SWID> jVar3, j<Context> jVar4, j<EventQueue> jVar5, j<IdentityConfig> jVar6, j<SiteConfigHolder> jVar7) {
        return new IdentityTelemetry_MembersInjector(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7);
    }

    public static void injectContext(IdentityTelemetry identityTelemetry, Context context) {
        identityTelemetry.context = context;
    }

    public static void injectEventQueue(IdentityTelemetry identityTelemetry, EventQueue eventQueue) {
        identityTelemetry.eventQueue = eventQueue;
    }

    public static void injectIdentityConfig(IdentityTelemetry identityTelemetry, IdentityConfig identityConfig) {
        identityTelemetry.identityConfig = identityConfig;
    }

    public static void injectRegisteredDeviceHolder(IdentityTelemetry identityTelemetry, RegisteredDeviceHolder registeredDeviceHolder) {
        identityTelemetry.registeredDeviceHolder = registeredDeviceHolder;
    }

    public static void injectSiteConfigHolder(IdentityTelemetry identityTelemetry, SiteConfigHolder siteConfigHolder) {
        identityTelemetry.siteConfigHolder = siteConfigHolder;
    }

    public static void injectSwid(IdentityTelemetry identityTelemetry, SWID swid) {
        identityTelemetry.swid = swid;
    }

    @Named(DIModule.UNSECURE_STORAGE)
    public static void injectUnsecureStorage(IdentityTelemetry identityTelemetry, LocalStorage localStorage) {
        identityTelemetry.unsecureStorage = localStorage;
    }

    public void injectMembers(IdentityTelemetry identityTelemetry) {
        injectUnsecureStorage(identityTelemetry, (LocalStorage) this.unsecureStorageProvider.get());
        injectRegisteredDeviceHolder(identityTelemetry, (RegisteredDeviceHolder) this.registeredDeviceHolderProvider.get());
        injectSwid(identityTelemetry, (SWID) this.swidProvider.get());
        injectContext(identityTelemetry, (Context) this.contextProvider.get());
        injectEventQueue(identityTelemetry, (EventQueue) this.eventQueueProvider.get());
        injectIdentityConfig(identityTelemetry, (IdentityConfig) this.identityConfigProvider.get());
        injectSiteConfigHolder(identityTelemetry, (SiteConfigHolder) this.siteConfigHolderProvider.get());
    }
}
