package jp.tokyodisneyresort.portalapp.domain.data;

import io.realm.AbstractC1490c0;
import io.realm.N2;
import io.realm.internal.o;
import java.util.Date;
import kotlin.Metadata;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.t;
import p050r6.c;

/* JADX INFO: compiled from: OnlineCheckinNotice.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0019\b\u0096\b\u0018\u00002\u00020\u0001B;\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0005\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\"\u0010\u0003\u001a\u00020\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u000f\"\u0004\b\u0018\u0010\u0019R\"\u0010\u0004\u001a\u00020\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u0016\u001a\u0004\b\u001b\u0010\u000f\"\u0004\b\u001c\u0010\u0019R\"\u0010\u0006\u001a\u00020\u00058\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010\r\"\u0004\b \u0010!R\"\u0010\u0007\u001a\u00020\u00058\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\"\u0010\u001e\u001a\u0004\b#\u0010\r\"\u0004\b$\u0010!R$\u0010\t\u001a\u0004\u0018\u00010\b8\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*¨\u0006+"}, d2 = {"Ljp/tokyodisneyresort/portalapp/domain/data/OnlineCheckinNotice;", "Lio/realm/c0;", "", "id", "sort", "", "title", "url", "Ljava/util/Date;", "updatedAt", "<init>", "(IILjava/lang/String;Ljava/lang/String;Ljava/util/Date;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "I", "Zm", "setId", "(I)V", "b", "an", "setSort", "c", "Ljava/lang/String;", "getTitle", "setTitle", "(Ljava/lang/String;)V", "d", "e9", "setUrl", "e", "Ljava/util/Date;", "bn", "()Ljava/util/Date;", "setUpdatedAt", "(Ljava/util/Date;)V", "portalapp_v3.12.3_20260917_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public /* data */ class OnlineCheckinNotice extends AbstractC1490c0 implements N2 {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @c("id")
    private int id;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @c("sort")
    private int sort;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @c("title")
    private String title;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @c("url")
    private String url;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @c("updatedAt")
    private Date updatedAt;

    /* JADX WARN: Multi-variable type inference failed */
    public OnlineCheckinNotice() {
        this(0, 0, null, null, null, 31, null);
        if (this instanceof o) {
            ((o) this).Ki();
        }
    }

    /* JADX INFO: renamed from: A, reason: from getter */
    public String getUrl() {
        return this.url;
    }

    public void P1(int i) {
        this.sort = i;
    }

    public void X2(int i) {
        this.id = i;
    }

    public int Zm() {
        return getId();
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public int getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: a2, reason: from getter */
    public int getSort() {
        return this.sort;
    }

    public int an() {
        return getSort();
    }

    public Date bn() {
        return getUpdatedAt();
    }

    /* JADX INFO: renamed from: e6, reason: from getter */
    public Date getUpdatedAt() {
        return this.updatedAt;
    }

    public String e9() {
        return getUrl();
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OnlineCheckinNotice)) {
            return false;
        }
        OnlineCheckinNotice onlineCheckinNotice = (OnlineCheckinNotice) other;
        return Zm() == onlineCheckinNotice.Zm() && an() == onlineCheckinNotice.an() && t.a(getTitle(), onlineCheckinNotice.getTitle()) && t.a(e9(), onlineCheckinNotice.e9()) && t.a(bn(), onlineCheckinNotice.bn());
    }

    public String getTitle() {
        return getTitle();
    }

    public int hashCode() {
        return (((((((Integer.hashCode(Zm()) * 31) + Integer.hashCode(an())) * 31) + getTitle().hashCode()) * 31) + e9().hashCode()) * 31) + (bn() == null ? 0 : bn().hashCode());
    }

    public void i(String str) {
        this.title = str;
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public String getTitle() {
        return this.title;
    }

    public void q4(Date date) {
        this.updatedAt = date;
    }

    public String toString() {
        return "OnlineCheckinNotice(id=" + Zm() + ", sort=" + an() + ", title=" + getTitle() + ", url=" + e9() + ", updatedAt=" + bn() + ")";
    }

    public void u(String str) {
        this.url = str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ OnlineCheckinNotice(int i, int i2, String str, String str2, Date date, int i3, k kVar) {
        this((i3 & 1) != 0 ? 0 : i, (i3 & 2) != 0 ? 0 : i2, (i3 & 4) != 0 ? "" : str, (i3 & 8) != 0 ? "" : str2, (i3 & 16) != 0 ? null : date);
        if (this instanceof o) {
            ((o) this).Ki();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public OnlineCheckinNotice(int i, int i2, String str, String str2, Date date) {
        t.f(str, "title");
        t.f(str2, "url");
        if (this instanceof o) {
            ((o) this).Ki();
        }
        X2(i);
        P1(i2);
        i(str);
        u(str2);
        q4(date);
    }
}
