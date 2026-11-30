package com.disney.wdpro.ma.orion.compose.ui.review.detail;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003J!\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/ma/orion/compose/ui/review/detail/OrionReviewDetailsScreenState;", "", "uiState", "Lcom/disney/wdpro/ma/orion/compose/ui/review/detail/ReviewDetailsUiState;", "dialogState", "Lcom/disney/wdpro/ma/orion/compose/ui/review/detail/ReviewDetailsDialogState;", "<init>", "(Lcom/disney/wdpro/ma/orion/compose/ui/review/detail/ReviewDetailsUiState;Lcom/disney/wdpro/ma/orion/compose/ui/review/detail/ReviewDetailsDialogState;)V", "getUiState", "()Lcom/disney/wdpro/ma/orion/compose/ui/review/detail/ReviewDetailsUiState;", "getDialogState", "()Lcom/disney/wdpro/ma/orion/compose/ui/review/detail/ReviewDetailsDialogState;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "orion-compose-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class OrionReviewDetailsScreenState {
    public static final int $stable = 8;

    @Nullable
    private final ReviewDetailsDialogState dialogState;

    @Nullable
    private final ReviewDetailsUiState uiState;

    public OrionReviewDetailsScreenState(@Nullable ReviewDetailsUiState reviewDetailsUiState, @Nullable ReviewDetailsDialogState reviewDetailsDialogState) {
        this.uiState = reviewDetailsUiState;
        this.dialogState = reviewDetailsDialogState;
    }

    public static /* synthetic */ OrionReviewDetailsScreenState copy$default(OrionReviewDetailsScreenState orionReviewDetailsScreenState, ReviewDetailsUiState reviewDetailsUiState, ReviewDetailsDialogState reviewDetailsDialogState, int i, Object obj) {
        if ((i & 1) != 0) {
            reviewDetailsUiState = orionReviewDetailsScreenState.uiState;
        }
        if ((i & 2) != 0) {
            reviewDetailsDialogState = orionReviewDetailsScreenState.dialogState;
        }
        return orionReviewDetailsScreenState.copy(reviewDetailsUiState, reviewDetailsDialogState);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final ReviewDetailsUiState getUiState() {
        return this.uiState;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final ReviewDetailsDialogState getDialogState() {
        return this.dialogState;
    }

    @NotNull
    public final OrionReviewDetailsScreenState copy(@Nullable ReviewDetailsUiState uiState, @Nullable ReviewDetailsDialogState dialogState) {
        return new OrionReviewDetailsScreenState(uiState, dialogState);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OrionReviewDetailsScreenState)) {
            return false;
        }
        OrionReviewDetailsScreenState orionReviewDetailsScreenState = (OrionReviewDetailsScreenState) other;
        return Intrinsics.areEqual(this.uiState, orionReviewDetailsScreenState.uiState) && Intrinsics.areEqual(this.dialogState, orionReviewDetailsScreenState.dialogState);
    }

    @Nullable
    public final ReviewDetailsDialogState getDialogState() {
        return this.dialogState;
    }

    @Nullable
    public final ReviewDetailsUiState getUiState() {
        return this.uiState;
    }

    public int hashCode() {
        ReviewDetailsUiState reviewDetailsUiState = this.uiState;
        int iHashCode = (reviewDetailsUiState == null ? 0 : reviewDetailsUiState.hashCode()) * 31;
        ReviewDetailsDialogState reviewDetailsDialogState = this.dialogState;
        return iHashCode + (reviewDetailsDialogState != null ? reviewDetailsDialogState.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "OrionReviewDetailsScreenState(uiState=" + this.uiState + ", dialogState=" + this.dialogState + ")";
    }
}
