package com.disney.wdpro.dine.mvvm.booking.adapter;

import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.commons.config.LiveConfigurations;
import com.disney.wdpro.facility.model.WaitTimeStatus;
import com.disney.wdpro.service.model.dining.explorer.ExplorerDiningProduct;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.internal.ReaderJsonLexerKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p000kotlin.uuid.Uuid;
import ro.x;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u001f\n\u0002\u0010\u0000\n\u0002\b\u001d\b\u0086\b\u0018\u00002\u00020\u0001B×\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u001c\b\u0002\u0010\b\u001a\u0016\u0012\u0004\u0012\u00020\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u0006\u0018\u00010\u0004\u0012\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006\u0012\u001c\b\u0002\u0010\u000b\u001a\u0016\u0012\u0004\u0012\u00020\n\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u0006\u0018\u00010\u0004\u0012\b\b\u0002\u0010\r\u001a\u00020\f\u0012\b\b\u0002\u0010\u000e\u001a\u00020\f\u0012\b\b\u0002\u0010\u000f\u001a\u00020\f\u0012\b\b\u0002\u0010\u0010\u001a\u00020\f\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0011\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0013\u0012\b\b\u0002\u0010\u0015\u001a\u00020\f\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001d\u001a\u00020\u001cH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010!\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b!\u0010 J\u0010\u0010\"\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\"\u0010 J$\u0010#\u001a\u0016\u0012\u0004\u0012\u00020\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u0006\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b#\u0010$J\u0018\u0010%\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b%\u0010&J$\u0010'\u001a\u0016\u0012\u0004\u0012\u00020\n\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u0006\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b'\u0010$J\u0010\u0010(\u001a\u00020\fHÆ\u0003¢\u0006\u0004\b(\u0010)J\u0010\u0010*\u001a\u00020\fHÆ\u0003¢\u0006\u0004\b*\u0010)J\u0010\u0010+\u001a\u00020\fHÆ\u0003¢\u0006\u0004\b+\u0010)J\u0010\u0010,\u001a\u00020\fHÆ\u0003¢\u0006\u0004\b,\u0010)J\u0012\u0010-\u001a\u0004\u0018\u00010\u0011HÆ\u0003¢\u0006\u0004\b-\u0010.J\u0012\u0010/\u001a\u0004\u0018\u00010\u0013HÆ\u0003¢\u0006\u0004\b/\u00100J\u0010\u00101\u001a\u00020\fHÆ\u0003¢\u0006\u0004\b1\u0010)J\u0012\u00102\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b2\u0010 J\u0012\u00103\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0004\b3\u00104J\u0012\u00105\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0004\b5\u00104J\u0012\u00106\u001a\u0004\u0018\u00010\fHÆ\u0003¢\u0006\u0004\b6\u00107Jâ\u0001\u00108\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u001c\b\u0002\u0010\b\u001a\u0016\u0012\u0004\u0012\u00020\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u0006\u0018\u00010\u00042\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00062\u001c\b\u0002\u0010\u000b\u001a\u0016\u0012\u0004\u0012\u00020\n\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u0006\u0018\u00010\u00042\b\b\u0002\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000e\u001a\u00020\f2\b\b\u0002\u0010\u000f\u001a\u00020\f2\b\b\u0002\u0010\u0010\u001a\u00020\f2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00112\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00132\b\b\u0002\u0010\u0015\u001a\u00020\f2\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\fHÆ\u0001¢\u0006\u0004\b8\u00109J\u0010\u0010:\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b:\u00104J\u0010\u0010;\u001a\u00020\u001cHÖ\u0001¢\u0006\u0004\b;\u0010\u001eJ\u001a\u0010>\u001a\u00020\f2\b\u0010=\u001a\u0004\u0018\u00010<HÖ\u0003¢\u0006\u0004\b>\u0010?R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010@\u001a\u0004\bA\u0010 R+\u0010\b\u001a\u0016\u0012\u0004\u0012\u00020\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u0006\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\b\u0010B\u001a\u0004\bC\u0010$R\u001f\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\t\u0010D\u001a\u0004\bE\u0010&R+\u0010\u000b\u001a\u0016\u0012\u0004\u0012\u00020\n\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u0006\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u000b\u0010B\u001a\u0004\bF\u0010$R\"\u0010\r\u001a\u00020\f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\r\u0010G\u001a\u0004\bH\u0010)\"\u0004\bI\u0010JR\"\u0010\u000e\u001a\u00020\f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010G\u001a\u0004\bK\u0010)\"\u0004\bL\u0010JR\u0017\u0010\u000f\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b\u000f\u0010G\u001a\u0004\b\u000f\u0010)R\u0017\u0010\u0010\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b\u0010\u0010G\u001a\u0004\b\u0010\u0010)R\u0019\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0006¢\u0006\f\n\u0004\b\u0012\u0010M\u001a\u0004\bN\u0010.R\u0019\u0010\u0014\u001a\u0004\u0018\u00010\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010O\u001a\u0004\bP\u00100R\"\u0010\u0015\u001a\u00020\f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010G\u001a\u0004\bQ\u0010)\"\u0004\bR\u0010JR\u0019\u0010\u0016\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010@\u001a\u0004\bS\u0010 R\u0019\u0010\u0017\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b\u0017\u0010T\u001a\u0004\bU\u00104R\u0019\u0010\u0018\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b\u0018\u0010T\u001a\u0004\bV\u00104R\u0019\u0010\u0019\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b\u0019\u0010W\u001a\u0004\bX\u00107¨\u0006Y"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/booking/adapter/SearchResultCardRecyclerModel;", "Lcom/disney/wdpro/commons/adapter/g;", "Lro/x;", "finderItem", "", "Lcom/disney/wdpro/service/model/dining/explorer/ExplorerDiningProduct;", "", "Lcom/disney/wdpro/dine/mvvm/booking/adapter/SearchResultTimeModel;", "searchResultTimeMap", "searchResultTimeList", "", "categoryMap", "", "showProgress", "enabled", "isWalkUpList", "isCloseToLocation", "Lcom/disney/wdpro/facility/model/WaitTimeStatus;", "waitTimeStatus", "Lcom/disney/wdpro/commons/config/LiveConfigurations;", "liveConfigurations", "focusOnAccessibility", "childFinderItem", "adultPrice", "childPrice", "showViewAvailableOptionsCTA", "<init>", "(Lro/x;Ljava/util/Map;Ljava/util/List;Ljava/util/Map;ZZZZLcom/disney/wdpro/facility/model/WaitTimeStatus;Lcom/disney/wdpro/commons/config/LiveConfigurations;ZLro/x;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;)V", "", "getViewType", "()I", "getFacilityFinderItem", "()Lro/x;", "getDinePackageFinderItem", "component1", "component2", "()Ljava/util/Map;", "component3", "()Ljava/util/List;", "component4", "component5", "()Z", "component6", "component7", "component8", "component9", "()Lcom/disney/wdpro/facility/model/WaitTimeStatus;", "component10", "()Lcom/disney/wdpro/commons/config/LiveConfigurations;", "component11", "component12", "component13", "()Ljava/lang/String;", "component14", "component15", "()Ljava/lang/Boolean;", "copy", "(Lro/x;Ljava/util/Map;Ljava/util/List;Ljava/util/Map;ZZZZLcom/disney/wdpro/facility/model/WaitTimeStatus;Lcom/disney/wdpro/commons/config/LiveConfigurations;ZLro/x;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;)Lcom/disney/wdpro/dine/mvvm/booking/adapter/SearchResultCardRecyclerModel;", "toString", "hashCode", "", "other", "equals", "(Ljava/lang/Object;)Z", "Lro/x;", "getFinderItem", "Ljava/util/Map;", "getSearchResultTimeMap", "Ljava/util/List;", "getSearchResultTimeList", "getCategoryMap", "Z", "getShowProgress", "setShowProgress", "(Z)V", "getEnabled", "setEnabled", "Lcom/disney/wdpro/facility/model/WaitTimeStatus;", "getWaitTimeStatus", "Lcom/disney/wdpro/commons/config/LiveConfigurations;", "getLiveConfigurations", "getFocusOnAccessibility", "setFocusOnAccessibility", "getChildFinderItem", "Ljava/lang/String;", "getAdultPrice", "getChildPrice", "Ljava/lang/Boolean;", "getShowViewAvailableOptionsCTA", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class SearchResultCardRecyclerModel implements g {

    @Nullable
    private final String adultPrice;

    @Nullable
    private final Map<String, List<SearchResultTimeModel>> categoryMap;

    @Nullable
    private final x childFinderItem;

    @Nullable
    private final String childPrice;
    private boolean enabled;

    @NotNull
    private final x finderItem;
    private boolean focusOnAccessibility;
    private final boolean isCloseToLocation;
    private final boolean isWalkUpList;

    @Nullable
    private final LiveConfigurations liveConfigurations;

    @Nullable
    private final List<SearchResultTimeModel> searchResultTimeList;

    @Nullable
    private final Map<ExplorerDiningProduct, List<SearchResultTimeModel>> searchResultTimeMap;
    private boolean showProgress;

    @Nullable
    private final Boolean showViewAvailableOptionsCTA;

    @Nullable
    private final WaitTimeStatus waitTimeStatus;

    /* JADX WARN: Multi-variable type inference failed */
    public SearchResultCardRecyclerModel(@NotNull x xVar, @Nullable Map<ExplorerDiningProduct, ? extends List<SearchResultTimeModel>> map, @Nullable List<SearchResultTimeModel> list, @Nullable Map<String, ? extends List<SearchResultTimeModel>> map2, boolean z, boolean z2, boolean z3, boolean z4, @Nullable WaitTimeStatus waitTimeStatus, @Nullable LiveConfigurations liveConfigurations, boolean z5, @Nullable x xVar2, @Nullable String str, @Nullable String str2, @Nullable Boolean bool) {
        Intrinsics.checkNotNullParameter(xVar, "finderItem");
        this.finderItem = xVar;
        this.searchResultTimeMap = map;
        this.searchResultTimeList = list;
        this.categoryMap = map2;
        this.showProgress = z;
        this.enabled = z2;
        this.isWalkUpList = z3;
        this.isCloseToLocation = z4;
        this.waitTimeStatus = waitTimeStatus;
        this.liveConfigurations = liveConfigurations;
        this.focusOnAccessibility = z5;
        this.childFinderItem = xVar2;
        this.adultPrice = str;
        this.childPrice = str2;
        this.showViewAvailableOptionsCTA = bool;
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final x getFinderItem() {
        return this.finderItem;
    }

    @Nullable
    /* JADX INFO: renamed from: component10, reason: from getter */
    public final LiveConfigurations getLiveConfigurations() {
        return this.liveConfigurations;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final boolean getFocusOnAccessibility() {
        return this.focusOnAccessibility;
    }

    @Nullable
    /* JADX INFO: renamed from: component12, reason: from getter */
    public final x getChildFinderItem() {
        return this.childFinderItem;
    }

    @Nullable
    /* JADX INFO: renamed from: component13, reason: from getter */
    public final String getAdultPrice() {
        return this.adultPrice;
    }

    @Nullable
    /* JADX INFO: renamed from: component14, reason: from getter */
    public final String getChildPrice() {
        return this.childPrice;
    }

    @Nullable
    /* JADX INFO: renamed from: component15, reason: from getter */
    public final Boolean getShowViewAvailableOptionsCTA() {
        return this.showViewAvailableOptionsCTA;
    }

    @Nullable
    public final Map<ExplorerDiningProduct, List<SearchResultTimeModel>> component2() {
        return this.searchResultTimeMap;
    }

    @Nullable
    public final List<SearchResultTimeModel> component3() {
        return this.searchResultTimeList;
    }

    @Nullable
    public final Map<String, List<SearchResultTimeModel>> component4() {
        return this.categoryMap;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final boolean getShowProgress() {
        return this.showProgress;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final boolean getEnabled() {
        return this.enabled;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final boolean getIsWalkUpList() {
        return this.isWalkUpList;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final boolean getIsCloseToLocation() {
        return this.isCloseToLocation;
    }

    @Nullable
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final WaitTimeStatus getWaitTimeStatus() {
        return this.waitTimeStatus;
    }

    @NotNull
    public final SearchResultCardRecyclerModel copy(@NotNull x finderItem, @Nullable Map<ExplorerDiningProduct, ? extends List<SearchResultTimeModel>> searchResultTimeMap, @Nullable List<SearchResultTimeModel> searchResultTimeList, @Nullable Map<String, ? extends List<SearchResultTimeModel>> categoryMap, boolean showProgress, boolean enabled, boolean isWalkUpList, boolean isCloseToLocation, @Nullable WaitTimeStatus waitTimeStatus, @Nullable LiveConfigurations liveConfigurations, boolean focusOnAccessibility, @Nullable x childFinderItem, @Nullable String adultPrice, @Nullable String childPrice, @Nullable Boolean showViewAvailableOptionsCTA) {
        Intrinsics.checkNotNullParameter(finderItem, "finderItem");
        return new SearchResultCardRecyclerModel(finderItem, searchResultTimeMap, searchResultTimeList, categoryMap, showProgress, enabled, isWalkUpList, isCloseToLocation, waitTimeStatus, liveConfigurations, focusOnAccessibility, childFinderItem, adultPrice, childPrice, showViewAvailableOptionsCTA);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SearchResultCardRecyclerModel)) {
            return false;
        }
        SearchResultCardRecyclerModel searchResultCardRecyclerModel = (SearchResultCardRecyclerModel) other;
        return Intrinsics.areEqual(this.finderItem, searchResultCardRecyclerModel.finderItem) && Intrinsics.areEqual(this.searchResultTimeMap, searchResultCardRecyclerModel.searchResultTimeMap) && Intrinsics.areEqual(this.searchResultTimeList, searchResultCardRecyclerModel.searchResultTimeList) && Intrinsics.areEqual(this.categoryMap, searchResultCardRecyclerModel.categoryMap) && this.showProgress == searchResultCardRecyclerModel.showProgress && this.enabled == searchResultCardRecyclerModel.enabled && this.isWalkUpList == searchResultCardRecyclerModel.isWalkUpList && this.isCloseToLocation == searchResultCardRecyclerModel.isCloseToLocation && Intrinsics.areEqual(this.waitTimeStatus, searchResultCardRecyclerModel.waitTimeStatus) && Intrinsics.areEqual(this.liveConfigurations, searchResultCardRecyclerModel.liveConfigurations) && this.focusOnAccessibility == searchResultCardRecyclerModel.focusOnAccessibility && Intrinsics.areEqual(this.childFinderItem, searchResultCardRecyclerModel.childFinderItem) && Intrinsics.areEqual(this.adultPrice, searchResultCardRecyclerModel.adultPrice) && Intrinsics.areEqual(this.childPrice, searchResultCardRecyclerModel.childPrice) && Intrinsics.areEqual(this.showViewAvailableOptionsCTA, searchResultCardRecyclerModel.showViewAvailableOptionsCTA);
    }

    @Nullable
    public final String getAdultPrice() {
        return this.adultPrice;
    }

    @Nullable
    public final Map<String, List<SearchResultTimeModel>> getCategoryMap() {
        return this.categoryMap;
    }

    @Nullable
    public final x getChildFinderItem() {
        return this.childFinderItem;
    }

    @Nullable
    public final String getChildPrice() {
        return this.childPrice;
    }

    @Nullable
    public final x getDinePackageFinderItem() {
        if (Intrinsics.areEqual(this.showViewAvailableOptionsCTA, Boolean.TRUE) || this.childFinderItem != null) {
            return this.finderItem;
        }
        return null;
    }

    public final boolean getEnabled() {
        return this.enabled;
    }

    @Nullable
    public final x getFacilityFinderItem() {
        if (Intrinsics.areEqual(this.showViewAvailableOptionsCTA, Boolean.TRUE)) {
            return null;
        }
        x xVar = this.childFinderItem;
        return xVar == null ? this.finderItem : xVar;
    }

    @NotNull
    public final x getFinderItem() {
        return this.finderItem;
    }

    public final boolean getFocusOnAccessibility() {
        return this.focusOnAccessibility;
    }

    @Nullable
    public final LiveConfigurations getLiveConfigurations() {
        return this.liveConfigurations;
    }

    @Nullable
    public final List<SearchResultTimeModel> getSearchResultTimeList() {
        return this.searchResultTimeList;
    }

    @Nullable
    public final Map<ExplorerDiningProduct, List<SearchResultTimeModel>> getSearchResultTimeMap() {
        return this.searchResultTimeMap;
    }

    public final boolean getShowProgress() {
        return this.showProgress;
    }

    @Nullable
    public final Boolean getShowViewAvailableOptionsCTA() {
        return this.showViewAvailableOptionsCTA;
    }

    @Override // com.disney.wdpro.commons.adapter.g
    public int getViewType() {
        return 201;
    }

    @Nullable
    public final WaitTimeStatus getWaitTimeStatus() {
        return this.waitTimeStatus;
    }

    public int hashCode() {
        int iHashCode = this.finderItem.hashCode() * 31;
        Map<ExplorerDiningProduct, List<SearchResultTimeModel>> map = this.searchResultTimeMap;
        int iHashCode2 = (iHashCode + (map == null ? 0 : map.hashCode())) * 31;
        List<SearchResultTimeModel> list = this.searchResultTimeList;
        int iHashCode3 = (iHashCode2 + (list == null ? 0 : list.hashCode())) * 31;
        Map<String, List<SearchResultTimeModel>> map2 = this.categoryMap;
        int iHashCode4 = (((((((((iHashCode3 + (map2 == null ? 0 : map2.hashCode())) * 31) + Boolean.hashCode(this.showProgress)) * 31) + Boolean.hashCode(this.enabled)) * 31) + Boolean.hashCode(this.isWalkUpList)) * 31) + Boolean.hashCode(this.isCloseToLocation)) * 31;
        WaitTimeStatus waitTimeStatus = this.waitTimeStatus;
        int iHashCode5 = (iHashCode4 + (waitTimeStatus == null ? 0 : waitTimeStatus.hashCode())) * 31;
        LiveConfigurations liveConfigurations = this.liveConfigurations;
        int iHashCode6 = (((iHashCode5 + (liveConfigurations == null ? 0 : liveConfigurations.hashCode())) * 31) + Boolean.hashCode(this.focusOnAccessibility)) * 31;
        x xVar = this.childFinderItem;
        int iHashCode7 = (iHashCode6 + (xVar == null ? 0 : xVar.hashCode())) * 31;
        String str = this.adultPrice;
        int iHashCode8 = (iHashCode7 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.childPrice;
        int iHashCode9 = (iHashCode8 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Boolean bool = this.showViewAvailableOptionsCTA;
        return iHashCode9 + (bool != null ? bool.hashCode() : 0);
    }

    public final boolean isCloseToLocation() {
        return this.isCloseToLocation;
    }

    public final boolean isWalkUpList() {
        return this.isWalkUpList;
    }

    public final void setEnabled(boolean z) {
        this.enabled = z;
    }

    public final void setFocusOnAccessibility(boolean z) {
        this.focusOnAccessibility = z;
    }

    public final void setShowProgress(boolean z) {
        this.showProgress = z;
    }

    @NotNull
    public String toString() {
        return "SearchResultCardRecyclerModel(finderItem=" + this.finderItem + ", searchResultTimeMap=" + this.searchResultTimeMap + ", searchResultTimeList=" + this.searchResultTimeList + ", categoryMap=" + this.categoryMap + ", showProgress=" + this.showProgress + ", enabled=" + this.enabled + ", isWalkUpList=" + this.isWalkUpList + ", isCloseToLocation=" + this.isCloseToLocation + ", waitTimeStatus=" + this.waitTimeStatus + ", liveConfigurations=" + this.liveConfigurations + ", focusOnAccessibility=" + this.focusOnAccessibility + ", childFinderItem=" + this.childFinderItem + ", adultPrice=" + this.adultPrice + ", childPrice=" + this.childPrice + ", showViewAvailableOptionsCTA=" + this.showViewAvailableOptionsCTA + ")";
    }

    public /* synthetic */ SearchResultCardRecyclerModel(x xVar, Map map, List list, Map map2, boolean z, boolean z2, boolean z3, boolean z4, WaitTimeStatus waitTimeStatus, LiveConfigurations liveConfigurations, boolean z5, x xVar2, String str, String str2, Boolean bool, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(xVar, (i & 2) != 0 ? null : map, (i & 4) != 0 ? null : list, (i & 8) != 0 ? null : map2, (i & 16) != 0 ? false : z, (i & 32) != 0 ? true : z2, (i & 64) != 0 ? false : z3, (i & Uuid.SIZE_BITS) != 0 ? false : z4, (i & 256) != 0 ? null : waitTimeStatus, (i & 512) != 0 ? null : liveConfigurations, (i & 1024) == 0 ? z5 : false, (i & 2048) != 0 ? null : xVar2, (i & 4096) != 0 ? null : str, (i & 8192) == 0 ? str2 : null, (i & ReaderJsonLexerKt.BATCH_SIZE) != 0 ? Boolean.FALSE : bool);
    }
}
