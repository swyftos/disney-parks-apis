package jp.tokyodisneyresort.portalapp.domain.apis.responses;

import io.realm.AbstractC1490c0;
import io.realm.InterfaceC1596r0;
import io.realm.W;
import io.realm.internal.o;
import jp.tokyodisneyresort.portalapp.domain.data.TicketStatus;
import kotlin.Metadata;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.t;
import p050r6.c;

/* JADX INFO: compiled from: EntryRequestOfferPreparationResponse.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0096\b\u0018\u00002\u00020\u0001B!\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\"\u0010\u0003\u001a\u00020\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\n\"\u0004\b\u0016\u0010\u0017R(\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001d¨\u0006\u001e"}, d2 = {"Ljp/tokyodisneyresort/portalapp/domain/apis/responses/EntryRequestOfferPreparationResponse;", "Lio/realm/c0;", "", "offerId", "Lio/realm/W;", "Ljp/tokyodisneyresort/portalapp/domain/data/TicketStatus;", "ticketStatuses", "<init>", "(Ljava/lang/String;Lio/realm/W;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "Zm", "setOfferId", "(Ljava/lang/String;)V", "b", "Lio/realm/W;", "an", "()Lio/realm/W;", "setTicketStatuses", "(Lio/realm/W;)V", "portalapp_v3.12.3_20260917_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public /* data */ class EntryRequestOfferPreparationResponse extends AbstractC1490c0 implements InterfaceC1596r0 {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @c("offerId")
    private String offerId;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @c("ticketStatuses")
    private W<TicketStatus> ticketStatuses;

    /* JADX WARN: Multi-variable type inference failed */
    public EntryRequestOfferPreparationResponse() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
        if (this instanceof o) {
            ((o) this).Ki();
        }
    }

    public void X0(String str) {
        this.offerId = str;
    }

    public String Zm() {
        return getOfferId();
    }

    public W<TicketStatus> an() {
        return getTicketStatuses();
    }

    public void dk(W w) {
        this.ticketStatuses = w;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EntryRequestOfferPreparationResponse)) {
            return false;
        }
        EntryRequestOfferPreparationResponse entryRequestOfferPreparationResponse = (EntryRequestOfferPreparationResponse) other;
        return t.a(Zm(), entryRequestOfferPreparationResponse.Zm()) && t.a(an(), entryRequestOfferPreparationResponse.an());
    }

    public int hashCode() {
        return (Zm().hashCode() * 31) + an().hashCode();
    }

    /* JADX INFO: renamed from: ii, reason: from getter */
    public W getTicketStatuses() {
        return this.ticketStatuses;
    }

    /* JADX INFO: renamed from: p1, reason: from getter */
    public String getOfferId() {
        return this.offerId;
    }

    public String toString() {
        return "EntryRequestOfferPreparationResponse(offerId=" + Zm() + ", ticketStatuses=" + an() + ")";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ EntryRequestOfferPreparationResponse(String str, W w, int i, k kVar) {
        this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? new W() : w);
        if (this instanceof o) {
            ((o) this).Ki();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public EntryRequestOfferPreparationResponse(String str, W<TicketStatus> w) {
        t.f(str, "offerId");
        t.f(w, "ticketStatuses");
        if (this instanceof o) {
            ((o) this).Ki();
        }
        X0(str);
        dk(w);
    }
}
