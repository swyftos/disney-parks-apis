package jp.tokyodisneyresort.portalapp.domain.data;

import io.realm.AbstractC1490c0;
import io.realm.InterfaceC1555j4;
import io.realm.internal.o;
import java.util.Date;
import kotlin.Metadata;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.t;
import p050r6.c;

/* JADX INFO: compiled from: StandbyPassSelectionTime.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0015\b\u0096\b\u0018\u00002\u00020\u0001B%\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00042\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\"\u0010\u0003\u001a\u00020\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u000b\"\u0004\b\u0016\u0010\u0017R\"\u0010\u0005\u001a\u00020\u00048\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\"\u0010\u0007\u001a\u00020\u00068\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#¨\u0006$"}, d2 = {"Ljp/tokyodisneyresort/portalapp/domain/data/StandbyPassSelectionTime;", "Lio/realm/c0;", "", "ticketNo", "", "canIssue", "Ljava/util/Date;", "nextSelectionTime", "<init>", "(Ljava/lang/String;ZLjava/util/Date;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "eh", "setTicketNo", "(Ljava/lang/String;)V", "b", "Z", "Zm", "()Z", "setCanIssue", "(Z)V", "c", "Ljava/util/Date;", "z9", "()Ljava/util/Date;", "setNextSelectionTime", "(Ljava/util/Date;)V", "portalapp_v3.12.3_20260917_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public /* data */ class StandbyPassSelectionTime extends AbstractC1490c0 implements InterfaceC1555j4 {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @c("ticketNo")
    private String ticketNo;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @c("canIssue")
    private boolean canIssue;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @c("nextSelectionTime")
    private Date nextSelectionTime;

    /* JADX WARN: Multi-variable type inference failed */
    public StandbyPassSelectionTime() {
        this(null, false, null, 7, null);
        if (this instanceof o) {
            ((o) this).Ki();
        }
    }

    public void H(String str) {
        this.ticketNo = str;
    }

    /* JADX INFO: renamed from: K, reason: from getter */
    public String getTicketNo() {
        return this.ticketNo;
    }

    public void P2(Date date) {
        this.nextSelectionTime = date;
    }

    public boolean Zm() {
        return getCanIssue();
    }

    public String eh() {
        return getTicketNo();
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof StandbyPassSelectionTime)) {
            return false;
        }
        StandbyPassSelectionTime standbyPassSelectionTime = (StandbyPassSelectionTime) other;
        return t.a(eh(), standbyPassSelectionTime.eh()) && Zm() == standbyPassSelectionTime.Zm() && t.a(z9(), standbyPassSelectionTime.z9());
    }

    public int hashCode() {
        return (((eh().hashCode() * 31) + Boolean.hashCode(Zm())) * 31) + z9().hashCode();
    }

    /* JADX INFO: renamed from: j6, reason: from getter */
    public boolean getCanIssue() {
        return this.canIssue;
    }

    public void r5(boolean z) {
        this.canIssue = z;
    }

    public String toString() {
        return "StandbyPassSelectionTime(ticketNo=" + eh() + ", canIssue=" + Zm() + ", nextSelectionTime=" + z9() + ")";
    }

    /* JADX INFO: renamed from: x2, reason: from getter */
    public Date getNextSelectionTime() {
        return this.nextSelectionTime;
    }

    public Date z9() {
        return getNextSelectionTime();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ StandbyPassSelectionTime(String str, boolean z, Date date, int i, k kVar) {
        this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? false : z, (i & 4) != 0 ? new Date() : date);
        if (this instanceof o) {
            ((o) this).Ki();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public StandbyPassSelectionTime(String str, boolean z, Date date) {
        t.f(str, "ticketNo");
        t.f(date, "nextSelectionTime");
        if (this instanceof o) {
            ((o) this).Ki();
        }
        H(str);
        r5(z);
        P2(date);
    }
}
