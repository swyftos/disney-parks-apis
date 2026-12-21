package jp.tokyodisneyresort.portalapp.domain.data;

import io.realm.AbstractC3465c0;
import io.realm.P3;
import io.realm.internal.o;
import java.util.Date;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;
import p177n6.c;

/* JADX INFO: compiled from: SbpAttractionSelectionTime.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u001e\b\u0096\b\u0018\u00002\u00020\u0001BG\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00022\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\"\u0010\u0003\u001a\u00020\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\"\u0010\u0004\u001a\u00020\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\u0017\u001a\u0004\b\u001d\u0010\u0019\"\u0004\b\u001e\u0010\u001bR\"\u0010\u0006\u001a\u00020\u00058\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\u000e\"\u0004\b\"\u0010#R\"\u0010\b\u001a\u00020\u00078\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R$\u0010\t\u001a\u0004\u0018\u00010\u00058\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b*\u0010 \u001a\u0004\b+\u0010\u000e\"\u0004\b,\u0010#R$\u0010\n\u001a\u0004\u0018\u00010\u00058\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b-\u0010 \u001a\u0004\b.\u0010\u000e\"\u0004\b/\u0010#¨\u00060"}, d2 = {"Ljp/tokyodisneyresort/portalapp/domain/data/SbpAttractionSelectionTime;", "Lio/realm/c0;", "", "tdlCanIssue", "tdsCanIssue", "", "ticketNo", "Ljava/util/Date;", "nextSelectionTime", "tdlNotIssueReasonText", "tdsNotIssueReasonText", "<init>", "(ZZLjava/lang/String;Ljava/util/Date;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Z", "Fn", "()Z", "Kn", "(Z)V", "b", "Hn", "Mn", "c", "Ljava/lang/String;", "zh", "On", "(Ljava/lang/String;)V", "d", "Ljava/util/Date;", "G9", "()Ljava/util/Date;", "Jn", "(Ljava/util/Date;)V", "e", "Gn", "Ln", "f", "In", "Nn", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public /* data */ class SbpAttractionSelectionTime extends AbstractC3465c0 implements P3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @c("tdlCanIssue")
    private boolean tdlCanIssue;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @c("tdsCanIssue")
    private boolean tdsCanIssue;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @c("ticketNo")
    private String ticketNo;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    @c("nextSelectionTime")
    private Date nextSelectionTime;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    @c("tdlNotIssueReasonText")
    private String tdlNotIssueReasonText;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    @c("tdsNotIssueReasonText")
    private String tdsNotIssueReasonText;

    /* JADX WARN: Multi-variable type inference failed */
    public SbpAttractionSelectionTime() {
        this(false, false, null, null, null, null, 63, null);
        if (this instanceof o) {
            ((o) this).jj();
        }
    }

    public boolean Fn() {
        return getTdlCanIssue();
    }

    public Date G9() {
        return getNextSelectionTime();
    }

    public String Gn() {
        return getTdlNotIssueReasonText();
    }

    public void H(String str) {
        this.ticketNo = str;
    }

    public boolean Hn() {
        return getTdsCanIssue();
    }

    /* JADX INFO: renamed from: If, reason: from getter */
    public String getTdlNotIssueReasonText() {
        return this.tdlNotIssueReasonText;
    }

    public String In() {
        return getTdsNotIssueReasonText();
    }

    public void Jn(Date date) {
        C4448t.f(date, "<set-?>");
        P2(date);
    }

    /* JADX INFO: renamed from: K, reason: from getter */
    public String getTicketNo() {
        return this.ticketNo;
    }

    public void Kn(boolean z10) {
        fa(z10);
    }

    /* JADX INFO: renamed from: Lb, reason: from getter */
    public boolean getTdlCanIssue() {
        return this.tdlCanIssue;
    }

    public void Ln(String str) {
        sk(str);
    }

    public void Mn(boolean z10) {
        Rk(z10);
    }

    public void Nn(String str) {
        k9(str);
    }

    public void On(String str) {
        C4448t.f(str, "<set-?>");
        H(str);
    }

    public void P2(Date date) {
        this.nextSelectionTime = date;
    }

    public void Rk(boolean z10) {
        this.tdsCanIssue = z10;
    }

    /* JADX INFO: renamed from: U6, reason: from getter */
    public String getTdsNotIssueReasonText() {
        return this.tdsNotIssueReasonText;
    }

    /* JADX INFO: renamed from: ah, reason: from getter */
    public boolean getTdsCanIssue() {
        return this.tdsCanIssue;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SbpAttractionSelectionTime)) {
            return false;
        }
        SbpAttractionSelectionTime sbpAttractionSelectionTime = (SbpAttractionSelectionTime) other;
        return Fn() == sbpAttractionSelectionTime.Fn() && Hn() == sbpAttractionSelectionTime.Hn() && C4448t.a(zh(), sbpAttractionSelectionTime.zh()) && C4448t.a(G9(), sbpAttractionSelectionTime.G9()) && C4448t.a(Gn(), sbpAttractionSelectionTime.Gn()) && C4448t.a(In(), sbpAttractionSelectionTime.In());
    }

    public void fa(boolean z10) {
        this.tdlCanIssue = z10;
    }

    public int hashCode() {
        return (((((((((Boolean.hashCode(Fn()) * 31) + Boolean.hashCode(Hn())) * 31) + zh().hashCode()) * 31) + G9().hashCode()) * 31) + (Gn() == null ? 0 : Gn().hashCode())) * 31) + (In() != null ? In().hashCode() : 0);
    }

    public void k9(String str) {
        this.tdsNotIssueReasonText = str;
    }

    public void sk(String str) {
        this.tdlNotIssueReasonText = str;
    }

    public String toString() {
        return "SbpAttractionSelectionTime(tdlCanIssue=" + Fn() + ", tdsCanIssue=" + Hn() + ", ticketNo=" + zh() + ", nextSelectionTime=" + G9() + ", tdlNotIssueReasonText=" + Gn() + ", tdsNotIssueReasonText=" + In() + ")";
    }

    /* JADX INFO: renamed from: x2, reason: from getter */
    public Date getNextSelectionTime() {
        return this.nextSelectionTime;
    }

    public String zh() {
        return getTicketNo();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ SbpAttractionSelectionTime(boolean z10, boolean z11, String str, Date date, String str2, String str3, int i10, C4440k c4440k) {
        this((i10 & 1) != 0 ? false : z10, (i10 & 2) != 0 ? false : z11, (i10 & 4) != 0 ? "" : str, (i10 & 8) != 0 ? new Date() : date, (i10 & 16) != 0 ? null : str2, (i10 & 32) != 0 ? null : str3);
        if (this instanceof o) {
            ((o) this).jj();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public SbpAttractionSelectionTime(boolean z10, boolean z11, String ticketNo, Date nextSelectionTime, String str, String str2) {
        C4448t.f(ticketNo, "ticketNo");
        C4448t.f(nextSelectionTime, "nextSelectionTime");
        if (this instanceof o) {
            ((o) this).jj();
        }
        fa(z10);
        Rk(z11);
        H(ticketNo);
        P2(nextSelectionTime);
        sk(str);
        k9(str2);
    }
}
