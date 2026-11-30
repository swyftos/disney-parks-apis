package com.disney.flutter.oneid_flutter.model;

import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: EventResult.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0012\b\u0002\u0010\u0004\u001a\f\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0018\u00010\u0005\u0012\u0012\b\u0002\u0010\u0006\u001a\f\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0012\u0010\t\u001a\u000e\u0012\u0002\b\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0005J\t\u0010\n\u001a\u00020\u0003HÂ\u0003J\u0013\u0010\u000b\u001a\f\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0018\u00010\u0005HÂ\u0003J\u0013\u0010\f\u001a\f\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0018\u00010\u0005HÂ\u0003J;\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0012\b\u0002\u0010\u0004\u001a\f\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0018\u00010\u00052\u0012\b\u0002\u0010\u0006\u001a\f\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0018\u0010\u0004\u001a\f\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0018\u00010\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0018\u0010\u0006\u001a\f\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0018\u00010\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Lcom/disney/flutter/oneid_flutter/model/EventResult;", "", "eventType", "Lcom/disney/flutter/oneid_flutter/model/EventType;", "guestData", "", "tokenData", "<init>", "(Lcom/disney/flutter/oneid_flutter/model/EventType;Ljava/util/Map;Ljava/util/Map;)V", "serialize", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "", "oneid_flutter_release"}, k = 1, mv = {2, 2, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public final /* data */ class EventResult {
    private final EventType eventType;
    private final Map<?, ?> guestData;
    private final Map<?, ?> tokenData;

    /* JADX INFO: renamed from: component1, reason: from getter */
    private final EventType getEventType() {
        return this.eventType;
    }

    private final Map<?, ?> component2() {
        return this.guestData;
    }

    private final Map<?, ?> component3() {
        return this.tokenData;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ EventResult copy$default(EventResult eventResult, EventType eventType, Map map, Map map2, int i, Object obj) {
        if ((i & 1) != 0) {
            eventType = eventResult.eventType;
        }
        if ((i & 2) != 0) {
            map = eventResult.guestData;
        }
        if ((i & 4) != 0) {
            map2 = eventResult.tokenData;
        }
        return eventResult.copy(eventType, map, map2);
    }

    public final EventResult copy(EventType eventType, Map<?, ?> guestData, Map<?, ?> tokenData) {
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        return new EventResult(eventType, guestData, tokenData);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EventResult)) {
            return false;
        }
        EventResult eventResult = (EventResult) other;
        return this.eventType == eventResult.eventType && Intrinsics.areEqual(this.guestData, eventResult.guestData) && Intrinsics.areEqual(this.tokenData, eventResult.tokenData);
    }

    public int hashCode() {
        int iHashCode = this.eventType.hashCode() * 31;
        Map<?, ?> map = this.guestData;
        int iHashCode2 = (iHashCode + (map == null ? 0 : map.hashCode())) * 31;
        Map<?, ?> map2 = this.tokenData;
        return iHashCode2 + (map2 != null ? map2.hashCode() : 0);
    }

    public String toString() {
        return "EventResult(eventType=" + this.eventType + ", guestData=" + this.guestData + ", tokenData=" + this.tokenData + ")";
    }

    public EventResult(EventType eventType, Map<?, ?> map, Map<?, ?> map2) {
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        this.eventType = eventType;
        this.guestData = map;
        this.tokenData = map2;
    }

    public /* synthetic */ EventResult(EventType eventType, Map map, Map map2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(eventType, (i & 2) != 0 ? null : map, (i & 4) != 0 ? null : map2);
    }

    public final Map<?, Object> serialize() {
        return MapsKt.mapOf(new Pair[]{TuplesKt.to("eventType", this.eventType.getType()), TuplesKt.to("profile", this.guestData), TuplesKt.to("token", this.tokenData)});
    }
}
