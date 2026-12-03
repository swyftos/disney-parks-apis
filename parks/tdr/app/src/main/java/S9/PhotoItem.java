package S9;

import java.util.Date;
import jp.tokyodisneyresort.portalapp.domain.data.PhotoFacility;
import jp.tokyodisneyresort.portalapp.domain.data.PhotoImageV2;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1338k;
import p032kotlin.jvm.internal.C1346t;

/* JADX INFO: renamed from: S9.M, reason: from toString */
/* JADX INFO: compiled from: PhotoItem.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b5\b\u0086\b\u0018\u0000 G2\u00020\u0001:\u0001\u001dBñ\u0001\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u0018\u0012\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\u001b\u0010\u001cJú\u0001\u0010\u001d\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\b\u001a\u00020\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f2\b\b\u0002\u0010\u000e\u001a\u00020\u00022\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u00182\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u0007HÆ\u0001¢\u0006\u0004\b\u001d\u0010\u001eJ\u0010\u0010\u001f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001f\u0010 J\u0010\u0010\"\u001a\u00020!HÖ\u0001¢\u0006\u0004\b\"\u0010#J\u001a\u0010%\u001a\u00020\u00072\b\u0010$\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b%\u0010&R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001d\u0010'\u001a\u0004\b(\u0010 R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b-\u0010*\u001a\u0004\b.\u0010,R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b/\u00100\u001a\u0004\b1\u00102R\u0019\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b3\u0010'\u001a\u0004\b4\u0010 R\u0019\u0010\n\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b5\u0010'\u001a\u0004\b6\u0010 R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b7\u0010'\u001a\u0004\b8\u0010 R\u0019\u0010\r\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b9\u0010:\u001a\u0004\b;\u0010<R\u0017\u0010\u000e\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b=\u0010'\u001a\u0004\b>\u0010 R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b1\u0010'\u001a\u0004\b?\u0010 R\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b.\u0010'\u001a\u0004\b@\u0010 R\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b8\u0010A\u001a\u0004\b/\u0010BR\u0019\u0010\u0012\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b4\u0010A\u001a\u0004\b-\u0010BR\u0019\u0010\u0013\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b6\u0010*\u001a\u0004\b=\u0010,R\u0019\u0010\u0014\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b;\u0010A\u001a\u0004\b5\u0010BR\u0019\u0010\u0015\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\bC\u0010*\u001a\u0004\b7\u0010,R\u0019\u0010\u0016\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\bD\u0010'\u001a\u0004\bE\u0010 R\u0019\u0010\u0017\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b(\u0010'\u001a\u0004\b9\u0010 R\u0019\u0010\u0019\u001a\u0004\u0018\u00010\u00188\u0006¢\u0006\f\n\u0004\b>\u0010F\u001a\u0004\bG\u0010HR\u0019\u0010\u001a\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b?\u0010A\u001a\u0004\b3\u0010BR*\u0010L\u001a\u00020\u00072\u0006\u0010I\u001a\u00020\u00078F@FX\u0086\u000e¢\u0006\u0012\n\u0004\b@\u00100\u001a\u0004\bD\u00102\"\u0004\bJ\u0010KR\"\u0010M\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bE\u00100\u001a\u0004\bM\u00102\"\u0004\bN\u0010KR\u0011\u0010O\u001a\u00020\u00028F¢\u0006\u0006\u001a\u0004\bC\u0010 R\u0011\u0010Q\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\bP\u00102R\u0011\u0010S\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\bR\u00102R\u0011\u0010U\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\bT\u00102¨\u0006V"}, d2 = {"LS9/M;", "", "", "photoId", "Ljava/util/Date;", "shootingDateTime", "expirationDate", "", "expiration", "facilityName", "facilityThumbnailUrl", "facilityImageUrl", "LO7/N;", "facilityType", "photoImageUrl", "photoImageWithoutWaterMarkUrl", "previewVideoUrl", "boughtDownLoad", "boughtCd", "downloadOrderDateTime", "downloadExpiration", "downloadExpirationDate", "ridePhotoNumber", "downloadImageUrl", "LO7/a0;", "ridePhotoTemporaryLinkType", "cancelRidePhotoLink", "<init>", "(Ljava/lang/String;Ljava/util/Date;Ljava/util/Date;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;LO7/N;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/util/Date;Ljava/lang/Boolean;Ljava/util/Date;Ljava/lang/String;Ljava/lang/String;LO7/a0;Ljava/lang/Boolean;)V", "a", "(Ljava/lang/String;Ljava/util/Date;Ljava/util/Date;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;LO7/N;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/util/Date;Ljava/lang/Boolean;Ljava/util/Date;Ljava/lang/String;Ljava/lang/String;LO7/a0;Ljava/lang/Boolean;)LS9/M;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "r", "b", "Ljava/util/Date;", "x", "()Ljava/util/Date;", "c", "k", "d", "Z", "j", "()Z", "e", "m", "f", "n", "g", "l", "h", "LO7/N;", "o", "()LO7/N;", "i", "s", "t", "u", "Ljava/lang/Boolean;", "()Ljava/lang/Boolean;", "p", "q", "v", "LO7/a0;", "w", "()LO7/a0;", "value", "B", "(Z)V", "needsDuplicatedError", "isSucceededImageRequest", "C", "id", "A", "isTemporaryLinkedRideShot", "y", "useFallbackImage", "z", "isSelectable", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final /* data */ class PhotoItem {

    /* JADX INFO: renamed from: w, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    private final String photoId;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    private final Date shootingDateTime;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    private final Date expirationDate;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    private final boolean expiration;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    private final String facilityName;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
    private final String facilityThumbnailUrl;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata and from toString */
    private final String facilityImageUrl;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata and from toString */
    private final O7.N facilityType;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata and from toString */
    private final String photoImageUrl;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata and from toString */
    private final String photoImageWithoutWaterMarkUrl;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata and from toString */
    private final String previewVideoUrl;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata and from toString */
    private final Boolean boughtDownLoad;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata and from toString */
    private final Boolean boughtCd;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata and from toString */
    private final Date downloadOrderDateTime;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata and from toString */
    private final Boolean downloadExpiration;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata and from toString */
    private final Date downloadExpirationDate;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata and from toString */
    private final String ridePhotoNumber;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata and from toString */
    private final String downloadImageUrl;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata and from toString */
    private final O7.a0 ridePhotoTemporaryLinkType;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata and from toString */
    private final Boolean cancelRidePhotoLink;

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    private boolean needsDuplicatedError;

    /* JADX INFO: renamed from: v, reason: from kotlin metadata */
    private boolean isSucceededImageRequest;

    /* JADX INFO: renamed from: S9.M$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: PhotoItem.kt */
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J)\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u000b\u0010\fJ\u001d\u0010\u0011\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"LS9/M$a;", "", "<init>", "()V", "Ljp/tokyodisneyresort/portalapp/domain/data/PhotoImageV2;", "photoImage", "Ljp/tokyodisneyresort/portalapp/domain/data/PhotoFacility;", "photoFacility", "LO7/a0;", "ridePhotoTemporaryLinkType", "LS9/M;", "a", "(Ljp/tokyodisneyresort/portalapp/domain/data/PhotoImageV2;Ljp/tokyodisneyresort/portalapp/domain/data/PhotoFacility;LO7/a0;)LS9/M;", "", "photoId", "", "downloadExpiration", "b", "(Ljava/lang/String;Z)LS9/M;", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C1338k c1338k) {
            this();
        }

        public final PhotoItem a(PhotoImageV2 photoImage, PhotoFacility photoFacility, O7.a0 ridePhotoTemporaryLinkType) {
            C1346t.f(photoImage, "photoImage");
            return new PhotoItem(photoImage.mn(), photoImage.pn(), photoImage.in(), photoImage.hn(), photoFacility != null ? photoFacility.getName() : null, photoFacility != null ? photoFacility.mh() : null, photoFacility != null ? photoFacility.Zm() : null, photoFacility != null ? photoFacility.K6() : null, photoImage.kn(), photoImage.ln(), photoImage.nn(), photoImage.an(), photoImage.Zm(), photoImage.fn(), photoImage.cn(), photoImage.dn(), photoImage.on(), photoImage.en(), ridePhotoTemporaryLinkType, Boolean.valueOf(photoImage.bn()));
        }

        public final PhotoItem b(String photoId, boolean downloadExpiration) {
            C1346t.f(photoId, "photoId");
            return new PhotoItem(photoId, null, null, false, null, null, null, null, null, null, null, Boolean.valueOf(downloadExpiration), null, null, null, null, null, null, null, null, 1046526, null);
        }

        private Companion() {
        }
    }

    public PhotoItem() {
        this(null, null, null, false, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 1048575, null);
    }

    public static /* synthetic */ PhotoItem b(PhotoItem photoItem, String str, Date date, Date date2, boolean z, String str2, String str3, String str4, O7.N n, String str5, String str6, String str7, Boolean bool, Boolean bool2, Date date3, Boolean bool3, Date date4, String str8, String str9, O7.a0 a0Var, Boolean bool4, int i, Object obj) {
        Boolean bool5;
        O7.a0 a0Var2;
        String str10 = (i & 1) != 0 ? photoItem.photoId : str;
        Date date5 = (i & 2) != 0 ? photoItem.shootingDateTime : date;
        Date date6 = (i & 4) != 0 ? photoItem.expirationDate : date2;
        boolean z2 = (i & 8) != 0 ? photoItem.expiration : z;
        String str11 = (i & 16) != 0 ? photoItem.facilityName : str2;
        String str12 = (i & 32) != 0 ? photoItem.facilityThumbnailUrl : str3;
        String str13 = (i & 64) != 0 ? photoItem.facilityImageUrl : str4;
        O7.N n2 = (i & 128) != 0 ? photoItem.facilityType : n;
        String str14 = (i & 256) != 0 ? photoItem.photoImageUrl : str5;
        String str15 = (i & 512) != 0 ? photoItem.photoImageWithoutWaterMarkUrl : str6;
        String str16 = (i & 1024) != 0 ? photoItem.previewVideoUrl : str7;
        Boolean bool6 = (i & 2048) != 0 ? photoItem.boughtDownLoad : bool;
        Boolean bool7 = (i & 4096) != 0 ? photoItem.boughtCd : bool2;
        Date date7 = (i & 8192) != 0 ? photoItem.downloadOrderDateTime : date3;
        String str17 = str10;
        Boolean bool8 = (i & 16384) != 0 ? photoItem.downloadExpiration : bool3;
        Date date8 = (i & 32768) != 0 ? photoItem.downloadExpirationDate : date4;
        String str18 = (i & 65536) != 0 ? photoItem.ridePhotoNumber : str8;
        String str19 = (i & 131072) != 0 ? photoItem.downloadImageUrl : str9;
        O7.a0 a0Var3 = (i & 262144) != 0 ? photoItem.ridePhotoTemporaryLinkType : a0Var;
        if ((i & 524288) != 0) {
            a0Var2 = a0Var3;
            bool5 = photoItem.cancelRidePhotoLink;
        } else {
            bool5 = bool4;
            a0Var2 = a0Var3;
        }
        return photoItem.a(str17, date5, date6, z2, str11, str12, str13, n2, str14, str15, str16, bool6, bool7, date7, bool8, date8, str18, str19, a0Var2, bool5);
    }

    public final boolean A() {
        return this.photoId == null && this.ridePhotoNumber != null && this.boughtDownLoad == null && this.boughtCd == null;
    }

    public final void B(boolean z) {
        this.needsDuplicatedError = z && C1346t.a(this.boughtDownLoad, Boolean.TRUE);
    }

    public final void C(boolean z) {
        this.isSucceededImageRequest = z;
    }

    public final PhotoItem a(String photoId, Date shootingDateTime, Date expirationDate, boolean expiration, String facilityName, String facilityThumbnailUrl, String facilityImageUrl, O7.N facilityType, String photoImageUrl, String photoImageWithoutWaterMarkUrl, String previewVideoUrl, Boolean boughtDownLoad, Boolean boughtCd, Date downloadOrderDateTime, Boolean downloadExpiration, Date downloadExpirationDate, String ridePhotoNumber, String downloadImageUrl, O7.a0 ridePhotoTemporaryLinkType, Boolean cancelRidePhotoLink) {
        C1346t.f(shootingDateTime, "shootingDateTime");
        C1346t.f(photoImageUrl, "photoImageUrl");
        return new PhotoItem(photoId, shootingDateTime, expirationDate, expiration, facilityName, facilityThumbnailUrl, facilityImageUrl, facilityType, photoImageUrl, photoImageWithoutWaterMarkUrl, previewVideoUrl, boughtDownLoad, boughtCd, downloadOrderDateTime, downloadExpiration, downloadExpirationDate, ridePhotoNumber, downloadImageUrl, ridePhotoTemporaryLinkType, cancelRidePhotoLink);
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final Boolean getBoughtCd() {
        return this.boughtCd;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final Boolean getBoughtDownLoad() {
        return this.boughtDownLoad;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final Boolean getCancelRidePhotoLink() {
        return this.cancelRidePhotoLink;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PhotoItem)) {
            return false;
        }
        PhotoItem photoItem = (PhotoItem) other;
        return C1346t.a(this.photoId, photoItem.photoId) && C1346t.a(this.shootingDateTime, photoItem.shootingDateTime) && C1346t.a(this.expirationDate, photoItem.expirationDate) && this.expiration == photoItem.expiration && C1346t.a(this.facilityName, photoItem.facilityName) && C1346t.a(this.facilityThumbnailUrl, photoItem.facilityThumbnailUrl) && C1346t.a(this.facilityImageUrl, photoItem.facilityImageUrl) && this.facilityType == photoItem.facilityType && C1346t.a(this.photoImageUrl, photoItem.photoImageUrl) && C1346t.a(this.photoImageWithoutWaterMarkUrl, photoItem.photoImageWithoutWaterMarkUrl) && C1346t.a(this.previewVideoUrl, photoItem.previewVideoUrl) && C1346t.a(this.boughtDownLoad, photoItem.boughtDownLoad) && C1346t.a(this.boughtCd, photoItem.boughtCd) && C1346t.a(this.downloadOrderDateTime, photoItem.downloadOrderDateTime) && C1346t.a(this.downloadExpiration, photoItem.downloadExpiration) && C1346t.a(this.downloadExpirationDate, photoItem.downloadExpirationDate) && C1346t.a(this.ridePhotoNumber, photoItem.ridePhotoNumber) && C1346t.a(this.downloadImageUrl, photoItem.downloadImageUrl) && this.ridePhotoTemporaryLinkType == photoItem.ridePhotoTemporaryLinkType && C1346t.a(this.cancelRidePhotoLink, photoItem.cancelRidePhotoLink);
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final Boolean getDownloadExpiration() {
        return this.downloadExpiration;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final Date getDownloadExpirationDate() {
        return this.downloadExpirationDate;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final String getDownloadImageUrl() {
        return this.downloadImageUrl;
    }

    public int hashCode() {
        String str = this.photoId;
        int iHashCode = (((str == null ? 0 : str.hashCode()) * 31) + this.shootingDateTime.hashCode()) * 31;
        Date date = this.expirationDate;
        int iHashCode2 = (((iHashCode + (date == null ? 0 : date.hashCode())) * 31) + Boolean.hashCode(this.expiration)) * 31;
        String str2 = this.facilityName;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.facilityThumbnailUrl;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.facilityImageUrl;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        O7.N n = this.facilityType;
        int iHashCode6 = (((iHashCode5 + (n == null ? 0 : n.hashCode())) * 31) + this.photoImageUrl.hashCode()) * 31;
        String str5 = this.photoImageWithoutWaterMarkUrl;
        int iHashCode7 = (iHashCode6 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.previewVideoUrl;
        int iHashCode8 = (iHashCode7 + (str6 == null ? 0 : str6.hashCode())) * 31;
        Boolean bool = this.boughtDownLoad;
        int iHashCode9 = (iHashCode8 + (bool == null ? 0 : bool.hashCode())) * 31;
        Boolean bool2 = this.boughtCd;
        int iHashCode10 = (iHashCode9 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        Date date2 = this.downloadOrderDateTime;
        int iHashCode11 = (iHashCode10 + (date2 == null ? 0 : date2.hashCode())) * 31;
        Boolean bool3 = this.downloadExpiration;
        int iHashCode12 = (iHashCode11 + (bool3 == null ? 0 : bool3.hashCode())) * 31;
        Date date3 = this.downloadExpirationDate;
        int iHashCode13 = (iHashCode12 + (date3 == null ? 0 : date3.hashCode())) * 31;
        String str7 = this.ridePhotoNumber;
        int iHashCode14 = (iHashCode13 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.downloadImageUrl;
        int iHashCode15 = (iHashCode14 + (str8 == null ? 0 : str8.hashCode())) * 31;
        O7.a0 a0Var = this.ridePhotoTemporaryLinkType;
        int iHashCode16 = (iHashCode15 + (a0Var == null ? 0 : a0Var.hashCode())) * 31;
        Boolean bool4 = this.cancelRidePhotoLink;
        return iHashCode16 + (bool4 != null ? bool4.hashCode() : 0);
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final Date getDownloadOrderDateTime() {
        return this.downloadOrderDateTime;
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final boolean getExpiration() {
        return this.expiration;
    }

    /* JADX INFO: renamed from: k, reason: from getter */
    public final Date getExpirationDate() {
        return this.expirationDate;
    }

    /* JADX INFO: renamed from: l, reason: from getter */
    public final String getFacilityImageUrl() {
        return this.facilityImageUrl;
    }

    /* JADX INFO: renamed from: m, reason: from getter */
    public final String getFacilityName() {
        return this.facilityName;
    }

    /* JADX INFO: renamed from: n, reason: from getter */
    public final String getFacilityThumbnailUrl() {
        return this.facilityThumbnailUrl;
    }

    /* JADX INFO: renamed from: o, reason: from getter */
    public final O7.N getFacilityType() {
        return this.facilityType;
    }

    public final String p() {
        return this.photoId + ":" + this.ridePhotoNumber;
    }

    public final boolean q() {
        return this.needsDuplicatedError && C1346t.a(this.boughtDownLoad, Boolean.TRUE);
    }

    /* JADX INFO: renamed from: r, reason: from getter */
    public final String getPhotoId() {
        return this.photoId;
    }

    /* JADX INFO: renamed from: s, reason: from getter */
    public final String getPhotoImageUrl() {
        return this.photoImageUrl;
    }

    /* JADX INFO: renamed from: t, reason: from getter */
    public final String getPhotoImageWithoutWaterMarkUrl() {
        return this.photoImageWithoutWaterMarkUrl;
    }

    public String toString() {
        return "PhotoItem(photoId=" + this.photoId + ", shootingDateTime=" + this.shootingDateTime + ", expirationDate=" + this.expirationDate + ", expiration=" + this.expiration + ", facilityName=" + this.facilityName + ", facilityThumbnailUrl=" + this.facilityThumbnailUrl + ", facilityImageUrl=" + this.facilityImageUrl + ", facilityType=" + this.facilityType + ", photoImageUrl=" + this.photoImageUrl + ", photoImageWithoutWaterMarkUrl=" + this.photoImageWithoutWaterMarkUrl + ", previewVideoUrl=" + this.previewVideoUrl + ", boughtDownLoad=" + this.boughtDownLoad + ", boughtCd=" + this.boughtCd + ", downloadOrderDateTime=" + this.downloadOrderDateTime + ", downloadExpiration=" + this.downloadExpiration + ", downloadExpirationDate=" + this.downloadExpirationDate + ", ridePhotoNumber=" + this.ridePhotoNumber + ", downloadImageUrl=" + this.downloadImageUrl + ", ridePhotoTemporaryLinkType=" + this.ridePhotoTemporaryLinkType + ", cancelRidePhotoLink=" + this.cancelRidePhotoLink + ")";
    }

    /* JADX INFO: renamed from: u, reason: from getter */
    public final String getPreviewVideoUrl() {
        return this.previewVideoUrl;
    }

    /* JADX INFO: renamed from: v, reason: from getter */
    public final String getRidePhotoNumber() {
        return this.ridePhotoNumber;
    }

    /* JADX INFO: renamed from: w, reason: from getter */
    public final O7.a0 getRidePhotoTemporaryLinkType() {
        return this.ridePhotoTemporaryLinkType;
    }

    /* JADX INFO: renamed from: x, reason: from getter */
    public final Date getShootingDateTime() {
        return this.shootingDateTime;
    }

    public final boolean y() {
        return (this.ridePhotoNumber == null || C1346t.a(this.cancelRidePhotoLink, Boolean.TRUE)) ? false : true;
    }

    public final boolean z() {
        return (A() || !this.isSucceededImageRequest || C1346t.a(this.cancelRidePhotoLink, Boolean.TRUE)) ? false : true;
    }

    public PhotoItem(String str, Date shootingDateTime, Date date, boolean z, String str2, String str3, String str4, O7.N n, String photoImageUrl, String str5, String str6, Boolean bool, Boolean bool2, Date date2, Boolean bool3, Date date3, String str7, String str8, O7.a0 a0Var, Boolean bool4) {
        C1346t.f(shootingDateTime, "shootingDateTime");
        C1346t.f(photoImageUrl, "photoImageUrl");
        this.photoId = str;
        this.shootingDateTime = shootingDateTime;
        this.expirationDate = date;
        this.expiration = z;
        this.facilityName = str2;
        this.facilityThumbnailUrl = str3;
        this.facilityImageUrl = str4;
        this.facilityType = n;
        this.photoImageUrl = photoImageUrl;
        this.photoImageWithoutWaterMarkUrl = str5;
        this.previewVideoUrl = str6;
        this.boughtDownLoad = bool;
        this.boughtCd = bool2;
        this.downloadOrderDateTime = date2;
        this.downloadExpiration = bool3;
        this.downloadExpirationDate = date3;
        this.ridePhotoNumber = str7;
        this.downloadImageUrl = str8;
        this.ridePhotoTemporaryLinkType = a0Var;
        this.cancelRidePhotoLink = bool4;
    }

    public /* synthetic */ PhotoItem(String str, Date date, Date date2, boolean z, String str2, String str3, String str4, O7.N n, String str5, String str6, String str7, Boolean bool, Boolean bool2, Date date3, Boolean bool3, Date date4, String str8, String str9, O7.a0 a0Var, Boolean bool4, int i, C1338k c1338k) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? new Date(0L) : date, (i & 4) != 0 ? null : date2, (i & 8) != 0 ? false : z, (i & 16) != 0 ? null : str2, (i & 32) != 0 ? null : str3, (i & 64) != 0 ? null : str4, (i & 128) != 0 ? null : n, (i & 256) != 0 ? "" : str5, (i & 512) != 0 ? null : str6, (i & 1024) != 0 ? null : str7, (i & 2048) != 0 ? null : bool, (i & 4096) != 0 ? null : bool2, (i & 8192) != 0 ? null : date3, (i & 16384) != 0 ? null : bool3, (i & 32768) != 0 ? null : date4, (i & 65536) != 0 ? null : str8, (i & 131072) != 0 ? null : str9, (i & 262144) != 0 ? null : a0Var, (i & 524288) != 0 ? null : bool4);
    }
}
