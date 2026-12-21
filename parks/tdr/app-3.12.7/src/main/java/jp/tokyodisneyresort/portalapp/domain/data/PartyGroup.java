package jp.tokyodisneyresort.portalapp.domain.data;

import io.realm.AbstractC3465c0;
import io.realm.W;
import io.realm.Y2;
import io.realm.internal.o;
import java.util.Date;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;
import p177n6.c;

/* JADX INFO: compiled from: PartyGroup.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0014\b\u0096\b\u0018\u00002\u00020\u0001B+\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\"\u0010\u0003\u001a\u00020\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\f\"\u0004\b\u0018\u0010\u0019R\"\u0010\u0005\u001a\u00020\u00048\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR(\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%¨\u0006&"}, d2 = {"Ljp/tokyodisneyresort/portalapp/domain/data/PartyGroup;", "Lio/realm/c0;", "", "groupUuid", "Ljava/util/Date;", "date", "Lio/realm/W;", "Ljp/tokyodisneyresort/portalapp/domain/data/PartyGroupMember;", "partyGroupMembers", "<init>", "(Ljava/lang/String;Ljava/util/Date;Lio/realm/W;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "Gn", "setGroupUuid", "(Ljava/lang/String;)V", "b", "Ljava/util/Date;", "Fn", "()Ljava/util/Date;", "setDate", "(Ljava/util/Date;)V", "c", "Lio/realm/W;", "Hn", "()Lio/realm/W;", "setPartyGroupMembers", "(Lio/realm/W;)V", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public /* data */ class PartyGroup extends AbstractC3465c0 implements Y2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @c("groupUuid")
    private String groupUuid;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @c("date")
    private Date date;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @c("partyGroupMembers")
    private W<PartyGroupMember> partyGroupMembers;

    /* JADX WARN: Multi-variable type inference failed */
    public PartyGroup() {
        this(null, null, null, 7, null);
        if (this instanceof o) {
            ((o) this).jj();
        }
    }

    public Date Fn() {
        return getDate();
    }

    public String Gn() {
        return getGroupUuid();
    }

    public W<PartyGroupMember> Hn() {
        return getPartyGroupMembers();
    }

    /* JADX INFO: renamed from: T1, reason: from getter */
    public Date getDate() {
        return this.date;
    }

    public void T9(String str) {
        this.groupUuid = str;
    }

    /* JADX INFO: renamed from: Y9, reason: from getter */
    public String getGroupUuid() {
        return this.groupUuid;
    }

    public void Za(W w10) {
        this.partyGroupMembers = w10;
    }

    public void e2(Date date) {
        this.date = date;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PartyGroup)) {
            return false;
        }
        PartyGroup partyGroup = (PartyGroup) other;
        return C4448t.a(Gn(), partyGroup.Gn()) && C4448t.a(Fn(), partyGroup.Fn()) && C4448t.a(Hn(), partyGroup.Hn());
    }

    public int hashCode() {
        return (((Gn().hashCode() * 31) + Fn().hashCode()) * 31) + Hn().hashCode();
    }

    /* JADX INFO: renamed from: ii, reason: from getter */
    public W getPartyGroupMembers() {
        return this.partyGroupMembers;
    }

    public String toString() {
        return "PartyGroup(groupUuid=" + Gn() + ", date=" + Fn() + ", partyGroupMembers=" + Hn() + ")";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ PartyGroup(String str, Date date, W w10, int i10, C4440k c4440k) {
        this((i10 & 1) != 0 ? "" : str, (i10 & 2) != 0 ? new Date() : date, (i10 & 4) != 0 ? new W() : w10);
        if (this instanceof o) {
            ((o) this).jj();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public PartyGroup(String groupUuid, Date date, W<PartyGroupMember> partyGroupMembers) {
        C4448t.f(groupUuid, "groupUuid");
        C4448t.f(date, "date");
        C4448t.f(partyGroupMembers, "partyGroupMembers");
        if (this instanceof o) {
            ((o) this).jj();
        }
        T9(groupUuid);
        e2(date);
        Za(partyGroupMembers);
    }
}
