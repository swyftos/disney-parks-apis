package com.disney.wdpro.opp.dine.mvvm.cart.presentation.components;

import com.disney.wdpro.fnb.commons.compose.ui.components.location.FetchHomeLocationsUseCaseImpl;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J+\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/cart/presentation/components/MobileOrderCartItemSummaryModel;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "summaryItem", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "summaryPlusItem", "summaryPerEntryLabel", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getSummaryItem", "()Ljava/lang/String;", "getSummaryPlusItem", "getSummaryPerEntryLabel", "component1", "component2", "component3", "copy", "equals", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "other", "hashCode", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "toString", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class MobileOrderCartItemSummaryModel {
    public static final int $stable = 0;

    @NotNull
    private final String summaryItem;

    @Nullable
    private final String summaryPerEntryLabel;

    @Nullable
    private final String summaryPlusItem;

    public MobileOrderCartItemSummaryModel(@NotNull String str, @Nullable String str2, @Nullable String str3) {
        Intrinsics.checkNotNullParameter(str, "summaryItem");
        this.summaryItem = str;
        this.summaryPlusItem = str2;
        this.summaryPerEntryLabel = str3;
    }

    public static /* synthetic */ MobileOrderCartItemSummaryModel copy$default(MobileOrderCartItemSummaryModel mobileOrderCartItemSummaryModel, String str, String str2, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = mobileOrderCartItemSummaryModel.summaryItem;
        }
        if ((i & 2) != 0) {
            str2 = mobileOrderCartItemSummaryModel.summaryPlusItem;
        }
        if ((i & 4) != 0) {
            str3 = mobileOrderCartItemSummaryModel.summaryPerEntryLabel;
        }
        return mobileOrderCartItemSummaryModel.copy(str, str2, str3);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getSummaryItem() {
        return this.summaryItem;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getSummaryPlusItem() {
        return this.summaryPlusItem;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getSummaryPerEntryLabel() {
        return this.summaryPerEntryLabel;
    }

    @NotNull
    public final MobileOrderCartItemSummaryModel copy(@NotNull String summaryItem, @Nullable String summaryPlusItem, @Nullable String summaryPerEntryLabel) {
        Intrinsics.checkNotNullParameter(summaryItem, "summaryItem");
        return new MobileOrderCartItemSummaryModel(summaryItem, summaryPlusItem, summaryPerEntryLabel);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MobileOrderCartItemSummaryModel)) {
            return false;
        }
        MobileOrderCartItemSummaryModel mobileOrderCartItemSummaryModel = (MobileOrderCartItemSummaryModel) other;
        return Intrinsics.areEqual(this.summaryItem, mobileOrderCartItemSummaryModel.summaryItem) && Intrinsics.areEqual(this.summaryPlusItem, mobileOrderCartItemSummaryModel.summaryPlusItem) && Intrinsics.areEqual(this.summaryPerEntryLabel, mobileOrderCartItemSummaryModel.summaryPerEntryLabel);
    }

    @NotNull
    public final String getSummaryItem() {
        return this.summaryItem;
    }

    @Nullable
    public final String getSummaryPerEntryLabel() {
        return this.summaryPerEntryLabel;
    }

    @Nullable
    public final String getSummaryPlusItem() {
        return this.summaryPlusItem;
    }

    public int hashCode() {
        int iHashCode = this.summaryItem.hashCode() * 31;
        String str = this.summaryPlusItem;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.summaryPerEntryLabel;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "MobileOrderCartItemSummaryModel(summaryItem=" + this.summaryItem + ", summaryPlusItem=" + this.summaryPlusItem + ", summaryPerEntryLabel=" + this.summaryPerEntryLabel + ")";
    }

    public /* synthetic */ MobileOrderCartItemSummaryModel(String str, String str2, String str3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : str3);
    }
}
