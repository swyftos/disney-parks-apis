package jp.tokyodisneyresort.portalapp.domain.data;

import io.realm.AbstractC3465c0;
import io.realm.E2;
import io.realm.internal.o;
import java.util.Date;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;
import p177n6.c;

/* JADX INFO: compiled from: InformationV4.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u001d\b\u0096\b\u0018\u00002\u00020\u0001BG\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0004\u0012\b\b\u0002\u0010\b\u001a\u00020\u0004\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\"\u0010\u0003\u001a\u00020\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\"\u0010\u0005\u001a\u00020\u00048\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010\u000e\"\u0004\b \u0010!R$\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\"\u0010\u001e\u001a\u0004\b#\u0010\u000e\"\u0004\b$\u0010!R\"\u0010\u0007\u001a\u00020\u00048\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b%\u0010\u001e\u001a\u0004\b&\u0010\u000e\"\u0004\b'\u0010!R\"\u0010\b\u001a\u00020\u00048\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b(\u0010\u001e\u001a\u0004\b)\u0010\u000e\"\u0004\b*\u0010!R$\u0010\n\u001a\u0004\u0018\u00010\t8\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.\"\u0004\b/\u00100¨\u00061"}, d2 = {"Ljp/tokyodisneyresort/portalapp/domain/data/InformationV4;", "Lio/realm/c0;", "", "id", "", "informationCategoryValue", "informationTargetValue", "title", "url", "Ljava/util/Date;", "startAt", "<init>", "(JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Date;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "J", "getId", "()J", "setId", "(J)V", "b", "Ljava/lang/String;", "Fn", "setInformationCategoryValue", "(Ljava/lang/String;)V", "c", "Gn", "setInformationTargetValue", "d", "getTitle", "setTitle", "e", "i9", "setUrl", "f", "Ljava/util/Date;", "Hn", "()Ljava/util/Date;", "setStartAt", "(Ljava/util/Date;)V", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public /* data */ class InformationV4 extends AbstractC3465c0 implements E2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @c("id")
    private long id;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @c("category")
    private String informationCategoryValue;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @c("target")
    private String informationTargetValue;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    @c("title")
    private String title;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    @c("url")
    private String url;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    @c("startAt")
    private Date startAt;

    /* JADX WARN: Multi-variable type inference failed */
    public InformationV4() {
        this(0L, null, null, null, null, null, 63, null);
        if (this instanceof o) {
            ((o) this).jj();
        }
    }

    /* JADX INFO: renamed from: A, reason: from getter */
    public String getUrl() {
        return this.url;
    }

    public void B(Date date) {
        this.startAt = date;
    }

    public void F7(String str) {
        this.informationCategoryValue = str;
    }

    public String Fn() {
        return getInformationCategoryValue();
    }

    public String Gn() {
        return getInformationTargetValue();
    }

    public Date Hn() {
        return getStartAt();
    }

    public void Pj(String str) {
        this.informationTargetValue = str;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public long getId() {
        return this.id;
    }

    public void d(long j10) {
        this.id = j10;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof InformationV4)) {
            return false;
        }
        InformationV4 informationV4 = (InformationV4) other;
        return getId() == informationV4.getId() && C4448t.a(Fn(), informationV4.Fn()) && C4448t.a(Gn(), informationV4.Gn()) && C4448t.a(getTitle(), informationV4.getTitle()) && C4448t.a(i9(), informationV4.i9()) && C4448t.a(Hn(), informationV4.Hn());
    }

    public long getId() {
        return getId();
    }

    public String getTitle() {
        return getTitle();
    }

    public void h(String str) {
        this.title = str;
    }

    public int hashCode() {
        return (((((((((Long.hashCode(getId()) * 31) + Fn().hashCode()) * 31) + (Gn() == null ? 0 : Gn().hashCode())) * 31) + getTitle().hashCode()) * 31) + i9().hashCode()) * 31) + (Hn() != null ? Hn().hashCode() : 0);
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public String getTitle() {
        return this.title;
    }

    public String i9() {
        return getUrl();
    }

    /* JADX INFO: renamed from: ka, reason: from getter */
    public String getInformationCategoryValue() {
        return this.informationCategoryValue;
    }

    /* JADX INFO: renamed from: lb, reason: from getter */
    public String getInformationTargetValue() {
        return this.informationTargetValue;
    }

    public String toString() {
        return "InformationV4(id=" + getId() + ", informationCategoryValue=" + Fn() + ", informationTargetValue=" + Gn() + ", title=" + getTitle() + ", url=" + i9() + ", startAt=" + Hn() + ")";
    }

    public void u(String str) {
        this.url = str;
    }

    /* JADX INFO: renamed from: w, reason: from getter */
    public Date getStartAt() {
        return this.startAt;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ InformationV4(long j10, String str, String str2, String str3, String str4, Date date, int i10, C4440k c4440k) {
        this((i10 & 1) != 0 ? 0L : j10, (i10 & 2) != 0 ? "NORMAL" : str, (i10 & 4) != 0 ? null : str2, (i10 & 8) != 0 ? "" : str3, (i10 & 16) != 0 ? "" : str4, (i10 & 32) != 0 ? null : date);
        if (this instanceof o) {
            ((o) this).jj();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public InformationV4(long j10, String informationCategoryValue, String str, String title, String url, Date date) {
        C4448t.f(informationCategoryValue, "informationCategoryValue");
        C4448t.f(title, "title");
        C4448t.f(url, "url");
        if (this instanceof o) {
            ((o) this).jj();
        }
        d(j10);
        F7(informationCategoryValue);
        Pj(str);
        h(title);
        u(url);
        B(date);
    }
}
