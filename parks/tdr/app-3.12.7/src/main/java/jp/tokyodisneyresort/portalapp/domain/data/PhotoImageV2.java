package jp.tokyodisneyresort.portalapp.domain.data;

import io.realm.AbstractC3465c0;
import io.realm.InterfaceC3486f3;
import io.realm.internal.o;
import java.util.Date;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;
import p177n6.c;

/* JADX INFO: compiled from: PhotoImageV2.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0011\n\u0002\u0010\u0000\n\u0002\bJ\b\u0096\b\u0018\u00002\u00020\u0001BÛ\u0001\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\u0007\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n\u0012\b\b\u0002\u0010\f\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u0014\u001a\u00020\r\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\r\u0012\b\b\u0002\u0010\u0016\u001a\u00020\n\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\n\u0012\b\b\u0002\u0010\u0018\u001a\u00020\r¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001d\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\u001d\u0010\u001eJ\u001a\u0010!\u001a\u00020\r2\b\u0010 \u001a\u0004\u0018\u00010\u001fHÖ\u0003¢\u0006\u0004\b!\u0010\"R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b#\u0010$\u001a\u0004\b%\u0010\u001c\"\u0004\b&\u0010'R\"\u0010\u0004\u001a\u00020\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b(\u0010$\u001a\u0004\b)\u0010\u001c\"\u0004\b*\u0010'R$\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b+\u0010$\u001a\u0004\b,\u0010\u001c\"\u0004\b-\u0010'R$\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b.\u0010$\u001a\u0004\b/\u0010\u001c\"\u0004\b0\u0010'R\"\u0010\b\u001a\u00020\u00078\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b1\u00102\u001a\u0004\b3\u0010\u001e\"\u0004\b4\u00105R\"\u0010\t\u001a\u00020\u00078\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b6\u00102\u001a\u0004\b7\u0010\u001e\"\u0004\b8\u00105R\"\u0010\u000b\u001a\u00020\n8\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b9\u0010:\u001a\u0004\b;\u0010<\"\u0004\b=\u0010>R\"\u0010\f\u001a\u00020\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b?\u0010$\u001a\u0004\b@\u0010\u001c\"\u0004\bA\u0010'R$\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bB\u0010C\u001a\u0004\bD\u0010E\"\u0004\bF\u0010GR$\u0010\u000f\u001a\u0004\u0018\u00010\r8\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bH\u0010C\u001a\u0004\bI\u0010E\"\u0004\bJ\u0010GR$\u0010\u0010\u001a\u0004\u0018\u00010\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bK\u0010$\u001a\u0004\bL\u0010\u001c\"\u0004\bM\u0010'R$\u0010\u0011\u001a\u0004\u0018\u00010\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bN\u0010$\u001a\u0004\bO\u0010\u001c\"\u0004\bP\u0010'R$\u0010\u0012\u001a\u0004\u0018\u00010\n8\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bQ\u0010:\u001a\u0004\bR\u0010<\"\u0004\bS\u0010>R$\u0010\u0013\u001a\u0004\u0018\u00010\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bT\u0010$\u001a\u0004\bU\u0010\u001c\"\u0004\bV\u0010'R\"\u0010\u0014\u001a\u00020\r8\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bW\u0010X\u001a\u0004\bY\u0010Z\"\u0004\b[\u0010\\R$\u0010\u0015\u001a\u0004\u0018\u00010\r8\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b]\u0010C\u001a\u0004\b^\u0010E\"\u0004\b_\u0010GR\"\u0010\u0016\u001a\u00020\n8\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b`\u0010:\u001a\u0004\ba\u0010<\"\u0004\bb\u0010>R$\u0010\u0017\u001a\u0004\u0018\u00010\n8\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bc\u0010:\u001a\u0004\bd\u0010<\"\u0004\be\u0010>R\"\u0010\u0018\u001a\u00020\r8\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bf\u0010X\u001a\u0004\bg\u0010Z\"\u0004\bh\u0010\\¨\u0006i"}, d2 = {"Ljp/tokyodisneyresort/portalapp/domain/data/PhotoImageV2;", "Lio/realm/c0;", "", "photoId", "imageUrl", "imageWithoutWaterMarkUrl", "previewVideoUrl", "", "width", "height", "Ljava/util/Date;", "shootingDateTime", "facilityCode", "", "boughtDownLoad", "boughtCd", "downloadUniqueId", "downloadImageUrl", "downloadOrderDateTime", "ridePhotoNumber", "expiration", "downloadExpiration", "expirationDate", "downloadExpirationDate", "cancelRidePhotoLink", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IILjava/util/Date;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/util/Date;Ljava/lang/String;ZLjava/lang/Boolean;Ljava/util/Date;Ljava/util/Date;Z)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "Sn", "setPhotoId", "(Ljava/lang/String;)V", "b", "Qn", "setImageUrl", "c", "Rn", "setImageWithoutWaterMarkUrl", "d", "Tn", "setPreviewVideoUrl", "e", "I", "Wn", "setWidth", "(I)V", "f", "Pn", "setHeight", "g", "Ljava/util/Date;", "Vn", "()Ljava/util/Date;", "setShootingDateTime", "(Ljava/util/Date;)V", "h", "a4", "setFacilityCode", "i", "Ljava/lang/Boolean;", "Gn", "()Ljava/lang/Boolean;", "setBoughtDownLoad", "(Ljava/lang/Boolean;)V", "j", "Fn", "setBoughtCd", "k", "Mn", "setDownloadUniqueId", "l", "Kn", "setDownloadImageUrl", "m", "Ln", "setDownloadOrderDateTime", "n", "Un", "setRidePhotoNumber", "o", "Z", "Nn", "()Z", "setExpiration", "(Z)V", "p", "In", "setDownloadExpiration", "q", "On", "setExpirationDate", "r", "Jn", "setDownloadExpirationDate", "s", "Hn", "Xn", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public /* data */ class PhotoImageV2 extends AbstractC3465c0 implements InterfaceC3486f3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @c("photoId")
    private String photoId;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @c("imageUrl")
    private String imageUrl;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @c("imageWithoutWaterMarkUrl")
    private String imageWithoutWaterMarkUrl;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    @c("previewVideoUrl")
    private String previewVideoUrl;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    @c("width")
    private int width;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    @c("height")
    private int height;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    @c("shootingDateTime")
    private Date shootingDateTime;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    @c("facilityCode")
    private String facilityCode;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    @c("boughtDownLoad")
    private Boolean boughtDownLoad;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    @c("boughtCd")
    private Boolean boughtCd;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    @c("downloadUniqueId")
    private String downloadUniqueId;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    @c("downloadImageUrl")
    private String downloadImageUrl;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    @c("downloadOrderDateTime")
    private Date downloadOrderDateTime;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
    @c("ridePhotoNumber")
    private String ridePhotoNumber;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    @c("expiration")
    private boolean expiration;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    @c("downloadExpiration")
    private Boolean downloadExpiration;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    @c("expirationDate")
    private Date expirationDate;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    @c("downloadExpirationDate")
    private Date downloadExpirationDate;

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
    @c("cancelRidePhotoLink")
    private boolean cancelRidePhotoLink;

    /* JADX WARN: Multi-variable type inference failed */
    public PhotoImageV2() {
        this(null, null, null, null, 0, 0, null, null, null, null, null, null, null, null, false, null, null, null, false, 524287, null);
        if (this instanceof o) {
            ((o) this).jj();
        }
    }

    /* JADX INFO: renamed from: A0, reason: from getter */
    public String getImageUrl() {
        return this.imageUrl;
    }

    public void Bj(int i10) {
        this.width = i10;
    }

    /* JADX INFO: renamed from: F8, reason: from getter */
    public int getHeight() {
        return this.height;
    }

    public Boolean Fn() {
        return getBoughtCd();
    }

    public void Gh(String str) {
        this.ridePhotoNumber = str;
    }

    public Boolean Gn() {
        return getBoughtDownLoad();
    }

    public boolean Hn() {
        return getCancelRidePhotoLink();
    }

    /* JADX INFO: renamed from: Im, reason: from getter */
    public String getImageWithoutWaterMarkUrl() {
        return this.imageWithoutWaterMarkUrl;
    }

    public Boolean In() {
        return getDownloadExpiration();
    }

    public Date Jn() {
        return getDownloadExpirationDate();
    }

    public void K0(String str) {
        this.imageUrl = str;
    }

    public String Kn() {
        return getDownloadImageUrl();
    }

    public void Lm(boolean z10) {
        this.expiration = z10;
    }

    public Date Ln() {
        return getDownloadOrderDateTime();
    }

    /* JADX INFO: renamed from: M8, reason: from getter */
    public Date getShootingDateTime() {
        return this.shootingDateTime;
    }

    public void Mc(Date date) {
        this.downloadExpirationDate = date;
    }

    public String Mn() {
        return getDownloadUniqueId();
    }

    /* JADX INFO: renamed from: N3, reason: from getter */
    public Date getExpirationDate() {
        return this.expirationDate;
    }

    public boolean Nn() {
        return getExpiration();
    }

    public void O3(Date date) {
        this.expirationDate = date;
    }

    public void O7(String str) {
        this.downloadImageUrl = str;
    }

    public Date On() {
        return getExpirationDate();
    }

    /* JADX INFO: renamed from: P6, reason: from getter */
    public boolean getExpiration() {
        return this.expiration;
    }

    public int Pn() {
        return getHeight();
    }

    public String Qn() {
        return getImageUrl();
    }

    public String Rn() {
        return getImageWithoutWaterMarkUrl();
    }

    public String Sn() {
        return getPhotoId();
    }

    public String Tn() {
        return getPreviewVideoUrl();
    }

    public String Un() {
        return getRidePhotoNumber();
    }

    public Date Vn() {
        return getShootingDateTime();
    }

    /* JADX INFO: renamed from: Wi, reason: from getter */
    public int getWidth() {
        return this.width;
    }

    public int Wn() {
        return getWidth();
    }

    public void Xn(boolean z10) {
        mi(z10);
    }

    public String a4() {
        return getFacilityCode();
    }

    /* JADX INFO: renamed from: a8, reason: from getter */
    public String getRidePhotoNumber() {
        return this.ridePhotoNumber;
    }

    /* JADX INFO: renamed from: b9, reason: from getter */
    public Date getDownloadExpirationDate() {
        return this.downloadExpirationDate;
    }

    public void bc(String str) {
        this.previewVideoUrl = str;
    }

    /* JADX INFO: renamed from: bm, reason: from getter */
    public Date getDownloadOrderDateTime() {
        return this.downloadOrderDateTime;
    }

    /* JADX INFO: renamed from: dd, reason: from getter */
    public String getPreviewVideoUrl() {
        return this.previewVideoUrl;
    }

    public void e7(Date date) {
        this.shootingDateTime = date;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PhotoImageV2)) {
            return false;
        }
        PhotoImageV2 photoImageV2 = (PhotoImageV2) other;
        return C4448t.a(Sn(), photoImageV2.Sn()) && C4448t.a(Qn(), photoImageV2.Qn()) && C4448t.a(Rn(), photoImageV2.Rn()) && C4448t.a(Tn(), photoImageV2.Tn()) && Wn() == photoImageV2.Wn() && Pn() == photoImageV2.Pn() && C4448t.a(Vn(), photoImageV2.Vn()) && C4448t.a(a4(), photoImageV2.a4()) && C4448t.a(Gn(), photoImageV2.Gn()) && C4448t.a(Fn(), photoImageV2.Fn()) && C4448t.a(Mn(), photoImageV2.Mn()) && C4448t.a(Kn(), photoImageV2.Kn()) && C4448t.a(Ln(), photoImageV2.Ln()) && C4448t.a(Un(), photoImageV2.Un()) && Nn() == photoImageV2.Nn() && C4448t.a(In(), photoImageV2.In()) && C4448t.a(On(), photoImageV2.On()) && C4448t.a(Jn(), photoImageV2.Jn()) && Hn() == photoImageV2.Hn();
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public String getFacilityCode() {
        return this.facilityCode;
    }

    public void fb(String str) {
        this.photoId = str;
    }

    public void fg(String str) {
        this.imageWithoutWaterMarkUrl = str;
    }

    public void g(String str) {
        this.facilityCode = str;
    }

    /* JADX INFO: renamed from: gg, reason: from getter */
    public String getDownloadImageUrl() {
        return this.downloadImageUrl;
    }

    public int hashCode() {
        return ((((((((((((((((((((((((((((((((((((Sn() == null ? 0 : Sn().hashCode()) * 31) + Qn().hashCode()) * 31) + (Rn() == null ? 0 : Rn().hashCode())) * 31) + (Tn() == null ? 0 : Tn().hashCode())) * 31) + Integer.hashCode(Wn())) * 31) + Integer.hashCode(Pn())) * 31) + Vn().hashCode()) * 31) + a4().hashCode()) * 31) + (Gn() == null ? 0 : Gn().hashCode())) * 31) + (Fn() == null ? 0 : Fn().hashCode())) * 31) + (Mn() == null ? 0 : Mn().hashCode())) * 31) + (Kn() == null ? 0 : Kn().hashCode())) * 31) + (Ln() == null ? 0 : Ln().hashCode())) * 31) + (Un() == null ? 0 : Un().hashCode())) * 31) + Boolean.hashCode(Nn())) * 31) + (In() == null ? 0 : In().hashCode())) * 31) + On().hashCode()) * 31) + (Jn() != null ? Jn().hashCode() : 0)) * 31) + Boolean.hashCode(Hn());
    }

    /* JADX INFO: renamed from: lf, reason: from getter */
    public String getPhotoId() {
        return this.photoId;
    }

    public void mi(boolean z10) {
        this.cancelRidePhotoLink = z10;
    }

    public void rm(Boolean bool) {
        this.boughtDownLoad = bool;
    }

    public void s7(String str) {
        this.downloadUniqueId = str;
    }

    /* JADX INFO: renamed from: sf, reason: from getter */
    public String getDownloadUniqueId() {
        return this.downloadUniqueId;
    }

    public String toString() {
        return "PhotoImageV2(photoId=" + Sn() + ", imageUrl=" + Qn() + ", imageWithoutWaterMarkUrl=" + Rn() + ", previewVideoUrl=" + Tn() + ", width=" + Wn() + ", height=" + Pn() + ", shootingDateTime=" + Vn() + ", facilityCode=" + a4() + ", boughtDownLoad=" + Gn() + ", boughtCd=" + Fn() + ", downloadUniqueId=" + Mn() + ", downloadImageUrl=" + Kn() + ", downloadOrderDateTime=" + Ln() + ", ridePhotoNumber=" + Un() + ", expiration=" + Nn() + ", downloadExpiration=" + In() + ", expirationDate=" + On() + ", downloadExpirationDate=" + Jn() + ", cancelRidePhotoLink=" + Hn() + ")";
    }

    public void ud(Boolean bool) {
        this.boughtCd = bool;
    }

    /* JADX INFO: renamed from: v6, reason: from getter */
    public Boolean getDownloadExpiration() {
        return this.downloadExpiration;
    }

    public void vl(int i10) {
        this.height = i10;
    }

    public void vm(Date date) {
        this.downloadOrderDateTime = date;
    }

    /* JADX INFO: renamed from: wl, reason: from getter */
    public Boolean getBoughtCd() {
        return this.boughtCd;
    }

    /* JADX INFO: renamed from: wm, reason: from getter */
    public Boolean getBoughtDownLoad() {
        return this.boughtDownLoad;
    }

    public void z5(Boolean bool) {
        this.downloadExpiration = bool;
    }

    /* JADX INFO: renamed from: zi, reason: from getter */
    public boolean getCancelRidePhotoLink() {
        return this.cancelRidePhotoLink;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ PhotoImageV2(String str, String str2, String str3, String str4, int i10, int i11, Date date, String str5, Boolean bool, Boolean bool2, String str6, String str7, Date date2, String str8, boolean z10, Boolean bool3, Date date3, Date date4, boolean z11, int i12, C4440k c4440k) {
        this((i12 & 1) != 0 ? null : str, (i12 & 2) != 0 ? "" : str2, (i12 & 4) != 0 ? null : str3, (i12 & 8) != 0 ? null : str4, (i12 & 16) != 0 ? 0 : i10, (i12 & 32) != 0 ? 0 : i11, (i12 & 64) != 0 ? new Date() : date, (i12 & 128) == 0 ? str5 : "", (i12 & 256) != 0 ? null : bool, (i12 & 512) != 0 ? null : bool2, (i12 & 1024) != 0 ? null : str6, (i12 & 2048) != 0 ? null : str7, (i12 & 4096) != 0 ? null : date2, (i12 & 8192) != 0 ? null : str8, (i12 & 16384) != 0 ? false : z10, (i12 & 32768) != 0 ? null : bool3, (i12 & 65536) != 0 ? new Date() : date3, (i12 & 131072) != 0 ? null : date4, (i12 & 262144) != 0 ? false : z11);
        if (this instanceof o) {
            ((o) this).jj();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public PhotoImageV2(String str, String imageUrl, String str2, String str3, int i10, int i11, Date shootingDateTime, String facilityCode, Boolean bool, Boolean bool2, String str4, String str5, Date date, String str6, boolean z10, Boolean bool3, Date expirationDate, Date date2, boolean z11) {
        C4448t.f(imageUrl, "imageUrl");
        C4448t.f(shootingDateTime, "shootingDateTime");
        C4448t.f(facilityCode, "facilityCode");
        C4448t.f(expirationDate, "expirationDate");
        if (this instanceof o) {
            ((o) this).jj();
        }
        fb(str);
        K0(imageUrl);
        fg(str2);
        bc(str3);
        Bj(i10);
        vl(i11);
        e7(shootingDateTime);
        g(facilityCode);
        rm(bool);
        ud(bool2);
        s7(str4);
        O7(str5);
        vm(date);
        Gh(str6);
        Lm(z10);
        z5(bool3);
        O3(expirationDate);
        Mc(date2);
        mi(z11);
    }
}
