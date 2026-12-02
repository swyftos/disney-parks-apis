package jp.tokyodisneyresort.portalapp.domain.data;

import io.realm.AbstractC1490c0;
import io.realm.InterfaceC1487b3;
import io.realm.internal.o;
import java.util.Date;
import kotlin.Metadata;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.t;
import p050r6.c;

/* JADX INFO: compiled from: PhotoImageV2.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0011\n\u0002\u0010\u0000\n\u0002\bJ\b\u0096\b\u0018\u00002\u00020\u0001BÛ\u0001\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\u0007\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n\u0012\b\b\u0002\u0010\f\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u0014\u001a\u00020\r\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\r\u0012\b\b\u0002\u0010\u0016\u001a\u00020\n\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\n\u0012\b\b\u0002\u0010\u0018\u001a\u00020\r¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001d\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\u001d\u0010\u001eJ\u001a\u0010!\u001a\u00020\r2\b\u0010 \u001a\u0004\u0018\u00010\u001fHÖ\u0003¢\u0006\u0004\b!\u0010\"R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b#\u0010$\u001a\u0004\b%\u0010\u001c\"\u0004\b&\u0010'R\"\u0010\u0004\u001a\u00020\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b(\u0010$\u001a\u0004\b)\u0010\u001c\"\u0004\b*\u0010'R$\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b+\u0010$\u001a\u0004\b,\u0010\u001c\"\u0004\b-\u0010'R$\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b.\u0010$\u001a\u0004\b/\u0010\u001c\"\u0004\b0\u0010'R\"\u0010\b\u001a\u00020\u00078\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b1\u00102\u001a\u0004\b3\u0010\u001e\"\u0004\b4\u00105R\"\u0010\t\u001a\u00020\u00078\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b6\u00102\u001a\u0004\b7\u0010\u001e\"\u0004\b8\u00105R\"\u0010\u000b\u001a\u00020\n8\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b9\u0010:\u001a\u0004\b;\u0010<\"\u0004\b=\u0010>R\"\u0010\f\u001a\u00020\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b?\u0010$\u001a\u0004\b@\u0010\u001c\"\u0004\bA\u0010'R$\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bB\u0010C\u001a\u0004\bD\u0010E\"\u0004\bF\u0010GR$\u0010\u000f\u001a\u0004\u0018\u00010\r8\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bH\u0010C\u001a\u0004\bI\u0010E\"\u0004\bJ\u0010GR$\u0010\u0010\u001a\u0004\u0018\u00010\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bK\u0010$\u001a\u0004\bL\u0010\u001c\"\u0004\bM\u0010'R$\u0010\u0011\u001a\u0004\u0018\u00010\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bN\u0010$\u001a\u0004\bO\u0010\u001c\"\u0004\bP\u0010'R$\u0010\u0012\u001a\u0004\u0018\u00010\n8\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bQ\u0010:\u001a\u0004\bR\u0010<\"\u0004\bS\u0010>R$\u0010\u0013\u001a\u0004\u0018\u00010\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bT\u0010$\u001a\u0004\bU\u0010\u001c\"\u0004\bV\u0010'R\"\u0010\u0014\u001a\u00020\r8\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bW\u0010X\u001a\u0004\bY\u0010Z\"\u0004\b[\u0010\\R$\u0010\u0015\u001a\u0004\u0018\u00010\r8\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b]\u0010C\u001a\u0004\b^\u0010E\"\u0004\b_\u0010GR\"\u0010\u0016\u001a\u00020\n8\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b`\u0010:\u001a\u0004\ba\u0010<\"\u0004\bb\u0010>R$\u0010\u0017\u001a\u0004\u0018\u00010\n8\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bc\u0010:\u001a\u0004\bd\u0010<\"\u0004\be\u0010>R\"\u0010\u0018\u001a\u00020\r8\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bf\u0010X\u001a\u0004\bg\u0010Z\"\u0004\bh\u0010\\¨\u0006i"}, d2 = {"Ljp/tokyodisneyresort/portalapp/domain/data/PhotoImageV2;", "Lio/realm/c0;", "", "photoId", "imageUrl", "imageWithoutWaterMarkUrl", "previewVideoUrl", "", "width", "height", "Ljava/util/Date;", "shootingDateTime", "facilityCode", "", "boughtDownLoad", "boughtCd", "downloadUniqueId", "downloadImageUrl", "downloadOrderDateTime", "ridePhotoNumber", "expiration", "downloadExpiration", "expirationDate", "downloadExpirationDate", "cancelRidePhotoLink", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IILjava/util/Date;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/util/Date;Ljava/lang/String;ZLjava/lang/Boolean;Ljava/util/Date;Ljava/util/Date;Z)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "mn", "setPhotoId", "(Ljava/lang/String;)V", "b", "kn", "setImageUrl", "c", "ln", "setImageWithoutWaterMarkUrl", "d", "nn", "setPreviewVideoUrl", "e", "I", "qn", "setWidth", "(I)V", "f", "jn", "setHeight", "g", "Ljava/util/Date;", "pn", "()Ljava/util/Date;", "setShootingDateTime", "(Ljava/util/Date;)V", "h", "a4", "setFacilityCode", "i", "Ljava/lang/Boolean;", "an", "()Ljava/lang/Boolean;", "setBoughtDownLoad", "(Ljava/lang/Boolean;)V", "j", "Zm", "setBoughtCd", "k", "gn", "setDownloadUniqueId", "l", "en", "setDownloadImageUrl", "m", "fn", "setDownloadOrderDateTime", "n", "on", "setRidePhotoNumber", "o", "Z", "hn", "()Z", "setExpiration", "(Z)V", "p", "cn", "setDownloadExpiration", "q", "in", "setExpirationDate", "r", "dn", "setDownloadExpirationDate", "s", "bn", "rn", "portalapp_v3.12.3_20260917_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public /* data */ class PhotoImageV2 extends AbstractC1490c0 implements InterfaceC1487b3 {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @c("photoId")
    private String photoId;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @c("imageUrl")
    private String imageUrl;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @c("imageWithoutWaterMarkUrl")
    private String imageWithoutWaterMarkUrl;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @c("previewVideoUrl")
    private String previewVideoUrl;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @c("width")
    private int width;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @c("height")
    private int height;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @c("shootingDateTime")
    private Date shootingDateTime;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    @c("facilityCode")
    private String facilityCode;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    @c("boughtDownLoad")
    private Boolean boughtDownLoad;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    @c("boughtCd")
    private Boolean boughtCd;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    @c("downloadUniqueId")
    private String downloadUniqueId;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    @c("downloadImageUrl")
    private String downloadImageUrl;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    @c("downloadOrderDateTime")
    private Date downloadOrderDateTime;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    @c("ridePhotoNumber")
    private String ridePhotoNumber;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    @c("expiration")
    private boolean expiration;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    @c("downloadExpiration")
    private Boolean downloadExpiration;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    @c("expirationDate")
    private Date expirationDate;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    @c("downloadExpirationDate")
    private Date downloadExpirationDate;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    @c("cancelRidePhotoLink")
    private boolean cancelRidePhotoLink;

    /* JADX WARN: Multi-variable type inference failed */
    public PhotoImageV2() {
        this(null, null, null, null, 0, 0, null, null, null, null, null, null, null, null, false, null, null, null, false, 524287, null);
        if (this instanceof o) {
            ((o) this).Ki();
        }
    }

    /* JADX INFO: renamed from: A0, reason: from getter */
    public String getImageUrl() {
        return this.imageUrl;
    }

    /* JADX INFO: renamed from: B8, reason: from getter */
    public int getHeight() {
        return this.height;
    }

    /* JADX INFO: renamed from: I8, reason: from getter */
    public Date getShootingDateTime() {
        return this.shootingDateTime;
    }

    public void K0(String str) {
        this.imageUrl = str;
    }

    public void M7(String str) {
        this.downloadImageUrl = str;
    }

    /* JADX INFO: renamed from: N3, reason: from getter */
    public Date getExpirationDate() {
        return this.expirationDate;
    }

    public void O3(Date date) {
        this.expirationDate = date;
    }

    public void Of(String str) {
        this.imageWithoutWaterMarkUrl = str;
    }

    public void Ol(Boolean bool) {
        this.boughtDownLoad = bool;
    }

    /* JADX INFO: renamed from: P6, reason: from getter */
    public boolean getExpiration() {
        return this.expiration;
    }

    /* JADX INFO: renamed from: Pf, reason: from getter */
    public String getDownloadImageUrl() {
        return this.downloadImageUrl;
    }

    public void Qb(String str) {
        this.previewVideoUrl = str;
    }

    /* JADX INFO: renamed from: Qc, reason: from getter */
    public String getPreviewVideoUrl() {
        return this.previewVideoUrl;
    }

    public void Qh(boolean z) {
        this.cancelRidePhotoLink = z;
    }

    public void Sl(Date date) {
        this.downloadOrderDateTime = date;
    }

    public void Tk(int i) {
        this.height = i;
    }

    /* JADX INFO: renamed from: Tl, reason: from getter */
    public Boolean getBoughtDownLoad() {
        return this.boughtDownLoad;
    }

    /* JADX INFO: renamed from: Uk, reason: from getter */
    public Boolean getBoughtCd() {
        return this.boughtCd;
    }

    public void Va(String str) {
        this.photoId = str;
    }

    /* JADX INFO: renamed from: Ve, reason: from getter */
    public String getPhotoId() {
        return this.photoId;
    }

    /* JADX INFO: renamed from: X7, reason: from getter */
    public String getRidePhotoNumber() {
        return this.ridePhotoNumber;
    }

    /* JADX INFO: renamed from: X8, reason: from getter */
    public Date getDownloadExpirationDate() {
        return this.downloadExpirationDate;
    }

    public Boolean Zm() {
        return getBoughtCd();
    }

    public String a4() {
        return getFacilityCode();
    }

    public Boolean an() {
        return getBoughtDownLoad();
    }

    public void bj(int i) {
        this.width = i;
    }

    public boolean bn() {
        return getCancelRidePhotoLink();
    }

    /* JADX INFO: renamed from: cf, reason: from getter */
    public String getDownloadUniqueId() {
        return this.downloadUniqueId;
    }

    public Boolean cn() {
        return getDownloadExpiration();
    }

    public void d7(Date date) {
        this.shootingDateTime = date;
    }

    /* JADX INFO: renamed from: di, reason: from getter */
    public boolean getCancelRidePhotoLink() {
        return this.cancelRidePhotoLink;
    }

    public Date dn() {
        return getDownloadExpirationDate();
    }

    /* JADX INFO: renamed from: em, reason: from getter */
    public String getImageWithoutWaterMarkUrl() {
        return this.imageWithoutWaterMarkUrl;
    }

    public String en() {
        return getDownloadImageUrl();
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PhotoImageV2)) {
            return false;
        }
        PhotoImageV2 photoImageV2 = (PhotoImageV2) other;
        return t.a(mn(), photoImageV2.mn()) && t.a(kn(), photoImageV2.kn()) && t.a(ln(), photoImageV2.ln()) && t.a(nn(), photoImageV2.nn()) && qn() == photoImageV2.qn() && jn() == photoImageV2.jn() && t.a(pn(), photoImageV2.pn()) && t.a(a4(), photoImageV2.a4()) && t.a(an(), photoImageV2.an()) && t.a(Zm(), photoImageV2.Zm()) && t.a(gn(), photoImageV2.gn()) && t.a(en(), photoImageV2.en()) && t.a(fn(), photoImageV2.fn()) && t.a(on(), photoImageV2.on()) && hn() == photoImageV2.hn() && t.a(cn(), photoImageV2.cn()) && t.a(in(), photoImageV2.in()) && t.a(dn(), photoImageV2.dn()) && bn() == photoImageV2.bn();
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public String getFacilityCode() {
        return this.facilityCode;
    }

    public Date fn() {
        return getDownloadOrderDateTime();
    }

    public void g(String str) {
        this.facilityCode = str;
    }

    public void gd(Boolean bool) {
        this.boughtCd = bool;
    }

    public String gn() {
        return getDownloadUniqueId();
    }

    public int hashCode() {
        return ((((((((((((((((((((((((((((((((((((mn() == null ? 0 : mn().hashCode()) * 31) + kn().hashCode()) * 31) + (ln() == null ? 0 : ln().hashCode())) * 31) + (nn() == null ? 0 : nn().hashCode())) * 31) + Integer.hashCode(qn())) * 31) + Integer.hashCode(jn())) * 31) + pn().hashCode()) * 31) + a4().hashCode()) * 31) + (an() == null ? 0 : an().hashCode())) * 31) + (Zm() == null ? 0 : Zm().hashCode())) * 31) + (gn() == null ? 0 : gn().hashCode())) * 31) + (en() == null ? 0 : en().hashCode())) * 31) + (fn() == null ? 0 : fn().hashCode())) * 31) + (on() == null ? 0 : on().hashCode())) * 31) + Boolean.hashCode(hn())) * 31) + (cn() == null ? 0 : cn().hashCode())) * 31) + in().hashCode()) * 31) + (dn() != null ? dn().hashCode() : 0)) * 31) + Boolean.hashCode(bn());
    }

    public void hm(boolean z) {
        this.expiration = z;
    }

    public boolean hn() {
        return getExpiration();
    }

    public Date in() {
        return getExpirationDate();
    }

    public int jn() {
        return getHeight();
    }

    public String kn() {
        return getImageUrl();
    }

    public void lh(String str) {
        this.ridePhotoNumber = str;
    }

    public String ln() {
        return getImageWithoutWaterMarkUrl();
    }

    public String mn() {
        return getPhotoId();
    }

    public String nn() {
        return getPreviewVideoUrl();
    }

    public String on() {
        return getRidePhotoNumber();
    }

    public Date pn() {
        return getShootingDateTime();
    }

    public int qn() {
        return getWidth();
    }

    public void r7(String str) {
        this.downloadUniqueId = str;
    }

    public void rn(boolean z) {
        Qh(z);
    }

    public String toString() {
        return "PhotoImageV2(photoId=" + mn() + ", imageUrl=" + kn() + ", imageWithoutWaterMarkUrl=" + ln() + ", previewVideoUrl=" + nn() + ", width=" + qn() + ", height=" + jn() + ", shootingDateTime=" + pn() + ", facilityCode=" + a4() + ", boughtDownLoad=" + an() + ", boughtCd=" + Zm() + ", downloadUniqueId=" + gn() + ", downloadImageUrl=" + en() + ", downloadOrderDateTime=" + fn() + ", ridePhotoNumber=" + on() + ", expiration=" + hn() + ", downloadExpiration=" + cn() + ", expirationDate=" + in() + ", downloadExpirationDate=" + dn() + ", cancelRidePhotoLink=" + bn() + ")";
    }

    /* JADX INFO: renamed from: v6, reason: from getter */
    public Boolean getDownloadExpiration() {
        return this.downloadExpiration;
    }

    /* JADX INFO: renamed from: yi, reason: from getter */
    public int getWidth() {
        return this.width;
    }

    /* JADX INFO: renamed from: yl, reason: from getter */
    public Date getDownloadOrderDateTime() {
        return this.downloadOrderDateTime;
    }

    public void z5(Boolean bool) {
        this.downloadExpiration = bool;
    }

    public void zc(Date date) {
        this.downloadExpirationDate = date;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ PhotoImageV2(String str, String str2, String str3, String str4, int i, int i2, Date date, String str5, Boolean bool, Boolean bool2, String str6, String str7, Date date2, String str8, boolean z, Boolean bool3, Date date3, Date date4, boolean z2, int i3, k kVar) {
        this((i3 & 1) != 0 ? null : str, (i3 & 2) != 0 ? "" : str2, (i3 & 4) != 0 ? null : str3, (i3 & 8) != 0 ? null : str4, (i3 & 16) != 0 ? 0 : i, (i3 & 32) != 0 ? 0 : i2, (i3 & 64) != 0 ? new Date() : date, (i3 & 128) == 0 ? str5 : "", (i3 & 256) != 0 ? null : bool, (i3 & 512) != 0 ? null : bool2, (i3 & 1024) != 0 ? null : str6, (i3 & 2048) != 0 ? null : str7, (i3 & 4096) != 0 ? null : date2, (i3 & 8192) != 0 ? null : str8, (i3 & 16384) != 0 ? false : z, (i3 & 32768) != 0 ? null : bool3, (i3 & 65536) != 0 ? new Date() : date3, (i3 & 131072) != 0 ? null : date4, (i3 & 262144) != 0 ? false : z2);
        if (this instanceof o) {
            ((o) this).Ki();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public PhotoImageV2(String str, String str2, String str3, String str4, int i, int i2, Date date, String str5, Boolean bool, Boolean bool2, String str6, String str7, Date date2, String str8, boolean z, Boolean bool3, Date date3, Date date4, boolean z2) {
        t.f(str2, "imageUrl");
        t.f(date, "shootingDateTime");
        t.f(str5, "facilityCode");
        t.f(date3, "expirationDate");
        if (this instanceof o) {
            ((o) this).Ki();
        }
        Va(str);
        K0(str2);
        Of(str3);
        Qb(str4);
        bj(i);
        Tk(i2);
        d7(date);
        g(str5);
        Ol(bool);
        gd(bool2);
        r7(str6);
        M7(str7);
        Sl(date2);
        lh(str8);
        hm(z);
        z5(bool3);
        O3(date3);
        zc(date4);
        Qh(z2);
    }
}
