package p088g8;

import L7.EnumC1451l;
import L7.N;
import android.content.Context;
import java.util.Date;
import jp.tokyodisneyresort.portalapp.R$string;
import jp.tokyodisneyresort.portalapp.domain.data.PremierAccessSelectionTime;
import jp.tokyodisneyresort.portalapp.domain.data.TicketGroupTicketV3;
import jp.tokyodisneyresort.portalapp.utils.O;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4448t;
import p205p8.InterfaceC4805a;

/* JADX INFO: renamed from: g8.n, reason: from toString */
/* JADX INFO: compiled from: PremierAccessTicket.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0014\b\u0086\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bB\u001b\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\n\u0010\u000eJ\u0019\u0010\u0011\u001a\u00020\u00042\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0019\u0010\u0016\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0019\u0010\u001a\u001a\u00020\u00042\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0016¢\u0006\u0004\b\u001a\u0010\u0012J\u0010\u0010\u001b\u001a\u00020\u0015HÖ\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001e\u001a\u00020\u001dHÖ\u0001¢\u0006\u0004\b\u001e\u0010\u001fJ\u001a\u0010\"\u001a\u00020\u00042\b\u0010!\u001a\u0004\u0018\u00010 HÖ\u0003¢\u0006\u0004\b\"\u0010#R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010)R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0011\u0010*\u001a\u0004\b$\u0010+R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/R\u001a\u00101\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0016\u0010)\u001a\u0004\b(\u00100R\u001c\u00103\u001a\u0004\u0018\u00010\u00158\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0018\u00102\u001a\u0004\b,\u0010\u001c¨\u00064"}, d2 = {"Lg8/n;", "Lp8/a;", "Ljp/tokyodisneyresort/portalapp/domain/data/TicketGroupTicketV3;", "ticket", "", "canIssue", "Ljava/util/Date;", "nextSelectionDate", "LL7/l;", "facilityCategory", "<init>", "(Ljp/tokyodisneyresort/portalapp/domain/data/TicketGroupTicketV3;ZLjava/util/Date;LL7/l;)V", "Ljp/tokyodisneyresort/portalapp/domain/data/PremierAccessSelectionTime;", "premierAccessNextSelectionTime", "(Ljp/tokyodisneyresort/portalapp/domain/data/TicketGroupTicketV3;Ljp/tokyodisneyresort/portalapp/domain/data/PremierAccessSelectionTime;)V", "LL7/N;", "parkType", "c", "(LL7/N;)Z", "Landroid/content/Context;", "context", "", "e", "(Landroid/content/Context;)Ljava/lang/String;", "f", "()Ljava/lang/Boolean;", "i", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Ljp/tokyodisneyresort/portalapp/domain/data/TicketGroupTicketV3;", "g", "()Ljp/tokyodisneyresort/portalapp/domain/data/TicketGroupTicketV3;", "b", "Z", "Ljava/util/Date;", "()Ljava/util/Date;", "d", "LL7/l;", "h", "()LL7/l;", "()Z", "isDisplayNextSelectionTime", "Ljava/lang/String;", "notIssueReasonText", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class PremierAccessTicket implements InterfaceC4805a {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    private final TicketGroupTicketV3 ticket;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    private final boolean canIssue;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
    private final Date nextSelectionDate;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata and from toString */
    private final EnumC1451l facilityCategory;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final boolean isDisplayNextSelectionTime;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final String notIssueReasonText;

    public PremierAccessTicket(TicketGroupTicketV3 ticket, boolean z10, Date date, EnumC1451l enumC1451l) {
        C4448t.f(ticket, "ticket");
        this.ticket = ticket;
        this.canIssue = z10;
        this.nextSelectionDate = date;
        this.facilityCategory = enumC1451l;
        this.isDisplayNextSelectionTime = !z10;
    }

    @Override // p205p8.InterfaceC4805a
    /* JADX INFO: renamed from: a, reason: from getter */
    public Date getNextSelectionDate() {
        return this.nextSelectionDate;
    }

    @Override // p205p8.InterfaceC4805a
    /* JADX INFO: renamed from: b, reason: from getter */
    public boolean getIsDisplayNextSelectionTime() {
        return this.isDisplayNextSelectionTime;
    }

    @Override // p205p8.InterfaceC4805a
    public boolean c(N parkType) {
        return false;
    }

    @Override // p205p8.InterfaceC4805a
    /* JADX INFO: renamed from: d, reason: from getter */
    public String getNotIssueReasonText() {
        return this.notIssueReasonText;
    }

    @Override // p205p8.InterfaceC4805a
    public String e(Context context) {
        C4448t.f(context, "context");
        Date nextSelectionDate = getNextSelectionDate();
        if (nextSelectionDate == null) {
            return null;
        }
        int i10 = R$string.label_premier_access_select_ticket_next_selection;
        String string = context.getString(R$string.label_premier_access_ticket_next_selection_time);
        C4448t.e(string, "getString(...)");
        return context.getString(i10, O.a(nextSelectionDate, string));
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PremierAccessTicket)) {
            return false;
        }
        PremierAccessTicket premierAccessTicket = (PremierAccessTicket) other;
        return C4448t.a(this.ticket, premierAccessTicket.ticket) && this.canIssue == premierAccessTicket.canIssue && C4448t.a(this.nextSelectionDate, premierAccessTicket.nextSelectionDate) && this.facilityCategory == premierAccessTicket.facilityCategory;
    }

    @Override // p205p8.InterfaceC4805a
    public Boolean f() {
        return Boolean.FALSE;
    }

    @Override // p205p8.InterfaceC4805a
    /* JADX INFO: renamed from: g, reason: from getter */
    public TicketGroupTicketV3 getTicket() {
        return this.ticket;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final EnumC1451l getFacilityCategory() {
        return this.facilityCategory;
    }

    public int hashCode() {
        int iHashCode = ((this.ticket.hashCode() * 31) + Boolean.hashCode(this.canIssue)) * 31;
        Date date = this.nextSelectionDate;
        int iHashCode2 = (iHashCode + (date == null ? 0 : date.hashCode())) * 31;
        EnumC1451l enumC1451l = this.facilityCategory;
        return iHashCode2 + (enumC1451l != null ? enumC1451l.hashCode() : 0);
    }

    public boolean i(N parkType) {
        return this.canIssue;
    }

    public String toString() {
        return "PremierAccessTicket(ticket=" + this.ticket + ", canIssue=" + this.canIssue + ", nextSelectionDate=" + this.nextSelectionDate + ", facilityCategory=" + this.facilityCategory + ")";
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PremierAccessTicket(TicketGroupTicketV3 ticket, PremierAccessSelectionTime premierAccessSelectionTime) {
        this(ticket, premierAccessSelectionTime != null ? premierAccessSelectionTime.Gn() : true, premierAccessSelectionTime != null ? premierAccessSelectionTime.G9() : null, premierAccessSelectionTime != null ? premierAccessSelectionTime.a6() : null);
        C4448t.f(ticket, "ticket");
    }
}
