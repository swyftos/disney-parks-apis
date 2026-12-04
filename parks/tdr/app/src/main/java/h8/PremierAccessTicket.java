package h8;

import O7.EnumC0719l;
import O7.N;
import android.content.Context;
import java.util.Date;
import jp.tokyodisneyresort.portalapp.R$string;
import jp.tokyodisneyresort.portalapp.domain.data.PremierAccessSelectionTime;
import jp.tokyodisneyresort.portalapp.domain.data.TicketGroupTicketV3;
import jp.tokyodisneyresort.portalapp.utils.M;
import kotlin.Metadata;
import kotlin.jvm.internal.t;

/* JADX INFO: renamed from: h8.n, reason: from toString */
/* JADX INFO: compiled from: PremierAccessTicket.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0014\b\u0086\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bB\u001b\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\n\u0010\u000eJ\u0019\u0010\u0011\u001a\u00020\u00042\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0019\u0010\u0016\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0019\u0010\u001a\u001a\u00020\u00042\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0016¢\u0006\u0004\b\u001a\u0010\u0012J\u0010\u0010\u001b\u001a\u00020\u0015HÖ\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001e\u001a\u00020\u001dHÖ\u0001¢\u0006\u0004\b\u001e\u0010\u001fJ\u001a\u0010\"\u001a\u00020\u00042\b\u0010!\u001a\u0004\u0018\u00010 HÖ\u0003¢\u0006\u0004\b\"\u0010#R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010)R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0011\u0010*\u001a\u0004\b$\u0010+R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/R\u001a\u00101\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0016\u0010)\u001a\u0004\b(\u00100R\u001c\u00103\u001a\u0004\u0018\u00010\u00158\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0018\u00102\u001a\u0004\b,\u0010\u001c¨\u00064"}, d2 = {"Lh8/n;", "Lp8/a;", "Ljp/tokyodisneyresort/portalapp/domain/data/TicketGroupTicketV3;", "ticket", "", "canIssue", "Ljava/util/Date;", "nextSelectionDate", "LO7/l;", "facilityCategory", "<init>", "(Ljp/tokyodisneyresort/portalapp/domain/data/TicketGroupTicketV3;ZLjava/util/Date;LO7/l;)V", "Ljp/tokyodisneyresort/portalapp/domain/data/PremierAccessSelectionTime;", "premierAccessNextSelectionTime", "(Ljp/tokyodisneyresort/portalapp/domain/data/TicketGroupTicketV3;Ljp/tokyodisneyresort/portalapp/domain/data/PremierAccessSelectionTime;)V", "LO7/N;", "parkType", "c", "(LO7/N;)Z", "Landroid/content/Context;", "context", "", "e", "(Landroid/content/Context;)Ljava/lang/String;", "f", "()Ljava/lang/Boolean;", "i", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Ljp/tokyodisneyresort/portalapp/domain/data/TicketGroupTicketV3;", "g", "()Ljp/tokyodisneyresort/portalapp/domain/data/TicketGroupTicketV3;", "b", "Z", "Ljava/util/Date;", "()Ljava/util/Date;", "d", "LO7/l;", "h", "()LO7/l;", "()Z", "isDisplayNextSelectionTime", "Ljava/lang/String;", "notIssueReasonText", "portalapp_v3.12.3_20260917_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class PremierAccessTicket implements p8.a {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    private final TicketGroupTicketV3 ticket;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    private final boolean canIssue;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    private final Date nextSelectionDate;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    private final EnumC0719l facilityCategory;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final boolean isDisplayNextSelectionTime;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final String notIssueReasonText;

    public PremierAccessTicket(TicketGroupTicketV3 ticketGroupTicketV3, boolean z, Date date, EnumC0719l enumC0719l) {
        t.f(ticketGroupTicketV3, "ticket");
        this.ticket = ticketGroupTicketV3;
        this.canIssue = z;
        this.nextSelectionDate = date;
        this.facilityCategory = enumC0719l;
        this.isDisplayNextSelectionTime = !z;
    }

    @Override // p8.a
    /* JADX INFO: renamed from: a, reason: from getter */
    public Date getNextSelectionDate() {
        return this.nextSelectionDate;
    }

    @Override // p8.a
    /* JADX INFO: renamed from: b, reason: from getter */
    public boolean getIsDisplayNextSelectionTime() {
        return this.isDisplayNextSelectionTime;
    }

    @Override // p8.a
    public boolean c(N parkType) {
        return false;
    }

    @Override // p8.a
    /* JADX INFO: renamed from: d, reason: from getter */
    public String getNotIssueReasonText() {
        return this.notIssueReasonText;
    }

    @Override // p8.a
    public String e(Context context) {
        t.f(context, "context");
        Date nextSelectionDate = getNextSelectionDate();
        if (nextSelectionDate == null) {
            return null;
        }
        int i = R$string.label_premier_access_select_ticket_next_selection;
        String string = context.getString(R$string.label_premier_access_ticket_next_selection_time);
        t.e(string, "getString(...)");
        return context.getString(i, M.a(nextSelectionDate, string));
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PremierAccessTicket)) {
            return false;
        }
        PremierAccessTicket premierAccessTicket = (PremierAccessTicket) other;
        return t.a(this.ticket, premierAccessTicket.ticket) && this.canIssue == premierAccessTicket.canIssue && t.a(this.nextSelectionDate, premierAccessTicket.nextSelectionDate) && this.facilityCategory == premierAccessTicket.facilityCategory;
    }

    @Override // p8.a
    public Boolean f() {
        return Boolean.FALSE;
    }

    @Override // p8.a
    /* JADX INFO: renamed from: g, reason: from getter */
    public TicketGroupTicketV3 getTicket() {
        return this.ticket;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final EnumC0719l getFacilityCategory() {
        return this.facilityCategory;
    }

    public int hashCode() {
        int iHashCode = ((this.ticket.hashCode() * 31) + Boolean.hashCode(this.canIssue)) * 31;
        Date date = this.nextSelectionDate;
        int iHashCode2 = (iHashCode + (date == null ? 0 : date.hashCode())) * 31;
        EnumC0719l enumC0719l = this.facilityCategory;
        return iHashCode2 + (enumC0719l != null ? enumC0719l.hashCode() : 0);
    }

    public boolean i(N parkType) {
        return this.canIssue;
    }

    public String toString() {
        return "PremierAccessTicket(ticket=" + this.ticket + ", canIssue=" + this.canIssue + ", nextSelectionDate=" + this.nextSelectionDate + ", facilityCategory=" + this.facilityCategory + ")";
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PremierAccessTicket(TicketGroupTicketV3 ticketGroupTicketV3, PremierAccessSelectionTime premierAccessSelectionTime) {
        this(ticketGroupTicketV3, premierAccessSelectionTime != null ? premierAccessSelectionTime.an() : true, premierAccessSelectionTime != null ? premierAccessSelectionTime.z9() : null, premierAccessSelectionTime != null ? premierAccessSelectionTime.a6() : null);
        t.f(ticketGroupTicketV3, "ticket");
    }
}
