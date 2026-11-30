package com.disney.wdpro.facilityui.viewmodels;

import com.disney.wdpro.facility.model.FacilityFacet;
import com.disney.wdpro.facilityui.analytics.FinderAnalyticsConstants;
import com.disney.wdpro.facilityui.model.FinderItem;
import com.sensorsdata.sf.ui.view.UIProperty;
import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0006HÆ\u0003J\u000f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\t0\bHÆ\u0003J9\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bHÆ\u0001J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bHÖ\u0003J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001J\t\u0010\u001e\u001a\u00020\u001fHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012¨\u0006 "}, d2 = {"Lcom/disney/wdpro/facilityui/viewmodels/CardInfoModel;", "Ljava/io/Serializable;", "finderItem", "Lcom/disney/wdpro/facilityui/model/FinderItem;", "ancestorFinderItem", "cardViewState", "Lcom/disney/wdpro/facilityui/viewmodels/CardViewState;", "facilityFacet", "", "Lcom/disney/wdpro/facility/model/FacilityFacet;", "<init>", "(Lcom/disney/wdpro/facilityui/model/FinderItem;Lcom/disney/wdpro/facilityui/model/FinderItem;Lcom/disney/wdpro/facilityui/viewmodels/CardViewState;Ljava/util/List;)V", "getFinderItem", "()Lcom/disney/wdpro/facilityui/model/FinderItem;", "getAncestorFinderItem", "getCardViewState", "()Lcom/disney/wdpro/facilityui/viewmodels/CardViewState;", "getFacilityFacet", "()Ljava/util/List;", "component1", "component2", "component3", "component4", UIProperty.action_type_copy, "equals", "", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "", "hashCode", "", "toString", "", "facility-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class CardInfoModel implements Serializable {
    private final FinderItem ancestorFinderItem;
    private final CardViewState cardViewState;
    private final List<FacilityFacet> facilityFacet;
    private final FinderItem finderItem;

    public CardInfoModel(FinderItem finderItem, FinderItem finderItem2, CardViewState cardViewState, List<FacilityFacet> facilityFacet) {
        Intrinsics.checkNotNullParameter(finderItem, "finderItem");
        Intrinsics.checkNotNullParameter(cardViewState, "cardViewState");
        Intrinsics.checkNotNullParameter(facilityFacet, "facilityFacet");
        this.finderItem = finderItem;
        this.ancestorFinderItem = finderItem2;
        this.cardViewState = cardViewState;
        this.facilityFacet = facilityFacet;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ CardInfoModel copy$default(CardInfoModel cardInfoModel, FinderItem finderItem, FinderItem finderItem2, CardViewState cardViewState, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            finderItem = cardInfoModel.finderItem;
        }
        if ((i & 2) != 0) {
            finderItem2 = cardInfoModel.ancestorFinderItem;
        }
        if ((i & 4) != 0) {
            cardViewState = cardInfoModel.cardViewState;
        }
        if ((i & 8) != 0) {
            list = cardInfoModel.facilityFacet;
        }
        return cardInfoModel.copy(finderItem, finderItem2, cardViewState, list);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final FinderItem getFinderItem() {
        return this.finderItem;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final FinderItem getAncestorFinderItem() {
        return this.ancestorFinderItem;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final CardViewState getCardViewState() {
        return this.cardViewState;
    }

    public final List<FacilityFacet> component4() {
        return this.facilityFacet;
    }

    public final CardInfoModel copy(FinderItem finderItem, FinderItem ancestorFinderItem, CardViewState cardViewState, List<FacilityFacet> facilityFacet) {
        Intrinsics.checkNotNullParameter(finderItem, "finderItem");
        Intrinsics.checkNotNullParameter(cardViewState, "cardViewState");
        Intrinsics.checkNotNullParameter(facilityFacet, "facilityFacet");
        return new CardInfoModel(finderItem, ancestorFinderItem, cardViewState, facilityFacet);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CardInfoModel)) {
            return false;
        }
        CardInfoModel cardInfoModel = (CardInfoModel) other;
        return Intrinsics.areEqual(this.finderItem, cardInfoModel.finderItem) && Intrinsics.areEqual(this.ancestorFinderItem, cardInfoModel.ancestorFinderItem) && this.cardViewState == cardInfoModel.cardViewState && Intrinsics.areEqual(this.facilityFacet, cardInfoModel.facilityFacet);
    }

    public final FinderItem getAncestorFinderItem() {
        return this.ancestorFinderItem;
    }

    public final CardViewState getCardViewState() {
        return this.cardViewState;
    }

    public final List<FacilityFacet> getFacilityFacet() {
        return this.facilityFacet;
    }

    public final FinderItem getFinderItem() {
        return this.finderItem;
    }

    public int hashCode() {
        int iHashCode = this.finderItem.hashCode() * 31;
        FinderItem finderItem = this.ancestorFinderItem;
        return ((((iHashCode + (finderItem == null ? 0 : finderItem.hashCode())) * 31) + this.cardViewState.hashCode()) * 31) + this.facilityFacet.hashCode();
    }

    public String toString() {
        return "CardInfoModel(finderItem=" + this.finderItem + ", ancestorFinderItem=" + this.ancestorFinderItem + ", cardViewState=" + this.cardViewState + ", facilityFacet=" + this.facilityFacet + ")";
    }
}
