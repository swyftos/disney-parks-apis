package com.disney.wdpro.recommender.core.model;

import com.disney.wdpro.recommender.core.RecommenderConstants;
import com.disney.wdpro.recommender.core.fragments.peekviews.PeekViewSubMenuFragment;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001BI\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\f\u0010\rJ\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\t\u0010\u001b\u001a\u00020\tHÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0007HÆ\u0003JM\u0010\u001e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\u0013\u0010\u001f\u001a\u00020 2\b\u0010!\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\"\u001a\u00020\u0003HÖ\u0001J\t\u0010#\u001a\u00020\u0007HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0013R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0013¨\u0006$"}, d2 = {"Lcom/disney/wdpro/recommender/core/model/RecommenderPeekViewSubMenuInputArguments;", "", "layoutId", "", "item", "Lcom/disney/wdpro/recommender/core/model/UIRecommenderItem;", RecommenderConstants.SWAP_EXPERIENCE_DETAIL_ITINERARY_ID_KEY, "", "state", "Lcom/disney/wdpro/recommender/core/fragments/peekviews/PeekViewSubMenuFragment$StateEnum;", "parkId", "subMenuTitle", "<init>", "(ILcom/disney/wdpro/recommender/core/model/UIRecommenderItem;Ljava/lang/String;Lcom/disney/wdpro/recommender/core/fragments/peekviews/PeekViewSubMenuFragment$StateEnum;Ljava/lang/String;Ljava/lang/String;)V", "getLayoutId", "()I", "getItem", "()Lcom/disney/wdpro/recommender/core/model/UIRecommenderItem;", "getItineraryId", "()Ljava/lang/String;", "getState", "()Lcom/disney/wdpro/recommender/core/fragments/peekviews/PeekViewSubMenuFragment$StateEnum;", "getParkId", "getSubMenuTitle", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "toString", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class RecommenderPeekViewSubMenuInputArguments {
    public static final int $stable = 8;

    @Nullable
    private final UIRecommenderItem item;

    @Nullable
    private final String itineraryId;
    private final int layoutId;

    @Nullable
    private final String parkId;

    @NotNull
    private final PeekViewSubMenuFragment.StateEnum state;

    @Nullable
    private final String subMenuTitle;

    public RecommenderPeekViewSubMenuInputArguments(int i, @Nullable UIRecommenderItem uIRecommenderItem, @Nullable String str, @NotNull PeekViewSubMenuFragment.StateEnum stateEnum, @Nullable String str2, @Nullable String str3) {
        Intrinsics.checkNotNullParameter(stateEnum, "state");
        this.layoutId = i;
        this.item = uIRecommenderItem;
        this.itineraryId = str;
        this.state = stateEnum;
        this.parkId = str2;
        this.subMenuTitle = str3;
    }

    public static /* synthetic */ RecommenderPeekViewSubMenuInputArguments copy$default(RecommenderPeekViewSubMenuInputArguments recommenderPeekViewSubMenuInputArguments, int i, UIRecommenderItem uIRecommenderItem, String str, PeekViewSubMenuFragment.StateEnum stateEnum, String str2, String str3, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = recommenderPeekViewSubMenuInputArguments.layoutId;
        }
        if ((i2 & 2) != 0) {
            uIRecommenderItem = recommenderPeekViewSubMenuInputArguments.item;
        }
        if ((i2 & 4) != 0) {
            str = recommenderPeekViewSubMenuInputArguments.itineraryId;
        }
        if ((i2 & 8) != 0) {
            stateEnum = recommenderPeekViewSubMenuInputArguments.state;
        }
        if ((i2 & 16) != 0) {
            str2 = recommenderPeekViewSubMenuInputArguments.parkId;
        }
        if ((i2 & 32) != 0) {
            str3 = recommenderPeekViewSubMenuInputArguments.subMenuTitle;
        }
        String str4 = str2;
        String str5 = str3;
        return recommenderPeekViewSubMenuInputArguments.copy(i, uIRecommenderItem, str, stateEnum, str4, str5);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getLayoutId() {
        return this.layoutId;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final UIRecommenderItem getItem() {
        return this.item;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getItineraryId() {
        return this.itineraryId;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final PeekViewSubMenuFragment.StateEnum getState() {
        return this.state;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getParkId() {
        return this.parkId;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getSubMenuTitle() {
        return this.subMenuTitle;
    }

    @NotNull
    public final RecommenderPeekViewSubMenuInputArguments copy(int layoutId, @Nullable UIRecommenderItem item, @Nullable String itineraryId, @NotNull PeekViewSubMenuFragment.StateEnum state, @Nullable String parkId, @Nullable String subMenuTitle) {
        Intrinsics.checkNotNullParameter(state, "state");
        return new RecommenderPeekViewSubMenuInputArguments(layoutId, item, itineraryId, state, parkId, subMenuTitle);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RecommenderPeekViewSubMenuInputArguments)) {
            return false;
        }
        RecommenderPeekViewSubMenuInputArguments recommenderPeekViewSubMenuInputArguments = (RecommenderPeekViewSubMenuInputArguments) other;
        return this.layoutId == recommenderPeekViewSubMenuInputArguments.layoutId && Intrinsics.areEqual(this.item, recommenderPeekViewSubMenuInputArguments.item) && Intrinsics.areEqual(this.itineraryId, recommenderPeekViewSubMenuInputArguments.itineraryId) && this.state == recommenderPeekViewSubMenuInputArguments.state && Intrinsics.areEqual(this.parkId, recommenderPeekViewSubMenuInputArguments.parkId) && Intrinsics.areEqual(this.subMenuTitle, recommenderPeekViewSubMenuInputArguments.subMenuTitle);
    }

    @Nullable
    public final UIRecommenderItem getItem() {
        return this.item;
    }

    @Nullable
    public final String getItineraryId() {
        return this.itineraryId;
    }

    public final int getLayoutId() {
        return this.layoutId;
    }

    @Nullable
    public final String getParkId() {
        return this.parkId;
    }

    @NotNull
    public final PeekViewSubMenuFragment.StateEnum getState() {
        return this.state;
    }

    @Nullable
    public final String getSubMenuTitle() {
        return this.subMenuTitle;
    }

    public int hashCode() {
        int iHashCode = Integer.hashCode(this.layoutId) * 31;
        UIRecommenderItem uIRecommenderItem = this.item;
        int iHashCode2 = (iHashCode + (uIRecommenderItem == null ? 0 : uIRecommenderItem.hashCode())) * 31;
        String str = this.itineraryId;
        int iHashCode3 = (((iHashCode2 + (str == null ? 0 : str.hashCode())) * 31) + this.state.hashCode()) * 31;
        String str2 = this.parkId;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.subMenuTitle;
        return iHashCode4 + (str3 != null ? str3.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "RecommenderPeekViewSubMenuInputArguments(layoutId=" + this.layoutId + ", item=" + this.item + ", itineraryId=" + this.itineraryId + ", state=" + this.state + ", parkId=" + this.parkId + ", subMenuTitle=" + this.subMenuTitle + ")";
    }

    public /* synthetic */ RecommenderPeekViewSubMenuInputArguments(int i, UIRecommenderItem uIRecommenderItem, String str, PeekViewSubMenuFragment.StateEnum stateEnum, String str2, String str3, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, (i2 & 2) != 0 ? null : uIRecommenderItem, (i2 & 4) != 0 ? null : str, (i2 & 8) != 0 ? PeekViewSubMenuFragment.StateEnum.Normal : stateEnum, (i2 & 16) != 0 ? null : str2, (i2 & 32) != 0 ? null : str3);
    }
}
