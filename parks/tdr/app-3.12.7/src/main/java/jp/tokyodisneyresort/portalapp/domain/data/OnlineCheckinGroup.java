package jp.tokyodisneyresort.portalapp.domain.data;

import io.realm.AbstractC3465c0;
import io.realm.P2;
import io.realm.W;
import io.realm.internal.o;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;
import p177n6.c;

/* JADX INFO: compiled from: OnlineCheckinGroup.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u001c\b\u0096\b\u0018\u00002\u00020\u0001BA\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0004\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\"\u0010\u0003\u001a\u00020\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u000f\"\u0004\b\u001a\u0010\u001bR\"\u0010\u0005\u001a\u00020\u00048\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u0011\"\u0004\b\u001f\u0010 R\"\u0010\u0006\u001a\u00020\u00048\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b!\u0010\u001d\u001a\u0004\b\"\u0010\u0011\"\u0004\b#\u0010 R$\u0010\b\u001a\u0004\u0018\u00010\u00078\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R(\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t8\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/¨\u00060"}, d2 = {"Ljp/tokyodisneyresort/portalapp/domain/data/OnlineCheckinGroup;", "Lio/realm/c0;", "", "reservationNumber", "", "roomSequenceNumber", "maxAssignCount", "Ljp/tokyodisneyresort/portalapp/domain/data/OnlineCheckinReserver;", "reserver", "Lio/realm/W;", "Ljp/tokyodisneyresort/portalapp/domain/data/OnlineCheckinAssignedMember;", "onlineCheckinAssignedMembers", "<init>", "(Ljava/lang/String;IILjp/tokyodisneyresort/portalapp/domain/data/OnlineCheckinReserver;Lio/realm/W;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "Hn", "setReservationNumber", "(Ljava/lang/String;)V", "b", "I", "Jn", "setRoomSequenceNumber", "(I)V", "c", "Fn", "setMaxAssignCount", "d", "Ljp/tokyodisneyresort/portalapp/domain/data/OnlineCheckinReserver;", "In", "()Ljp/tokyodisneyresort/portalapp/domain/data/OnlineCheckinReserver;", "setReserver", "(Ljp/tokyodisneyresort/portalapp/domain/data/OnlineCheckinReserver;)V", "e", "Lio/realm/W;", "Gn", "()Lio/realm/W;", "setOnlineCheckinAssignedMembers", "(Lio/realm/W;)V", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public /* data */ class OnlineCheckinGroup extends AbstractC3465c0 implements P2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @c("reservationNumber")
    private String reservationNumber;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @c("roomSequenceNumber")
    private int roomSequenceNumber;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @c("maxAssignCount")
    private int maxAssignCount;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    @c("reserver")
    private OnlineCheckinReserver reserver;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    @c("onlineCheckinAssignedMembers")
    private W<OnlineCheckinAssignedMember> onlineCheckinAssignedMembers;

    /* JADX WARN: Multi-variable type inference failed */
    public OnlineCheckinGroup() {
        this(null, 0, 0, null, null, 31, null);
        if (this instanceof o) {
            ((o) this).jj();
        }
    }

    public int Fn() {
        return getMaxAssignCount();
    }

    public W<OnlineCheckinAssignedMember> Gn() {
        return getOnlineCheckinAssignedMembers();
    }

    public String Hn() {
        return getReservationNumber();
    }

    public OnlineCheckinReserver In() {
        return getReserver();
    }

    public int Jn() {
        return getRoomSequenceNumber();
    }

    /* JADX INFO: renamed from: N8, reason: from getter */
    public W getOnlineCheckinAssignedMembers() {
        return this.onlineCheckinAssignedMembers;
    }

    public void Sc(int i10) {
        this.roomSequenceNumber = i10;
    }

    /* JADX INFO: renamed from: T6, reason: from getter */
    public int getMaxAssignCount() {
        return this.maxAssignCount;
    }

    /* JADX INFO: renamed from: Th, reason: from getter */
    public String getReservationNumber() {
        return this.reservationNumber;
    }

    public void ed(String str) {
        this.reservationNumber = str;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OnlineCheckinGroup)) {
            return false;
        }
        OnlineCheckinGroup onlineCheckinGroup = (OnlineCheckinGroup) other;
        return C4448t.a(Hn(), onlineCheckinGroup.Hn()) && Jn() == onlineCheckinGroup.Jn() && Fn() == onlineCheckinGroup.Fn() && C4448t.a(In(), onlineCheckinGroup.In()) && C4448t.a(Gn(), onlineCheckinGroup.Gn());
    }

    /* JADX INFO: renamed from: fh, reason: from getter */
    public int getRoomSequenceNumber() {
        return this.roomSequenceNumber;
    }

    public void ha(W w10) {
        this.onlineCheckinAssignedMembers = w10;
    }

    public int hashCode() {
        return (((((((Hn().hashCode() * 31) + Integer.hashCode(Jn())) * 31) + Integer.hashCode(Fn())) * 31) + (In() == null ? 0 : In().hashCode())) * 31) + Gn().hashCode();
    }

    public void lg(OnlineCheckinReserver onlineCheckinReserver) {
        this.reserver = onlineCheckinReserver;
    }

    public String toString() {
        return "OnlineCheckinGroup(reservationNumber=" + Hn() + ", roomSequenceNumber=" + Jn() + ", maxAssignCount=" + Fn() + ", reserver=" + In() + ", onlineCheckinAssignedMembers=" + Gn() + ")";
    }

    public void v8(int i10) {
        this.maxAssignCount = i10;
    }

    /* JADX INFO: renamed from: xj, reason: from getter */
    public OnlineCheckinReserver getReserver() {
        return this.reserver;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ OnlineCheckinGroup(String str, int i10, int i11, OnlineCheckinReserver onlineCheckinReserver, W w10, int i12, C4440k c4440k) {
        this((i12 & 1) != 0 ? "" : str, (i12 & 2) != 0 ? 0 : i10, (i12 & 4) != 0 ? 0 : i11, (i12 & 8) != 0 ? null : onlineCheckinReserver, (i12 & 16) != 0 ? new W() : w10);
        if (this instanceof o) {
            ((o) this).jj();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public OnlineCheckinGroup(String reservationNumber, int i10, int i11, OnlineCheckinReserver onlineCheckinReserver, W<OnlineCheckinAssignedMember> onlineCheckinAssignedMembers) {
        C4448t.f(reservationNumber, "reservationNumber");
        C4448t.f(onlineCheckinAssignedMembers, "onlineCheckinAssignedMembers");
        if (this instanceof o) {
            ((o) this).jj();
        }
        ed(reservationNumber);
        Sc(i10);
        v8(i11);
        lg(onlineCheckinReserver);
        ha(onlineCheckinAssignedMembers);
    }
}
