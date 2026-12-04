package jp.tokyodisneyresort.portalapp.domain.apis.responses;

import io.realm.AbstractC1490c0;
import io.realm.InterfaceC1491c1;
import io.realm.W;
import io.realm.internal.o;
import jp.tokyodisneyresort.portalapp.domain.data.PriorityPassSelectionTime;
import jp.tokyodisneyresort.portalapp.domain.realm.primitives.RealmString;
import kotlin.Metadata;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.t;
import p050r6.c;

/* JADX INFO: compiled from: PriorityPassSelectionTimeResponse.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\b\u0096\b\u0018\u00002\u00020\u0001B'\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fHÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R(\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R(\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u0015\u001a\u0004\b\u001b\u0010\u0017\"\u0004\b\u001c\u0010\u0019¨\u0006\u001d"}, d2 = {"Ljp/tokyodisneyresort/portalapp/domain/apis/responses/PriorityPassSelectionTimeResponse;", "Lio/realm/c0;", "Lio/realm/W;", "Ljp/tokyodisneyresort/portalapp/domain/data/PriorityPassSelectionTime;", "ticketsSelectionTime", "Ljp/tokyodisneyresort/portalapp/domain/realm/primitives/RealmString;", "restrictedTicketNoList", "<init>", "(Lio/realm/W;Lio/realm/W;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Lio/realm/W;", "an", "()Lio/realm/W;", "setTicketsSelectionTime", "(Lio/realm/W;)V", "b", "Zm", "setRestrictedTicketNoList", "portalapp_v3.12.3_20260917_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public /* data */ class PriorityPassSelectionTimeResponse extends AbstractC1490c0 implements InterfaceC1491c1 {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @c("ticketsSelectionTime")
    private W<PriorityPassSelectionTime> ticketsSelectionTime;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @c("restrictedTicketNoList")
    private W<RealmString> restrictedTicketNoList;

    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Multi-variable type inference failed */
    public PriorityPassSelectionTimeResponse() {
        W w = null;
        this(w, w, 3, w);
        if (this instanceof o) {
            ((o) this).Ki();
        }
    }

    /* JADX INFO: renamed from: A1, reason: from getter */
    public W getTicketsSelectionTime() {
        return this.ticketsSelectionTime;
    }

    public void Pd(W w) {
        this.restrictedTicketNoList = w;
    }

    public W<RealmString> Zm() {
        return getRestrictedTicketNoList();
    }

    public W<PriorityPassSelectionTime> an() {
        return getTicketsSelectionTime();
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PriorityPassSelectionTimeResponse)) {
            return false;
        }
        PriorityPassSelectionTimeResponse priorityPassSelectionTimeResponse = (PriorityPassSelectionTimeResponse) other;
        return t.a(an(), priorityPassSelectionTimeResponse.an()) && t.a(Zm(), priorityPassSelectionTimeResponse.Zm());
    }

    public int hashCode() {
        return (an().hashCode() * 31) + Zm().hashCode();
    }

    /* JADX INFO: renamed from: t8, reason: from getter */
    public W getRestrictedTicketNoList() {
        return this.restrictedTicketNoList;
    }

    public String toString() {
        return "PriorityPassSelectionTimeResponse(ticketsSelectionTime=" + an() + ", restrictedTicketNoList=" + Zm() + ")";
    }

    public void w1(W w) {
        this.ticketsSelectionTime = w;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ PriorityPassSelectionTimeResponse(W w, W w2, int i, k kVar) {
        this((i & 1) != 0 ? new W() : w, (i & 2) != 0 ? new W() : w2);
        if (this instanceof o) {
            ((o) this).Ki();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public PriorityPassSelectionTimeResponse(W<PriorityPassSelectionTime> w, W<RealmString> w2) {
        t.f(w, "ticketsSelectionTime");
        t.f(w2, "restrictedTicketNoList");
        if (this instanceof o) {
            ((o) this).Ki();
        }
        w1(w);
        Pd(w2);
    }
}
