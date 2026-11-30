package com.disney.wdpro.facilityui.fragments.detail.config;

import com.disney.wdpro.facilityui.fragments.FacilityConfig;
import com.disney.wdpro.facilityui.fragments.detail.FacilitySection;
import com.disney.wdpro.facilityui.fragments.detail.FinderDetailViewModel;
import com.disney.wdpro.facilityui.fragments.detail.config.data.FacilityDetailsProvider;
import com.disney.wdpro.facilityui.model.FacetCategory;
import com.disney.wdpro.facilityui.model.FacilityFinderItem;
import com.disney.wdpro.facilityui.model.SchedulesAndWaitTimesWrapper;
import com.google.common.base.Strings;
import com.google.common.collect.Lists;
import java.util.ArrayList;
import java.util.List;
import javax.inject.Inject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public class AttractionDetailConfig extends BaseDetailConfig {
    private boolean displayDisneyFastPassService;
    private boolean displayHowToGetFastPass;
    private final FacilityConfig facilityConfig;
    private final SchedulesAndWaitTimesWrapper schedulesAndWaitTimesWrapper;

    @Inject
    public AttractionDetailConfig(FacilityConfig facilityConfig, FacilityDetailsProvider facilityDetailsProvider, SchedulesAndWaitTimesWrapper schedulesAndWaitTimesWrapper) {
        super(facilityDetailsProvider);
        this.displayHowToGetFastPass = true;
        this.displayDisneyFastPassService = false;
        this.facilityConfig = facilityConfig;
        this.schedulesAndWaitTimesWrapper = schedulesAndWaitTimesWrapper;
    }

    @Override // com.disney.wdpro.facilityui.fragments.detail.config.DetailScreenConfig
    public List<String> getSections(FinderDetailViewModel finderDetailViewModel) {
        FacilityFinderItem facilityFinderItem = (FacilityFinderItem) finderDetailViewModel.getFinderItem();
        ArrayList arrayListNewArrayList = Lists.newArrayList();
        arrayListNewArrayList.add(FacilitySection.TITLE_SECTION);
        if (finderDetailViewModel.isShowImportantInfo()) {
            arrayListNewArrayList.add(FacilitySection.IMPORTANT_INFO_SECTION);
        }
        arrayListNewArrayList.add(FacilitySection.DISTANCE_NAVIGATION);
        if (finderDetailViewModel.isShowActivityEntryComponent()) {
            arrayListNewArrayList.add(FacilitySection.ACTIVITY_ENTRY);
        }
        if (this.schedulesAndWaitTimesWrapper.isFastPassAvailableForFacility(facilityFinderItem) || finderDetailViewModel.getFinderItem().hasFastPass()) {
            arrayListNewArrayList.add(FacilitySection.WAIT_TIMES_FAST_PASS_RETURN_TIMES_SECTION);
        }
        if (finderDetailViewModel.isGeneralWaitTimeSection()) {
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
        if (finderDetailViewModel.shouldShowHeightSection() || finderDetailViewModel.shouldShowAgeSection() || finderDetailViewModel.shouldShowThrillLevelSection() || finderDetailViewModel.shouldShowScheduleSection()) {
            arrayListNewArrayList.add(FacilitySection.ROW_DETAIL);
        }
        if (!finderDetailViewModel.getFacetByCategory(FacetCategory.FacetCategoryTypes.HEIGHT).isEmpty()) {
            arrayListNewArrayList.add(FacilitySection.HEIGHT_SECTION);
        }
        if (!finderDetailViewModel.getFacetByCategory(FacetCategory.FacetCategoryTypes.AGE).isEmpty()) {
            arrayListNewArrayList.add(FacilitySection.AGE_SECTION);
        }
        if (!finderDetailViewModel.getFacetByCategory(FacetCategory.FacetCategoryTypes.THRILL_LEVEL).isEmpty()) {
            arrayListNewArrayList.add(FacilitySection.THRILL_SECTION);
        }
        if (finderDetailViewModel.shouldShowDetailsInfoSection()) {
            arrayListNewArrayList.add(FacilitySection.SCHEDULE_SECTION);
        }
        if (!Strings.isNullOrEmpty(finderDetailViewModel.getFinderItem().getDescription())) {
            arrayListNewArrayList.add(FacilitySection.DESCRIPTION_SECTION);
        }
        if (this.displayDisneyFastPassService && finderDetailViewModel.getFinderItem().hasFastPass()) {
            arrayListNewArrayList.add(FacilitySection.DISNEY_FASTPASS_SERVICE_SECTION);
        }
        if (this.displayHowToGetFastPass && finderDetailViewModel.getFinderItem().hasFastPass()) {
            arrayListNewArrayList.add(FacilitySection.HOW_TO_GET_FP_SECTION);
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

    public AttractionDetailConfig withDisneyFastPassService(boolean z) {
        this.displayDisneyFastPassService = z;
        return this;
    }

    public AttractionDetailConfig withHowToGetFastPass(boolean z) {
        this.displayHowToGetFastPass = z;
        return this;
    }
}
