package com.disney.wdpro.locationservices.location_regions.analytics;

import android.content.Context;
import android.content.SharedPreferences;
import com.disney.wdpro.analytics.o;
import com.disney.wdpro.httpclient.l;
import com.disney.wdpro.itinerary_cache.analytics.ItineraryCacheAnalyticsUtils;
import com.disney.wdpro.itinerary_cache.analytics.new_relic.ItineraryCacheNewRelicUtils;
import com.disney.wdpro.locationservices.location_regions.BuildConfig;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJG\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\n2&\u0010\u0010\u001a\"\u0012\u0004\u0012\u00020\n\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\rj\u0010\u0012\u0004\u0012\u00020\n\u0012\u0006\u0012\u0004\u0018\u00010\u000e`\u000fH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J7\u0010\u0015\u001a\u00020\u00142&\u0010\u0010\u001a\"\u0012\u0004\u0012\u00020\n\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\rj\u0010\u0012\u0004\u0012\u00020\n\u0012\u0006\u0012\u0004\u0018\u00010\u000e`\u000fH\u0002¢\u0006\u0004\b\u0015\u0010\u0016J?\u0010\u0017\u001a\u00020\u00112\u0006\u0010\f\u001a\u00020\n2&\u0010\u0010\u001a\"\u0012\u0004\u0012\u00020\n\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\rj\u0010\u0012\u0004\u0012\u00020\n\u0012\u0006\u0012\u0004\u0018\u00010\u000e`\u000fH\u0016¢\u0006\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0019R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001aR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u001bR\"\u0010\u001c\u001a\u00020\n8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\u0016\u0010#\u001a\u0004\u0018\u00010\"8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010$R\u0016\u0010%\u001a\u0004\u0018\u00010\"8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010$¨\u0006&"}, d2 = {"Lcom/disney/wdpro/locationservices/location_regions/analytics/LocationServicesEventHandlerImpl;", "Lcom/disney/wdpro/locationservices/location_regions/analytics/LocationServicesEventHandler;", "Landroid/content/Context;", "context", "Lcom/disney/wdpro/httpclient/l;", "httpApiClient", "Lcom/disney/wdpro/analytics/o;", "crashHelper", "<init>", "(Landroid/content/Context;Lcom/disney/wdpro/httpclient/l;Lcom/disney/wdpro/analytics/o;)V", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "eventType", "eventName", "Ljava/util/HashMap;", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "Lkotlin/collections/HashMap;", "attributes", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "recordCustomEvent", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/HashMap;)V", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "validateAttributes", "(Ljava/util/HashMap;)Z", "recordLocationServiceEvent", "(Ljava/lang/String;Ljava/util/HashMap;)V", "Landroid/content/Context;", "Lcom/disney/wdpro/httpclient/l;", "Lcom/disney/wdpro/analytics/o;", ItineraryCacheNewRelicUtils.ATTRIBUTE_SWID, "Ljava/lang/String;", "getSwid$location_regions_release", "()Ljava/lang/String;", "setSwid$location_regions_release", "(Ljava/lang/String;)V", "Landroid/content/SharedPreferences;", "agentPrefs", "Landroid/content/SharedPreferences;", "attributeStorePrefs", "location-regions_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@Instrumented
@SourceDebugExtension({"SMAP\nLocationServicesEventHandlerImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LocationServicesEventHandlerImpl.kt\ncom/disney/wdpro/locationservices/location_regions/analytics/LocationServicesEventHandlerImpl\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,69:1\n216#2,2:70\n*S KotlinDebug\n*F\n+ 1 LocationServicesEventHandlerImpl.kt\ncom/disney/wdpro/locationservices/location_regions/analytics/LocationServicesEventHandlerImpl\n*L\n60#1:70,2\n*E\n"})
public final class LocationServicesEventHandlerImpl implements LocationServicesEventHandler {

    @Nullable
    private final SharedPreferences agentPrefs;

    @Nullable
    private final SharedPreferences attributeStorePrefs;

    @NotNull
    private final Context context;

    @NotNull
    private final o crashHelper;

    @NotNull
    private final l httpApiClient;

    @NotNull
    private String swid;

