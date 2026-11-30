package com.disney.wdpro.virtualqueue.core.manager;

import android.view.View;
import android.view.ViewTreeObserver;
import com.disney.wdpro.analytics.o;
import com.google.common.collect.m0;
import com.google.common.collect.y2;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes28.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ7\u0010\u0013\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u00102\b\b\u0002\u0010\u0012\u001a\u00020\u0010¢\u0006\u0004\b\u0013\u0010\u0014J+\u0010\u0019\u001a\u00020\b2\u0006\u0010\u0016\u001a\u00020\u00152\u0014\u0010\u0018\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0017¢\u0006\u0004\b\u0019\u0010\u001aJ+\u0010\u001b\u001a\u00020\b2\u0006\u0010\u0016\u001a\u00020\u00152\u0014\u0010\u0018\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0017¢\u0006\u0004\b\u001b\u0010\u001aR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR&\u0010 \u001a\u0014\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00010\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!¨\u0006\""}, d2 = {"Lcom/disney/wdpro/virtualqueue/core/manager/PerformanceTracking;", "", "Lcom/disney/wdpro/analytics/o;", "crashHelper", "<init>", "(Lcom/disney/wdpro/analytics/o;)V", "", "eventName", "", "clearEntriesFor", "(Ljava/lang/String;)V", "Lcom/disney/wdpro/virtualqueue/core/manager/PerformanceTrackingScreenName;", "trackingScreen", "Landroid/view/View;", "mainView", "correlationId", "", "isInitialLoad", "isSummoned", "logLoadTime", "(Lcom/disney/wdpro/virtualqueue/core/manager/PerformanceTrackingScreenName;Landroid/view/View;Ljava/lang/String;ZZ)V", "Lcom/disney/wdpro/virtualqueue/core/manager/PerformanceTrackingEventName;", "trackingEvent", "", "attributes", "logTimedActionStart", "(Lcom/disney/wdpro/virtualqueue/core/manager/PerformanceTrackingEventName;Ljava/util/Map;)V", "logTimedActionEnd", "Lcom/disney/wdpro/analytics/o;", "getCrashHelper", "()Lcom/disney/wdpro/analytics/o;", "Lcom/google/common/collect/y2;", "timedEventData", "Lcom/google/common/collect/y2;", "virtual-queue-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPerformanceTracking.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PerformanceTracking.kt\ncom/disney/wdpro/virtualqueue/core/manager/PerformanceTracking\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,84:1\n216#2,2:85\n216#2,2:87\n*S KotlinDebug\n*F\n+ 1 PerformanceTracking.kt\ncom/disney/wdpro/virtualqueue/core/manager/PerformanceTracking\n*L\n51#1:85,2\n65#1:87,2\n*E\n"})
public final class PerformanceTracking {
    public static final int $stable = 8;

    @NotNull
    private final o crashHelper;

    @NotNull
    private final y2<String, String, Object> timedEventData;

    @Inject
    public PerformanceTracking(@NotNull o oVar) {
        Intrinsics.checkNotNullParameter(oVar, "crashHelper");
        this.crashHelper = oVar;
        m0 m0VarL = m0.l();
        Intrinsics.checkNotNullExpressionValue(m0VarL, "create(...)");
        this.timedEventData = m0VarL;
    }

