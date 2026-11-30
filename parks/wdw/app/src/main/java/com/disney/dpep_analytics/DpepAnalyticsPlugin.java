package com.disney.dpep_analytics;

import android.app.Application;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.id.android.error.InternalSDKError;
import com.disney.id.android.tracker.OneIDTrackerEvent;
import com.disney.id.android.uxproxy.UXProxyConstants;
import com.disney.wdpro.analytics.g;
import com.disney.wdpro.analytics.h;
import com.disney.wdpro.analytics.k;
import com.disney.wdpro.analytics.o;
import io.flutter.embedding.engine.plugins.FlutterPlugin;
import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\u000e\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0011\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0011\u0010\tR\u0016\u0010\u0013\u001a\u00020\u00128\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0016\u0010\u0016\u001a\u00020\u00158\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0016\u0010\u0019\u001a\u00020\u00188\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0016\u0010\u001c\u001a\u00020\u001b8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001c\u0010\u001d¨\u0006\u001e"}, d2 = {"Lcom/disney/dpep_analytics/DpepAnalyticsPlugin;", "Lio/flutter/embedding/engine/plugins/FlutterPlugin;", "Lio/flutter/plugin/common/MethodChannel$MethodCallHandler;", "<init>", "()V", "Lio/flutter/embedding/engine/plugins/FlutterPlugin$FlutterPluginBinding;", "flutterPluginBinding", C4Constants.LogDomain.DEFAULT, "onAttachedToEngine", "(Lio/flutter/embedding/engine/plugins/FlutterPlugin$FlutterPluginBinding;)V", "Lio/flutter/plugin/common/MethodCall;", "call", "Lio/flutter/plugin/common/MethodChannel$Result;", UXProxyConstants.Telemetry.RESULT_KEY, "onMethodCall", "(Lio/flutter/plugin/common/MethodCall;Lio/flutter/plugin/common/MethodChannel$Result;)V", "binding", "onDetachedFromEngine", "Lio/flutter/plugin/common/MethodChannel;", "channel", "Lio/flutter/plugin/common/MethodChannel;", "Lcom/disney/wdpro/analytics/k;", "analyticsHelper", "Lcom/disney/wdpro/analytics/k;", "Lcom/disney/wdpro/analytics/o;", "crashHelper", "Lcom/disney/wdpro/analytics/o;", "Lcom/disney/dpep_analytics/TimeTrackingHandler;", "timeTrackingHandler", "Lcom/disney/dpep_analytics/TimeTrackingHandler;", "dpep_analytics_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@SourceDebugExtension({"SMAP\nDpepAnalyticsPlugin.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DpepAnalyticsPlugin.kt\ncom/disney/dpep_analytics/DpepAnalyticsPlugin\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,162:1\n1#2:163\n*E\n"})
public final class DpepAnalyticsPlugin implements FlutterPlugin, MethodChannel.MethodCallHandler {
    private k analyticsHelper;
    private MethodChannel channel;
    private o crashHelper;
    private TimeTrackingHandler timeTrackingHandler;

    public void onAttachedToEngine(@NotNull FlutterPlugin.FlutterPluginBinding flutterPluginBinding) {
        Intrinsics.checkNotNullParameter(flutterPluginBinding, "flutterPluginBinding");
        MethodChannel methodChannel = new MethodChannel(flutterPluginBinding.getBinaryMessenger(), "dpep_analytics");
        this.channel = methodChannel;
        methodChannel.setMethodCallHandler(this);
        try {
            h applicationContext = flutterPluginBinding.getApplicationContext();
            Intrinsics.checkNotNull(applicationContext, "null cannot be cast to non-null type android.app.Application");
            g gVarP = ((Application) applicationContext).p();
            this.analyticsHelper = gVarP.getAnalyticsHelper();
            this.crashHelper = gVarP.a();
            this.timeTrackingHandler = new TimeTrackingHandler(gVarP.b());
        } catch (Exception e) {
            DpepAnalyticUtils.INSTANCE.getTaggedLog("Your application needs to implement DpepNetworkingPluginProvider class. Error: " + e.getMessage());
        }
    }

