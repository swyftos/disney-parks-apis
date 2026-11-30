package com.disney.wdpro.facilityui.fragments.detail.config;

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
public class ShopDetailConfig extends BaseDetailConfig {
    @Inject
    public ShopDetailConfig(FacilityDetailsProvider facilityDetailsProvider) {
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
        if (finderDetailViewModel.isShowHotMerchandiseSection()) {
            arrayListNewArrayList.add(FacilitySection.HOT_MERCHANDISE_SECTION);
        }
        if (finderDetailViewModel.isShowCouponSection()) {
            arrayListNewArrayList.add(FacilitySection.COUPON_SECTION);
        }
        if (finderDetailViewModel.shouldShowScheduleSection() || finderDetailViewModel.shouldShowMerchandiseSection()) {
            arrayListNewArrayList.add(FacilitySection.ROW_DETAIL);
        }
        if (finderDetailViewModel.shouldShowDetailsInfoSection()) {
            arrayListNewArrayList.add(FacilitySection.SCHEDULE_SECTION);
        }
        if (!finderDetailViewModel.getFacilityDiscounts().isEmpty()) {
            arrayListNewArrayList.add(FacilitySection.DISCOUNTS_SECTION);
        }
        if (!finderDetailViewModel.getFacetByCategory(FacetCategory.FacetCategoryTypes.MERCHANDISE).isEmpty()) {
            arrayListNewArrayList.add(FacilitySection.MERCHANDISE_SECTION);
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
