package com.disney.commerce.hkdlcommercelib.features.voucher;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.commerce.hkdlcommercelib.R;
import com.disney.dpep_database.util.objects.MethodChannelParams;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u001c\b\u0087\b\u0018\u00002\u00020\u0001Bc\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u000f\u0010\u0010J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010 \u001a\u00020\bHÆ\u0003J\t\u0010!\u001a\u00020\bHÆ\u0003J\t\u0010\"\u001a\u00020\u000bHÆ\u0003J\t\u0010#\u001a\u00020\u000bHÆ\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\u000eHÆ\u0003Jk\u0010%\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\u000b2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000eHÆ\u0001J\u0013\u0010&\u001a\u00020\b2\b\u0010'\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010(\u001a\u00020\u000bHÖ\u0001J\t\u0010)\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0012R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0012R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\u0016R\u0011\u0010\t\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0016R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\f\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0018R\u0013\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001b¨\u0006*"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/features/voucher/DiscountOfferDisplayModel;", C4Constants.LogDomain.DEFAULT, MethodChannelParams.ID, C4Constants.LogDomain.DEFAULT, "emptyLabel", "title", "subtitle", "isSelected", C4Constants.LogDomain.DEFAULT, "isImageVisible", "selectedImageRes", C4Constants.LogDomain.DEFAULT, "unselectedImageRes", "accessibility", "Lcom/disney/commerce/hkdlcommercelib/features/voucher/DiscountOfferAccessibility;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZIILcom/disney/commerce/hkdlcommercelib/features/voucher/DiscountOfferAccessibility;)V", "getId", "()Ljava/lang/String;", "getEmptyLabel", "getTitle", "getSubtitle", "()Z", "getSelectedImageRes", "()I", "getUnselectedImageRes", "getAccessibility", "()Lcom/disney/commerce/hkdlcommercelib/features/voucher/DiscountOfferAccessibility;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "other", "hashCode", "toString", "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final /* data */ class DiscountOfferDisplayModel {
    public static final int $stable = 0;
    private final DiscountOfferAccessibility accessibility;
    private final String emptyLabel;
    private final String id;
    private final boolean isImageVisible;
    private final boolean isSelected;
    private final int selectedImageRes;
    private final String subtitle;
    private final String title;
    private final int unselectedImageRes;

    public DiscountOfferDisplayModel(String str, String str2, String str3, String str4, boolean z, boolean z2, int i, int i2, DiscountOfferAccessibility discountOfferAccessibility) {
        Intrinsics.checkNotNullParameter(str, MethodChannelParams.ID);
        this.id = str;
        this.emptyLabel = str2;
        this.title = str3;
        this.subtitle = str4;
        this.isSelected = z;
        this.isImageVisible = z2;
        this.selectedImageRes = i;
        this.unselectedImageRes = i2;
        this.accessibility = discountOfferAccessibility;
    }

    public static /* synthetic */ DiscountOfferDisplayModel copy$default(DiscountOfferDisplayModel discountOfferDisplayModel, String str, String str2, String str3, String str4, boolean z, boolean z2, int i, int i2, DiscountOfferAccessibility discountOfferAccessibility, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = discountOfferDisplayModel.id;
        }
        if ((i3 & 2) != 0) {
            str2 = discountOfferDisplayModel.emptyLabel;
        }
        if ((i3 & 4) != 0) {
            str3 = discountOfferDisplayModel.title;
        }
        if ((i3 & 8) != 0) {
            str4 = discountOfferDisplayModel.subtitle;
        }
        if ((i3 & 16) != 0) {
            z = discountOfferDisplayModel.isSelected;
        }
        if ((i3 & 32) != 0) {
            z2 = discountOfferDisplayModel.isImageVisible;
        }
        if ((i3 & 64) != 0) {
            i = discountOfferDisplayModel.selectedImageRes;
        }
        if ((i3 & 128) != 0) {
            i2 = discountOfferDisplayModel.unselectedImageRes;
        }
        if ((i3 & 256) != 0) {
            discountOfferAccessibility = discountOfferDisplayModel.accessibility;
        }
        int i4 = i2;
        DiscountOfferAccessibility discountOfferAccessibility2 = discountOfferAccessibility;
        boolean z3 = z2;
        int i5 = i;
        boolean z4 = z;
        String str5 = str3;
        return discountOfferDisplayModel.copy(str, str2, str5, str4, z4, z3, i5, i4, discountOfferAccessibility2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getEmptyLabel() {
        return this.emptyLabel;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getSubtitle() {
        return this.subtitle;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final boolean getIsSelected() {
        return this.isSelected;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final boolean getIsImageVisible() {
        return this.isImageVisible;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final int getSelectedImageRes() {
        return this.selectedImageRes;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final int getUnselectedImageRes() {
        return this.unselectedImageRes;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final DiscountOfferAccessibility getAccessibility() {
        return this.accessibility;
    }

    public final DiscountOfferDisplayModel copy(String id, String emptyLabel, String title, String subtitle, boolean isSelected, boolean isImageVisible, int selectedImageRes, int unselectedImageRes, DiscountOfferAccessibility accessibility) {
        Intrinsics.checkNotNullParameter(id, MethodChannelParams.ID);
        return new DiscountOfferDisplayModel(id, emptyLabel, title, subtitle, isSelected, isImageVisible, selectedImageRes, unselectedImageRes, accessibility);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DiscountOfferDisplayModel)) {
            return false;
        }
        DiscountOfferDisplayModel discountOfferDisplayModel = (DiscountOfferDisplayModel) other;
        return Intrinsics.areEqual(this.id, discountOfferDisplayModel.id) && Intrinsics.areEqual(this.emptyLabel, discountOfferDisplayModel.emptyLabel) && Intrinsics.areEqual(this.title, discountOfferDisplayModel.title) && Intrinsics.areEqual(this.subtitle, discountOfferDisplayModel.subtitle) && this.isSelected == discountOfferDisplayModel.isSelected && this.isImageVisible == discountOfferDisplayModel.isImageVisible && this.selectedImageRes == discountOfferDisplayModel.selectedImageRes && this.unselectedImageRes == discountOfferDisplayModel.unselectedImageRes && Intrinsics.areEqual(this.accessibility, discountOfferDisplayModel.accessibility);
    }

    public final DiscountOfferAccessibility getAccessibility() {
        return this.accessibility;
    }

    public final String getEmptyLabel() {
        return this.emptyLabel;
    }

    public final String getId() {
        return this.id;
    }

    public final int getSelectedImageRes() {
        return this.selectedImageRes;
    }

    public final String getSubtitle() {
        return this.subtitle;
    }

    public final String getTitle() {
        return this.title;
    }

    public final int getUnselectedImageRes() {
        return this.unselectedImageRes;
    }

    public int hashCode() {
        int iHashCode = this.id.hashCode() * 31;
        String str = this.emptyLabel;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.title;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.subtitle;
        int iHashCode4 = (((((((((iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31) + Boolean.hashCode(this.isSelected)) * 31) + Boolean.hashCode(this.isImageVisible)) * 31) + Integer.hashCode(this.selectedImageRes)) * 31) + Integer.hashCode(this.unselectedImageRes)) * 31;
        DiscountOfferAccessibility discountOfferAccessibility = this.accessibility;
        return iHashCode4 + (discountOfferAccessibility != null ? discountOfferAccessibility.hashCode() : 0);
    }

    public final boolean isImageVisible() {
        return this.isImageVisible;
    }

    public final boolean isSelected() {
        return this.isSelected;
    }

    public String toString() {
        return "DiscountOfferDisplayModel(id=" + this.id + ", emptyLabel=" + this.emptyLabel + ", title=" + this.title + ", subtitle=" + this.subtitle + ", isSelected=" + this.isSelected + ", isImageVisible=" + this.isImageVisible + ", selectedImageRes=" + this.selectedImageRes + ", unselectedImageRes=" + this.unselectedImageRes + ", accessibility=" + this.accessibility + ")";
    }

    public /* synthetic */ DiscountOfferDisplayModel(String str, String str2, String str3, String str4, boolean z, boolean z2, int i, int i2, DiscountOfferAccessibility discountOfferAccessibility, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i3 & 2) != 0 ? null : str2, str3, (i3 & 8) != 0 ? null : str4, z, (i3 & 32) != 0 ? true : z2, (i3 & 64) != 0 ? R.drawable.icon_checkbox_selected : i, (i3 & 128) != 0 ? R.drawable.icon_checkbox_unselected : i2, (i3 & 256) != 0 ? null : discountOfferAccessibility);
    }
}
