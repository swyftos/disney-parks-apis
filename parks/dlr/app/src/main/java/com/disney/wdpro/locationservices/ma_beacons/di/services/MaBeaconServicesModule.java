package com.disney.wdpro.locationservices.ma_beacons.di.services;

import com.disney.wdpro.itinerary_cache.analytics.ItineraryCacheAnalyticsUtils;
import com.disney.wdpro.locationservices.ma_beacons.manager.definitions.MaBeaconConfig;
import com.disney.wdpro.locationservices.ma_beacons.manager.definitions.MaBeaconManager;
import com.disney.wdpro.locationservices.ma_beacons.manager.definitions.MaBeaconMonitor;
import com.disney.wdpro.locationservices.ma_beacons.manager.definitions.MaBeaconRegion;
import com.disney.wdpro.locationservices.ma_beacons.models.ScanConfig;
import com.disney.wdpro.locationservices.ma_beacons.providers.MaBeaconServiceProvider;
import e5.d;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import zm0.i;
import zm0.k;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u0007J\u0016\u0010\t\u001a\u00020\n2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\u0007H\u0007J\u0016\u0010\r\u001a\u00020\u000e2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00100\u0007H\u0007¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/locationservices/ma_beacons/di/services/MaBeaconServicesModule;", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "<init>", "()V", "provideBeaconMonitorInstance", "Lcom/disney/wdpro/locationservices/ma_beacons/manager/definitions/MaBeaconMonitor;", "maBeaconMonitorProvider", "Ljava/util/Optional;", "Lcom/disney/wdpro/locationservices/ma_beacons/providers/MaBeaconServiceProvider$MaBeaconMonitorProvider;", "provideBeaconManagerInstance", "Lcom/disney/wdpro/locationservices/ma_beacons/manager/definitions/MaBeaconManager;", "maBeaconManagerProvider", "Lcom/disney/wdpro/locationservices/ma_beacons/providers/MaBeaconServiceProvider$MaBeaconManagerProvider;", "provideBeaconConfigInstance", "Lcom/disney/wdpro/locationservices/ma_beacons/manager/definitions/MaBeaconConfig;", "maBeaconConfigProvider", "Lcom/disney/wdpro/locationservices/ma_beacons/providers/MaBeaconServiceProvider$MaBeaconConfigProvider;", "ma-beacon_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class MaBeaconServicesModule {
    @Singleton
    @NotNull
    public final MaBeaconConfig provideBeaconConfigInstance(@NotNull Optional<MaBeaconServiceProvider.MaBeaconConfigProvider> maBeaconConfigProvider) {
        Intrinsics.checkNotNullParameter(maBeaconConfigProvider, "maBeaconConfigProvider");
        return maBeaconConfigProvider.isPresent() ? maBeaconConfigProvider.get().getBeaconConfig() : new MaBeaconConfig() { // from class: com.disney.wdpro.locationservices.ma_beacons.di.services.MaBeaconServicesModule.provideBeaconConfigInstance.1
            @Override // com.disney.wdpro.locationservices.ma_beacons.manager.definitions.MaBeaconConfig
            public Object getConfig(String name) {
                Intrinsics.checkNotNullParameter(name, "name");
                return null;
            }

            @Override // com.disney.wdpro.locationservices.ma_beacons.manager.definitions.MaBeaconConfig
            public boolean loadFrom(String content) {
                Intrinsics.checkNotNullParameter(content, "content");
                return true;
            }

            @Override // com.disney.wdpro.locationservices.ma_beacons.manager.definitions.MaBeaconConfig
            public MaBeaconConfig.BeaconConfigListener registerListener(String name, MaBeaconConfig.BeaconConfigListener beaconConfigListener) {
                Intrinsics.checkNotNullParameter(name, "name");
                Intrinsics.checkNotNullParameter(beaconConfigListener, "beaconConfigListener");
                return null;
            }

            @Override // com.disney.wdpro.locationservices.ma_beacons.manager.definitions.MaBeaconConfig
            public MaBeaconConfig.BeaconConfigListener unregisterListener(String name) {
                Intrinsics.checkNotNullParameter(name, "name");
                return null;
            }
        };
    }

    @Singleton
    @NotNull
    public final MaBeaconManager provideBeaconManagerInstance(@NotNull Optional<MaBeaconServiceProvider.MaBeaconManagerProvider> maBeaconManagerProvider) {
        Intrinsics.checkNotNullParameter(maBeaconManagerProvider, "maBeaconManagerProvider");
        return maBeaconManagerProvider.isPresent() ? maBeaconManagerProvider.get().getBeaconManager() : new MaBeaconManager() { // from class: com.disney.wdpro.locationservices.ma_beacons.di.services.MaBeaconServicesModule.provideBeaconManagerInstance.1
            @Override // com.disney.wdpro.locationservices.ma_beacons.manager.definitions.MaBeaconManager
            /* JADX INFO: renamed from: addMonitorNotifier-IoAF18A, reason: not valid java name */
            public Object mo191addMonitorNotifierIoAF18A(MaBeaconMonitor monitorNotifier) {
                Intrinsics.checkNotNullParameter(monitorNotifier, "monitorNotifier");
                return Result.constructor-impl(monitorNotifier);
            }

            @Override // com.disney.wdpro.locationservices.ma_beacons.manager.definitions.MaBeaconManager
            public void enableSimulatedBeacons(boolean enabled) {
            }

            @Override // com.disney.wdpro.locationservices.ma_beacons.manager.definitions.MaBeaconManager
            public List<MaBeaconMonitor> getMonitors() {
                return new ArrayList();
            }

            @Override // com.disney.wdpro.locationservices.ma_beacons.manager.definitions.MaBeaconManager
            public ScanConfig getScanConfig() {
                return new ScanConfig(0L, 0L, 0L, 0L, null, 31, null);
            }

            @Override // com.disney.wdpro.locationservices.ma_beacons.manager.definitions.MaBeaconManager
            public void setScanConfig(ScanConfig scanConfig) {
                Intrinsics.checkNotNullParameter(scanConfig, "value");
            }

            @Override // com.disney.wdpro.locationservices.ma_beacons.manager.definitions.MaBeaconManager
            /* JADX INFO: renamed from: startMonitoring-IoAF18A, reason: not valid java name */
            public Object mo192startMonitoringIoAF18A(MaBeaconRegion... beaconRegions) {
                Intrinsics.checkNotNullParameter(beaconRegions, "beaconRegions");
                Result.Companion companion = Result.Companion;
                return Result.constructor-impl(CollectionsKt.emptyList());
            }

            @Override // com.disney.wdpro.locationservices.ma_beacons.manager.definitions.MaBeaconManager
            public void stopAllMonitoring() {
            }

            @Override // com.disney.wdpro.locationservices.ma_beacons.manager.definitions.MaBeaconManager
            /* JADX INFO: renamed from: stopMonitoring-IoAF18A, reason: not valid java name */
            public Object mo193stopMonitoringIoAF18A(MaBeaconMonitor... monitors) {
                Intrinsics.checkNotNullParameter(monitors, "monitors");
                Result.Companion companion = Result.Companion;
                return Result.constructor-impl(CollectionsKt.emptyList());
            }
        };
    }

    @Singleton
    @NotNull
    public final MaBeaconMonitor provideBeaconMonitorInstance(@NotNull Optional<MaBeaconServiceProvider.MaBeaconMonitorProvider> maBeaconMonitorProvider) {
        Intrinsics.checkNotNullParameter(maBeaconMonitorProvider, "maBeaconMonitorProvider");
        return maBeaconMonitorProvider.isPresent() ? maBeaconMonitorProvider.get().getBeaconMonitor() : new MaBeaconMonitor() { // from class: com.disney.wdpro.locationservices.ma_beacons.di.services.MaBeaconServicesModule.provideBeaconMonitorInstance.1
            @Override // com.disney.wdpro.locationservices.ma_beacons.manager.definitions.MaBeaconMonitor
            public void beaconDetected(MaBeaconRegion beaconRegion) {
                Intrinsics.checkNotNullParameter(beaconRegion, "beaconRegion");
            }

            @Override // com.disney.wdpro.locationservices.ma_beacons.manager.definitions.MaBeaconMonitor
            public void beaconNotDetected(MaBeaconRegion beaconRegion) {
                Intrinsics.checkNotNullParameter(beaconRegion, "beaconRegion");
            }

            @Override // com.disney.wdpro.locationservices.ma_beacons.manager.definitions.MaBeaconMonitor
            public i<List<MaBeaconRegion>> enteredBeaconRegionsFlow() {
                return k.y();
            }

            @Override // com.disney.wdpro.locationservices.ma_beacons.manager.definitions.MaBeaconMonitor
            public d<MaBeaconRegion> getDetectedBeacons() {
                return new d<>();
            }

            @Override // com.disney.wdpro.locationservices.ma_beacons.manager.definitions.MaBeaconMonitor
            public String getId() {
                return "MaBeaconServicesModule";
            }

            @Override // com.disney.wdpro.locationservices.ma_beacons.manager.definitions.MaBeaconMonitor
            public d<MaBeaconMonitor.BeaconMonitorNotifier> getMonitorNames() {
                return new d<>();
            }

            @Override // com.disney.wdpro.locationservices.ma_beacons.manager.definitions.MaBeaconMonitor
            /* JADX INFO: renamed from: registerNotifier-gIAlu-s, reason: not valid java name */
            public Object mo194registerNotifiergIAlus(String name, MaBeaconMonitor.BeaconMonitorNotifier beaconMonitorNotifier) {
                Intrinsics.checkNotNullParameter(name, "name");
                Intrinsics.checkNotNullParameter(beaconMonitorNotifier, "beaconMonitorNotifier");
                return Result.constructor-impl(beaconMonitorNotifier);
            }

            @Override // com.disney.wdpro.locationservices.ma_beacons.manager.definitions.MaBeaconMonitor
            /* JADX INFO: renamed from: unregisterNotifier-IoAF18A, reason: not valid java name */
            public Object mo195unregisterNotifierIoAF18A(String name) {
                Intrinsics.checkNotNullParameter(name, "name");
                return Result.constructor-impl((Object) null);
            }
        };
    }
}
