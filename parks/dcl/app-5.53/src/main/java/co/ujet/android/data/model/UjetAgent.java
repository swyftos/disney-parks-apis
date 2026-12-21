package co.ujet.android.data.model;

import co.ujet.android.commons.domain.agent.Agent;
import co.ujet.android.commons.libs.uson.SerializedName;
import com.adobe.marketing.mobile.analytics.internal.AnalyticsConstants;
import com.adobe.marketing.mobile.assurance.internal.AssuranceConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0015\b\u0086\b\u0018\u00002\u00020\u0001Bs\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u000f\u0010\u0010R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0014\u001a\u0004\b\u0017\u0010\u0016R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0014\u001a\u0004\b\u0018\u0010\u0016R\u001c\u0010\t\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u001c\u0010\n\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u0019\u001a\u0004\b\u001c\u0010\u001bR\u001c\u0010\u000b\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u0019\u001a\u0004\b\u001d\u0010\u001bR\u001c\u0010\f\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010\u0014\u001a\u0004\b\u001e\u0010\u0016R\u001c\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u001f\u001a\u0004\b \u0010!¨\u0006\""}, d2 = {"Lco/ujet/android/data/model/UjetAgent;", "", "", "participantId", "", "type", "entry", AssuranceConstants.QuickConnect.DEVICE_API_PATH_STATUS, "", "hold", "placedHold", "clientMuted", "connectedAt", "Lco/ujet/android/commons/domain/agent/Agent;", "agent", "<init>", "(Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Lco/ujet/android/commons/domain/agent/Agent;)V", "Ljava/lang/Integer;", AnalyticsConstants.ANALYTICS_REQUEST_CONTEXT_DATA_KEY, "()Ljava/lang/Integer;", "Ljava/lang/String;", "e", "()Ljava/lang/String;", "getEntry", "d", "Ljava/lang/Boolean;", "b", "()Ljava/lang/Boolean;", "getPlacedHold", "getClientMuted", "getConnectedAt", "Lco/ujet/android/commons/domain/agent/Agent;", "a", "()Lco/ujet/android/commons/domain/agent/Agent;", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
public final /* data */ class UjetAgent {

    @SerializedName("user")
    private final Agent agent;

    @SerializedName("client_muted")
    private final Boolean clientMuted;

    @SerializedName("connected_at")
    private final String connectedAt;

    @SerializedName("entry_type")
    private final String entry;

    @SerializedName("hold")
    private final Boolean hold;

    @SerializedName("id")
    private final Integer participantId;

    @SerializedName("placed_hold")
    private final Boolean placedHold;

    @SerializedName(AssuranceConstants.QuickConnect.DEVICE_API_PATH_STATUS)
    private final String status;

    @SerializedName("type")
    private final String type;

    public UjetAgent() {
        this(null, null, null, null, null, null, null, null, null, 511, null);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final Agent getAgent() {
        return this.agent;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final Boolean getHold() {
        return this.hold;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final Integer getParticipantId() {
        return this.participantId;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getStatus() {
        return this.status;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final String getType() {
        return this.type;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof UjetAgent)) {
            return false;
        }
        UjetAgent ujetAgent = (UjetAgent) obj;
        return Intrinsics.areEqual(this.participantId, ujetAgent.participantId) && Intrinsics.areEqual(this.type, ujetAgent.type) && Intrinsics.areEqual(this.entry, ujetAgent.entry) && Intrinsics.areEqual(this.status, ujetAgent.status) && Intrinsics.areEqual(this.hold, ujetAgent.hold) && Intrinsics.areEqual(this.placedHold, ujetAgent.placedHold) && Intrinsics.areEqual(this.clientMuted, ujetAgent.clientMuted) && Intrinsics.areEqual(this.connectedAt, ujetAgent.connectedAt) && Intrinsics.areEqual(this.agent, ujetAgent.agent);
    }

    public final boolean f() {
        return Intrinsics.areEqual(this.type, "agent") || Intrinsics.areEqual(this.type, "virtual_agent");
    }

    public final int hashCode() {
        Integer num = this.participantId;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.type;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.entry;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.status;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Boolean bool = this.hold;
        int iHashCode5 = (iHashCode4 + (bool == null ? 0 : bool.hashCode())) * 31;
        Boolean bool2 = this.placedHold;
        int iHashCode6 = (iHashCode5 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        Boolean bool3 = this.clientMuted;
        int iHashCode7 = (iHashCode6 + (bool3 == null ? 0 : bool3.hashCode())) * 31;
        String str4 = this.connectedAt;
        int iHashCode8 = (iHashCode7 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Agent agent = this.agent;
        return iHashCode8 + (agent != null ? agent.hashCode() : 0);
    }

    public final String toString() {
        return "UjetAgent(participantId=" + this.participantId + ", type=" + this.type + ", entry=" + this.entry + ", status=" + this.status + ", hold=" + this.hold + ", placedHold=" + this.placedHold + ", clientMuted=" + this.clientMuted + ", connectedAt=" + this.connectedAt + ", agent=" + this.agent + ")";
    }

    public UjetAgent(Integer num, String str, String str2, String str3, Boolean bool, Boolean bool2, Boolean bool3, String str4, Agent agent) {
        this.participantId = num;
        this.type = str;
        this.entry = str2;
        this.status = str3;
        this.hold = bool;
        this.placedHold = bool2;
        this.clientMuted = bool3;
        this.connectedAt = str4;
        this.agent = agent;
    }

    public /* synthetic */ UjetAgent(Integer num, String str, String str2, String str3, Boolean bool, Boolean bool2, Boolean bool3, String str4, Agent agent, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : num, (i & 2) != 0 ? null : str, (i & 4) != 0 ? null : str2, (i & 8) != 0 ? null : str3, (i & 16) != 0 ? null : bool, (i & 32) != 0 ? null : bool2, (i & 64) != 0 ? null : bool3, (i & 128) != 0 ? null : str4, (i & 256) != 0 ? null : agent);
    }
}
