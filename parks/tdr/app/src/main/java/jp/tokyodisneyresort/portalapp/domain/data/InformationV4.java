package jp.tokyodisneyresort.portalapp.domain.data;

import io.realm.AbstractC1490c0;
import io.realm.B2;
import io.realm.internal.o;
import java.util.Date;
import kotlin.Metadata;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.t;
import p050r6.c;

/* JADX INFO: compiled from: InformationV4.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u001d\b\u0096\b\u0018\u00002\u00020\u0001BG\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0004\u0012\b\b\u0002\u0010\b\u001a\u00020\u0004\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\"\u0010\u0003\u001a\u00020\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\"\u0010\u0005\u001a\u00020\u00048\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010\u000e\"\u0004\b \u0010!R$\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\"\u0010\u001e\u001a\u0004\b#\u0010\u000e\"\u0004\b$\u0010!R\"\u0010\u0007\u001a\u00020\u00048\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b%\u0010\u001e\u001a\u0004\b&\u0010\u000e\"\u0004\b'\u0010!R\"\u0010\b\u001a\u00020\u00048\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b(\u0010\u001e\u001a\u0004\b)\u0010\u000e\"\u0004\b*\u0010!R$\u0010\n\u001a\u0004\u0018\u00010\t8\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.\"\u0004\b/\u00100¨\u00061"}, d2 = {"Ljp/tokyodisneyresort/portalapp/domain/data/InformationV4;", "Lio/realm/c0;", "", "id", "", "informationCategoryValue", "informationTargetValue", "title", "url", "Ljava/util/Date;", "startAt", "<init>", "(JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Date;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "J", "getId", "()J", "setId", "(J)V", "b", "Ljava/lang/String;", "Zm", "setInformationCategoryValue", "(Ljava/lang/String;)V", "c", "an", "setInformationTargetValue", "d", "getTitle", "setTitle", "e", "e9", "setUrl", "f", "Ljava/util/Date;", "bn", "()Ljava/util/Date;", "setStartAt", "(Ljava/util/Date;)V", "portalapp_v3.12.3_20260917_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public /* data */ class InformationV4 extends AbstractC1490c0 implements B2 {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @c("id")
    private long id;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @c("category")
    private String informationCategoryValue;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @c("target")
    private String informationTargetValue;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @c("title")
    private String title;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @c("url")
    private String url;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @c("startAt")
    private Date startAt;

    /* JADX WARN: Multi-variable type inference failed */
    public InformationV4() {
        this(0L, null, null, null, null, null, 63, null);
        if (this instanceof o) {
            ((o) this).Ki();
        }
    }

    /* JADX INFO: renamed from: A, reason: from getter */
    public String getUrl() {
        return this.url;
    }

    public void B(Date date) {
        this.startAt = date;
    }

    public void D7(String str) {
        this.informationCategoryValue = str;
    }

    public String Zm() {
        return getInformationCategoryValue();
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public long getId() {
        return this.id;
    }

    public String an() {
        return getInformationTargetValue();
    }

    /* JADX INFO: renamed from: bb, reason: from getter */
    public String getInformationTargetValue() {
        return this.informationTargetValue;
    }

    public Date bn() {
        return getStartAt();
    }

    public void d(long j) {
        this.id = j;
    }

    /* JADX INFO: renamed from: da, reason: from getter */
    public String getInformationCategoryValue() {
        return this.informationCategoryValue;
    }

    public String e9() {
        return getUrl();
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof InformationV4)) {
            return false;
        }
        InformationV4 informationV4 = (InformationV4) other;
        return getId() == informationV4.getId() && t.a(Zm(), informationV4.Zm()) && t.a(an(), informationV4.an()) && t.a(getTitle(), informationV4.getTitle()) && t.a(e9(), informationV4.e9()) && t.a(bn(), informationV4.bn());
    }

    public long getId() {
        return getId();
    }

    public String getTitle() {
        return getTitle();
    }

    public int hashCode() {
        return (((((((((Long.hashCode(getId()) * 31) + Zm().hashCode()) * 31) + (an() == null ? 0 : an().hashCode())) * 31) + getTitle().hashCode()) * 31) + e9().hashCode()) * 31) + (bn() != null ? bn().hashCode() : 0);
    }

    public void i(String str) {
        this.title = str;
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public String getTitle() {
        return this.title;
    }

    public void pj(String str) {
        this.informationTargetValue = str;
    }

    public String toString() {
        return "InformationV4(id=" + getId() + ", informationCategoryValue=" + Zm() + ", informationTargetValue=" + an() + ", title=" + getTitle() + ", url=" + e9() + ", startAt=" + bn() + ")";
    }

    public void u(String str) {
        this.url = str;
    }

    /* JADX INFO: renamed from: w, reason: from getter */
    public Date getStartAt() {
        return this.startAt;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ InformationV4(long j, String str, String str2, String str3, String str4, Date date, int i, k kVar) {
        this((i & 1) != 0 ? 0L : j, (i & 2) != 0 ? "NORMAL" : str, (i & 4) != 0 ? null : str2, (i & 8) != 0 ? "" : str3, (i & 16) != 0 ? "" : str4, (i & 32) != 0 ? null : date);
        if (this instanceof o) {
            ((o) this).Ki();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public InformationV4(long j, String str, String str2, String str3, String str4, Date date) {
        t.f(str, "informationCategoryValue");
        t.f(str3, "title");
        t.f(str4, "url");
        if (this instanceof o) {
            ((o) this).Ki();
        }
        d(j);
        D7(str);
        pj(str2);
        i(str3);
        u(str4);
        B(date);
    }
}
