package com.disney.wdpro.locationservices.ma_beacons.di.tools.logging;

import com.disney.wdpro.itinerary_cache.analytics.ItineraryCacheAnalyticsUtils;
import com.disney.wdpro.locationservices.ma_beacons.manager.definitions.MaBeaconLogger;
import com.disney.wdpro.locationservices.ma_beacons.manager.tools.MaBeaconBaseLoggerImpl;
import com.disney.wdpro.locationservices.ma_beacons.providers.MaBeaconLogProvider;
import java.util.Optional;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tH\u0007¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/locationservices/ma_beacons/di/tools/logging/MaBeaconLoggerModule;", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "<init>", "()V", "provideLoggerInstance", "Lcom/disney/wdpro/locationservices/ma_beacons/manager/definitions/MaBeaconLogger;", "fallbackLogger", "Lcom/disney/wdpro/locationservices/ma_beacons/manager/tools/MaBeaconBaseLoggerImpl;", "maBeaconLoggerProvider", "Ljava/util/Optional;", "Lcom/disney/wdpro/locationservices/ma_beacons/providers/MaBeaconLogProvider$MaBeaconLoggerProvider;", "ma-beacon_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class MaBeaconLoggerModule {
    @Singleton
    @NotNull
    public final MaBeaconLogger provideLoggerInstance(@NotNull MaBeaconBaseLoggerImpl fallbackLogger, @NotNull Optional<MaBeaconLogProvider.MaBeaconLoggerProvider> maBeaconLoggerProvider) {
        Intrinsics.checkNotNullParameter(fallbackLogger, "fallbackLogger");
        Intrinsics.checkNotNullParameter(maBeaconLoggerProvider, "maBeaconLoggerProvider");
        return maBeaconLoggerProvider.isPresent() ? maBeaconLoggerProvider.get().getBeaconLogger() : fallbackLogger;
    }
}
