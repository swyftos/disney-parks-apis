package com.disney.wdpro.ma.orion.compose.ui.review.detail;

import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BA\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\u0005\u0012\u0006\u0010\n\u001a\u00020\u0005\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\r\u0010\u000eJ\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001d\u001a\u00020\bHÆ\u0003J\t\u0010\u001e\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0005HÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\fHÆ\u0003JQ\u0010!\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\u00052\b\b\u0002\u0010\n\u001a\u00020\u00052\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\fHÆ\u0001J\u0013\u0010\"\u001a\u00020#2\b\u0010$\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010%\u001a\u00020&HÖ\u0001J\t\u0010'\u001a\u00020\bHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\t\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0012R\u0011\u0010\n\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0012R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019¨\u0006("}, d2 = {"Lcom/disney/wdpro/ma/orion/compose/ui/review/detail/MAReviewDetailProductDisplayData;", "", "orderItemDetails", "Lcom/disney/wdpro/ma/orion/compose/ui/review/detail/OrderItemDetails;", "productOptionsText", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "validDateLabel", "guestNames", "", "importantDetailsCTA", "removeCTA", "warningMessage", "Lcom/disney/wdpro/ma/orion/compose/ui/review/detail/IconWithTextConfig;", "<init>", "(Lcom/disney/wdpro/ma/orion/compose/ui/review/detail/OrderItemDetails;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Ljava/lang/String;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/orion/compose/ui/review/detail/IconWithTextConfig;)V", "getOrderItemDetails", "()Lcom/disney/wdpro/ma/orion/compose/ui/review/detail/OrderItemDetails;", "getProductOptionsText", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getValidDateLabel", "getGuestNames", "()Ljava/lang/String;", "getImportantDetailsCTA", "getRemoveCTA", "getWarningMessage", "()Lcom/disney/wdpro/ma/orion/compose/ui/review/detail/IconWithTextConfig;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "hashCode", "", "toString", "orion-compose-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class MAReviewDetailProductDisplayData {
    public static final int $stable = 8;

    @NotNull
    private final String guestNames;

    @NotNull
    private final TextWithAccessibility importantDetailsCTA;

    @NotNull
    private final OrderItemDetails orderItemDetails;

    @NotNull
    private final TextWithAccessibility productOptionsText;

    @NotNull
    private final TextWithAccessibility removeCTA;

    @NotNull
    private final TextWithAccessibility validDateLabel;

    @Nullable
    private final IconWithTextConfig warningMessage;

    public MAReviewDetailProductDisplayData(@NotNull OrderItemDetails orderItemDetails, @NotNull TextWithAccessibility textWithAccessibility, @NotNull TextWithAccessibility textWithAccessibility2, @NotNull String str, @NotNull TextWithAccessibility textWithAccessibility3, @NotNull TextWithAccessibility textWithAccessibility4, @Nullable IconWithTextConfig iconWithTextConfig) {
        Intrinsics.checkNotNullParameter(orderItemDetails, "orderItemDetails");
        Intrinsics.checkNotNullParameter(textWithAccessibility, "productOptionsText");
        Intrinsics.checkNotNullParameter(textWithAccessibility2, "validDateLabel");
        Intrinsics.checkNotNullParameter(str, "guestNames");
        Intrinsics.checkNotNullParameter(textWithAccessibility3, "importantDetailsCTA");
        Intrinsics.checkNotNullParameter(textWithAccessibility4, "removeCTA");
        this.orderItemDetails = orderItemDetails;
        this.productOptionsText = textWithAccessibility;
        this.validDateLabel = textWithAccessibility2;
        this.guestNames = str;
        this.importantDetailsCTA = textWithAccessibility3;
        this.removeCTA = textWithAccessibility4;
        this.warningMessage = iconWithTextConfig;
    }

    public static /* synthetic */ MAReviewDetailProductDisplayData copy$default(MAReviewDetailProductDisplayData mAReviewDetailProductDisplayData, OrderItemDetails orderItemDetails, TextWithAccessibility textWithAccessibility, TextWithAccessibility textWithAccessibility2, String str, TextWithAccessibility textWithAccessibility3, TextWithAccessibility textWithAccessibility4, IconWithTextConfig iconWithTextConfig, int i, Object obj) {
        if ((i & 1) != 0) {
            orderItemDetails = mAReviewDetailProductDisplayData.orderItemDetails;
        }
        if ((i & 2) != 0) {
            textWithAccessibility = mAReviewDetailProductDisplayData.productOptionsText;
        }
        if ((i & 4) != 0) {
            textWithAccessibility2 = mAReviewDetailProductDisplayData.validDateLabel;
        }
        if ((i & 8) != 0) {
            str = mAReviewDetailProductDisplayData.guestNames;
        }
        if ((i & 16) != 0) {
            textWithAccessibility3 = mAReviewDetailProductDisplayData.importantDetailsCTA;
        }
        if ((i & 32) != 0) {
            textWithAccessibility4 = mAReviewDetailProductDisplayData.removeCTA;
        }
        if ((i & 64) != 0) {
            iconWithTextConfig = mAReviewDetailProductDisplayData.warningMessage;
        }
        TextWithAccessibility textWithAccessibility5 = textWithAccessibility4;
        IconWithTextConfig iconWithTextConfig2 = iconWithTextConfig;
        TextWithAccessibility textWithAccessibility6 = textWithAccessibility3;
        TextWithAccessibility textWithAccessibility7 = textWithAccessibility2;
        return mAReviewDetailProductDisplayData.copy(orderItemDetails, textWithAccessibility, textWithAccessibility7, str, textWithAccessibility6, textWithAccessibility5, iconWithTextConfig2);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final OrderItemDetails getOrderItemDetails() {
        return this.orderItemDetails;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final TextWithAccessibility getProductOptionsText() {
        return this.productOptionsText;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final TextWithAccessibility getValidDateLabel() {
        return this.validDateLabel;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getGuestNames() {
        return this.guestNames;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final TextWithAccessibility getImportantDetailsCTA() {
        return this.importantDetailsCTA;
    }

    @NotNull
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final TextWithAccessibility getRemoveCTA() {
        return this.removeCTA;
    }

    @Nullable
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final IconWithTextConfig getWarningMessage() {
        return this.warningMessage;
    }

    @NotNull
    public final MAReviewDetailProductDisplayData copy(@NotNull OrderItemDetails orderItemDetails, @NotNull TextWithAccessibility productOptionsText, @NotNull TextWithAccessibility validDateLabel, @NotNull String guestNames, @NotNull TextWithAccessibility importantDetailsCTA, @NotNull TextWithAccessibility removeCTA, @Nullable IconWithTextConfig warningMessage) {
        Intrinsics.checkNotNullParameter(orderItemDetails, "orderItemDetails");
        Intrinsics.checkNotNullParameter(productOptionsText, "productOptionsText");
        Intrinsics.checkNotNullParameter(validDateLabel, "validDateLabel");
        Intrinsics.checkNotNullParameter(guestNames, "guestNames");
        Intrinsics.checkNotNullParameter(importantDetailsCTA, "importantDetailsCTA");
        Intrinsics.checkNotNullParameter(removeCTA, "removeCTA");
        return new MAReviewDetailProductDisplayData(orderItemDetails, productOptionsText, validDateLabel, guestNames, importantDetailsCTA, removeCTA, warningMessage);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MAReviewDetailProductDisplayData)) {
            return false;
        }
        MAReviewDetailProductDisplayData mAReviewDetailProductDisplayData = (MAReviewDetailProductDisplayData) other;
        return Intrinsics.areEqual(this.orderItemDetails, mAReviewDetailProductDisplayData.orderItemDetails) && Intrinsics.areEqual(this.productOptionsText, mAReviewDetailProductDisplayData.productOptionsText) && Intrinsics.areEqual(this.validDateLabel, mAReviewDetailProductDisplayData.validDateLabel) && Intrinsics.areEqual(this.guestNames, mAReviewDetailProductDisplayData.guestNames) && Intrinsics.areEqual(this.importantDetailsCTA, mAReviewDetailProductDisplayData.importantDetailsCTA) && Intrinsics.areEqual(this.removeCTA, mAReviewDetailProductDisplayData.removeCTA) && Intrinsics.areEqual(this.warningMessage, mAReviewDetailProductDisplayData.warningMessage);
    }

    @NotNull
    public final String getGuestNames() {
        return this.guestNames;
    }

    @NotNull
    public final TextWithAccessibility getImportantDetailsCTA() {
        return this.importantDetailsCTA;
    }

    @NotNull
    public final OrderItemDetails getOrderItemDetails() {
        return this.orderItemDetails;
    }

    @NotNull
    public final TextWithAccessibility getProductOptionsText() {
        return this.productOptionsText;
    }

    @NotNull
    public final TextWithAccessibility getRemoveCTA() {
        return this.removeCTA;
    }

    @NotNull
    public final TextWithAccessibility getValidDateLabel() {
        return this.validDateLabel;
    }

    @Nullable
    public final IconWithTextConfig getWarningMessage() {
        return this.warningMessage;
    }

    public int hashCode() {
        int iHashCode = ((((((((((this.orderItemDetails.hashCode() * 31) + this.productOptionsText.hashCode()) * 31) + this.validDateLabel.hashCode()) * 31) + this.guestNames.hashCode()) * 31) + this.importantDetailsCTA.hashCode()) * 31) + this.removeCTA.hashCode()) * 31;
        IconWithTextConfig iconWithTextConfig = this.warningMessage;
        return iHashCode + (iconWithTextConfig == null ? 0 : iconWithTextConfig.hashCode());
    }

    @NotNull
    public String toString() {
        return "MAReviewDetailProductDisplayData(orderItemDetails=" + this.orderItemDetails + ", productOptionsText=" + this.productOptionsText + ", validDateLabel=" + this.validDateLabel + ", guestNames=" + this.guestNames + ", importantDetailsCTA=" + this.importantDetailsCTA + ", removeCTA=" + this.removeCTA + ", warningMessage=" + this.warningMessage + ")";
    }
}
