package bd;

import apptentive.com.android.feedback.textmodal.TextModalViewModel;
import com.adobe.marketing.mobile.AdobeCallbackWithError;
import com.adobe.marketing.mobile.AdobeError;
import com.adobe.marketing.mobile.Event;
import com.adobe.marketing.mobile.EventHistoryRequest;
import com.adobe.marketing.mobile.EventHistoryResult;
import com.adobe.marketing.mobile.ExtensionApi;
import com.adobe.marketing.mobile.LoggingMode;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import kd.v;
import kd.x;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import ld.t;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010%\n\u0002\u0010\b\n\u0002\b\u0004\b\u0000\u0018\u0000 +2\u00020\u0001:\u0001-B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\n\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\n\u0010\u000bJ#\u0010\r\u001a\u0004\u0018\u00010\u00012\b\u0010\f\u001a\u0004\u0018\u00010\u00012\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\r\u0010\u000eJ;\u0010\u0012\u001a\u0010\u0012\u0004\u0012\u00020\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u000f2\u0014\u0010\u0011\u001a\u0010\u0012\u0004\u0012\u00020\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u000f2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J/\u0010\u0015\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00142\u000e\u0010\f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00142\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u001f\u0010\u0017\u001a\u00020\u00102\u0006\u0010\f\u001a\u00020\u00102\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0017\u0010\u0018J?\u0010\u001a\u001a\u0012\u0012\u0004\u0012\u00020\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u000f2\u0006\u0010\u0007\u001a\u00020\u00062\u0016\u0010\u0019\u001a\u0012\u0012\u0004\u0012\u00020\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u000fH\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ?\u0010\u001c\u001a\u0012\u0012\u0004\u0012\u00020\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u000f2\u0006\u0010\u0007\u001a\u00020\u00062\u0016\u0010\u0019\u001a\u0012\u0012\u0004\u0012\u00020\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u000fH\u0002¢\u0006\u0004\b\u001c\u0010\u001bJ!\u0010\u001f\u001a\u0004\u0018\u00010\u001d2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u001e\u001a\u00020\u001dH\u0002¢\u0006\u0004\b\u001f\u0010 J\u001f\u0010!\u001a\u00020\u001d2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u001e\u001a\u00020\u001dH\u0002¢\u0006\u0004\b!\u0010 J\u001f\u0010#\u001a\u00020\"2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u001e\u001a\u00020\u001dH\u0002¢\u0006\u0004\b#\u0010$J\u001f\u0010%\u001a\u00020\"2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u001e\u001a\u00020\u001dH\u0002¢\u0006\u0004\b%\u0010$J#\u0010)\u001a\u00020\u001d2\u0006\u0010&\u001a\u00020\u001d2\f\u0010(\u001a\b\u0012\u0004\u0012\u00020'0\u0014¢\u0006\u0004\b)\u0010*J)\u0010+\u001a\b\u0012\u0004\u0012\u00020\u00060\u00142\u0006\u0010&\u001a\u00020\u001d2\f\u0010(\u001a\b\u0012\u0004\u0012\u00020'0\u0014¢\u0006\u0004\b+\u0010,R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010.R\u0014\u00101\u001a\u00020\u00108\u0002X\u0082D¢\u0006\u0006\n\u0004\b/\u00100R\"\u00106\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u000203028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b4\u00105¨\u00067"}, d2 = {"Lbd/i;", "", "Lcom/adobe/marketing/mobile/ExtensionApi;", "extensionApi", "<init>", "(Lcom/adobe/marketing/mobile/ExtensionApi;)V", "Lbd/m;", "consequence", "Lkd/x;", "tokenFinder", "l", "(Lbd/m;Lkd/x;)Lbd/m;", "value", "m", "(Ljava/lang/Object;Lkd/x;)Ljava/lang/Object;", "", "", "detail", "p", "(Ljava/util/Map;Lkd/x;)Ljava/util/Map;", "", "o", "(Ljava/util/List;Lkd/x;)Ljava/util/List;", "n", "(Ljava/lang/String;Lkd/x;)Ljava/lang/String;", "eventData", "g", "(Lbd/m;Ljava/util/Map;)Ljava/util/Map;", "j", "Lcom/adobe/marketing/mobile/Event;", "parentEvent", "h", "(Lbd/m;Lcom/adobe/marketing/mobile/Event;)Lcom/adobe/marketing/mobile/Event;", "e", "", "k", "(Lbd/m;Lcom/adobe/marketing/mobile/Event;)V", "i", TextModalViewModel.CODE_POINT_EVENT, "Lbd/b;", "matchedRules", "f", "(Lcom/adobe/marketing/mobile/Event;Ljava/util/List;)Lcom/adobe/marketing/mobile/Event;", "d", "(Lcom/adobe/marketing/mobile/Event;Ljava/util/List;)Ljava/util/List;", "a", "Lcom/adobe/marketing/mobile/ExtensionApi;", "b", "Ljava/lang/String;", "logTag", "", "", "c", "Ljava/util/Map;", "dispatchChainedEventsCount", "core_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
@SourceDebugExtension({"SMAP\nLaunchRulesConsequence.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LaunchRulesConsequence.kt\ncom/adobe/marketing/mobile/launch/rulesengine/LaunchRulesConsequence\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n*L\n1#1,590:1\n1855#2:591\n1855#2,2:592\n1856#2:594\n1549#2:595\n1620#2,3:596\n483#3,7:599\n*S KotlinDebug\n*F\n+ 1 LaunchRulesConsequence.kt\ncom/adobe/marketing/mobile/launch/rulesengine/LaunchRulesConsequence\n*L\n165#1:591\n166#1:592,2\n165#1:594\n209#1:595\n209#1:596,3\n345#1:599,7\n*E\n"})
public final class i {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final ExtensionApi extensionApi;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    private final String logTag;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    private Map<String, Integer> dispatchChainedEventsCount;

