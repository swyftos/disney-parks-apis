package i8;

import O7.N;
import android.content.Context;
import io.realm.W;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import jp.tokyodisneyresort.portalapp.R$string;
import jp.tokyodisneyresort.portalapp.domain.apis.responses.PriorityPassSelectionTimeResponse;
import jp.tokyodisneyresort.portalapp.domain.data.PriorityPassSelectionTime;
import jp.tokyodisneyresort.portalapp.domain.data.TicketGroupTicketV3;
import jp.tokyodisneyresort.portalapp.domain.realm.primitives.RealmString;
import jp.tokyodisneyresort.portalapp.utils.M;
import jp.tokyodisneyresort.portalapp.utils.z0;
import kotlin.Metadata;
import kotlin.collections.q;
import kotlin.jvm.internal.t;

/* JADX INFO: renamed from: i8.k, reason: from toString */
/* JADX INFO: compiled from: PriorityPassTicket.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0019\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0011\u0010\u0012\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0019\u0010\u0014\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u0014\u0010\fJ\u0010\u0010\u0015\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0018\u001a\u00020\u0017HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u001a\u0010\u001c\u001a\u00020\n2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aHÖ\u0003¢\u0006\u0004\b\u001c\u0010\u001dR\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%R\u0014\u0010'\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010&R\u001c\u0010,\u001a\u0004\u0018\u00010(8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b\u001e\u0010+R\u001a\u0010.\u001a\u00020\n8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0010\u0010&\u001a\u0004\b\"\u0010-R\u001c\u00100\u001a\u0004\u0018\u00010\u000f8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0012\u0010/\u001a\u0004\b)\u0010\u0016¨\u00061"}, d2 = {"Li8/k;", "Lp8/a;", "Ljp/tokyodisneyresort/portalapp/domain/data/TicketGroupTicketV3;", "ticket", "Ljp/tokyodisneyresort/portalapp/domain/data/PriorityPassSelectionTime;", "priorityPassSelectionTime", "<init>", "(Ljp/tokyodisneyresort/portalapp/domain/data/TicketGroupTicketV3;Ljp/tokyodisneyresort/portalapp/domain/data/PriorityPassSelectionTime;)V", "LO7/N;", "parkType", "", "c", "(LO7/N;)Z", "Landroid/content/Context;", "context", "", "e", "(Landroid/content/Context;)Ljava/lang/String;", "f", "()Ljava/lang/Boolean;", "i", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Ljp/tokyodisneyresort/portalapp/domain/data/TicketGroupTicketV3;", "g", "()Ljp/tokyodisneyresort/portalapp/domain/data/TicketGroupTicketV3;", "b", "Ljp/tokyodisneyresort/portalapp/domain/data/PriorityPassSelectionTime;", "getPriorityPassSelectionTime", "()Ljp/tokyodisneyresort/portalapp/domain/data/PriorityPassSelectionTime;", "Z", "canIssue", "Ljava/util/Date;", "d", "Ljava/util/Date;", "()Ljava/util/Date;", "nextSelectionDate", "()Z", "isDisplayNextSelectionTime", "Ljava/lang/String;", "notIssueReasonText", "portalapp_v3.12.3_20260917_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class PriorityPassTicket implements p8.a {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    private final TicketGroupTicketV3 ticket;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    private final PriorityPassSelectionTime priorityPassSelectionTime;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final boolean canIssue;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final Date nextSelectionDate;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final boolean isDisplayNextSelectionTime;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final String notIssueReasonText;

    /* JADX INFO: renamed from: i8.k$a */
    /* JADX INFO: compiled from: PriorityPassTicket.kt */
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

    public PriorityPassTicket(TicketGroupTicketV3 ticketGroupTicketV3, PriorityPassSelectionTime priorityPassSelectionTime) {
        t.f(ticketGroupTicketV3, "ticket");
        this.ticket = ticketGroupTicketV3;
        this.priorityPassSelectionTime = priorityPassSelectionTime;
        this.canIssue = priorityPassSelectionTime != null ? priorityPassSelectionTime.Zm() : true;
        this.nextSelectionDate = priorityPassSelectionTime != null ? priorityPassSelectionTime.z9() : null;
        this.isDisplayNextSelectionTime = priorityPassSelectionTime != null ? true ^ h(new Date()) : false;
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
        if (this.priorityPassSelectionTime == null) {
            return false;
        }
        int i = parkType == null ? -1 : a.a[parkType.ordinal()];
        if (i == 1) {
            return this.priorityPassSelectionTime.an();
        }
        if (i != 2) {
            return false;
        }
        return this.priorityPassSelectionTime.bn();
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
        int i = R$string.label_priority_pass_select_ticket_next_selection_in_ticket;
        String string = context.getString(R$string.label_time);
        t.e(string, "getString(...)");
        return context.getString(i, M.a(nextSelectionDate, string));
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PriorityPassTicket)) {
            return false;
        }
        PriorityPassTicket priorityPassTicket = (PriorityPassTicket) other;
        return t.a(this.ticket, priorityPassTicket.ticket) && t.a(this.priorityPassSelectionTime, priorityPassTicket.priorityPassSelectionTime);
    }

    @Override // p8.a
    public Boolean f() {
        io.realm.M mC = z0.a.c();
        try {
            PriorityPassSelectionTimeResponse priorityPassSelectionTimeResponse = (PriorityPassSelectionTimeResponse) mC.x1(PriorityPassSelectionTimeResponse.class).x();
            PriorityPassSelectionTimeResponse priorityPassSelectionTimeResponse2 = priorityPassSelectionTimeResponse != null ? (PriorityPassSelectionTimeResponse) mC.U0(priorityPassSelectionTimeResponse) : null;
            W<RealmString> wZm = priorityPassSelectionTimeResponse2 != null ? priorityPassSelectionTimeResponse2.Zm() : null;
            Ia.b.a(mC, (Throwable) null);
            if (wZm == null) {
                return null;
            }
            ArrayList arrayList = new ArrayList(q.v(wZm, 10));
            Iterator<RealmString> it = wZm.iterator();
            while (it.hasNext()) {
                arrayList.add(it.next().Zm());
            }
            PriorityPassSelectionTime priorityPassSelectionTime = this.priorityPassSelectionTime;
            return Boolean.valueOf(arrayList.contains(String.valueOf(priorityPassSelectionTime != null ? priorityPassSelectionTime.eh() : null)));
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                Ia.b.a(mC, th);
                throw th2;
            }
        }
    }

    @Override // p8.a
    /* JADX INFO: renamed from: g, reason: from getter */
    public TicketGroupTicketV3 getTicket() {
        return this.ticket;
    }

    public boolean h(Date date) {
        return p8.a.C0095a.a(this, date);
    }

    public int hashCode() {
        int iHashCode = this.ticket.hashCode() * 31;
        PriorityPassSelectionTime priorityPassSelectionTime = this.priorityPassSelectionTime;
        return iHashCode + (priorityPassSelectionTime == null ? 0 : priorityPassSelectionTime.hashCode());
    }

    public boolean i(N parkType) {
        return this.canIssue;
    }

    public String toString() {
        return "PriorityPassTicket(ticket=" + this.ticket + ", priorityPassSelectionTime=" + this.priorityPassSelectionTime + ")";
    }
}
