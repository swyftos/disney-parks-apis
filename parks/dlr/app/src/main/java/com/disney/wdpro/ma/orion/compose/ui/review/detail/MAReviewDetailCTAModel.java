package com.disney.wdpro.ma.orion.compose.ui.review.detail;

import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0011\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0006HÆ\u0003J1\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00062\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000e¨\u0006\u001b"}, d2 = {"Lcom/disney/wdpro/ma/orion/compose/ui/review/detail/MAReviewDetailCTAModel;", "", "primaryCTAText", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "secondaryCTAText", "primaryCTAEnabled", "", "secondaryCTAEnabled", "<init>", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;ZZ)V", "getPrimaryCTAText", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getSecondaryCTAText", "getPrimaryCTAEnabled", "()Z", "getSecondaryCTAEnabled", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", "", "toString", "", "orion-compose-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class MAReviewDetailCTAModel {
    public static final int $stable = 8;
    private final boolean primaryCTAEnabled;

    @NotNull
    private final TextWithAccessibility primaryCTAText;
    private final boolean secondaryCTAEnabled;

    @NotNull
    private final TextWithAccessibility secondaryCTAText;

    public MAReviewDetailCTAModel(@NotNull TextWithAccessibility textWithAccessibility, @NotNull TextWithAccessibility textWithAccessibility2, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(textWithAccessibility, "primaryCTAText");
        Intrinsics.checkNotNullParameter(textWithAccessibility2, "secondaryCTAText");
        this.primaryCTAText = textWithAccessibility;
        this.secondaryCTAText = textWithAccessibility2;
        this.primaryCTAEnabled = z;
        this.secondaryCTAEnabled = z2;
    }

    public static /* synthetic */ MAReviewDetailCTAModel copy$default(MAReviewDetailCTAModel mAReviewDetailCTAModel, TextWithAccessibility textWithAccessibility, TextWithAccessibility textWithAccessibility2, boolean z, boolean z2, int i, Object obj) {
        if ((i & 1) != 0) {
            textWithAccessibility = mAReviewDetailCTAModel.primaryCTAText;
        }
        if ((i & 2) != 0) {
            textWithAccessibility2 = mAReviewDetailCTAModel.secondaryCTAText;
        }
        if ((i & 4) != 0) {
            z = mAReviewDetailCTAModel.primaryCTAEnabled;
        }
        if ((i & 8) != 0) {
            z2 = mAReviewDetailCTAModel.secondaryCTAEnabled;
        }
        return mAReviewDetailCTAModel.copy(textWithAccessibility, textWithAccessibility2, z, z2);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final TextWithAccessibility getPrimaryCTAText() {
        return this.primaryCTAText;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final TextWithAccessibility getSecondaryCTAText() {
        return this.secondaryCTAText;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getPrimaryCTAEnabled() {
        return this.primaryCTAEnabled;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getSecondaryCTAEnabled() {
        return this.secondaryCTAEnabled;
    }

    @NotNull
    public final MAReviewDetailCTAModel copy(@NotNull TextWithAccessibility primaryCTAText, @NotNull TextWithAccessibility secondaryCTAText, boolean primaryCTAEnabled, boolean secondaryCTAEnabled) {
        Intrinsics.checkNotNullParameter(primaryCTAText, "primaryCTAText");
        Intrinsics.checkNotNullParameter(secondaryCTAText, "secondaryCTAText");
        return new MAReviewDetailCTAModel(primaryCTAText, secondaryCTAText, primaryCTAEnabled, secondaryCTAEnabled);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MAReviewDetailCTAModel)) {
            return false;
        }
        MAReviewDetailCTAModel mAReviewDetailCTAModel = (MAReviewDetailCTAModel) other;
        return Intrinsics.areEqual(this.primaryCTAText, mAReviewDetailCTAModel.primaryCTAText) && Intrinsics.areEqual(this.secondaryCTAText, mAReviewDetailCTAModel.secondaryCTAText) && this.primaryCTAEnabled == mAReviewDetailCTAModel.primaryCTAEnabled && this.secondaryCTAEnabled == mAReviewDetailCTAModel.secondaryCTAEnabled;
    }

    public final boolean getPrimaryCTAEnabled() {
        return this.primaryCTAEnabled;
    }

    @NotNull
    public final TextWithAccessibility getPrimaryCTAText() {
        return this.primaryCTAText;
    }

    public final boolean getSecondaryCTAEnabled() {
        return this.secondaryCTAEnabled;
    }

    @NotNull
    public final TextWithAccessibility getSecondaryCTAText() {
        return this.secondaryCTAText;
    }

    public int hashCode() {
        return (((((this.primaryCTAText.hashCode() * 31) + this.secondaryCTAText.hashCode()) * 31) + Boolean.hashCode(this.primaryCTAEnabled)) * 31) + Boolean.hashCode(this.secondaryCTAEnabled);
    }

    @NotNull
    public String toString() {
        return "MAReviewDetailCTAModel(primaryCTAText=" + this.primaryCTAText + ", secondaryCTAText=" + this.secondaryCTAText + ", primaryCTAEnabled=" + this.primaryCTAEnabled + ", secondaryCTAEnabled=" + this.secondaryCTAEnabled + ")";
    }

    public /* synthetic */ MAReviewDetailCTAModel(TextWithAccessibility textWithAccessibility, TextWithAccessibility textWithAccessibility2, boolean z, boolean z2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(textWithAccessibility, textWithAccessibility2, (i & 4) != 0 ? true : z, (i & 8) != 0 ? true : z2);
    }
}