    @Metadata(d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001J\u001d\u0010\u0006\u001a\u00020\u00052\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\n\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"bd/i$b", "Lcom/adobe/marketing/mobile/AdobeCallbackWithError;", "", "Lcom/adobe/marketing/mobile/EventHistoryResult;", "results", "", "c", "([Lcom/adobe/marketing/mobile/EventHistoryResult;)V", "Lcom/adobe/marketing/mobile/AdobeError;", "error", "a", "(Lcom/adobe/marketing/mobile/AdobeError;)V", "core_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class b implements AdobeCallbackWithError<EventHistoryResult[]> {
        final /* synthetic */ Ref.IntRef a;
        final /* synthetic */ CountDownLatch b;

        b(Ref.IntRef intRef, CountDownLatch countDownLatch) {
            this.a = intRef;
            this.b = countDownLatch;
        }

        @Override // com.adobe.marketing.mobile.AdobeCallbackWithError
        public void a(@NotNull AdobeError error) {
            Intrinsics.checkNotNullParameter(error, "error");
            this.a.element = -1;
            this.b.countDown();
        }

        @Override // com.adobe.marketing.mobile.AdobeCallback
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public void b(@NotNull EventHistoryResult[] results) {
            Intrinsics.checkNotNullParameter(results, "results");
            this.a.element = !(results.length == 0) ? results[0].count : -1;
            this.b.countDown();
        }
    }

    @Metadata(d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"bd/i$c", "Lcom/adobe/marketing/mobile/AdobeCallbackWithError;", "", "result", "", "c", "(Z)V", "Lcom/adobe/marketing/mobile/AdobeError;", "error", "a", "(Lcom/adobe/marketing/mobile/AdobeError;)V", "core_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class c implements AdobeCallbackWithError<Boolean> {
        final /* synthetic */ RuleConsequence b;
        final /* synthetic */ Event c;
        final /* synthetic */ String d;

        c(RuleConsequence ruleConsequence, Event event, String str) {
            this.b = ruleConsequence;
            this.c = event;
            this.d = str;
        }

        @Override // com.adobe.marketing.mobile.AdobeCallbackWithError
        public void a(@NotNull AdobeError error) {
            Intrinsics.checkNotNullParameter(error, "error");
            t.f("LaunchRulesEngine", i.this.logTag, "Event History operation for id " + this.b.getId() + " - Failed to record event in history for '" + this.d + "', caused by the error: " + error.a(), new Object[0]);
        }

        @Override // com.adobe.marketing.mobile.AdobeCallback
        public /* bridge */ /* synthetic */ void b(Object obj) {
            c(((Boolean) obj).booleanValue());
        }

        public void c(boolean result) {
            if (result) {
                i.this.extensionApi.e(i.this.e(this.b, this.c));
                return;
            }
            t.f("LaunchRulesEngine", i.this.logTag, "Event History operation for id " + this.b.getId() + " - Failed to record event in history for '" + this.d + '\'', new Object[0]);
        }
    }

