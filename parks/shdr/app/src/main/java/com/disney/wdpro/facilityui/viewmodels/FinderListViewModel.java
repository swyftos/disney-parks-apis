package com.disney.wdpro.facilityui.viewmodels;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.baidu.platform.comapi.map.MapController;
import com.disney.wdpro.facility.dto.FacilityCategoryDTO;
import com.disney.wdpro.facility.model.FacilityFacet;
import com.disney.wdpro.facilityui.maps.FinderInfoWindowDialogFragment;
import com.disney.wdpro.facilityui.model.FacilityFilter;
import com.disney.wdpro.facilityui.model.FacilityType;
import com.disney.wdpro.facilityui.model.FinderItem;
import com.disney.wdpro.myplanrevamp.tracking.MyPlanTrackingConstants;
import com.google.common.collect.ArrayListMultimap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u0000¦\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0007\n\u0002\b\u0005\b&\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010+\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020.0-0,H&J\f\u0010!\u001a\b\u0012\u0004\u0012\u00020#0,J\f\u0010/\u001a\b\u0012\u0004\u0012\u00020\u00060,J\f\u00100\u001a\b\u0012\u0004\u0012\u00020\n0,J\f\u00101\u001a\b\u0012\u0004\u0012\u00020\r0,J\f\u00102\u001a\b\u0012\u0004\u0012\u00020\u00120,J\f\u00103\u001a\b\u0012\u0004\u0012\u00020\u00160,J\f\u00104\u001a\b\u0012\u0004\u0012\u00020\u001a0,J\f\u00105\u001a\b\u0012\u0004\u0012\u00020\u001e0,J\u0018\u00106\u001a\u0002072\u0006\u00108\u001a\u00020.2\u0006\u00109\u001a\u00020#H&J\u001a\u0010:\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020.\u0012\u0004\u0012\u00020#0'0,H&J\u001a\u0010;\u001a\u0002072\b\u0010<\u001a\u0004\u0018\u00010=2\u0006\u0010>\u001a\u00020?H&J\u000e\u0010@\u001a\b\u0012\u0004\u0012\u00020?0,H&J\u000e\u0010A\u001a\b\u0012\u0004\u0012\u0002070,H&J\u0014\u0010B\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020?0-0,H&J\u0010\u0010C\u001a\n\u0012\u0004\u0012\u00020)\u0018\u00010,H&J\u000f\u0010D\u001a\u0004\u0018\u00010)H&¢\u0006\u0002\u0010EJ\u000f\u0010F\u001a\u0004\u0018\u00010)H&¢\u0006\u0002\u0010EJ\u001e\u0010\u000f\u001a\u0002072\u0014\u0010\f\u001a\u0010\u0012\u0004\u0012\u00020(\u0012\u0004\u0012\u00020H\u0018\u00010GH&J\b\u0010I\u001a\u000207H&J(\u0010J\u001a\u0002072\u0006\u0010<\u001a\u00020=2\u0006\u0010K\u001a\u00020L2\u0006\u0010>\u001a\u00020?2\u0006\u0010M\u001a\u00020)H&J\b\u0010N\u001a\u000207H&J\b\u0010O\u001a\u00020)H&J\b\u0010P\u001a\u00020)H&J\b\u0010Q\u001a\u00020)H&J\b\u0010R\u001a\u00020SH&J\b\u0010T\u001a\u00020(H&J\u0010\u0010U\u001a\u0002072\u0006\u0010V\u001a\u00020#H&J\b\u0010W\u001a\u00020#H&R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0084\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u0005X\u0084\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\bR \u0010\f\u001a\b\u0012\u0004\u0012\u00020\r0\u0005X\u0084\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\b\"\u0004\b\u000f\u0010\u0010R \u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00120\u0005X\u0084\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\b\"\u0004\b\u0014\u0010\u0010R \u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00160\u0005X\u0084\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\b\"\u0004\b\u0018\u0010\u0010R \u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0005X\u0084\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\b\"\u0004\b\u001c\u0010\u0010R \u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001e0\u0005X\u0084\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010\b\"\u0004\b \u0010\u0010R\u001a\u0010!\u001a\b\u0012\u0004\u0012\u00020#0\"X\u0084\u0004¢\u0006\b\n\u0000\u001a\u0004\b$\u0010%R#\u0010&\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020(\u0012\u0004\u0012\u00020)0'0\"¢\u0006\b\n\u0000\u001a\u0004\b*\u0010%¨\u0006X"}, d2 = {"Lcom/disney/wdpro/facilityui/viewmodels/FinderListViewModel;", "Landroidx/lifecycle/ViewModel;", "<init>", "()V", "waitTimes", "Landroidx/lifecycle/MediatorLiveData;", "Lcom/disney/wdpro/facilityui/event/WaitTimesEvent;", "getWaitTimes", "()Landroidx/lifecycle/MediatorLiveData;", "schedules", "Lcom/disney/wdpro/facilityui/event/SchedulesEvent;", "getSchedules", FinderInfoWindowDialogFragment.FACILITY_FACETS, "Lcom/disney/wdpro/facilityui/manager/FacilityUIManager$GroupedFacilityFacetQueryEvent;", "getFacilityFacets", "setFacilityFacets", "(Landroidx/lifecycle/MediatorLiveData;)V", "listFacets", "Lcom/disney/wdpro/facilityui/manager/FacilityUIManager$GroupedListFacetQueryEvent;", "getListFacets", "setListFacets", "detailFacets", "Lcom/disney/wdpro/facilityui/manager/FacilityUIManager$GroupedDetailFacetQueryEvent;", "getDetailFacets", "setDetailFacets", "facilityTickets", "Lcom/disney/wdpro/facilityui/manager/FacilityUIManager$GroupedFacilityTicketQueryEvent;", "getFacilityTickets", "setFacilityTickets", "facilityCoupons", "Lcom/disney/wdpro/facilityui/manager/FacilityUIManager$GroupedFacilityCouponQueryEvent;", "getFacilityCoupons", "setFacilityCoupons", "bottomListSheetState", "Landroidx/lifecycle/MutableLiveData;", "", "getBottomListSheetState", "()Landroidx/lifecycle/MutableLiveData;", "showSearchTitleTipsText", "Lkotlin/Pair;", "", "", "getShowSearchTitleTipsText", "getFacilitiesForList", "Landroidx/lifecycle/LiveData;", "", "Lcom/disney/wdpro/facilityui/model/FinderItem;", "waitTimesEvent", "schedulesEvent", "facilityFacetsEvent", "listFacetsEvent", "detailFacetsEvent", "facilityTicketsEvent", "facilityCouponsEvent", "onFacilitySelected", "", MapController.ITEM_LAYER_TAG, MapBundleKey.MapObjKey.OBJ_SL_INDEX, "facilitySelected", "onCategorySelected", MyPlanTrackingConstants.TEMPLATE_LIST_FILTER_CAT_NAME, "Lcom/disney/wdpro/facilityui/model/FacilityFilter;", "category", "Lcom/disney/wdpro/facility/dto/FacilityCategoryDTO;", "categorySelected", "scrollToTopForList", "categories", "showListLoader", "isListFullExpanded", "()Ljava/lang/Boolean;", "isFilterFullExpanded", "Lcom/google/common/collect/ArrayListMultimap;", "Lcom/disney/wdpro/facility/model/FacilityFacet;", "selectFilter", "getFilterData", "facilityType", "Lcom/disney/wdpro/facilityui/model/FacilityType;", "isCountNum", "changeListState", "isFinderSearchMode", "isFinderSearchBackFillMode", "isFinderListMode", "getSearchRequestTime", "", "getSearchContent", "setRequestListSize", MapBundleKey.OfflineMapKey.OFFLINE_TOTAL_SIZE, "getRequestListSize", "facility-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class FinderListViewModel extends ViewModel {
    private final MediatorLiveData waitTimes = new MediatorLiveData();
    private final MediatorLiveData schedules = new MediatorLiveData();
    private MediatorLiveData facilityFacets = new MediatorLiveData();
    private MediatorLiveData listFacets = new MediatorLiveData();
    private MediatorLiveData detailFacets = new MediatorLiveData();
    private MediatorLiveData facilityTickets = new MediatorLiveData();
    private MediatorLiveData facilityCoupons = new MediatorLiveData();
    private final MutableLiveData bottomListSheetState = new MutableLiveData();
    private final MutableLiveData showSearchTitleTipsText = new MutableLiveData();

    public final LiveData bottomListSheetState() {
        return this.bottomListSheetState;
    }

    public abstract LiveData categories();

    public abstract LiveData categorySelected();

    public abstract void changeListState();

    public final LiveData detailFacetsEvent() {
        return this.detailFacets;
    }

    public final LiveData facilityCouponsEvent() {
        return this.facilityCoupons;
    }

    public final LiveData facilityFacetsEvent() {
        return this.facilityFacets;
    }

    public abstract LiveData facilitySelected();

    public final LiveData facilityTicketsEvent() {
        return this.facilityTickets;
    }

    protected final MutableLiveData getBottomListSheetState() {
        return this.bottomListSheetState;
    }

    protected final MediatorLiveData getDetailFacets() {
        return this.detailFacets;
    }

    public abstract LiveData getFacilitiesForList();

    protected final MediatorLiveData getFacilityCoupons() {
        return this.facilityCoupons;
    }

    protected final MediatorLiveData getFacilityFacets() {
        return this.facilityFacets;
    }

    protected final MediatorLiveData getFacilityTickets() {
        return this.facilityTickets;
    }

    public abstract void getFilterData(FacilityFilter filter, FacilityType facilityType, FacilityCategoryDTO category, boolean isCountNum);

    protected final MediatorLiveData getListFacets() {
        return this.listFacets;
    }

    public abstract int getRequestListSize();

    protected final MediatorLiveData getSchedules() {
        return this.schedules;
    }

    public abstract String getSearchContent();

    public abstract float getSearchRequestTime();

    public final MutableLiveData getShowSearchTitleTipsText() {
        return this.showSearchTitleTipsText;
    }

    protected final MediatorLiveData getWaitTimes() {
        return this.waitTimes;
    }

    public abstract Boolean isFilterFullExpanded();

    public abstract boolean isFinderListMode();

    public abstract boolean isFinderSearchBackFillMode();

    public abstract boolean isFinderSearchMode();

    public abstract Boolean isListFullExpanded();

    public final LiveData listFacetsEvent() {
        return this.listFacets;
    }

    public abstract void onCategorySelected(FacilityFilter filter, FacilityCategoryDTO category);

    public abstract void onFacilitySelected(FinderItem item, int index);

    public final LiveData schedulesEvent() {
        return this.schedules;
    }

    public abstract LiveData scrollToTopForList();

    public abstract void selectFilter();

    protected final void setDetailFacets(MediatorLiveData mediatorLiveData) {
        Intrinsics.checkNotNullParameter(mediatorLiveData, "<set-?>");
        this.detailFacets = mediatorLiveData;
    }

    protected final void setFacilityCoupons(MediatorLiveData mediatorLiveData) {
        Intrinsics.checkNotNullParameter(mediatorLiveData, "<set-?>");
        this.facilityCoupons = mediatorLiveData;
    }

    protected final void setFacilityFacets(MediatorLiveData mediatorLiveData) {
        Intrinsics.checkNotNullParameter(mediatorLiveData, "<set-?>");
        this.facilityFacets = mediatorLiveData;
    }

    public abstract void setFacilityFacets(ArrayListMultimap<String, FacilityFacet> facilityFacets);

    protected final void setFacilityTickets(MediatorLiveData mediatorLiveData) {
        Intrinsics.checkNotNullParameter(mediatorLiveData, "<set-?>");
        this.facilityTickets = mediatorLiveData;
    }

    protected final void setListFacets(MediatorLiveData mediatorLiveData) {
        Intrinsics.checkNotNullParameter(mediatorLiveData, "<set-?>");
        this.listFacets = mediatorLiveData;
    }

    public abstract void setRequestListSize(int size);

    public abstract LiveData showListLoader();

    public final LiveData waitTimesEvent() {
        return this.waitTimes;
    }
}
