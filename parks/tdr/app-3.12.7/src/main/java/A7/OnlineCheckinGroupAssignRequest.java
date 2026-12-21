package A7;

import java.util.List;
import p144kotlin.Metadata;
import p144kotlin.collections.C4423q;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: renamed from: A7.r, reason: from toString */
/* JADX INFO: compiled from: OnlineCheckinGroupAssignRequest.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0013\b\u0086\b\u0018\u00002\u00020\u0001B+\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u000b\"\u0004\b\u0015\u0010\u0016R\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\r\"\u0004\b\u001a\u0010\u001bR(\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00020\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!¨\u0006\""}, d2 = {"LA7/r;", "", "", "reservationNumber", "", "roomSequenceNumber", "", "assignMembers", "<init>", "(Ljava/lang/String;ILjava/util/List;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "getReservationNumber", "setReservationNumber", "(Ljava/lang/String;)V", "b", "I", "getRoomSequenceNumber", "setRoomSequenceNumber", "(I)V", "c", "Ljava/util/List;", "getAssignMembers", "()Ljava/util/List;", "setAssignMembers", "(Ljava/util/List;)V", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class OnlineCheckinGroupAssignRequest {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    @p177n6.c("reservationNumber")
    private String reservationNumber;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    @p177n6.c("roomSequenceNumber")
    private int roomSequenceNumber;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
    @p177n6.c("assignMembers")
    private List<String> assignMembers;

    public OnlineCheckinGroupAssignRequest() {
        this(null, 0, null, 7, null);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OnlineCheckinGroupAssignRequest)) {
            return false;
        }
        OnlineCheckinGroupAssignRequest onlineCheckinGroupAssignRequest = (OnlineCheckinGroupAssignRequest) other;
        return C4448t.a(this.reservationNumber, onlineCheckinGroupAssignRequest.reservationNumber) && this.roomSequenceNumber == onlineCheckinGroupAssignRequest.roomSequenceNumber && C4448t.a(this.assignMembers, onlineCheckinGroupAssignRequest.assignMembers);
    }

    public int hashCode() {
        return (((this.reservationNumber.hashCode() * 31) + Integer.hashCode(this.roomSequenceNumber)) * 31) + this.assignMembers.hashCode();
    }

    public String toString() {
        return "OnlineCheckinGroupAssignRequest(reservationNumber=" + this.reservationNumber + ", roomSequenceNumber=" + this.roomSequenceNumber + ", assignMembers=" + this.assignMembers + ")";
    }

    public OnlineCheckinGroupAssignRequest(String reservationNumber, int i10, List<String> assignMembers) {
        C4448t.f(reservationNumber, "reservationNumber");
        C4448t.f(assignMembers, "assignMembers");
        this.reservationNumber = reservationNumber;
        this.roomSequenceNumber = i10;
        this.assignMembers = assignMembers;
    }

    public /* synthetic */ OnlineCheckinGroupAssignRequest(String str, int i10, List list, int i11, C4440k c4440k) {
        this((i11 & 1) != 0 ? "" : str, (i11 & 2) != 0 ? 0 : i10, (i11 & 4) != 0 ? C4423q.k() : list);
    }
}