    public i(@NotNull ExtensionApi extensionApi) {
        Intrinsics.checkNotNullParameter(extensionApi, "extensionApi");
        this.extensionApi = extensionApi;
        this.logTag = "LaunchRulesConsequence";
        this.dispatchChainedEventsCount = new LinkedHashMap();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Event e(RuleConsequence consequence, Event parentEvent) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("detail", consequence.a());
        linkedHashMap.put("id", consequence.getId());
        linkedHashMap.put("type", consequence.getType());
        Event eventA = new Event.Builder("Rules Consequence Event", "com.adobe.eventType.rulesEngine", "com.adobe.eventSource.responseContent").d(MapsKt.mapOf(TuplesKt.to("triggeredconsequence", linkedHashMap))).b(parentEvent).a();
        Intrinsics.checkNotNullExpressionValue(eventA, "Builder(\n            CON…ent)\n            .build()");
        return eventA;
    }

    private final Map<String, Object> g(RuleConsequence consequence, Map<String, ? extends Object> eventData) {
        Map<String, Object> mapA = ae.e.a(j.j(consequence));
        if (mapA == null) {
            t.b("LaunchRulesEngine", this.logTag, "Unable to process an AttachDataConsequence Event, 'eventData' is missing from 'details'", new Object[0]);
            return null;
        }
        if (eventData == null) {
            t.b("LaunchRulesEngine", this.logTag, "Unable to process an AttachDataConsequence Event, 'eventData' is missing from original event", new Object[0]);
            return null;
        }
        if (t.c() == LoggingMode.VERBOSE) {
            t.e("LaunchRulesEngine", this.logTag, "Attaching event data with " + com.adobe.marketing.mobile.internal.util.j.g(mapA), new Object[0]);
        }
        return com.adobe.marketing.mobile.internal.util.e.e(mapA, eventData, false);
    }

    private final Event h(RuleConsequence consequence, Event parentEvent) {
        Map<String, Object> mapO;
        String strM = j.m(consequence);
        LinkedHashMap linkedHashMap = null;
        if (strM == null) {
            t.b("LaunchRulesEngine", this.logTag, "Unable to process a DispatchConsequence Event, 'type' is missing from 'details'", new Object[0]);
            return null;
        }
        String strL = j.l(consequence);
        if (strL == null) {
            t.b("LaunchRulesEngine", this.logTag, "Unable to process a DispatchConsequence Event, 'source' is missing from 'details'", new Object[0]);
            return null;
        }
        String strK = j.k(consequence);
        if (strK == null) {
            t.b("LaunchRulesEngine", this.logTag, "Unable to process a DispatchConsequence Event, 'eventdataaction' is missing from 'details'", new Object[0]);
            return null;
        }
        if (Intrinsics.areEqual(strK, "copy")) {
            mapO = parentEvent.o();
        } else {
            if (!Intrinsics.areEqual(strK, "new")) {
                t.b("LaunchRulesEngine", this.logTag, "Unable to process a DispatchConsequence Event, unsupported 'eventdataaction', expected values copy/new", new Object[0]);
                return null;
            }
            Map<String, Object> mapA = ae.e.a(j.j(consequence));
            if (mapA != null) {
                linkedHashMap = new LinkedHashMap();
                for (Map.Entry<String, Object> entry : mapA.entrySet()) {
                    if (entry.getValue() != null) {
                        linkedHashMap.put(entry.getKey(), entry.getValue());
                    }
                }
            }
            mapO = linkedHashMap;
        }
        return new Event.Builder("Dispatch Consequence Result", strM, strL).d(mapO).b(parentEvent).a();
    }

