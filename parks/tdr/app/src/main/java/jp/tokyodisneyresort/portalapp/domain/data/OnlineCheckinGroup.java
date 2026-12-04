package jp.tokyodisneyresort.portalapp.domain.data;

import io.realm.AbstractC1490c0;
import io.realm.L2;
import io.realm.W;
import io.realm.internal.o;
import kotlin.Metadata;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.t;
import p050r6.c;

/* JADX INFO: compiled from: OnlineCheckinGroup.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u001c\b\u0096\b\u0018\u00002\u00020\u0001BA\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0004\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\"\u0010\u0003\u001a\u00020\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u000f\"\u0004\b\u001a\u0010\u001bR\"\u0010\u0005\u001a\u00020\u00048\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u0011\"\u0004\b\u001f\u0010 R\"\u0010\u0006\u001a\u00020\u00048\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b!\u0010\u001d\u001a\u0004\b\"\u0010\u0011\"\u0004\b#\u0010 R$\u0010\b\u001a\u0004\u0018\u00010\u00078\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R(\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t8\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/¨\u00060"}, d2 = {"Ljp/tokyodisneyresort/portalapp/domain/data/OnlineCheckinGroup;", "Lio/realm/c0;", "", "reservationNumber", "", "roomSequenceNumber", "maxAssignCount", "Ljp/tokyodisneyresort/portalapp/domain/data/OnlineCheckinReserver;", "reserver", "Lio/realm/W;", "Ljp/tokyodisneyresort/portalapp/domain/data/OnlineCheckinAssignedMember;", "onlineCheckinAssignedMembers", "<init>", "(Ljava/lang/String;IILjp/tokyodisneyresort/portalapp/domain/data/OnlineCheckinReserver;Lio/realm/W;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "bn", "setReservationNumber", "(Ljava/lang/String;)V", "b", "I", "dn", "setRoomSequenceNumber", "(I)V", "c", "Zm", "setMaxAssignCount", "d", "Ljp/tokyodisneyresort/portalapp/domain/data/OnlineCheckinReserver;", "cn", "()Ljp/tokyodisneyresort/portalapp/domain/data/OnlineCheckinReserver;", "setReserver", "(Ljp/tokyodisneyresort/portalapp/domain/data/OnlineCheckinReserver;)V", "e", "Lio/realm/W;", "an", "()Lio/realm/W;", "setOnlineCheckinAssignedMembers", "(Lio/realm/W;)V", "portalapp_v3.12.3_20260917_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public /* data */ class OnlineCheckinGroup extends AbstractC1490c0 implements L2 {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @c("reservationNumber")
    private String reservationNumber;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @c("roomSequenceNumber")
    private int roomSequenceNumber;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @c("maxAssignCount")
    private int maxAssignCount;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @c("reserver")
    private OnlineCheckinReserver reserver;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @c("onlineCheckinAssignedMembers")
    private W<OnlineCheckinAssignedMember> onlineCheckinAssignedMembers;

    /* JADX WARN: Multi-variable type inference failed */
    public OnlineCheckinGroup() {
        this(null, 0, 0, null, null, 31, null);
        if (this instanceof o) {
            ((o) this).Ki();
        }
    }

    public void Fc(int i) {
        this.roomSequenceNumber = i;
    }

    /* JADX INFO: renamed from: J8, reason: from getter */
    public W getOnlineCheckinAssignedMembers() {
        return this.onlineCheckinAssignedMembers;
    }

    /* JADX INFO: renamed from: Mg, reason: from getter */
    public int getRoomSequenceNumber() {
        return this.roomSequenceNumber;
    }

    public void Rc(String str) {
        this.reservationNumber = str;
    }

    /* JADX INFO: renamed from: T6, reason: from getter */
    public int getMaxAssignCount() {
        return this.maxAssignCount;
    }

    public void Uf(OnlineCheckinReserver onlineCheckinReserver) {
        this.reserver = onlineCheckinReserver;
    }

    /* JADX INFO: renamed from: Xi, reason: from getter */
    public OnlineCheckinReserver getReserver() {
        return this.reserver;
    }

    public int Zm() {
        return getMaxAssignCount();
    }

    public void aa(W w) {
        this.onlineCheckinAssignedMembers = w;
    }

    public W<OnlineCheckinAssignedMember> an() {
        return getOnlineCheckinAssignedMembers();
    }

    public String bn() {
        return getReservationNumber();
    }

    public OnlineCheckinReserver cn() {
        return getReserver();
    }

    public int dn() {
        return getRoomSequenceNumber();
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OnlineCheckinGroup)) {
            return false;
        }
        OnlineCheckinGroup onlineCheckinGroup = (OnlineCheckinGroup) other;
        return t.a(bn(), onlineCheckinGroup.bn()) && dn() == onlineCheckinGroup.dn() && Zm() == onlineCheckinGroup.Zm() && t.a(cn(), onlineCheckinGroup.cn()) && t.a(an(), onlineCheckinGroup.an());
    }

    public int hashCode() {
        return (((((((bn().hashCode() * 31) + Integer.hashCode(dn())) * 31) + Integer.hashCode(Zm())) * 31) + (cn() == null ? 0 : cn().hashCode())) * 31) + an().hashCode();
    }

    public void r8(int i) {
        this.maxAssignCount = i;
    }

    public String toString() {
        return "OnlineCheckinGroup(reservationNumber=" + bn() + ", roomSequenceNumber=" + dn() + ", maxAssignCount=" + Zm() + ", reserver=" + cn() + ", onlineCheckinAssignedMembers=" + an() + ")";
    }

    /* JADX INFO: renamed from: xh, reason: from getter */
    public String getReservationNumber() {
        return this.reservationNumber;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ OnlineCheckinGroup(String str, int i, int i2, OnlineCheckinReserver onlineCheckinReserver, W w, int i3, k kVar) {
        this((i3 & 1) != 0 ? "" : str, (i3 & 2) != 0 ? 0 : i, (i3 & 4) != 0 ? 0 : i2, (i3 & 8) != 0 ? null : onlineCheckinReserver, (i3 & 16) != 0 ? new W() : w);
        if (this instanceof o) {
            ((o) this).Ki();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public OnlineCheckinGroup(String str, int i, int i2, OnlineCheckinReserver onlineCheckinReserver, W<OnlineCheckinAssignedMember> w) {
        t.f(str, "reservationNumber");
        t.f(w, "onlineCheckinAssignedMembers");
        if (this instanceof o) {
            ((o) this).Ki();
        }
        Rc(str);
        Fc(i);
        r8(i2);
        Uf(onlineCheckinReserver);
        aa(w);
    }
}
