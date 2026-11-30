package com.disney.commerce.hkdlcommercelib.features.checkout.applyoffer;

import com.couchbase.lite.internal.core.C4Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0007HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\tHÆ\u0003J3\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\tHÆ\u0001J\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001c\u001a\u00020\u0005HÖ\u0001J\t\u0010\u001d\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u001e"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/features/checkout/applyoffer/ApplyOfferBottomSheetOptionItemDisplayModel;", C4Constants.LogDomain.DEFAULT, "text", C4Constants.LogDomain.DEFAULT, "iconResId", C4Constants.LogDomain.DEFAULT, "type", "Lcom/disney/commerce/hkdlcommercelib/features/checkout/applyoffer/ApplyOfferType;", "accessibility", "Lcom/disney/commerce/hkdlcommercelib/features/checkout/applyoffer/OfferOptionItemAccessibility;", "<init>", "(Ljava/lang/String;ILcom/disney/commerce/hkdlcommercelib/features/checkout/applyoffer/ApplyOfferType;Lcom/disney/commerce/hkdlcommercelib/features/checkout/applyoffer/OfferOptionItemAccessibility;)V", "getText", "()Ljava/lang/String;", "getIconResId", "()I", "getType", "()Lcom/disney/commerce/hkdlcommercelib/features/checkout/applyoffer/ApplyOfferType;", "getAccessibility", "()Lcom/disney/commerce/hkdlcommercelib/features/checkout/applyoffer/OfferOptionItemAccessibility;", "component1", "component2", "component3", "component4", "copy", "equals", C4Constants.LogDomain.DEFAULT, "other", "hashCode", "toString", "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final /* data */ class ApplyOfferBottomSheetOptionItemDisplayModel {
    public static final int $stable = 0;
    private final OfferOptionItemAccessibility accessibility;
    private final int iconResId;
    private final String text;
    private final ApplyOfferType type;

    public ApplyOfferBottomSheetOptionItemDisplayModel(String str, int i, ApplyOfferType applyOfferType, OfferOptionItemAccessibility offerOptionItemAccessibility) {
        Intrinsics.checkNotNullParameter(str, "text");
        Intrinsics.checkNotNullParameter(applyOfferType, "type");
        this.text = str;
        this.iconResId = i;
        this.type = applyOfferType;
        this.accessibility = offerOptionItemAccessibility;
    }

    public static /* synthetic */ ApplyOfferBottomSheetOptionItemDisplayModel copy$default(ApplyOfferBottomSheetOptionItemDisplayModel applyOfferBottomSheetOptionItemDisplayModel, String str, int i, ApplyOfferType applyOfferType, OfferOptionItemAccessibility offerOptionItemAccessibility, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = applyOfferBottomSheetOptionItemDisplayModel.text;
        }
        if ((i2 & 2) != 0) {
            i = applyOfferBottomSheetOptionItemDisplayModel.iconResId;
        }
        if ((i2 & 4) != 0) {
            applyOfferType = applyOfferBottomSheetOptionItemDisplayModel.type;
        }
        if ((i2 & 8) != 0) {
            offerOptionItemAccessibility = applyOfferBottomSheetOptionItemDisplayModel.accessibility;
        }
        return applyOfferBottomSheetOptionItemDisplayModel.copy(str, i, applyOfferType, offerOptionItemAccessibility);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getText() {
        return this.text;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getIconResId() {
        return this.iconResId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final ApplyOfferType getType() {
        return this.type;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final OfferOptionItemAccessibility getAccessibility() {
        return this.accessibility;
    }

    public final ApplyOfferBottomSheetOptionItemDisplayModel copy(String text, int iconResId, ApplyOfferType type, OfferOptionItemAccessibility accessibility) {
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(type, "type");
        return new ApplyOfferBottomSheetOptionItemDisplayModel(text, iconResId, type, accessibility);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ApplyOfferBottomSheetOptionItemDisplayModel)) {
            return false;
        }
        ApplyOfferBottomSheetOptionItemDisplayModel applyOfferBottomSheetOptionItemDisplayModel = (ApplyOfferBottomSheetOptionItemDisplayModel) other;
        return Intrinsics.areEqual(this.text, applyOfferBottomSheetOptionItemDisplayModel.text) && this.iconResId == applyOfferBottomSheetOptionItemDisplayModel.iconResId && Intrinsics.areEqual(this.type, applyOfferBottomSheetOptionItemDisplayModel.type) && Intrinsics.areEqual(this.accessibility, applyOfferBottomSheetOptionItemDisplayModel.accessibility);
    }

    public final OfferOptionItemAccessibility getAccessibility() {
        return this.accessibility;
    }

    public final int getIconResId() {
        return this.iconResId;
    }

    public final String getText() {
        return this.text;
    }

    public final ApplyOfferType getType() {
        return this.type;
    }

    public int hashCode() {
        int iHashCode = ((((this.text.hashCode() * 31) + Integer.hashCode(this.iconResId)) * 31) + this.type.hashCode()) * 31;
        OfferOptionItemAccessibility offerOptionItemAccessibility = this.accessibility;
        return iHashCode + (offerOptionItemAccessibility == null ? 0 : offerOptionItemAccessibility.hashCode());
    }

    public String toString() {
        return "ApplyOfferBottomSheetOptionItemDisplayModel(text=" + this.text + ", iconResId=" + this.iconResId + ", type=" + this.type + ", accessibility=" + this.accessibility + ")";
    }

    public /* synthetic */ ApplyOfferBottomSheetOptionItemDisplayModel(String str, int i, ApplyOfferType applyOfferType, OfferOptionItemAccessibility offerOptionItemAccessibility, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, i, applyOfferType, (i2 & 8) != 0 ? null : offerOptionItemAccessibility);
    }
}