    private final void i(RuleConsequence consequence, Event parentEvent) {
        Map mapH = j.h(consequence);
        if (mapH == null || mapH.isEmpty()) {
            t.f("LaunchRulesEngine", this.logTag, "Unable to process eventHistoryOperation operation for consequence " + consequence.getId() + ", 'data' is missing from 'details'", new Object[0]);
            return;
        }
        String strQ = ae.b.q(mapH, "operation", "");
        if (strQ == null || StringsKt.isBlank(strQ)) {
            t.f("LaunchRulesEngine", this.logTag, "Unable to process eventHistoryOperation operation for consequence " + consequence.getId() + ", 'operation' is missing from 'details.data'", new Object[0]);
            return;
        }
        Map<String, Object> mapV = ae.b.v(Object.class, mapH, "content", null);
        if (mapV == null || mapV.isEmpty()) {
            t.f("LaunchRulesEngine", this.logTag, "Unable to process eventHistoryOperation operation for consequence " + consequence.getId() + ", 'content' is either missing or improperly formatted in 'details.data'", new Object[0]);
            return;
        }
        Event eventA = new Event.Builder("Dispatch Consequence Result", "com.adobe.eventType.rulesEngine", "com.adobe.eventSource.responseContent").d(mapV).b(parentEvent).a();
        if (!Intrinsics.areEqual(strQ, "insert") && !Intrinsics.areEqual(strQ, "insertIfNotExists")) {
            t.f("LaunchRulesEngine", this.logTag, "Event History operation for id " + consequence.getId() + " - Unsupported history operation '" + strQ + '\'', new Object[0]);
            return;
        }
        Map<String, Object> mapO = eventA.o();
        Intrinsics.checkNotNullExpressionValue(mapO, "eventToRecord.eventData");
        if (com.adobe.marketing.mobile.internal.util.j.d(mapO, null, 1, null) == 0) {
            t.f("LaunchRulesEngine", this.logTag, "Event History operation for id " + consequence.getId() + " - event hash is 0", new Object[0]);
            return;
        }
        if (Intrinsics.areEqual(strQ, "insertIfNotExists")) {
            Ref.IntRef intRef = new Ref.IntRef();
            try {
                CountDownLatch countDownLatch = new CountDownLatch(1);
                ExtensionApi extensionApi = this.extensionApi;
                Intrinsics.checkNotNullExpressionValue(eventA, "eventToRecord");
                extensionApi.f(new EventHistoryRequest[]{com.adobe.marketing.mobile.internal.util.f.b(eventA, 0L, 0L, 3, null)}, false, new b(intRef, countDownLatch));
                countDownLatch.await(1000L, TimeUnit.MILLISECONDS);
                int i = intRef.element;
                if (i == -1) {
                    t.e("LaunchRulesEngine", this.logTag, "Event History operation for id " + consequence.getId() + " - Unable to retrieve historical events due to database error, skipping 'insertIfNotExists' operation", new Object[0]);
                    return;
                }
                if (i >= 1) {
                    t.e("LaunchRulesEngine", this.logTag, "Event History operation for id " + consequence.getId() + " - Event already exists in history, skipping 'insertIfNotExists' operation", new Object[0]);
                    return;
                }
            } catch (Exception e) {
                t.f("LaunchRulesEngine", this.logTag, "Event History operation for id " + consequence.getId() + " - Unable to retrieve historical events, caused by the exception: " + e.getLocalizedMessage(), new Object[0]);
                return;
            }
        }
        t.e("LaunchRulesEngine", this.logTag, "Event History operation for id " + consequence.getId() + " - Recording event in history with operation '" + strQ + '\'', new Object[0]);
        this.extensionApi.i(eventA, new c(consequence, parentEvent, strQ));
    }

