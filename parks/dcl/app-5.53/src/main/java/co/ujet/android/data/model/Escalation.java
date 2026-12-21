package co.ujet.android.data.model;

import co.ujet.android.commons.libs.uson.SerializedName;
import com.adobe.marketing.mobile.assurance.internal.AssuranceConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0015\b\u0086\b\u0018\u00002\u00020\u0001Bg\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\f\u0010\rR\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u000e\u001a\u0004\b\u0011\u0010\u0010R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0012\u001a\u0004\b\u0015\u0010\u0014R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0012\u001a\u0004\b\u0016\u0010\u0014R\u001c\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u000e\u001a\u0004\b\u0017\u0010\u0010R\u001c\u0010\n\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u0012\u001a\u0004\b\u0018\u0010\u0014R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u0012\u001a\u0004\b\u0019\u0010\u0014¨\u0006\u001a"}, d2 = {"Lco/ujet/android/data/model/Escalation;", "", "", "id", "communicationId", "", "communicationType", AssuranceConstants.QuickConnect.DEVICE_API_PATH_STATUS, "deflection", "fromVirtualAgentId", "createdAt", "updatedAt", "<init>", "(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;)V", "Ljava/lang/Integer;", "getId", "()Ljava/lang/Integer;", "getCommunicationId", "Ljava/lang/String;", "getCommunicationType", "()Ljava/lang/String;", "a", "getDeflection", "getFromVirtualAgentId", "getCreatedAt", "getUpdatedAt", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
public final /* data */ class Escalation {

    @SerializedName("comm_id")
    private final Integer communicationId;

    @SerializedName("comm_type")
    private final String communicationType;

    @SerializedName("created_at")
    private final String createdAt;

    @SerializedName("deflection")
    private final String deflection;

    @SerializedName("from_virtual_agent_id")
    private final Integer fromVirtualAgentId;

    @SerializedName("id")
    private final Integer id;

    @SerializedName(AssuranceConstants.QuickConnect.DEVICE_API_PATH_STATUS)
    private final String status;

    @SerializedName("updated_at")
    private final String updatedAt;

    public Escalation() {
        this(null, null, null, null, null, null, null, null, 255, null);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getStatus() {
        return this.status;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Escalation)) {
            return false;
        }
        Escalation escalation = (Escalation) obj;
        return Intrinsics.areEqual(this.id, escalation.id) && Intrinsics.areEqual(this.communicationId, escalation.communicationId) && Intrinsics.areEqual(this.communicationType, escalation.communicationType) && Intrinsics.areEqual(this.status, escalation.status) && Intrinsics.areEqual(this.deflection, escalation.deflection) && Intrinsics.areEqual(this.fromVirtualAgentId, escalation.fromVirtualAgentId) && Intrinsics.areEqual(this.createdAt, escalation.createdAt) && Intrinsics.areEqual(this.updatedAt, escalation.updatedAt);
    }

    public final int hashCode() {
        Integer num = this.id;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.communicationId;
        int iHashCode2 = (iHashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str = this.communicationType;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.status;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.deflection;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Integer num3 = this.fromVirtualAgentId;
        int iHashCode6 = (iHashCode5 + (num3 == null ? 0 : num3.hashCode())) * 31;
        String str4 = this.createdAt;
        int iHashCode7 = (iHashCode6 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.updatedAt;
        return iHashCode7 + (str5 != null ? str5.hashCode() : 0);
    }

    public final String toString() {
        return "Escalation(id=" + this.id + ", communicationId=" + this.communicationId + ", communicationType=" + this.communicationType + ", status=" + this.status + ", deflection=" + this.deflection + ", fromVirtualAgentId=" + this.fromVirtualAgentId + ", createdAt=" + this.createdAt + ", updatedAt=" + this.updatedAt + ")";
    }

    public Escalation(Integer num, Integer num2, String str, String str2, String str3, Integer num3, String str4, String str5) {
        this.id = num;
        this.communicationId = num2;
        this.communicationType = str;
        this.status = str2;
        this.deflection = str3;
        this.fromVirtualAgentId = num3;
        this.createdAt = str4;
        this.updatedAt = str5;
    }

    public /* synthetic */ Escalation(Integer num, Integer num2, String str, String str2, String str3, Integer num3, String str4, String str5, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : num, (i & 2) != 0 ? null : num2, (i & 4) != 0 ? null : str, (i & 8) != 0 ? null : str2, (i & 16) != 0 ? null : str3, (i & 32) != 0 ? null : num3, (i & 64) != 0 ? null : str4, (i & 128) != 0 ? null : str5);
    }
}
