package jp.tokyodisneyresort.portalapp.domain.apis.responses;

import io.realm.A0;
import io.realm.AbstractC3465c0;
import io.realm.W;
import io.realm.internal.o;
import jp.tokyodisneyresort.portalapp.domain.data.FutureMultiAssignUser;
import jp.tokyodisneyresort.portalapp.domain.data.FutureMultiAssignableGroup;
import jp.tokyodisneyresort.portalapp.domain.data.FutureMultiAssignedMember;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;
import p177n6.c;

/* JADX INFO: compiled from: FutureMultiAssignResponse.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u001a\b\u0096\b\u0018\u00002\u00020\u0001B9\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\"\u0010\u0003\u001a\u00020\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u000e\"\u0004\b\u001a\u0010\u001bR$\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R$\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R(\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b8\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-¨\u0006."}, d2 = {"Ljp/tokyodisneyresort/portalapp/domain/apis/responses/FutureMultiAssignResponse;", "Lio/realm/c0;", "", "ticketNo", "Ljp/tokyodisneyresort/portalapp/domain/data/FutureMultiAssignUser;", "user", "Ljp/tokyodisneyresort/portalapp/domain/data/FutureMultiAssignedMember;", "assignedMember", "Lio/realm/W;", "Ljp/tokyodisneyresort/portalapp/domain/data/FutureMultiAssignableGroup;", "groups", "<init>", "(Ljava/lang/String;Ljp/tokyodisneyresort/portalapp/domain/data/FutureMultiAssignUser;Ljp/tokyodisneyresort/portalapp/domain/data/FutureMultiAssignedMember;Lio/realm/W;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "zh", "setTicketNo", "(Ljava/lang/String;)V", "b", "Ljp/tokyodisneyresort/portalapp/domain/data/FutureMultiAssignUser;", "Hn", "()Ljp/tokyodisneyresort/portalapp/domain/data/FutureMultiAssignUser;", "setUser", "(Ljp/tokyodisneyresort/portalapp/domain/data/FutureMultiAssignUser;)V", "c", "Ljp/tokyodisneyresort/portalapp/domain/data/FutureMultiAssignedMember;", "Fn", "()Ljp/tokyodisneyresort/portalapp/domain/data/FutureMultiAssignedMember;", "setAssignedMember", "(Ljp/tokyodisneyresort/portalapp/domain/data/FutureMultiAssignedMember;)V", "d", "Lio/realm/W;", "Gn", "()Lio/realm/W;", "setGroups", "(Lio/realm/W;)V", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public /* data */ class FutureMultiAssignResponse extends AbstractC3465c0 implements A0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @c("ticketNo")
    private String ticketNo;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @c("user")
    private FutureMultiAssignUser user;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @c("assignedMember")
    private FutureMultiAssignedMember assignedMember;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    @c("groups")
    private W<FutureMultiAssignableGroup> groups;

    /* JADX WARN: Multi-variable type inference failed */
    public FutureMultiAssignResponse() {
        this(null, null, null, null, 15, null);
        if (this instanceof o) {
            ((o) this).jj();
        }
    }

    public FutureMultiAssignedMember Fn() {
        return getAssignedMember();
    }

    public W<FutureMultiAssignableGroup> Gn() {
        return getGroups();
    }

    public void H(String str) {
        this.ticketNo = str;
    }

    public FutureMultiAssignUser Hn() {
        return getUser();
    }

    /* JADX INFO: renamed from: J7, reason: from getter */
    public FutureMultiAssignUser getUser() {
        return this.user;
    }

    /* JADX INFO: renamed from: K, reason: from getter */
    public String getTicketNo() {
        return this.ticketNo;
    }

    public void K3(W w10) {
        this.groups = w10;
    }

    public void Wg(FutureMultiAssignUser futureMultiAssignUser) {
        this.user = futureMultiAssignUser;
    }

    /* JADX INFO: renamed from: d4, reason: from getter */
    public W getGroups() {
        return this.groups;
    }

    /* JADX INFO: renamed from: e9, reason: from getter */
    public FutureMultiAssignedMember getAssignedMember() {
        return this.assignedMember;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FutureMultiAssignResponse)) {
            return false;
        }
        FutureMultiAssignResponse futureMultiAssignResponse = (FutureMultiAssignResponse) other;
        return C4448t.a(zh(), futureMultiAssignResponse.zh()) && C4448t.a(Hn(), futureMultiAssignResponse.Hn()) && C4448t.a(Fn(), futureMultiAssignResponse.Fn()) && C4448t.a(Gn(), futureMultiAssignResponse.Gn());
    }

    public int hashCode() {
        return (((((zh().hashCode() * 31) + (Hn() == null ? 0 : Hn().hashCode())) * 31) + (Fn() != null ? Fn().hashCode() : 0)) * 31) + Gn().hashCode();
    }

    public String toString() {
        return "FutureMultiAssignResponse(ticketNo=" + zh() + ", user=" + Hn() + ", assignedMember=" + Fn() + ", groups=" + Gn() + ")";
    }

    public void xg(FutureMultiAssignedMember futureMultiAssignedMember) {
        this.assignedMember = futureMultiAssignedMember;
    }

    public String zh() {
        return getTicketNo();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ FutureMultiAssignResponse(String str, FutureMultiAssignUser futureMultiAssignUser, FutureMultiAssignedMember futureMultiAssignedMember, W w10, int i10, C4440k c4440k) {
        this((i10 & 1) != 0 ? "" : str, (i10 & 2) != 0 ? null : futureMultiAssignUser, (i10 & 4) != 0 ? null : futureMultiAssignedMember, (i10 & 8) != 0 ? new W() : w10);
        if (this instanceof o) {
            ((o) this).jj();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public FutureMultiAssignResponse(String ticketNo, FutureMultiAssignUser futureMultiAssignUser, FutureMultiAssignedMember futureMultiAssignedMember, W<FutureMultiAssignableGroup> groups) {
        C4448t.f(ticketNo, "ticketNo");
        C4448t.f(groups, "groups");
        if (this instanceof o) {
            ((o) this).jj();
        }
        H(ticketNo);
        Wg(futureMultiAssignUser);
        xg(futureMultiAssignedMember);
        K3(groups);
    }
}
