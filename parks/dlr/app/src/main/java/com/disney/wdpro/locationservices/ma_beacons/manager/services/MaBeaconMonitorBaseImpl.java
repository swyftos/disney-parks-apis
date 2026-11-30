package com.disney.wdpro.locationservices.ma_beacons.manager.services;

import android.content.Context;
import com.disney.wdpro.itinerary_cache.analytics.ItineraryCacheAnalyticsUtils;
import com.disney.wdpro.locationservices.ma_beacons.manager.definitions.MaBeaconConfig;
import com.disney.wdpro.locationservices.ma_beacons.manager.definitions.MaBeaconMonitor;
import com.disney.wdpro.locationservices.ma_beacons.models.ScanConfig;
import com.google.gson.Gson;
import com.newrelic.agent.android.instrumentation.GsonInstrumentation;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import java.io.InvalidObjectException;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0005\b&\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u001f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\b\u0010\f\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\b\u0010\f\u001a\u0004\u0018\u00010\rH\u0017¢\u0006\u0004\b\u0011\u0010\u000fR\u0014\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/locationservices/ma_beacons/manager/services/MaBeaconMonitorBaseImpl;", "Lcom/disney/wdpro/locationservices/ma_beacons/manager/definitions/MaBeaconMonitor;", "Lcom/disney/wdpro/locationservices/ma_beacons/manager/definitions/MaBeaconConfig$BeaconConfigListener;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "weakContext", "Ljava/lang/ref/WeakReference;", "onHandleConfig", "Lkotlin/Result;", "Lcom/disney/wdpro/locationservices/ma_beacons/models/ScanConfig;", "config", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "onHandleConfig-IoAF18A", "(Ljava/lang/Object;)Ljava/lang/Object;", "setScanConfig", "setScanConfig-IoAF18A", "ma-beacon_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@Instrumented
public abstract class MaBeaconMonitorBaseImpl implements MaBeaconMonitor, MaBeaconConfig.BeaconConfigListener {

    @NotNull
    private final WeakReference<Context> weakContext;

    public MaBeaconMonitorBaseImpl(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.weakContext = new WeakReference<>(context.getApplicationContext());
    }

    @Override // com.disney.wdpro.locationservices.ma_beacons.manager.definitions.MaBeaconConfig.BeaconConfigListener
    @NotNull
    /* JADX INFO: renamed from: onHandleConfig-IoAF18A */
    public Object mo200onHandleConfigIoAF18A(@Nullable Object config) {
        return m201setScanConfigIoAF18A(config);
    }

    @NotNull
    /* JADX INFO: renamed from: setScanConfig-IoAF18A, reason: not valid java name */
    public Object m201setScanConfigIoAF18A(@Nullable Object config) {
        try {
            if (this.weakContext.get() == null) {
                Result.Companion companion = Result.Companion;
                return Result.constructor-impl(ResultKt.createFailure(new Exception("Context is null")));
            }
            if (config == null) {
                Result.Companion companion2 = Result.Companion;
                return Result.constructor-impl(new ScanConfig(0L, 0L, 0L, 0L, null, 31, null));
            }
            if (config instanceof ScanConfig) {
                return Result.constructor-impl(config);
            }
            if (config instanceof JSONObject) {
                Result.Companion companion3 = Result.Companion;
                return Result.constructor-impl(GsonInstrumentation.fromJson(new Gson(), JSONObjectInstrumentation.toString((JSONObject) config), ScanConfig.class));
            }
            Result.Companion companion4 = Result.Companion;
            return Result.constructor-impl(ResultKt.createFailure(new InvalidObjectException("Invalid config type")));
        } catch (Exception e) {
            Result.Companion companion5 = Result.Companion;
            return Result.constructor-impl(ResultKt.createFailure(e));
        }
    }
}
