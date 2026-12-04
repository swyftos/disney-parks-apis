package D7;

import O7.PhotoCustomerProfile;
import O7.PhotoGoogleBillingParam;
import O7.PhotoOrderCheckoutBillingAddress;
import jp.tokyodisneyresort.portalapp.domain.data.PhotoShippingAddress;
import kotlin.Metadata;

/* JADX INFO: renamed from: D7.z, reason: case insensitive filesystem and from toString */
/* JADX INFO: compiled from: PhotoOrderCheckoutRequest.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b)\b\u0086\b\u0018\u00002\u00020\u0001Bg\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR$\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R$\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R$\u0010\t\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b,\u0010-\u001a\u0004\b.\u0010\u0012\"\u0004\b/\u00100R$\u0010\n\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b1\u0010-\u001a\u0004\b2\u0010\u0012\"\u0004\b3\u00100R$\u0010\u000b\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b4\u0010-\u001a\u0004\b5\u0010\u0012\"\u0004\b6\u00100R$\u0010\f\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b7\u0010-\u001a\u0004\b8\u0010\u0012\"\u0004\b9\u00100R$\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b:\u0010;\u001a\u0004\b<\u0010=\"\u0004\b>\u0010?¨\u0006@"}, d2 = {"LD7/z;", "", "LO7/V;", "customerProfile", "LO7/Y;", "billingAddress", "Ljp/tokyodisneyresort/portalapp/domain/data/PhotoShippingAddress;", "shippingAddress", "", "photoDeliveryTimeBandEnumValue", "photoConvenienceStoreCategoryEnumValue", "appleInAppTransactionId", "appleInAppReceipt", "LO7/X;", "googleBillingParam", "<init>", "(LO7/V;LO7/Y;Ljp/tokyodisneyresort/portalapp/domain/data/PhotoShippingAddress;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;LO7/X;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "LO7/V;", "getCustomerProfile", "()LO7/V;", "setCustomerProfile", "(LO7/V;)V", "b", "LO7/Y;", "getBillingAddress", "()LO7/Y;", "setBillingAddress", "(LO7/Y;)V", "c", "Ljp/tokyodisneyresort/portalapp/domain/data/PhotoShippingAddress;", "getShippingAddress", "()Ljp/tokyodisneyresort/portalapp/domain/data/PhotoShippingAddress;", "setShippingAddress", "(Ljp/tokyodisneyresort/portalapp/domain/data/PhotoShippingAddress;)V", "d", "Ljava/lang/String;", "getPhotoDeliveryTimeBandEnumValue", "setPhotoDeliveryTimeBandEnumValue", "(Ljava/lang/String;)V", "e", "getPhotoConvenienceStoreCategoryEnumValue", "setPhotoConvenienceStoreCategoryEnumValue", "f", "getAppleInAppTransactionId", "setAppleInAppTransactionId", "g", "getAppleInAppReceipt", "setAppleInAppReceipt", "h", "LO7/X;", "getGoogleBillingParam", "()LO7/X;", "setGoogleBillingParam", "(LO7/X;)V", "portalapp_v3.12.3_20260917_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class PhotoOrderCheckoutRequest {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    @p050r6.c("customerProfile")
    private PhotoCustomerProfile customerProfile;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    @p050r6.c("billingAddress")
    private PhotoOrderCheckoutBillingAddress billingAddress;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    @p050r6.c("shippingAddress")
    private PhotoShippingAddress shippingAddress;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    @p050r6.c("deliveryTimeCode")
    private String photoDeliveryTimeBandEnumValue;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    @p050r6.c("cvsShop")
    private String photoConvenienceStoreCategoryEnumValue;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
    @p050r6.c("appleInAppTransactionId")
    private String appleInAppTransactionId;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata and from toString */
    @p050r6.c("appleInAppReceipt")
    private String appleInAppReceipt;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata and from toString */
    @p050r6.c("googleBillingParam")
    private PhotoGoogleBillingParam googleBillingParam;

    public PhotoOrderCheckoutRequest() {
        this(null, null, null, null, null, null, null, null, 255, null);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PhotoOrderCheckoutRequest)) {
            return false;
        }
        PhotoOrderCheckoutRequest photoOrderCheckoutRequest = (PhotoOrderCheckoutRequest) other;
        return kotlin.jvm.internal.t.a(this.customerProfile, photoOrderCheckoutRequest.customerProfile) && kotlin.jvm.internal.t.a(this.billingAddress, photoOrderCheckoutRequest.billingAddress) && kotlin.jvm.internal.t.a(this.shippingAddress, photoOrderCheckoutRequest.shippingAddress) && kotlin.jvm.internal.t.a(this.photoDeliveryTimeBandEnumValue, photoOrderCheckoutRequest.photoDeliveryTimeBandEnumValue) && kotlin.jvm.internal.t.a(this.photoConvenienceStoreCategoryEnumValue, photoOrderCheckoutRequest.photoConvenienceStoreCategoryEnumValue) && kotlin.jvm.internal.t.a(this.appleInAppTransactionId, photoOrderCheckoutRequest.appleInAppTransactionId) && kotlin.jvm.internal.t.a(this.appleInAppReceipt, photoOrderCheckoutRequest.appleInAppReceipt) && kotlin.jvm.internal.t.a(this.googleBillingParam, photoOrderCheckoutRequest.googleBillingParam);
    }

    public int hashCode() {
        PhotoCustomerProfile photoCustomerProfile = this.customerProfile;
        int iHashCode = (photoCustomerProfile == null ? 0 : photoCustomerProfile.hashCode()) * 31;
        PhotoOrderCheckoutBillingAddress photoOrderCheckoutBillingAddress = this.billingAddress;
        int iHashCode2 = (iHashCode + (photoOrderCheckoutBillingAddress == null ? 0 : photoOrderCheckoutBillingAddress.hashCode())) * 31;
        PhotoShippingAddress photoShippingAddress = this.shippingAddress;
        int iHashCode3 = (iHashCode2 + (photoShippingAddress == null ? 0 : photoShippingAddress.hashCode())) * 31;
        String str = this.photoDeliveryTimeBandEnumValue;
        int iHashCode4 = (iHashCode3 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.photoConvenienceStoreCategoryEnumValue;
        int iHashCode5 = (iHashCode4 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.appleInAppTransactionId;
        int iHashCode6 = (iHashCode5 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.appleInAppReceipt;
        int iHashCode7 = (iHashCode6 + (str4 == null ? 0 : str4.hashCode())) * 31;
        PhotoGoogleBillingParam photoGoogleBillingParam = this.googleBillingParam;
        return iHashCode7 + (photoGoogleBillingParam != null ? photoGoogleBillingParam.hashCode() : 0);
    }

    public String toString() {
        return "PhotoOrderCheckoutRequest(customerProfile=" + this.customerProfile + ", billingAddress=" + this.billingAddress + ", shippingAddress=" + this.shippingAddress + ", photoDeliveryTimeBandEnumValue=" + this.photoDeliveryTimeBandEnumValue + ", photoConvenienceStoreCategoryEnumValue=" + this.photoConvenienceStoreCategoryEnumValue + ", appleInAppTransactionId=" + this.appleInAppTransactionId + ", appleInAppReceipt=" + this.appleInAppReceipt + ", googleBillingParam=" + this.googleBillingParam + ")";
    }

    public PhotoOrderCheckoutRequest(PhotoCustomerProfile photoCustomerProfile, PhotoOrderCheckoutBillingAddress photoOrderCheckoutBillingAddress, PhotoShippingAddress photoShippingAddress, String str, String str2, String str3, String str4, PhotoGoogleBillingParam photoGoogleBillingParam) {
        this.customerProfile = photoCustomerProfile;
        this.billingAddress = photoOrderCheckoutBillingAddress;
        this.shippingAddress = photoShippingAddress;
        this.photoDeliveryTimeBandEnumValue = str;
        this.photoConvenienceStoreCategoryEnumValue = str2;
        this.appleInAppTransactionId = str3;
        this.appleInAppReceipt = str4;
        this.googleBillingParam = photoGoogleBillingParam;
    }

    public /* synthetic */ PhotoOrderCheckoutRequest(PhotoCustomerProfile photoCustomerProfile, PhotoOrderCheckoutBillingAddress photoOrderCheckoutBillingAddress, PhotoShippingAddress photoShippingAddress, String str, String str2, String str3, String str4, PhotoGoogleBillingParam photoGoogleBillingParam, int i, kotlin.jvm.internal.k kVar) {
        this((i & 1) != 0 ? null : photoCustomerProfile, (i & 2) != 0 ? null : photoOrderCheckoutBillingAddress, (i & 4) != 0 ? null : photoShippingAddress, (i & 8) != 0 ? null : str, (i & 16) != 0 ? null : str2, (i & 32) != 0 ? null : str3, (i & 64) != 0 ? null : str4, (i & 128) != 0 ? null : photoGoogleBillingParam);
    }
}
