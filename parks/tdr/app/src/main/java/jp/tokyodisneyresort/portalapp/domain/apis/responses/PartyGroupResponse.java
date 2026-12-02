package jp.tokyodisneyresort.portalapp.domain.apis.responses;

import io.realm.AbstractC1490c0;
import io.realm.L0;
import io.realm.internal.o;
import jp.tokyodisneyresort.portalapp.domain.data.PartyGroup;
import kotlin.Metadata;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.t;
import p050r6.c;

/* JADX INFO: compiled from: PartyGroupResponse.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\b\u0096\b\u0018\u00002\u00020\u0001B\u0013\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0005¨\u0006\u0016"}, d2 = {"Ljp/tokyodisneyresort/portalapp/domain/apis/responses/PartyGroupResponse;", "Lio/realm/c0;", "Ljp/tokyodisneyresort/portalapp/domain/data/PartyGroup;", "partyGroup", "<init>", "(Ljp/tokyodisneyresort/portalapp/domain/data/PartyGroup;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljp/tokyodisneyresort/portalapp/domain/data/PartyGroup;", "Zm", "()Ljp/tokyodisneyresort/portalapp/domain/data/PartyGroup;", "setPartyGroup", "portalapp_v3.12.3_20260917_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public /* data */ class PartyGroupResponse extends AbstractC1490c0 implements L0 {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @c("partyGroup")
    private PartyGroup partyGroup;

    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Multi-variable type inference failed */
    public PartyGroupResponse() {
        PartyGroup partyGroup = null;
        this(partyGroup, 1, partyGroup);
        if (this instanceof o) {
            ((o) this).Ki();
        }
    }

    public void Kk(PartyGroup partyGroup) {
        this.partyGroup = partyGroup;
    }

    /* JADX INFO: renamed from: Ri, reason: from getter */
    public PartyGroup getPartyGroup() {
        return this.partyGroup;
    }

    public PartyGroup Zm() {
        return getPartyGroup();
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof PartyGroupResponse) && t.a(Zm(), ((PartyGroupResponse) other).Zm());
    }

    public int hashCode() {
        if (Zm() == null) {
            return 0;
        }
        return Zm().hashCode();
    }

    public String toString() {
        return "PartyGroupResponse(partyGroup=" + Zm() + ")";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ PartyGroupResponse(PartyGroup partyGroup, int i, k kVar) {
        this((i & 1) != 0 ? null : partyGroup);
        if (this instanceof o) {
            ((o) this).Ki();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public PartyGroupResponse(PartyGroup partyGroup) {
        if (this instanceof o) {
            ((o) this).Ki();
        }
        Kk(partyGroup);
    }
}
