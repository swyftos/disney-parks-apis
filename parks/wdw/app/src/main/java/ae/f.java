package ae;

import com.adobe.marketing.mobile.Event;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0002\b\u0004\"\u0017\u0010\u0004\u001a\u0004\u0018\u00010\u0001*\u00020\u00008F¢\u0006\u0006\u001a\u0004\b\u0002\u0010\u0003\"\u0017\u0010\u0006\u001a\u0004\u0018\u00010\u0001*\u00020\u00008F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0003\"(\u0010\u000b\u001a\u0012\u0012\u0004\u0012\u00020\u0001\u0012\u0006\u0012\u0004\u0018\u00010\b\u0018\u00010\u0007*\u00020\u00008BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\n¨\u0006\f"}, d2 = {"Lcom/adobe/marketing/mobile/Event;", "", "c", "(Lcom/adobe/marketing/mobile/Event;)Ljava/lang/String;", "debugEventType", "b", "debugEventSource", "", "", "a", "(Lcom/adobe/marketing/mobile/Event;)Ljava/util/Map;", "debugEventData", "core_phoneRelease"}, k = 2, mv = {1, 5, 1}, xi = 48)
@JvmName(name = "EventUtils")
public final class f {
    private static final Map<String, Object> a(Event event) {
        Map<String, Object> mapV;
        if (!Intrinsics.areEqual(event.w(), "com.adobe.eventType.system") || !Intrinsics.areEqual(event.t(), "com.adobe.eventSource.debug") || event.o() == null || (mapV = b.v(Object.class, event.o(), "debug", null)) == null) {
            return null;
        }
        return mapV;
    }

    @Nullable
    public static final String b(@NotNull Event event) {
        Intrinsics.checkNotNullParameter(event, "<this>");
        Map<String, Object> mapA = a(event);
        Object obj = mapA != null ? mapA.get("eventSource") : null;
        if (obj instanceof String) {
            return (String) obj;
        }
        return null;
    }

    @Nullable
    public static final String c(@NotNull Event event) {
        Intrinsics.checkNotNullParameter(event, "<this>");
        Map<String, Object> mapA = a(event);
        Object obj = mapA != null ? mapA.get("eventType") : null;
        if (obj instanceof String) {
            return (String) obj;
        }
        return null;
    }
}
