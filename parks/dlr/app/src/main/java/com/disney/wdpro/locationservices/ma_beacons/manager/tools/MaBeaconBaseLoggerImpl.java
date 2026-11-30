package com.disney.wdpro.locationservices.ma_beacons.manager.tools;

import com.disney.wdpro.itinerary_cache.analytics.ItineraryCacheAnalyticsUtils;
import com.disney.wdpro.locationservices.ma_beacons.manager.definitions.MaBeaconLogger;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0003\n\u0002\b\u0002\u0018\u0000 \u000e2\u00020\u0001:\u0001\u000eB\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007H\u0017J\u0018\u0010\t\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007H\u0017J\u0018\u0010\n\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007H\u0017J \u0010\u000b\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\rH\u0017¨\u0006\u000f"}, d2 = {"Lcom/disney/wdpro/locationservices/ma_beacons/manager/tools/MaBeaconBaseLoggerImpl;", "Lcom/disney/wdpro/locationservices/ma_beacons/manager/definitions/MaBeaconLogger;", "<init>", "()V", "v", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "tag", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "message", "d", "w", "e", "throwable", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "Companion", "ma-beacon_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@Instrumented
public final class MaBeaconBaseLoggerImpl implements MaBeaconLogger {

    @NotNull
    private static final String TAG = "MaBeaconLogger";

    @Inject
    public MaBeaconBaseLoggerImpl() {
    }

    @Override // com.disney.wdpro.locationservices.ma_beacons.manager.definitions.MaBeaconLogger
    public void d(@NotNull String tag, @NotNull String message) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(message, "message");
        LogInstrumentation.d(TAG, tag + ", " + message);
    }

    @Override // com.disney.wdpro.locationservices.ma_beacons.manager.definitions.MaBeaconLogger
    public void e(@NotNull String tag, @NotNull String message, @NotNull Throwable throwable) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        LogInstrumentation.e(TAG, message + " (" + throwable.getMessage() + ")");
    }

    @Override // com.disney.wdpro.locationservices.ma_beacons.manager.definitions.MaBeaconLogger
    public void v(@NotNull String tag, @NotNull String message) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(message, "message");
        LogInstrumentation.v(TAG, tag + ", " + message);
    }

    @Override // com.disney.wdpro.locationservices.ma_beacons.manager.definitions.MaBeaconLogger
    public void w(@NotNull String tag, @NotNull String message) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(message, "message");
        LogInstrumentation.w(TAG, tag + ", " + message);
    }
}
