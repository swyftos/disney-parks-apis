package com.disney.wdpro.opp.dine.mvvm.cart.presentation.components;

import com.disney.wdpro.fnb.commons.compose.ui.components.location.FetchHomeLocationsUseCaseImpl;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J'\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/cart/presentation/components/MobileOrderCartFooterCopy;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "subtotal", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "reviewOrderSummary", "addMoreItems", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getSubtotal", "()Ljava/lang/String;", "getReviewOrderSummary", "getAddMoreItems", "component1", "component2", "component3", "copy", "equals", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "other", "hashCode", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "toString", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class MobileOrderCartFooterCopy {
    public static final int $stable = 0;

    @NotNull
    private final String addMoreItems;

    @NotNull
    private final String reviewOrderSummary;

    @NotNull
    private final String subtotal;

    public MobileOrderCartFooterCopy(@NotNull String str, @NotNull String str2, @NotNull String str3) {
        Intrinsics.checkNotNullParameter(str, "subtotal");
        Intrinsics.checkNotNullParameter(str2, "reviewOrderSummary");
        Intrinsics.checkNotNullParameter(str3, "addMoreItems");
        this.subtotal = str;
        this.reviewOrderSummary = str2;
        this.addMoreItems = str3;
    }

    public static /* synthetic */ MobileOrderCartFooterCopy copy$default(MobileOrderCartFooterCopy mobileOrderCartFooterCopy, String str, String str2, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = mobileOrderCartFooterCopy.subtotal;
        }
        if ((i & 2) != 0) {
            str2 = mobileOrderCartFooterCopy.reviewOrderSummary;
        }
        if ((i & 4) != 0) {
            str3 = mobileOrderCartFooterCopy.addMoreItems;
        }
        return mobileOrderCartFooterCopy.copy(str, str2, str3);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getSubtotal() {
        return this.subtotal;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getReviewOrderSummary() {
        return this.reviewOrderSummary;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getAddMoreItems() {
        return this.addMoreItems;
    }

    @NotNull
    public final MobileOrderCartFooterCopy copy(@NotNull String subtotal, @NotNull String reviewOrderSummary, @NotNull String addMoreItems) {
        Intrinsics.checkNotNullParameter(subtotal, "subtotal");
        Intrinsics.checkNotNullParameter(reviewOrderSummary, "reviewOrderSummary");
        Intrinsics.checkNotNullParameter(addMoreItems, "addMoreItems");
        return new MobileOrderCartFooterCopy(subtotal, reviewOrderSummary, addMoreItems);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MobileOrderCartFooterCopy)) {
            return false;
        }
        MobileOrderCartFooterCopy mobileOrderCartFooterCopy = (MobileOrderCartFooterCopy) other;
        return Intrinsics.areEqual(this.subtotal, mobileOrderCartFooterCopy.subtotal) && Intrinsics.areEqual(this.reviewOrderSummary, mobileOrderCartFooterCopy.reviewOrderSummary) && Intrinsics.areEqual(this.addMoreItems, mobileOrderCartFooterCopy.addMoreItems);
    }

    @NotNull
    public final String getAddMoreItems() {
        return this.addMoreItems;
    }

    @NotNull
    public final String getReviewOrderSummary() {
        return this.reviewOrderSummary;
    }

    @NotNull
    public final String getSubtotal() {
        return this.subtotal;
    }

    public int hashCode() {
        return (((this.subtotal.hashCode() * 31) + this.reviewOrderSummary.hashCode()) * 31) + this.addMoreItems.hashCode();
    }

    @NotNull
    public String toString() {
        return "MobileOrderCartFooterCopy(subtotal=" + this.subtotal + ", reviewOrderSummary=" + this.reviewOrderSummary + ", addMoreItems=" + this.addMoreItems + ")";
    }
}
