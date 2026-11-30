package com.disney.wdpro.recommender.ui.itinerary.model;

import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0018\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B3\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\fJ\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0005HÆ\u0003JD\u0010\u0019\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u0010\u001aJ\u0013\u0010\u001b\u001a\u00020\u00032\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001J\t\u0010\u001f\u001a\u00020\u0005HÖ\u0001R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\r\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000f¨\u0006 "}, d2 = {"Lcom/disney/wdpro/recommender/ui/itinerary/model/RecommenderItinerarySummaryPark;", "", "hasOnboarded", "", "itineraryDate", "", "itineraryErrored", "hideParkSummaryImage", "editSelectionsParkId", "<init>", "(Ljava/lang/Boolean;Ljava/lang/String;ZZLjava/lang/String;)V", "getHasOnboarded", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getItineraryDate", "()Ljava/lang/String;", "getItineraryErrored", "()Z", "getHideParkSummaryImage", "getEditSelectionsParkId", "component1", "component2", "component3", "component4", "component5", "copy", "(Ljava/lang/Boolean;Ljava/lang/String;ZZLjava/lang/String;)Lcom/disney/wdpro/recommender/ui/itinerary/model/RecommenderItinerarySummaryPark;", "equals", "other", "hashCode", "", "toString", "recommender-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public final /* data */ class RecommenderItinerarySummaryPark {
    public static final int $stable = 0;

    @Nullable
    private final String editSelectionsParkId;

    @Nullable
    private final Boolean hasOnboarded;
    private final boolean hideParkSummaryImage;

    @NotNull
    private final String itineraryDate;
    private final boolean itineraryErrored;

    public RecommenderItinerarySummaryPark(@Nullable Boolean bool, @NotNull String str, boolean z, boolean z2, @Nullable String str2) {
        Intrinsics.checkNotNullParameter(str, "itineraryDate");
        this.hasOnboarded = bool;
        this.itineraryDate = str;
        this.itineraryErrored = z;
        this.hideParkSummaryImage = z2;
        this.editSelectionsParkId = str2;
    }

    public static /* synthetic */ RecommenderItinerarySummaryPark copy$default(RecommenderItinerarySummaryPark recommenderItinerarySummaryPark, Boolean bool, String str, boolean z, boolean z2, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            bool = recommenderItinerarySummaryPark.hasOnboarded;
        }
        if ((i & 2) != 0) {
            str = recommenderItinerarySummaryPark.itineraryDate;
        }
        if ((i & 4) != 0) {
            z = recommenderItinerarySummaryPark.itineraryErrored;
        }
        if ((i & 8) != 0) {
            z2 = recommenderItinerarySummaryPark.hideParkSummaryImage;
        }
        if ((i & 16) != 0) {
            str2 = recommenderItinerarySummaryPark.editSelectionsParkId;
        }
        String str3 = str2;
        boolean z3 = z;
        return recommenderItinerarySummaryPark.copy(bool, str, z3, z2, str3);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Boolean getHasOnboarded() {
        return this.hasOnboarded;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getItineraryDate() {
        return this.itineraryDate;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getItineraryErrored() {
        return this.itineraryErrored;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getHideParkSummaryImage() {
        return this.hideParkSummaryImage;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getEditSelectionsParkId() {
        return this.editSelectionsParkId;
    }

    @NotNull
    public final RecommenderItinerarySummaryPark copy(@Nullable Boolean hasOnboarded, @NotNull String itineraryDate, boolean itineraryErrored, boolean hideParkSummaryImage, @Nullable String editSelectionsParkId) {
        Intrinsics.checkNotNullParameter(itineraryDate, "itineraryDate");
        return new RecommenderItinerarySummaryPark(hasOnboarded, itineraryDate, itineraryErrored, hideParkSummaryImage, editSelectionsParkId);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RecommenderItinerarySummaryPark)) {
            return false;
        }
        RecommenderItinerarySummaryPark recommenderItinerarySummaryPark = (RecommenderItinerarySummaryPark) other;
        return Intrinsics.areEqual(this.hasOnboarded, recommenderItinerarySummaryPark.hasOnboarded) && Intrinsics.areEqual(this.itineraryDate, recommenderItinerarySummaryPark.itineraryDate) && this.itineraryErrored == recommenderItinerarySummaryPark.itineraryErrored && this.hideParkSummaryImage == recommenderItinerarySummaryPark.hideParkSummaryImage && Intrinsics.areEqual(this.editSelectionsParkId, recommenderItinerarySummaryPark.editSelectionsParkId);
    }

    @Nullable
    public final String getEditSelectionsParkId() {
        return this.editSelectionsParkId;
    }

    @Nullable
    public final Boolean getHasOnboarded() {
        return this.hasOnboarded;
    }

    public final boolean getHideParkSummaryImage() {
        return this.hideParkSummaryImage;
    }

    @NotNull
    public final String getItineraryDate() {
        return this.itineraryDate;
    }

    public final boolean getItineraryErrored() {
        return this.itineraryErrored;
    }

    public int hashCode() {
        Boolean bool = this.hasOnboarded;
        int iHashCode = (((((((bool == null ? 0 : bool.hashCode()) * 31) + this.itineraryDate.hashCode()) * 31) + Boolean.hashCode(this.itineraryErrored)) * 31) + Boolean.hashCode(this.hideParkSummaryImage)) * 31;
        String str = this.editSelectionsParkId;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "RecommenderItinerarySummaryPark(hasOnboarded=" + this.hasOnboarded + ", itineraryDate=" + this.itineraryDate + ", itineraryErrored=" + this.itineraryErrored + ", hideParkSummaryImage=" + this.hideParkSummaryImage + ", editSelectionsParkId=" + this.editSelectionsParkId + ")";
    }
}
