package jp.tokyodisneyresort.portalapp.domain.apis.responses;

import io.realm.A0;
import io.realm.AbstractC1490c0;
import io.realm.W;
import io.realm.internal.o;
import jp.tokyodisneyresort.portalapp.domain.data.FutureMultiAssignUser;
import jp.tokyodisneyresort.portalapp.domain.data.FutureMultiAssignableGroup;
import jp.tokyodisneyresort.portalapp.domain.data.FutureMultiAssignedMember;
import kotlin.Metadata;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.t;
import p050r6.c;

/* JADX INFO: compiled from: FutureMultiAssignResponse.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u001a\b\u0096\b\u0018\u00002\u00020\u0001B9\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\"\u0010\u0003\u001a\u00020\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u000e\"\u0004\b\u001a\u0010\u001bR$\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R$\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R(\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b8\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-¨\u0006."}, d2 = {"Ljp/tokyodisneyresort/portalapp/domain/apis/responses/FutureMultiAssignResponse;", "Lio/realm/c0;", "", "ticketNo", "Ljp/tokyodisneyresort/portalapp/domain/data/FutureMultiAssignUser;", "user", "Ljp/tokyodisneyresort/portalapp/domain/data/FutureMultiAssignedMember;", "assignedMember", "Lio/realm/W;", "Ljp/tokyodisneyresort/portalapp/domain/data/FutureMultiAssignableGroup;", "groups", "<init>", "(Ljava/lang/String;Ljp/tokyodisneyresort/portalapp/domain/data/FutureMultiAssignUser;Ljp/tokyodisneyresort/portalapp/domain/data/FutureMultiAssignedMember;Lio/realm/W;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "eh", "setTicketNo", "(Ljava/lang/String;)V", "b", "Ljp/tokyodisneyresort/portalapp/domain/data/FutureMultiAssignUser;", "bn", "()Ljp/tokyodisneyresort/portalapp/domain/data/FutureMultiAssignUser;", "setUser", "(Ljp/tokyodisneyresort/portalapp/domain/data/FutureMultiAssignUser;)V", "c", "Ljp/tokyodisneyresort/portalapp/domain/data/FutureMultiAssignedMember;", "Zm", "()Ljp/tokyodisneyresort/portalapp/domain/data/FutureMultiAssignedMember;", "setAssignedMember", "(Ljp/tokyodisneyresort/portalapp/domain/data/FutureMultiAssignedMember;)V", "d", "Lio/realm/W;", "an", "()Lio/realm/W;", "setGroups", "(Lio/realm/W;)V", "portalapp_v3.12.3_20260917_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public /* data */ class FutureMultiAssignResponse extends AbstractC1490c0 implements A0 {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @c("ticketNo")
    private String ticketNo;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @c("user")
    private FutureMultiAssignUser user;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @c("assignedMember")
    private FutureMultiAssignedMember assignedMember;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @c("groups")
    private W<FutureMultiAssignableGroup> groups;

    /* JADX WARN: Multi-variable type inference failed */
    public FutureMultiAssignResponse() {
        this(null, null, null, null, 15, null);
        if (this instanceof o) {
            ((o) this).Ki();
        }
    }

    public void Dg(FutureMultiAssignUser futureMultiAssignUser) {
        this.user = futureMultiAssignUser;
    }

    public void H(String str) {
        this.ticketNo = str;
    }

    /* JADX INFO: renamed from: H7, reason: from getter */
    public FutureMultiAssignUser getUser() {
        return this.user;
    }

    /* JADX INFO: renamed from: K, reason: from getter */
    public String getTicketNo() {
        return this.ticketNo;
    }

    public void K3(W w) {
        this.groups = w;
    }

    public FutureMultiAssignedMember Zm() {
        return getAssignedMember();
    }

    /* JADX INFO: renamed from: a9, reason: from getter */
    public FutureMultiAssignedMember getAssignedMember() {
        return this.assignedMember;
    }

    public W<FutureMultiAssignableGroup> an() {
        return getGroups();
    }

    public FutureMultiAssignUser bn() {
        return getUser();
    }

    /* JADX INFO: renamed from: d4, reason: from getter */
    public W getGroups() {
        return this.groups;
    }

    public String eh() {
        return getTicketNo();
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FutureMultiAssignResponse)) {
            return false;
        }
        FutureMultiAssignResponse futureMultiAssignResponse = (FutureMultiAssignResponse) other;
        return t.a(eh(), futureMultiAssignResponse.eh()) && t.a(bn(), futureMultiAssignResponse.bn()) && t.a(Zm(), futureMultiAssignResponse.Zm()) && t.a(an(), futureMultiAssignResponse.an());
    }

    public void fg(FutureMultiAssignedMember futureMultiAssignedMember) {
        this.assignedMember = futureMultiAssignedMember;
    }

    public int hashCode() {
        return (((((eh().hashCode() * 31) + (bn() == null ? 0 : bn().hashCode())) * 31) + (Zm() != null ? Zm().hashCode() : 0)) * 31) + an().hashCode();
    }

    public String toString() {
        return "FutureMultiAssignResponse(ticketNo=" + eh() + ", user=" + bn() + ", assignedMember=" + Zm() + ", groups=" + an() + ")";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ FutureMultiAssignResponse(String str, FutureMultiAssignUser futureMultiAssignUser, FutureMultiAssignedMember futureMultiAssignedMember, W w, int i, k kVar) {
        this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? null : futureMultiAssignUser, (i & 4) != 0 ? null : futureMultiAssignedMember, (i & 8) != 0 ? new W() : w);
        if (this instanceof o) {
            ((o) this).Ki();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public FutureMultiAssignResponse(String str, FutureMultiAssignUser futureMultiAssignUser, FutureMultiAssignedMember futureMultiAssignedMember, W<FutureMultiAssignableGroup> w) {
        t.f(str, "ticketNo");
        t.f(w, "groups");
        if (this instanceof o) {
            ((o) this).Ki();
        }
        H(str);
        Dg(futureMultiAssignUser);
        fg(futureMultiAssignedMember);
        K3(w);
    }
}
