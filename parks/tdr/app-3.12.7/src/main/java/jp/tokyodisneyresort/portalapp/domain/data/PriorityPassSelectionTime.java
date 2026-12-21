package jp.tokyodisneyresort.portalapp.domain.data;

import io.realm.AbstractC3465c0;
import io.realm.InterfaceC3615y3;
import io.realm.internal.o;
import java.util.Date;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;
import p177n6.c;

/* JADX INFO: compiled from: PriorityPassSelectionTime.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u001b\b\u0096\b\u0018\u00002\u00020\u0001B9\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0002\u0012\b\b\u0002\u0010\t\u001a\u00020\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00022\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\"\u0010\u0003\u001a\u00020\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\"\u0010\u0005\u001a\u00020\u00048\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\r\"\u0004\b\u001e\u0010\u001fR\"\u0010\u0007\u001a\u00020\u00068\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R\"\u0010\b\u001a\u00020\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b&\u0010\u0016\u001a\u0004\b'\u0010\u0018\"\u0004\b(\u0010\u001aR\"\u0010\t\u001a\u00020\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b)\u0010\u0016\u001a\u0004\b*\u0010\u0018\"\u0004\b+\u0010\u001a¨\u0006,"}, d2 = {"Ljp/tokyodisneyresort/portalapp/domain/data/PriorityPassSelectionTime;", "Lio/realm/c0;", "", "canIssue", "", "ticketNo", "Ljava/util/Date;", "nextSelectionTime", "hasSelectedTdl", "hasSelectedTds", "<init>", "(ZLjava/lang/String;Ljava/util/Date;ZZ)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Z", "Fn", "()Z", "In", "(Z)V", "b", "Ljava/lang/String;", "zh", "Mn", "(Ljava/lang/String;)V", "c", "Ljava/util/Date;", "G9", "()Ljava/util/Date;", "Ln", "(Ljava/util/Date;)V", "d", "Gn", "Jn", "e", "Hn", "Kn", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public /* data */ class PriorityPassSelectionTime extends AbstractC3465c0 implements InterfaceC3615y3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @c("canIssue")
    private boolean canIssue;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @c("ticketNo")
    private String ticketNo;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @c("nextSelectionTime")
    private Date nextSelectionTime;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    @c("hasSelectedTdl")
    private boolean hasSelectedTdl;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    @c("hasSelectedTds")
    private boolean hasSelectedTds;

    /* JADX WARN: Multi-variable type inference failed */
    public PriorityPassSelectionTime() {
        this(false, null, null, false, false, 31, null);
        if (this instanceof o) {
            ((o) this).jj();
        }
    }

    public boolean Fn() {
        return getCanIssue();
    }

    public Date G9() {
        return getNextSelectionTime();
    }

    public boolean Gn() {
        return getHasSelectedTdl();
    }

    public void H(String str) {
        this.ticketNo = str;
    }

    public boolean Hn() {
        return getHasSelectedTds();
    }

    public void In(boolean z10) {
        r5(z10);
    }

    public void Jn(boolean z10) {
        Y8(z10);
    }

    /* JADX INFO: renamed from: K, reason: from getter */
    public String getTicketNo() {
        return this.ticketNo;
    }

    public void Kn(boolean z10) {
        Wj(z10);
    }

    public void Ln(Date date) {
        C4448t.f(date, "<set-?>");
        P2(date);
    }

    public void Mn(String str) {
        C4448t.f(str, "<set-?>");
        H(str);
    }

    public void P2(Date date) {
        this.nextSelectionTime = date;
    }

    /* JADX INFO: renamed from: V8, reason: from getter */
    public boolean getHasSelectedTdl() {
        return this.hasSelectedTdl;
    }

    public void Wj(boolean z10) {
        this.hasSelectedTds = z10;
    }

    public void Y8(boolean z10) {
        this.hasSelectedTdl = z10;
    }

    /* JADX INFO: renamed from: dj, reason: from getter */
    public boolean getHasSelectedTds() {
        return this.hasSelectedTds;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PriorityPassSelectionTime)) {
            return false;
        }
        PriorityPassSelectionTime priorityPassSelectionTime = (PriorityPassSelectionTime) other;
        return Fn() == priorityPassSelectionTime.Fn() && C4448t.a(zh(), priorityPassSelectionTime.zh()) && C4448t.a(G9(), priorityPassSelectionTime.G9()) && Gn() == priorityPassSelectionTime.Gn() && Hn() == priorityPassSelectionTime.Hn();
    }

    public int hashCode() {
        return (((((((Boolean.hashCode(Fn()) * 31) + zh().hashCode()) * 31) + G9().hashCode()) * 31) + Boolean.hashCode(Gn())) * 31) + Boolean.hashCode(Hn());
    }

    /* JADX INFO: renamed from: j6, reason: from getter */
    public boolean getCanIssue() {
        return this.canIssue;
    }

    public void r5(boolean z10) {
        this.canIssue = z10;
    }

    public String toString() {
        return "PriorityPassSelectionTime(canIssue=" + Fn() + ", ticketNo=" + zh() + ", nextSelectionTime=" + G9() + ", hasSelectedTdl=" + Gn() + ", hasSelectedTds=" + Hn() + ")";
    }

    /* JADX INFO: renamed from: x2, reason: from getter */
    public Date getNextSelectionTime() {
        return this.nextSelectionTime;
    }

    public String zh() {
        return getTicketNo();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ PriorityPassSelectionTime(boolean z10, String str, Date date, boolean z11, boolean z12, int i10, C4440k c4440k) {
        this((i10 & 1) != 0 ? false : z10, (i10 & 2) != 0 ? "" : str, (i10 & 4) != 0 ? new Date() : date, (i10 & 8) != 0 ? false : z11, (i10 & 16) != 0 ? false : z12);
        if (this instanceof o) {
            ((o) this).jj();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public PriorityPassSelectionTime(boolean z10, String ticketNo, Date nextSelectionTime, boolean z11, boolean z12) {
        C4448t.f(ticketNo, "ticketNo");
        C4448t.f(nextSelectionTime, "nextSelectionTime");
        if (this instanceof o) {
            ((o) this).jj();
        }
        r5(z10);
        H(ticketNo);
        P2(nextSelectionTime);
        Y8(z11);
        Wj(z12);
    }
}