    public void onDetachedFromEngine(@NotNull FlutterPlugin.FlutterPluginBinding binding) {
        Intrinsics.checkNotNullParameter(binding, "binding");
        MethodChannel methodChannel = this.channel;
        if (methodChannel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("channel");
            methodChannel = null;
        }
        methodChannel.setMethodCallHandler((MethodChannel.MethodCallHandler) null);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public void onMethodCall(@NotNull MethodCall call, @NotNull MethodChannel.Result result) {
        TimeTrackingHandler timeTrackingHandler;
        o oVar;
        TimeTrackingHandler timeTrackingHandler2;
        o oVar2;
        Intrinsics.checkNotNullParameter(call, "call");
        Intrinsics.checkNotNullParameter(result, UXProxyConstants.Telemetry.RESULT_KEY);
        String str = call.method;
        if (str != null) {
            int iHashCode = str.hashCode();
            String str2 = C4Constants.LogDomain.DEFAULT;
            k kVar = null;
            switch (iHashCode) {
                case -1868673498:
                    if (str.equals("startTimeTracking")) {
                        TimeTrackingHandler timeTrackingHandler3 = this.timeTrackingHandler;
                        if (timeTrackingHandler3 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("timeTrackingHandler");
                            timeTrackingHandler = null;
                        } else {
                            timeTrackingHandler = timeTrackingHandler3;
                        }
                        timeTrackingHandler.startTimeTracking(call, result);
                        return;
                    }
                    break;
                case -1695487260:
                    if (str.equals("recordHandledException")) {
                        Map map = (Map) call.arguments();
                        Object obj = map != null ? map.get("error") : null;
                        String str3 = obj instanceof String ? (String) obj : null;
                        Object obj2 = map != null ? map.get("stackTrace") : null;
                        String str4 = obj2 instanceof String ? (String) obj2 : null;
                        String str5 = str4 == null ? str3 : str4;
                        if (str5 == null || str5.length() == 0) {
                            DpepAnalyticUtils.INSTANCE.getTaggedLog("An error happened but no logs could be provided");
                            return;
                        }
                        o oVar3 = this.crashHelper;
                        if (oVar3 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("crashHelper");
                            oVar = null;
                        } else {
                            oVar = oVar3;
                        }
                        oVar.recordHandledException(new Exception(str3 + "\n" + str4));
                        DpepAnalyticUtils.INSTANCE.getTaggedLog("Recorded handled exception event: " + str4);
                        return;
                    }
                    break;
                case -1100930618:
                    if (str.equals("stopTimeTracking")) {
                        TimeTrackingHandler timeTrackingHandler4 = this.timeTrackingHandler;
                        if (timeTrackingHandler4 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("timeTrackingHandler");
                            timeTrackingHandler2 = null;
                        } else {
                            timeTrackingHandler2 = timeTrackingHandler4;
                        }
                        timeTrackingHandler2.stopTimeTracking(call, result);
                        return;
                    }
                    break;
                case -922975080:
                    if (str.equals("recordCustomEvent")) {
                        Map map2 = (Map) call.arguments();
                        Object obj3 = map2 != null ? map2.get("eventName") : null;
                        String str6 = obj3 instanceof String ? (String) obj3 : null;
                        Object obj4 = map2 != null ? map2.get("eventType") : null;
                        String str7 = obj4 instanceof String ? (String) obj4 : null;
                        Object obj5 = map2 != null ? map2.get("library") : null;
                        String str8 = obj5 instanceof String ? (String) obj5 : null;
                        Object obj6 = map2 != null ? map2.get("libraryVersion") : null;
                        String str9 = obj6 instanceof String ? (String) obj6 : null;
                        Object obj7 = map2 != null ? map2.get(OneIDTrackerEvent.EVENT_PARAM_REPORTING_SOURCE) : null;
                        Integer num = obj7 instanceof Integer ? (Integer) obj7 : null;
                        Object obj8 = map2 != null ? map2.get("sourceType") : null;
                        Integer num2 = obj8 instanceof Integer ? (Integer) obj8 : null;
                        Object obj9 = map2 != null ? map2.get(UXProxyConstants.Telemetry.ERROR_CODE_KEY) : null;
                        Integer num3 = num2;
                        String str10 = obj9 instanceof String ? (String) obj9 : null;
                        Object obj10 = map2 != null ? map2.get("errorDescription") : null;
                        String str11 = obj10 instanceof String ? (String) obj10 : null;
                        Object obj11 = map2 != null ? map2.get("customAttributes") : null;
                        Map mapEmptyMap = obj11 instanceof Map ? (Map) obj11 : null;
                        if (mapEmptyMap == null) {
                            mapEmptyMap = MapsKt.emptyMap();
                        }
                        Map mutableMap = MapsKt.toMutableMap(mapEmptyMap);
                        if (str8 != null) {
                            mutableMap.put("library", str8);
                        }
                        if (str9 != null) {
                            mutableMap.put("libraryVersion", str9);
                        }
                        if (num != 0) {
                            mutableMap.put(OneIDTrackerEvent.EVENT_PARAM_REPORTING_SOURCE, Integer.valueOf(num.intValue()));
                        }
                        if (num3 != null) {
                            mutableMap.put("sourceType", Integer.valueOf(num3.intValue()));
                        }
                        if (str10 != null) {
                            mutableMap.put(UXProxyConstants.Telemetry.ERROR_CODE_KEY, str10);
                        }
                        if (str11 != null) {
                            mutableMap.put("errorDescription", str11);
                        }
                        if (str6 == null || str6.length() == 0 || str7 == null || str7.length() == 0) {
                            DpepAnalyticUtils.INSTANCE.getTaggedLog("eventName and eventType must be specified");
                            result.error(InternalSDKError.ErrorCodeNames.ERROR, "eventName and eventType must be specified", (Object) null);
                            return;
                        }
                        o oVar4 = this.crashHelper;
                        if (oVar4 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("crashHelper");
                            oVar2 = null;
                        } else {
                            oVar2 = oVar4;
                        }
                        oVar2.recordCustomEvent(str7, str6, mutableMap);
                        DpepAnalyticUtils.INSTANCE.getTaggedLog("Recorded custom event: " + str7 + " with name: " + str6 + " and data: " + mutableMap + "\"");
                        result.success(mutableMap);
                        return;
                    }
                    break;
                case -194277013:
                    if (str.equals("trackTimedActionUpdate")) {
                        Map map3 = (Map) call.arguments();
                        Object obj12 = map3 != null ? map3.get("eventName") : null;
                        String str12 = obj12 instanceof String ? (String) obj12 : null;
                        if (str12 != null) {
                            str2 = str12;
                        }
                        Object obj13 = map3 != null ? map3.get("attributes") : null;
                        Map mapEmptyMap2 = obj13 instanceof Map ? (Map) obj13 : null;
                        if (mapEmptyMap2 == null) {
                            mapEmptyMap2 = MapsKt.emptyMap();
                        }
                        o oVar5 = this.crashHelper;
                        if (oVar5 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("crashHelper");
                            oVar5 = null;
                        }
                        oVar5.trackTimedActionUpdate(str2, mapEmptyMap2);
                        DpepAnalyticUtils.INSTANCE.getTaggedLog("trackTimedActionUpdate: eventName: " + str2 + ", attributes: " + mapEmptyMap2);
                        result.success((Object) null);
                        return;
                    }
                    break;
                case -100940935:
                    if (str.equals("trackTimedActionEnd")) {
                        Map map4 = (Map) call.arguments();
                        Object obj14 = map4 != null ? map4.get("eventName") : null;
                        String str13 = obj14 instanceof String ? (String) obj14 : null;
                        if (str13 != null) {
                            str2 = str13;
                        }
                        Object obj15 = map4 != null ? map4.get("eventType") : null;
                        String str14 = obj15 instanceof String ? (String) obj15 : null;
                        if (str14 != null) {
                            o oVar6 = this.crashHelper;
                            if (oVar6 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("crashHelper");
                                oVar6 = null;
                            }
                            oVar6.trackTimedActionEnd(str14, str2);
                        } else {
                            o oVar7 = this.crashHelper;
                            if (oVar7 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("crashHelper");
                                oVar7 = null;
                            }
                            oVar7.trackTimedActionEnd(str2);
                        }
                        DpepAnalyticUtils.INSTANCE.getTaggedLog("trackTimedActionEnd: eventName: " + str2 + ", eventType: " + str14);
                        result.success((Object) null);
                        return;
                    }
                    break;
                case -19075396:
                    if (str.equals("trackTimedActionsFlagAsBackgrounded")) {
                        o oVar8 = this.crashHelper;
                        if (oVar8 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("crashHelper");
                            oVar8 = null;
                        }
                        oVar8.trackTimedActionsFlagAsBackgrounded();
                        DpepAnalyticUtils.INSTANCE.getTaggedLog("trackTimedActionsFlagAsBackgrounded");
                        result.success((Object) null);
                        return;
                    }
                    break;
                case 2762738:
                    if (str.equals("sendEvent")) {
                        Map map5 = (Map) call.arguments();
                        Object obj16 = map5 != null ? map5.get("eventType") : null;
                        String str15 = obj16 instanceof String ? (String) obj16 : null;
                        Object obj17 = map5 != null ? map5.get("data") : null;
                        Map map6 = obj17 instanceof Map ? (Map) obj17 : null;
                        if (str15 == null || str15.length() == 0) {
                            DpepAnalyticUtils.INSTANCE.getTaggedLog("SendEvent: eventType must be specified");
                            return;
                        }
                        k kVar2 = this.analyticsHelper;
                        if (kVar2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("analyticsHelper");
                        } else {
                            kVar = kVar2;
                        }
                        kVar.c(str15, map6);
                        DpepAnalyticUtils.INSTANCE.getTaggedLog("SendEvent: eventType: " + str15 + " | data: " + map6 + "\"");
                        return;
                    }
                    break;
                case 641556493:
                    if (str.equals("updateTimeTracking")) {
                        k kVar3 = this.timeTrackingHandler;
                        if (kVar3 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("timeTrackingHandler");
                        } else {
                            kVar = kVar3;
                        }
                        kVar.updateTimeTracking(call, result);
                        return;
                    }
                    break;
                case 1421314714:
                    if (str.equals("logAction")) {
                        Map map7 = (Map) call.arguments();
                        Object obj18 = map7 != null ? map7.get("action") : null;
                        String str16 = obj18 instanceof String ? (String) obj18 : null;
                        Object obj19 = map7 != null ? map7.get("data") : null;
                        Map map8 = obj19 instanceof Map ? (Map) obj19 : null;
                        k kVar4 = this.analyticsHelper;
                        if (kVar4 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("analyticsHelper");
                        } else {
                            kVar = kVar4;
                        }
                        kVar.b(str16, map8);
                        DpepAnalyticUtils.INSTANCE.getTaggedLog(String.valueOf(map8));
                        result.success(String.valueOf(map8));
                        return;
                    }
                    break;
                case 1793118080:
                    if (str.equals("trackTimedActionStart")) {
                        Map map9 = (Map) call.arguments();
                        Object obj20 = map9 != null ? map9.get("eventName") : null;
                        String str17 = obj20 instanceof String ? (String) obj20 : null;
                        if (str17 != null) {
                            str2 = str17;
                        }
                        Object obj21 = map9 != null ? map9.get("attributes") : null;
                        Map mapEmptyMap3 = obj21 instanceof Map ? (Map) obj21 : null;
                        if (mapEmptyMap3 == null) {
                            mapEmptyMap3 = MapsKt.emptyMap();
                        }
                        o oVar9 = this.crashHelper;
                        if (oVar9 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("crashHelper");
                            oVar9 = null;
                        }
                        oVar9.trackTimedActionStart(str2, mapEmptyMap3);
                        DpepAnalyticUtils.INSTANCE.getTaggedLog("trackTimedActionStart: eventName: " + str2 + ", attributes: " + mapEmptyMap3);
                        result.success((Object) null);
                        return;
                    }
                    break;
                case 2002623405:
                    if (str.equals("logState")) {
                        Map map10 = (Map) call.arguments();
                        Object obj22 = map10 != null ? map10.get("state") : null;
                        String str18 = obj22 instanceof String ? (String) obj22 : null;
                        Object obj23 = map10 != null ? map10.get("data") : null;
                        Map map11 = obj23 instanceof Map ? (Map) obj23 : null;
                        k kVar5 = this.analyticsHelper;
                        if (kVar5 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("analyticsHelper");
                        } else {
                            kVar = kVar5;
                        }
                        kVar.d(str18, "ActivityFragmentCallingName", map11);
                        DpepAnalyticUtils.INSTANCE.getTaggedLog(String.valueOf(map11));
                        result.success(String.valueOf(map11));
                        return;
                    }
                    break;
            }
        }
        result.notImplemented();
    }
}
