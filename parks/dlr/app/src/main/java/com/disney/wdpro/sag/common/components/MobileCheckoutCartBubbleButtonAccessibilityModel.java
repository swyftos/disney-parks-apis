package com.disney.wdpro.sag.common.components;

import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/sag/common/components/MobileCheckoutCartBubbleButtonAccessibilityModel;", "", "iconContentDescription", "", "iconRole", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getIconContentDescription", "()Ljava/lang/String;", "getIconRole", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public final /* data */ class MobileCheckoutCartBubbleButtonAccessibilityModel {
    public static final int $stable = 0;

    @NotNull
    private final String iconContentDescription;

    @NotNull
    private final String iconRole;

    public MobileCheckoutCartBubbleButtonAccessibilityModel(@NotNull String str, @NotNull String str2) {
        Intrinsics.checkNotNullParameter(str, "iconContentDescription");
        Intrinsics.checkNotNullParameter(str2, "iconRole");
        this.iconContentDescription = str;
        this.iconRole = str2;
    }

    public static /* synthetic */ MobileCheckoutCartBubbleButtonAccessibilityModel copy$default(MobileCheckoutCartBubbleButtonAccessibilityModel mobileCheckoutCartBubbleButtonAccessibilityModel, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = mobileCheckoutCartBubbleButtonAccessibilityModel.iconContentDescription;
        }
        if ((i & 2) != 0) {
            str2 = mobileCheckoutCartBubbleButtonAccessibilityModel.iconRole;
        }
        return mobileCheckoutCartBubbleButtonAccessibilityModel.copy(str, str2);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getIconContentDescription() {
        return this.iconContentDescription;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getIconRole() {
        return this.iconRole;
    }

    @NotNull
    public final MobileCheckoutCartBubbleButtonAccessibilityModel copy(@NotNull String iconContentDescription, @NotNull String iconRole) {
        Intrinsics.checkNotNullParameter(iconContentDescription, "iconContentDescription");
        Intrinsics.checkNotNullParameter(iconRole, "iconRole");
        return new MobileCheckoutCartBubbleButtonAccessibilityModel(iconContentDescription, iconRole);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MobileCheckoutCartBubbleButtonAccessibilityModel)) {
            return false;
        }
        MobileCheckoutCartBubbleButtonAccessibilityModel mobileCheckoutCartBubbleButtonAccessibilityModel = (MobileCheckoutCartBubbleButtonAccessibilityModel) other;
        return Intrinsics.areEqual(this.iconContentDescription, mobileCheckoutCartBubbleButtonAccessibilityModel.iconContentDescription) && Intrinsics.areEqual(this.iconRole, mobileCheckoutCartBubbleButtonAccessibilityModel.iconRole);
    }

    @NotNull
    public final String getIconContentDescription() {
        return this.iconContentDescription;
    }

    @NotNull
    public final String getIconRole() {
        return this.iconRole;
    }

    public int hashCode() {
        return (this.iconContentDescription.hashCode() * 31) + this.iconRole.hashCode();
    }

    @NotNull
    public String toString() {
        return "MobileCheckoutCartBubbleButtonAccessibilityModel(iconContentDescription=" + this.iconContentDescription + ", iconRole=" + this.iconRole + ")";
    }
}
