package com.disney.wdpro.ma.orion.compose.ui.review.detail;

import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0007HÆ\u0003J)\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001b"}, d2 = {"Lcom/disney/wdpro/ma/orion/compose/ui/review/detail/MAReviewDetailEmptyState;", "", "textWithAccessibility", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "assetType", "Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "reviewDetailCTA", "Lcom/disney/wdpro/ma/orion/compose/ui/review/detail/MAReviewDetailCTAModel;", "<init>", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/assets/MAAssetType;Lcom/disney/wdpro/ma/orion/compose/ui/review/detail/MAReviewDetailCTAModel;)V", "getTextWithAccessibility", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getAssetType", "()Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "getReviewDetailCTA", "()Lcom/disney/wdpro/ma/orion/compose/ui/review/detail/MAReviewDetailCTAModel;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "", "orion-compose-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class MAReviewDetailEmptyState {
    public static final int $stable = 8;

    @Nullable
    private final MAAssetType assetType;

    @NotNull
    private final MAReviewDetailCTAModel reviewDetailCTA;

    @NotNull
    private final TextWithAccessibility textWithAccessibility;

    public MAReviewDetailEmptyState(@NotNull TextWithAccessibility textWithAccessibility, @Nullable MAAssetType mAAssetType, @NotNull MAReviewDetailCTAModel mAReviewDetailCTAModel) {
        Intrinsics.checkNotNullParameter(textWithAccessibility, "textWithAccessibility");
        Intrinsics.checkNotNullParameter(mAReviewDetailCTAModel, "reviewDetailCTA");
        this.textWithAccessibility = textWithAccessibility;
        this.assetType = mAAssetType;
        this.reviewDetailCTA = mAReviewDetailCTAModel;
    }

    public static /* synthetic */ MAReviewDetailEmptyState copy$default(MAReviewDetailEmptyState mAReviewDetailEmptyState, TextWithAccessibility textWithAccessibility, MAAssetType mAAssetType, MAReviewDetailCTAModel mAReviewDetailCTAModel, int i, Object obj) {
        if ((i & 1) != 0) {
            textWithAccessibility = mAReviewDetailEmptyState.textWithAccessibility;
        }
        if ((i & 2) != 0) {
            mAAssetType = mAReviewDetailEmptyState.assetType;
        }
        if ((i & 4) != 0) {
            mAReviewDetailCTAModel = mAReviewDetailEmptyState.reviewDetailCTA;
        }
        return mAReviewDetailEmptyState.copy(textWithAccessibility, mAAssetType, mAReviewDetailCTAModel);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final TextWithAccessibility getTextWithAccessibility() {
        return this.textWithAccessibility;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final MAAssetType getAssetType() {
        return this.assetType;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final MAReviewDetailCTAModel getReviewDetailCTA() {
        return this.reviewDetailCTA;
    }

    @NotNull
    public final MAReviewDetailEmptyState copy(@NotNull TextWithAccessibility textWithAccessibility, @Nullable MAAssetType assetType, @NotNull MAReviewDetailCTAModel reviewDetailCTA) {
        Intrinsics.checkNotNullParameter(textWithAccessibility, "textWithAccessibility");
        Intrinsics.checkNotNullParameter(reviewDetailCTA, "reviewDetailCTA");
        return new MAReviewDetailEmptyState(textWithAccessibility, assetType, reviewDetailCTA);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MAReviewDetailEmptyState)) {
            return false;
        }
        MAReviewDetailEmptyState mAReviewDetailEmptyState = (MAReviewDetailEmptyState) other;
        return Intrinsics.areEqual(this.textWithAccessibility, mAReviewDetailEmptyState.textWithAccessibility) && Intrinsics.areEqual(this.assetType, mAReviewDetailEmptyState.assetType) && Intrinsics.areEqual(this.reviewDetailCTA, mAReviewDetailEmptyState.reviewDetailCTA);
    }

    @Nullable
    public final MAAssetType getAssetType() {
        return this.assetType;
    }

    @NotNull
    public final MAReviewDetailCTAModel getReviewDetailCTA() {
        return this.reviewDetailCTA;
    }

    @NotNull
    public final TextWithAccessibility getTextWithAccessibility() {
        return this.textWithAccessibility;
    }

    public int hashCode() {
        int iHashCode = this.textWithAccessibility.hashCode() * 31;
        MAAssetType mAAssetType = this.assetType;
        return ((iHashCode + (mAAssetType == null ? 0 : mAAssetType.hashCode())) * 31) + this.reviewDetailCTA.hashCode();
    }

    @NotNull
    public String toString() {
        return "MAReviewDetailEmptyState(textWithAccessibility=" + this.textWithAccessibility + ", assetType=" + this.assetType + ", reviewDetailCTA=" + this.reviewDetailCTA + ")";
    }

    public /* synthetic */ MAReviewDetailEmptyState(TextWithAccessibility textWithAccessibility, MAAssetType mAAssetType, MAReviewDetailCTAModel mAReviewDetailCTAModel, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(textWithAccessibility, (i & 2) != 0 ? null : mAAssetType, mAReviewDetailCTAModel);
    }
}
