package com.disney.wdpro.ma.orion.compose.ui.confirm;

import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.newrelic.agent.android.distributedtracing.DistributedTracing;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B?\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u0006¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0006HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0006HÆ\u0003JO\u0010\u001d\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u001e\u001a\u00020\u001f2\b\u0010 \u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010!\u001a\u00020\"HÖ\u0001J\t\u0010#\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0007\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000eR\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u000eR\u0011\u0010\n\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0011¨\u0006$"}, d2 = {"Lcom/disney/wdpro/ma/orion/compose/ui/confirm/MAOrderConfirmationProductDisplayData;", "", DistributedTracing.NR_ID_ATTRIBUTE, "", "productContentId", "productOptionsText", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "validDateLabel", "guestNames", "subTotalPrice", "importantDetailsCTA", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;)V", "getId", "()Ljava/lang/String;", "getProductContentId", "getProductOptionsText", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getValidDateLabel", "getGuestNames", "getSubTotalPrice", "getImportantDetailsCTA", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "hashCode", "", "toString", "orion-compose-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class MAOrderConfirmationProductDisplayData {
    public static final int $stable = 8;

    @NotNull
    private final String guestNames;

    @NotNull
    private final String id;

    @NotNull
    private final TextWithAccessibility importantDetailsCTA;

    @NotNull
    private final String productContentId;

    @NotNull
    private final TextWithAccessibility productOptionsText;

    @NotNull
    private final String subTotalPrice;

    @NotNull
    private final TextWithAccessibility validDateLabel;

    public MAOrderConfirmationProductDisplayData(@NotNull String str, @NotNull String str2, @NotNull TextWithAccessibility textWithAccessibility, @NotNull TextWithAccessibility textWithAccessibility2, @NotNull String str3, @NotNull String str4, @NotNull TextWithAccessibility textWithAccessibility3) {
        Intrinsics.checkNotNullParameter(str, DistributedTracing.NR_ID_ATTRIBUTE);
        Intrinsics.checkNotNullParameter(str2, "productContentId");
        Intrinsics.checkNotNullParameter(textWithAccessibility, "productOptionsText");
        Intrinsics.checkNotNullParameter(textWithAccessibility2, "validDateLabel");
        Intrinsics.checkNotNullParameter(str3, "guestNames");
        Intrinsics.checkNotNullParameter(str4, "subTotalPrice");
        Intrinsics.checkNotNullParameter(textWithAccessibility3, "importantDetailsCTA");
        this.id = str;
        this.productContentId = str2;
        this.productOptionsText = textWithAccessibility;
        this.validDateLabel = textWithAccessibility2;
        this.guestNames = str3;
        this.subTotalPrice = str4;
        this.importantDetailsCTA = textWithAccessibility3;
    }

    public static /* synthetic */ MAOrderConfirmationProductDisplayData copy$default(MAOrderConfirmationProductDisplayData mAOrderConfirmationProductDisplayData, String str, String str2, TextWithAccessibility textWithAccessibility, TextWithAccessibility textWithAccessibility2, String str3, String str4, TextWithAccessibility textWithAccessibility3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = mAOrderConfirmationProductDisplayData.id;
        }
        if ((i & 2) != 0) {
            str2 = mAOrderConfirmationProductDisplayData.productContentId;
        }
        if ((i & 4) != 0) {
            textWithAccessibility = mAOrderConfirmationProductDisplayData.productOptionsText;
        }
        if ((i & 8) != 0) {
            textWithAccessibility2 = mAOrderConfirmationProductDisplayData.validDateLabel;
        }
        if ((i & 16) != 0) {
            str3 = mAOrderConfirmationProductDisplayData.guestNames;
        }
        if ((i & 32) != 0) {
            str4 = mAOrderConfirmationProductDisplayData.subTotalPrice;
        }
        if ((i & 64) != 0) {
            textWithAccessibility3 = mAOrderConfirmationProductDisplayData.importantDetailsCTA;
        }
        String str5 = str4;
        TextWithAccessibility textWithAccessibility4 = textWithAccessibility3;
        String str6 = str3;
        TextWithAccessibility textWithAccessibility5 = textWithAccessibility;
        return mAOrderConfirmationProductDisplayData.copy(str, str2, textWithAccessibility5, textWithAccessibility2, str6, str5, textWithAccessibility4);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getProductContentId() {
        return this.productContentId;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final TextWithAccessibility getProductOptionsText() {
        return this.productOptionsText;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final TextWithAccessibility getValidDateLabel() {
        return this.validDateLabel;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getGuestNames() {
        return this.guestNames;
    }

    @NotNull
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getSubTotalPrice() {
        return this.subTotalPrice;
    }

    @NotNull
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final TextWithAccessibility getImportantDetailsCTA() {
        return this.importantDetailsCTA;
    }

    @NotNull
    public final MAOrderConfirmationProductDisplayData copy(@NotNull String id, @NotNull String productContentId, @NotNull TextWithAccessibility productOptionsText, @NotNull TextWithAccessibility validDateLabel, @NotNull String guestNames, @NotNull String subTotalPrice, @NotNull TextWithAccessibility importantDetailsCTA) {
        Intrinsics.checkNotNullParameter(id, DistributedTracing.NR_ID_ATTRIBUTE);
        Intrinsics.checkNotNullParameter(productContentId, "productContentId");
        Intrinsics.checkNotNullParameter(productOptionsText, "productOptionsText");
        Intrinsics.checkNotNullParameter(validDateLabel, "validDateLabel");
        Intrinsics.checkNotNullParameter(guestNames, "guestNames");
        Intrinsics.checkNotNullParameter(subTotalPrice, "subTotalPrice");
        Intrinsics.checkNotNullParameter(importantDetailsCTA, "importantDetailsCTA");
        return new MAOrderConfirmationProductDisplayData(id, productContentId, productOptionsText, validDateLabel, guestNames, subTotalPrice, importantDetailsCTA);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MAOrderConfirmationProductDisplayData)) {
            return false;
        }
        MAOrderConfirmationProductDisplayData mAOrderConfirmationProductDisplayData = (MAOrderConfirmationProductDisplayData) other;
        return Intrinsics.areEqual(this.id, mAOrderConfirmationProductDisplayData.id) && Intrinsics.areEqual(this.productContentId, mAOrderConfirmationProductDisplayData.productContentId) && Intrinsics.areEqual(this.productOptionsText, mAOrderConfirmationProductDisplayData.productOptionsText) && Intrinsics.areEqual(this.validDateLabel, mAOrderConfirmationProductDisplayData.validDateLabel) && Intrinsics.areEqual(this.guestNames, mAOrderConfirmationProductDisplayData.guestNames) && Intrinsics.areEqual(this.subTotalPrice, mAOrderConfirmationProductDisplayData.subTotalPrice) && Intrinsics.areEqual(this.importantDetailsCTA, mAOrderConfirmationProductDisplayData.importantDetailsCTA);
    }

    @NotNull
    public final String getGuestNames() {
        return this.guestNames;
    }

    @NotNull
    public final String getId() {
        return this.id;
    }

    @NotNull
    public final TextWithAccessibility getImportantDetailsCTA() {
        return this.importantDetailsCTA;
    }

    @NotNull
    public final String getProductContentId() {
        return this.productContentId;
    }

    @NotNull
    public final TextWithAccessibility getProductOptionsText() {
        return this.productOptionsText;
    }

    @NotNull
    public final String getSubTotalPrice() {
        return this.subTotalPrice;
    }

    @NotNull
    public final TextWithAccessibility getValidDateLabel() {
        return this.validDateLabel;
    }

    public int hashCode() {
        return (((((((((((this.id.hashCode() * 31) + this.productContentId.hashCode()) * 31) + this.productOptionsText.hashCode()) * 31) + this.validDateLabel.hashCode()) * 31) + this.guestNames.hashCode()) * 31) + this.subTotalPrice.hashCode()) * 31) + this.importantDetailsCTA.hashCode();
    }

    @NotNull
    public String toString() {
        return "MAOrderConfirmationProductDisplayData(id=" + this.id + ", productContentId=" + this.productContentId + ", productOptionsText=" + this.productOptionsText + ", validDateLabel=" + this.validDateLabel + ", guestNames=" + this.guestNames + ", subTotalPrice=" + this.subTotalPrice + ", importantDetailsCTA=" + this.importantDetailsCTA + ")";
    }
}
