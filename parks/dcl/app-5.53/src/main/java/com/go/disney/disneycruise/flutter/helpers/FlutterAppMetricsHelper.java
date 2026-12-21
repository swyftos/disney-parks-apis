package com.go.disney.disneycruise.flutter.helpers;

import com.go.disney.disneycruise.analytics.AdobeAnalyticsHelper;
import com.go.disney.disneycruise.analytics.AppMetricsHelper;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.common.ext.KotlinExtensionsKt;
import com.go.disney.disneycruise.onboard.analytics.AnalyticsConstants;
import com.go.disney.disneycruise.onboard.analytics.OnBoardMetricsAnalyticsConstants;
import com.go.disney.flutter.utils.FlutterUtils;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import java.util.HashMap;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: FlutterAppMetricsHelper.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ1\u0010\u000f\u001a\u00020\u000e2\"\u0010\r\u001a\u001e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00010\nj\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u0001`\f¢\u0006\u0004\b\u000f\u0010\u0010J9\u0010\u0012\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u000b2\"\u0010\r\u001a\u001e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00010\nj\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u0001`\f¢\u0006\u0004\b\u0012\u0010\u0013J9\u0010\u0014\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u000b2\"\u0010\r\u001a\u001e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00010\nj\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u0001`\f¢\u0006\u0004\b\u0014\u0010\u0013J9\u0010\u0016\u001a\u00020\u000e2\u0006\u0010\u0015\u001a\u00020\u000b2\"\u0010\r\u001a\u001e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00010\nj\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u0001`\f¢\u0006\u0004\b\u0016\u0010\u0013J9\u0010\u0018\u001a\u00020\u000e2\u0006\u0010\u0017\u001a\u00020\u000b2\"\u0010\r\u001a\u001e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00010\nj\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u0001`\f¢\u0006\u0004\b\u0018\u0010\u0013J\u0019\u0010\u001c\u001a\u00020\u000e2\n\u0010\u001b\u001a\u00060\u0019j\u0002`\u001a¢\u0006\u0004\b\u001c\u0010\u001dR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001eR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001fR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010 ¨\u0006!"}, d2 = {"Lcom/go/disney/disneycruise/flutter/helpers/FlutterAppMetricsHelper;", "", "Lcom/go/disney/disneycruise/analytics/AppMetricsHelper;", "appMetricsHelper", "Lcom/go/disney/disneycruise/analytics/AdobeAnalyticsHelper;", "adobeAnalyticsHelper", "Lcom/go/disney/flutter/utils/FlutterUtils;", "flutterUtils", "<init>", "(Lcom/go/disney/disneycruise/analytics/AppMetricsHelper;Lcom/go/disney/disneycruise/analytics/AdobeAnalyticsHelper;Lcom/go/disney/flutter/utils/FlutterUtils;)V", "Ljava/util/HashMap;", "", "Lkotlin/collections/HashMap;", "params", "", "recordCustomEvent", "(Ljava/util/HashMap;)V", "engine", "recordFlutterErrorRequest", "(Ljava/lang/String;Ljava/util/HashMap;)V", "recordFlutterSuccessRequest", "state", "trackStateAnalytics", OnBoardMetricsAnalyticsConstants.ACTION, "trackActionAnalytics", "Ljava/lang/Exception;", "Lkotlin/Exception;", "e", "recordHandledException", "(Ljava/lang/Exception;)V", "Lcom/go/disney/disneycruise/analytics/AppMetricsHelper;", "Lcom/go/disney/disneycruise/analytics/AdobeAnalyticsHelper;", "Lcom/go/disney/flutter/utils/FlutterUtils;", "dcl-flutter_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
@SourceDebugExtension({"SMAP\nFlutterAppMetricsHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FlutterAppMetricsHelper.kt\ncom/go/disney/disneycruise/flutter/helpers/FlutterAppMetricsHelper\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,129:1\n216#2,2:130\n216#2,2:132\n*S KotlinDebug\n*F\n+ 1 FlutterAppMetricsHelper.kt\ncom/go/disney/disneycruise/flutter/helpers/FlutterAppMetricsHelper\n*L\n76#1:130,2\n89#1:132,2\n*E\n"})
public final class FlutterAppMetricsHelper {
    private final AdobeAnalyticsHelper adobeAnalyticsHelper;
    private final AppMetricsHelper appMetricsHelper;
    private final FlutterUtils flutterUtils;

    @Inject
    public FlutterAppMetricsHelper(AppMetricsHelper appMetricsHelper, AdobeAnalyticsHelper adobeAnalyticsHelper, FlutterUtils flutterUtils) {
        Intrinsics.checkNotNullParameter(appMetricsHelper, "appMetricsHelper");
        Intrinsics.checkNotNullParameter(adobeAnalyticsHelper, "adobeAnalyticsHelper");
        Intrinsics.checkNotNullParameter(flutterUtils, "flutterUtils");
        this.appMetricsHelper = appMetricsHelper;
        this.adobeAnalyticsHelper = adobeAnalyticsHelper;
        this.flutterUtils = flutterUtils;
    }

    public final void recordCustomEvent(HashMap<String, Object> params) {
        Intrinsics.checkNotNullParameter(params, "params");
        String strValueOrDefaultString$default = KotlinExtensionsKt.valueOrDefaultString$default(params.get("eventType"), null, 1, null);
        String strValueOrDefaultString$default2 = KotlinExtensionsKt.valueOrDefaultString$default(params.get(AppMeasurementSdk.ConditionalUserProperty.NAME), null, 1, null);
        Object obj = params.get("attributes");
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type java.util.HashMap<kotlin.String, kotlin.Any>");
        this.appMetricsHelper.recordCustomEvent(strValueOrDefaultString$default, strValueOrDefaultString$default2, (HashMap) obj);
    }

    public final void recordFlutterErrorRequest(String engine, HashMap<String, Object> params) {
        Intrinsics.checkNotNullParameter(engine, "engine");
        Intrinsics.checkNotNullParameter(params, "params");
        HashMap map = new HashMap();
        map.put("engine", engine);
        map.put("screen", StringsKt.substringAfterLast$default(String.valueOf(params.get("screen")), ".", (String) null, 2, (Object) null));
        map.put("requestUrlFlutter", String.valueOf(params.get("requestUrl")));
        map.put("payload", String.valueOf(params.get("payload")));
        Integer intOrNull = StringsKt.toIntOrNull(String.valueOf(params.get("statusCode")));
        map.put("statusCode", Integer.valueOf(intOrNull != null ? intOrNull.intValue() : 0));
        map.put("responseTime", Integer.valueOf(Integer.parseInt(String.valueOf(params.get("responseTime")))));
        map.put("stackTrace", String.valueOf(params.get("stackTrace")));
        map.put("responseBody", String.valueOf(params.get("responseBody")));
        this.appMetricsHelper.recordCustomEvent("FlutterRequestError", "FlutterEvent", map);
    }

    public final void recordFlutterSuccessRequest(String engine, HashMap<String, Object> params) {
        Intrinsics.checkNotNullParameter(engine, "engine");
        Intrinsics.checkNotNullParameter(params, "params");
        HashMap map = new HashMap();
        map.put("engine", engine);
        map.put("screen", StringsKt.substringAfterLast$default(String.valueOf(params.get("screen")), ".", (String) null, 2, (Object) null));
        map.put("requestUrlFlutter", String.valueOf(params.get("requestUrl")));
        map.put("payload", String.valueOf(params.get("payload")));
        Integer intOrNull = StringsKt.toIntOrNull(String.valueOf(params.get("statusCode")));
        map.put("statusCode", Integer.valueOf(intOrNull != null ? intOrNull.intValue() : 0));
        map.put("responseTime", Integer.valueOf(Integer.parseInt(String.valueOf(params.get("responseTime")))));
        this.appMetricsHelper.recordCustomEvent("FlutterRequestSuccessful", "FlutterEvent", map);
    }

    public final void trackStateAnalytics(String state, HashMap<String, Object> params) {
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(params, "params");
        if (Intrinsics.areEqual(state, AnalyticsConstants.CONTEXTUAL_DASHBOARD_STATE) && this.flutterUtils.isVGADeeplinkPressed()) {
            this.flutterUtils.resetVGADeeplinkPressed();
            return;
        }
        Object obj = params.get("attributes");
        HashMap map = obj instanceof HashMap ? (HashMap) obj : null;
        AdobeAnalyticsHelper.AnalyticsBuilder analyticsBuilderNewAnalytics = this.adobeAnalyticsHelper.newAnalytics();
        if (map != null) {
            for (Map.Entry entry : map.entrySet()) {
                String str = (String) entry.getKey();
                Object value = entry.getValue();
                if (value != null) {
                    analyticsBuilderNewAnalytics.addContextData(str, value.toString());
                }
            }
        }
        analyticsBuilderNewAnalytics.trackState(state);
    }

    public final void trackActionAnalytics(String action, HashMap<String, Object> params) {
        Intrinsics.checkNotNullParameter(action, OnBoardMetricsAnalyticsConstants.ACTION);
        Intrinsics.checkNotNullParameter(params, "params");
        Object obj = params.get("attributes");
        HashMap map = obj instanceof HashMap ? (HashMap) obj : null;
        AdobeAnalyticsHelper.AnalyticsBuilder analyticsBuilderNewAnalytics = this.adobeAnalyticsHelper.newAnalytics();
        if (map != null) {
            for (Map.Entry entry : map.entrySet()) {
                String str = (String) entry.getKey();
                Object value = entry.getValue();
                if (value != null) {
                    analyticsBuilderNewAnalytics.addContextData(str, value.toString());
                }
            }
        }
        analyticsBuilderNewAnalytics.trackAction(action);
    }

    public final void recordHandledException(Exception e) {
        Intrinsics.checkNotNullParameter(e, "e");
        this.appMetricsHelper.recordHandledException(e);
    }
}
