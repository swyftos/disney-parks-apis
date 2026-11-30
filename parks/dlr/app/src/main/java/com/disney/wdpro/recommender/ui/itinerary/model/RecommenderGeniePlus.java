package com.disney.wdpro.recommender.ui.itinerary.model;

import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0015\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u000eJ\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u0011J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003J<\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010\u0019J\u0013\u0010\u001a\u001a\u00020\u00072\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001J\t\u0010\u001e\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\u000f\u001a\u0004\b\r\u0010\u000eR\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\f¨\u0006\u001f"}, d2 = {"Lcom/disney/wdpro/recommender/ui/itinerary/model/RecommenderGeniePlus;", "", "geniePlusBannerState", "", "geniePlusPrice", "", "hasGeniePlus", "", "geniePlusSalesStartTime", "<init>", "(Ljava/lang/String;Ljava/lang/Float;Ljava/lang/Boolean;Ljava/lang/String;)V", "getGeniePlusBannerState", "()Ljava/lang/String;", "getGeniePlusPrice", "()Ljava/lang/Float;", "Ljava/lang/Float;", "getHasGeniePlus", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getGeniePlusSalesStartTime", "component1", "component2", "component3", "component4", "copy", "(Ljava/lang/String;Ljava/lang/Float;Ljava/lang/Boolean;Ljava/lang/String;)Lcom/disney/wdpro/recommender/ui/itinerary/model/RecommenderGeniePlus;", "equals", "other", "hashCode", "", "toString", "recommender-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public final /* data */ class RecommenderGeniePlus {
    public static final int $stable = 0;

    @NotNull
    private final String geniePlusBannerState;

    @Nullable
    private final Float geniePlusPrice;

    @Nullable
    private final String geniePlusSalesStartTime;

    @Nullable
    private final Boolean hasGeniePlus;

    public RecommenderGeniePlus(@NotNull String str, @Nullable Float f, @Nullable Boolean bool, @Nullable String str2) {
        Intrinsics.checkNotNullParameter(str, "geniePlusBannerState");
        this.geniePlusBannerState = str;
        this.geniePlusPrice = f;
        this.hasGeniePlus = bool;
        this.geniePlusSalesStartTime = str2;
    }

    public static /* synthetic */ RecommenderGeniePlus copy$default(RecommenderGeniePlus recommenderGeniePlus, String str, Float f, Boolean bool, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = recommenderGeniePlus.geniePlusBannerState;
        }
        if ((i & 2) != 0) {
            f = recommenderGeniePlus.geniePlusPrice;
        }
        if ((i & 4) != 0) {
            bool = recommenderGeniePlus.hasGeniePlus;
        }
        if ((i & 8) != 0) {
            str2 = recommenderGeniePlus.geniePlusSalesStartTime;
        }
        return recommenderGeniePlus.copy(str, f, bool, str2);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getGeniePlusBannerState() {
        return this.geniePlusBannerState;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Float getGeniePlusPrice() {
        return this.geniePlusPrice;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Boolean getHasGeniePlus() {
        return this.hasGeniePlus;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getGeniePlusSalesStartTime() {
        return this.geniePlusSalesStartTime;
    }

    @NotNull
    public final RecommenderGeniePlus copy(@NotNull String geniePlusBannerState, @Nullable Float geniePlusPrice, @Nullable Boolean hasGeniePlus, @Nullable String geniePlusSalesStartTime) {
        Intrinsics.checkNotNullParameter(geniePlusBannerState, "geniePlusBannerState");
        return new RecommenderGeniePlus(geniePlusBannerState, geniePlusPrice, hasGeniePlus, geniePlusSalesStartTime);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RecommenderGeniePlus)) {
            return false;
        }
        RecommenderGeniePlus recommenderGeniePlus = (RecommenderGeniePlus) other;
        return Intrinsics.areEqual(this.geniePlusBannerState, recommenderGeniePlus.geniePlusBannerState) && Intrinsics.areEqual(this.geniePlusPrice, recommenderGeniePlus.geniePlusPrice) && Intrinsics.areEqual(this.hasGeniePlus, recommenderGeniePlus.hasGeniePlus) && Intrinsics.areEqual(this.geniePlusSalesStartTime, recommenderGeniePlus.geniePlusSalesStartTime);
    }

    @NotNull
    public final String getGeniePlusBannerState() {
        return this.geniePlusBannerState;
    }

    @Nullable
    public final Float getGeniePlusPrice() {
        return this.geniePlusPrice;
    }

    @Nullable
    public final String getGeniePlusSalesStartTime() {
        return this.geniePlusSalesStartTime;
    }

    @Nullable
    public final Boolean getHasGeniePlus() {
        return this.hasGeniePlus;
    }

    public int hashCode() {
        int iHashCode = this.geniePlusBannerState.hashCode() * 31;
        Float f = this.geniePlusPrice;
        int iHashCode2 = (iHashCode + (f == null ? 0 : f.hashCode())) * 31;
        Boolean bool = this.hasGeniePlus;
        int iHashCode3 = (iHashCode2 + (bool == null ? 0 : bool.hashCode())) * 31;
        String str = this.geniePlusSalesStartTime;
        return iHashCode3 + (str != null ? str.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "RecommenderGeniePlus(geniePlusBannerState=" + this.geniePlusBannerState + ", geniePlusPrice=" + this.geniePlusPrice + ", hasGeniePlus=" + this.hasGeniePlus + ", geniePlusSalesStartTime=" + this.geniePlusSalesStartTime + ")";
    }
}
