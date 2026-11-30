package jl;

import com.couchbase.lite.Defaults;
import com.couchbase.lite.internal.core.C4Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: jl.q, reason: from toString */
/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b!\b\u0087\b\u0018\u00002\u00020\u0001B\u0083\u0001\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u000b\u001a\u00020\b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0003\u0010\r\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u008c\u0001\u0010\u0013\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\t\u001a\u00020\b2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u000b\u001a\u00020\b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u0010\r\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\u000e\u001a\u00020\u00042\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000fHÆ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u001a\u0010\u001a\u001a\u00020\b2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001a\u0010\u001bR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u001c\u001a\u0004\b\u001d\u0010\u0016R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!R\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010\u0018R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b%\u0010\u001c\u001a\u0004\b&\u0010\u0016R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u001d\u0010'\u001a\u0004\b(\u0010)R\u0019\u0010\n\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b \u0010\u001c\u001a\u0004\b*\u0010\u0016R\u0017\u0010\u000b\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b+\u0010)R\u0019\u0010\f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b,\u0010\u001c\u001a\u0004\b,\u0010\u0016R\u0019\u0010\r\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b*\u0010\u001f\u001a\u0004\b\"\u0010!R\u0017\u0010\u000e\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b-\u0010#\u001a\u0004\b%\u0010\u0018R\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0006¢\u0006\f\n\u0004\b(\u0010.\u001a\u0004\b-\u0010/¨\u00060"}, d2 = {"Ljl/q;", C4Constants.LogDomain.DEFAULT, C4Constants.LogDomain.DEFAULT, "orderNumberTitle", C4Constants.LogDomain.DEFAULT, "qrIconResId", "qrIconColorResId", "qrImageUrl", C4Constants.LogDomain.DEFAULT, "isQrImageUrlError", "qrTitle", "isQrTitleVisible", "qrSubtitle", "animatedImageRes", "animationPlayTimes", "Ljl/p;", "redemptionExpiredSectionDisplayModel", "<init>", "(Ljava/lang/String;Ljava/lang/Integer;ILjava/lang/String;ZLjava/lang/String;ZLjava/lang/String;Ljava/lang/Integer;ILjl/p;)V", "a", "(Ljava/lang/String;Ljava/lang/Integer;ILjava/lang/String;ZLjava/lang/String;ZLjava/lang/String;Ljava/lang/Integer;ILjl/p;)Ljl/q;", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "e", "b", "Ljava/lang/Integer;", "f", "()Ljava/lang/Integer;", "c", "I", "getQrIconColorResId", "d", "g", "Z", "k", "()Z", "i", "l", "h", "j", "Ljl/p;", "()Ljl/p;", "hkdl-fulfillment_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final /* data */ class RedemptionStatusDisplayModel {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    private final String orderNumberTitle;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    private final Integer qrIconResId;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    private final int qrIconColorResId;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    private final String qrImageUrl;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    private final boolean isQrImageUrlError;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
    private final String qrTitle;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata and from toString */
    private final boolean isQrTitleVisible;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata and from toString */
    private final String qrSubtitle;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata and from toString */
    private final Integer animatedImageRes;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata and from toString */
    private final int animationPlayTimes;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata and from toString */
    private final RedemptionExpiredSectionDisplayModel redemptionExpiredSectionDisplayModel;

    public RedemptionStatusDisplayModel() {
        this(null, null, 0, null, false, null, false, null, null, 0, null, 2047, null);
    }

    public static /* synthetic */ RedemptionStatusDisplayModel b(RedemptionStatusDisplayModel redemptionStatusDisplayModel, String str, Integer num, int i, String str2, boolean z, String str3, boolean z2, String str4, Integer num2, int i2, RedemptionExpiredSectionDisplayModel redemptionExpiredSectionDisplayModel, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = redemptionStatusDisplayModel.orderNumberTitle;
        }
        if ((i3 & 2) != 0) {
            num = redemptionStatusDisplayModel.qrIconResId;
        }
        if ((i3 & 4) != 0) {
            i = redemptionStatusDisplayModel.qrIconColorResId;
        }
        if ((i3 & 8) != 0) {
            str2 = redemptionStatusDisplayModel.qrImageUrl;
        }
        if ((i3 & 16) != 0) {
            z = redemptionStatusDisplayModel.isQrImageUrlError;
        }
        if ((i3 & 32) != 0) {
            str3 = redemptionStatusDisplayModel.qrTitle;
        }
        if ((i3 & 64) != 0) {
            z2 = redemptionStatusDisplayModel.isQrTitleVisible;
        }
        if ((i3 & 128) != 0) {
            str4 = redemptionStatusDisplayModel.qrSubtitle;
        }
        if ((i3 & 256) != 0) {
            num2 = redemptionStatusDisplayModel.animatedImageRes;
        }
        if ((i3 & 512) != 0) {
            i2 = redemptionStatusDisplayModel.animationPlayTimes;
        }
        if ((i3 & 1024) != 0) {
            redemptionExpiredSectionDisplayModel = redemptionStatusDisplayModel.redemptionExpiredSectionDisplayModel;
        }
        int i4 = i2;
        RedemptionExpiredSectionDisplayModel redemptionExpiredSectionDisplayModel2 = redemptionExpiredSectionDisplayModel;
        String str5 = str4;
        Integer num3 = num2;
        String str6 = str3;
        boolean z3 = z2;
        boolean z4 = z;
        int i5 = i;
        return redemptionStatusDisplayModel.a(str, num, i5, str2, z4, str6, z3, str5, num3, i4, redemptionExpiredSectionDisplayModel2);
    }

    public final RedemptionStatusDisplayModel a(String orderNumberTitle, Integer qrIconResId, int qrIconColorResId, String qrImageUrl, boolean isQrImageUrlError, String qrTitle, boolean isQrTitleVisible, String qrSubtitle, Integer animatedImageRes, int animationPlayTimes, RedemptionExpiredSectionDisplayModel redemptionExpiredSectionDisplayModel) {
        return new RedemptionStatusDisplayModel(orderNumberTitle, qrIconResId, qrIconColorResId, qrImageUrl, isQrImageUrlError, qrTitle, isQrTitleVisible, qrSubtitle, animatedImageRes, animationPlayTimes, redemptionExpiredSectionDisplayModel);
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final Integer getAnimatedImageRes() {
        return this.animatedImageRes;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final int getAnimationPlayTimes() {
        return this.animationPlayTimes;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final String getOrderNumberTitle() {
        return this.orderNumberTitle;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RedemptionStatusDisplayModel)) {
            return false;
        }
        RedemptionStatusDisplayModel redemptionStatusDisplayModel = (RedemptionStatusDisplayModel) other;
        return Intrinsics.areEqual(this.orderNumberTitle, redemptionStatusDisplayModel.orderNumberTitle) && Intrinsics.areEqual(this.qrIconResId, redemptionStatusDisplayModel.qrIconResId) && this.qrIconColorResId == redemptionStatusDisplayModel.qrIconColorResId && Intrinsics.areEqual(this.qrImageUrl, redemptionStatusDisplayModel.qrImageUrl) && this.isQrImageUrlError == redemptionStatusDisplayModel.isQrImageUrlError && Intrinsics.areEqual(this.qrTitle, redemptionStatusDisplayModel.qrTitle) && this.isQrTitleVisible == redemptionStatusDisplayModel.isQrTitleVisible && Intrinsics.areEqual(this.qrSubtitle, redemptionStatusDisplayModel.qrSubtitle) && Intrinsics.areEqual(this.animatedImageRes, redemptionStatusDisplayModel.animatedImageRes) && this.animationPlayTimes == redemptionStatusDisplayModel.animationPlayTimes && Intrinsics.areEqual(this.redemptionExpiredSectionDisplayModel, redemptionStatusDisplayModel.redemptionExpiredSectionDisplayModel);
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final Integer getQrIconResId() {
        return this.qrIconResId;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final String getQrImageUrl() {
        return this.qrImageUrl;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final String getQrSubtitle() {
        return this.qrSubtitle;
    }

    public int hashCode() {
        String str = this.orderNumberTitle;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Integer num = this.qrIconResId;
        int iHashCode2 = (((iHashCode + (num == null ? 0 : num.hashCode())) * 31) + Integer.hashCode(this.qrIconColorResId)) * 31;
        String str2 = this.qrImageUrl;
        int iHashCode3 = (((iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31) + Boolean.hashCode(this.isQrImageUrlError)) * 31;
        String str3 = this.qrTitle;
        int iHashCode4 = (((iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31) + Boolean.hashCode(this.isQrTitleVisible)) * 31;
        String str4 = this.qrSubtitle;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Integer num2 = this.animatedImageRes;
        int iHashCode6 = (((iHashCode5 + (num2 == null ? 0 : num2.hashCode())) * 31) + Integer.hashCode(this.animationPlayTimes)) * 31;
        RedemptionExpiredSectionDisplayModel redemptionExpiredSectionDisplayModel = this.redemptionExpiredSectionDisplayModel;
        return iHashCode6 + (redemptionExpiredSectionDisplayModel != null ? redemptionExpiredSectionDisplayModel.hashCode() : 0);
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final String getQrTitle() {
        return this.qrTitle;
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final RedemptionExpiredSectionDisplayModel getRedemptionExpiredSectionDisplayModel() {
        return this.redemptionExpiredSectionDisplayModel;
    }

    /* JADX INFO: renamed from: k, reason: from getter */
    public final boolean getIsQrImageUrlError() {
        return this.isQrImageUrlError;
    }

    /* JADX INFO: renamed from: l, reason: from getter */
    public final boolean getIsQrTitleVisible() {
        return this.isQrTitleVisible;
    }

    public String toString() {
        return "RedemptionStatusDisplayModel(orderNumberTitle=" + this.orderNumberTitle + ", qrIconResId=" + this.qrIconResId + ", qrIconColorResId=" + this.qrIconColorResId + ", qrImageUrl=" + this.qrImageUrl + ", isQrImageUrlError=" + this.isQrImageUrlError + ", qrTitle=" + this.qrTitle + ", isQrTitleVisible=" + this.isQrTitleVisible + ", qrSubtitle=" + this.qrSubtitle + ", animatedImageRes=" + this.animatedImageRes + ", animationPlayTimes=" + this.animationPlayTimes + ", redemptionExpiredSectionDisplayModel=" + this.redemptionExpiredSectionDisplayModel + ")";
    }

    public RedemptionStatusDisplayModel(String str, Integer num, int i, String str2, boolean z, String str3, boolean z2, String str4, Integer num2, int i2, RedemptionExpiredSectionDisplayModel redemptionExpiredSectionDisplayModel) {
        this.orderNumberTitle = str;
        this.qrIconResId = num;
        this.qrIconColorResId = i;
        this.qrImageUrl = str2;
        this.isQrImageUrlError = z;
        this.qrTitle = str3;
        this.isQrTitleVisible = z2;
        this.qrSubtitle = str4;
        this.animatedImageRes = num2;
        this.animationPlayTimes = i2;
        this.redemptionExpiredSectionDisplayModel = redemptionExpiredSectionDisplayModel;
    }

    public /* synthetic */ RedemptionStatusDisplayModel(String str, Integer num, int i, String str2, boolean z, String str3, boolean z2, String str4, Integer num2, int i2, RedemptionExpiredSectionDisplayModel redemptionExpiredSectionDisplayModel, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? null : str, (i3 & 2) != 0 ? null : num, (i3 & 4) != 0 ? j70.c.hyperion_blue_actionable : i, (i3 & 8) != 0 ? null : str2, (i3 & 16) != 0 ? false : z, (i3 & 32) != 0 ? null : str3, (i3 & 64) != 0 ? false : z2, (i3 & 128) != 0 ? null : str4, (i3 & 256) != 0 ? null : num2, (i3 & 512) != 0 ? Defaults.Replicator.MAX_ATTEMPTS_CONTINUOUS : i2, (i3 & 1024) != 0 ? null : redemptionExpiredSectionDisplayModel);
    }
}
