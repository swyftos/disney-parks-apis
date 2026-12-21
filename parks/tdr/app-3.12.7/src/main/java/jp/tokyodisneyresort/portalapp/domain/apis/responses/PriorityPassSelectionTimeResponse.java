package jp.tokyodisneyresort.portalapp.domain.apis.responses;

import io.realm.AbstractC3465c0;
import io.realm.InterfaceC3466c1;
import io.realm.W;
import io.realm.internal.o;
import jp.tokyodisneyresort.portalapp.domain.data.PriorityPassSelectionTime;
import jp.tokyodisneyresort.portalapp.domain.realm.primitives.RealmString;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;
import p177n6.c;

/* JADX INFO: compiled from: PriorityPassSelectionTimeResponse.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\b\u0096\b\u0018\u00002\u00020\u0001B'\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fHÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R(\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R(\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u0015\u001a\u0004\b\u001b\u0010\u0017\"\u0004\b\u001c\u0010\u0019¨\u0006\u001d"}, d2 = {"Ljp/tokyodisneyresort/portalapp/domain/apis/responses/PriorityPassSelectionTimeResponse;", "Lio/realm/c0;", "Lio/realm/W;", "Ljp/tokyodisneyresort/portalapp/domain/data/PriorityPassSelectionTime;", "ticketsSelectionTime", "Ljp/tokyodisneyresort/portalapp/domain/realm/primitives/RealmString;", "restrictedTicketNoList", "<init>", "(Lio/realm/W;Lio/realm/W;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Lio/realm/W;", "Gn", "()Lio/realm/W;", "setTicketsSelectionTime", "(Lio/realm/W;)V", "b", "Fn", "setRestrictedTicketNoList", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public /* data */ class PriorityPassSelectionTimeResponse extends AbstractC3465c0 implements InterfaceC3466c1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @c("ticketsSelectionTime")
    private W<PriorityPassSelectionTime> ticketsSelectionTime;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @c("restrictedTicketNoList")
    private W<RealmString> restrictedTicketNoList;

    /* JADX WARN: Multi-variable type inference failed */
    public PriorityPassSelectionTimeResponse() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
        if (this instanceof o) {
            ((o) this).jj();
        }
    }

    /* JADX INFO: renamed from: B1, reason: from getter */
    public W getTicketsSelectionTime() {
        return this.ticketsSelectionTime;
    }

    public W<RealmString> Fn() {
        return getRestrictedTicketNoList();
    }

    public W<PriorityPassSelectionTime> Gn() {
        return getTicketsSelectionTime();
    }

    public void de(W w10) {
        this.restrictedTicketNoList = w10;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PriorityPassSelectionTimeResponse)) {
            return false;
        }
        PriorityPassSelectionTimeResponse priorityPassSelectionTimeResponse = (PriorityPassSelectionTimeResponse) other;
        return C4448t.a(Gn(), priorityPassSelectionTimeResponse.Gn()) && C4448t.a(Fn(), priorityPassSelectionTimeResponse.Fn());
    }

    public int hashCode() {
        return (Gn().hashCode() * 31) + Fn().hashCode();
    }

    public String toString() {
        return "PriorityPassSelectionTimeResponse(ticketsSelectionTime=" + Gn() + ", restrictedTicketNoList=" + Fn() + ")";
    }

    public void w1(W w10) {
        this.ticketsSelectionTime = w10;
    }

    /* JADX INFO: renamed from: x8, reason: from getter */
    public W getRestrictedTicketNoList() {
        return this.restrictedTicketNoList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ PriorityPassSelectionTimeResponse(W w10, W w11, int i10, C4440k c4440k) {
        this((i10 & 1) != 0 ? new W() : w10, (i10 & 2) != 0 ? new W() : w11);
        if (this instanceof o) {
            ((o) this).jj();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public PriorityPassSelectionTimeResponse(W<PriorityPassSelectionTime> ticketsSelectionTime, W<RealmString> restrictedTicketNoList) {
        C4448t.f(ticketsSelectionTime, "ticketsSelectionTime");
        C4448t.f(restrictedTicketNoList, "restrictedTicketNoList");
        if (this instanceof o) {
            ((o) this).jj();
        }
        w1(ticketsSelectionTime);
        de(restrictedTicketNoList);
    }
}
