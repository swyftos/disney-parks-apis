package com.disney.wdpro.facilityui.fragments.detail.config;

import com.disney.wdpro.facility.model.FacilityDiscount;
import com.disney.wdpro.facility.model.FacilityFacet;
import com.disney.wdpro.facility.model.Schedule;
import com.disney.wdpro.facilityui.fragments.detail.FacilitySection;
import com.disney.wdpro.facilityui.fragments.detail.FinderDetailViewModel;
import com.disney.wdpro.facilityui.fragments.detail.config.data.FacilityDetailsProvider;
import com.disney.wdpro.facilityui.model.FacetCategory;
import com.disney.wdpro.facilityui.model.FacilityFinderItem;
import com.disney.wdpro.facilityui.model.FacilityType;
import com.disney.wdpro.facilityui.model.FinderItem;
import com.google.common.base.Strings;
import java.util.ArrayList;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0016\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\t\u001a\u00020\nH\u0016J\u0012\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\b0\u0007*\u00020\nH\u0002J\u0012\u0010\f\u001a\b\u0012\u0004\u0012\u00020\b0\u0007*\u00020\nH\u0002J\u0012\u0010\r\u001a\b\u0012\u0004\u0012\u00020\b0\u0007*\u00020\nH\u0002J\u0012\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\b0\u0007*\u00020\nH\u0002J\u0012\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\b0\u0007*\u00020\nH\u0002J\u0012\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\b0\u0007*\u00020\nH\u0002J\u0012\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\b0\u0007*\u00020\nH\u0002J\u0012\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\b0\u0007*\u00020\nH\u0002J\u0012\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\b0\u0007*\u00020\nH\u0002J\u0012\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\b0\u0007*\u00020\nH\u0002¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/facilityui/fragments/detail/config/DSPBookingConfig;", "Lcom/disney/wdpro/facilityui/fragments/detail/config/BaseDetailConfig;", "provider", "Lcom/disney/wdpro/facilityui/fragments/detail/config/data/FacilityDetailsProvider$DefaultFacilityDetailsProvider;", "<init>", "(Lcom/disney/wdpro/facilityui/fragments/detail/config/data/FacilityDetailsProvider$DefaultFacilityDetailsProvider;)V", "getSections", "", "", "detailInfo", "Lcom/disney/wdpro/facilityui/fragments/detail/FinderDetailViewModel;", "attractionsDetailSections", "diningDetailSections", "entertainmentDetailSections", "eventsDetailSections", "toursDetailSections", "shoppingDetailSections", "hotelsDetailSections", "spasDetailSections", "recreationDetailSections", "defaultDetailSections", "facility-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class DSPBookingConfig extends BaseDetailConfig {

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[FacilityType.FacilityTypes.values().length];
            try {
                iArr[FacilityType.FacilityTypes.ATTRACTIONS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[FacilityType.FacilityTypes.DINING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[FacilityType.FacilityTypes.ENTERTAINMENT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[FacilityType.FacilityTypes.EVENTS.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[FacilityType.FacilityTypes.TOURS.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[FacilityType.FacilityTypes.SHOPPING.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[FacilityType.FacilityTypes.HOTELS.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[FacilityType.FacilityTypes.SPAS.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[FacilityType.FacilityTypes.RECREATION.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @Inject
    public DSPBookingConfig(FacilityDetailsProvider.DefaultFacilityDetailsProvider provider) {
        super(provider);
        Intrinsics.checkNotNullParameter(provider, "provider");
    }

    private final List<String> attractionsDetailSections(FinderDetailViewModel finderDetailViewModel) {
        ArrayList arrayList = new ArrayList();
        if (finderDetailViewModel.shouldShowHeightSection() || finderDetailViewModel.shouldShowAgeSection() || finderDetailViewModel.shouldShowThrillLevelSection() || finderDetailViewModel.shouldShowScheduleSection()) {
            arrayList.add(FacilitySection.ROW_DETAIL);
        }
        List<FacilityFacet> facetByCategory = finderDetailViewModel.getFacetByCategory(FacetCategory.FacetCategoryTypes.HEIGHT);
        Intrinsics.checkNotNullExpressionValue(facetByCategory, "getFacetByCategory(...)");
        if (!facetByCategory.isEmpty()) {
            arrayList.add(FacilitySection.HEIGHT_SECTION);
        }
        List<FacilityFacet> facetByCategory2 = finderDetailViewModel.getFacetByCategory(FacetCategory.FacetCategoryTypes.AGE);
        Intrinsics.checkNotNullExpressionValue(facetByCategory2, "getFacetByCategory(...)");
        if (!facetByCategory2.isEmpty()) {
            arrayList.add(FacilitySection.AGE_SECTION);
        }
        List<FacilityFacet> facetByCategory3 = finderDetailViewModel.getFacetByCategory(FacetCategory.FacetCategoryTypes.THRILL_LEVEL);
        Intrinsics.checkNotNullExpressionValue(facetByCategory3, "getFacetByCategory(...)");
        if (!facetByCategory3.isEmpty()) {
            arrayList.add(FacilitySection.THRILL_SECTION);
        }
        if (finderDetailViewModel.shouldShowDetailsInfoSection()) {
            arrayList.add(FacilitySection.SCHEDULE_SECTION);
        }
        if (!Strings.isNullOrEmpty(finderDetailViewModel.getFinderItem().getDescription())) {
            arrayList.add(FacilitySection.DESCRIPTION_SECTION);
        }
        return arrayList;
    }

    private final List<String> defaultDetailSections(FinderDetailViewModel finderDetailViewModel) {
        ArrayList arrayList = new ArrayList();
        if (!Strings.isNullOrEmpty(finderDetailViewModel.getFinderDetailModel().getFinderItem().getDescription())) {
            arrayList.add(FacilitySection.DESCRIPTION_SECTION);
        }
        return arrayList;
    }

    private final List<String> diningDetailSections(FinderDetailViewModel finderDetailViewModel) {
        ArrayList arrayList = new ArrayList();
        if (finderDetailViewModel.shouldShowDiningExpSection() || finderDetailViewModel.shouldShowCuisineSection()) {
            arrayList.add(FacilitySection.ROW_DETAIL);
        }
        if (finderDetailViewModel.shouldShowDetailsInfoSection()) {
            arrayList.add(FacilitySection.SCHEDULE_SECTION);
        }
        List<FacilityFacet> facetByCategory = finderDetailViewModel.getFacetByCategory(FacetCategory.FacetCategoryTypes.PRICE_RANGE);
        Intrinsics.checkNotNullExpressionValue(facetByCategory, "getFacetByCategory(...)");
        if (!facetByCategory.isEmpty()) {
            arrayList.add(FacilitySection.PRICE_RANGE_SECTION);
        }
        List<FacilityDiscount> facilityDiscounts = finderDetailViewModel.getFacilityDiscounts();
        Intrinsics.checkNotNullExpressionValue(facilityDiscounts, "getFacilityDiscounts(...)");
        if (!facilityDiscounts.isEmpty()) {
            arrayList.add(FacilitySection.DISCOUNTS_SECTION);
        }
        List<FacilityFacet> facetByCategory2 = finderDetailViewModel.getFacetByCategory(FacetCategory.FacetCategoryTypes.DINING_PLAN);
        Intrinsics.checkNotNullExpressionValue(facetByCategory2, "getFacetByCategory(...)");
        if (!facetByCategory2.isEmpty() && !finderDetailViewModel.isOppFlow()) {
            arrayList.add(FacilitySection.DINING_PLANS);
        }
        List<FacilityFacet> facetByCategory3 = finderDetailViewModel.getFacetByCategory(FacetCategory.FacetCategoryTypes.CUISINE);
        Intrinsics.checkNotNullExpressionValue(facetByCategory3, "getFacetByCategory(...)");
        if (!facetByCategory3.isEmpty()) {
            arrayList.add(FacilitySection.CUISINE_SECTION);
        }
        List<FacilityFacet> facetsListForGroup = finderDetailViewModel.getFacetsListForGroup(FacetCategory.FacetCategoryTypes.DINING_EXP);
        Intrinsics.checkNotNullExpressionValue(facetsListForGroup, "getFacetsListForGroup(...)");
        if (!facetsListForGroup.isEmpty()) {
            arrayList.add(FacilitySection.DINING_EXP_SECTION);
        }
        if (!Strings.isNullOrEmpty(finderDetailViewModel.getFinderItem().getDescription())) {
            arrayList.add(FacilitySection.DESCRIPTION_SECTION);
        }
        return arrayList;
    }

    private final List<String> entertainmentDetailSections(FinderDetailViewModel finderDetailViewModel) {
        ArrayList arrayList = new ArrayList();
        FinderItem finderItem = finderDetailViewModel.getFinderItem();
        Intrinsics.checkNotNull(finderItem, "null cannot be cast to non-null type com.disney.wdpro.facilityui.model.FacilityFinderItem");
        FacilityFinderItem facilityFinderItem = (FacilityFinderItem) finderItem;
        if (finderDetailViewModel.shouldShowPerformanceSection() || finderDetailViewModel.shouldShowEntertainmentDurationSection() || finderDetailViewModel.shouldShowEntertainmentTypeSection() || finderDetailViewModel.shouldShowAgeSection()) {
            arrayList.add(FacilitySection.ROW_DETAIL);
        }
        if (!Strings.isNullOrEmpty(facilityFinderItem.getDuration()) && !Intrinsics.areEqual("0", facilityFinderItem.getDuration()) && !Intrinsics.areEqual("00:00:00:0", facilityFinderItem.getDuration())) {
            arrayList.add(FacilitySection.ENTERTAINMENT_DURATION_SECTION);
        }
        List<FacilityFacet> facetByCategory = finderDetailViewModel.getFacetByCategory(FacetCategory.FacetCategoryTypes.ENTERTAINMENT_TYPE);
        Intrinsics.checkNotNullExpressionValue(facetByCategory, "getFacetByCategory(...)");
        if (!facetByCategory.isEmpty()) {
            arrayList.add(FacilitySection.ENTERTAINMENT_TYPE_SECTION);
        }
        if (!finderDetailViewModel.getFacetByCategory(FacetCategory.FacetCategoryTypes.AGE).isEmpty()) {
            arrayList.add(FacilitySection.AGE_SECTION);
        }
        if (finderDetailViewModel.shouldShowDetailsInfoSection()) {
            arrayList.add(FacilitySection.SCHEDULE_SECTION);
        }
        if (!Strings.isNullOrEmpty(finderDetailViewModel.getFinderDetailModel().getFinderItem().getDescription())) {
            arrayList.add(FacilitySection.DESCRIPTION_SECTION);
        }
        return arrayList;
    }

    private final List<String> eventsDetailSections(FinderDetailViewModel finderDetailViewModel) {
        ArrayList arrayList = new ArrayList();
        FinderItem finderItem = finderDetailViewModel.getFinderDetailModel().getFinderItem();
        Intrinsics.checkNotNull(finderItem, "null cannot be cast to non-null type com.disney.wdpro.facilityui.model.FacilityFinderItem");
        FacilityFinderItem facilityFinderItem = (FacilityFinderItem) finderItem;
        if (finderDetailViewModel.shouldShowAgeSection() || finderDetailViewModel.shouldShowScheduleSection() || finderDetailViewModel.shouldShowEventsDateSection() || finderDetailViewModel.shouldShowEntertainmentTypeSection() || !Strings.isNullOrEmpty(finderDetailViewModel.getFinderItem().getDescription())) {
            arrayList.add(FacilitySection.ROW_DETAIL);
        }
        if (!finderDetailViewModel.getFacetByCategory(FacetCategory.FacetCategoryTypes.AGE).isEmpty()) {
            arrayList.add(FacilitySection.AGE_SECTION);
        }
        if (finderDetailViewModel.shouldShowDetailsInfoSection()) {
            arrayList.add(FacilitySection.SCHEDULE_SECTION);
        }
        if (facilityFinderItem.getStartDate() != null && facilityFinderItem.getEndDate() != null) {
            arrayList.add(FacilitySection.EVENTS_DATE_SECTION);
        }
        List<FacilityFacet> facetByCategory = finderDetailViewModel.getFacetByCategory(FacetCategory.FacetCategoryTypes.EXPERIENCE_TYPE);
        Intrinsics.checkNotNullExpressionValue(facetByCategory, "getFacetByCategory(...)");
        if (!facetByCategory.isEmpty()) {
            arrayList.add(FacilitySection.EXPERIENCE_TYPE_SECTION);
        }
        if (!Strings.isNullOrEmpty(finderDetailViewModel.getFinderDetailModel().getFinderItem().getDescription())) {
            arrayList.add(FacilitySection.DESCRIPTION_SECTION);
        }
        return arrayList;
    }

    private final List<String> hotelsDetailSections(FinderDetailViewModel finderDetailViewModel) {
        ArrayList arrayList = new ArrayList();
        if (!Strings.isNullOrEmpty(finderDetailViewModel.getFinderItem().getDescription())) {
            arrayList.add(FacilitySection.DESCRIPTION_SECTION);
        }
        return arrayList;
    }

    private final List<String> recreationDetailSections(FinderDetailViewModel finderDetailViewModel) {
        ArrayList arrayList = new ArrayList();
        if (finderDetailViewModel.shouldShowScheduleSection() || finderDetailViewModel.shouldShowActivityTypeSection() || finderDetailViewModel.shouldShowAgeSection()) {
            arrayList.add(FacilitySection.ROW_DETAIL);
        }
        if (finderDetailViewModel.shouldShowDetailsInfoSection()) {
            arrayList.add(FacilitySection.SCHEDULE_SECTION);
        }
        List<FacilityFacet> facetByCategory = finderDetailViewModel.getFacetByCategory(FacetCategory.FacetCategoryTypes.ACTIVITY_TYPE);
        Intrinsics.checkNotNullExpressionValue(facetByCategory, "getFacetByCategory(...)");
        if (!facetByCategory.isEmpty()) {
            arrayList.add(FacilitySection.ACTIVITY_TYPE_SECTION);
        }
        List<FacilityFacet> facetByCategory2 = finderDetailViewModel.getFacetByCategory(FacetCategory.FacetCategoryTypes.AGE);
        Intrinsics.checkNotNullExpressionValue(facetByCategory2, "getFacetByCategory(...)");
        if (!facetByCategory2.isEmpty()) {
            arrayList.add(FacilitySection.AGE_SECTION);
        }
        if (!Strings.isNullOrEmpty(finderDetailViewModel.getFinderItem().getDescription())) {
            arrayList.add(FacilitySection.DESCRIPTION_SECTION);
        }
        return arrayList;
    }

    private final List<String> shoppingDetailSections(FinderDetailViewModel finderDetailViewModel) {
        ArrayList arrayList = new ArrayList();
        if (finderDetailViewModel.shouldShowScheduleSection() || finderDetailViewModel.shouldShowMerchandiseSection()) {
            arrayList.add(FacilitySection.ROW_DETAIL);
        }
        if (finderDetailViewModel.shouldShowDetailsInfoSection()) {
            arrayList.add(FacilitySection.SCHEDULE_SECTION);
        }
        List<FacilityDiscount> facilityDiscounts = finderDetailViewModel.getFacilityDiscounts();
        Intrinsics.checkNotNullExpressionValue(facilityDiscounts, "getFacilityDiscounts(...)");
        if (!facilityDiscounts.isEmpty()) {
            arrayList.add(FacilitySection.DISCOUNTS_SECTION);
        }
        List<FacilityFacet> facetByCategory = finderDetailViewModel.getFacetByCategory(FacetCategory.FacetCategoryTypes.MERCHANDISE);
        Intrinsics.checkNotNullExpressionValue(facetByCategory, "getFacetByCategory(...)");
        if (!facetByCategory.isEmpty()) {
            arrayList.add(FacilitySection.MERCHANDISE_SECTION);
        }
        if (!Strings.isNullOrEmpty(finderDetailViewModel.getFinderItem().getDescription())) {
            arrayList.add(FacilitySection.DESCRIPTION_SECTION);
        }
        return arrayList;
    }

    private final List<String> spasDetailSections(FinderDetailViewModel finderDetailViewModel) {
        ArrayList arrayList = new ArrayList();
        if (finderDetailViewModel.shouldShowScheduleSection()) {
            arrayList.add(FacilitySection.ROW_DETAIL);
        }
        if (finderDetailViewModel.shouldShowDetailsInfoSection()) {
            arrayList.add(FacilitySection.SCHEDULE_SECTION);
        }
        if (!Strings.isNullOrEmpty(finderDetailViewModel.getFinderItem().getDescription())) {
            arrayList.add(FacilitySection.DESCRIPTION_SECTION);
        }
        return arrayList;
    }

    private final List<String> toursDetailSections(FinderDetailViewModel finderDetailViewModel) {
        ArrayList arrayList = new ArrayList();
        if (finderDetailViewModel.shouldShowTourTimesSection() || finderDetailViewModel.shouldShowTourPriceSection() || finderDetailViewModel.shouldShowAgeSection() || finderDetailViewModel.shouldShowEntertainmentTypeSection()) {
            arrayList.add(FacilitySection.ROW_DETAIL);
        }
        List<Schedule> scheduleTypeForToday = finderDetailViewModel.getScheduleTypeForToday(Schedule.ScheduleType.OPERATING);
        Intrinsics.checkNotNullExpressionValue(scheduleTypeForToday, "getScheduleTypeForToday(...)");
        if (!scheduleTypeForToday.isEmpty()) {
            arrayList.add(FacilitySection.TOUR_TIMES_SECTION);
        }
        List<FacilityFacet> facetByCategory = finderDetailViewModel.getFacetByCategory(FacetCategory.FacetCategoryTypes.PRICE);
        Intrinsics.checkNotNullExpressionValue(facetByCategory, "getFacetByCategory(...)");
        if (!facetByCategory.isEmpty()) {
            arrayList.add(FacilitySection.TOUR_PRICE_SECTION);
        }
        List<FacilityDiscount> facilityDiscounts = finderDetailViewModel.getFacilityDiscounts();
        Intrinsics.checkNotNullExpressionValue(facilityDiscounts, "getFacilityDiscounts(...)");
        if (!facilityDiscounts.isEmpty()) {
            arrayList.add(FacilitySection.DISCOUNTS_SECTION);
        }
        List<FacilityFacet> facetByCategory2 = finderDetailViewModel.getFacetByCategory(FacetCategory.FacetCategoryTypes.AGE);
        Intrinsics.checkNotNullExpressionValue(facetByCategory2, "getFacetByCategory(...)");
        if (!facetByCategory2.isEmpty()) {
            arrayList.add(FacilitySection.AGE_SECTION);
        }
        List<FacilityFacet> facetByCategory3 = finderDetailViewModel.getFacetByCategory(FacetCategory.FacetCategoryTypes.EXPERIENCE_TYPE);
        Intrinsics.checkNotNullExpressionValue(facetByCategory3, "getFacetByCategory(...)");
        if (!facetByCategory3.isEmpty()) {
            arrayList.add(FacilitySection.EXPERIENCE_TYPE_SECTION);
        }
        if (!Strings.isNullOrEmpty(finderDetailViewModel.getFinderItem().getDescription())) {
            arrayList.add(FacilitySection.DESCRIPTION_SECTION);
        }
        return arrayList;
    }

    @Override // com.disney.wdpro.facilityui.fragments.detail.config.DetailScreenConfig
    public List<String> getSections(FinderDetailViewModel detailInfo) {
        List<String> listAttractionsDetailSections;
        Intrinsics.checkNotNullParameter(detailInfo, "detailInfo");
        ArrayList arrayList = new ArrayList();
        arrayList.add(FacilitySection.DSP_BOOKING_TITLE_SECTION);
        if (detailInfo.isShowImportantInfo()) {
            arrayList.add(FacilitySection.IMPORTANT_INFO_SECTION);
        }
        if (detailInfo.shouldShowBusinessHoursAndPricePerSection() && detailInfo.getFinderItem().getFacilityType().getType() != FacilityType.FacilityTypes.ATTRACTIONS && detailInfo.getFinderItem().getFacilityType().getType() != FacilityType.FacilityTypes.ENTERTAINMENT) {
            arrayList.add(FacilitySection.BUSINESS_STATUS_SECTION);
        }
        arrayList.add(FacilitySection.DSP_BOOKING_DISTANCE_NAVIGATION_SECTION);
        if (detailInfo.isFacilityStatusSection()) {
            arrayList.add(FacilitySection.DSP_BOOKING_FACILITY_STATUS_SECTION);
        }
        arrayList.add(FacilitySection.DSP_BOOKING_TIMESLOT_SECTION);
        FacilityType.FacilityTypes type = detailInfo.getFinderItem().getFacilityType().getType();
        switch (type == null ? -1 : WhenMappings.$EnumSwitchMapping$0[type.ordinal()]) {
            case 1:
                listAttractionsDetailSections = attractionsDetailSections(detailInfo);
                break;
            case 2:
                listAttractionsDetailSections = diningDetailSections(detailInfo);
                break;
            case 3:
                listAttractionsDetailSections = entertainmentDetailSections(detailInfo);
                break;
            case 4:
                listAttractionsDetailSections = eventsDetailSections(detailInfo);
                break;
            case 5:
                listAttractionsDetailSections = toursDetailSections(detailInfo);
                break;
            case 6:
                listAttractionsDetailSections = shoppingDetailSections(detailInfo);
                break;
            case 7:
                listAttractionsDetailSections = hotelsDetailSections(detailInfo);
                break;
            case 8:
                listAttractionsDetailSections = spasDetailSections(detailInfo);
                break;
            case 9:
                listAttractionsDetailSections = recreationDetailSections(detailInfo);
                break;
            default:
                listAttractionsDetailSections = defaultDetailSections(detailInfo);
                break;
        }
        CollectionsKt.addAll(arrayList, listAttractionsDetailSections);
        if (detailInfo.shouldShowAccessibilityAndInformation()) {
            arrayList.add(FacilitySection.ACCESSIBILITY_INFO_SECTION);
        }
        return arrayList;
    }
}
