package gq;

import com.disney.wdpro.analytics.o;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.apache.tika.utils.StringUtils;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010$\n\u0000\n\u0002\u0010\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\t\b'\u0018\u0000 -2\u00020\u0001:\u0001.B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J!\u0010\u000b\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\t0\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J!\u0010\u0014\u001a\u00020\u000f2\b\u0010\u0012\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0013\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0014\u0010\u0015J+\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u000e\u001a\u00020\r2\u0014\b\u0002\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00010\u0016¢\u0006\u0004\b\u0019\u0010\u001aR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001bR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001cR-\u0010 \u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\u00160\b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010\fR\u001c\u0010\"\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\b8&X¦\u0004¢\u0006\u0006\u001a\u0004\b!\u0010\fR\u0014\u0010%\u001a\u00020\u000f8&X¦\u0004¢\u0006\u0006\u001a\u0004\b#\u0010$R\u0014\u0010)\u001a\u00020&8&X¦\u0004¢\u0006\u0006\u001a\u0004\b'\u0010(R\u0014\u0010,\u001a\u00020\n8&X¦\u0004¢\u0006\u0006\u001a\u0004\b*\u0010+¨\u0006/"}, d2 = {"Lgq/b;", StringUtils.EMPTY, "Lcom/disney/wdpro/analytics/o;", "crashHelper", "Lgq/c;", "secretConfig", "<init>", "(Lcom/disney/wdpro/analytics/o;Lgq/c;)V", StringUtils.EMPTY, StringUtils.EMPTY, StringUtils.EMPTY, "parseBlockList", "()Ljava/util/List;", "Lhq/b;", "event", StringUtils.EMPTY, "isEventBlocked", "(Lhq/b;)Z", "blackListItem", "eventItem", "isBlocked", "(Ljava/lang/String;Ljava/lang/String;)Z", StringUtils.EMPTY, "attributes", StringUtils.EMPTY, "recordEvent", "(Lhq/b;Ljava/util/Map;)V", "Lcom/disney/wdpro/analytics/o;", "Lgq/c;", "parsedBlockList$delegate", "Lkotlin/Lazy;", "getParsedBlockList", "parsedBlockList", "getBlockList", "blockList", "getLoggingEnabled", "()Z", "loggingEnabled", "Lhq/d;", "getEventName", "()Lhq/d;", "eventName", "getIdentifier", "()Ljava/lang/String;", "identifier", "Companion", "a", "android-fnb-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nEventRecorder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EventRecorder.kt\ncom/disney/wdpro/fnb/commons/reporting/EventRecorder\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,125:1\n1563#2:126\n1634#2,2:127\n1878#2,3:129\n1636#2:132\n1869#2,2:133\n*S KotlinDebug\n*F\n+ 1 EventRecorder.kt\ncom/disney/wdpro/fnb/commons/reporting/EventRecorder\n*L\n69#1:126\n69#1:127,2\n73#1:129,3\n69#1:132\n95#1:133,2\n*E\n"})
public abstract class b {

    @NotNull
    private static final String ALL_BLOCKED_WILDCARD = "*|*|*|*";
    private static final int BLOCKLIST_SPLIT_LIMIT = 4;

    @NotNull
    private static final String PIPE = "|";

    @NotNull
    private static final String WILDCARD = "*";

    @NotNull
    private final o crashHelper;

    /* JADX INFO: renamed from: parsedBlockList$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy parsedBlockList;

    @NotNull
    private final c secretConfig;

    @NotNull
    private static final a Companion = new a(null);
    public static final int $stable = 8;

    @NotNull
    private static final List<String> BLOCKLIST_KEYS = CollectionsKt.listOf(new String[]{hq.a.Section.getKey(), hq.a.Name.getKey(), hq.a.State.getKey(), hq.a.LogType.getKey()});

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0003\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082T¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00078\u0002X\u0082T¢\u0006\u0006\n\u0004\b\n\u0010\tR\u0014\u0010\u000b\u001a\u00020\u00078\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000b\u0010\tR\u001a\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00070\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lgq/b$a;", StringUtils.EMPTY, "<init>", "()V", StringUtils.EMPTY, "BLOCKLIST_SPLIT_LIMIT", "I", StringUtils.EMPTY, "PIPE", "Ljava/lang/String;", "WILDCARD", "ALL_BLOCKED_WILDCARD", StringUtils.EMPTY, "BLOCKLIST_KEYS", "Ljava/util/List;", "android-fnb-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public b(@NotNull o oVar, @NotNull c cVar) {
        Intrinsics.checkNotNullParameter(oVar, "crashHelper");
        Intrinsics.checkNotNullParameter(cVar, "secretConfig");
        this.crashHelper = oVar;
        this.secretConfig = cVar;
        this.parsedBlockList = LazyKt.lazy(new Function0() { // from class: gq.a
            public final Object invoke() {
                return this.a.parseBlockList();
            }
        });
    }

    private final List<Map<String, String>> getParsedBlockList() {
        return (List) this.parsedBlockList.getValue();
    }

    private final boolean isBlocked(String blackListItem, String eventItem) {
        return Intrinsics.areEqual(blackListItem, WILDCARD) || Intrinsics.areEqual(blackListItem, eventItem);
    }

    private final boolean isEventBlocked(hq.b event) {
        if (!getLoggingEnabled()) {
            return true;
        }
        List<String> blockList = getBlockList();
        if (blockList != null && !blockList.isEmpty()) {
            List<String> blockList2 = getBlockList();
            if (blockList2 != null && blockList2.contains(ALL_BLOCKED_WILDCARD)) {
                return true;
            }
            Iterator<T> it = getParsedBlockList().iterator();
            while (it.hasNext()) {
                Map map = (Map) it.next();
                if (isBlocked((String) map.get(hq.a.Section.getKey()), event.getSection()) && isBlocked((String) map.get(hq.a.Name.getKey()), event.getName()) && isBlocked((String) map.get(hq.a.State.getKey()), event.getState().getState()) && isBlocked((String) map.get(hq.a.LogType.getKey()), event.getLogType().getType())) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final List<Map<String, String>> parseBlockList() {
        List<String> blockList = getBlockList();
        if (blockList == null) {
            return CollectionsKt.emptyList();
        }
        List<String> list = blockList;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        for (String str : list) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            List listSplit$default = StringsKt.split$default(str, new String[]{PIPE}, false, 4, 2, (Object) null);
            if (!listSplit$default.isEmpty()) {
                int i = 0;
                for (Object obj : listSplit$default) {
                    int i2 = i + 1;
                    if (i < 0) {
                        CollectionsKt.throwIndexOverflow();
                    }
                    linkedHashMap.put(BLOCKLIST_KEYS.get(i), (String) obj);
                    i = i2;
                }
            }
            arrayList.add(linkedHashMap);
        }
        return arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void recordEvent$default(b bVar, hq.b bVar2, Map map, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: recordEvent");
        }
        if ((i & 2) != 0) {
            map = MapsKt.emptyMap();
        }
        bVar.recordEvent(bVar2, map);
    }

    @Nullable
    public abstract List<String> getBlockList();

    @NotNull
    public abstract hq.d getEventName();

    @NotNull
    public abstract String getIdentifier();

    public abstract boolean getLoggingEnabled();

    public final void recordEvent(@NotNull hq.b event, @NotNull Map<String, ? extends Object> attributes) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(attributes, "attributes");
        if (isEventBlocked(event)) {
            return;
        }
        HashMap map = new HashMap();
        map.putAll(attributes);
        map.put(hq.a.Name.getKey(), event.getName());
        map.put(hq.a.Section.getKey(), event.getSection());
        map.put(hq.a.State.getKey(), event.getState().getState());
        map.put(hq.a.Identifier.getKey(), getIdentifier());
        map.put(hq.a.Swid.getKey(), event.getSwid());
        map.put(hq.a.Environment.getKey(), this.secretConfig.getEnvironment());
        map.put(hq.a.LogType.getKey(), event.getLogType().getType());
        String key = hq.a.ConversationId.getKey();
        String conversationId = event.getConversationId();
        if (conversationId == null) {
            conversationId = StringUtils.EMPTY;
        }
        map.put(key, conversationId);
        String errorDescription = event.getErrorDescription();
        if (errorDescription != null) {
            map.put(hq.a.ErrorDescription.getKey(), errorDescription);
        }
        String errorType = event.getErrorType();
        if (errorType != null) {
            map.put(hq.a.ErrorType.getKey(), errorType);
        }
        String description = event.getDescription();
        if (description != null) {
            map.put(hq.a.Description.getKey(), description);
        }
        getEventName().getEvent();
        map.toString();
        this.crashHelper.recordCustomEvent(getEventName().getEvent(), StringUtils.EMPTY, map);
    }
}
