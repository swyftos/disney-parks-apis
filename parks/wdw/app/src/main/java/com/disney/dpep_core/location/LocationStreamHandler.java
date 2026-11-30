package com.disney.dpep_core.location;

import android.location.Location;
import android.os.Handler;
import android.os.Looper;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.id.android.core.utilities.IdentityServerTimeHolder;
import com.disney.id.android.session.IdentitySession;
import com.disney.wdpro.commons.monitor.l;
import io.flutter.plugin.common.EventChannel;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J#\u0010\r\u001a\u00020\f2\b\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0019\u0010\u000f\u001a\u00020\f2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0011R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0012R\u0018\u0010\u0014\u001a\u0004\u0018\u00010\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0018\u0010\u0017\u001a\u0004\u0018\u00010\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, d2 = {"Lcom/disney/dpep_core/location/LocationStreamHandler;", "Lio/flutter/plugin/common/EventChannel$StreamHandler;", "Lcom/disney/wdpro/commons/monitor/l;", "locationMonitor", C4Constants.LogDomain.DEFAULT, "tag", "<init>", "(Lcom/disney/wdpro/commons/monitor/l;Ljava/lang/String;)V", C4Constants.LogDomain.DEFAULT, "arguments", "Lio/flutter/plugin/common/EventChannel$EventSink;", "events", C4Constants.LogDomain.DEFAULT, "onListen", "(Ljava/lang/Object;Lio/flutter/plugin/common/EventChannel$EventSink;)V", "onCancel", "(Ljava/lang/Object;)V", "Lcom/disney/wdpro/commons/monitor/l;", "Ljava/lang/String;", "Landroid/os/Handler;", "handler", "Landroid/os/Handler;", "Ljava/lang/Runnable;", "runnable", "Ljava/lang/Runnable;", "dpep_core_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@SourceDebugExtension({"SMAP\nLocationStreamHandler.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LocationStreamHandler.kt\ncom/disney/dpep_core/location/LocationStreamHandler\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,53:1\n1#2:54\n*E\n"})
public final class LocationStreamHandler implements EventChannel.StreamHandler {

    @Nullable
    private Handler handler;

    @NotNull
    private final l locationMonitor;

    @Nullable
    private Runnable runnable;

    @NotNull
    private final String tag;

    public LocationStreamHandler(@NotNull l lVar, @NotNull String str) {
        Intrinsics.checkNotNullParameter(lVar, "locationMonitor");
        Intrinsics.checkNotNullParameter(str, "tag");
        this.locationMonitor = lVar;
        this.tag = str;
    }

    public void onCancel(@Nullable Object arguments) {
        Handler handler;
        Runnable runnable = this.runnable;
        if (runnable != null && (handler = this.handler) != null) {
            handler.removeCallbacks(runnable);
        }
        this.handler = null;
        this.runnable = null;
        this.locationMonitor.e(this.tag);
    }

    public void onListen(@Nullable Object arguments, @Nullable final EventChannel.EventSink events) {
        Map map = arguments instanceof Map ? (Map) arguments : null;
        Object obj = map != null ? map.get("minTimeMillis") : null;
        Number number = obj instanceof Number ? (Number) obj : null;
        long jLongValue = number != null ? number.longValue() : IdentitySession.MIN_REFRESH_INTERVAL_MILLIS;
        Object obj2 = map != null ? map.get("minDistanceMeters") : null;
        Number number2 = obj2 instanceof Number ? (Number) obj2 : null;
        float fFloatValue = number2 != null ? number2.floatValue() : 2.0f;
        final long jCoerceAtLeast = RangesKt.coerceAtLeast(jLongValue, IdentityServerTimeHolder.ANCHOR_REFRESH_THRESHOLD_MILLIS);
        this.locationMonitor.d(jCoerceAtLeast, RangesKt.coerceAtLeast(fFloatValue, 2.0f), this.tag, false);
        this.handler = new Handler(Looper.getMainLooper());
        final Ref.LongRef longRef = new Ref.LongRef();
        Runnable runnable = new Runnable() { // from class: com.disney.dpep_core.location.LocationStreamHandler.onListen.1
            @Override // java.lang.Runnable
            public void run() {
                Location locationC = LocationStreamHandler.this.locationMonitor.c(false);
                if (locationC != null) {
                    long time = locationC.getTime();
                    Ref.LongRef longRef2 = longRef;
                    if (time != longRef2.element) {
                        longRef2.element = locationC.getTime();
                        EventChannel.EventSink eventSink = events;
                        if (eventSink != null) {
                            eventSink.success(LocationExtensionsKt.toMap(locationC));
                        }
                    }
                }
                Handler handler = LocationStreamHandler.this.handler;
                if (handler != null) {
                    handler.postDelayed(this, jCoerceAtLeast);
                }
            }
        };
        this.runnable = runnable;
        Handler handler = this.handler;
        if (handler != null) {
            Intrinsics.checkNotNull(runnable);
            handler.postDelayed(runnable, jCoerceAtLeast);
        }
    }
}
