package jp.tokyodisneyresort.portalapp.domain.data;

import io.realm.AbstractC1490c0;
import io.realm.InterfaceC1614u3;
import io.realm.internal.o;
import java.util.Date;
import kotlin.Metadata;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.t;
import p050r6.c;

/* JADX INFO: compiled from: PriorityPassSelectionTime.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u001b\b\u0096\b\u0018\u00002\u00020\u0001B9\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0002\u0012\b\b\u0002\u0010\t\u001a\u00020\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00022\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\"\u0010\u0003\u001a\u00020\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\"\u0010\u0005\u001a\u00020\u00048\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\r\"\u0004\b\u001e\u0010\u001fR\"\u0010\u0007\u001a\u00020\u00068\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R\"\u0010\b\u001a\u00020\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b&\u0010\u0016\u001a\u0004\b'\u0010\u0018\"\u0004\b(\u0010\u001aR\"\u0010\t\u001a\u00020\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b)\u0010\u0016\u001a\u0004\b*\u0010\u0018\"\u0004\b+\u0010\u001a¨\u0006,"}, d2 = {"Ljp/tokyodisneyresort/portalapp/domain/data/PriorityPassSelectionTime;", "Lio/realm/c0;", "", "canIssue", "", "ticketNo", "Ljava/util/Date;", "nextSelectionTime", "hasSelectedTdl", "hasSelectedTds", "<init>", "(ZLjava/lang/String;Ljava/util/Date;ZZ)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Z", "Zm", "()Z", "cn", "(Z)V", "b", "Ljava/lang/String;", "eh", "gn", "(Ljava/lang/String;)V", "c", "Ljava/util/Date;", "z9", "()Ljava/util/Date;", "fn", "(Ljava/util/Date;)V", "d", "an", "dn", "e", "bn", "en", "portalapp_v3.12.3_20260917_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public /* data */ class PriorityPassSelectionTime extends AbstractC1490c0 implements InterfaceC1614u3 {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @c("canIssue")
    private boolean canIssue;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @c("ticketNo")
    private String ticketNo;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @c("nextSelectionTime")
    private Date nextSelectionTime;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @c("hasSelectedTdl")
    private boolean hasSelectedTdl;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @c("hasSelectedTds")
    private boolean hasSelectedTds;

    /* JADX WARN: Multi-variable type inference failed */
    public PriorityPassSelectionTime() {
        this(false, null, null, false, false, 31, null);
        if (this instanceof o) {
            ((o) this).Ki();
        }
    }

    /* JADX INFO: renamed from: Fi, reason: from getter */
    public boolean getHasSelectedTds() {
        return this.hasSelectedTds;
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

    /* JADX INFO: renamed from: R8, reason: from getter */
    public boolean getHasSelectedTdl() {
        return this.hasSelectedTdl;
    }

    public void U8(boolean z) {
        this.hasSelectedTdl = z;
    }

    public boolean Zm() {
        return getCanIssue();
    }

    public boolean an() {
        return getHasSelectedTdl();
    }

    public boolean bn() {
        return getHasSelectedTds();
    }

    public void cn(boolean z) {
        r5(z);
    }

    public void dn(boolean z) {
        U8(z);
    }

    public String eh() {
        return getTicketNo();
    }

    public void en(boolean z) {
        wj(z);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PriorityPassSelectionTime)) {
            return false;
        }
        PriorityPassSelectionTime priorityPassSelectionTime = (PriorityPassSelectionTime) other;
        return Zm() == priorityPassSelectionTime.Zm() && t.a(eh(), priorityPassSelectionTime.eh()) && t.a(z9(), priorityPassSelectionTime.z9()) && an() == priorityPassSelectionTime.an() && bn() == priorityPassSelectionTime.bn();
    }

    public void fn(Date date) {
        t.f(date, "<set-?>");
        P2(date);
    }

    public void gn(String str) {
        t.f(str, "<set-?>");
        H(str);
    }

    public int hashCode() {
        return (((((((Boolean.hashCode(Zm()) * 31) + eh().hashCode()) * 31) + z9().hashCode()) * 31) + Boolean.hashCode(an())) * 31) + Boolean.hashCode(bn());
    }

    /* JADX INFO: renamed from: j6, reason: from getter */
    public boolean getCanIssue() {
        return this.canIssue;
    }

    public void r5(boolean z) {
        this.canIssue = z;
    }

    public String toString() {
        return "PriorityPassSelectionTime(canIssue=" + Zm() + ", ticketNo=" + eh() + ", nextSelectionTime=" + z9() + ", hasSelectedTdl=" + an() + ", hasSelectedTds=" + bn() + ")";
    }

    public void wj(boolean z) {
        this.hasSelectedTds = z;
    }

    /* JADX INFO: renamed from: x2, reason: from getter */
    public Date getNextSelectionTime() {
        return this.nextSelectionTime;
    }

    public Date z9() {
        return getNextSelectionTime();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ PriorityPassSelectionTime(boolean z, String str, Date date, boolean z2, boolean z3, int i, k kVar) {
        this((i & 1) != 0 ? false : z, (i & 2) != 0 ? "" : str, (i & 4) != 0 ? new Date() : date, (i & 8) != 0 ? false : z2, (i & 16) != 0 ? false : z3);
        if (this instanceof o) {
            ((o) this).Ki();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public PriorityPassSelectionTime(boolean z, String str, Date date, boolean z2, boolean z3) {
        t.f(str, "ticketNo");
        t.f(date, "nextSelectionTime");
        if (this instanceof o) {
            ((o) this).Ki();
        }
        r5(z);
        H(str);
        P2(date);
        U8(z2);
        wj(z3);
    }
}
