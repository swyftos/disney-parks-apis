package com.disney.wdpro.facilityui.datasources;

import androidx.lifecycle.m0;
import androidx.lifecycle.r0;
import co.CategoryItem;
import co.MapDataResult;
import co.MapPinModel;
import com.disney.wdpro.facilityui.model.finderfilter.FilterState;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J-\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004H&¢\u0006\u0004\b\b\u0010\tJ\u001b\u0010\u000b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\n0\u0006H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u001d\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\u00062\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ9\u0010\u0015\u001a\u00020\u00142\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\n2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00100\n2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00100\nH\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u001d\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00190\u00062\u0006\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ)\u0010\u001d\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001c0\n0\u00062\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\nH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010 \u001a\u00020\u001fH\u0016¢\u0006\u0004\b \u0010!J\u000f\u0010\"\u001a\u00020\u001fH\u0016¢\u0006\u0004\b\"\u0010!J\u000f\u0010$\u001a\u00020#H\u0016¢\u0006\u0004\b$\u0010%J\u000f\u0010&\u001a\u00020\u001fH\u0016¢\u0006\u0004\b&\u0010!¨\u0006'À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/facilityui/datasources/z;", "", "Lco/b;", "categoryItem", "Lro/q;", com.disney.wdpro.facilityui.maps.d.FACILITY_FILTER, "Landroidx/lifecycle/m0;", "Lco/i;", "fetchData", "(Lco/b;Lro/q;)Landroidx/lifecycle/m0;", "", "fetchCategories", "()Landroidx/lifecycle/m0;", "Lcom/disney/wdpro/facilityui/model/finderfilter/f;", "fetchPersistentFilters", "(Lco/b;)Landroidx/lifecycle/m0;", "", "locationIds", "filterNameList", "filterIdList", "", "saveFilters", "(Ljava/util/List;Ljava/util/List;Ljava/util/List;)V", "Lco/o;", "mapPinModel", "Lcom/disney/wdpro/facilityui/datasources/d0;", "updateTravelTimeInfo", "(Lco/o;)Landroidx/lifecycle/m0;", "Lcom/disney/wdpro/commons/utils/q;", "fetchSelectedFilterLocationsBounds", "(Ljava/util/List;)Landroidx/lifecycle/m0;", "", "cleanMapPinCacheBeforeUpdate", "()Z", "shouldTrackAnalyticsState", "Lmo/a;", "mapBubbleCTAStyle", "()Lmo/a;", "shouldDisplayShowListButton", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface z {
    default boolean cleanMapPinCacheBeforeUpdate() {
        return false;
    }

    @NotNull
    default m0<List<CategoryItem>> fetchCategories() {
        return new r0();
    }

    @NotNull
    m0<MapDataResult> fetchData(@Nullable CategoryItem categoryItem, @Nullable ro.q facilityFilter);

    @NotNull
    default m0<FilterState> fetchPersistentFilters(@NotNull CategoryItem categoryItem) {
        Intrinsics.checkNotNullParameter(categoryItem, "categoryItem");
        return new r0();
    }

    @NotNull
    default m0<List<com.disney.wdpro.commons.utils.q>> fetchSelectedFilterLocationsBounds(@NotNull List<String> locationIds) {
        Intrinsics.checkNotNullParameter(locationIds, "locationIds");
        return new r0();
    }

    @NotNull
    default mo.a mapBubbleCTAStyle() {
        return mo.a.LEGACY;
    }

    default void saveFilters(@NotNull List<String> locationIds, @NotNull List<String> filterNameList, @NotNull List<String> filterIdList) {
        Intrinsics.checkNotNullParameter(locationIds, "locationIds");
        Intrinsics.checkNotNullParameter(filterNameList, "filterNameList");
        Intrinsics.checkNotNullParameter(filterIdList, "filterIdList");
    }

    default boolean shouldDisplayShowListButton() {
        return true;
    }

    default boolean shouldTrackAnalyticsState() {
        return false;
    }

    @NotNull
    default m0<d0> updateTravelTimeInfo(@NotNull MapPinModel mapPinModel) {
        Intrinsics.checkNotNullParameter(mapPinModel, "mapPinModel");
        return new r0();
    }
}
