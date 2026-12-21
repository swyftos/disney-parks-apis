package com.go.disney.disneycruise.unity.api.onboard.questengine.data.model;

import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DCLQuestRequest.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\b\u0086\b\u0018\u00002\u00020\u0001B3\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0013\u001a\u0004\b\u0014\u0010\u000bR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0013\u001a\u0004\b\u0015\u0010\u000bR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0013\u001a\u0004\b\u0016\u0010\u000bR#\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, d2 = {"Lcom/go/disney/disneycruise/unity/api/onboard/questengine/data/model/DCLQuestRequest;", "", "", "eventId", "questTypeId", "version", "", "payload", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getEventId", "getQuestTypeId", "getVersion", "Ljava/util/Map;", "getPayload", "()Ljava/util/Map;", "onboard_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final /* data */ class DCLQuestRequest {
    private final String eventId;
    private final Map<String, Object> payload;
    private final String questTypeId;
    private final String version;

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DCLQuestRequest)) {
            return false;
        }
        DCLQuestRequest dCLQuestRequest = (DCLQuestRequest) other;
        return Intrinsics.areEqual(this.eventId, dCLQuestRequest.eventId) && Intrinsics.areEqual(this.questTypeId, dCLQuestRequest.questTypeId) && Intrinsics.areEqual(this.version, dCLQuestRequest.version) && Intrinsics.areEqual(this.payload, dCLQuestRequest.payload);
    }

    public int hashCode() {
        return (((((this.eventId.hashCode() * 31) + this.questTypeId.hashCode()) * 31) + this.version.hashCode()) * 31) + this.payload.hashCode();
    }

    public String toString() {
        return "DCLQuestRequest(eventId=" + this.eventId + ", questTypeId=" + this.questTypeId + ", version=" + this.version + ", payload=" + this.payload + ")";
    }

    public DCLQuestRequest(String str, String str2, String str3, Map<String, ? extends Object> map) {
        Intrinsics.checkNotNullParameter(str, "eventId");
        Intrinsics.checkNotNullParameter(str2, "questTypeId");
        Intrinsics.checkNotNullParameter(str3, "version");
        Intrinsics.checkNotNullParameter(map, "payload");
        this.eventId = str;
        this.questTypeId = str2;
        this.version = str3;
        this.payload = map;
    }
}