    private final void clearEntriesFor(String eventName) {
        Iterator it = new HashSet(this.timedEventData.e(eventName).keySet()).iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            this.timedEventData.remove(eventName, (String) it.next());
        }
    }

    public static /* synthetic */ void logLoadTime$default(PerformanceTracking performanceTracking, PerformanceTrackingScreenName performanceTrackingScreenName, View view, String str, boolean z, boolean z2, int i, Object obj) {
        if ((i & 16) != 0) {
            z2 = false;
        }
        performanceTracking.logLoadTime(performanceTrackingScreenName, view, str, z, z2);
    }

    @NotNull
    public final o getCrashHelper() {
        return this.crashHelper;
    }

    public final void logLoadTime(@NotNull final PerformanceTrackingScreenName trackingScreen, @NotNull final View mainView, @NotNull final String correlationId, final boolean isInitialLoad, final boolean isSummoned) {
        Intrinsics.checkNotNullParameter(trackingScreen, "trackingScreen");
        Intrinsics.checkNotNullParameter(mainView, "mainView");
        Intrinsics.checkNotNullParameter(correlationId, "correlationId");
        final long jNanoTime = System.nanoTime();
        mainView.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.disney.wdpro.virtualqueue.core.manager.PerformanceTracking.logLoadTime.1
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public void onGlobalLayout() {
                if (mainView.getMeasuredWidth() <= 0 || mainView.getMeasuredHeight() <= 0) {
                    return;
                }
                long jNanoTime2 = System.nanoTime();
                mainView.getViewTreeObserver().removeOnGlobalLayoutListener(this);
                double d = (jNanoTime2 - jNanoTime) / ((double) 1000000000);
                this.getCrashHelper().recordCustomEvent(PerformanceTrackingEventType.VQPERFORMANCETRACKING.getEventType(), PerformanceTrackingEventName.LOAD_TIME.getEventName(), MapsKt.mapOf(new Pair[]{TuplesKt.to(PerformanceTrackingAttribute.LOAD_TIME_SCREEN_NAME.getAttrName(), trackingScreen.getScreenName()), TuplesKt.to(PerformanceTrackingAttribute.LOAD_TOTAL.getAttrName(), Double.valueOf(d)), TuplesKt.to(PerformanceTrackingAttribute.CORRELATION_ID.getAttrName(), correlationId), TuplesKt.to(PerformanceTrackingAttribute.INITIAL_LOAD.getAttrName(), Boolean.valueOf(isInitialLoad)), TuplesKt.to(PerformanceTrackingAttribute.TOTAL_PAGE_LOAD_TIME.getAttrName(), Double.valueOf(d)), TuplesKt.to(PerformanceTrackingAttribute.IS_SUMMONED.getAttrName(), Boolean.valueOf(isSummoned))}));
            }
        });
    }

    public final void logTimedActionEnd(@NotNull PerformanceTrackingEventName trackingEvent, @Nullable Map<String, ? extends Object> attributes) {
        Intrinsics.checkNotNullParameter(trackingEvent, "trackingEvent");
        y2<String, String, Object> y2Var = this.timedEventData;
        String eventName = trackingEvent.getEventName();
        PerformanceTrackingAttribute performanceTrackingAttribute = PerformanceTrackingAttribute.TIMED_TOTAL;
        if (y2Var.c(eventName, performanceTrackingAttribute.getAttrName())) {
            Object obj = this.timedEventData.get(trackingEvent.getEventName(), performanceTrackingAttribute.getAttrName());
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Long");
            this.timedEventData.a(trackingEvent.getEventName(), performanceTrackingAttribute.getAttrName(), Double.valueOf((System.nanoTime() - ((Long) obj).longValue()) / ((double) 1000000000)));
            if (attributes != null) {
                for (Map.Entry<String, ? extends Object> entry : attributes.entrySet()) {
                    this.timedEventData.a(trackingEvent.getEventName(), entry.getKey(), entry.getValue());
                }
            }
            this.crashHelper.recordCustomEvent(PerformanceTrackingEventType.VQPERFORMANCETRACKING.getEventType(), trackingEvent.getEventName(), this.timedEventData.e(trackingEvent.getEventName()));
            clearEntriesFor(trackingEvent.getEventName());
        }
    }

    public final void logTimedActionStart(@NotNull PerformanceTrackingEventName trackingEvent, @Nullable Map<String, ? extends Object> attributes) {
        Intrinsics.checkNotNullParameter(trackingEvent, "trackingEvent");
        clearEntriesFor(trackingEvent.getEventName());
        this.timedEventData.a(trackingEvent.getEventName(), PerformanceTrackingAttribute.TIMED_TOTAL.getAttrName(), Long.valueOf(System.nanoTime()));
        if (attributes != null) {
            for (Map.Entry<String, ? extends Object> entry : attributes.entrySet()) {
                this.timedEventData.a(trackingEvent.getEventName(), entry.getKey(), entry.getValue());
            }
        }
    }
}
