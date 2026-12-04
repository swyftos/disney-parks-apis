package jp.tokyodisneyresort.portalapp.domain.data;

import io.realm.AbstractC1490c0;
import io.realm.U2;
import io.realm.W;
import io.realm.internal.o;
import java.util.Date;
import kotlin.Metadata;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.t;
import p050r6.c;

/* JADX INFO: compiled from: PartyGroup.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0014\b\u0096\b\u0018\u00002\u00020\u0001B+\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\"\u0010\u0003\u001a\u00020\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\f\"\u0004\b\u0018\u0010\u0019R\"\u0010\u0005\u001a\u00020\u00048\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR(\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%¨\u0006&"}, d2 = {"Ljp/tokyodisneyresort/portalapp/domain/data/PartyGroup;", "Lio/realm/c0;", "", "groupUuid", "Ljava/util/Date;", "date", "Lio/realm/W;", "Ljp/tokyodisneyresort/portalapp/domain/data/PartyGroupMember;", "partyGroupMembers", "<init>", "(Ljava/lang/String;Ljava/util/Date;Lio/realm/W;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "an", "setGroupUuid", "(Ljava/lang/String;)V", "b", "Ljava/util/Date;", "Zm", "()Ljava/util/Date;", "setDate", "(Ljava/util/Date;)V", "c", "Lio/realm/W;", "bn", "()Lio/realm/W;", "setPartyGroupMembers", "(Lio/realm/W;)V", "portalapp_v3.12.3_20260917_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public /* data */ class PartyGroup extends AbstractC1490c0 implements U2 {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @c("groupUuid")
    private String groupUuid;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @c("date")
    private Date date;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @c("partyGroupMembers")
    private W<PartyGroupMember> partyGroupMembers;

    /* JADX WARN: Multi-variable type inference failed */
    public PartyGroup() {
        this(null, null, null, 7, null);
        if (this instanceof o) {
            ((o) this).Ki();
        }
    }

    public void M9(String str) {
        this.groupUuid = str;
    }

    /* JADX INFO: renamed from: Mh, reason: from getter */
    public W getPartyGroupMembers() {
        return this.partyGroupMembers;
    }

    public void Pa(W w) {
        this.partyGroupMembers = w;
    }

    /* JADX INFO: renamed from: R1, reason: from getter */
    public Date getDate() {
        return this.date;
    }

    /* JADX INFO: renamed from: R9, reason: from getter */
    public String getGroupUuid() {
        return this.groupUuid;
    }

    public Date Zm() {
        return getDate();
    }

    public String an() {
        return getGroupUuid();
    }

    public W<PartyGroupMember> bn() {
        return getPartyGroupMembers();
    }

    public void d2(Date date) {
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
        return t.a(an(), partyGroup.an()) && t.a(Zm(), partyGroup.Zm()) && t.a(bn(), partyGroup.bn());
    }

    public int hashCode() {
        return (((an().hashCode() * 31) + Zm().hashCode()) * 31) + bn().hashCode();
    }

    public String toString() {
        return "PartyGroup(groupUuid=" + an() + ", date=" + Zm() + ", partyGroupMembers=" + bn() + ")";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ PartyGroup(String str, Date date, W w, int i, k kVar) {
        this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? new Date() : date, (i & 4) != 0 ? new W() : w);
        if (this instanceof o) {
            ((o) this).Ki();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public PartyGroup(String str, Date date, W<PartyGroupMember> w) {
        t.f(str, "groupUuid");
        t.f(date, "date");
        t.f(w, "partyGroupMembers");
        if (this instanceof o) {
            ((o) this).Ki();
        }
        M9(str);
        d2(date);
        Pa(w);
    }
}
