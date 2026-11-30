package com.disney.commerce.hkdlcommercelib.features.checkout.payment;

import com.couchbase.lite.internal.core.C4Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÆ\u0003J1\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\r¨\u0006\u001a"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/features/checkout/payment/PaymentMethodHeaderDisplayModel;", C4Constants.LogDomain.DEFAULT, "iconRes", C4Constants.LogDomain.DEFAULT, "title", C4Constants.LogDomain.DEFAULT, "titleContentDescription", "labelContentDescription", "<init>", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getIconRes", "()I", "getTitle", "()Ljava/lang/String;", "getTitleContentDescription", "getLabelContentDescription", "component1", "component2", "component3", "component4", "copy", "equals", C4Constants.LogDomain.DEFAULT, "other", "hashCode", "toString", "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final /* data */ class PaymentMethodHeaderDisplayModel {
    public static final int $stable = 0;
    private final int iconRes;
    private final String labelContentDescription;
    private final String title;
    private final String titleContentDescription;

    public PaymentMethodHeaderDisplayModel(int i, String str, String str2, String str3) {
        Intrinsics.checkNotNullParameter(str, "title");
        Intrinsics.checkNotNullParameter(str2, "titleContentDescription");
        Intrinsics.checkNotNullParameter(str3, "labelContentDescription");
        this.iconRes = i;
        this.title = str;
        this.titleContentDescription = str2;
        this.labelContentDescription = str3;
    }

    public static /* synthetic */ PaymentMethodHeaderDisplayModel copy$default(PaymentMethodHeaderDisplayModel paymentMethodHeaderDisplayModel, int i, String str, String str2, String str3, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = paymentMethodHeaderDisplayModel.iconRes;
        }
        if ((i2 & 2) != 0) {
            str = paymentMethodHeaderDisplayModel.title;
        }
        if ((i2 & 4) != 0) {
            str2 = paymentMethodHeaderDisplayModel.titleContentDescription;
        }
        if ((i2 & 8) != 0) {
            str3 = paymentMethodHeaderDisplayModel.labelContentDescription;
        }
        return paymentMethodHeaderDisplayModel.copy(i, str, str2, str3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getIconRes() {
        return this.iconRes;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getTitleContentDescription() {
        return this.titleContentDescription;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getLabelContentDescription() {
        return this.labelContentDescription;
    }

    public final PaymentMethodHeaderDisplayModel copy(int iconRes, String title, String titleContentDescription, String labelContentDescription) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(titleContentDescription, "titleContentDescription");
        Intrinsics.checkNotNullParameter(labelContentDescription, "labelContentDescription");
        return new PaymentMethodHeaderDisplayModel(iconRes, title, titleContentDescription, labelContentDescription);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PaymentMethodHeaderDisplayModel)) {
            return false;
        }
        PaymentMethodHeaderDisplayModel paymentMethodHeaderDisplayModel = (PaymentMethodHeaderDisplayModel) other;
        return this.iconRes == paymentMethodHeaderDisplayModel.iconRes && Intrinsics.areEqual(this.title, paymentMethodHeaderDisplayModel.title) && Intrinsics.areEqual(this.titleContentDescription, paymentMethodHeaderDisplayModel.titleContentDescription) && Intrinsics.areEqual(this.labelContentDescription, paymentMethodHeaderDisplayModel.labelContentDescription);
    }

    public final int getIconRes() {
        return this.iconRes;
    }

    public final String getLabelContentDescription() {
        return this.labelContentDescription;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getTitleContentDescription() {
        return this.titleContentDescription;
    }

    public int hashCode() {
        return (((((Integer.hashCode(this.iconRes) * 31) + this.title.hashCode()) * 31) + this.titleContentDescription.hashCode()) * 31) + this.labelContentDescription.hashCode();
    }

    public String toString() {
        return "PaymentMethodHeaderDisplayModel(iconRes=" + this.iconRes + ", title=" + this.title + ", titleContentDescription=" + this.titleContentDescription + ", labelContentDescription=" + this.labelContentDescription + ")";
    }
}
