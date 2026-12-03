package jp.tokyodisneyresort.portalapp.domain.data;

import io.realm.AbstractC1490c0;
import io.realm.L3;
import io.realm.internal.o;
import java.util.Date;
import kotlin.Metadata;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.t;
import p050r6.c;

/* JADX INFO: compiled from: SbpAttractionSelectionTime.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u001e\b\u0096\b\u0018\u00002\u00020\u0001BG\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00022\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\"\u0010\u0003\u001a\u00020\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\"\u0010\u0004\u001a\u00020\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\u0017\u001a\u0004\b\u001d\u0010\u0019\"\u0004\b\u001e\u0010\u001bR\"\u0010\u0006\u001a\u00020\u00058\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\u000e\"\u0004\b\"\u0010#R\"\u0010\b\u001a\u00020\u00078\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R$\u0010\t\u001a\u0004\u0018\u00010\u00058\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b*\u0010 \u001a\u0004\b+\u0010\u000e\"\u0004\b,\u0010#R$\u0010\n\u001a\u0004\u0018\u00010\u00058\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b-\u0010 \u001a\u0004\b.\u0010\u000e\"\u0004\b/\u0010#¨\u00060"}, d2 = {"Ljp/tokyodisneyresort/portalapp/domain/data/SbpAttractionSelectionTime;", "Lio/realm/c0;", "", "tdlCanIssue", "tdsCanIssue", "", "ticketNo", "Ljava/util/Date;", "nextSelectionTime", "tdlNotIssueReasonText", "tdsNotIssueReasonText", "<init>", "(ZZLjava/lang/String;Ljava/util/Date;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Z", "Zm", "()Z", "en", "(Z)V", "b", "bn", "gn", "c", "Ljava/lang/String;", "eh", "in", "(Ljava/lang/String;)V", "d", "Ljava/util/Date;", "z9", "()Ljava/util/Date;", "dn", "(Ljava/util/Date;)V", "e", "an", "fn", "f", "cn", "hn", "portalapp_v3.12.3_20260917_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public /* data */ class SbpAttractionSelectionTime extends AbstractC1490c0 implements L3 {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @c("tdlCanIssue")
    private boolean tdlCanIssue;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @c("tdsCanIssue")
    private boolean tdsCanIssue;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @c("ticketNo")
    private String ticketNo;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @c("nextSelectionTime")
    private Date nextSelectionTime;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @c("tdlNotIssueReasonText")
    private String tdlNotIssueReasonText;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @c("tdsNotIssueReasonText")
    private String tdsNotIssueReasonText;

    /* JADX WARN: Multi-variable type inference failed */
    public SbpAttractionSelectionTime() {
        this(false, false, null, null, null, null, 63, null);
        if (this instanceof o) {
            ((o) this).Ki();
        }
    }

    /* JADX INFO: renamed from: Ab, reason: from getter */
    public boolean getTdlCanIssue() {
        return this.tdlCanIssue;
    }

    public void H(String str) {
        this.ticketNo = str;
    }

    /* JADX INFO: renamed from: Hg, reason: from getter */
    public boolean getTdsCanIssue() {
        return this.tdsCanIssue;
    }

    /* JADX INFO: renamed from: K, reason: from getter */
    public String getTicketNo() {
        return this.ticketNo;
    }

    public void P2(Date date) {
        this.nextSelectionTime = date;
    }

    public void Sj(String str) {
        this.tdlNotIssueReasonText = str;
    }

    /* JADX INFO: renamed from: U6, reason: from getter */
    public String getTdsNotIssueReasonText() {
        return this.tdsNotIssueReasonText;
    }

    public void Y9(boolean z) {
        this.tdlCanIssue = z;
    }

    public boolean Zm() {
        return getTdlCanIssue();
    }

    public String an() {
        return getTdlNotIssueReasonText();
    }

    public boolean bn() {
        return getTdsCanIssue();
    }

    public String cn() {
        return getTdsNotIssueReasonText();
    }

    public void dn(Date date) {
        t.f(date, "<set-?>");
        P2(date);
    }

    public String eh() {
        return getTicketNo();
    }

    public void en(boolean z) {
        Y9(z);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SbpAttractionSelectionTime)) {
            return false;
        }
        SbpAttractionSelectionTime sbpAttractionSelectionTime = (SbpAttractionSelectionTime) other;
        return Zm() == sbpAttractionSelectionTime.Zm() && bn() == sbpAttractionSelectionTime.bn() && t.a(eh(), sbpAttractionSelectionTime.eh()) && t.a(z9(), sbpAttractionSelectionTime.z9()) && t.a(an(), sbpAttractionSelectionTime.an()) && t.a(cn(), sbpAttractionSelectionTime.cn());
    }

    public void fn(String str) {
        Sj(str);
    }

    public void g9(String str) {
        this.tdsNotIssueReasonText = str;
    }

    public void gn(boolean z) {
        rk(z);
    }

    public int hashCode() {
        return (((((((((Boolean.hashCode(Zm()) * 31) + Boolean.hashCode(bn())) * 31) + eh().hashCode()) * 31) + z9().hashCode()) * 31) + (an() == null ? 0 : an().hashCode())) * 31) + (cn() != null ? cn().hashCode() : 0);
    }

    public void hn(String str) {
        g9(str);
    }

    public void in(String str) {
        t.f(str, "<set-?>");
        H(str);
    }

    public void rk(boolean z) {
        this.tdsCanIssue = z;
    }

    /* JADX INFO: renamed from: sf, reason: from getter */
    public String getTdlNotIssueReasonText() {
        return this.tdlNotIssueReasonText;
    }

    public String toString() {
        return "SbpAttractionSelectionTime(tdlCanIssue=" + Zm() + ", tdsCanIssue=" + bn() + ", ticketNo=" + eh() + ", nextSelectionTime=" + z9() + ", tdlNotIssueReasonText=" + an() + ", tdsNotIssueReasonText=" + cn() + ")";
    }

    /* JADX INFO: renamed from: x2, reason: from getter */
    public Date getNextSelectionTime() {
        return this.nextSelectionTime;
    }

    public Date z9() {
        return getNextSelectionTime();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ SbpAttractionSelectionTime(boolean z, boolean z2, String str, Date date, String str2, String str3, int i, k kVar) {
        this((i & 1) != 0 ? false : z, (i & 2) != 0 ? false : z2, (i & 4) != 0 ? "" : str, (i & 8) != 0 ? new Date() : date, (i & 16) != 0 ? null : str2, (i & 32) != 0 ? null : str3);
        if (this instanceof o) {
            ((o) this).Ki();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public SbpAttractionSelectionTime(boolean z, boolean z2, String str, Date date, String str2, String str3) {
        t.f(str, "ticketNo");
        t.f(date, "nextSelectionTime");
        if (this instanceof o) {
            ((o) this).Ki();
        }
        Y9(z);
        rk(z2);
        H(str);
        P2(date);
        Sj(str2);
        g9(str3);
    }
}
