package com.disney.wdpro.dlr.di;

import android.content.Context;
import com.disney.wdpro.dlr.settings.DLREnvironment;
import com.disney.wdpro.dlr.settings.DLRSecretConfig;
import com.disney.wdpro.locationservices.location_regions.analytics.LocationServicesEventHandler;
import com.disney.wdpro.locationservices.location_regions.configuration.LocationRegionsAnonymousConfiguration;
import com.disney.wdpro.locationservices.location_regions.configuration.LocationRegionsConfiguration;
import com.disney.wdpro.locationservices.location_regions.data.repositories.common.model.RegionLevelDTO;
import com.disney.wdpro.locationservices.location_regions.data.repositories.common.model.SourceDTO;
import com.disney.wdpro.locationservices.location_regions.log.DisneyLocationEventHandler;
import com.disney.wdpro.locationservices.location_regions.services.environment.LocationRegionsEnvironment;
import com.disney.wdpro.magicble.common.MbleFeatureConfig;
import com.disney.wdpro.magicble.settings.LocationRegionsSecretConfig;
import com.disney.wdpro.magicble.settings.MbleSecretConfig;
import java.lang.ref.WeakReference;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0007¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\n\u001a\u00020\tH\u0007¢\u0006\u0004\b\u000f\u0010\u0010J'\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\u0015\u001a\u00020\u0014H\u0007¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0019\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u001b\u0010\u001cJ'\u0010$\u001a\u00020#2\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010\"\u001a\u00020!H\u0007¢\u0006\u0004\b$\u0010%¨\u0006&"}, d2 = {"Lcom/disney/wdpro/dlr/di/j6;", "", "<init>", "()V", "Lcom/disney/wdpro/dlr/settings/DLREnvironment;", "dlrEnvironment", "Lcom/disney/wdpro/magicble/common/MbleFeatureConfig;", "e", "(Lcom/disney/wdpro/dlr/settings/DLREnvironment;)Lcom/disney/wdpro/magicble/common/MbleFeatureConfig;", "Lcom/disney/wdpro/dlr/settings/DLRSecretConfig;", "dlrSecretConfig", "Lcom/disney/wdpro/magicble/settings/MbleSecretConfig;", "f", "(Lcom/disney/wdpro/dlr/settings/DLRSecretConfig;)Lcom/disney/wdpro/magicble/settings/MbleSecretConfig;", "Lcom/disney/wdpro/magicble/settings/LocationRegionsSecretConfig;", "d", "(Lcom/disney/wdpro/dlr/settings/DLRSecretConfig;)Lcom/disney/wdpro/magicble/settings/LocationRegionsSecretConfig;", "Landroid/content/Context;", "context", "locationRegionsSecretConfig", "Lcom/disney/wdpro/park/analytics/i;", "appInstanceIdProvider", "Lcom/disney/wdpro/locationservices/location_regions/configuration/LocationRegionsConfiguration;", "b", "(Landroid/content/Context;Lcom/disney/wdpro/magicble/settings/LocationRegionsSecretConfig;Lcom/disney/wdpro/park/analytics/i;)Lcom/disney/wdpro/locationservices/location_regions/configuration/LocationRegionsConfiguration;", "environment", "Lcom/disney/wdpro/locationservices/location_regions/services/environment/LocationRegionsEnvironment;", "c", "(Lcom/disney/wdpro/dlr/settings/DLREnvironment;)Lcom/disney/wdpro/locationservices/location_regions/services/environment/LocationRegionsEnvironment;", "Lcom/disney/wdpro/commons/monitor/l;", "locationMonitor", "Lcom/disney/wdpro/analytics/o;", "crashHelper", "Lcom/disney/wdpro/locationservices/location_regions/analytics/LocationServicesEventHandler;", "locationServicesHandler", "Lcom/disney/wdpro/locationservices/location_regions/log/DisneyLocationEventHandler;", "a", "(Lcom/disney/wdpro/commons/monitor/l;Lcom/disney/wdpro/analytics/o;Lcom/disney/wdpro/locationservices/location_regions/analytics/LocationServicesEventHandler;)Lcom/disney/wdpro/locationservices/location_regions/log/DisneyLocationEventHandler;", "dlr-bundle-8.26.1-unsigned_20261022.1_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class j6 {
    @Inject
    public j6() {
    }

    @NotNull
    public final DisneyLocationEventHandler a(@NotNull com.disney.wdpro.commons.monitor.l locationMonitor, @NotNull com.disney.wdpro.analytics.o crashHelper, @NotNull LocationServicesEventHandler locationServicesHandler) {
        Intrinsics.checkNotNullParameter(locationMonitor, "locationMonitor");
        Intrinsics.checkNotNullParameter(crashHelper, "crashHelper");
        Intrinsics.checkNotNullParameter(locationServicesHandler, "locationServicesHandler");
        return new com.disney.wdpro.park.adobe.g(locationMonitor, crashHelper, locationServicesHandler);
    }

    @Singleton
    @NotNull
    public final LocationRegionsConfiguration b(@NotNull Context context, @NotNull LocationRegionsSecretConfig locationRegionsSecretConfig, @NotNull com.disney.wdpro.park.analytics.i appInstanceIdProvider) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(locationRegionsSecretConfig, "locationRegionsSecretConfig");
        Intrinsics.checkNotNullParameter(appInstanceIdProvider, "appInstanceIdProvider");
        return new LocationRegionsConfiguration(new WeakReference(context), "android_id", SourceDTO.DLR_PARK_APP, locationRegionsSecretConfig.getLocationRegionParentId(), (RegionLevelDTO) null, LocationRegionsAnonymousConfiguration.AnonymousTrackingOnly.INSTANCE, false, 0L, 208, (DefaultConstructorMarker) null);
    }

    @Singleton
    @NotNull
    public final LocationRegionsEnvironment c(@NotNull DLREnvironment environment) {
        Intrinsics.checkNotNullParameter(environment, "environment");
        return environment;
    }

    @Singleton
    @NotNull
    public final LocationRegionsSecretConfig d(@NotNull DLRSecretConfig dlrSecretConfig) {
        Intrinsics.checkNotNullParameter(dlrSecretConfig, "dlrSecretConfig");
        return dlrSecretConfig;
    }

    @Singleton
    @NotNull
    public final MbleFeatureConfig e(@NotNull DLREnvironment dlrEnvironment) {
        Intrinsics.checkNotNullParameter(dlrEnvironment, "dlrEnvironment");
        return new MbleFeatureConfig.Builder().setMbleCoreEnvironment(dlrEnvironment).build();
    }

    @Singleton
    @NotNull
    public final MbleSecretConfig f(@NotNull DLRSecretConfig dlrSecretConfig) {
        Intrinsics.checkNotNullParameter(dlrSecretConfig, "dlrSecretConfig");
        return dlrSecretConfig;
    }
}
