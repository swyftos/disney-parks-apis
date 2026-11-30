package com.adobe.marketing.mobile.analytics.internal;

import ae.m;
import apptentive.com.android.feedback.textmodal.TextModalViewModel;
import com.adobe.marketing.mobile.Event;
import com.adobe.marketing.mobile.Extension;
import com.adobe.marketing.mobile.ExtensionApi;
import com.adobe.marketing.mobile.ExtensionEventListener;
import com.adobe.marketing.mobile.MobilePrivacyStatus;
import com.adobe.marketing.mobile.SharedStateResolution;
import com.adobe.marketing.mobile.SharedStateResult;
import com.adobe.marketing.mobile.SharedStateStatus;
import com.adobe.marketing.mobile.analytics.internal.AnalyticsExtension;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import ld.k0;
import ld.t;
import ld.v;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
@Metadata(d1 = {"\u0000|\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0011\n\u0002\u0010 \n\u0002\b\n\n\u0002\u0010%\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u0000 e2\u00020\u0001:\u0001fB\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u001b\b\u0011\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0004\u0010\bJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000e\u0010\rJ\u0017\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000f\u0010\rJ\u000f\u0010\u0010\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0012\u0010\rJ\u0017\u0010\u0013\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0013\u0010\rJ\u0017\u0010\u0014\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0014\u0010\rJ%\u0010\u001a\u001a\u00020\u00192\u0014\u0010\u0018\u001a\u0010\u0012\u0004\u0012\u00020\u0016\u0012\u0006\u0012\u0004\u0018\u00010\u00170\u0015H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001c\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u001c\u0010\rJ\u0017\u0010\u001d\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u001d\u0010\rJ?\u0010$\u001a\u00020\u000b2\b\u0010\u001e\u001a\u0004\u0018\u00010\u00162\b\u0010 \u001a\u0004\u0018\u00010\u001f2\b\u0010!\u001a\u0004\u0018\u00010\u00162\b\u0010\"\u001a\u0004\u0018\u00010\u00162\u0006\u0010#\u001a\u00020\u0016H\u0002¢\u0006\u0004\b$\u0010%J+\u0010&\u001a\u00020\u000b2\b\u0010!\u001a\u0004\u0018\u00010\u00162\b\u0010\"\u001a\u0004\u0018\u00010\u00162\u0006\u0010#\u001a\u00020\u0016H\u0002¢\u0006\u0004\b&\u0010'J\u0017\u0010)\u001a\u00020\u000b2\u0006\u0010(\u001a\u00020\u001fH\u0002¢\u0006\u0004\b)\u0010*J\u0017\u0010+\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b+\u0010\rJ\u001d\u0010,\u001a\u0010\u0012\u0004\u0012\u00020\u0016\u0012\u0006\u0012\u0004\u0018\u00010\u00170\u0015H\u0002¢\u0006\u0004\b,\u0010-J-\u0010/\u001a\u00020\u000b2\u0014\u0010.\u001a\u0010\u0012\u0004\u0012\u00020\u0016\u0012\u0006\u0012\u0004\u0018\u00010\u00170\u00152\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b/\u00100J%\u00103\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\t2\f\u00102\u001a\b\u0012\u0004\u0012\u00020\u001601H\u0002¢\u0006\u0004\b3\u00104J-\u00105\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\t2\u0014\u0010.\u001a\u0010\u0012\u0004\u0012\u00020\u0016\u0012\u0006\u0012\u0004\u0018\u00010\u00170\u0015H\u0002¢\u0006\u0004\b5\u00106J=\u00109\u001a\u00020\u000b2\u0014\u0010\u0018\u001a\u0010\u0012\u0004\u0012\u00020\u0016\u0012\u0006\u0012\u0004\u0018\u00010\u00170\u00152\u0006\u00107\u001a\u00020\u001f2\u0006\u00108\u001a\u00020\u00192\u0006\u0010#\u001a\u00020\u0016H\u0002¢\u0006\u0004\b9\u0010:J9\u0010=\u001a\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00160<2\u0006\u00107\u001a\u00020\u001f2\u0014\u0010;\u001a\u0010\u0012\u0004\u0012\u00020\u0016\u0012\u0006\u0012\u0004\u0018\u00010\u00170\u0015H\u0002¢\u0006\u0004\b=\u0010>J9\u0010A\u001a\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00160<2\u0014\u0010?\u001a\u0010\u0012\u0004\u0012\u00020\u0016\u0012\u0006\u0012\u0004\u0018\u00010\u00170\u00152\u0006\u0010@\u001a\u00020\u001fH\u0002¢\u0006\u0004\bA\u0010BJ\u000f\u0010C\u001a\u00020\u000bH\u0002¢\u0006\u0004\bC\u0010\u0011J\u000f\u0010D\u001a\u00020\u000bH\u0002¢\u0006\u0004\bD\u0010\u0011J1\u0010E\u001a\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00160\u00152\u0014\u0010\u0018\u001a\u0010\u0012\u0004\u0012\u00020\u0016\u0012\u0006\u0012\u0004\u0018\u00010\u00170\u0015H\u0002¢\u0006\u0004\bE\u0010FJ\u000f\u0010G\u001a\u00020\u0016H\u0014¢\u0006\u0004\bG\u0010HJ\u000f\u0010I\u001a\u00020\u0016H\u0014¢\u0006\u0004\bI\u0010HJ\u000f\u0010J\u001a\u00020\u0016H\u0014¢\u0006\u0004\bJ\u0010HJ\u000f\u0010K\u001a\u00020\u000bH\u0014¢\u0006\u0004\bK\u0010\u0011J\u0017\u0010L\u001a\u00020\u00192\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\bL\u0010MJ\u0017\u0010N\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0001¢\u0006\u0004\bN\u0010\rJ\u0017\u0010O\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0001¢\u0006\u0004\bO\u0010\rJ\u0017\u0010P\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0001¢\u0006\u0004\bP\u0010\rJ\u0017\u0010Q\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0001¢\u0006\u0004\bQ\u0010\rR\u0014\u0010S\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bI\u0010RR\u0014\u0010W\u001a\u00020T8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bU\u0010VR\u0014\u0010[\u001a\u00020X8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bY\u0010ZR\u0014\u0010^\u001a\u00020\\8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bG\u0010]R\u0014\u0010a\u001a\u00020_8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bJ\u0010`R\u0014\u0010d\u001a\u00020b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bK\u0010c¨\u0006g"}, d2 = {"Lcom/adobe/marketing/mobile/analytics/internal/AnalyticsExtension;", "Lcom/adobe/marketing/mobile/Extension;", "Lcom/adobe/marketing/mobile/ExtensionApi;", "extensionApi", "<init>", "(Lcom/adobe/marketing/mobile/ExtensionApi;)V", "Lcom/adobe/marketing/mobile/analytics/internal/b;", "database", "(Lcom/adobe/marketing/mobile/ExtensionApi;Lcom/adobe/marketing/mobile/analytics/internal/b;)V", "Lcom/adobe/marketing/mobile/Event;", TextModalViewModel.CODE_POINT_EVENT, "", "y", "(Lcom/adobe/marketing/mobile/Event;)V", "w", "A", "N", "()V", "t", "v", "u", "", "", "", "eventData", "", "F", "(Ljava/util/Map;)Z", "J", "K", "previousSessionLength", "", "previousSessionPauseTimestamp", "previousOSVersion", "previousAppIdVersion", "eventUniqueIdentifier", "m", "(Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "l", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "timeout", "M", "(J)V", "B", "s", "()Ljava/util/Map;", "data", "q", "(Ljava/util/Map;Lcom/adobe/marketing/mobile/Event;)V", "", "dependencies", "L", "(Lcom/adobe/marketing/mobile/Event;Ljava/util/List;)V", "E", "(Lcom/adobe/marketing/mobile/Event;Ljava/util/Map;)V", "timeStampInSeconds", "isBackdatedHit", "I", "(Ljava/util/Map;JZLjava/lang/String;)V", "trackEventData", "", "G", "(JLjava/util/Map;)Ljava/util/Map;", "trackData", "timestamp", "H", "(Ljava/util/Map;J)Ljava/util/Map;", "p", "n", "o", "(Ljava/util/Map;)Ljava/util/Map;", "e", "()Ljava/lang/String;", "b", "f", "g", "i", "(Lcom/adobe/marketing/mobile/Event;)Z", "z", "C", "D", "x", "Lcom/adobe/marketing/mobile/analytics/internal/b;", "analyticsDatabase", "Lcom/adobe/marketing/mobile/analytics/internal/e;", "c", "Lcom/adobe/marketing/mobile/analytics/internal/e;", "analyticsProperties", "Lcom/adobe/marketing/mobile/analytics/internal/g;", "d", "Lcom/adobe/marketing/mobile/analytics/internal/g;", "analyticsState", "Lld/v;", "Lld/v;", "dataStore", "Lcom/adobe/marketing/mobile/ExtensionEventListener;", "Lcom/adobe/marketing/mobile/ExtensionEventListener;", "eventHandler", "Lgc/e;", "Lgc/e;", "analyticsTimer", "h", "a", "analytics_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
@SourceDebugExtension({"SMAP\nAnalyticsExtension.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AnalyticsExtension.kt\ncom/adobe/marketing/mobile/analytics/internal/AnalyticsExtension\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n*L\n1#1,1198:1\n215#2,2:1199\n1271#3,2:1201\n1285#3,4:1203\n1238#3,4:1216\n483#4,7:1207\n442#4:1214\n392#4:1215\n*S KotlinDebug\n*F\n+ 1 AnalyticsExtension.kt\ncom/adobe/marketing/mobile/analytics/internal/AnalyticsExtension\n*L\n665#1:1199,2\n944#1:1201,2\n944#1:1203,4\n1195#1:1216,4\n1195#1:1207,7\n1195#1:1214\n1195#1:1215\n*E\n"})
public final class AnalyticsExtension extends Extension {

    @NotNull
    private static final List<String> i = CollectionsKt.listOf(new String[]{"com.adobe.module.configuration", "com.adobe.module.identity"});

    @NotNull
    private static final List<String> j = CollectionsKt.listOf(new String[]{"com.adobe.module.lifecycle", "com.adobe.assurance", "com.adobe.module.places"});

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    private final com.adobe.marketing.mobile.analytics.internal.b analyticsDatabase;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    private final e analyticsProperties;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    private final g analyticsState;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    private final v dataStore;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @NotNull
    private final ExtensionEventListener eventHandler;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @NotNull
    private final gc.e analyticsTimer;

    @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 5, 1}, xi = 48)
    static final class b extends Lambda implements Function0<Unit> {
        b() {
            super(0);
        }

        public /* bridge */ /* synthetic */ Object invoke() {
            m208invoke();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m208invoke() {
            t.f("Analytics", "AnalyticsExtension", "waitForAcquisitionData - Launch hit delay has expired without referrer data.", new Object[0]);
            AnalyticsExtension.this.analyticsDatabase.b(com.adobe.marketing.mobile.analytics.internal.b.EnumC0018b.REFERRER);
        }
    }

    @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 5, 1}, xi = 48)
    static final class c extends Lambda implements Function0<Unit> {
        c() {
            super(0);
        }

        public /* bridge */ /* synthetic */ Object invoke() {
            m209invoke();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m209invoke() {
            t.f("Analytics", "AnalyticsExtension", "waitForLifecycleData - Lifecycle timeout has expired without Lifecycle data", new Object[0]);
            AnalyticsExtension.this.analyticsDatabase.b(com.adobe.marketing.mobile.analytics.internal.b.EnumC0018b.LIFECYCLE);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AnalyticsExtension(@NotNull ExtensionApi extensionApi) {
        this(extensionApi, null);
        Intrinsics.checkNotNullParameter(extensionApi, "extensionApi");
    }

    private final void A(Event event) {
        if (Intrinsics.areEqual(event.w(), "com.adobe.eventType.lifecycle") && Intrinsics.areEqual(event.t(), "com.adobe.eventSource.responseContent")) {
            L(event, CollectionsKt.plus(i, j));
            K(event);
        }
    }

    private final void B(Event event) {
        t.a("Analytics", "AnalyticsExtension", "handleOptOut - Privacy status is opted-out. Queued Analytics hits, stored state data, and properties will be cleared.", new Object[0]);
        this.analyticsDatabase.i();
        this.analyticsProperties.e();
        a().c(s(), event);
    }

    private final void E(Event event, Map<String, ? extends Object> data) {
        if (data.isEmpty()) {
            t.a("Analytics", "AnalyticsExtension", "handleTrackRequest - event data is null or empty.", new Object[0]);
        } else if (F(data)) {
            long jV = event.v();
            String strX = event.x();
            Intrinsics.checkNotNullExpressionValue(strX, "event.uniqueIdentifier");
            I(data, jV, false, strX);
        }
    }

    private final boolean F(Map<String, ? extends Object> eventData) {
        return eventData.containsKey("state") || eventData.containsKey("action") || eventData.containsKey("contextdata");
    }

    private final Map<String, String> G(long timeStampInSeconds, Map<String, ? extends Object> trackEventData) {
        HashMap map = new HashMap();
        map.putAll(this.analyticsState.j());
        Map<String, ? extends Object> mapV = ae.b.v(String.class, trackEventData, "contextdata", null);
        if (mapV != null) {
            map.putAll(o(mapV));
        }
        String strQ = ae.b.q(trackEventData, "action", null);
        boolean zL = ae.b.l(trackEventData, "trackinternal", false);
        if (!m.a(strQ)) {
            String str = zL ? "a.internalaction" : "a.action";
            Intrinsics.checkNotNullExpressionValue(strQ, "actionName");
            map.put(str, strQ);
        }
        long lifecycleSessionStartTimestamp = this.analyticsState.getLifecycleSessionStartTimestamp();
        if (lifecycleSessionStartTimestamp > 0) {
            long seconds = timeStampInSeconds - TimeUnit.MILLISECONDS.toSeconds(lifecycleSessionStartTimestamp);
            if (1 <= seconds && seconds <= this.analyticsState.getLifecycleMaxSessionLength()) {
                map.put("a.TimeSinceLaunch", String.valueOf(seconds));
            }
        }
        if (this.analyticsState.getPrivacyStatus() == MobilePrivacyStatus.UNKNOWN) {
            map.put("a.privacy.mode", "unknown");
        }
        String strQ2 = ae.b.q(trackEventData, "requestEventIdentifier", null);
        if (strQ2 != null) {
            map.put("a.DebugEventIdentifier", strQ2);
        }
        return map;
    }

    private final Map<String, String> H(Map<String, ? extends Object> trackData, long timestamp) {
        HashMap map = new HashMap();
        String strQ = ae.b.q(trackData, "action", null);
        String strQ2 = ae.b.q(trackData, "state", null);
        if (!m.a(strQ)) {
            map.put("pe", "lnk_o");
            map.put("pev2", (ae.b.l(trackData, "trackinternal", false) ? "ADBINTERNAL:" : "AMACTION:") + strQ);
        }
        String applicationID = this.analyticsState.getApplicationID();
        if (applicationID != null) {
            map.put("pageName", applicationID);
        }
        if (!m.a(strQ2)) {
            Intrinsics.checkNotNullExpressionValue(strQ2, "stateName");
            map.put("pageName", strQ2);
        }
        String strB = this.analyticsProperties.b();
        if (strB != null) {
            map.put("aid", strB);
        }
        String strD = this.analyticsProperties.d();
        if (strD != null) {
            map.put("vid", strD);
        }
        map.put("ce", e.INSTANCE.a());
        String str = j.a;
        Intrinsics.checkNotNullExpressionValue(str, "TIMESTAMP_TIMEZONE_OFFSET");
        map.put("t", str);
        if (this.analyticsState.getIsOfflineTrackingEnabled()) {
            map.put("ts", String.valueOf(timestamp));
        }
        if (this.analyticsState.y()) {
            map.putAll(this.analyticsState.g());
        }
        map.put("cp", "foreground");
        if (k0.f().a() == null) {
            t.e("Analytics", "AnalyticsExtension", "processAnalyticsVars - Unable to access platform services to retrieve foreground/background state. Defaulting customer perspective to foreground.", new Object[0]);
            return map;
        }
        ld.c cVarD = k0.f().a().d();
        Intrinsics.checkNotNullExpressionValue(cVarD, "getInstance().appContextService.appState");
        if (cVarD == ld.c.BACKGROUND) {
            map.put("cp", "background");
        }
        return map;
    }

    private final void I(Map<String, ? extends Object> eventData, long timeStampInSeconds, boolean isBackdatedHit, String eventUniqueIdentifier) {
        if (MobilePrivacyStatus.OPT_OUT == this.analyticsState.getPrivacyStatus()) {
            t.f("Analytics", "AnalyticsExtension", "track - Dropping the Analytics track request, privacy status is opted out.", new Object[0]);
            return;
        }
        if (!this.analyticsState.s()) {
            t.f("Analytics", "AnalyticsExtension", "track - Dropping the Analytics track request, Analytics is not configured.", new Object[0]);
            return;
        }
        this.analyticsProperties.g(timeStampInSeconds);
        this.analyticsDatabase.h(f.INSTANCE.a(this.analyticsState, G(timeStampInSeconds, eventData), H(eventData, timeStampInSeconds)), timeStampInSeconds, eventUniqueIdentifier, isBackdatedHit);
    }

    private final void J(Event event) {
        Map<String, ? extends Object> mapV = ae.b.v(String.class, event.o(), "contextdata", MapsKt.emptyMap());
        Intrinsics.checkNotNullExpressionValue(mapV, "optTypedMap(\n           …     emptyMap()\n        )");
        if (this.analyticsTimer.f()) {
            t.a("Analytics", "AnalyticsExtension", "trackAcquisition - Cancelling referrer timer", new Object[0]);
            this.analyticsTimer.d();
        }
        if (this.analyticsDatabase.d()) {
            t.a("Analytics", "AnalyticsExtension", "trackAcquisition - Append referrer data to pending hit", new Object[0]);
            this.analyticsDatabase.f(com.adobe.marketing.mobile.analytics.internal.b.EnumC0018b.REFERRER, mapV);
            return;
        }
        this.analyticsDatabase.b(com.adobe.marketing.mobile.analytics.internal.b.EnumC0018b.REFERRER);
        t.a("Analytics", "AnalyticsExtension", "trackAcquisition - Sending referrer data as separate tracking hit", new Object[0]);
        HashMap map = new HashMap();
        map.put("action", "AdobeLink");
        map.put("contextdata", mapV);
        map.put("trackinternal", Boolean.TRUE);
        long jV = event.v();
        String strX = event.x();
        Intrinsics.checkNotNullExpressionValue(strX, "event.uniqueIdentifier");
        I(map, jV, false, strX);
    }

    private final void K(Event event) {
        Map mapV = ae.b.v(String.class, event.o(), "lifecyclecontextdata", null);
        if (mapV == null) {
            t.a("Analytics", "AnalyticsExtension", "trackLifecycle - Failed to track lifecycle event (context data was null or empty)", new Object[0]);
            return;
        }
        HashMap map = new HashMap(mapV);
        HashMap map2 = new HashMap();
        String str = (String) map.remove("previousosversion");
        String str2 = (String) map.remove("previousappid");
        for (Map.Entry<String, String> entry : a.a.a().entrySet()) {
            String str3 = (String) map.get(entry.getKey());
            if (str3 != null && str3.length() > 0) {
                map2.put(entry.getValue(), str3);
                map.remove(entry.getKey());
            }
        }
        map2.putAll(map);
        if (map2.containsKey("a.InstallEvent")) {
            M(TimeUnit.SECONDS.toMillis(this.analyticsState.getReferrerTimeout()));
        } else if (map2.containsKey("a.LaunchEvent")) {
            M(500L);
        }
        if (this.analyticsState.getIsBackdateSessionInfoEnabled() && this.analyticsState.getIsOfflineTrackingEnabled()) {
            if (map2.containsKey("a.CrashEvent")) {
                map2.remove("a.CrashEvent");
                String strX = event.x();
                Intrinsics.checkNotNullExpressionValue(strX, "event.uniqueIdentifier");
                l(str, str2, strX);
            }
            if (map2.containsKey("a.PrevSessionLength")) {
                String str4 = (String) map2.remove("a.PrevSessionLength");
                String str5 = (String) map.remove("previoussessionpausetimestampmillis");
                Long lValueOf = str5 != null ? Long.valueOf(Long.parseLong(str5)) : null;
                String strX2 = event.x();
                Intrinsics.checkNotNullExpressionValue(strX2, "event.uniqueIdentifier");
                m(str4, lValueOf, str, str2, strX2);
            }
        }
        if (this.analyticsTimer.e()) {
            t.a("Analytics", "AnalyticsExtension", "trackLifecycle - Cancelling lifecycle timer", new Object[0]);
            this.analyticsTimer.c();
        }
        if (this.analyticsDatabase.d()) {
            t.a("Analytics", "AnalyticsExtension", "trackLifecycle - Append lifecycle data to pending hit", new Object[0]);
            this.analyticsDatabase.f(com.adobe.marketing.mobile.analytics.internal.b.EnumC0018b.LIFECYCLE, map2);
            return;
        }
        this.analyticsDatabase.b(com.adobe.marketing.mobile.analytics.internal.b.EnumC0018b.LIFECYCLE);
        t.a("Analytics", "AnalyticsExtension", "trackLifecycle - Sending lifecycle data as separate tracking hit", new Object[0]);
        HashMap map3 = new HashMap();
        map3.put("action", "Lifecycle");
        map3.put("contextdata", map2);
        map3.put("trackinternal", Boolean.TRUE);
        long jV = event.v();
        String strX3 = event.x();
        Intrinsics.checkNotNullExpressionValue(strX3, "event.uniqueIdentifier");
        I(map3, jV, false, strX3);
    }

    private final void L(Event event, List<String> dependencies) {
        List<String> list = dependencies;
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(list, 10)), 16));
        for (Object obj : list) {
            SharedStateResult sharedStateResultG = a().g((String) obj, event, true, SharedStateResolution.ANY);
            linkedHashMap.put(obj, sharedStateResultG != null ? sharedStateResultG.b() : null);
        }
        this.analyticsState.B(linkedHashMap);
    }

    private final void M(long timeout) {
        t.a("Analytics", "AnalyticsExtension", "waitForAcquisitionData - Referrer timer scheduled with timeout " + timeout, new Object[0]);
        this.analyticsDatabase.j(com.adobe.marketing.mobile.analytics.internal.b.EnumC0018b.REFERRER);
        this.analyticsTimer.j(timeout, new b());
    }

    private final void N() {
        t.a("Analytics", "AnalyticsExtension", "waitForLifecycleData - Lifecycle timer scheduled with timeout 1000", new Object[0]);
        this.analyticsDatabase.j(com.adobe.marketing.mobile.analytics.internal.b.EnumC0018b.LIFECYCLE);
        this.analyticsTimer.h(1000L, new c());
    }

    private final void l(String previousOSVersion, String previousAppIdVersion, String eventUniqueIdentifier) {
        HashMap map = new HashMap();
        map.put("a.CrashEvent", "CrashEvent");
        if (previousOSVersion != null && previousOSVersion.length() > 0) {
            map.put("a.OSVersion", previousOSVersion);
        }
        if (previousAppIdVersion != null && previousAppIdVersion.length() > 0) {
            map.put("a.AppID", previousAppIdVersion);
        }
        HashMap map2 = new HashMap();
        map2.put("action", "Crash");
        map2.put("contextdata", map);
        map2.put("trackinternal", Boolean.TRUE);
        I(map2, this.analyticsProperties.c() + 1, true, eventUniqueIdentifier);
    }

    private final void m(String previousSessionLength, Long previousSessionPauseTimestamp, String previousOSVersion, String previousAppIdVersion, String eventUniqueIdentifier) {
        HashMap map = new HashMap();
        if (previousSessionLength != null) {
            map.put("a.PrevSessionLength", previousSessionLength);
        }
        if (previousOSVersion != null && previousOSVersion.length() > 0) {
            map.put("a.OSVersion", previousOSVersion);
        }
        if (previousAppIdVersion != null && previousAppIdVersion.length() > 0) {
            map.put("a.AppID", previousAppIdVersion);
        }
        HashMap map2 = new HashMap();
        map2.put("action", "SessionInfo");
        map2.put("contextdata", map);
        map2.put("trackinternal", Boolean.TRUE);
        I(map2, RangesKt.coerceAtLeast(this.analyticsProperties.c(), previousSessionPauseTimestamp != null ? previousSessionPauseTimestamp.longValue() : 0L) + 1, true, eventUniqueIdentifier);
    }

    private final void n() {
        a().c(s(), null);
        t.e("Analytics", "AnalyticsExtension", "Analytics boot-up complete, published initial shared state.", new Object[0]);
    }

    private final Map<String, String> o(Map<String, ? extends Object> eventData) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<String, ? extends Object> entry : eventData.entrySet()) {
            if (entry.getValue() instanceof String) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(MapsKt.mapCapacity(linkedHashMap.size()));
        for (Map.Entry entry2 : linkedHashMap.entrySet()) {
            Object key = entry2.getKey();
            Object value = entry2.getValue();
            Intrinsics.checkNotNull(value, "null cannot be cast to non-null type kotlin.String");
            linkedHashMap2.put(key, (String) value);
        }
        return linkedHashMap2;
    }

    private final void p() {
        ae.i.a("ADBMobileDataCache.sqlite");
    }

    private final void q(Map<String, ? extends Object> data, Event event) {
        a().e(new Event.Builder("TrackingIdentifierValue", "com.adobe.eventType.analytics", "com.adobe.eventSource.responseIdentity").d(data).c(event).a());
        t.e("Analytics", "AnalyticsExtension", "Dispatching Analytics paired response identity event with eventdata: %s.", data);
        a().e(new Event.Builder("TrackingIdentifierValue", "com.adobe.eventType.analytics", "com.adobe.eventSource.responseIdentity").d(data).a());
        t.e("Analytics", "AnalyticsExtension", "Dispatching Analytics unpaired response identity event with eventdata: %s.", data);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void r(AnalyticsExtension analyticsExtension, Event event) {
        Intrinsics.checkNotNullParameter(analyticsExtension, "this$0");
        Intrinsics.checkNotNullParameter(event, "it");
        analyticsExtension.z(event);
    }

    private final Map<String, Object> s() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        String strB = this.analyticsProperties.b();
        if (strB != null) {
            linkedHashMap.put("aid", strB);
        }
        String strD = this.analyticsProperties.d();
        if (strD != null) {
            linkedHashMap.put("vid", strD);
        }
        return linkedHashMap;
    }

    private final void t(Event event) {
        if (Intrinsics.areEqual(event.w(), "com.adobe.eventType.acquisition") && Intrinsics.areEqual(event.t(), "com.adobe.eventSource.responseContent")) {
            L(event, CollectionsKt.plus(i, j));
            J(event);
        }
    }

    private final void u(Event event) {
        Map<String, Object> mapO = event.o();
        if (mapO == null || !(!mapO.isEmpty())) {
            t.f("Analytics", "AnalyticsExtension", "handleAnalyticsRequestContentEvent - Returning early, event data is null or empty.", new Object[0]);
            return;
        }
        if (mapO.containsKey("clearhitsqueue")) {
            this.analyticsDatabase.i();
            return;
        }
        Intrinsics.checkNotNullExpressionValue(mapO, "eventData");
        if (F(mapO)) {
            L(event, CollectionsKt.plus(i, j));
            long jV = event.v();
            String strX = event.x();
            Intrinsics.checkNotNullExpressionValue(strX, "event.uniqueIdentifier");
            I(mapO, jV, false, strX);
            return;
        }
        if (!mapO.containsKey("getqueuesize")) {
            if (mapO.containsKey("forcekick")) {
                this.analyticsDatabase.e(true);
            }
        } else {
            Map<String, Object> mapMapOf = MapsKt.mapOf(TuplesKt.to("queuesize", Integer.valueOf(this.analyticsDatabase.c())));
            t.a("Analytics", "AnalyticsExtension", "Dispatching Analytics hit queue size response event with eventdata " + mapMapOf, new Object[0]);
            a().e(new Event.Builder("QueueSizeValue", "com.adobe.eventType.analytics", "com.adobe.eventSource.responseContent").c(event).d(mapMapOf).a());
        }
    }

    private final void v(Event event) {
        Map<String, Object> mapO = event.o();
        if (mapO == null || !mapO.containsKey("vid")) {
            q(s(), event);
            return;
        }
        if (this.analyticsState.getPrivacyStatus() == MobilePrivacyStatus.OPT_OUT) {
            t.a("Analytics", "AnalyticsExtension", "handleAnalyticsRequestIdentityEvent - Privacy is opted out, ignoring the update visitor identifier request.", new Object[0]);
            return;
        }
        try {
            this.analyticsProperties.h(ae.b.e(event.o(), "vid"));
            Map<String, Object> mapS = s();
            a().c(mapS, event);
            q(mapS, event);
        } catch (ae.c unused) {
            t.a("Analytics", "AnalyticsExtension", "handleAnalyticsRequestIdentityEvent - Failed to parse the visitor identifier to string, ignoring the update visitor identifier request.", new Object[0]);
        }
    }

    private final void w(Event event) {
        L(event, CollectionsKt.plus(i, j));
        if (this.analyticsState.getPrivacyStatus() == MobilePrivacyStatus.OPT_OUT) {
            B(event);
        } else if (this.analyticsState.getPrivacyStatus() == MobilePrivacyStatus.OPT_IN) {
            this.analyticsDatabase.e(false);
        }
    }

    private final void y(Event event) {
        if (!Intrinsics.areEqual(event.w(), "com.adobe.eventType.generic.track") || !Intrinsics.areEqual(event.t(), "com.adobe.eventSource.requestContent")) {
            t.a("Analytics", "AnalyticsExtension", "handleAnalyticsTrackEvent - Ignoring track event (event is of unexpected type or source).", new Object[0]);
            return;
        }
        L(event, CollectionsKt.plus(i, j));
        Map<String, Object> mapO = event.o();
        if (mapO == null) {
            t.a("Analytics", "AnalyticsExtension", "handleGenericTrackEvent - event data is null or empty.", new Object[0]);
        } else {
            E(event, mapO);
        }
    }

    public final void C(@NotNull Event event) {
        Intrinsics.checkNotNullParameter(event, TextModalViewModel.CODE_POINT_EVENT);
        if (!Intrinsics.areEqual(event.w(), "com.adobe.eventType.generic.identity") || !Intrinsics.areEqual(event.t(), "com.adobe.eventSource.requestReset")) {
            t.a("Analytics", "AnalyticsExtension", "handleResetIdentitiesEvent - Ignoring reset event (event is of unexpected type or source).", new Object[0]);
            return;
        }
        t.a("Analytics", "AnalyticsExtension", "handleResetIdentitiesEvent - Resetting all identifiers.", new Object[0]);
        this.analyticsDatabase.i();
        this.analyticsProperties.e();
        this.analyticsState.z();
        this.analyticsState.A(event.v());
        a().c(s(), event);
    }

    public final void D(@NotNull Event event) {
        Intrinsics.checkNotNullParameter(event, TextModalViewModel.CODE_POINT_EVENT);
        Map<String, Object> mapO = event.o();
        if (mapO == null) {
            t.e("Analytics", "AnalyticsExtension", "handleRuleEngineResponse - Event with id %s contained no data, ignoring.", event.x());
            return;
        }
        Map mapV = ae.b.v(Object.class, mapO, "triggeredconsequence", null);
        if (mapV == null || mapV.isEmpty()) {
            t.e("Analytics", "AnalyticsExtension", "handleRuleEngineResponse - Missing consequence data, ignoring event %s.", event.x());
            return;
        }
        String strQ = ae.b.q(mapV, "type", null);
        if (m.a(strQ)) {
            t.e("Analytics", "AnalyticsExtension", "handleRuleEngineResponse - No consequence type received, ignoring event %s.", event.x());
            return;
        }
        if (!Intrinsics.areEqual("an", strQ)) {
            t.e("Analytics", "AnalyticsExtension", "handleRuleEngineResponse - Consequence type is not Analytics, ignoring event %s.", event.x());
            return;
        }
        if (m.a(ae.b.q(mapV, "id", null))) {
            t.e("Analytics", "AnalyticsExtension", "handleRuleEngineResponse - Consequence id is missing, ignoring event  %s.", event.x());
            return;
        }
        t.e("Analytics", "AnalyticsExtension", "handleRuleEngineResponse - Submitting Rules Engine Track response content event (%s) for processing.", event.x());
        L(event, CollectionsKt.plus(i, j));
        Map<String, ? extends Object> mapV2 = ae.b.v(Object.class, mapV, "detail", MapsKt.emptyMap());
        Intrinsics.checkNotNullExpressionValue(mapV2, "consequenceDetail");
        E(event, mapV2);
    }

    @Override // com.adobe.marketing.mobile.Extension
    @NotNull
    protected String b() {
        return "Analytics";
    }

    @Override // com.adobe.marketing.mobile.Extension
    @NotNull
    protected String e() {
        return "com.adobe.module.analytics";
    }

    @Override // com.adobe.marketing.mobile.Extension
    @NotNull
    protected String f() {
        return "3.0.2";
    }

    @Override // com.adobe.marketing.mobile.Extension
    protected void g() {
        a().j("com.adobe.eventType.rulesEngine", "com.adobe.eventSource.responseContent", this.eventHandler);
        a().j("com.adobe.eventType.analytics", "com.adobe.eventSource.requestContent", this.eventHandler);
        a().j("com.adobe.eventType.analytics", "com.adobe.eventSource.requestIdentity", this.eventHandler);
        a().j("com.adobe.eventType.configuration", "com.adobe.eventSource.responseContent", this.eventHandler);
        a().j("com.adobe.eventType.generic.lifecycle", "com.adobe.eventSource.requestContent", this.eventHandler);
        a().j("com.adobe.eventType.lifecycle", "com.adobe.eventSource.responseContent", this.eventHandler);
        a().j("com.adobe.eventType.acquisition", "com.adobe.eventSource.responseContent", this.eventHandler);
        a().j("com.adobe.eventType.generic.track", "com.adobe.eventSource.requestContent", this.eventHandler);
        a().j("com.adobe.eventType.generic.identity", "com.adobe.eventSource.requestReset", this.eventHandler);
        p();
        n();
    }

    @Override // com.adobe.marketing.mobile.Extension
    public boolean i(@NotNull Event event) {
        Intrinsics.checkNotNullParameter(event, TextModalViewModel.CODE_POINT_EVENT);
        ExtensionApi extensionApiA = a();
        SharedStateResolution sharedStateResolution = SharedStateResolution.ANY;
        SharedStateResult sharedStateResultG = extensionApiA.g("com.adobe.module.configuration", event, false, sharedStateResolution);
        SharedStateResult sharedStateResultG2 = a().g("com.adobe.module.identity", event, false, sharedStateResolution);
        SharedStateStatus sharedStateStatusA = sharedStateResultG != null ? sharedStateResultG.a() : null;
        SharedStateStatus sharedStateStatus = SharedStateStatus.SET;
        if (sharedStateStatusA == sharedStateStatus) {
            if ((sharedStateResultG2 != null ? sharedStateResultG2.a() : null) == sharedStateStatus) {
                return true;
            }
        }
        return false;
    }

    public final void x(@NotNull Event event) {
        Intrinsics.checkNotNullParameter(event, TextModalViewModel.CODE_POINT_EVENT);
        if (Intrinsics.areEqual(event.w(), "com.adobe.eventType.generic.lifecycle") && Intrinsics.areEqual(event.t(), "com.adobe.eventSource.requestContent")) {
            Map<String, Object> mapO = event.o();
            Object obj = mapO != null ? mapO.get("action") : null;
            if (!Intrinsics.areEqual(obj, "start")) {
                if (Intrinsics.areEqual(obj, "pause")) {
                    this.analyticsTimer.c();
                    this.analyticsTimer.d();
                    return;
                }
                return;
            }
            if (this.analyticsTimer.getIsTimerRunning()) {
                t.a("Analytics", "AnalyticsExtension", "handleGenericLifecycleEvents - Exiting, Lifecycle timer is already running and this is a duplicate request", new Object[0]);
                return;
            }
            this.analyticsDatabase.b(com.adobe.marketing.mobile.analytics.internal.b.EnumC0018b.REFERRER);
            this.analyticsDatabase.b(com.adobe.marketing.mobile.analytics.internal.b.EnumC0018b.LIFECYCLE);
            N();
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final void z(@NotNull Event event) {
        Intrinsics.checkNotNullParameter(event, TextModalViewModel.CODE_POINT_EVENT);
        String strW = event.w();
        if (strW != null) {
            switch (strW.hashCode()) {
                case -1916134322:
                    if (strW.equals("com.adobe.eventType.generic.track")) {
                        y(event);
                        break;
                    }
                    break;
                case -1784231328:
                    if (strW.equals("com.adobe.eventType.analytics")) {
                        String strT = event.t();
                        if (Intrinsics.areEqual(strT, "com.adobe.eventSource.requestIdentity")) {
                            v(event);
                        } else if (Intrinsics.areEqual(strT, "com.adobe.eventSource.requestContent")) {
                            u(event);
                        }
                        break;
                    }
                    break;
                case -553401637:
                    if (strW.equals("com.adobe.eventType.generic.identity")) {
                        C(event);
                        break;
                    }
                    break;
                case -485068825:
                    if (strW.equals("com.adobe.eventType.acquisition")) {
                        t(event);
                        break;
                    }
                    break;
                case -393537980:
                    if (strW.equals("com.adobe.eventType.lifecycle")) {
                        A(event);
                        break;
                    }
                    break;
                case -364259091:
                    if (strW.equals("com.adobe.eventType.generic.lifecycle")) {
                        x(event);
                        break;
                    }
                    break;
                case 972859088:
                    if (strW.equals("com.adobe.eventType.configuration")) {
                        w(event);
                        break;
                    }
                    break;
                case 1388788339:
                    if (strW.equals("com.adobe.eventType.rulesEngine")) {
                        D(event);
                        break;
                    }
                    break;
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AnalyticsExtension(@NotNull ExtensionApi extensionApi, @Nullable com.adobe.marketing.mobile.analytics.internal.b bVar) {
        super(extensionApi);
        Intrinsics.checkNotNullParameter(extensionApi, "extensionApi");
        g gVar = new g();
        this.analyticsState = gVar;
        v vVarA = k0.f().d().a("AnalyticsDataStorage");
        Intrinsics.checkNotNullExpressionValue(vVarA, "getInstance().dataStoreS…Constants.DATASTORE_NAME)");
        this.dataStore = vVarA;
        this.eventHandler = new ExtensionEventListener() { // from class: gc.a
            @Override // com.adobe.marketing.mobile.ExtensionEventListener
            public final void a(Event event) {
                AnalyticsExtension.r(this.a, event);
            }
        };
        this.analyticsTimer = new gc.e();
        this.analyticsProperties = new e(vVarA);
        this.analyticsDatabase = bVar == null ? new com.adobe.marketing.mobile.analytics.internal.b(new d(gVar, extensionApi), gVar) : bVar;
    }
}
