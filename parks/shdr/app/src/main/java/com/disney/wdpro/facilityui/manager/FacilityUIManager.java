package com.disney.wdpro.facilityui.manager;

import com.disney.wdpro.facility.business.MenuApiClient;
import com.disney.wdpro.facility.dto.FacilityCategoryDTO;
import com.disney.wdpro.facility.model.Facility;
import com.disney.wdpro.facility.model.FacilityFacet;
import com.disney.wdpro.facility.model.Menus;
import com.disney.wdpro.facility.model.RelatedTickets;
import com.disney.wdpro.facility.model.ReserveEntriesModel;
import com.disney.wdpro.facility.model.Schedule;
import com.disney.wdpro.facilityui.event.SchedulesEvent;
import com.disney.wdpro.facilityui.event.WaitTimesEvent;
import com.disney.wdpro.facilityui.fragments.detail.BaseHotListDelegateAdapter;
import com.disney.wdpro.facilityui.fragments.detail.FinderDetailModel;
import com.disney.wdpro.facilityui.model.FacilityFilter;
import com.disney.wdpro.facilityui.model.FacilityType;
import com.disney.wdpro.facilityui.model.FinderItem;
import com.disney.wdpro.facilityui.model.SearchFacilityInfo;
import com.disney.wdpro.facilityui.model.SearchFinderItem;
import com.disney.wdpro.facilityui.model.finderfilter.FinderFacetItem;
import com.disney.wdpro.facilityui.model.finderfilter.FinderFilterCategoryWrapper;
import com.disney.wdpro.facilityui.model.finderfilter.LocationFilterItem;
import com.disney.wdpro.media_player_lib.banner.bean.BannerDataBean;
import com.disney.wdpro.midichlorian.annotations.Async;
import com.disney.wdpro.midichlorian.annotations.UIEvent;
import com.disney.wdpro.profile_ui.manager.ResponseEvent;
import com.google.common.collect.ArrayListMultimap;
import com.google.common.collect.LinkedListMultimap;
import java.util.List;
import java.util.concurrent.Future;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public interface FacilityUIManager {

    public static class DetailFacetQueryEvent extends ResponseEvent<List<FacilityFacet>> {
    }

    public static class FacilityFacetQueryEvent extends ResponseEvent<List<FacilityFacet>> {
    }

    public static class FacilityInformationEvent extends ResponseEvent<FinderDetailModel> {
        public List<ReserveEntriesModel> reserveEntriesModelList;
    }

    public static class FacilityQueryEvent extends ResponseEvent<List<FinderItem>> {
        public boolean isSearch = false;
    }

    public static class FacilityTypeQueryEvent extends ResponseEvent<List<FinderItem>> {
    }

    public static class FavoriteFacilityQueryEvent extends ResponseEvent<List<FinderItem>> {
    }

    public static class FilterFacetsQueryEvent extends ResponseEvent<LinkedListMultimap<FinderFilterCategoryWrapper, FinderFacetItem>> {
        public List<FinderFilterCategoryWrapper> categoryOrder;
    }

    public static class FindFacilityByIdEvent extends ResponseEvent<FinderItem> {
    }

    public static class FinderDetailHotListItemClickEvent {
        public List<BannerDataBean> bannerDataBeans;
        public BaseHotListDelegateAdapter.HotListTag hotListTag;
        public int position;

        public FinderDetailHotListItemClickEvent(BaseHotListDelegateAdapter.HotListTag hotListTag, List<BannerDataBean> list, int i) {
            this.hotListTag = hotListTag;
            this.bannerDataBeans = list;
            this.position = i;
        }
    }

    public static class GroupedDetailFacetQueryEvent extends ResponseEvent<ArrayListMultimap<String, FacilityFacet>> {
    }

    public static class GroupedFacilityCouponQueryEvent extends ResponseEvent<ArrayListMultimap<String, String>> {
    }

    public static class GroupedFacilityFacetQueryEvent extends ResponseEvent<ArrayListMultimap<String, FacilityFacet>> {
    }

    public static class GroupedFacilityTicketQueryEvent extends ResponseEvent<ArrayListMultimap<String, RelatedTickets>> {
    }

    public static class GroupedListFacetQueryEvent extends ResponseEvent<ArrayListMultimap<String, FacilityFacet>> {
    }

    public static class GuestServicePOIQueryEvent extends ResponseEvent<ArrayListMultimap<String, FinderItem>> {
        public List<FinderItem> ancestorFacilities;
    }

    public static class RelatedFacilitiesQueryEvent extends ResponseEvent<List<FinderItem>> {
        public FinderItem ancestorFacility;
    }

    public static class ReturnDiningMenuEvent extends ResponseEvent<Menus> {
    }

    public static class SearchFacilityQueryEvent extends ResponseEvent<Void> {
        public boolean isSearchBackFillList;
        public List<SearchFinderItem> searchFacilityList;
    }

    public static class TodayPlanFacilityQueryEvent extends ResponseEvent<List<FinderItem>> {
    }

    @UIEvent
    FacilityInformationEvent fetchFacilityInformation(FinderItem finderItem);

    List<FacilityCategoryDTO> findAllHomePageFacilityCategories();

    List<Schedule> findByFacilityIdAndDate(String str, String str2);

    List<FacilityFacet> findFacetsByFacilityId(String str);

    List<String> findInHereFacility(String str);

    List<String> findRelatedCoupons(String str);

    List<RelatedTickets> findRelatedTickets(String str);

    @Async
    Future<List<FacilityCategoryDTO>> getCategories();

    String getDummyTypeByFacility(FinderItem finderItem);

    String getDummyTypeByFacilityId(String str);

    List<FinderItem> getFacilitiesForList(List<FinderItem> list, boolean z);

    FacilityType getFacilityType(Facility facility);

    @UIEvent
    FavoriteFacilityQueryEvent getFavoriteFacilityIdsWithFilter(List<String> list, FacilityFilter facilityFilter);

    FinderItem getFinderItem(String str);

    @UIEvent
    FindFacilityByIdEvent getFinderItemByFacilityId(String str);

    @UIEvent
    FacilityQueryEvent getFinderItemsByFacilityIdsWithFilter(String str, FacilityFilter facilityFilter);

    List<FinderItem> getFinderItemsByIds(List<String> list);

    List<FinderItem> getFinderItemsFacilityTypeByFacilityIds(String str);

    @UIEvent
    FacilityTypeQueryEvent getFinderItemsTypeByFacilityIds(List<String> list);

    @UIEvent
    SearchFacilityQueryEvent getSearchFacilityIdsWithFilter(boolean z, List<SearchFacilityInfo> list);

    @UIEvent
    TodayPlanFacilityQueryEvent getTodayPlanFacilityIdsWithFilter(List<String> list, FacilityFilter facilityFilter);

    @UIEvent
    DetailFacetQueryEvent lookupDetailFacets(String str);

    @UIEvent
    GroupedDetailFacetQueryEvent lookupDetailGroupedFacets();

    @UIEvent
    FacilityFacetQueryEvent lookupFacets(String str);

    @UIEvent
    FacilityQueryEvent lookupFacilities(Facility.FacilityDataType facilityDataType, FacilityFilter facilityFilter);

    @UIEvent
    FilterFacetsQueryEvent lookupFilterFacets(String str, List<LocationFilterItem> list);

    @UIEvent
    GroupedFacilityCouponQueryEvent lookupGroupedCoupons();

    @UIEvent
    GroupedFacilityFacetQueryEvent lookupGroupedFacets();

    @UIEvent
    GroupedFacilityTicketQueryEvent lookupGroupedTickets();

    @UIEvent
    GuestServicePOIQueryEvent lookupGuestServicePOIsExcept(List<FacilityType.FacilityTypes> list, FacilityFilter facilityFilter);

    @UIEvent
    GroupedListFacetQueryEvent lookupListGroupedFacets();

    @UIEvent
    ReturnDiningMenuEvent lookupMenusForFacility(String str, String str2, MenuApiClient.MealType mealType);

    @UIEvent
    FacilityQueryEvent lookupNearBy();

    @UIEvent
    FacilityQueryEvent lookupPhotoPasses(FacilityFilter facilityFilter);

    List<FinderItem> lookupPhotoPassesFacilityType(FacilityFilter facilityFilter);

    RelatedFacilitiesQueryEvent lookupRelatedFacilitiesSync(String str);

    List<FinderItem> lookupRelatedFinderItem(String str);

    @UIEvent
    FacilityQueryEvent lookupRestrooms(FacilityFilter facilityFilter);

    List<FinderItem> lookupRestroomsFacilityType(FacilityFilter facilityFilter);

    @UIEvent
    SchedulesEvent lookupSchedules();

    @UIEvent
    WaitTimesEvent lookupWaitTimes();

    @UIEvent
    FinderDetailHotListItemClickEvent sendFinderDetailHotListItemClickEvent(List<BannerDataBean> list, BaseHotListDelegateAdapter.HotListTag hotListTag, int i);
}
