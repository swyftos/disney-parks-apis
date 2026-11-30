package com.disney.wdpro.facilityui.fragments.detail.config;

import com.disney.wdpro.facility.model.Schedule;
import com.disney.wdpro.facilityui.fragments.detail.FacilitySection;
import com.disney.wdpro.facilityui.fragments.detail.FinderDetailViewModel;
import com.disney.wdpro.facilityui.fragments.detail.config.data.FacilityDetailsProvider;
import com.disney.wdpro.facilityui.model.FacetCategory;
import com.google.common.base.Strings;
import com.google.common.collect.Lists;
import java.util.ArrayList;
import java.util.List;
import javax.inject.Inject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public class TourDetailConfig extends BaseDetailConfig {
    @Inject
    public TourDetailConfig(FacilityDetailsProvider facilityDetailsProvider) {
        super(facilityDetailsProvider);
    }

    @Override // com.disney.wdpro.facilityui.fragments.detail.config.DetailScreenConfig
    public List<String> getSections(FinderDetailViewModel finderDetailViewModel) {
        ArrayList arrayListNewArrayList = Lists.newArrayList();
        arrayListNewArrayList.add(FacilitySection.TITLE_SECTION);
        if (finderDetailViewModel.isShowImportantInfo()) {
            arrayListNewArrayList.add(FacilitySection.IMPORTANT_INFO_SECTION);
        }
        if (finderDetailViewModel.shouldShowBusinessHoursAndPricePerSection()) {
            arrayListNewArrayList.add(FacilitySection.BUSINESS_STATUS_SECTION);
        }
        arrayListNewArrayList.add(FacilitySection.DISTANCE_NAVIGATION);
        if (finderDetailViewModel.isShowActivityEntryComponent()) {
            arrayListNewArrayList.add(FacilitySection.ACTIVITY_ENTRY);
        }
        if (finderDetailViewModel.isWaitTimeSection()) {
            arrayListNewArrayList.add(FacilitySection.WAIT_TIME_SECTION);
        }
        if (finderDetailViewModel.isShowDSPTimeSlot()) {
            arrayListNewArrayList.add(FacilitySection.STANDBY_PASS_SECTION);
        }
        if (finderDetailViewModel.isShowPromotion()) {
            arrayListNewArrayList.add(FacilitySection.PROMOTION_SECTION);
        }
        if (finderDetailViewModel.isShowCouponSection()) {
            arrayListNewArrayList.add(FacilitySection.COUPON_SECTION);
        }
        if (finderDetailViewModel.shouldShowTourTimesSection() || finderDetailViewModel.shouldShowTourPriceSection() || finderDetailViewModel.shouldShowAgeSection() || finderDetailViewModel.shouldShowEntertainmentTypeSection()) {
            arrayListNewArrayList.add(FacilitySection.ROW_DETAIL);
        }
        if (!finderDetailViewModel.getScheduleTypeForToday(Schedule.ScheduleType.OPERATING).isEmpty()) {
            arrayListNewArrayList.add(FacilitySection.TOUR_TIMES_SECTION);
        }
        if (!finderDetailViewModel.getFacetByCategory(FacetCategory.FacetCategoryTypes.PRICE).isEmpty()) {
            arrayListNewArrayList.add(FacilitySection.TOUR_PRICE_SECTION);
        }
        if (!finderDetailViewModel.getFacilityDiscounts().isEmpty()) {
            arrayListNewArrayList.add(FacilitySection.DISCOUNTS_SECTION);
        }
        if (!finderDetailViewModel.getFacetByCategory(FacetCategory.FacetCategoryTypes.AGE).isEmpty()) {
            arrayListNewArrayList.add(FacilitySection.AGE_SECTION);
        }
        if (!finderDetailViewModel.getFacetByCategory(FacetCategory.FacetCategoryTypes.EXPERIENCE_TYPE).isEmpty()) {
            arrayListNewArrayList.add(FacilitySection.EXPERIENCE_TYPE_SECTION);
        }
        if (!Strings.isNullOrEmpty(finderDetailViewModel.getFinderItem().getDescription())) {
            arrayListNewArrayList.add(FacilitySection.DESCRIPTION_SECTION);
        }
        if (finderDetailViewModel.shouldShowAccessibilityAndInformation()) {
            arrayListNewArrayList.add(FacilitySection.ACCESSIBILITY_INFO_SECTION);
        }
        if (finderDetailViewModel.isShowNearbySection()) {
            arrayListNewArrayList.add(FacilitySection.SHOW_NEARBY_SECTION);
        }
        if (finderDetailViewModel.isMultiLocationFacility()) {
            arrayListNewArrayList.add(FacilitySection.SHOW_MULTI_LOCATION_SECTION);
        }
        return arrayListNewArrayList;
    }
}
