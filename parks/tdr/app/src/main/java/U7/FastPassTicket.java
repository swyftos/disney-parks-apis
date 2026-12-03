package U7;

import O7.N;
import android.content.Context;
import java.util.Date;
import jp.tokyodisneyresort.portalapp.R$string;
import jp.tokyodisneyresort.portalapp.domain.data.SbpAttractionSelectionTime;
import jp.tokyodisneyresort.portalapp.domain.data.StandbyPassSelectionTime;
import jp.tokyodisneyresort.portalapp.domain.data.TicketGroupTicketV3;
import jp.tokyodisneyresort.portalapp.utils.M;
import kotlin.Metadata;

/* JADX INFO: renamed from: U7.r, reason: from toString */
/* JADX INFO: compiled from: FastPassTicket.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\n\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0019\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0019\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0019\u0010\u0016\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\u0016\u0010\u000eJ\u0019\u0010\u0017\u001a\u0004\u0018\u00010\u00112\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001c\u001a\u00020\u001bHÖ\u0001¢\u0006\u0004\b\u001c\u0010\u001dJ\u001a\u0010 \u001a\u00020\f2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001eHÖ\u0003¢\u0006\u0004\b \u0010!R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\r\u0010*\u001a\u0004\b+\u0010,R\u001c\u00101\u001a\u0004\u0018\u00010-8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b.\u0010/\u001a\u0004\b\"\u00100R\u001a\u00104\u001a\u00020\f8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0012\u00102\u001a\u0004\b&\u00103R\u001c\u00106\u001a\u0004\u0018\u00010\u00118\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0014\u00105\u001a\u0004\b.\u0010\u001a¨\u00067"}, d2 = {"LU7/r;", "Lp8/a;", "Ljp/tokyodisneyresort/portalapp/domain/data/TicketGroupTicketV3;", "ticket", "Ljp/tokyodisneyresort/portalapp/domain/data/SbpAttractionSelectionTime;", "standbyPassAttractionSelectionTime", "Ljp/tokyodisneyresort/portalapp/domain/data/StandbyPassSelectionTime;", "standbyPassSelectionTime", "<init>", "(Ljp/tokyodisneyresort/portalapp/domain/data/TicketGroupTicketV3;Ljp/tokyodisneyresort/portalapp/domain/data/SbpAttractionSelectionTime;Ljp/tokyodisneyresort/portalapp/domain/data/StandbyPassSelectionTime;)V", "LO7/N;", "parkType", "", "c", "(LO7/N;)Z", "Landroid/content/Context;", "context", "", "e", "(Landroid/content/Context;)Ljava/lang/String;", "f", "()Ljava/lang/Boolean;", "j", "h", "(LO7/N;)Ljava/lang/String;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Ljp/tokyodisneyresort/portalapp/domain/data/TicketGroupTicketV3;", "g", "()Ljp/tokyodisneyresort/portalapp/domain/data/TicketGroupTicketV3;", "b", "Ljp/tokyodisneyresort/portalapp/domain/data/SbpAttractionSelectionTime;", "getStandbyPassAttractionSelectionTime", "()Ljp/tokyodisneyresort/portalapp/domain/data/SbpAttractionSelectionTime;", "Ljp/tokyodisneyresort/portalapp/domain/data/StandbyPassSelectionTime;", "getStandbyPassSelectionTime", "()Ljp/tokyodisneyresort/portalapp/domain/data/StandbyPassSelectionTime;", "Ljava/util/Date;", "d", "Ljava/util/Date;", "()Ljava/util/Date;", "nextSelectionDate", "Z", "()Z", "isDisplayNextSelectionTime", "Ljava/lang/String;", "notIssueReasonText", "portalapp_v3.12.3_20260917_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class FastPassTicket implements p8.a {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    private final TicketGroupTicketV3 ticket;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    private final SbpAttractionSelectionTime standbyPassAttractionSelectionTime;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    private final StandbyPassSelectionTime standbyPassSelectionTime;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final Date nextSelectionDate;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final boolean isDisplayNextSelectionTime;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final String notIssueReasonText;

    /* JADX INFO: renamed from: U7.r$a */
    /* JADX INFO: compiled from: FastPassTicket.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[N.values().length];
            try {
                iArr[N.TDL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[N.TDS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            a = iArr;
        }
    }

    public FastPassTicket(TicketGroupTicketV3 ticketGroupTicketV3, SbpAttractionSelectionTime sbpAttractionSelectionTime, StandbyPassSelectionTime standbyPassSelectionTime) {
        kotlin.jvm.internal.t.f(ticketGroupTicketV3, "ticket");
        this.ticket = ticketGroupTicketV3;
        this.standbyPassAttractionSelectionTime = sbpAttractionSelectionTime;
        this.standbyPassSelectionTime = standbyPassSelectionTime;
        this.nextSelectionDate = standbyPassSelectionTime != null ? standbyPassSelectionTime.z9() : null;
        boolean z = false;
        if (standbyPassSelectionTime != null && !i(new Date())) {
            z = true;
        }
        this.isDisplayNextSelectionTime = z;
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
        kotlin.jvm.internal.t.f(context, "context");
        Date nextSelectionDate = getNextSelectionDate();
        if (nextSelectionDate == null) {
            return null;
        }
        int i = R$string.label_fastpass_select_ticket_next_selection;
        String string = context.getString(R$string.label_time);
        kotlin.jvm.internal.t.e(string, "getString(...)");
        return context.getString(i, M.a(nextSelectionDate, string));
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FastPassTicket)) {
            return false;
        }
        FastPassTicket fastPassTicket = (FastPassTicket) other;
        return kotlin.jvm.internal.t.a(this.ticket, fastPassTicket.ticket) && kotlin.jvm.internal.t.a(this.standbyPassAttractionSelectionTime, fastPassTicket.standbyPassAttractionSelectionTime) && kotlin.jvm.internal.t.a(this.standbyPassSelectionTime, fastPassTicket.standbyPassSelectionTime);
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

    public final String h(N parkType) {
        if (this.standbyPassAttractionSelectionTime == null) {
            return null;
        }
        int i = parkType == null ? -1 : a.a[parkType.ordinal()];
        if (i == 1) {
            return this.standbyPassAttractionSelectionTime.an();
        }
        if (i != 2) {
            return null;
        }
        return this.standbyPassAttractionSelectionTime.cn();
    }

    public int hashCode() {
        int iHashCode = this.ticket.hashCode() * 31;
        SbpAttractionSelectionTime sbpAttractionSelectionTime = this.standbyPassAttractionSelectionTime;
        int iHashCode2 = (iHashCode + (sbpAttractionSelectionTime == null ? 0 : sbpAttractionSelectionTime.hashCode())) * 31;
        StandbyPassSelectionTime standbyPassSelectionTime = this.standbyPassSelectionTime;
        return iHashCode2 + (standbyPassSelectionTime != null ? standbyPassSelectionTime.hashCode() : 0);
    }

    public boolean i(Date date) {
        return p8.a.C0095a.a(this, date);
    }

    public boolean j(N parkType) {
        if (this.standbyPassAttractionSelectionTime == null) {
            StandbyPassSelectionTime standbyPassSelectionTime = this.standbyPassSelectionTime;
            if (standbyPassSelectionTime != null) {
                return standbyPassSelectionTime.Zm();
            }
            return false;
        }
        int i = parkType == null ? -1 : a.a[parkType.ordinal()];
        if (i == 1) {
            return this.standbyPassAttractionSelectionTime.Zm();
        }
        if (i != 2) {
            return false;
        }
        return this.standbyPassAttractionSelectionTime.bn();
    }

    public String toString() {
        return "FastPassTicket(ticket=" + this.ticket + ", standbyPassAttractionSelectionTime=" + this.standbyPassAttractionSelectionTime + ", standbyPassSelectionTime=" + this.standbyPassSelectionTime + ")";
    }

    public /* synthetic */ FastPassTicket(TicketGroupTicketV3 ticketGroupTicketV3, SbpAttractionSelectionTime sbpAttractionSelectionTime, StandbyPassSelectionTime standbyPassSelectionTime, int i, kotlin.jvm.internal.k kVar) {
        this(ticketGroupTicketV3, (i & 2) != 0 ? null : sbpAttractionSelectionTime, (i & 4) != 0 ? null : standbyPassSelectionTime);
    }
}
