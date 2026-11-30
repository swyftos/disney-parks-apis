package com.disney.dpep_analytics;

import com.couchbase.lite.internal.core.C4Constants;
import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import qm.r;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001d\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ\u001d\u0010\r\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\r\u0010\fJ\u001d\u0010\u000e\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000e\u0010\fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/disney/dpep_analytics/TimeTrackingHandler;", C4Constants.LogDomain.DEFAULT, "Lqm/r;", "timeTracker", "<init>", "(Lqm/r;)V", "Lio/flutter/plugin/common/MethodCall;", "call", "Lio/flutter/plugin/common/MethodChannel$Result;", "result", C4Constants.LogDomain.DEFAULT, "startTimeTracking", "(Lio/flutter/plugin/common/MethodCall;Lio/flutter/plugin/common/MethodChannel$Result;)V", "updateTimeTracking", "stopTimeTracking", "Lqm/r;", "dpep_analytics_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class TimeTrackingHandler {
    private final r timeTracker;

    public TimeTrackingHandler(r rVar) {
        Intrinsics.checkNotNullParameter(rVar, "timeTracker");
        this.timeTracker = rVar;
    }

    public final void startTimeTracking(MethodCall call, MethodChannel.Result result) {
        Intrinsics.checkNotNullParameter(call, "call");
        Intrinsics.checkNotNullParameter(result, "result");
        Map map = (Map) call.arguments();
        Object obj = map != null ? map.get("tag") : null;
        String str = obj instanceof String ? (String) obj : null;
        Object obj2 = map != null ? map.get("className") : null;
        String str2 = obj2 instanceof String ? (String) obj2 : null;
        Object obj3 = map != null ? map.get("teamName") : null;
        String str3 = obj3 instanceof String ? (String) obj3 : null;
        Object obj4 = map != null ? map.get("spinnerType") : null;
        String str4 = obj4 instanceof String ? (String) obj4 : null;
        Object obj5 = map != null ? map.get("additionalAttributes") : null;
        Map mapEmptyMap = obj5 instanceof Map ? (Map) obj5 : null;
        if (mapEmptyMap == null) {
            mapEmptyMap = MapsKt.emptyMap();
        }
        Map map2 = mapEmptyMap;
        Object obj6 = map != null ? map.get("forceTracking") : null;
        Boolean bool = obj6 instanceof Boolean ? (Boolean) obj6 : null;
        boolean zBooleanValue = bool != null ? bool.booleanValue() : false;
        Object obj7 = map != null ? map.get("customThreshold") : null;
        Integer num = obj7 instanceof Integer ? (Integer) obj7 : null;
        if (str == null || str.length() == 0 || str2 == null || str2.length() == 0 || str3 == null || str3.length() == 0) {
            DpepAnalyticUtils.INSTANCE.getTaggedLog("startTimeTracking: tag, className, and teamName must be specified");
            result.error("ERROR", "tag, className, and teamName must be specified", (Object) null);
            return;
        }
        try {
            r.c teamName = TimeTrackerExtensionsKt.toTeamName(str3);
            if (str4 == null) {
                str4 = "partial";
            }
            this.timeTracker.m(str, str2, teamName, TimeTrackerExtensionsKt.toSpinnerType(str4), map2, zBooleanValue, num);
            DpepAnalyticUtils.INSTANCE.getTaggedLog("Started time tracking for tag: " + str);
            result.success((Object) null);
        } catch (Exception e) {
            DpepAnalyticUtils.INSTANCE.getTaggedLog("Error starting time tracking: " + e.getMessage());
            result.error("ERROR", e.getMessage(), (Object) null);
        }
    }

    public final void stopTimeTracking(MethodCall call, MethodChannel.Result result) {
        Intrinsics.checkNotNullParameter(call, "call");
        Intrinsics.checkNotNullParameter(result, "result");
        Map map = (Map) call.arguments();
        Object obj = map != null ? map.get("tag") : null;
        String str = obj instanceof String ? (String) obj : null;
        Object obj2 = map != null ? map.get("forceTracking") : null;
        Boolean bool = obj2 instanceof Boolean ? (Boolean) obj2 : null;
        boolean zBooleanValue = bool != null ? bool.booleanValue() : false;
        Object obj3 = map != null ? map.get("customThreshold") : null;
        Integer num = obj3 instanceof Integer ? (Integer) obj3 : null;
        if (str == null || str.length() == 0) {
            DpepAnalyticUtils.INSTANCE.getTaggedLog("stopTimeTracking: tag must be specified");
            result.error("ERROR", "tag must be specified", (Object) null);
            return;
        }
        this.timeTracker.o(str, zBooleanValue, num);
        DpepAnalyticUtils.INSTANCE.getTaggedLog("Stopped time tracking for tag: " + str);
        result.success((Object) null);
    }

    public final void updateTimeTracking(MethodCall call, MethodChannel.Result result) {
        Intrinsics.checkNotNullParameter(call, "call");
        Intrinsics.checkNotNullParameter(result, "result");
        Map map = (Map) call.arguments();
        Object obj = map != null ? map.get("tag") : null;
        String str = obj instanceof String ? (String) obj : null;
        Object obj2 = map != null ? map.get("additionalAttributes") : null;
        Map mapEmptyMap = obj2 instanceof Map ? (Map) obj2 : null;
        if (mapEmptyMap == null) {
            mapEmptyMap = MapsKt.emptyMap();
        }
        if (str == null || str.length() == 0) {
            DpepAnalyticUtils.INSTANCE.getTaggedLog("updateTimeTracking: tag must be specified");
            result.error("ERROR", "tag must be specified", (Object) null);
            return;
        }
        this.timeTracker.q(str, mapEmptyMap);
        DpepAnalyticUtils.INSTANCE.getTaggedLog("Updated time tracking for tag: " + str);
        result.success((Object) null);
    }
}