    @Inject
    public LocationServicesEventHandlerImpl(@NotNull Context context, @NotNull l lVar, @NotNull o oVar) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(lVar, "httpApiClient");
        Intrinsics.checkNotNullParameter(oVar, "crashHelper");
        this.context = context;
        this.httpApiClient = lVar;
        this.crashHelper = oVar;
        this.swid = new String();
        this.agentPrefs = context.getSharedPreferences("com.newrelic.android.agent.v1_" + context.getPackageName(), 0);
        this.attributeStorePrefs = context.getSharedPreferences("NRAnalyticsAttributeStore", 0);
    }

    private final void recordCustomEvent(String eventType, String eventName, HashMap<String, Object> attributes) {
        l.d dVarT;
        l.d dVarT2;
        l.d dVarT3;
        l.d dVarP;
        if (this.crashHelper.recordCustomEvent(eventType, eventName, attributes)) {
            return;
        }
        attributes.put("name", eventName);
        attributes.put("eventType", eventType);
        SharedPreferences sharedPreferences = this.attributeStorePrefs;
        attributes.put(ItineraryCacheNewRelicUtils.ATTRIBUTE_SWID, sharedPreferences != null ? sharedPreferences.getString(ItineraryCacheNewRelicUtils.ATTRIBUTE_SWID, this.swid) : null);
        SharedPreferences sharedPreferences2 = this.agentPrefs;
        attributes.put("appVersion", sharedPreferences2 != null ? sharedPreferences2.getString("appVersion", ItineraryCacheAnalyticsUtils.EMPTY_FIELD) : null);
        SharedPreferences sharedPreferences3 = this.agentPrefs;
        attributes.put("deviceUuid", sharedPreferences3 != null ? sharedPreferences3.getString("deviceId", ItineraryCacheAnalyticsUtils.EMPTY_FIELD) : null);
        SharedPreferences sharedPreferences4 = this.agentPrefs;
        attributes.put("osVersion", sharedPreferences4 != null ? sharedPreferences4.getString("osVersion", ItineraryCacheAnalyticsUtils.EMPTY_FIELD) : null);
        SharedPreferences sharedPreferences5 = this.agentPrefs;
        attributes.put("osName", sharedPreferences5 != null ? sharedPreferences5.getString("osName", ItineraryCacheAnalyticsUtils.EMPTY_FIELD) : null);
        SharedPreferences sharedPreferences6 = this.agentPrefs;
        attributes.put("appName", sharedPreferences6 != null ? sharedPreferences6.getString("appName", ItineraryCacheAnalyticsUtils.EMPTY_FIELD) : null);
        SharedPreferences sharedPreferences7 = this.agentPrefs;
        attributes.put("deviceModel", sharedPreferences7 != null ? sharedPreferences7.getString("deviceModel", ItineraryCacheAnalyticsUtils.EMPTY_FIELD) : null);
        if (validateAttributes(attributes)) {
            String string = JSONObjectInstrumentation.toString(new JSONObject(attributes));
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            l.d dVarI = this.httpApiClient.i(LSEventsConstantsKt.NEWRELIC_EVENT_URL, String.class);
            if (dVarI == null || (dVarT = dVarI.t("Content-Type", "application/json")) == null || (dVarT2 = dVarT.t("Accept-Encoding", "gzip, deflate, br")) == null || (dVarT3 = dVarT2.t("Api-Key", BuildConfig.NEW_RELIC_PROPKEY)) == null || (dVarP = dVarT3.p(string)) == null) {
                return;
            }
            dVarP.j();
        }
    }

    private final boolean validateAttributes(HashMap<String, Object> attributes) {
        Iterator<Map.Entry<String, Object>> it = attributes.entrySet().iterator();
        while (it.hasNext()) {
            if (String.valueOf(it.next().getValue()).length() == 0) {
                return false;
            }
        }
        return true;
    }

    @NotNull
    /* JADX INFO: renamed from: getSwid$location_regions_release, reason: from getter */
    public final String getSwid() {
        return this.swid;
    }

    @Override // com.disney.wdpro.locationservices.location_regions.analytics.LocationServicesEventHandler
    public void recordLocationServiceEvent(@NotNull String eventName, @NotNull HashMap<String, Object> attributes) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(attributes, "attributes");
        recordCustomEvent(LSEventsConstantsKt.EVENT_TYPE_EVENTS, eventName, attributes);
    }

    public final void setSwid$location_regions_release(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.swid = str;
    }
}
