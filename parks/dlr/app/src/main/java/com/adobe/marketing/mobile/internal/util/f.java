package com.adobe.marketing.mobile.internal.util;

import com.adobe.marketing.mobile.Event;
import com.adobe.marketing.mobile.EventHistoryRequest;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a'\u0010\u0005\u001a\u00020\u0004*\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0003\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/adobe/marketing/mobile/Event;", "", "from", "to", "Lcom/adobe/marketing/mobile/EventHistoryRequest;", "a", "(Lcom/adobe/marketing/mobile/Event;JJ)Lcom/adobe/marketing/mobile/EventHistoryRequest;", "core_phoneRelease"}, k = 2, mv = {1, 5, 1}, xi = 48)
@SourceDebugExtension({"SMAP\nEventExtension.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EventExtension.kt\ncom/adobe/marketing/mobile/internal/util/EventExtensionKt\n+ 2 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n*L\n1#1,42:1\n515#2:43\n500#2,6:44\n*S KotlinDebug\n*F\n+ 1 EventExtension.kt\ncom/adobe/marketing/mobile/internal/util/EventExtensionKt\n*L\n34#1:43\n34#1:44,6\n*E\n"})
public final class f {
    @NotNull
    public static final EventHistoryRequest a(@NotNull Event event, long j, long j2) {
        Map mapEmptyMap;
        Map map;
        Intrinsics.checkNotNullParameter(event, "<this>");
        Map<String, Object> mapO = event.o();
        if (mapO == null || (mapEmptyMap = j.b(mapO, null, false, 3, null)) == null) {
            mapEmptyMap = MapsKt.emptyMap();
        }
        if (event.p() != null) {
            String[] strArrP = event.p();
            Intrinsics.checkNotNullExpressionValue(strArrP, "mask");
            Set set = ArraysKt.toSet(strArrP);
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

    public static /* synthetic */ EventHistoryRequest b(Event event, long j, long j2, int i, Object obj) {
        if ((i & 1) != 0) {
            j = 0;
        }
        if ((i & 2) != 0) {
            j2 = 0;
        }
        return a(event, j, j2);
    }
}
