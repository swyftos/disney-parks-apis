package L7;

import java.util.Date;
import java.util.List;
import p144kotlin.Metadata;
import p144kotlin.collections.C4423q;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: renamed from: L7.d0, reason: case insensitive filesystem and from toString */
/* JADX INFO: compiled from: PremierAccessAvailablePerformance.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u001d\b\u0086\b\u0018\u00002\u00020\u0001BO\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0015\u001a\u00020\u00062\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u0010\"\u0004\b\u001a\u0010\u001bR$\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\"\u0010\u0007\u001a\u00020\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\"\u0010#\u001a\u0004\b\u0017\u0010$\"\u0004\b%\u0010&R$\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b'\u0010\u0018\u001a\u0004\b'\u0010\u0010\"\u0004\b(\u0010\u001bR(\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010)\u001a\u0004\b\"\u0010*\"\u0004\b+\u0010,R$\u0010\f\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u0018\u001a\u0004\b\u001c\u0010\u0010\"\u0004\b-\u0010\u001b¨\u0006."}, d2 = {"LL7/d0;", "", "", "showNumber", "Ljava/util/Date;", "showStartDateTime", "", "available", "receptionStatusText", "", "LL7/b0;", "premierAccessAreas", "premierAccessAreaAllImageUrl", "<init>", "(Ljava/lang/String;Ljava/util/Date;ZLjava/lang/String;Ljava/util/List;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "e", "setShowNumber", "(Ljava/lang/String;)V", "b", "Ljava/util/Date;", "f", "()Ljava/util/Date;", "setShowStartDateTime", "(Ljava/util/Date;)V", "c", "Z", "()Z", "setAvailable", "(Z)V", "d", "setReceptionStatusText", "Ljava/util/List;", "()Ljava/util/List;", "setPremierAccessAreas", "(Ljava/util/List;)V", "setPremierAccessAreaAllImageUrl", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class PremierAccessAvailablePerformance {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    @p177n6.c("showNumber")
    private String showNumber;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    @p177n6.c("showStartDateTime")
    private Date showStartDateTime;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
    @p177n6.c("available")
    private boolean available;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata and from toString */
    @p177n6.c("receptionStatusText")
    private String receptionStatusText;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata and from toString */
    @p177n6.c("premierAccessAreas")
    private List<PremierAccessArea> premierAccessAreas;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata and from toString */
    @p177n6.c("premierAccessAreaAllImageUrl")
    private String premierAccessAreaAllImageUrl;

    public PremierAccessAvailablePerformance() {
        this(null, null, false, null, null, null, 63, null);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final boolean getAvailable() {
        return this.available;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getPremierAccessAreaAllImageUrl() {
        return this.premierAccessAreaAllImageUrl;
    }

    public final List<PremierAccessArea> c() {
        return this.premierAccessAreas;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getReceptionStatusText() {
        return this.receptionStatusText;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final String getShowNumber() {
        return this.showNumber;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PremierAccessAvailablePerformance)) {
            return false;
        }
        PremierAccessAvailablePerformance premierAccessAvailablePerformance = (PremierAccessAvailablePerformance) other;
        return C4448t.a(this.showNumber, premierAccessAvailablePerformance.showNumber) && C4448t.a(this.showStartDateTime, premierAccessAvailablePerformance.showStartDateTime) && this.available == premierAccessAvailablePerformance.available && C4448t.a(this.receptionStatusText, premierAccessAvailablePerformance.receptionStatusText) && C4448t.a(this.premierAccessAreas, premierAccessAvailablePerformance.premierAccessAreas) && C4448t.a(this.premierAccessAreaAllImageUrl, premierAccessAvailablePerformance.premierAccessAreaAllImageUrl);
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final Date getShowStartDateTime() {
        return this.showStartDateTime;
    }

    public int hashCode() {
        int iHashCode = this.showNumber.hashCode() * 31;
        Date date = this.showStartDateTime;
        int iHashCode2 = (((iHashCode + (date == null ? 0 : date.hashCode())) * 31) + Boolean.hashCode(this.available)) * 31;
        String str = this.receptionStatusText;
        int iHashCode3 = (((iHashCode2 + (str == null ? 0 : str.hashCode())) * 31) + this.premierAccessAreas.hashCode()) * 31;
        String str2 = this.premierAccessAreaAllImageUrl;
        return iHashCode3 + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        return "PremierAccessAvailablePerformance(showNumber=" + this.showNumber + ", showStartDateTime=" + this.showStartDateTime + ", available=" + this.available + ", receptionStatusText=" + this.receptionStatusText + ", premierAccessAreas=" + this.premierAccessAreas + ", premierAccessAreaAllImageUrl=" + this.premierAccessAreaAllImageUrl + ")";
    }

    public PremierAccessAvailablePerformance(String showNumber, Date date, boolean z10, String str, List<PremierAccessArea> premierAccessAreas, String str2) {
        C4448t.f(showNumber, "showNumber");
        C4448t.f(premierAccessAreas, "premierAccessAreas");
        this.showNumber = showNumber;
        this.showStartDateTime = date;
        this.available = z10;
        this.receptionStatusText = str;
        this.premierAccessAreas = premierAccessAreas;
        this.premierAccessAreaAllImageUrl = str2;
    }

    public /* synthetic */ PremierAccessAvailablePerformance(String str, Date date, boolean z10, String str2, List list, String str3, int i10, C4440k c4440k) {
        this((i10 & 1) != 0 ? "" : str, (i10 & 2) != 0 ? null : date, (i10 & 4) != 0 ? false : z10, (i10 & 8) != 0 ? null : str2, (i10 & 16) != 0 ? C4423q.k() : list, (i10 & 32) != 0 ? null : str3);
    }
}
