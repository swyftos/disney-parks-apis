package com.disney.wdpro.dine.mvvm.restaurant;

import com.disney.wdpro.dine.mvvm.booking.adapter.SearchResultTimeModel;
import com.disney.wdpro.service.model.dining.explorer.ExplorerDiningProduct;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ro.x;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0015\u0018\u00002\u00020\u0001Bk\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u001c\b\u0002\u0010\r\u001a\u0016\u0012\u0004\u0012\u00020\u000b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u0007\u0018\u00010\n\u0012\u0010\b\u0002\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u0007\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0016\u001a\u0004\b\u0019\u0010\u0018R\u001d\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00078\u0006¢\u0006\f\n\u0004\b\t\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR+\u0010\r\u001a\u0016\u0012\u0004\u0012\u00020\u000b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u0007\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b\r\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u001f\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u001a\u001a\u0004\b \u0010\u001cR\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0006¢\u0006\f\n\u0004\b\u0010\u0010!\u001a\u0004\b\"\u0010#¨\u0006$"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/restaurant/RestaurantDetailModelWrapper;", "", "Lcom/disney/wdpro/dine/mvvm/restaurant/FacilityModel;", "facilityModel", "Lro/x;", "finderItemForMap", "childFinderItem", "", "Lcom/disney/wdpro/dine/mvvm/restaurant/MealPeriodModel;", "mealPeriods", "", "Lcom/disney/wdpro/service/model/dining/explorer/ExplorerDiningProduct;", "Lcom/disney/wdpro/dine/mvvm/booking/adapter/SearchResultTimeModel;", "searchResultMap", "searchResultList", "", "showViewAvailableOptionsCTA", "<init>", "(Lcom/disney/wdpro/dine/mvvm/restaurant/FacilityModel;Lro/x;Lro/x;Ljava/util/List;Ljava/util/Map;Ljava/util/List;Ljava/lang/Boolean;)V", "Lcom/disney/wdpro/dine/mvvm/restaurant/FacilityModel;", "getFacilityModel", "()Lcom/disney/wdpro/dine/mvvm/restaurant/FacilityModel;", "Lro/x;", "getFinderItemForMap", "()Lro/x;", "getChildFinderItem", "Ljava/util/List;", "getMealPeriods", "()Ljava/util/List;", "Ljava/util/Map;", "getSearchResultMap", "()Ljava/util/Map;", "getSearchResultList", "Ljava/lang/Boolean;", "getShowViewAvailableOptionsCTA", "()Ljava/lang/Boolean;", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class RestaurantDetailModelWrapper {

    @Nullable
    private final x childFinderItem;

    @NotNull
    private final FacilityModel facilityModel;

    @NotNull
    private final x finderItemForMap;

    @NotNull
    private final List<MealPeriodModel> mealPeriods;

    @Nullable
    private final List<SearchResultTimeModel> searchResultList;

    @Nullable
    private final Map<ExplorerDiningProduct, List<SearchResultTimeModel>> searchResultMap;

    @Nullable
    private final Boolean showViewAvailableOptionsCTA;

    /* JADX WARN: Multi-variable type inference failed */
    public RestaurantDetailModelWrapper(@NotNull FacilityModel facilityModel, @NotNull x xVar, @Nullable x xVar2, @NotNull List<MealPeriodModel> list, @Nullable Map<ExplorerDiningProduct, ? extends List<SearchResultTimeModel>> map, @Nullable List<SearchResultTimeModel> list2, @Nullable Boolean bool) {
        Intrinsics.checkNotNullParameter(facilityModel, "facilityModel");
        Intrinsics.checkNotNullParameter(xVar, "finderItemForMap");
        Intrinsics.checkNotNullParameter(list, "mealPeriods");
        this.facilityModel = facilityModel;
        this.finderItemForMap = xVar;
        this.childFinderItem = xVar2;
        this.mealPeriods = list;
        this.searchResultMap = map;
        this.searchResultList = list2;
        this.showViewAvailableOptionsCTA = bool;
    }

    @Nullable
    public final x getChildFinderItem() {
        return this.childFinderItem;
    }

    @NotNull
    public final FacilityModel getFacilityModel() {
        return this.facilityModel;
    }

    @NotNull
    public final x getFinderItemForMap() {
        return this.finderItemForMap;
    }

    @NotNull
    public final List<MealPeriodModel> getMealPeriods() {
        return this.mealPeriods;
    }

    @Nullable
    public final List<SearchResultTimeModel> getSearchResultList() {
        return this.searchResultList;
    }

    @Nullable
    public final Map<ExplorerDiningProduct, List<SearchResultTimeModel>> getSearchResultMap() {
        return this.searchResultMap;
    }

    @Nullable
    public final Boolean getShowViewAvailableOptionsCTA() {
        return this.showViewAvailableOptionsCTA;
    }

    public /* synthetic */ RestaurantDetailModelWrapper(FacilityModel facilityModel, x xVar, x xVar2, List list, Map map, List list2, Boolean bool, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(facilityModel, xVar, (i & 4) != 0 ? null : xVar2, list, (i & 16) != 0 ? null : map, (i & 32) != 0 ? null : list2, bool);
    }
}
