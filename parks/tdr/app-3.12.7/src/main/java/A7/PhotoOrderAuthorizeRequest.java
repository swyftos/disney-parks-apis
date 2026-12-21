package A7;

import L7.PhotoCardParamV2;
import L7.PhotoCustomerProfile;
import jp.tokyodisneyresort.portalapp.domain.data.PhotoBillingAddress;
import jp.tokyodisneyresort.portalapp.domain.data.PhotoShippingAddress;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: renamed from: A7.y, reason: case insensitive filesystem and from toString */
/* JADX INFO: compiled from: PhotoOrderAuthorizeRequest.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b \b\u0086\b\u0018\u00002\u00020\u0001BA\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR$\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R$\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R$\u0010\t\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b)\u0010*\u001a\u0004\b+\u0010\u000f\"\u0004\b,\u0010-R$\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b.\u0010/\u001a\u0004\b0\u00101\"\u0004\b2\u00103¨\u00064"}, d2 = {"LA7/y;", "", "LL7/V;", "customerProfile", "Ljp/tokyodisneyresort/portalapp/domain/data/PhotoBillingAddress;", "billingAddress", "Ljp/tokyodisneyresort/portalapp/domain/data/PhotoShippingAddress;", "shippingAddress", "", "photoDeliveryTimeBandEnumValue", "LL7/S;", "cardParam", "<init>", "(LL7/V;Ljp/tokyodisneyresort/portalapp/domain/data/PhotoBillingAddress;Ljp/tokyodisneyresort/portalapp/domain/data/PhotoShippingAddress;Ljava/lang/String;LL7/S;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "LL7/V;", "getCustomerProfile", "()LL7/V;", "setCustomerProfile", "(LL7/V;)V", "b", "Ljp/tokyodisneyresort/portalapp/domain/data/PhotoBillingAddress;", "getBillingAddress", "()Ljp/tokyodisneyresort/portalapp/domain/data/PhotoBillingAddress;", "setBillingAddress", "(Ljp/tokyodisneyresort/portalapp/domain/data/PhotoBillingAddress;)V", "c", "Ljp/tokyodisneyresort/portalapp/domain/data/PhotoShippingAddress;", "getShippingAddress", "()Ljp/tokyodisneyresort/portalapp/domain/data/PhotoShippingAddress;", "setShippingAddress", "(Ljp/tokyodisneyresort/portalapp/domain/data/PhotoShippingAddress;)V", "d", "Ljava/lang/String;", "getPhotoDeliveryTimeBandEnumValue", "setPhotoDeliveryTimeBandEnumValue", "(Ljava/lang/String;)V", "e", "LL7/S;", "getCardParam", "()LL7/S;", "setCardParam", "(LL7/S;)V", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class PhotoOrderAuthorizeRequest {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    @p177n6.c("customerProfile")
    private PhotoCustomerProfile customerProfile;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    @p177n6.c("billingAddress")
    private PhotoBillingAddress billingAddress;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
    @p177n6.c("shippingAddress")
    private PhotoShippingAddress shippingAddress;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata and from toString */
    @p177n6.c("deliveryTimeCode")
    private String photoDeliveryTimeBandEnumValue;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata and from toString */
    @p177n6.c("cardParam")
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
        return C4448t.a(this.customerProfile, photoOrderAuthorizeRequest.customerProfile) && C4448t.a(this.billingAddress, photoOrderAuthorizeRequest.billingAddress) && C4448t.a(this.shippingAddress, photoOrderAuthorizeRequest.shippingAddress) && C4448t.a(this.photoDeliveryTimeBandEnumValue, photoOrderAuthorizeRequest.photoDeliveryTimeBandEnumValue) && C4448t.a(this.cardParam, photoOrderAuthorizeRequest.cardParam);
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

    public PhotoOrderAuthorizeRequest(PhotoCustomerProfile customerProfile, PhotoBillingAddress photoBillingAddress, PhotoShippingAddress photoShippingAddress, String str, PhotoCardParamV2 photoCardParamV2) {
        C4448t.f(customerProfile, "customerProfile");
        this.customerProfile = customerProfile;
        this.billingAddress = photoBillingAddress;
        this.shippingAddress = photoShippingAddress;
        this.photoDeliveryTimeBandEnumValue = str;
        this.cardParam = photoCardParamV2;
    }

    public /* synthetic */ PhotoOrderAuthorizeRequest(PhotoCustomerProfile photoCustomerProfile, PhotoBillingAddress photoBillingAddress, PhotoShippingAddress photoShippingAddress, String str, PhotoCardParamV2 photoCardParamV2, int i10, C4440k c4440k) {
        this((i10 & 1) != 0 ? new PhotoCustomerProfile(null, null, null, 7, null) : photoCustomerProfile, (i10 & 2) != 0 ? null : photoBillingAddress, (i10 & 4) != 0 ? null : photoShippingAddress, (i10 & 8) != 0 ? null : str, (i10 & 16) != 0 ? null : photoCardParamV2);
    }
}
