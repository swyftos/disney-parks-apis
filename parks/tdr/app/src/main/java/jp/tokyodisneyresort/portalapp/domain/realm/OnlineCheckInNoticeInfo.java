package jp.tokyodisneyresort.portalapp.domain.realm;

import io.realm.AbstractC1490c0;
import io.realm.G4;
import io.realm.internal.o;
import java.util.Date;
import kotlin.Metadata;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.t;

/* JADX INFO: compiled from: OnlineCheckInNoticeInfo.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0002\b \b\u0096\b\u0018\u00002\u00020\u0001BE\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0005\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\n2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\"\u0010\u0003\u001a\u00020\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0011\"\u0004\b\u0019\u0010\u001aR\"\u0010\u0004\u001a\u00020\u00028\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u0017\u001a\u0004\b\u001c\u0010\u0011\"\u0004\b\u001d\u0010\u001aR\"\u0010\u0006\u001a\u00020\u00058\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010\u000f\"\u0004\b!\u0010\"R\"\u0010\u0007\u001a\u00020\u00058\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b#\u0010\u001f\u001a\u0004\b$\u0010\u000f\"\u0004\b%\u0010\"R$\u0010\t\u001a\u0004\u0018\u00010\b8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R\"\u0010\u000b\u001a\u00020\n8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/\"\u0004\b0\u00101¨\u00062"}, d2 = {"Ljp/tokyodisneyresort/portalapp/domain/realm/OnlineCheckInNoticeInfo;", "Lio/realm/c0;", "", "id", "sort", "", "title", "url", "Ljava/util/Date;", "updatedAt", "", "isRead", "<init>", "(IILjava/lang/String;Ljava/lang/String;Ljava/util/Date;Z)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "a", "I", "Zm", "setId", "(I)V", "b", "an", "en", "c", "Ljava/lang/String;", "getTitle", "fn", "(Ljava/lang/String;)V", "d", "e9", "hn", "e", "Ljava/util/Date;", "bn", "()Ljava/util/Date;", "gn", "(Ljava/util/Date;)V", "f", "Z", "cn", "()Z", "dn", "(Z)V", "portalapp_v3.12.3_20260917_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public /* data */ class OnlineCheckInNoticeInfo extends AbstractC1490c0 implements G4 {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private int id;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private int sort;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private String title;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private String url;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private Date updatedAt;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private boolean isRead;

    /* JADX WARN: Multi-variable type inference failed */
    public OnlineCheckInNoticeInfo() {
        this(0, 0, null, null, null, false, 63, null);
        if (this instanceof o) {
            ((o) this).Ki();
        }
    }

    /* JADX INFO: renamed from: A, reason: from getter */
    public String getUrl() {
        return this.url;
    }

    public void Mj(boolean z) {
        this.isRead = z;
    }

    public void P1(int i) {
        this.sort = i;
    }

    /* JADX INFO: renamed from: T7, reason: from getter */
    public boolean getIsRead() {
        return this.isRead;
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

    public boolean cn() {
        return getIsRead();
    }

    public void dn(boolean z) {
        Mj(z);
    }

    /* JADX INFO: renamed from: e6, reason: from getter */
    public Date getUpdatedAt() {
        return this.updatedAt;
    }

    public String e9() {
        return getUrl();
    }

    public void en(int i) {
        P1(i);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OnlineCheckInNoticeInfo)) {
            return false;
        }
        OnlineCheckInNoticeInfo onlineCheckInNoticeInfo = (OnlineCheckInNoticeInfo) other;
        return Zm() == onlineCheckInNoticeInfo.Zm() && an() == onlineCheckInNoticeInfo.an() && t.a(getTitle(), onlineCheckInNoticeInfo.getTitle()) && t.a(e9(), onlineCheckInNoticeInfo.e9()) && t.a(bn(), onlineCheckInNoticeInfo.bn()) && cn() == onlineCheckInNoticeInfo.cn();
    }

    public void fn(String str) {
        t.f(str, "<set-?>");
        i(str);
    }

    public String getTitle() {
        return getTitle();
    }

    public void gn(Date date) {
        q4(date);
    }

    public int hashCode() {
        return (((((((((Integer.hashCode(Zm()) * 31) + Integer.hashCode(an())) * 31) + getTitle().hashCode()) * 31) + e9().hashCode()) * 31) + (bn() == null ? 0 : bn().hashCode())) * 31) + Boolean.hashCode(cn());
    }

    public void hn(String str) {
        t.f(str, "<set-?>");
        u(str);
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
        return "OnlineCheckInNoticeInfo(id=" + Zm() + ", sort=" + an() + ", title=" + getTitle() + ", url=" + e9() + ", updatedAt=" + bn() + ", isRead=" + cn() + ")";
    }

    public void u(String str) {
        this.url = str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ OnlineCheckInNoticeInfo(int i, int i2, String str, String str2, Date date, boolean z, int i3, k kVar) {
        this((i3 & 1) != 0 ? 0 : i, (i3 & 2) != 0 ? 0 : i2, (i3 & 4) != 0 ? "" : str, (i3 & 8) != 0 ? "" : str2, (i3 & 16) != 0 ? null : date, (i3 & 32) != 0 ? false : z);
        if (this instanceof o) {
            ((o) this).Ki();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public OnlineCheckInNoticeInfo(int i, int i2, String str, String str2, Date date, boolean z) {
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
        Mj(z);
    }
}
