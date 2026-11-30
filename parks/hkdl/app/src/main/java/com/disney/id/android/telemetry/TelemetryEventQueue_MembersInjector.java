package com.disney.id.android.telemetry;

import bl0.b;
import com.disney.id.android.core.deviceregistration.RegisteredDeviceHolder;
import com.disney.id.android.core.logging.Stumper;
import com.disney.id.android.core.scalp.SiteConfigHolder;
import com.disney.id.android.dependencyinjection.DIModule;
import com.disney.id.android.storage.LocalStorage;
import com.disney.id.android.telemetry.persistence.TelemetryDatabase;
import dl0.j;
import javax.inject.Named;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class TelemetryEventQueue_MembersInjector implements b<TelemetryEventQueue> {
    private final j<TelemetryDatabase> eventDatabaseProvider;
    private final j<RegisteredDeviceHolder> registeredDeviceHolderProvider;
    private final j<Sender> senderProvider;
    private final j<SiteConfigHolder> siteConfigHolderProvider;
    private final j<Stumper> stumperProvider;
    private final j<LocalStorage> unsecureStorageProvider;

    private TelemetryEventQueue_MembersInjector(j<Sender> jVar, j<TelemetryDatabase> jVar2, j<SiteConfigHolder> jVar3, j<Stumper> jVar4, j<LocalStorage> jVar5, j<RegisteredDeviceHolder> jVar6) {
        this.senderProvider = jVar;
        this.eventDatabaseProvider = jVar2;
        this.siteConfigHolderProvider = jVar3;
        this.stumperProvider = jVar4;
        this.unsecureStorageProvider = jVar5;
        this.registeredDeviceHolderProvider = jVar6;
    }

    public static b<TelemetryEventQueue> create(j<Sender> jVar, j<TelemetryDatabase> jVar2, j<SiteConfigHolder> jVar3, j<Stumper> jVar4, j<LocalStorage> jVar5, j<RegisteredDeviceHolder> jVar6) {
        return new TelemetryEventQueue_MembersInjector(jVar, jVar2, jVar3, jVar4, jVar5, jVar6);
    }

    public static void injectEventDatabase(TelemetryEventQueue telemetryEventQueue, TelemetryDatabase telemetryDatabase) {
        telemetryEventQueue.eventDatabase = telemetryDatabase;
    }

    public static void injectRegisteredDeviceHolder(TelemetryEventQueue telemetryEventQueue, RegisteredDeviceHolder registeredDeviceHolder) {
        telemetryEventQueue.registeredDeviceHolder = registeredDeviceHolder;
    }

    public static void injectSender(TelemetryEventQueue telemetryEventQueue, Sender sender) {
        telemetryEventQueue.sender = sender;
    }

    public static void injectSiteConfigHolder(TelemetryEventQueue telemetryEventQueue, SiteConfigHolder siteConfigHolder) {
        telemetryEventQueue.siteConfigHolder = siteConfigHolder;
    }

    public static void injectStumper(TelemetryEventQueue telemetryEventQueue, Stumper stumper) {
        telemetryEventQueue.stumper = stumper;
    }

    @Named(DIModule.UNSECURE_STORAGE)
    public static void injectUnsecureStorage(TelemetryEventQueue telemetryEventQueue, LocalStorage localStorage) {
        telemetryEventQueue.unsecureStorage = localStorage;
    }

    public void injectMembers(TelemetryEventQueue telemetryEventQueue) {
        injectSender(telemetryEventQueue, (Sender) this.senderProvider.get());
        injectEventDatabase(telemetryEventQueue, (TelemetryDatabase) this.eventDatabaseProvider.get());
        injectSiteConfigHolder(telemetryEventQueue, (SiteConfigHolder) this.siteConfigHolderProvider.get());
        injectStumper(telemetryEventQueue, (Stumper) this.stumperProvider.get());
        injectUnsecureStorage(telemetryEventQueue, (LocalStorage) this.unsecureStorageProvider.get());
        injectRegisteredDeviceHolder(telemetryEventQueue, (RegisteredDeviceHolder) this.registeredDeviceHolderProvider.get());
    }
}
