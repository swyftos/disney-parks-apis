package com.newrelic.newrelic_mobile;

import android.content.Context;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import androidx.media3.container.NalUnitUtil;
import com.newrelic.agent.android.ApplicationFramework;
import com.newrelic.agent.android.FeatureFlag;
import com.newrelic.agent.android.HttpHeaders;
import com.newrelic.agent.android.NewRelic;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import com.newrelic.agent.android.distributedtracing.TraceContext;
import com.newrelic.agent.android.distributedtracing.TraceHeader;
import com.newrelic.agent.android.hybrid.data.HexAttribute;
import com.newrelic.agent.android.logging.LogLevel;
import com.newrelic.agent.android.metric.MetricUnit;
import com.newrelic.agent.android.stats.StatsEngine;
import com.newrelic.agent.android.util.NetworkFailure;
import io.flutter.embedding.engine.plugins.FlutterPlugin;
import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;

/* JADX INFO: compiled from: NewrelicMobilePlugin.kt */
/* JADX INFO: loaded from: aulani-dex\classes3.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0004\u0018\u0000 \u00192\u00020\u00012\u00020\u0002:\u0001\u0019B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0012\u0010\t\u001a\u00020\n2\b\b\u0001\u0010\u000b\u001a\u00020\fH\u0016J\u001c\u0010\r\u001a\u00020\n2\b\b\u0001\u0010\u000e\u001a\u00020\u000f2\b\b\u0001\u0010\u0010\u001a\u00020\u0011H\u0016J\u001e\u0010\u0012\u001a\u0004\u0018\u00010\u00132\u0012\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00160\u0015H\u0002J\u0012\u0010\u0017\u001a\u00020\n2\b\b\u0001\u0010\u0018\u001a\u00020\fH\u0016R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082.¢\u0006\u0002\n\u0000¨\u0006\u001a"}, d2 = {"Lcom/newrelic/newrelic_mobile/NewrelicMobilePlugin;", "Lio/flutter/embedding/engine/plugins/FlutterPlugin;", "Lio/flutter/plugin/common/MethodChannel$MethodCallHandler;", "<init>", "()V", "channel", "Lio/flutter/plugin/common/MethodChannel;", "context", "Landroid/content/Context;", "onAttachedToEngine", "", "flutterPluginBinding", "Lio/flutter/embedding/engine/plugins/FlutterPlugin$FlutterPluginBinding;", "onMethodCall", "call", "Lio/flutter/plugin/common/MethodCall;", "result", "Lio/flutter/plugin/common/MethodChannel$Result;", "generateStackTraceElement", "Ljava/lang/StackTraceElement;", "errorElement", "", "", "onDetachedFromEngine", "binding", "Companion", "newrelic_mobile_release"}, k = 1, mv = {2, 2, 0}, xi = NalUnitUtil.H265_NAL_UNIT_TYPE_UNSPECIFIED)
public final class NewrelicMobilePlugin implements FlutterPlugin, MethodChannel.MethodCallHandler {
    private static final String AGENT_VERSION = "1.1.12";
    private MethodChannel channel;
    private Context context;

    public void onAttachedToEngine(FlutterPlugin.FlutterPluginBinding flutterPluginBinding) {
        Intrinsics.checkNotNullParameter(flutterPluginBinding, "flutterPluginBinding");
        MethodChannel methodChannel = new MethodChannel(flutterPluginBinding.getBinaryMessenger(), "newrelic_mobile");
        this.channel = methodChannel;
        methodChannel.setMethodCallHandler(this);
        Context applicationContext = flutterPluginBinding.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        this.context = applicationContext;
    }

    /* JADX WARN: Code duplicated, block: B:238:0x06bc  */
    /* JADX WARN: Code duplicated, block: B:243:0x06d6  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Multi-variable type inference failed */
    public void onMethodCall(MethodCall call, MethodChannel.Result result) {
        Object[] objArr;
        String str;
        String str2;
        Intrinsics.checkNotNullParameter(call, "call");
        Intrinsics.checkNotNullParameter(result, "result");
        String str3 = call.method;
        if (str3 != null) {
            boolean attribute = false;
            Context context = null;
            Context context2 = null;
            switch (str3.hashCode()) {
                case -1601242173:
                    if (str3.equals("startAgent")) {
                        String str4 = (String) call.argument("applicationToken");
                        String str5 = (String) call.argument("dartVersion");
                        Boolean bool = (Boolean) call.argument("loggingEnabled");
                        String str6 = (String) call.argument("logLevel");
                        Object objArgument = call.argument("analyticsEventEnabled");
                        Intrinsics.checkNotNull(objArgument, "null cannot be cast to non-null type kotlin.Boolean");
                        if (((Boolean) objArgument).booleanValue()) {
                            NewRelic.enableFeature(FeatureFlag.AnalyticsEvents);
                        } else {
                            NewRelic.disableFeature(FeatureFlag.AnalyticsEvents);
                        }
                        Object objArgument2 = call.argument("networkRequestEnabled");
                        Intrinsics.checkNotNull(objArgument2, "null cannot be cast to non-null type kotlin.Boolean");
                        if (((Boolean) objArgument2).booleanValue()) {
                            NewRelic.enableFeature(FeatureFlag.NetworkRequests);
                        } else {
                            NewRelic.disableFeature(FeatureFlag.NetworkRequests);
                        }
                        Object objArgument3 = call.argument("networkErrorRequestEnabled");
                        Intrinsics.checkNotNull(objArgument3, "null cannot be cast to non-null type kotlin.Boolean");
                        if (((Boolean) objArgument3).booleanValue()) {
                            NewRelic.enableFeature(FeatureFlag.NetworkErrorRequests);
                        } else {
                            NewRelic.disableFeature(FeatureFlag.NetworkErrorRequests);
                        }
                        Object objArgument4 = call.argument("httpResponseBodyCaptureEnabled");
                        Intrinsics.checkNotNull(objArgument4, "null cannot be cast to non-null type kotlin.Boolean");
                        if (((Boolean) objArgument4).booleanValue()) {
                            NewRelic.enableFeature(FeatureFlag.HttpResponseBodyCapture);
                        } else {
                            NewRelic.disableFeature(FeatureFlag.HttpResponseBodyCapture);
                        }
                        Object objArgument5 = call.argument("crashReportingEnabled");
                        Intrinsics.checkNotNull(objArgument5, "null cannot be cast to non-null type kotlin.Boolean");
                        if (((Boolean) objArgument5).booleanValue()) {
                            NewRelic.enableFeature(FeatureFlag.CrashReporting);
                        } else {
                            NewRelic.disableFeature(FeatureFlag.CrashReporting);
                        }
                        Object objArgument6 = call.argument("interactionTracingEnabled");
                        Intrinsics.checkNotNull(objArgument6, "null cannot be cast to non-null type kotlin.Boolean");
                        if (((Boolean) objArgument6).booleanValue()) {
                            NewRelic.enableFeature(FeatureFlag.InteractionTracing);
                            NewRelic.enableFeature(FeatureFlag.DefaultInteractions);
                        } else {
                            NewRelic.disableFeature(FeatureFlag.InteractionTracing);
                            NewRelic.disableFeature(FeatureFlag.DefaultInteractions);
                        }
                        Object objArgument7 = call.argument("fedRampEnabled");
                        Intrinsics.checkNotNull(objArgument7, "null cannot be cast to non-null type kotlin.Boolean");
                        if (((Boolean) objArgument7).booleanValue()) {
                            NewRelic.enableFeature(FeatureFlag.FedRampEnabled);
                        } else {
                            NewRelic.disableFeature(FeatureFlag.FedRampEnabled);
                        }
                        Object objArgument8 = call.argument("backgroundReportingEnabled");
                        Intrinsics.checkNotNull(objArgument8, "null cannot be cast to non-null type kotlin.Boolean");
                        if (((Boolean) objArgument8).booleanValue()) {
                            NewRelic.enableFeature(FeatureFlag.BackgroundReporting);
                        } else {
                            NewRelic.disableFeature(FeatureFlag.BackgroundReporting);
                        }
                        Object objArgument9 = call.argument("offlineStorageEnabled");
                        Intrinsics.checkNotNull(objArgument9, "null cannot be cast to non-null type kotlin.Boolean");
                        if (((Boolean) objArgument9).booleanValue()) {
                            NewRelic.enableFeature(FeatureFlag.OfflineStorage);
                        } else {
                            NewRelic.disableFeature(FeatureFlag.OfflineStorage);
                        }
                        if (call.argument("collectorAddress") != null) {
                            Object objArgument10 = call.argument("collectorAddress");
                            Intrinsics.checkNotNull(objArgument10, "null cannot be cast to non-null type kotlin.String");
                            if (((String) objArgument10).length() == 0) {
                                objArr = true;
                            } else {
                                objArr = false;
                            }
                        } else {
                            objArr = true;
                        }
                        if (call.argument("crashCollectorAddress") != null) {
                            Object objArgument11 = call.argument("crashCollectorAddress");
                            Intrinsics.checkNotNull(objArgument11, "null cannot be cast to non-null type kotlin.String");
                            attribute = ((String) objArgument11).length() == 0;
                        }
                        if (objArr == true && attribute) {
                            NewRelic newRelicWithApplicationToken = NewRelic.withApplicationToken(str4);
                            Intrinsics.checkNotNull(bool);
                            NewRelic newRelicWithApplicationFramework = newRelicWithApplicationToken.withLoggingEnabled(bool.booleanValue()).withLogLevel(4).withApplicationFramework(ApplicationFramework.Flutter, AGENT_VERSION);
                            Context context3 = this.context;
                            if (context3 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("context");
                            } else {
                                context2 = context3;
                            }
                            newRelicWithApplicationFramework.start(context2);
                        } else {
                            if (objArr == true) {
                                str = "mobile-collector.newrelic.com";
                            } else {
                                Object objArgument12 = call.argument("collectorAddress");
                                Intrinsics.checkNotNull(objArgument12, "null cannot be cast to non-null type kotlin.String");
                                str = (String) objArgument12;
                            }
                            if (attribute) {
                                str2 = "mobile-crash.newrelic.com";
                            } else {
                                Object objArgument13 = call.argument("crashCollectorAddress");
                                Intrinsics.checkNotNull(objArgument13, "null cannot be cast to non-null type kotlin.String");
                                str2 = (String) objArgument13;
                            }
                            NewRelic newRelicWithApplicationFramework2 = NewRelic.withApplicationToken(str4).withApplicationFramework(ApplicationFramework.Flutter, AGENT_VERSION);
                            Intrinsics.checkNotNull(bool);
                            NewRelic newRelicWithLoggingEnabled = newRelicWithApplicationFramework2.withLoggingEnabled(bool.booleanValue());
                            Intrinsics.checkNotNull(str6);
                            NewRelic newRelicUsingCrashCollectorAddress = newRelicWithLoggingEnabled.withLogLevel(LogLevel.valueOf(str6).ordinal()).usingCollectorAddress(str).usingCrashCollectorAddress(str2);
                            Context context4 = this.context;
                            if (context4 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("context");
                            } else {
                                context = context4;
                            }
                            newRelicUsingCrashCollectorAddress.start(context);
                        }
                        NewRelic.setAttribute("DartVersion", str5);
                        StatsEngine.get().inc("Supportability/Mobile/Android/Flutter/Agent/1.1.12");
                        result.success("Agent Started");
                        Unit unit = Unit.INSTANCE;
                        return;
                    }
                    break;
                case -1457403788:
                    if (str3.equals("noticeNetworkFailure")) {
                        Object objArgument14 = call.argument("url");
                        Intrinsics.checkNotNull(objArgument14);
                        String str7 = (String) objArgument14;
                        Object objArgument15 = call.argument("httpMethod");
                        Intrinsics.checkNotNull(objArgument15);
                        String str8 = (String) objArgument15;
                        Object objArgument16 = call.argument("startTime");
                        Intrinsics.checkNotNull(objArgument16);
                        long jLongValue = ((Number) objArgument16).longValue();
                        Object objArgument17 = call.argument("endTime");
                        Intrinsics.checkNotNull(objArgument17);
                        long jLongValue2 = ((Number) objArgument17).longValue();
                        Object objArgument18 = call.argument("errorCode");
                        Intrinsics.checkNotNull(objArgument18);
                        NewRelic.noticeNetworkFailure(str7, str8, jLongValue, jLongValue2, NetworkFailure.fromErrorCode(((Number) objArgument18).intValue()));
                        result.success("Network Failure Recorded");
                        Unit unit2 = Unit.INSTANCE;
                        return;
                    }
                    break;
                case -1044364118:
                    if (str3.equals("getHTTPHeadersTrackingFor")) {
                        Set<String> httpHeaders = HttpHeaders.getInstance().getHttpHeaders();
                        Intrinsics.checkNotNullExpressionValue(httpHeaders, "getHttpHeaders(...)");
                        result.success(CollectionsKt.toList(httpHeaders));
                        Unit unit3 = Unit.INSTANCE;
                        return;
                    }
                    break;
                case -975596699:
                    if (str3.equals("setMaxEventBufferTime")) {
                        Integer num = (Integer) call.argument("maxBufferTimeInSec");
                        if (num != null) {
                            NewRelic.setMaxEventBufferTime(num.intValue());
                        }
                        result.success("MaxEvent BufferTime set");
                        Unit unit4 = Unit.INSTANCE;
                        return;
                    }
                    break;
                case -922975080:
                    if (str3.equals("recordCustomEvent")) {
                        String str9 = (String) call.argument(AnalyticsAttribute.EVENT_TYPE_ATTRIBUTE);
                        String str10 = (String) call.argument("eventName");
                        HashMap map = (HashMap) call.argument("eventAttributes");
                        if (map == null) {
                            result.success(Boolean.valueOf(NewRelic.recordCustomEvent(str9, str10, null)));
                        } else {
                            Object objClone = map.clone();
                            Intrinsics.checkNotNull(objClone, "null cannot be cast to non-null type java.util.HashMap<*, *>");
                            HashMap map2 = (HashMap) objClone;
                            for (Object obj : map2.keySet()) {
                                Object obj2 = map2.get(obj);
                                if (obj2 instanceof HashMap) {
                                    for (Object obj3 : ((HashMap) obj2).keySet()) {
                                        Object obj4 = ((Map) obj2).get(obj3);
                                        if (obj4 != null) {
                                            Intrinsics.checkNotNull(obj3, "null cannot be cast to non-null type kotlin.String");
                                            map.put((String) obj3, obj4);
                                        }
                                    }
                                    TypeIntrinsics.asMutableMap(map).remove(obj);
                                }
                            }
                            result.success(Boolean.valueOf(NewRelic.recordCustomEvent(str9, str10, map)));
                        }
                        Unit unit5 = Unit.INSTANCE;
                        return;
                    }
                    break;
                case -863771842:
                    if (str3.equals("noticeHttpTransaction")) {
                        Object objArgument19 = call.argument("url");
                        Intrinsics.checkNotNull(objArgument19);
                        String str11 = (String) objArgument19;
                        Object objArgument20 = call.argument("httpMethod");
                        Intrinsics.checkNotNull(objArgument20);
                        String str12 = (String) objArgument20;
                        Object objArgument21 = call.argument(AnalyticsAttribute.STATUS_CODE_ATTRIBUTE);
                        Intrinsics.checkNotNull(objArgument21);
                        int iIntValue = ((Number) objArgument21).intValue();
                        Object objArgument22 = call.argument("startTime");
                        Intrinsics.checkNotNull(objArgument22);
                        long jLongValue3 = ((Number) objArgument22).longValue();
                        Object objArgument23 = call.argument("endTime");
                        Intrinsics.checkNotNull(objArgument23);
                        long jLongValue4 = ((Number) objArgument23).longValue();
                        Object objArgument24 = call.argument(AnalyticsAttribute.BYTES_SENT_ATTRIBUTE);
                        Intrinsics.checkNotNull(objArgument24);
                        long jLongValue5 = ((Number) objArgument24).longValue();
                        Object objArgument25 = call.argument(AnalyticsAttribute.BYTES_RECEIVED_ATTRIBUTE);
                        Intrinsics.checkNotNull(objArgument25);
                        long jLongValue6 = ((Number) objArgument25).longValue();
                        Object objArgument26 = call.argument("responseBody");
                        Intrinsics.checkNotNull(objArgument26);
                        NewRelic.noticeHttpTransaction(str11, str12, iIntValue, jLongValue3, jLongValue4, jLongValue5, jLongValue6, (String) objArgument26, (HashMap) call.argument("params"), null, (HashMap) call.argument("traceAttributes"));
                        result.success("Http Transaction Recorded");
                        Unit unit6 = Unit.INSTANCE;
                        return;
                    }
                    break;
                case -600912133:
                    if (str3.equals("setInteractionName")) {
                        NewRelic.setInteractionName((String) call.argument("interactionName"));
                        result.success("interaction Recorded");
                        Unit unit7 = Unit.INSTANCE;
                        return;
                    }
                    break;
                case -170296714:
                    if (str3.equals("shutDown")) {
                        NewRelic.shutdown();
                        result.success("agent is shutDown");
                        Unit unit8 = Unit.INSTANCE;
                        return;
                    }
                    break;
                case -111868108:
                    if (str3.equals("recordBreadcrumb")) {
                        result.success(Boolean.valueOf(NewRelic.recordBreadcrumb((String) call.argument("name"), (HashMap) call.argument("eventAttributes"))));
                        Unit unit9 = Unit.INSTANCE;
                        return;
                    }
                    break;
                case 159601589:
                    if (str3.equals("addHTTPHeadersTrackingFor")) {
                        result.success(Boolean.valueOf(NewRelic.addHTTPHeadersTrackingFor((ArrayList) call.argument("headers"))));
                        Unit unit10 = Unit.INSTANCE;
                        return;
                    }
                    break;
                case 567362394:
                    if (str3.equals("noticeDistributedTrace")) {
                        TraceContext traceContextNoticeDistributedTrace = NewRelic.noticeDistributedTrace(null);
                        HashMap map3 = new HashMap();
                        map3.putAll(traceContextNoticeDistributedTrace.asTraceAttributes());
                        for (TraceHeader traceHeader : traceContextNoticeDistributedTrace.getHeaders()) {
                            map3.put(traceHeader.getHeaderName(), traceHeader.getHeaderValue());
                        }
                        result.success(map3);
                        Unit unit11 = Unit.INSTANCE;
                        return;
                    }
                    break;
                case 623411280:
                    if (str3.equals("startInteraction")) {
                        result.success(NewRelic.startInteraction((String) call.argument("actionName")));
                        Unit unit12 = Unit.INSTANCE;
                        return;
                    }
                    break;
                case 645367112:
                    if (str3.equals("setUserId")) {
                        result.success(Boolean.valueOf(NewRelic.setUserId((String) call.argument(AnalyticsAttribute.USER_ID_ATTRIBUTE))));
                        Unit unit13 = Unit.INSTANCE;
                        return;
                    }
                    break;
                case 649954421:
                    if (str3.equals("setMaxEventPoolSize")) {
                        Integer num2 = (Integer) call.argument("maxSize");
                        if (num2 != null) {
                            NewRelic.setMaxEventPoolSize(num2.intValue());
                        }
                        result.success("maxSize set");
                        Unit unit14 = Unit.INSTANCE;
                        return;
                    }
                    break;
                case 1293385783:
                    if (str3.equals("recordError")) {
                        String str13 = (String) call.argument("exception");
                        String str14 = (String) call.argument(AnalyticsAttribute.APP_EXIT_REASON_ATTRIBUTE);
                        Boolean bool2 = (Boolean) call.argument(HexAttribute.HEX_ATTR_JSERROR_FATAL);
                        HashMap map4 = (HashMap) call.argument("attributes");
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        linkedHashMap.put(AnalyticsAttribute.APP_EXIT_REASON_ATTRIBUTE, str14);
                        linkedHashMap.put("isFatal", bool2);
                        if (map4 != null) {
                            linkedHashMap.putAll(map4);
                        }
                        FlutterError flutterError = new FlutterError(str13);
                        ArrayList arrayList = new ArrayList();
                        List list = (List) call.argument("stackTraceElements");
                        if (list != null) {
                            Iterator it = list.iterator();
                            while (it.hasNext()) {
                                StackTraceElement stackTraceElementGenerateStackTraceElement = generateStackTraceElement((Map) it.next());
                                if (stackTraceElementGenerateStackTraceElement != null) {
                                    arrayList.add(stackTraceElementGenerateStackTraceElement);
                                }
                            }
                        }
                        flutterError.setStackTrace((StackTraceElement[]) arrayList.toArray(new StackTraceElement[0]));
                        result.success(Boolean.valueOf(NewRelic.recordHandledException((Exception) flutterError, (Map<String, Object>) linkedHashMap)));
                        Unit unit15 = Unit.INSTANCE;
                        return;
                    }
                    break;
                case 1385449135:
                    if (str3.equals("getPlatformVersion")) {
                        result.success("Android " + Build.VERSION.RELEASE);
                        Unit unit16 = Unit.INSTANCE;
                        return;
                    }
                    break;
                case 1552473178:
                    if (str3.equals("setAttribute")) {
                        String str15 = (String) call.argument("name");
                        Object objArgument27 = call.argument("value");
                        if (objArgument27 instanceof String) {
                            attribute = NewRelic.setAttribute(str15, (String) objArgument27);
                        } else if (objArgument27 instanceof Double) {
                            attribute = NewRelic.setAttribute(str15, ((Number) objArgument27).doubleValue());
                        } else if (objArgument27 instanceof Boolean) {
                            attribute = NewRelic.setAttribute(str15, ((Boolean) objArgument27).booleanValue());
                        }
                        result.success(Boolean.valueOf(attribute));
                        Unit unit17 = Unit.INSTANCE;
                        return;
                    }
                    break;
                case 1595386861:
                    if (str3.equals("incrementAttribute")) {
                        Object objArgument28 = call.argument("name");
                        Intrinsics.checkNotNull(objArgument28);
                        String str16 = (String) objArgument28;
                        Double d = (Double) call.argument("value");
                        result.success(Boolean.valueOf(d != null ? NewRelic.incrementAttribute(str16, d.doubleValue()) : NewRelic.incrementAttribute(str16)));
                        Unit unit18 = Unit.INSTANCE;
                        return;
                    }
                    break;
                case 1657343329:
                    if (str3.equals("recordMetric")) {
                        Object objArgument29 = call.argument("name");
                        Intrinsics.checkNotNull(objArgument29);
                        String str17 = (String) objArgument29;
                        Object objArgument30 = call.argument(AnalyticsAttribute.EVENT_CATEGORY_ATTRIBUTE);
                        Intrinsics.checkNotNull(objArgument30);
                        String str18 = (String) objArgument30;
                        Double d2 = (Double) call.argument("value");
                        String str19 = (String) call.argument("countUnit");
                        String str20 = (String) call.argument("valueUnit");
                        if (d2 != null) {
                            NewRelic.recordMetric(str17, str18, 1, d2.doubleValue(), 0.0d, str19 != null ? MetricUnit.valueOf(str19) : null, str20 != null ? MetricUnit.valueOf(str20) : null);
                            Unit unit19 = Unit.INSTANCE;
                        } else {
                            NewRelic.recordMetric(str17, str18);
                            Unit unit20 = Unit.INSTANCE;
                        }
                        result.success("Recorded Metric");
                        Unit unit21 = Unit.INSTANCE;
                        return;
                    }
                    break;
                case 1722145199:
                    if (str3.equals("crashNow")) {
                        final String str21 = (String) call.argument("name");
                        Looper looperMyLooper = Looper.myLooper();
                        if (looperMyLooper != null) {
                            Boolean.valueOf(new Handler(looperMyLooper).postDelayed(new Runnable() { // from class: com.newrelic.newrelic_mobile.NewrelicMobilePlugin$$ExternalSyntheticLambda0
                                @Override // java.lang.Runnable
                                public final void run() {
                                    NewrelicMobilePlugin.onMethodCall$lambda$6$lambda$5(str21);
                                }
                            }, 50L));
                        }
                        result.success("Crash Recorded");
                        Unit unit22 = Unit.INSTANCE;
                        return;
                    }
                    break;
                case 1742853243:
                    if (str3.equals("setMaxOfflineStorageSize")) {
                        Integer num3 = (Integer) call.argument("megaBytes");
                        if (num3 != null) {
                            NewRelic.setMaxOfflineStorageSize(num3.intValue());
                        }
                        result.success("megaBytes set");
                        Unit unit23 = Unit.INSTANCE;
                        return;
                    }
                    break;
                case 1746647256:
                    if (str3.equals("currentSessionId")) {
                        result.success(NewRelic.currentSessionId());
                        Unit unit24 = Unit.INSTANCE;
                        return;
                    }
                    break;
                case 1803970103:
                    if (str3.equals("endInteraction")) {
                        NewRelic.endInteraction((String) call.argument("interactionId"));
                        result.success("interaction Ended");
                        Unit unit25 = Unit.INSTANCE;
                        return;
                    }
                    break;
                case 1817240507:
                    if (str3.equals("logAttributes")) {
                        NewRelic.logAttributes((HashMap) call.argument("attributes"));
                        result.success("Recorded Log");
                        Unit unit26 = Unit.INSTANCE;
                        return;
                    }
                    break;
                case 2124686968:
                    if (str3.equals("removeAttribute")) {
                        result.success(Boolean.valueOf(NewRelic.removeAttribute((String) call.argument("name"))));
                        Unit unit27 = Unit.INSTANCE;
                        return;
                    }
                    break;
            }
        }
        result.notImplemented();
        Unit unit28 = Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onMethodCall$lambda$6$lambda$5(String str) {
        throw new RuntimeException(str);
    }

    private final StackTraceElement generateStackTraceElement(Map<String, String> errorElement) {
        try {
            String str = errorElement.get("file");
            String str2 = errorElement.get("line");
            String str3 = errorElement.get("class");
            String str4 = errorElement.get(HexAttribute.HEX_ATTR_JSERROR_METHOD);
            if (str2 == null) {
                return null;
            }
            if (str3 == null) {
                str3 = "";
            }
            return new StackTraceElement(str3, str4, str, Integer.parseInt(str2));
        } catch (Exception e) {
            NewRelic.recordHandledException(e);
            return null;
        }
    }

    public void onDetachedFromEngine(FlutterPlugin.FlutterPluginBinding binding) {
        Intrinsics.checkNotNullParameter(binding, "binding");
        MethodChannel methodChannel = this.channel;
        if (methodChannel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("channel");
            methodChannel = null;
        }
        methodChannel.setMethodCallHandler((MethodChannel.MethodCallHandler) null);
    }
}
