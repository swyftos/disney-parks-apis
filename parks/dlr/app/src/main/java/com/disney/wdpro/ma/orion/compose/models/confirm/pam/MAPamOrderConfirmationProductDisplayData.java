package com.disney.wdpro.ma.orion.compose.models.confirm.pam;

import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.looksery.sdk.touch.Gestures;
import com.newrelic.agent.android.distributedtracing.DistributedTracing;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b!\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B]\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\b\u0012\u0006\u0010\t\u001a\u00020\u0006\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\u0006\u0010\u000b\u001a\u00020\u0003\u0012\u0006\u0010\f\u001a\u00020\u0003\u0012\u0006\u0010\r\u001a\u00020\u0006\u0012\u0006\u0010\u000e\u001a\u00020\u0006¢\u0006\u0004\b\u000f\u0010\u0010J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\t\u0010 \u001a\u00020\u0006HÆ\u0003J\u000f\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00060\bHÆ\u0003J\t\u0010\"\u001a\u00020\u0006HÆ\u0003J\t\u0010#\u001a\u00020\u0003HÆ\u0003J\t\u0010$\u001a\u00020\u0003HÆ\u0003J\t\u0010%\u001a\u00020\u0003HÆ\u0003J\t\u0010&\u001a\u00020\u0006HÆ\u0003J\t\u0010'\u001a\u00020\u0006HÆ\u0003Js\u0010(\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\b2\b\b\u0002\u0010\t\u001a\u00020\u00062\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\u00032\b\b\u0002\u0010\r\u001a\u00020\u00062\b\b\u0002\u0010\u000e\u001a\u00020\u0006HÆ\u0001J\u0013\u0010)\u001a\u00020*2\b\u0010+\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010,\u001a\u00020-HÖ\u0001J\t\u0010.\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\b¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\t\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0015R\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0012R\u0011\u0010\u000b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0012R\u0011\u0010\f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0012R\u0011\u0010\r\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0015R\u0011\u0010\u000e\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0015¨\u0006/"}, d2 = {"Lcom/disney/wdpro/ma/orion/compose/models/confirm/pam/MAPamOrderConfirmationProductDisplayData;", "", DistributedTracing.NR_ID_ATTRIBUTE, "", "productContentId", "productOptionsText", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "productOptionAttractionTexts", "", "validDateLabel", "guestNames", "priceEach", "subTotalPrice", "subTotalLine", "importantDetailsCTA", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Ljava/util/List;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;)V", "getId", "()Ljava/lang/String;", "getProductContentId", "getProductOptionsText", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getProductOptionAttractionTexts", "()Ljava/util/List;", "getValidDateLabel", "getGuestNames", "getPriceEach", "getSubTotalPrice", "getSubTotalLine", "getImportantDetailsCTA", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "copy", "equals", "", "other", "hashCode", "", "toString", "orion-compose-models_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class MAPamOrderConfirmationProductDisplayData {
    public static final int $stable = 8;

    @NotNull
    private final String guestNames;

    @NotNull
    private final String id;

    @NotNull
    private final TextWithAccessibility importantDetailsCTA;

    @NotNull
    private final String priceEach;

    @NotNull
    private final String productContentId;

    @NotNull
    private final List<TextWithAccessibility> productOptionAttractionTexts;

    @NotNull
    private final TextWithAccessibility productOptionsText;

    @NotNull
    private final TextWithAccessibility subTotalLine;

    @NotNull
    private final String subTotalPrice;

    @NotNull
    private final TextWithAccessibility validDateLabel;

    public MAPamOrderConfirmationProductDisplayData(@NotNull String str, @NotNull String str2, @NotNull TextWithAccessibility textWithAccessibility, @NotNull List<TextWithAccessibility> list, @NotNull TextWithAccessibility textWithAccessibility2, @NotNull String str3, @NotNull String str4, @NotNull String str5, @NotNull TextWithAccessibility textWithAccessibility3, @NotNull TextWithAccessibility textWithAccessibility4) {
        Intrinsics.checkNotNullParameter(str, DistributedTracing.NR_ID_ATTRIBUTE);
        Intrinsics.checkNotNullParameter(str2, "productContentId");
        Intrinsics.checkNotNullParameter(textWithAccessibility, "productOptionsText");
        Intrinsics.checkNotNullParameter(list, "productOptionAttractionTexts");
        Intrinsics.checkNotNullParameter(textWithAccessibility2, "validDateLabel");
        Intrinsics.checkNotNullParameter(str3, "guestNames");
        Intrinsics.checkNotNullParameter(str4, "priceEach");
        Intrinsics.checkNotNullParameter(str5, "subTotalPrice");
        Intrinsics.checkNotNullParameter(textWithAccessibility3, "subTotalLine");
        Intrinsics.checkNotNullParameter(textWithAccessibility4, "importantDetailsCTA");
        this.id = str;
        this.productContentId = str2;
        this.productOptionsText = textWithAccessibility;
        this.productOptionAttractionTexts = list;
        this.validDateLabel = textWithAccessibility2;
        this.guestNames = str3;
        this.priceEach = str4;
        this.subTotalPrice = str5;
        this.subTotalLine = textWithAccessibility3;
        this.importantDetailsCTA = textWithAccessibility4;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ MAPamOrderConfirmationProductDisplayData copy$default(MAPamOrderConfirmationProductDisplayData mAPamOrderConfirmationProductDisplayData, String str, String str2, TextWithAccessibility textWithAccessibility, List list, TextWithAccessibility textWithAccessibility2, String str3, String str4, String str5, TextWithAccessibility textWithAccessibility3, TextWithAccessibility textWithAccessibility4, int i, Object obj) {
        if ((i & 1) != 0) {
            str = mAPamOrderConfirmationProductDisplayData.id;
        }
        if ((i & 2) != 0) {
            str2 = mAPamOrderConfirmationProductDisplayData.productContentId;
        }
        if ((i & 4) != 0) {
            textWithAccessibility = mAPamOrderConfirmationProductDisplayData.productOptionsText;
        }
        if ((i & 8) != 0) {
            list = mAPamOrderConfirmationProductDisplayData.productOptionAttractionTexts;
        }
        if ((i & 16) != 0) {
            textWithAccessibility2 = mAPamOrderConfirmationProductDisplayData.validDateLabel;
        }
        if ((i & 32) != 0) {
            str3 = mAPamOrderConfirmationProductDisplayData.guestNames;
        }
        if ((i & 64) != 0) {
            str4 = mAPamOrderConfirmationProductDisplayData.priceEach;
        }
        if ((i & Gestures.TYPE_LONG_PRESS) != 0) {
            str5 = mAPamOrderConfirmationProductDisplayData.subTotalPrice;
        }
        if ((i & 256) != 0) {
            textWithAccessibility3 = mAPamOrderConfirmationProductDisplayData.subTotalLine;
        }
        if ((i & 512) != 0) {
            textWithAccessibility4 = mAPamOrderConfirmationProductDisplayData.importantDetailsCTA;
        }
        TextWithAccessibility textWithAccessibility5 = textWithAccessibility3;
        TextWithAccessibility textWithAccessibility6 = textWithAccessibility4;
        String str6 = str4;
        String str7 = str5;
        TextWithAccessibility textWithAccessibility7 = textWithAccessibility2;
        String str8 = str3;
        return mAPamOrderConfirmationProductDisplayData.copy(str, str2, textWithAccessibility, list, textWithAccessibility7, str8, str6, str7, textWithAccessibility5, textWithAccessibility6);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    @NotNull
    /* JADX INFO: renamed from: component10, reason: from getter */
    public final TextWithAccessibility getImportantDetailsCTA() {
        return this.importantDetailsCTA;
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
    public final List<TextWithAccessibility> component4() {
        return this.productOptionAttractionTexts;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final TextWithAccessibility getValidDateLabel() {
        return this.validDateLabel;
    }

    @NotNull
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getGuestNames() {
        return this.guestNames;
    }

    @NotNull
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getPriceEach() {
        return this.priceEach;
    }

    @NotNull
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getSubTotalPrice() {
        return this.subTotalPrice;
    }

    @NotNull
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final TextWithAccessibility getSubTotalLine() {
        return this.subTotalLine;
    }

    @NotNull
    public final MAPamOrderConfirmationProductDisplayData copy(@NotNull String id, @NotNull String productContentId, @NotNull TextWithAccessibility productOptionsText, @NotNull List<TextWithAccessibility> productOptionAttractionTexts, @NotNull TextWithAccessibility validDateLabel, @NotNull String guestNames, @NotNull String priceEach, @NotNull String subTotalPrice, @NotNull TextWithAccessibility subTotalLine, @NotNull TextWithAccessibility importantDetailsCTA) {
        Intrinsics.checkNotNullParameter(id, DistributedTracing.NR_ID_ATTRIBUTE);
        Intrinsics.checkNotNullParameter(productContentId, "productContentId");
        Intrinsics.checkNotNullParameter(productOptionsText, "productOptionsText");
        Intrinsics.checkNotNullParameter(productOptionAttractionTexts, "productOptionAttractionTexts");
        Intrinsics.checkNotNullParameter(validDateLabel, "validDateLabel");
        Intrinsics.checkNotNullParameter(guestNames, "guestNames");
        Intrinsics.checkNotNullParameter(priceEach, "priceEach");
        Intrinsics.checkNotNullParameter(subTotalPrice, "subTotalPrice");
        Intrinsics.checkNotNullParameter(subTotalLine, "subTotalLine");
        Intrinsics.checkNotNullParameter(importantDetailsCTA, "importantDetailsCTA");
        return new MAPamOrderConfirmationProductDisplayData(id, productContentId, productOptionsText, productOptionAttractionTexts, validDateLabel, guestNames, priceEach, subTotalPrice, subTotalLine, importantDetailsCTA);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MAPamOrderConfirmationProductDisplayData)) {
            return false;
        }
        MAPamOrderConfirmationProductDisplayData mAPamOrderConfirmationProductDisplayData = (MAPamOrderConfirmationProductDisplayData) other;
        return Intrinsics.areEqual(this.id, mAPamOrderConfirmationProductDisplayData.id) && Intrinsics.areEqual(this.productContentId, mAPamOrderConfirmationProductDisplayData.productContentId) && Intrinsics.areEqual(this.productOptionsText, mAPamOrderConfirmationProductDisplayData.productOptionsText) && Intrinsics.areEqual(this.productOptionAttractionTexts, mAPamOrderConfirmationProductDisplayData.productOptionAttractionTexts) && Intrinsics.areEqual(this.validDateLabel, mAPamOrderConfirmationProductDisplayData.validDateLabel) && Intrinsics.areEqual(this.guestNames, mAPamOrderConfirmationProductDisplayData.guestNames) && Intrinsics.areEqual(this.priceEach, mAPamOrderConfirmationProductDisplayData.priceEach) && Intrinsics.areEqual(this.subTotalPrice, mAPamOrderConfirmationProductDisplayData.subTotalPrice) && Intrinsics.areEqual(this.subTotalLine, mAPamOrderConfirmationProductDisplayData.subTotalLine) && Intrinsics.areEqual(this.importantDetailsCTA, mAPamOrderConfirmationProductDisplayData.importantDetailsCTA);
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
    public final String getPriceEach() {
        return this.priceEach;
    }

    @NotNull
    public final String getProductContentId() {
        return this.productContentId;
    }

    @NotNull
    public final List<TextWithAccessibility> getProductOptionAttractionTexts() {
        return this.productOptionAttractionTexts;
    }

    @NotNull
    public final TextWithAccessibility getProductOptionsText() {
        return this.productOptionsText;
    }

    @NotNull
    public final TextWithAccessibility getSubTotalLine() {
        return this.subTotalLine;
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
        return (((((((((((((((((this.id.hashCode() * 31) + this.productContentId.hashCode()) * 31) + this.productOptionsText.hashCode()) * 31) + this.productOptionAttractionTexts.hashCode()) * 31) + this.validDateLabel.hashCode()) * 31) + this.guestNames.hashCode()) * 31) + this.priceEach.hashCode()) * 31) + this.subTotalPrice.hashCode()) * 31) + this.subTotalLine.hashCode()) * 31) + this.importantDetailsCTA.hashCode();
    }

    @NotNull
    public String toString() {
        return "MAPamOrderConfirmationProductDisplayData(id=" + this.id + ", productContentId=" + this.productContentId + ", productOptionsText=" + this.productOptionsText + ", productOptionAttractionTexts=" + this.productOptionAttractionTexts + ", validDateLabel=" + this.validDateLabel + ", guestNames=" + this.guestNames + ", priceEach=" + this.priceEach + ", subTotalPrice=" + this.subTotalPrice + ", subTotalLine=" + this.subTotalLine + ", importantDetailsCTA=" + this.importantDetailsCTA + ")";
    }
}
