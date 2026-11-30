package com.adobe.marketing.mobile.analytics.internal;

import com.adobe.marketing.mobile.Event;
import com.adobe.marketing.mobile.EventSource;
import com.adobe.marketing.mobile.EventType;
import com.adobe.marketing.mobile.ExtensionApi;
import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import com.adobe.marketing.mobile.assurance.internal.AssuranceConstants;
import com.adobe.marketing.mobile.services.DataEntity;
import com.adobe.marketing.mobile.services.HitProcessing;
import com.adobe.marketing.mobile.services.HitProcessingResult;
import com.adobe.marketing.mobile.services.HttpConnecting;
import com.adobe.marketing.mobile.services.HttpMethod;
import com.adobe.marketing.mobile.services.Log;
import com.adobe.marketing.mobile.services.NetworkCallback;
import com.adobe.marketing.mobile.services.NetworkRequest;
import com.adobe.marketing.mobile.services.Networking;
import com.adobe.marketing.mobile.services.ServiceProvider;
import com.adobe.marketing.mobile.util.StreamUtils;
import com.adobe.marketing.mobile.util.TimeUtils;
import com.adobe.marketing.mobile.util.UrlUtils;
import com.assaabloy.mobilekeys.api.EndpointInfo;
import com.disney.wdpro.httpclient.HttpStatus;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.ArraysKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.random.Random;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: AnalyticsHitProcessor.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0006\b\u0000\u0018\u0000 \"2\u00020\u0001:\u0001\"B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0012\u0010\r\u001a\u0004\u0018\u00010\f2\u0006\u0010\u000e\u001a\u00020\u0003H\u0002J\u0010\u0010\u000f\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\u0003H\u0002J\r\u0010\u0010\u001a\u00020\bH\u0001¢\u0006\u0002\b\u0011J\u0018\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0017H\u0016J \u0010\u0018\u001a\u00020\f2\u0006\u0010\u0019\u001a\u00020\f2\u0006\u0010\u001a\u001a\u00020\b2\u0006\u0010\u001b\u001a\u00020\bH\u0002J\u0010\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u0015H\u0016J\u0015\u0010\u001f\u001a\u00020\u00132\u0006\u0010 \u001a\u00020\bH\u0001¢\u0006\u0002\b!R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006#"}, d2 = {"Lcom/adobe/marketing/mobile/analytics/internal/AnalyticsHitProcessor;", "Lcom/adobe/marketing/mobile/services/HitProcessing;", "analyticsState", "Lcom/adobe/marketing/mobile/analytics/internal/AnalyticsState;", "extensionApi", "Lcom/adobe/marketing/mobile/ExtensionApi;", "(Lcom/adobe/marketing/mobile/analytics/internal/AnalyticsState;Lcom/adobe/marketing/mobile/ExtensionApi;)V", "lastHitTimestamp", "", "networkService", "Lcom/adobe/marketing/mobile/services/Networking;", "version", "", "getAnalyticsBaseUrl", "state", "getAnalyticsResponseType", "getLastHitTimestamp", "getLastHitTimestamp$analytics_phoneRelease", "processHit", "", "entity", "Lcom/adobe/marketing/mobile/services/DataEntity;", "processingResult", "Lcom/adobe/marketing/mobile/services/HitProcessingResult;", "replaceTimestampInPayload", AssuranceConstants.AssuranceEventKeys.PAYLOAD, "oldTs", "newTs", "retryInterval", "", "dataEntity", "setLastHitTimestamp", "timestamp", "setLastHitTimestamp$analytics_phoneRelease", "Companion", "analytics_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public final class AnalyticsHitProcessor implements HitProcessing {
    private static final String CLASS_NAME = "AnalyticsHitProcessor";
    private static final String CONTENT_TYPE_URL_ENCODED = "application/x-www-form-urlencoded";
    private static final int HIT_QUEUE_RETRY_TIME_SECONDS = 30;
    private static final int TIMESTAMP_DISABLED_WAIT_THRESHOLD_SECONDS = 60;
    private final AnalyticsState analyticsState;
    private final ExtensionApi extensionApi;
    private long lastHitTimestamp;
    private final Networking networkService;
    private final String version;

    @Override // com.adobe.marketing.mobile.services.HitProcessing
    public int retryInterval(DataEntity dataEntity) {
        Intrinsics.checkNotNullParameter(dataEntity, "dataEntity");
        return 30;
    }

    public AnalyticsHitProcessor(AnalyticsState analyticsState, ExtensionApi extensionApi) {
        Intrinsics.checkNotNullParameter(analyticsState, "analyticsState");
        Intrinsics.checkNotNullParameter(extensionApi, "extensionApi");
        this.analyticsState = analyticsState;
        this.extensionApi = extensionApi;
        Networking networkService = ServiceProvider.getInstance().getNetworkService();
        Intrinsics.checkNotNullExpressionValue(networkService, "getInstance().networkService");
        this.networkService = networkService;
        this.version = AnalyticsVersionProvider.buildVersionString$analytics_phoneRelease$default(AnalyticsVersionProvider.INSTANCE, null, null, 3, null);
    }

    @Override // com.adobe.marketing.mobile.services.HitProcessing
    public void processHit(DataEntity entity, final HitProcessingResult processingResult) {
        Intrinsics.checkNotNullParameter(entity, "entity");
        Intrinsics.checkNotNullParameter(processingResult, "processingResult");
        AnalyticsHit analyticsHitFrom$analytics_phoneRelease = AnalyticsHit.INSTANCE.from$analytics_phoneRelease(entity);
        final String eventIdentifier = analyticsHitFrom$analytics_phoneRelease.getEventIdentifier();
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = analyticsHitFrom$analytics_phoneRelease.getPayload();
        final Ref.LongRef longRef = new Ref.LongRef();
        longRef.element = analyticsHitFrom$analytics_phoneRelease.getTimestampSec();
        if (((CharSequence) objectRef.element).length() == 0) {
            Log.debug("Analytics", CLASS_NAME, "processHit - Dropping Analytics hit, payload is empty.", new Object[0]);
            processingResult.complete(true);
            return;
        }
        if (longRef.element < this.analyticsState.getLastResetIdentitiesTimestampSec()) {
            Log.debug("Analytics", CLASS_NAME, "processHit - Dropping Analytics hit, resetIdentities API was called after this request.", new Object[0]);
            processingResult.complete(true);
            return;
        }
        if (!this.analyticsState.getIsOfflineTrackingEnabled() && longRef.element < TimeUtils.getUnixTimeInSeconds() - ((long) TIMESTAMP_DISABLED_WAIT_THRESHOLD_SECONDS)) {
            Log.debug("Analytics", CLASS_NAME, "processHit - Dropping Analytics hit, timestamp exceeds offline disabled wait threshold", new Object[0]);
            processingResult.complete(true);
            return;
        }
        if (this.analyticsState.getIsOfflineTrackingEnabled()) {
            long j = longRef.element;
            long j2 = this.lastHitTimestamp;
            if (j - j2 < 0) {
                long j3 = j2 + 1;
                Log.debug("Analytics", CLASS_NAME, "processHit - Adjusting out of order hit timestamp " + analyticsHitFrom$analytics_phoneRelease + ".timestamp -> " + j3, new Object[0]);
                objectRef.element = replaceTimestampInPayload((String) objectRef.element, longRef.element, j3);
                longRef.element = j3;
            }
        }
        final String analyticsBaseUrl = getAnalyticsBaseUrl(this.analyticsState);
        if (analyticsBaseUrl == null) {
            Log.debug("Analytics", CLASS_NAME, "processHit - Retrying Analytics hit, error generating base url.", new Object[0]);
            processingResult.complete(false);
            return;
        }
        if (this.analyticsState.getIsAssuranceSessionActive()) {
            objectRef.element = ((String) objectRef.element) + AnalyticsConstants.ANALYTICS_REQUEST_DEBUG_API_PAYLOAD;
        }
        Map mapMapOf = MapsKt.mapOf(TuplesKt.to("Content-Type", "application/x-www-form-urlencoded"));
        HttpMethod httpMethod = HttpMethod.POST;
        byte[] bytes = ((String) objectRef.element).getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "this as java.lang.String).getBytes(charset)");
        this.networkService.connectAsync(new NetworkRequest(analyticsBaseUrl, httpMethod, bytes, mapMapOf, 5, 5), new NetworkCallback() { // from class: com.adobe.marketing.mobile.analytics.internal.AnalyticsHitProcessor$$ExternalSyntheticLambda0
            @Override // com.adobe.marketing.mobile.services.NetworkCallback
            public final void call(HttpConnecting httpConnecting) {
                AnalyticsHitProcessor.processHit$lambda$1(processingResult, analyticsBaseUrl, objectRef, eventIdentifier, longRef, this, httpConnecting);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void processHit$lambda$1(HitProcessingResult hitProcessingResult, String str, Ref.ObjectRef objectRef, String str2, Ref.LongRef longRef, AnalyticsHitProcessor analyticsHitProcessor, HttpConnecting httpConnecting) {
        Intrinsics.checkNotNullParameter(hitProcessingResult, "$processingResult");
        Intrinsics.checkNotNullParameter(str, "$url");
        Intrinsics.checkNotNullParameter(objectRef, "$payload");
        Intrinsics.checkNotNullParameter(str2, "$eventIdentifier");
        Intrinsics.checkNotNullParameter(longRef, "$timestamp");
        Intrinsics.checkNotNullParameter(analyticsHitProcessor, "this$0");
        boolean z = false;
        if (httpConnecting == null) {
            Log.debug("Analytics", CLASS_NAME, "processHit - Retrying Analytics hit, there is currently no network connectivity", new Object[0]);
            hitProcessingResult.complete(false);
            return;
        }
        int responseCode = httpConnecting.getResponseCode();
        if (responseCode == 200) {
            Log.debug("Analytics", CLASS_NAME, "processHit - Analytics hit request with url (" + str + ") and payload (" + ((String) objectRef.element) + ") sent successfully", new Object[0]);
            Map<String, Object> mapMapOf = MapsKt.mapOf(new Pair[]{TuplesKt.to(AnalyticsConstants.EventDataKeys.Analytics.ANALYTICS_SERVER_RESPONSE, StreamUtils.readAsString(httpConnecting.getInputStream())), TuplesKt.to(AnalyticsConstants.EventDataKeys.Analytics.HEADERS_RESPONSE, MapsKt.mapOf(new Pair[]{TuplesKt.to("ETag", httpConnecting.getResponsePropertyValue("ETag")), TuplesKt.to(AnalyticsConstants.EventDataKeys.Analytics.SERVER_HEADER, httpConnecting.getResponsePropertyValue(AnalyticsConstants.EventDataKeys.Analytics.SERVER_HEADER)), TuplesKt.to("Content-Type", httpConnecting.getResponsePropertyValue("Content-Type"))})), TuplesKt.to(AnalyticsConstants.EventDataKeys.Analytics.HIT_HOST, str), TuplesKt.to(AnalyticsConstants.EventDataKeys.Analytics.HIT_URL, objectRef.element), TuplesKt.to(AnalyticsConstants.EventDataKeys.Analytics.REQUEST_EVENT_IDENTIFIER, str2)});
            if (longRef.element > analyticsHitProcessor.analyticsState.getLastResetIdentitiesTimestampSec()) {
                Log.debug("Analytics", CLASS_NAME, "processHit - Dispatching Analytics hit response for request event id %s.", str2);
                analyticsHitProcessor.extensionApi.dispatch(new Event.Builder("AnalyticsResponse", EventType.ANALYTICS, EventSource.RESPONSE_CONTENT).setEventData(mapMapOf).build());
            } else {
                Log.debug("Analytics", CLASS_NAME, "processHit - Ignoring response for request event id %s as it was received while processing a resetIdentities event.", str2);
            }
            analyticsHitProcessor.lastHitTimestamp = longRef.element;
        } else {
            if (ArraysKt.contains(new Integer[]{Integer.valueOf(HttpStatus.SC_REQUEST_TIMEOUT), Integer.valueOf(HttpStatus.SC_GATEWAY_TIMEOUT), Integer.valueOf(HttpStatus.SC_SERVICE_UNAVAILABLE), -1}, Integer.valueOf(responseCode))) {
                Log.debug("Analytics", CLASS_NAME, "processHit - Retrying Analytics hit, request with url " + str + " failed with recoverable status code " + httpConnecting.getResponseCode(), new Object[0]);
            } else {
                Log.warning("Analytics", CLASS_NAME, "processHit - Dropping Analytics hit, request with url " + str + " failed with error and unrecoverable status code " + httpConnecting.getResponseCode() + ": " + StreamUtils.readAsString(httpConnecting.getErrorStream()), new Object[0]);
            }
            httpConnecting.close();
            hitProcessingResult.complete(z);
        }
        z = true;
        httpConnecting.close();
        hitProcessingResult.complete(z);
    }

    private final String replaceTimestampInPayload(String payload, long oldTs, long newTs) {
        return StringsKt.replaceFirst$default(payload, "&ts=" + oldTs, "&ts=" + newTs, false, 4, (Object) null);
    }

    private final String getAnalyticsBaseUrl(AnalyticsState state) {
        if (!state.isAnalyticsConfigured()) {
            Log.debug("Analytics", CLASS_NAME, "getAnalyticsBaseUrl - The Analytics configuration for RSID or host is not found. RSID and host must not be null or empty.", new Object[0]);
            return null;
        }
        StringBuilder sbAppend = new StringBuilder("https://").append(state.getHost()).append("/b/ss/");
        String rsids = state.getRsids();
        if (rsids == null) {
            rsids = "";
        }
        String string = sbAppend.append(rsids).append('/').append(getAnalyticsResponseType(state)).append('/').append(this.version).append("/s").append(RangesKt.random(new IntRange(0, 100000000), Random.Default)).toString();
        if (UrlUtils.isValidUrl(string)) {
            return string;
        }
        Log.debug("Analytics", CLASS_NAME, "getAnalyticsBaseUrl - Error building Analytics base URL, returning null", new Object[0]);
        return null;
    }

    private final String getAnalyticsResponseType(AnalyticsState state) {
        return state.getIsAnalyticsForwardingEnabled() ? "10" : EndpointInfo.UNPERSONALIZED_ENDPOINT_ID;
    }

    /* JADX INFO: renamed from: getLastHitTimestamp$analytics_phoneRelease, reason: from getter */
    public final long getLastHitTimestamp() {
        return this.lastHitTimestamp;
    }

    public final void setLastHitTimestamp$analytics_phoneRelease(long timestamp) {
        this.lastHitTimestamp = timestamp;
    }
}
