package com.disney.commerce.hkdlcommercelib.features.checkout.payment.entity;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.commerce.hkdlcommercelib.features.checkout.payment.webview.WebPaymentActivity;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u001e\b\u0087\b\u0018\u00002\u00020\u0001BU\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\n\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\r\u0010\u000eJ\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u001d\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u0014J\t\u0010\u001e\u001a\u00020\u0007HÆ\u0003J\t\u0010\u001f\u001a\u00020\nHÆ\u0003J\t\u0010 \u001a\u00020\nHÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\u0003HÆ\u0003Jd\u0010\"\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\n2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010#J\u0013\u0010$\u001a\u00020\n2\b\u0010%\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010&\u001a\u00020\u0007HÖ\u0001J\t\u0010'\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0010R\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010\u0015\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0018R\u0011\u0010\u000b\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\u0018R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0010¨\u0006("}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/features/checkout/payment/entity/PaymentMethodItemDisplayModel;", C4Constants.LogDomain.DEFAULT, WebPaymentActivity.INTENT_KEY_PAYMENT_METHOD, C4Constants.LogDomain.DEFAULT, "localizedName", "imageUrl", "fallbackImage", C4Constants.LogDomain.DEFAULT, "displayOrder", "isOfficialPartner", C4Constants.LogDomain.DEFAULT, "isSelected", "paymentMethodAccessibility", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;IZZLjava/lang/String;)V", "getPaymentMethod", "()Ljava/lang/String;", "getLocalizedName", "getImageUrl", "getFallbackImage", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getDisplayOrder", "()I", "()Z", "getPaymentMethodAccessibility", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;IZZLjava/lang/String;)Lcom/disney/commerce/hkdlcommercelib/features/checkout/payment/entity/PaymentMethodItemDisplayModel;", "equals", "other", "hashCode", "toString", "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final /* data */ class PaymentMethodItemDisplayModel {
    public static final int $stable = 0;
    private final int displayOrder;
    private final Integer fallbackImage;
    private final String imageUrl;
    private final boolean isOfficialPartner;
    private final boolean isSelected;
    private final String localizedName;
    private final String paymentMethod;
    private final String paymentMethodAccessibility;

    public PaymentMethodItemDisplayModel(String str, String str2, String str3, Integer num, int i, boolean z, boolean z2, String str4) {
        Intrinsics.checkNotNullParameter(str, WebPaymentActivity.INTENT_KEY_PAYMENT_METHOD);
        Intrinsics.checkNotNullParameter(str2, "localizedName");
        this.paymentMethod = str;
        this.localizedName = str2;
        this.imageUrl = str3;
        this.fallbackImage = num;
        this.displayOrder = i;
        this.isOfficialPartner = z;
        this.isSelected = z2;
        this.paymentMethodAccessibility = str4;
    }

    public static /* synthetic */ PaymentMethodItemDisplayModel copy$default(PaymentMethodItemDisplayModel paymentMethodItemDisplayModel, String str, String str2, String str3, Integer num, int i, boolean z, boolean z2, String str4, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = paymentMethodItemDisplayModel.paymentMethod;
        }
        if ((i2 & 2) != 0) {
            str2 = paymentMethodItemDisplayModel.localizedName;
        }
        if ((i2 & 4) != 0) {
            str3 = paymentMethodItemDisplayModel.imageUrl;
        }
        if ((i2 & 8) != 0) {
            num = paymentMethodItemDisplayModel.fallbackImage;
        }
        if ((i2 & 16) != 0) {
            i = paymentMethodItemDisplayModel.displayOrder;
        }
        if ((i2 & 32) != 0) {
            z = paymentMethodItemDisplayModel.isOfficialPartner;
        }
        if ((i2 & 64) != 0) {
            z2 = paymentMethodItemDisplayModel.isSelected;
        }
        if ((i2 & 128) != 0) {
            str4 = paymentMethodItemDisplayModel.paymentMethodAccessibility;
        }
        boolean z3 = z2;
        String str5 = str4;
        int i3 = i;
        boolean z4 = z;
        return paymentMethodItemDisplayModel.copy(str, str2, str3, num, i3, z4, z3, str5);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getPaymentMethod() {
        return this.paymentMethod;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getLocalizedName() {
        return this.localizedName;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getImageUrl() {
        return this.imageUrl;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Integer getFallbackImage() {
        return this.fallbackImage;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final int getDisplayOrder() {
        return this.displayOrder;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final boolean getIsOfficialPartner() {
        return this.isOfficialPartner;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final boolean getIsSelected() {
        return this.isSelected;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getPaymentMethodAccessibility() {
        return this.paymentMethodAccessibility;
    }

    public final PaymentMethodItemDisplayModel copy(String paymentMethod, String localizedName, String imageUrl, Integer fallbackImage, int displayOrder, boolean isOfficialPartner, boolean isSelected, String paymentMethodAccessibility) {
        Intrinsics.checkNotNullParameter(paymentMethod, WebPaymentActivity.INTENT_KEY_PAYMENT_METHOD);
        Intrinsics.checkNotNullParameter(localizedName, "localizedName");
        return new PaymentMethodItemDisplayModel(paymentMethod, localizedName, imageUrl, fallbackImage, displayOrder, isOfficialPartner, isSelected, paymentMethodAccessibility);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PaymentMethodItemDisplayModel)) {
            return false;
        }
        PaymentMethodItemDisplayModel paymentMethodItemDisplayModel = (PaymentMethodItemDisplayModel) other;
        return Intrinsics.areEqual(this.paymentMethod, paymentMethodItemDisplayModel.paymentMethod) && Intrinsics.areEqual(this.localizedName, paymentMethodItemDisplayModel.localizedName) && Intrinsics.areEqual(this.imageUrl, paymentMethodItemDisplayModel.imageUrl) && Intrinsics.areEqual(this.fallbackImage, paymentMethodItemDisplayModel.fallbackImage) && this.displayOrder == paymentMethodItemDisplayModel.displayOrder && this.isOfficialPartner == paymentMethodItemDisplayModel.isOfficialPartner && this.isSelected == paymentMethodItemDisplayModel.isSelected && Intrinsics.areEqual(this.paymentMethodAccessibility, paymentMethodItemDisplayModel.paymentMethodAccessibility);
    }

    public final int getDisplayOrder() {
        return this.displayOrder;
    }

    public final Integer getFallbackImage() {
        return this.fallbackImage;
    }

    public final String getImageUrl() {
        return this.imageUrl;
    }

    public final String getLocalizedName() {
        return this.localizedName;
    }

    public final String getPaymentMethod() {
        return this.paymentMethod;
    }

    public final String getPaymentMethodAccessibility() {
        return this.paymentMethodAccessibility;
    }

    public int hashCode() {
        int iHashCode = ((this.paymentMethod.hashCode() * 31) + this.localizedName.hashCode()) * 31;
        String str = this.imageUrl;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Integer num = this.fallbackImage;
        int iHashCode3 = (((((((iHashCode2 + (num == null ? 0 : num.hashCode())) * 31) + Integer.hashCode(this.displayOrder)) * 31) + Boolean.hashCode(this.isOfficialPartner)) * 31) + Boolean.hashCode(this.isSelected)) * 31;
        String str2 = this.paymentMethodAccessibility;
        return iHashCode3 + (str2 != null ? str2.hashCode() : 0);
    }

    public final boolean isOfficialPartner() {
        return this.isOfficialPartner;
    }

    public final boolean isSelected() {
        return this.isSelected;
    }

    public String toString() {
        return "PaymentMethodItemDisplayModel(paymentMethod=" + this.paymentMethod + ", localizedName=" + this.localizedName + ", imageUrl=" + this.imageUrl + ", fallbackImage=" + this.fallbackImage + ", displayOrder=" + this.displayOrder + ", isOfficialPartner=" + this.isOfficialPartner + ", isSelected=" + this.isSelected + ", paymentMethodAccessibility=" + this.paymentMethodAccessibility + ")";
    }

    public /* synthetic */ PaymentMethodItemDisplayModel(String str, String str2, String str3, Integer num, int i, boolean z, boolean z2, String str4, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, (i2 & 4) != 0 ? null : str3, (i2 & 8) != 0 ? null : num, i, z, (i2 & 64) != 0 ? false : z2, (i2 & 128) != 0 ? null : str4);
    }
}
