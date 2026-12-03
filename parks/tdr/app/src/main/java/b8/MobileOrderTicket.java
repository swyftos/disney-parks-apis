package b8;

import O7.N;
import android.content.Context;
import java.util.Date;
import jp.tokyodisneyresort.portalapp.domain.data.TicketGroupTicketV3;
import kotlin.Metadata;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.t;

/* JADX INFO: renamed from: b8.j, reason: from toString */
/* JADX INFO: compiled from: MobileOrderTicket.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0014\b\u0086\b\u0018\u00002\u00020\u0001B9\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u000b\u0010\fJ\u0019\u0010\u000f\u001a\u00020\b2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0019\u0010\u0013\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u001a\u001a\u00020\u0019HÖ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u001a\u0010\u001e\u001a\u00020\b2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001cHÖ\u0003¢\u0006\u0004\b\u001e\u0010\u001fR\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b \u0010&R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000f\u0010'\u001a\u0004\b(\u0010\u0018R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+R\u0019\u0010\n\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0013\u0010'\u001a\u0004\b,\u0010\u0018R\u0017\u0010.\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u0015\u0010)\u001a\u0004\b-\u0010+R\u001a\u0010/\u001a\u00020\b8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\"\u0010)\u001a\u0004\b$\u0010+¨\u00060"}, d2 = {"Lb8/j;", "Lp8/a;", "Ljp/tokyodisneyresort/portalapp/domain/data/TicketGroupTicketV3;", "ticket", "Ljava/util/Date;", "nextSelectionDate", "", "notIssueReasonText", "", "orderableFlag", "reasonForNotOrdering", "<init>", "(Ljp/tokyodisneyresort/portalapp/domain/data/TicketGroupTicketV3;Ljava/util/Date;Ljava/lang/String;ZLjava/lang/String;)V", "LO7/N;", "parkType", "c", "(LO7/N;)Z", "Landroid/content/Context;", "context", "e", "(Landroid/content/Context;)Ljava/lang/String;", "f", "()Ljava/lang/Boolean;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Ljp/tokyodisneyresort/portalapp/domain/data/TicketGroupTicketV3;", "g", "()Ljp/tokyodisneyresort/portalapp/domain/data/TicketGroupTicketV3;", "b", "Ljava/util/Date;", "()Ljava/util/Date;", "Ljava/lang/String;", "d", "Z", "getOrderableFlag", "()Z", "getReasonForNotOrdering", "h", "canIssue", "isDisplayNextSelectionTime", "portalapp_v3.12.3_20260917_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class MobileOrderTicket implements p8.a {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    private final TicketGroupTicketV3 ticket;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    private final Date nextSelectionDate;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    private final String notIssueReasonText;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    private final boolean orderableFlag;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    private final String reasonForNotOrdering;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final boolean canIssue;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private final boolean isDisplayNextSelectionTime;

    public MobileOrderTicket(TicketGroupTicketV3 ticketGroupTicketV3, Date date, String str, boolean z, String str2) {
        t.f(ticketGroupTicketV3, "ticket");
        this.ticket = ticketGroupTicketV3;
        this.nextSelectionDate = date;
        this.notIssueReasonText = str;
        this.orderableFlag = z;
        this.reasonForNotOrdering = str2;
        this.canIssue = z;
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
        return this.reasonForNotOrdering;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MobileOrderTicket)) {
            return false;
        }
        MobileOrderTicket mobileOrderTicket = (MobileOrderTicket) other;
        return t.a(this.ticket, mobileOrderTicket.ticket) && t.a(this.nextSelectionDate, mobileOrderTicket.nextSelectionDate) && t.a(this.notIssueReasonText, mobileOrderTicket.notIssueReasonText) && this.orderableFlag == mobileOrderTicket.orderableFlag && t.a(this.reasonForNotOrdering, mobileOrderTicket.reasonForNotOrdering);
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
    public final boolean getCanIssue() {
        return this.canIssue;
    }

    public int hashCode() {
        int iHashCode = this.ticket.hashCode() * 31;
        Date date = this.nextSelectionDate;
        int iHashCode2 = (iHashCode + (date == null ? 0 : date.hashCode())) * 31;
        String str = this.notIssueReasonText;
        int iHashCode3 = (((iHashCode2 + (str == null ? 0 : str.hashCode())) * 31) + Boolean.hashCode(this.orderableFlag)) * 31;
        String str2 = this.reasonForNotOrdering;
        return iHashCode3 + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        return "MobileOrderTicket(ticket=" + this.ticket + ", nextSelectionDate=" + this.nextSelectionDate + ", notIssueReasonText=" + this.notIssueReasonText + ", orderableFlag=" + this.orderableFlag + ", reasonForNotOrdering=" + this.reasonForNotOrdering + ")";
    }

    public /* synthetic */ MobileOrderTicket(TicketGroupTicketV3 ticketGroupTicketV3, Date date, String str, boolean z, String str2, int i, k kVar) {
        this(ticketGroupTicketV3, (i & 2) != 0 ? null : date, (i & 4) != 0 ? null : str, z, str2);
    }
}
