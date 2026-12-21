package R9;

import L7.EnumC1430a0;
import java.util.Date;
import jp.tokyodisneyresort.portalapp.domain.data.PhotoFacility;
import jp.tokyodisneyresort.portalapp.domain.data.PhotoImageV2;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: renamed from: R9.M, reason: from toString */
/* JADX INFO: compiled from: PhotoItem.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b5\b\u0086\b\u0018\u0000 G2\u00020\u0001:\u0001\u001dBñ\u0001\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u0018\u0012\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\u001b\u0010\u001cJú\u0001\u0010\u001d\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\b\u001a\u00020\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f2\b\b\u0002\u0010\u000e\u001a\u00020\u00022\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u00182\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u0007HÆ\u0001¢\u0006\u0004\b\u001d\u0010\u001eJ\u0010\u0010\u001f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001f\u0010 J\u0010\u0010\"\u001a\u00020!HÖ\u0001¢\u0006\u0004\b\"\u0010#J\u001a\u0010%\u001a\u00020\u00072\b\u0010$\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b%\u0010&R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001d\u0010'\u001a\u0004\b(\u0010 R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b-\u0010*\u001a\u0004\b.\u0010,R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b/\u00100\u001a\u0004\b1\u00102R\u0019\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b3\u0010'\u001a\u0004\b4\u0010 R\u0019\u0010\n\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b5\u0010'\u001a\u0004\b6\u0010 R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b7\u0010'\u001a\u0004\b8\u0010 R\u0019\u0010\r\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b9\u0010:\u001a\u0004\b;\u0010<R\u0017\u0010\u000e\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b=\u0010'\u001a\u0004\b>\u0010 R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b1\u0010'\u001a\u0004\b?\u0010 R\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b.\u0010'\u001a\u0004\b@\u0010 R\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b8\u0010A\u001a\u0004\b/\u0010BR\u0019\u0010\u0012\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b4\u0010A\u001a\u0004\b-\u0010BR\u0019\u0010\u0013\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b6\u0010*\u001a\u0004\b=\u0010,R\u0019\u0010\u0014\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b;\u0010A\u001a\u0004\b5\u0010BR\u0019\u0010\u0015\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\bC\u0010*\u001a\u0004\b7\u0010,R\u0019\u0010\u0016\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\bD\u0010'\u001a\u0004\bE\u0010 R\u0019\u0010\u0017\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b(\u0010'\u001a\u0004\b9\u0010 R\u0019\u0010\u0019\u001a\u0004\u0018\u00010\u00188\u0006¢\u0006\f\n\u0004\b>\u0010F\u001a\u0004\bG\u0010HR\u0019\u0010\u001a\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b?\u0010A\u001a\u0004\b3\u0010BR*\u0010L\u001a\u00020\u00072\u0006\u0010I\u001a\u00020\u00078F@FX\u0086\u000e¢\u0006\u0012\n\u0004\b@\u00100\u001a\u0004\bD\u00102\"\u0004\bJ\u0010KR\"\u0010M\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bE\u00100\u001a\u0004\bM\u00102\"\u0004\bN\u0010KR\u0011\u0010O\u001a\u00020\u00028F¢\u0006\u0006\u001a\u0004\bC\u0010 R\u0011\u0010Q\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\bP\u00102R\u0011\u0010S\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\bR\u00102R\u0011\u0010U\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\bT\u00102¨\u0006V"}, d2 = {"LR9/M;", "", "", "photoId", "Ljava/util/Date;", "shootingDateTime", "expirationDate", "", "expiration", "facilityName", "facilityThumbnailUrl", "facilityImageUrl", "LL7/N;", "facilityType", "photoImageUrl", "photoImageWithoutWaterMarkUrl", "previewVideoUrl", "boughtDownLoad", "boughtCd", "downloadOrderDateTime", "downloadExpiration", "downloadExpirationDate", "ridePhotoNumber", "downloadImageUrl", "LL7/a0;", "ridePhotoTemporaryLinkType", "cancelRidePhotoLink", "<init>", "(Ljava/lang/String;Ljava/util/Date;Ljava/util/Date;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;LL7/N;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/util/Date;Ljava/lang/Boolean;Ljava/util/Date;Ljava/lang/String;Ljava/lang/String;LL7/a0;Ljava/lang/Boolean;)V", "a", "(Ljava/lang/String;Ljava/util/Date;Ljava/util/Date;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;LL7/N;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/util/Date;Ljava/lang/Boolean;Ljava/util/Date;Ljava/lang/String;Ljava/lang/String;LL7/a0;Ljava/lang/Boolean;)LR9/M;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "r", "b", "Ljava/util/Date;", "x", "()Ljava/util/Date;", "c", "k", "d", "Z", "j", "()Z", "e", "m", "f", "n", "g", "l", "h", "LL7/N;", "o", "()LL7/N;", "i", "s", "t", "u", "Ljava/lang/Boolean;", "()Ljava/lang/Boolean;", "p", "q", "v", "LL7/a0;", "w", "()LL7/a0;", "value", "B", "(Z)V", "needsDuplicatedError", "isSucceededImageRequest", "C", "id", "A", "isTemporaryLinkedRideShot", "y", "useFallbackImage", "z", "isSelectable", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class PhotoItem {

    /* JADX INFO: renamed from: w, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    private final String photoId;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    private final Date shootingDateTime;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
    private final Date expirationDate;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata and from toString */
    private final boolean expiration;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata and from toString */
    private final String facilityName;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata and from toString */
    private final String facilityThumbnailUrl;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata and from toString */
    private final String facilityImageUrl;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata and from toString */
    private final L7.N facilityType;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata and from toString */
    private final String photoImageUrl;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata and from toString */
    private final String photoImageWithoutWaterMarkUrl;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata and from toString */
    private final String previewVideoUrl;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata and from toString */
    private final Boolean boughtDownLoad;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata and from toString */
    private final Boolean boughtCd;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata and from toString */
    private final Date downloadOrderDateTime;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata and from toString */
    private final Boolean downloadExpiration;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata and from toString */
    private final Date downloadExpirationDate;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata and from toString */
    private final String ridePhotoNumber;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata and from toString */
    private final String downloadImageUrl;

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata and from toString */
    private final EnumC1430a0 ridePhotoTemporaryLinkType;

    /* JADX INFO: renamed from: t, reason: collision with root package name and from kotlin metadata and from toString */
    private final Boolean cancelRidePhotoLink;

    /* JADX INFO: renamed from: u, reason: collision with root package name and from kotlin metadata */
    private boolean needsDuplicatedError;

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
    private boolean isSucceededImageRequest;

    /* JADX INFO: renamed from: R9.M$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: PhotoItem.kt */
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J)\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u000b\u0010\fJ\u001d\u0010\u0011\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"LR9/M$a;", "", "<init>", "()V", "Ljp/tokyodisneyresort/portalapp/domain/data/PhotoImageV2;", "photoImage", "Ljp/tokyodisneyresort/portalapp/domain/data/PhotoFacility;", "photoFacility", "LL7/a0;", "ridePhotoTemporaryLinkType", "LR9/M;", "a", "(Ljp/tokyodisneyresort/portalapp/domain/data/PhotoImageV2;Ljp/tokyodisneyresort/portalapp/domain/data/PhotoFacility;LL7/a0;)LR9/M;", "", "photoId", "", "downloadExpiration", "b", "(Ljava/lang/String;Z)LR9/M;", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C4440k c4440k) {
            this();
        }

        public final PhotoItem a(PhotoImageV2 photoImage, PhotoFacility photoFacility, EnumC1430a0 ridePhotoTemporaryLinkType) {
            C4448t.f(photoImage, "photoImage");
            return new PhotoItem(photoImage.Sn(), photoImage.Vn(), photoImage.On(), photoImage.Nn(), photoFacility != null ? photoFacility.getName() : null, photoFacility != null ? photoFacility.Hh() : null, photoFacility != null ? photoFacility.Fn() : null, photoFacility != null ? photoFacility.K6() : null, photoImage.Qn(), photoImage.Rn(), photoImage.Tn(), photoImage.Gn(), photoImage.Fn(), photoImage.Ln(), photoImage.In(), photoImage.Jn(), photoImage.Un(), photoImage.Kn(), ridePhotoTemporaryLinkType, Boolean.valueOf(photoImage.Hn()));
        }

        public final PhotoItem b(String photoId, boolean downloadExpiration) {
            C4448t.f(photoId, "photoId");
            return new PhotoItem(photoId, null, null, false, null, null, null, null, null, null, null, Boolean.valueOf(downloadExpiration), null, null, null, null, null, null, null, null, 1046526, null);
        }

        private Companion() {
        }
    }

    public PhotoItem() {
        this(null, null, null, false, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 1048575, null);
    }

    public static /* synthetic */ PhotoItem b(PhotoItem photoItem, String str, Date date, Date date2, boolean z10, String str2, String str3, String str4, L7.N n10, String str5, String str6, String str7, Boolean bool, Boolean bool2, Date date3, Boolean bool3, Date date4, String str8, String str9, EnumC1430a0 enumC1430a0, Boolean bool4, int i10, Object obj) {
        Boolean bool5;
        EnumC1430a0 enumC1430a1;
        String str10 = (i10 & 1) != 0 ? photoItem.photoId : str;
        Date date5 = (i10 & 2) != 0 ? photoItem.shootingDateTime : date;
        Date date6 = (i10 & 4) != 0 ? photoItem.expirationDate : date2;
        boolean z11 = (i10 & 8) != 0 ? photoItem.expiration : z10;
        String str11 = (i10 & 16) != 0 ? photoItem.facilityName : str2;
        String str12 = (i10 & 32) != 0 ? photoItem.facilityThumbnailUrl : str3;
        String str13 = (i10 & 64) != 0 ? photoItem.facilityImageUrl : str4;
        L7.N n11 = (i10 & 128) != 0 ? photoItem.facilityType : n10;
        String str14 = (i10 & 256) != 0 ? photoItem.photoImageUrl : str5;
        String str15 = (i10 & 512) != 0 ? photoItem.photoImageWithoutWaterMarkUrl : str6;
        String str16 = (i10 & 1024) != 0 ? photoItem.previewVideoUrl : str7;
        Boolean bool6 = (i10 & 2048) != 0 ? photoItem.boughtDownLoad : bool;
        Boolean bool7 = (i10 & 4096) != 0 ? photoItem.boughtCd : bool2;
        Date date7 = (i10 & 8192) != 0 ? photoItem.downloadOrderDateTime : date3;
        String str17 = str10;
        Boolean bool8 = (i10 & 16384) != 0 ? photoItem.downloadExpiration : bool3;
        Date date8 = (i10 & 32768) != 0 ? photoItem.downloadExpirationDate : date4;
        String str18 = (i10 & 65536) != 0 ? photoItem.ridePhotoNumber : str8;
        String str19 = (i10 & 131072) != 0 ? photoItem.downloadImageUrl : str9;
        EnumC1430a0 enumC1430a2 = (i10 & 262144) != 0 ? photoItem.ridePhotoTemporaryLinkType : enumC1430a0;
        if ((i10 & 524288) != 0) {
            enumC1430a1 = enumC1430a2;
            bool5 = photoItem.cancelRidePhotoLink;
        } else {
            bool5 = bool4;
            enumC1430a1 = enumC1430a2;
        }
        return photoItem.a(str17, date5, date6, z11, str11, str12, str13, n11, str14, str15, str16, bool6, bool7, date7, bool8, date8, str18, str19, enumC1430a1, bool5);
    }

    public final boolean A() {
        return this.photoId == null && this.ridePhotoNumber != null && this.boughtDownLoad == null && this.boughtCd == null;
    }

    public final void B(boolean z10) {
        this.needsDuplicatedError = z10 && C4448t.a(this.boughtDownLoad, Boolean.TRUE);
    }

    public final void C(boolean z10) {
        this.isSucceededImageRequest = z10;
    }

    public final PhotoItem a(String photoId, Date shootingDateTime, Date expirationDate, boolean expiration, String facilityName, String facilityThumbnailUrl, String facilityImageUrl, L7.N facilityType, String photoImageUrl, String photoImageWithoutWaterMarkUrl, String previewVideoUrl, Boolean boughtDownLoad, Boolean boughtCd, Date downloadOrderDateTime, Boolean downloadExpiration, Date downloadExpirationDate, String ridePhotoNumber, String downloadImageUrl, EnumC1430a0 ridePhotoTemporaryLinkType, Boolean cancelRidePhotoLink) {
        C4448t.f(shootingDateTime, "shootingDateTime");
        C4448t.f(photoImageUrl, "photoImageUrl");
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
        return C4448t.a(this.photoId, photoItem.photoId) && C4448t.a(this.shootingDateTime, photoItem.shootingDateTime) && C4448t.a(this.expirationDate, photoItem.expirationDate) && this.expiration == photoItem.expiration && C4448t.a(this.facilityName, photoItem.facilityName) && C4448t.a(this.facilityThumbnailUrl, photoItem.facilityThumbnailUrl) && C4448t.a(this.facilityImageUrl, photoItem.facilityImageUrl) && this.facilityType == photoItem.facilityType && C4448t.a(this.photoImageUrl, photoItem.photoImageUrl) && C4448t.a(this.photoImageWithoutWaterMarkUrl, photoItem.photoImageWithoutWaterMarkUrl) && C4448t.a(this.previewVideoUrl, photoItem.previewVideoUrl) && C4448t.a(this.boughtDownLoad, photoItem.boughtDownLoad) && C4448t.a(this.boughtCd, photoItem.boughtCd) && C4448t.a(this.downloadOrderDateTime, photoItem.downloadOrderDateTime) && C4448t.a(this.downloadExpiration, photoItem.downloadExpiration) && C4448t.a(this.downloadExpirationDate, photoItem.downloadExpirationDate) && C4448t.a(this.ridePhotoNumber, photoItem.ridePhotoNumber) && C4448t.a(this.downloadImageUrl, photoItem.downloadImageUrl) && this.ridePhotoTemporaryLinkType == photoItem.ridePhotoTemporaryLinkType && C4448t.a(this.cancelRidePhotoLink, photoItem.cancelRidePhotoLink);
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
        L7.N n10 = this.facilityType;
        int iHashCode6 = (((iHashCode5 + (n10 == null ? 0 : n10.hashCode())) * 31) + this.photoImageUrl.hashCode()) * 31;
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
        EnumC1430a0 enumC1430a0 = this.ridePhotoTemporaryLinkType;
        int iHashCode16 = (iHashCode15 + (enumC1430a0 == null ? 0 : enumC1430a0.hashCode())) * 31;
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
    public final L7.N getFacilityType() {
        return this.facilityType;
    }

    public final String p() {
        return this.photoId + ":" + this.ridePhotoNumber;
    }

    public final boolean q() {
        return this.needsDuplicatedError && C4448t.a(this.boughtDownLoad, Boolean.TRUE);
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
    public final EnumC1430a0 getRidePhotoTemporaryLinkType() {
        return this.ridePhotoTemporaryLinkType;
    }

    /* JADX INFO: renamed from: x, reason: from getter */
    public final Date getShootingDateTime() {
        return this.shootingDateTime;
    }

    public final boolean y() {
        return (this.ridePhotoNumber == null || C4448t.a(this.cancelRidePhotoLink, Boolean.TRUE)) ? false : true;
    }

    public final boolean z() {
        return (A() || !this.isSucceededImageRequest || C4448t.a(this.cancelRidePhotoLink, Boolean.TRUE)) ? false : true;
    }

    public PhotoItem(String str, Date shootingDateTime, Date date, boolean z10, String str2, String str3, String str4, L7.N n10, String photoImageUrl, String str5, String str6, Boolean bool, Boolean bool2, Date date2, Boolean bool3, Date date3, String str7, String str8, EnumC1430a0 enumC1430a0, Boolean bool4) {
        C4448t.f(shootingDateTime, "shootingDateTime");
        C4448t.f(photoImageUrl, "photoImageUrl");
        this.photoId = str;
        this.shootingDateTime = shootingDateTime;
        this.expirationDate = date;
        this.expiration = z10;
        this.facilityName = str2;
        this.facilityThumbnailUrl = str3;
        this.facilityImageUrl = str4;
        this.facilityType = n10;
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
        this.ridePhotoTemporaryLinkType = enumC1430a0;
        this.cancelRidePhotoLink = bool4;
    }

    public /* synthetic */ PhotoItem(String str, Date date, Date date2, boolean z10, String str2, String str3, String str4, L7.N n10, String str5, String str6, String str7, Boolean bool, Boolean bool2, Date date3, Boolean bool3, Date date4, String str8, String str9, EnumC1430a0 enumC1430a0, Boolean bool4, int i10, C4440k c4440k) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? new Date(0L) : date, (i10 & 4) != 0 ? null : date2, (i10 & 8) != 0 ? false : z10, (i10 & 16) != 0 ? null : str2, (i10 & 32) != 0 ? null : str3, (i10 & 64) != 0 ? null : str4, (i10 & 128) != 0 ? null : n10, (i10 & 256) != 0 ? "" : str5, (i10 & 512) != 0 ? null : str6, (i10 & 1024) != 0 ? null : str7, (i10 & 2048) != 0 ? null : bool, (i10 & 4096) != 0 ? null : bool2, (i10 & 8192) != 0 ? null : date3, (i10 & 16384) != 0 ? null : bool3, (i10 & 32768) != 0 ? null : date4, (i10 & 65536) != 0 ? null : str8, (i10 & 131072) != 0 ? null : str9, (i10 & 262144) != 0 ? null : enumC1430a0, (i10 & 524288) != 0 ? null : bool4);
    }
}
