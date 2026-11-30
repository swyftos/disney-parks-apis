package com.adobe.marketing.mobile.analytics.internal;

import ae.k;
import ae.n;
import ae.p;
import com.adobe.marketing.mobile.Event;
import com.adobe.marketing.mobile.ExtensionApi;
import com.apptentive.android.sdk.Version;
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
import ld.a0;
import ld.k0;
import ld.l;
import ld.m;
import ld.o;
import ld.r;
import ld.t;
import ld.w;
import ld.x;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\b\u0000\u0018\u0000 (2\u00020\u0001:\u0001\u0016B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J'\u0010\r\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0019\u0010\u0010\u001a\u0004\u0018\u00010\b2\u0006\u0010\u000f\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0012\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0012\u0010\u0011J\u0017\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u001f\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u0018\u001a\u00020\u00132\u0006\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001c\u0010\u001dR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u001eR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001fR\u0014\u0010#\u001a\u00020 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"R\u0016\u0010%\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010$R\u0014\u0010'\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010&¨\u0006)"}, d2 = {"Lcom/adobe/marketing/mobile/analytics/internal/d;", "Lld/l;", "Lcom/adobe/marketing/mobile/analytics/internal/g;", "analyticsState", "Lcom/adobe/marketing/mobile/ExtensionApi;", "extensionApi", "<init>", "(Lcom/adobe/marketing/mobile/analytics/internal/g;Lcom/adobe/marketing/mobile/ExtensionApi;)V", "", "payload", "", "oldTs", "newTs", "g", "(Ljava/lang/String;JJ)Ljava/lang/String;", "state", "d", "(Lcom/adobe/marketing/mobile/analytics/internal/g;)Ljava/lang/String;", "e", "Lld/d;", "dataEntity", "", "a", "(Lld/d;)I", "entity", "Lld/m;", "processingResult", "", "b", "(Lld/d;Lld/m;)V", "Lcom/adobe/marketing/mobile/analytics/internal/g;", "Lcom/adobe/marketing/mobile/ExtensionApi;", "Lld/a0;", "c", "Lld/a0;", "networkService", "J", "lastHitTimestamp", "Ljava/lang/String;", Version.TYPE, "f", "analytics_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class d implements l {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final g analyticsState;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    private final ExtensionApi extensionApi;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    private final a0 networkService;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private long lastHitTimestamp;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    private final String version;

    public d(@NotNull g gVar, @NotNull ExtensionApi extensionApi) {
        Intrinsics.checkNotNullParameter(gVar, "analyticsState");
        Intrinsics.checkNotNullParameter(extensionApi, "extensionApi");
        this.analyticsState = gVar;
        this.extensionApi = extensionApi;
        a0 a0VarH = k0.f().h();
        Intrinsics.checkNotNullExpressionValue(a0VarH, "getInstance().networkService");
        this.networkService = a0VarH;
        this.version = gc.f.b(gc.f.a, null, null, 3, null);
    }

    private final String d(g state) {
        if (!state.s()) {
            t.a("Analytics", "AnalyticsHitProcessor", "getAnalyticsBaseUrl - The Analytics configuration for RSID or host is not found. RSID and host must not be null or empty.", new Object[0]);
            return null;
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append("https://");
        sb2.append(state.getHost());
        sb2.append("/b/ss/");
        String rsids = state.getRsids();
        if (rsids == null) {
            rsids = "";
        }
        sb2.append(rsids);
        sb2.append('/');
        sb2.append(e(state));
        sb2.append('/');
        sb2.append(this.version);
        sb2.append("/s");
        sb2.append(RangesKt.random(new IntRange(0, 100000000), Random.Default));
        String string = sb2.toString();
        if (p.a(string)) {
            return string;
        }
        t.a("Analytics", "AnalyticsHitProcessor", "getAnalyticsBaseUrl - Error building Analytics base URL, returning null", new Object[0]);
        return null;
    }

    private final String e(g state) {
        return state.getIsAnalyticsForwardingEnabled() ? "10" : "0";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void f(m mVar, String str, Ref.ObjectRef objectRef, String str2, Ref.LongRef longRef, d dVar, o oVar) {
        Intrinsics.checkNotNullParameter(mVar, "$processingResult");
        Intrinsics.checkNotNullParameter(str, "$url");
        Intrinsics.checkNotNullParameter(objectRef, "$payload");
        Intrinsics.checkNotNullParameter(str2, "$eventIdentifier");
        Intrinsics.checkNotNullParameter(longRef, "$timestamp");
        Intrinsics.checkNotNullParameter(dVar, "this$0");
        boolean z = false;
        if (oVar == null) {
            t.a("Analytics", "AnalyticsHitProcessor", "processHit - Retrying Analytics hit, there is currently no network connectivity", new Object[0]);
            mVar.a(false);
            return;
        }
        int responseCode = oVar.getResponseCode();
        if (responseCode != 200) {
            if (ArraysKt.contains(new Integer[]{408, 504, 503, -1}, Integer.valueOf(responseCode))) {
                t.a("Analytics", "AnalyticsHitProcessor", "processHit - Retrying Analytics hit, request with url " + str + " failed with recoverable status code " + oVar.getResponseCode(), new Object[0]);
            } else {
                t.f("Analytics", "AnalyticsHitProcessor", "processHit - Dropping Analytics hit, request with url " + str + " failed with error and unrecoverable status code " + oVar.getResponseCode() + ": " + k.a(oVar.a()), new Object[0]);
            }
            oVar.close();
            mVar.a(z);
        }
        t.a("Analytics", "AnalyticsHitProcessor", "processHit - Analytics hit request with url (" + str + ") and payload (" + ((String) objectRef.element) + ") sent successfully", new Object[0]);
        Map<String, Object> mapMapOf = MapsKt.mapOf(new Pair[]{TuplesKt.to("analyticsserverresponse", k.a(oVar.getInputStream())), TuplesKt.to("headers", MapsKt.mapOf(new Pair[]{TuplesKt.to("ETag", oVar.b("ETag")), TuplesKt.to("Server", oVar.b("Server")), TuplesKt.to("Content-Type", oVar.b("Content-Type"))})), TuplesKt.to("hitHost", str), TuplesKt.to("hitUrl", objectRef.element), TuplesKt.to("requestEventIdentifier", str2)});
        if (longRef.element > dVar.analyticsState.getLastResetIdentitiesTimestampSec()) {
            t.a("Analytics", "AnalyticsHitProcessor", "processHit - Dispatching Analytics hit response for request event id %s.", str2);
            dVar.extensionApi.e(new Event.Builder("AnalyticsResponse", "com.adobe.eventType.analytics", "com.adobe.eventSource.responseContent").d(mapMapOf).a());
        } else {
            t.a("Analytics", "AnalyticsHitProcessor", "processHit - Ignoring response for request event id %s as it was received while processing a resetIdentities event.", str2);
        }
        dVar.lastHitTimestamp = longRef.element;
        z = true;
        oVar.close();
        mVar.a(z);
    }

    private final String g(String payload, long oldTs, long newTs) {
        return StringsKt.replaceFirst$default(payload, "&ts=" + oldTs, "&ts=" + newTs, false, 4, (Object) null);
    }

    @Override // ld.l
    public int a(@NotNull ld.d dataEntity) {
        Intrinsics.checkNotNullParameter(dataEntity, "dataEntity");
        return 30;
    }

    @Override // ld.l
    public void b(@NotNull ld.d entity, @NotNull final m processingResult) {
        Intrinsics.checkNotNullParameter(entity, "entity");
        Intrinsics.checkNotNullParameter(processingResult, "processingResult");
        c cVarA = c.INSTANCE.a(entity);
        final String eventIdentifier = cVarA.getEventIdentifier();
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = cVarA.getPayload();
        final Ref.LongRef longRef = new Ref.LongRef();
        longRef.element = cVarA.getTimestampSec();
        if (((CharSequence) objectRef.element).length() == 0) {
            t.a("Analytics", "AnalyticsHitProcessor", "processHit - Dropping Analytics hit, payload is empty.", new Object[0]);
            processingResult.a(true);
            return;
        }
        if (longRef.element < this.analyticsState.getLastResetIdentitiesTimestampSec()) {
            t.a("Analytics", "AnalyticsHitProcessor", "processHit - Dropping Analytics hit, resetIdentities API was called after this request.", new Object[0]);
            processingResult.a(true);
            return;
        }
        if (!this.analyticsState.getIsOfflineTrackingEnabled() && longRef.element < n.h() - ((long) 60)) {
            t.a("Analytics", "AnalyticsHitProcessor", "processHit - Dropping Analytics hit, timestamp exceeds offline disabled wait threshold", new Object[0]);
            processingResult.a(true);
            return;
        }
        if (this.analyticsState.getIsOfflineTrackingEnabled()) {
            long j = longRef.element;
            long j2 = this.lastHitTimestamp;
            if (j - j2 < 0) {
                long j3 = j2 + 1;
                t.a("Analytics", "AnalyticsHitProcessor", "processHit - Adjusting out of order hit timestamp " + cVarA + ".timestamp -> " + j3, new Object[0]);
                objectRef.element = g((String) objectRef.element, longRef.element, j3);
                longRef.element = j3;
            }
        }
        final String strD = d(this.analyticsState);
        if (strD == null) {
            t.a("Analytics", "AnalyticsHitProcessor", "processHit - Retrying Analytics hit, error generating base url.", new Object[0]);
            processingResult.a(false);
            return;
        }
        if (this.analyticsState.getIsAssuranceSessionActive()) {
            objectRef.element = ((String) objectRef.element) + "&p.&debug=true&.p";
        }
        Map mapMapOf = MapsKt.mapOf(TuplesKt.to("Content-Type", "application/x-www-form-urlencoded"));
        r rVar = r.POST;
        byte[] bytes = ((String) objectRef.element).getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "this as java.lang.String).getBytes(charset)");
        this.networkService.a(new x(strD, rVar, bytes, mapMapOf, 5, 5), new w() { // from class: gc.b
            @Override // ld.w
            public final void a(o oVar) {
                com.adobe.marketing.mobile.analytics.internal.d.f(processingResult, strD, objectRef, eventIdentifier, longRef, this, oVar);
            }
        });
    }
}
