package com.disney.commerce.hkdlcommercelib.features.checkout.applyoffer;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.commerce.hkdlcommercelib.R;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0006HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\bHÆ\u0003J3\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\bHÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\u0006HÖ\u0001J\t\u0010\u001b\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u001c"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/features/checkout/applyoffer/DiscountBannerDisplayModel;", C4Constants.LogDomain.DEFAULT, "title", C4Constants.LogDomain.DEFAULT, "subtitle", "backgroundImageRes", C4Constants.LogDomain.DEFAULT, "accessibility", "Lcom/disney/commerce/hkdlcommercelib/features/checkout/applyoffer/DiscountBannerAccessibility;", "<init>", "(Ljava/lang/String;Ljava/lang/String;ILcom/disney/commerce/hkdlcommercelib/features/checkout/applyoffer/DiscountBannerAccessibility;)V", "getTitle", "()Ljava/lang/String;", "getSubtitle", "getBackgroundImageRes", "()I", "getAccessibility", "()Lcom/disney/commerce/hkdlcommercelib/features/checkout/applyoffer/DiscountBannerAccessibility;", "component1", "component2", "component3", "component4", "copy", "equals", C4Constants.LogDomain.DEFAULT, "other", "hashCode", "toString", "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final /* data */ class DiscountBannerDisplayModel {
    public static final int $stable = 0;
    private final DiscountBannerAccessibility accessibility;
    private final int backgroundImageRes;
    private final String subtitle;
    private final String title;

    public DiscountBannerDisplayModel(String str, String str2, int i, DiscountBannerAccessibility discountBannerAccessibility) {
        Intrinsics.checkNotNullParameter(str, "title");
        Intrinsics.checkNotNullParameter(str2, "subtitle");
        this.title = str;
        this.subtitle = str2;
        this.backgroundImageRes = i;
        this.accessibility = discountBannerAccessibility;
    }

    public static /* synthetic */ DiscountBannerDisplayModel copy$default(DiscountBannerDisplayModel discountBannerDisplayModel, String str, String str2, int i, DiscountBannerAccessibility discountBannerAccessibility, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = discountBannerDisplayModel.title;
        }
        if ((i2 & 2) != 0) {
            str2 = discountBannerDisplayModel.subtitle;
        }
        if ((i2 & 4) != 0) {
            i = discountBannerDisplayModel.backgroundImageRes;
        }
        if ((i2 & 8) != 0) {
            discountBannerAccessibility = discountBannerDisplayModel.accessibility;
        }
        return discountBannerDisplayModel.copy(str, str2, i, discountBannerAccessibility);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getSubtitle() {
        return this.subtitle;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getBackgroundImageRes() {
        return this.backgroundImageRes;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final DiscountBannerAccessibility getAccessibility() {
        return this.accessibility;
    }

    public final DiscountBannerDisplayModel copy(String title, String subtitle, int backgroundImageRes, DiscountBannerAccessibility accessibility) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(subtitle, "subtitle");
        return new DiscountBannerDisplayModel(title, subtitle, backgroundImageRes, accessibility);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DiscountBannerDisplayModel)) {
            return false;
        }
        DiscountBannerDisplayModel discountBannerDisplayModel = (DiscountBannerDisplayModel) other;
        return Intrinsics.areEqual(this.title, discountBannerDisplayModel.title) && Intrinsics.areEqual(this.subtitle, discountBannerDisplayModel.subtitle) && this.backgroundImageRes == discountBannerDisplayModel.backgroundImageRes && Intrinsics.areEqual(this.accessibility, discountBannerDisplayModel.accessibility);
    }

    public final DiscountBannerAccessibility getAccessibility() {
        return this.accessibility;
    }

    public final int getBackgroundImageRes() {
        return this.backgroundImageRes;
    }

    public final String getSubtitle() {
        return this.subtitle;
    }

    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        int iHashCode = ((((this.title.hashCode() * 31) + this.subtitle.hashCode()) * 31) + Integer.hashCode(this.backgroundImageRes)) * 31;
        DiscountBannerAccessibility discountBannerAccessibility = this.accessibility;
        return iHashCode + (discountBannerAccessibility == null ? 0 : discountBannerAccessibility.hashCode());
    }

    public String toString() {
        return "DiscountBannerDisplayModel(title=" + this.title + ", subtitle=" + this.subtitle + ", backgroundImageRes=" + this.backgroundImageRes + ", accessibility=" + this.accessibility + ")";
    }

    public /* synthetic */ DiscountBannerDisplayModel(String str, String str2, int i, DiscountBannerAccessibility discountBannerAccessibility, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, (i2 & 4) != 0 ? R.drawable.apply_membership : i, (i2 & 8) != 0 ? null : discountBannerAccessibility);
    }
}
