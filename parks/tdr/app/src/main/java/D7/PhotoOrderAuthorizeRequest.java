package D7;

import O7.PhotoCardParamV2;
import O7.PhotoCustomerProfile;
import jp.tokyodisneyresort.portalapp.domain.data.PhotoBillingAddress;
import jp.tokyodisneyresort.portalapp.domain.data.PhotoShippingAddress;
import kotlin.Metadata;

/* JADX INFO: renamed from: D7.y, reason: case insensitive filesystem and from toString */
/* JADX INFO: compiled from: PhotoOrderAuthorizeRequest.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b \b\u0086\b\u0018\u00002\u00020\u0001BA\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR$\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R$\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R$\u0010\t\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b)\u0010*\u001a\u0004\b+\u0010\u000f\"\u0004\b,\u0010-R$\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b.\u0010/\u001a\u0004\b0\u00101\"\u0004\b2\u00103¨\u00064"}, d2 = {"LD7/y;", "", "LO7/V;", "customerProfile", "Ljp/tokyodisneyresort/portalapp/domain/data/PhotoBillingAddress;", "billingAddress", "Ljp/tokyodisneyresort/portalapp/domain/data/PhotoShippingAddress;", "shippingAddress", "", "photoDeliveryTimeBandEnumValue", "LO7/S;", "cardParam", "<init>", "(LO7/V;Ljp/tokyodisneyresort/portalapp/domain/data/PhotoBillingAddress;Ljp/tokyodisneyresort/portalapp/domain/data/PhotoShippingAddress;Ljava/lang/String;LO7/S;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "LO7/V;", "getCustomerProfile", "()LO7/V;", "setCustomerProfile", "(LO7/V;)V", "b", "Ljp/tokyodisneyresort/portalapp/domain/data/PhotoBillingAddress;", "getBillingAddress", "()Ljp/tokyodisneyresort/portalapp/domain/data/PhotoBillingAddress;", "setBillingAddress", "(Ljp/tokyodisneyresort/portalapp/domain/data/PhotoBillingAddress;)V", "c", "Ljp/tokyodisneyresort/portalapp/domain/data/PhotoShippingAddress;", "getShippingAddress", "()Ljp/tokyodisneyresort/portalapp/domain/data/PhotoShippingAddress;", "setShippingAddress", "(Ljp/tokyodisneyresort/portalapp/domain/data/PhotoShippingAddress;)V", "d", "Ljava/lang/String;", "getPhotoDeliveryTimeBandEnumValue", "setPhotoDeliveryTimeBandEnumValue", "(Ljava/lang/String;)V", "e", "LO7/S;", "getCardParam", "()LO7/S;", "setCardParam", "(LO7/S;)V", "portalapp_v3.12.3_20260917_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class PhotoOrderAuthorizeRequest {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    @p050r6.c("customerProfile")
    private PhotoCustomerProfile customerProfile;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    @p050r6.c("billingAddress")
    private PhotoBillingAddress billingAddress;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    @p050r6.c("shippingAddress")
    private PhotoShippingAddress shippingAddress;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    @p050r6.c("deliveryTimeCode")
    private String photoDeliveryTimeBandEnumValue;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    @p050r6.c("cardParam")
    private PhotoCardParamV2 cardParam;

    public PhotoOrderAuthorizeRequest() {
        this(null, null, null, null, null, 31, null);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PhotoOrderAuthorizeRequest)) {
            return false;
        }
        PhotoOrderAuthorizeRequest photoOrderAuthorizeRequest = (PhotoOrderAuthorizeRequest) other;
        return kotlin.jvm.internal.t.a(this.customerProfile, photoOrderAuthorizeRequest.customerProfile) && kotlin.jvm.internal.t.a(this.billingAddress, photoOrderAuthorizeRequest.billingAddress) && kotlin.jvm.internal.t.a(this.shippingAddress, photoOrderAuthorizeRequest.shippingAddress) && kotlin.jvm.internal.t.a(this.photoDeliveryTimeBandEnumValue, photoOrderAuthorizeRequest.photoDeliveryTimeBandEnumValue) && kotlin.jvm.internal.t.a(this.cardParam, photoOrderAuthorizeRequest.cardParam);
    }

    public int hashCode() {
        int iHashCode = this.customerProfile.hashCode() * 31;
        PhotoBillingAddress photoBillingAddress = this.billingAddress;
        int iHashCode2 = (iHashCode + (photoBillingAddress == null ? 0 : photoBillingAddress.hashCode())) * 31;
        PhotoShippingAddress photoShippingAddress = this.shippingAddress;
        int iHashCode3 = (iHashCode2 + (photoShippingAddress == null ? 0 : photoShippingAddress.hashCode())) * 31;
        String str = this.photoDeliveryTimeBandEnumValue;
        int iHashCode4 = (iHashCode3 + (str == null ? 0 : str.hashCode())) * 31;
        PhotoCardParamV2 photoCardParamV2 = this.cardParam;
        return iHashCode4 + (photoCardParamV2 != null ? photoCardParamV2.hashCode() : 0);
    }

    public String toString() {
        return "PhotoOrderAuthorizeRequest(customerProfile=" + this.customerProfile + ", billingAddress=" + this.billingAddress + ", shippingAddress=" + this.shippingAddress + ", photoDeliveryTimeBandEnumValue=" + this.photoDeliveryTimeBandEnumValue + ", cardParam=" + this.cardParam + ")";
    }

    public PhotoOrderAuthorizeRequest(PhotoCustomerProfile photoCustomerProfile, PhotoBillingAddress photoBillingAddress, PhotoShippingAddress photoShippingAddress, String str, PhotoCardParamV2 photoCardParamV2) {
        kotlin.jvm.internal.t.f(photoCustomerProfile, "customerProfile");
        this.customerProfile = photoCustomerProfile;
        this.billingAddress = photoBillingAddress;
        this.shippingAddress = photoShippingAddress;
        this.photoDeliveryTimeBandEnumValue = str;
        this.cardParam = photoCardParamV2;
    }

    public /* synthetic */ PhotoOrderAuthorizeRequest(PhotoCustomerProfile photoCustomerProfile, PhotoBillingAddress photoBillingAddress, PhotoShippingAddress photoShippingAddress, String str, PhotoCardParamV2 photoCardParamV2, int i, kotlin.jvm.internal.k kVar) {
        this((i & 1) != 0 ? new PhotoCustomerProfile(null, null, null, 7, null) : photoCustomerProfile, (i & 2) != 0 ? null : photoBillingAddress, (i & 4) != 0 ? null : photoShippingAddress, (i & 8) != 0 ? null : str, (i & 16) != 0 ? null : photoCardParamV2);
    }
}
