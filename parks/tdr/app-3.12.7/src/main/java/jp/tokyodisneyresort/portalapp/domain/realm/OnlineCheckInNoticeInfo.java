package jp.tokyodisneyresort.portalapp.domain.realm;

import io.realm.AbstractC3465c0;
import io.realm.M4;
import io.realm.internal.o;
import java.util.Date;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: compiled from: OnlineCheckInNoticeInfo.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0002\b \b\u0096\b\u0018\u00002\u00020\u0001BE\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0005\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\n2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\"\u0010\u0003\u001a\u00020\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0011\"\u0004\b\u0019\u0010\u001aR\"\u0010\u0004\u001a\u00020\u00028\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u0017\u001a\u0004\b\u001c\u0010\u0011\"\u0004\b\u001d\u0010\u001aR\"\u0010\u0006\u001a\u00020\u00058\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010\u000f\"\u0004\b!\u0010\"R\"\u0010\u0007\u001a\u00020\u00058\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b#\u0010\u001f\u001a\u0004\b$\u0010\u000f\"\u0004\b%\u0010\"R$\u0010\t\u001a\u0004\u0018\u00010\b8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R\"\u0010\u000b\u001a\u00020\n8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/\"\u0004\b0\u00101¨\u00062"}, d2 = {"Ljp/tokyodisneyresort/portalapp/domain/realm/OnlineCheckInNoticeInfo;", "Lio/realm/c0;", "", "id", "sort", "", "title", "url", "Ljava/util/Date;", "updatedAt", "", "isRead", "<init>", "(IILjava/lang/String;Ljava/lang/String;Ljava/util/Date;Z)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "a", "I", "Fn", "setId", "(I)V", "b", "Gn", "Kn", "c", "Ljava/lang/String;", "getTitle", "Ln", "(Ljava/lang/String;)V", "d", "i9", "Nn", "e", "Ljava/util/Date;", "Hn", "()Ljava/util/Date;", "Mn", "(Ljava/util/Date;)V", "f", "Z", "In", "()Z", "Jn", "(Z)V", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public /* data */ class OnlineCheckInNoticeInfo extends AbstractC3465c0 implements M4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private int id;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private int sort;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private String title;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private String url;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private Date updatedAt;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private boolean isRead;

    /* JADX WARN: Multi-variable type inference failed */
    public OnlineCheckInNoticeInfo() {
        this(0, 0, null, null, null, false, 63, null);
        if (this instanceof o) {
            ((o) this).jj();
        }
    }

    /* JADX INFO: renamed from: A, reason: from getter */
    public String getUrl() {
        return this.url;
    }

    public int Fn() {
        return getId();
    }

    public int Gn() {
        return getSort();
    }

    public Date Hn() {
        return getUpdatedAt();
    }

    public boolean In() {
        return getIsRead();
    }

    public void Jn(boolean z10) {
        mk(z10);
    }

    public void Kn(int i10) {
        R1(i10);
    }

    public void Ln(String str) {
        C4448t.f(str, "<set-?>");
        h(str);
    }

    public void Mn(Date date) {
        q4(date);
    }

    public void Nn(String str) {
        C4448t.f(str, "<set-?>");
        u(str);
    }

    public void R1(int i10) {
        this.sort = i10;
    }

    /* JADX INFO: renamed from: W7, reason: from getter */
    public boolean getIsRead() {
        return this.isRead;
    }

    public void X2(int i10) {
        this.id = i10;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public int getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: b2, reason: from getter */
    public int getSort() {
        return this.sort;
    }

    /* JADX INFO: renamed from: e6, reason: from getter */
    public Date getUpdatedAt() {
        return this.updatedAt;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OnlineCheckInNoticeInfo)) {
            return false;
        }
        OnlineCheckInNoticeInfo onlineCheckInNoticeInfo = (OnlineCheckInNoticeInfo) other;
        return Fn() == onlineCheckInNoticeInfo.Fn() && Gn() == onlineCheckInNoticeInfo.Gn() && C4448t.a(getTitle(), onlineCheckInNoticeInfo.getTitle()) && C4448t.a(i9(), onlineCheckInNoticeInfo.i9()) && C4448t.a(Hn(), onlineCheckInNoticeInfo.Hn()) && In() == onlineCheckInNoticeInfo.In();
    }

    public String getTitle() {
        return getTitle();
    }

    public void h(String str) {
        this.title = str;
    }

    public int hashCode() {
        return (((((((((Integer.hashCode(Fn()) * 31) + Integer.hashCode(Gn())) * 31) + getTitle().hashCode()) * 31) + i9().hashCode()) * 31) + (Hn() == null ? 0 : Hn().hashCode())) * 31) + Boolean.hashCode(In());
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public String getTitle() {
        return this.title;
    }

    public String i9() {
        return getUrl();
    }

    public void mk(boolean z10) {
        this.isRead = z10;
    }

    public void q4(Date date) {
        this.updatedAt = date;
    }

    public String toString() {
        return "OnlineCheckInNoticeInfo(id=" + Fn() + ", sort=" + Gn() + ", title=" + getTitle() + ", url=" + i9() + ", updatedAt=" + Hn() + ", isRead=" + In() + ")";
    }

    public void u(String str) {
        this.url = str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ OnlineCheckInNoticeInfo(int i10, int i11, String str, String str2, Date date, boolean z10, int i12, C4440k c4440k) {
        this((i12 & 1) != 0 ? 0 : i10, (i12 & 2) != 0 ? 0 : i11, (i12 & 4) != 0 ? "" : str, (i12 & 8) != 0 ? "" : str2, (i12 & 16) != 0 ? null : date, (i12 & 32) != 0 ? false : z10);
        if (this instanceof o) {
            ((o) this).jj();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public OnlineCheckInNoticeInfo(int i10, int i11, String title, String url, Date date, boolean z10) {
        C4448t.f(title, "title");
        C4448t.f(url, "url");
        if (this instanceof o) {
            ((o) this).jj();
        }
        X2(i10);
        R1(i11);
        h(title);
        u(url);
        q4(date);
        mk(z10);
    }
}