    private final Map<String, Object> j(RuleConsequence consequence, Map<String, ? extends Object> eventData) {
        Map<String, Object> mapA = ae.e.a(j.j(consequence));
        if (mapA == null) {
            t.b("LaunchRulesEngine", this.logTag, "Unable to process a ModifyDataConsequence Event, 'eventData' is missing from 'details'", new Object[0]);
            return null;
        }
        if (eventData == null) {
            t.b("LaunchRulesEngine", this.logTag, "Unable to process a ModifyDataConsequence Event, 'eventData' is missing from original event", new Object[0]);
            return null;
        }
        if (t.c() == LoggingMode.VERBOSE) {
            t.e("LaunchRulesEngine", this.logTag, "Modifying event data with " + com.adobe.marketing.mobile.internal.util.j.g(mapA), new Object[0]);
        }
        return com.adobe.marketing.mobile.internal.util.e.e(mapA, eventData, true);
    }

    private final void k(RuleConsequence consequence, Event parentEvent) {
        if (j.i(consequence) == null || j.n(consequence) == null || j.h(consequence) == null) {
            t.f("LaunchRulesEngine", this.logTag, "Unable to process Schema Consequence for consequence " + consequence.getId() + ", 'id', 'schema' or 'data' is missing from 'details'", new Object[0]);
            return;
        }
        if (Intrinsics.areEqual(j.n(consequence), "https://ns.adobe.com/personalization/eventHistoryOperation")) {
            i(consequence, parentEvent);
            return;
        }
        Event eventE = e(consequence, parentEvent);
        t.e("LaunchRulesEngine", this.logTag, "evaluateRulesConsequence - Dispatching consequence event " + eventE.x(), new Object[0]);
        this.extensionApi.e(eventE);
    }

    private final RuleConsequence l(RuleConsequence consequence, x tokenFinder) {
        return new RuleConsequence(consequence.getId(), consequence.getType(), p(consequence.a(), tokenFinder));
    }

    private final Object m(Object value, x tokenFinder) {
        if (value instanceof String) {
            return n((String) value, tokenFinder);
        }
        if (!(value instanceof Map)) {
            return value instanceof List ? o((List) value, tokenFinder) : value;
        }
        Map<String, ? extends Object> mapA = ae.e.a((Map) value);
        Intrinsics.checkNotNullExpressionValue(mapA, "castFromGenericType(value)");
        return p(mapA, tokenFinder);
    }

    private final String n(String value, x tokenFinder) {
        String strA = new v(value, new kd.d("{%", "%}")).a(tokenFinder, h.a.m());
        Intrinsics.checkNotNullExpressionValue(strA, "template.render(tokenFin…mer.createTransforming())");
        return strA;
    }

