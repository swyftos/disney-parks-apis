package com.disney.wdpro.ma.orion.compose.ui.review.detail;

import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0006HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0006HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/ma/orion/compose/ui/review/detail/ReviewSubTotalData;", "", "disclaimerText", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "subtotalText", "subtotalValue", "", "<init>", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Ljava/lang/String;)V", "getDisclaimerText", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getSubtotalText", "getSubtotalValue", "()Ljava/lang/String;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "orion-compose-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class ReviewSubTotalData {
    public static final int $stable = 8;

    @NotNull
    private final TextWithAccessibility disclaimerText;

    @NotNull
    private final TextWithAccessibility subtotalText;

    @NotNull
    private final String subtotalValue;

    public ReviewSubTotalData(@NotNull TextWithAccessibility textWithAccessibility, @NotNull TextWithAccessibility textWithAccessibility2, @NotNull String str) {
        Intrinsics.checkNotNullParameter(textWithAccessibility, "disclaimerText");
        Intrinsics.checkNotNullParameter(textWithAccessibility2, "subtotalText");
        Intrinsics.checkNotNullParameter(str, "subtotalValue");
        this.disclaimerText = textWithAccessibility;
        this.subtotalText = textWithAccessibility2;
        this.subtotalValue = str;
    }

    public static /* synthetic */ ReviewSubTotalData copy$default(ReviewSubTotalData reviewSubTotalData, TextWithAccessibility textWithAccessibility, TextWithAccessibility textWithAccessibility2, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            textWithAccessibility = reviewSubTotalData.disclaimerText;
        }
        if ((i & 2) != 0) {
            textWithAccessibility2 = reviewSubTotalData.subtotalText;
        }
        if ((i & 4) != 0) {
            str = reviewSubTotalData.subtotalValue;
        }
        return reviewSubTotalData.copy(textWithAccessibility, textWithAccessibility2, str);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final TextWithAccessibility getDisclaimerText() {
        return this.disclaimerText;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final TextWithAccessibility getSubtotalText() {
        return this.subtotalText;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getSubtotalValue() {
        return this.subtotalValue;
    }

    @NotNull
    public final ReviewSubTotalData copy(@NotNull TextWithAccessibility disclaimerText, @NotNull TextWithAccessibility subtotalText, @NotNull String subtotalValue) {
        Intrinsics.checkNotNullParameter(disclaimerText, "disclaimerText");
        Intrinsics.checkNotNullParameter(subtotalText, "subtotalText");
        Intrinsics.checkNotNullParameter(subtotalValue, "subtotalValue");
        return new ReviewSubTotalData(disclaimerText, subtotalText, subtotalValue);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ReviewSubTotalData)) {
            return false;
        }
        ReviewSubTotalData reviewSubTotalData = (ReviewSubTotalData) other;
        return Intrinsics.areEqual(this.disclaimerText, reviewSubTotalData.disclaimerText) && Intrinsics.areEqual(this.subtotalText, reviewSubTotalData.subtotalText) && Intrinsics.areEqual(this.subtotalValue, reviewSubTotalData.subtotalValue);
    }

    @NotNull
    public final TextWithAccessibility getDisclaimerText() {
        return this.disclaimerText;
    }

    @NotNull
    public final TextWithAccessibility getSubtotalText() {
        return this.subtotalText;
    }

    @NotNull
    public final String getSubtotalValue() {
        return this.subtotalValue;
    }

    public int hashCode() {
        return (((this.disclaimerText.hashCode() * 31) + this.subtotalText.hashCode()) * 31) + this.subtotalValue.hashCode();
    }

    @NotNull
    public String toString() {
        return "ReviewSubTotalData(disclaimerText=" + this.disclaimerText + ", subtotalText=" + this.subtotalText + ", subtotalValue=" + this.subtotalValue + ")";
    }
}
