package p101h8;

import Ia.b;
import L7.N;
import android.content.Context;
import io.realm.M;
import io.realm.W;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import jp.tokyodisneyresort.portalapp.R$string;
import jp.tokyodisneyresort.portalapp.domain.apis.responses.PriorityPassSelectionTimeResponse;
import jp.tokyodisneyresort.portalapp.domain.data.PriorityPassSelectionTime;
import jp.tokyodisneyresort.portalapp.domain.data.TicketGroupTicketV3;
import jp.tokyodisneyresort.portalapp.domain.realm.primitives.RealmString;
import jp.tokyodisneyresort.portalapp.utils.B0;
import jp.tokyodisneyresort.portalapp.utils.O;
import p144kotlin.Metadata;
import p144kotlin.collections.C4423q;
import p144kotlin.jvm.internal.C4448t;
import p205p8.InterfaceC4805a;

/* JADX INFO: renamed from: h8.k, reason: from toString */
/* JADX INFO: compiled from: PriorityPassTicket.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0019\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0011\u0010\u0012\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0019\u0010\u0014\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u0014\u0010\fJ\u0010\u0010\u0015\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0018\u001a\u00020\u0017HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u001a\u0010\u001c\u001a\u00020\n2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aHÖ\u0003¢\u0006\u0004\b\u001c\u0010\u001dR\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%R\u0014\u0010'\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010&R\u001c\u0010,\u001a\u0004\u0018\u00010(8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b\u001e\u0010+R\u001a\u0010.\u001a\u00020\n8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0010\u0010&\u001a\u0004\b\"\u0010-R\u001c\u00100\u001a\u0004\u0018\u00010\u000f8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0012\u0010/\u001a\u0004\b)\u0010\u0016¨\u00061"}, d2 = {"Lh8/k;", "Lp8/a;", "Ljp/tokyodisneyresort/portalapp/domain/data/TicketGroupTicketV3;", "ticket", "Ljp/tokyodisneyresort/portalapp/domain/data/PriorityPassSelectionTime;", "priorityPassSelectionTime", "<init>", "(Ljp/tokyodisneyresort/portalapp/domain/data/TicketGroupTicketV3;Ljp/tokyodisneyresort/portalapp/domain/data/PriorityPassSelectionTime;)V", "LL7/N;", "parkType", "", "c", "(LL7/N;)Z", "Landroid/content/Context;", "context", "", "e", "(Landroid/content/Context;)Ljava/lang/String;", "f", "()Ljava/lang/Boolean;", "i", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Ljp/tokyodisneyresort/portalapp/domain/data/TicketGroupTicketV3;", "g", "()Ljp/tokyodisneyresort/portalapp/domain/data/TicketGroupTicketV3;", "b", "Ljp/tokyodisneyresort/portalapp/domain/data/PriorityPassSelectionTime;", "getPriorityPassSelectionTime", "()Ljp/tokyodisneyresort/portalapp/domain/data/PriorityPassSelectionTime;", "Z", "canIssue", "Ljava/util/Date;", "d", "Ljava/util/Date;", "()Ljava/util/Date;", "nextSelectionDate", "()Z", "isDisplayNextSelectionTime", "Ljava/lang/String;", "notIssueReasonText", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class PriorityPassTicket implements InterfaceC4805a {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    private final TicketGroupTicketV3 ticket;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    private final PriorityPassSelectionTime priorityPassSelectionTime;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final boolean canIssue;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final Date nextSelectionDate;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final boolean isDisplayNextSelectionTime;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final String notIssueReasonText;

    /* JADX INFO: renamed from: h8.k$a */
    /* JADX INFO: compiled from: PriorityPassTicket.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f34108a;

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
            f34108a = iArr;
        }
    }

    public PriorityPassTicket(TicketGroupTicketV3 ticket, PriorityPassSelectionTime priorityPassSelectionTime) {
        C4448t.f(ticket, "ticket");
        this.ticket = ticket;
        this.priorityPassSelectionTime = priorityPassSelectionTime;
        this.canIssue = priorityPassSelectionTime != null ? priorityPassSelectionTime.Fn() : true;
        this.nextSelectionDate = priorityPassSelectionTime != null ? priorityPassSelectionTime.G9() : null;
        this.isDisplayNextSelectionTime = priorityPassSelectionTime != null ? true ^ h(new Date()) : false;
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
        if (this.priorityPassSelectionTime == null) {
            return false;
        }
        int i10 = parkType == null ? -1 : a.f34108a[parkType.ordinal()];
        if (i10 == 1) {
            return this.priorityPassSelectionTime.Gn();
        }
        if (i10 != 2) {
            return false;
        }
        return this.priorityPassSelectionTime.Hn();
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
        int i10 = R$string.label_priority_pass_select_ticket_next_selection_in_ticket;
        String string = context.getString(R$string.label_time);
        C4448t.e(string, "getString(...)");
        return context.getString(i10, O.a(nextSelectionDate, string));
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PriorityPassTicket)) {
            return false;
        }
        PriorityPassTicket priorityPassTicket = (PriorityPassTicket) other;
        return C4448t.a(this.ticket, priorityPassTicket.ticket) && C4448t.a(this.priorityPassSelectionTime, priorityPassTicket.priorityPassSelectionTime);
    }

    @Override // p205p8.InterfaceC4805a
    public Boolean f() throws IOException {
        M mC = B0.f46809a.c();
        try {
            PriorityPassSelectionTimeResponse priorityPassSelectionTimeResponse = (PriorityPassSelectionTimeResponse) mC.x1(PriorityPassSelectionTimeResponse.class).x();
            PriorityPassSelectionTimeResponse priorityPassSelectionTimeResponse2 = priorityPassSelectionTimeResponse != null ? (PriorityPassSelectionTimeResponse) mC.N0(priorityPassSelectionTimeResponse) : null;
            W<RealmString> wFn = priorityPassSelectionTimeResponse2 != null ? priorityPassSelectionTimeResponse2.Fn() : null;
            b.a(mC, null);
            if (wFn == null) {
                return null;
            }
            ArrayList arrayList = new ArrayList(C4423q.v(wFn, 10));
            Iterator<RealmString> it = wFn.iterator();
            while (it.hasNext()) {
                arrayList.add(it.next().Fn());
            }
            PriorityPassSelectionTime priorityPassSelectionTime = this.priorityPassSelectionTime;
            return Boolean.valueOf(arrayList.contains(String.valueOf(priorityPassSelectionTime != null ? priorityPassSelectionTime.zh() : null)));
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                b.a(mC, th);
                throw th2;
            }
        }
    }

    @Override // p205p8.InterfaceC4805a
    /* JADX INFO: renamed from: g, reason: from getter */
    public TicketGroupTicketV3 getTicket() {
        return this.ticket;
    }

    public boolean h(Date date) {
        return InterfaceC4805a.C0469a.a(this, date);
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
