package com.disney.wdpro.ma.detail.domain.repositories.redeem;

import com.disney.wdpro.ma.detail.cms.dynamicdata.MADetailCMSLabelInfo;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ya0.o0;

/* JADX INFO: loaded from: dlr-dex\classes7.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0010\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0007HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0007HÆ\u0003J1\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00072\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u000fR\u0011\u0010\b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u000f¨\u0006\u001a"}, d2 = {"Lcom/disney/wdpro/ma/detail/domain/repositories/redeem/MARedemptionGuest;", "", "id", "", "displayText", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "isRedeemable", "", "isPrimary", "<init>", "(Ljava/lang/String;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;ZZ)V", "getId", "()Ljava/lang/String;", "getDisplayText", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "()Z", "component1", "component2", "component3", "component4", "copy", "equals", MADetailCMSLabelInfo.OTHER, "hashCode", "", "toString", "ma-detail-domain_release"}, k = 1, mv = {2, 2, o0.UNKNOWN_PREFIX_VALUE}, xi = 48)
public final /* data */ class MARedemptionGuest {

    @NotNull
    private final TextWithAccessibility displayText;

    @NotNull
    private final String id;
    private final boolean isPrimary;
    private final boolean isRedeemable;

    public MARedemptionGuest(@NotNull String str, @NotNull TextWithAccessibility textWithAccessibility, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(str, "id");
        Intrinsics.checkNotNullParameter(textWithAccessibility, "displayText");
        this.id = str;
        this.displayText = textWithAccessibility;
        this.isRedeemable = z;
        this.isPrimary = z2;
    }

    public static /* synthetic */ MARedemptionGuest copy$default(MARedemptionGuest mARedemptionGuest, String str, TextWithAccessibility textWithAccessibility, boolean z, boolean z2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = mARedemptionGuest.id;
        }
        if ((i & 2) != 0) {
            textWithAccessibility = mARedemptionGuest.displayText;
        }
        if ((i & 4) != 0) {
            z = mARedemptionGuest.isRedeemable;
        }
        if ((i & 8) != 0) {
            z2 = mARedemptionGuest.isPrimary;
        }
        return mARedemptionGuest.copy(str, textWithAccessibility, z, z2);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final TextWithAccessibility getDisplayText() {
        return this.displayText;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getIsRedeemable() {
        return this.isRedeemable;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getIsPrimary() {
        return this.isPrimary;
    }

    @NotNull
    public final MARedemptionGuest copy(@NotNull String id, @NotNull TextWithAccessibility displayText, boolean isRedeemable, boolean isPrimary) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(displayText, "displayText");
        return new MARedemptionGuest(id, displayText, isRedeemable, isPrimary);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MARedemptionGuest)) {
            return false;
        }
        MARedemptionGuest mARedemptionGuest = (MARedemptionGuest) other;
        return Intrinsics.areEqual(this.id, mARedemptionGuest.id) && Intrinsics.areEqual(this.displayText, mARedemptionGuest.displayText) && this.isRedeemable == mARedemptionGuest.isRedeemable && this.isPrimary == mARedemptionGuest.isPrimary;
    }

    @NotNull
    public final TextWithAccessibility getDisplayText() {
        return this.displayText;
    }

    @NotNull
    public final String getId() {
        return this.id;
    }

    public int hashCode() {
        return (((((this.id.hashCode() * 31) + this.displayText.hashCode()) * 31) + Boolean.hashCode(this.isRedeemable)) * 31) + Boolean.hashCode(this.isPrimary);
    }

    public final boolean isPrimary() {
        return this.isPrimary;
    }

    public final boolean isRedeemable() {
        return this.isRedeemable;
    }

    @NotNull
    public String toString() {
        return "MARedemptionGuest(id=" + this.id + ", displayText=" + this.displayText + ", isRedeemable=" + this.isRedeemable + ", isPrimary=" + this.isPrimary + ")";
    }
}