    private final List<Object> o(List<? extends Object> value, x tokenFinder) {
        List<? extends Object> list = value;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(m(it.next(), tokenFinder));
        }
        return arrayList;
    }

    private final Map<String, Object> p(Map<String, ? extends Object> detail, x tokenFinder) {
        Map<String, Object> mutableMap = MapsKt.toMutableMap(detail);
        for (Map.Entry<String, ? extends Object> entry : detail.entrySet()) {
            mutableMap.put(entry.getKey(), m(entry.getValue(), tokenFinder));
        }
        return mutableMap;
    }

    @NotNull
    public final List<RuleConsequence> d(@NotNull Event event, @NotNull List<LaunchRule> matchedRules) {
        Intrinsics.checkNotNullParameter(event, TextModalViewModel.CODE_POINT_EVENT);
        Intrinsics.checkNotNullParameter(matchedRules, "matchedRules");
        ArrayList arrayList = new ArrayList();
        l lVar = new l(event, this.extensionApi);
        Iterator<T> it = matchedRules.iterator();
        while (it.hasNext()) {
            Iterator<T> it2 = ((LaunchRule) it.next()).b().iterator();
            while (it2.hasNext()) {
                arrayList.add(l((RuleConsequence) it2.next(), lVar));
            }
        }
        return arrayList;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @NotNull
    public final Event f(@NotNull Event event, @NotNull List<LaunchRule> matchedRules) {
        Intrinsics.checkNotNullParameter(event, TextModalViewModel.CODE_POINT_EVENT);
        Intrinsics.checkNotNullParameter(matchedRules, "matchedRules");
        Integer numRemove = this.dispatchChainedEventsCount.remove(event.x());
        int iIntValue = numRemove != null ? numRemove.intValue() : 0;
        l lVar = new l(event, this.extensionApi);
        Iterator<LaunchRule> it = matchedRules.iterator();
        Event eventN = event;
        while (it.hasNext()) {
            Iterator<RuleConsequence> it2 = it.next().b().iterator();
            while (it2.hasNext()) {
                RuleConsequence ruleConsequenceL = l(it2.next(), lVar);
                String type = ruleConsequenceL.getType();
                switch (type.hashCode()) {
                    case -907987551:
                        if (!type.equals("schema")) {
                            Event eventE = e(ruleConsequenceL, eventN);
                            t.e("LaunchRulesEngine", this.logTag, "evaluateRulesConsequence - Dispatching consequence event " + eventE.x(), new Object[0]);
                            this.extensionApi.e(eventE);
                        } else {
                            k(ruleConsequenceL, eventN);
                        }
                        break;
                    case 96417:
                        if (!type.equals("add")) {
                            Event eventE2 = e(ruleConsequenceL, eventN);
                            t.e("LaunchRulesEngine", this.logTag, "evaluateRulesConsequence - Dispatching consequence event " + eventE2.x(), new Object[0]);
                            this.extensionApi.e(eventE2);
                        } else {
                            Map<String, Object> mapG = g(ruleConsequenceL, eventN.o());
                            if (mapG != null) {
                                eventN = eventN.n(mapG);
                                Intrinsics.checkNotNullExpressionValue(eventN, "processedEvent.cloneWith…ntData(attachedEventData)");
                            }
                        }
                        break;
                    case 108290:
                        if (!type.equals("mod")) {
                            Event eventE3 = e(ruleConsequenceL, eventN);
                            t.e("LaunchRulesEngine", this.logTag, "evaluateRulesConsequence - Dispatching consequence event " + eventE3.x(), new Object[0]);
                            this.extensionApi.e(eventE3);
                        } else {
                            Map<String, Object> mapJ = j(ruleConsequenceL, eventN.o());
                            if (mapJ != null) {
                                eventN = eventN.n(mapJ);
                                Intrinsics.checkNotNullExpressionValue(eventN, "processedEvent.cloneWith…ntData(modifiedEventData)");
                            }
                        }
                        break;
                    case 284771450:
                        if (!type.equals("dispatch")) {
                            Event eventE4 = e(ruleConsequenceL, eventN);
                            t.e("LaunchRulesEngine", this.logTag, "evaluateRulesConsequence - Dispatching consequence event " + eventE4.x(), new Object[0]);
                            this.extensionApi.e(eventE4);
                        } else if (iIntValue < 1) {
                            Event eventH = h(ruleConsequenceL, eventN);
                            if (eventH != null) {
                                t.e("LaunchRulesEngine", this.logTag, "processDispatchConsequence - Dispatching event - " + eventH.x(), new Object[0]);
                                this.extensionApi.e(eventH);
                                Map<String, Integer> map = this.dispatchChainedEventsCount;
                                String strX = eventH.x();
                                Intrinsics.checkNotNullExpressionValue(strX, "dispatchEvent.uniqueIdentifier");
                                map.put(strX, Integer.valueOf(iIntValue + 1));
                            }
                        } else {
                            t.f("LaunchRulesEngine", this.logTag, "Unable to process dispatch consequence, max chained dispatch consequences limit of 1met for this event uuid " + event.x(), new Object[0]);
                        }
                        break;
                    default:
                        Event eventE5 = e(ruleConsequenceL, eventN);
                        t.e("LaunchRulesEngine", this.logTag, "evaluateRulesConsequence - Dispatching consequence event " + eventE5.x(), new Object[0]);
                        this.extensionApi.e(eventE5);
                        break;
                }
            }
        }
        return eventN;
    }
}
