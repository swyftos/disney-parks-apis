package com.adobe.marketing.mobile.internal.util;

import com.adobe.marketing.mobile.Event;
import com.adobe.marketing.mobile.EventHistoryRequest;
import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: EventExtension.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\u001a \u0010\u0000\u001a\u00020\u0001*\u00020\u00022\b\b\u0002\u0010\u0003\u001a\u00020\u00042\b\b\u0002\u0010\u0005\u001a\u00020\u0004H\u0000¨\u0006\u0006"}, d2 = {"toEventHistoryRequest", "Lcom/adobe/marketing/mobile/EventHistoryRequest;", "Lcom/adobe/marketing/mobile/Event;", "from", "", "to", "core_phoneRelease"}, k = 2, mv = {1, 5, 1}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public final class EventExtensionKt {
    public static /* synthetic */ EventHistoryRequest toEventHistoryRequest$default(Event event, long j, long j2, int i, Object obj) {
        if ((i & 1) != 0) {
            j = 0;
        }
        if ((i & 2) != 0) {
            j2 = 0;
        }
        return toEventHistoryRequest(event, j, j2);
    }

    public static final EventHistoryRequest toEventHistoryRequest(Event event, long j, long j2) {
        Map mapEmptyMap;
        Map map;
        Intrinsics.checkNotNullParameter(event, "<this>");
        Map<String, Object> eventData = event.getEventData();
        if (eventData == null || (mapEmptyMap = MapExtensionsKt.flattening$default(eventData, null, false, 3, null)) == null) {
            mapEmptyMap = MapsKt.emptyMap();
        }
        if (event.getMask() != null) {
            String[] mask = event.getMask();
            Intrinsics.checkNotNullExpressionValue(mask, "mask");
            Set set = ArraysKt.toSet(mask);
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Map.Entry entry : mapEmptyMap.entrySet()) {
                if (set.contains(entry.getKey())) {
                    linkedHashMap.put(entry.getKey(), entry.getValue());
                }
            }
            map = linkedHashMap;
        } else {
            map = mapEmptyMap;
        }
        return new EventHistoryRequest(map, j, j2);
    }
}
