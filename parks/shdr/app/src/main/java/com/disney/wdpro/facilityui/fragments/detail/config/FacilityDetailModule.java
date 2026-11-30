package com.disney.wdpro.facilityui.fragments.detail.config;

import android.content.Context;
import com.disney.wdpro.commons.adapter.DelegateAdapter;
import com.disney.wdpro.commons.monitor.LocationMonitor;
import com.disney.wdpro.facilityui.business.FacilityLocationRule;
import com.disney.wdpro.facilityui.fragments.detail.ActivityEntryAdapter;
import com.disney.wdpro.facilityui.fragments.detail.BusinessStatusDelegateAdapter;
import com.disney.wdpro.facilityui.fragments.detail.DSPBookingDistanceNavigationDelegateAdapter;
import com.disney.wdpro.facilityui.fragments.detail.DSPBookingFacilityStatusDelegateAdapter;
import com.disney.wdpro.facilityui.fragments.detail.DSPBookingTimeslotDelegateAdapter;
import com.disney.wdpro.facilityui.fragments.detail.DSPBookingTitleDelegateAdapter;
import com.disney.wdpro.facilityui.fragments.detail.DiningPlansDelegateAdapter;
import com.disney.wdpro.facilityui.fragments.detail.EntertainmentDurationDelegateAdapter;
import com.disney.wdpro.facilityui.fragments.detail.EventDatesDelegateAdapter;
import com.disney.wdpro.facilityui.fragments.detail.FacilityAccessibilityInfoDelegateAdapter;
import com.disney.wdpro.facilityui.fragments.detail.FacilityCTADelegateAdapter;
import com.disney.wdpro.facilityui.fragments.detail.FacilityDescriptionDelegateAdapter;
import com.disney.wdpro.facilityui.fragments.detail.FacilityDetailCouponAdapter;
import com.disney.wdpro.facilityui.fragments.detail.FacilityDetailDSPTimeSlotDelegateAdapter;
import com.disney.wdpro.facilityui.fragments.detail.FacilityDiscountsDelegateAdapter;
import com.disney.wdpro.facilityui.fragments.detail.FacilityDisneyFastPassServiceDelegateAdapter;
import com.disney.wdpro.facilityui.fragments.detail.FacilityDistanceNavigationDelegateAdapter;
import com.disney.wdpro.facilityui.fragments.detail.FacilityFacetDelegateAdapter;
import com.disney.wdpro.facilityui.fragments.detail.FacilityFacetGroupDelegateAdapter;
import com.disney.wdpro.facilityui.fragments.detail.FacilityFacetHeightDelegateAdapter;
import com.disney.wdpro.facilityui.fragments.detail.FacilityFindInHereDelegateAdapter;
import com.disney.wdpro.facilityui.fragments.detail.FacilityHeaderDelegateAdapter;
import com.disney.wdpro.facilityui.fragments.detail.FacilityHowToGetFPDelegateAdapter;
import com.disney.wdpro.facilityui.fragments.detail.FacilityImageDelegateAdapter;
import com.disney.wdpro.facilityui.fragments.detail.FacilityImportInfoDelegateAdapter;
import com.disney.wdpro.facilityui.fragments.detail.FacilityNearbyDelegateAdapter;
import com.disney.wdpro.facilityui.fragments.detail.FacilityPriceRangeDelegateAdapter;
import com.disney.wdpro.facilityui.fragments.detail.FacilityRowDetailDelegateAdapter;
import com.disney.wdpro.facilityui.fragments.detail.FacilityScheduleDelegateAdapter;
import com.disney.wdpro.facilityui.fragments.detail.FacilitySection;
import com.disney.wdpro.facilityui.fragments.detail.FacilityShowTimeDelegateAdapter;
import com.disney.wdpro.facilityui.fragments.detail.FacilityShowTimesDelegateAdapter;
import com.disney.wdpro.facilityui.fragments.detail.FacilityTitleDelegateAdapter;
import com.disney.wdpro.facilityui.fragments.detail.FacilityWaitTimeAdapter;
import com.disney.wdpro.facilityui.fragments.detail.FacilityWaitTimeAndCTADelegateAdapter;
import com.disney.wdpro.facilityui.fragments.detail.FacilityWaitTimesAndFastPassReturnTimesDelegateAdapter;
import com.disney.wdpro.facilityui.fragments.detail.HotFoodDelegateAdapter;
import com.disney.wdpro.facilityui.fragments.detail.HotMerchandiseDelegateAdapter;
import com.disney.wdpro.facilityui.fragments.detail.MultiLocationDelegateAdapter;
import com.disney.wdpro.facilityui.fragments.detail.PopularFoodDelegateAdapter;
import com.disney.wdpro.facilityui.fragments.detail.PromotionDelegateAdapter;
import com.disney.wdpro.facilityui.fragments.detail.TourPricesDelegateAdapter;
import com.disney.wdpro.facilityui.fragments.detail.TourTimesDelegateAdapter;
import com.disney.wdpro.facilityui.manager.FacilityUIManager;
import com.disney.wdpro.facilityui.model.FacetCategory;
import com.disney.wdpro.facilityui.model.FacilityType;
import com.disney.wdpro.facilityui.model.Property;
import java.util.List;
import javax.inject.Named;
import javax.inject.Singleton;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public class FacilityDetailModule {
    @FacilitySectionKey(FacilitySection.ACCESSIBILITY_INFO_SECTION)
    public DelegateAdapter provideAccessibilityInfoAdapter(FacilityAccessibilityInfoDelegateAdapter facilityAccessibilityInfoDelegateAdapter) {
        return facilityAccessibilityInfoDelegateAdapter;
    }

    @FacilitySectionKey(FacilitySection.ACTIVITY_ENTRY)
    public DelegateAdapter provideActivityEntryAdapter(ActivityEntryAdapter activityEntryAdapter) {
        return activityEntryAdapter;
    }

    @FacilitySectionKey(FacilitySection.ACTIVITY_TYPE_SECTION)
    public DelegateAdapter provideActivityTypeAdapter(@Named("activityType") FacilityFacetDelegateAdapter facilityFacetDelegateAdapter) {
        return facilityFacetDelegateAdapter;
    }

    @FacilitySectionKey(FacilitySection.AGE_SECTION)
    public DelegateAdapter provideAgeAdapter(@Named("age") FacilityFacetDelegateAdapter facilityFacetDelegateAdapter) {
        return facilityFacetDelegateAdapter;
    }

    @FacilityTypeKey(FacilityType.FacilityTypes.ATTRACTIONS)
    public DetailScreenConfig provideAttractionsConfig(AttractionDetailConfig attractionDetailConfig) {
        return attractionDetailConfig;
    }

    @FacilitySectionKey(FacilitySection.BUSINESS_STATUS_SECTION)
    public DelegateAdapter provideBusinessStatusDelegateAdapter(BusinessStatusDelegateAdapter businessStatusDelegateAdapter) {
        return businessStatusDelegateAdapter;
    }

    @FacilitySectionKey(FacilitySection.CTA_SECTION)
    public DelegateAdapter provideCTAAdapter(FacilityCTADelegateAdapter facilityCTADelegateAdapter) {
        return facilityCTADelegateAdapter;
    }

    @FacilitySectionKey(FacilitySection.CUISINE_SECTION)
    public DelegateAdapter provideCuisineAdapter(@Named("cuisine") FacilityFacetDelegateAdapter facilityFacetDelegateAdapter) {
        return facilityFacetDelegateAdapter;
    }

    @FacilityTypeKey(FacilityType.FacilityTypes.DSP_BOOKING)
    public DetailScreenConfig provideDSPBooingConfig(DSPBookingConfig dSPBookingConfig) {
        return dSPBookingConfig;
    }

    @FacilitySectionKey(FacilitySection.DSP_BOOKING_DISTANCE_NAVIGATION_SECTION)
    public DelegateAdapter provideDSPBookingDistanceNavigationDelegateAdapter(DSPBookingDistanceNavigationDelegateAdapter dSPBookingDistanceNavigationDelegateAdapter) {
        return dSPBookingDistanceNavigationDelegateAdapter;
    }

    @FacilitySectionKey(FacilitySection.DSP_BOOKING_FACILITY_STATUS_SECTION)
    public DelegateAdapter provideDSPBookingFacilityStatusDelegateAdapter(DSPBookingFacilityStatusDelegateAdapter dSPBookingFacilityStatusDelegateAdapter) {
        return dSPBookingFacilityStatusDelegateAdapter;
    }

    @FacilitySectionKey(FacilitySection.DSP_BOOKING_TIMESLOT_SECTION)
    public DelegateAdapter provideDSPBookingTimeslotDelegateAdapter(DSPBookingTimeslotDelegateAdapter dSPBookingTimeslotDelegateAdapter) {
        return dSPBookingTimeslotDelegateAdapter;
    }

    @FacilitySectionKey(FacilitySection.DSP_BOOKING_TITLE_SECTION)
    public DelegateAdapter provideDSPBookingTitleDelegateAdapter(DSPBookingTitleDelegateAdapter dSPBookingTitleDelegateAdapter) {
        return dSPBookingTitleDelegateAdapter;
    }

    @FacilitySectionKey(FacilitySection.DESCRIPTION_SECTION)
    public DelegateAdapter provideDescriptionAdapter(FacilityDescriptionDelegateAdapter facilityDescriptionDelegateAdapter) {
        return facilityDescriptionDelegateAdapter;
    }

    @FacilitySectionKey(FacilitySection.ROW_DETAIL)
    public DelegateAdapter provideDetailInfoAdapter(FacilityRowDetailDelegateAdapter facilityRowDetailDelegateAdapter) {
        return facilityRowDetailDelegateAdapter;
    }

    @FacilityTypeKey(FacilityType.FacilityTypes.DINING)
    public DetailScreenConfig provideDiningConfig(DiningDetailConfig diningDetailConfig) {
        return diningDetailConfig;
    }

    @FacilitySectionKey(FacilitySection.DINING_EXP_SECTION)
    public DelegateAdapter provideDiningExpAdapter(FacilityFacetGroupDelegateAdapter facilityFacetGroupDelegateAdapter) {
        return facilityFacetGroupDelegateAdapter;
    }

    @FacilitySectionKey(FacilitySection.DINING_PLANS)
    public DelegateAdapter provideDiningPlansAdapter(DiningPlansDelegateAdapter diningPlansDelegateAdapter) {
        return diningPlansDelegateAdapter;
    }

    @FacilitySectionKey(FacilitySection.DISCOUNTS_SECTION)
    public DelegateAdapter provideDiscountsAdapter(FacilityDiscountsDelegateAdapter facilityDiscountsDelegateAdapter) {
        return facilityDiscountsDelegateAdapter;
    }

    @FacilitySectionKey(FacilitySection.ENTERTAINMENT_DURATION_SECTION)
    public DelegateAdapter provideEntertaimentDurationAdapter(EntertainmentDurationDelegateAdapter entertainmentDurationDelegateAdapter) {
        return entertainmentDurationDelegateAdapter;
    }

    @FacilitySectionKey(FacilitySection.ENTERTAINMENT_TYPE_SECTION)
    public DelegateAdapter provideEntertaimentTypeAdapter(@Named("entertainmentType") FacilityFacetDelegateAdapter facilityFacetDelegateAdapter) {
        return facilityFacetDelegateAdapter;
    }

    @FacilityTypeKey(FacilityType.FacilityTypes.ENTERTAINMENT)
    public DetailScreenConfig provideEntertainmentConfig(EntertainmentDetailConfig entertainmentDetailConfig) {
        return entertainmentDetailConfig;
    }

    @FacilitySectionKey(FacilitySection.EVENTS_DATE_SECTION)
    public DelegateAdapter provideEventDatesAdapter(EventDatesDelegateAdapter eventDatesDelegateAdapter) {
        return eventDatesDelegateAdapter;
    }

    @FacilityTypeKey(FacilityType.FacilityTypes.EVENTS)
    public DetailScreenConfig provideEventsConfig(EventDetailConfig eventDetailConfig) {
        return eventDetailConfig;
    }

    @FacilitySectionKey(FacilitySection.EXPERIENCE_TYPE_SECTION)
    public DelegateAdapter provideExperienceTypeAdapter(@Named("expType") FacilityFacetDelegateAdapter facilityFacetDelegateAdapter) {
        return facilityFacetDelegateAdapter;
    }

    @FacilitySectionKey(FacilitySection.HEIGHT_SECTION)
    public DelegateAdapter provideFacetHeightAdapter(FacilityFacetHeightDelegateAdapter facilityFacetHeightDelegateAdapter) {
        return facilityFacetHeightDelegateAdapter;
    }

    @FacilitySectionKey(FacilitySection.COUPON_SECTION)
    public DelegateAdapter provideFacilityDetailCouponAdapter(FacilityDetailCouponAdapter facilityDetailCouponAdapter) {
        return facilityDetailCouponAdapter;
    }

    @FacilitySectionKey(FacilitySection.STANDBY_PASS_SECTION)
    public DelegateAdapter provideFacilityDetailDSPTimeSlotDelegateAdapter(FacilityDetailDSPTimeSlotDelegateAdapter facilityDetailDSPTimeSlotDelegateAdapter) {
        return facilityDetailDSPTimeSlotDelegateAdapter;
    }

    @FacilitySectionKey(FacilitySection.DISTANCE_NAVIGATION)
    public DelegateAdapter provideFacilityDistanceNavigationDelegateAdapter(FacilityDistanceNavigationDelegateAdapter facilityDistanceNavigationDelegateAdapter) {
        return facilityDistanceNavigationDelegateAdapter;
    }

    @FacilitySectionKey(FacilitySection.SHOW_FIND_IT_SECTION)
    public DelegateAdapter provideFacilityFindInHereDelegateAdapter(FacilityFindInHereDelegateAdapter facilityFindInHereDelegateAdapter) {
        return facilityFindInHereDelegateAdapter;
    }

    @FacilitySectionKey(FacilitySection.HEADER_SECTION)
    public DelegateAdapter provideFacilityHeaderAdapter(FacilityHeaderDelegateAdapter facilityHeaderDelegateAdapter) {
        return facilityHeaderDelegateAdapter;
    }

    @FacilitySectionKey(FacilitySection.IMAGE_SECTION)
    public DelegateAdapter provideFacilityImageAdapter(FacilityImageDelegateAdapter facilityImageDelegateAdapter) {
        return facilityImageDelegateAdapter;
    }

    @FacilitySectionKey(FacilitySection.IMPORTANT_INFO_SECTION)
    public DelegateAdapter provideFacilityImportInfoDelegateAdapter(FacilityImportInfoDelegateAdapter facilityImportInfoDelegateAdapter) {
        return facilityImportInfoDelegateAdapter;
    }

    @Singleton
    FacilityLocationRule provideFacilityLocationRule(List<Property> list) {
        return new FacilityLocationRule(list);
    }

    @FacilitySectionKey(FacilitySection.SHOW_NEARBY_SECTION)
    public DelegateAdapter provideFacilityNearbyDelegateAdapter(FacilityNearbyDelegateAdapter facilityNearbyDelegateAdapter) {
        return facilityNearbyDelegateAdapter;
    }

    @FacilitySectionKey(FacilitySection.SHOW_TIME_SECTION)
    public DelegateAdapter provideFacilityShowTimeDelegateAdapter(FacilityShowTimeDelegateAdapter facilityShowTimeDelegateAdapter) {
        return facilityShowTimeDelegateAdapter;
    }

    @FacilitySectionKey(FacilitySection.TITLE_SECTION)
    public DelegateAdapter provideFacilityTitleAdapter(FacilityTitleDelegateAdapter facilityTitleDelegateAdapter) {
        return facilityTitleDelegateAdapter;
    }

    @FacilitySectionKey(FacilitySection.WAIT_TIME_SECTION)
    public DelegateAdapter provideFacilityWaitTimeAdapter(FacilityWaitTimeAdapter facilityWaitTimeAdapter) {
        return facilityWaitTimeAdapter;
    }

    @FacilitySectionKey(FacilitySection.DISNEY_FASTPASS_SERVICE_SECTION)
    public DelegateAdapter provideFastPassServiceAdapter(FacilityDisneyFastPassServiceDelegateAdapter facilityDisneyFastPassServiceDelegateAdapter) {
        return facilityDisneyFastPassServiceDelegateAdapter;
    }

    @FacilityTypeKey(FacilityType.FacilityTypes.GUEST_SERVICES)
    public DetailScreenConfig provideGuestServicesConfig(GuestServiceDetailConfig guestServiceDetailConfig) {
        return guestServiceDetailConfig;
    }

    @FacilitySectionKey(FacilitySection.HOT_FOOD_SECTION)
    public DelegateAdapter provideHotFoodDelegateAdapter(HotFoodDelegateAdapter hotFoodDelegateAdapter) {
        return hotFoodDelegateAdapter;
    }

    @FacilitySectionKey(FacilitySection.HOT_MERCHANDISE_SECTION)
    public DelegateAdapter provideHotMerchandiseDelegateAdapter(HotMerchandiseDelegateAdapter hotMerchandiseDelegateAdapter) {
        return hotMerchandiseDelegateAdapter;
    }

    @FacilityTypeKey(FacilityType.FacilityTypes.HOTELS)
    public DetailScreenConfig provideHotelsConfig(HotelDetailConfig hotelDetailConfig) {
        return hotelDetailConfig;
    }

    @FacilitySectionKey(FacilitySection.HOW_TO_GET_FP_SECTION)
    public DelegateAdapter provideHowToGetFPAdapter(FacilityHowToGetFPDelegateAdapter facilityHowToGetFPDelegateAdapter) {
        return facilityHowToGetFPDelegateAdapter;
    }

    @FacilitySectionKey(FacilitySection.MERCHANDISE_SECTION)
    public DelegateAdapter provideMerchandiseAdapter(@Named("merchandise") FacilityFacetDelegateAdapter facilityFacetDelegateAdapter) {
        return facilityFacetDelegateAdapter;
    }

    @FacilitySectionKey(FacilitySection.SHOW_MULTI_LOCATION_SECTION)
    public DelegateAdapter provideMultiLocationDelegateAdapter(MultiLocationDelegateAdapter multiLocationDelegateAdapter) {
        return multiLocationDelegateAdapter;
    }

    @FacilityTypeKey(FacilityType.FacilityTypes.PHOTO_PASS)
    public DetailScreenConfig providePhotoPassConfig(PhotoPassDetailConfig photoPassDetailConfig) {
        return photoPassDetailConfig;
    }

    @FacilityTypeKey(FacilityType.FacilityTypes.BEST_SELLER)
    public DetailScreenConfig providePopularDetailConfig(PopularDetailConfig popularDetailConfig, FacilityUIManager facilityUIManager, LocationMonitor locationMonitor) {
        return popularDetailConfig;
    }

    @FacilitySectionKey(FacilitySection.POPULAR_FOOD_SECTION)
    public DelegateAdapter providePopularFoodDelegateAdapter(PopularFoodDelegateAdapter popularFoodDelegateAdapter) {
        return popularFoodDelegateAdapter;
    }

    @FacilitySectionKey(FacilitySection.PRICE_RANGE_SECTION)
    public DelegateAdapter providePriceRangeAdapter(FacilityPriceRangeDelegateAdapter facilityPriceRangeDelegateAdapter) {
        return facilityPriceRangeDelegateAdapter;
    }

    @FacilitySectionKey(FacilitySection.PROMOTION_SECTION)
    public DelegateAdapter providePromotionAdapter(PromotionDelegateAdapter promotionDelegateAdapter) {
        return promotionDelegateAdapter;
    }

    @FacilityTypeKey(FacilityType.FacilityTypes.RECREATION)
    public DetailScreenConfig provideRecreationConfig(RecreationDetailConfig recreationDetailConfig) {
        return recreationDetailConfig;
    }

    @FacilityTypeKey(FacilityType.FacilityTypes.RESTROOMS)
    public DetailScreenConfig provideRestroomsConfig(GuestServiceDetailConfig guestServiceDetailConfig) {
        return guestServiceDetailConfig;
    }

    @FacilitySectionKey(FacilitySection.SCHEDULE_SECTION)
    public DelegateAdapter provideScheduleAdapter(FacilityScheduleDelegateAdapter facilityScheduleDelegateAdapter) {
        return facilityScheduleDelegateAdapter;
    }

    @FacilityTypeKey(FacilityType.FacilityTypes.SHOPPING)
    public DetailScreenConfig provideShoppingConfig(ShopDetailConfig shopDetailConfig) {
        return shopDetailConfig;
    }

    @FacilitySectionKey(FacilitySection.PERFORMANCES_SECTION)
    public DelegateAdapter provideShowTimesAdapter(FacilityShowTimesDelegateAdapter facilityShowTimesDelegateAdapter) {
        return facilityShowTimesDelegateAdapter;
    }

    @FacilityTypeKey(FacilityType.FacilityTypes.SPAS)
    public DetailScreenConfig provideSpasConfig(SpaDetailConfig spaDetailConfig) {
        return spaDetailConfig;
    }

    @FacilitySectionKey(FacilitySection.THRILL_SECTION)
    public DelegateAdapter provideThrillAdapter(@Named("thrill") FacilityFacetDelegateAdapter facilityFacetDelegateAdapter) {
        return facilityFacetDelegateAdapter;
    }

    @FacilitySectionKey(FacilitySection.TOUR_PRICE_SECTION)
    public DelegateAdapter provideTourPricesAdapter(TourPricesDelegateAdapter tourPricesDelegateAdapter) {
        return tourPricesDelegateAdapter;
    }

    @FacilitySectionKey(FacilitySection.TOUR_TIMES_SECTION)
    public DelegateAdapter provideTourTimesAdapter(TourTimesDelegateAdapter tourTimesDelegateAdapter) {
        return tourTimesDelegateAdapter;
    }

    @FacilityTypeKey(FacilityType.FacilityTypes.TOURS)
    public DetailScreenConfig provideToursConfig(TourDetailConfig tourDetailConfig) {
        return tourDetailConfig;
    }

    @FacilitySectionKey(FacilitySection.WAIT_TIME_AND_CTA_SECTION)
    public DelegateAdapter provideWaitTimeAndCTAAdapter(FacilityWaitTimeAndCTADelegateAdapter facilityWaitTimeAndCTADelegateAdapter) {
        return facilityWaitTimeAndCTADelegateAdapter;
    }

    @FacilitySectionKey(FacilitySection.WAIT_TIMES_FAST_PASS_RETURN_TIMES_SECTION)
    public DelegateAdapter provideWaitTimeAndFPAdapter(FacilityWaitTimesAndFastPassReturnTimesDelegateAdapter facilityWaitTimesAndFastPassReturnTimesDelegateAdapter) {
        return facilityWaitTimesAndFastPassReturnTimesDelegateAdapter;
    }

    @Named("age")
    FacilityFacetDelegateAdapter providesAgeFacetAdapter(Context context) {
        return new FacilityFacetDelegateAdapter(context, FacetCategory.FacetCategoryTypes.AGE);
    }

    @Named("cuisine")
    FacilityFacetDelegateAdapter providesCuisineFacetAdapter(Context context) {
        return new FacilityFacetDelegateAdapter(context, FacetCategory.FacetCategoryTypes.CUISINE);
    }

    FacilityFacetGroupDelegateAdapter providesDiningExperienceDelegateAdapter(Context context) {
        return new FacilityFacetGroupDelegateAdapter(context, FacetCategory.FacetCategoryTypes.DINING_EXP);
    }

    @Named("entertainmentType")
    FacilityFacetDelegateAdapter providesEntertainmentFacetAdapter(Context context) {
        return new FacilityFacetDelegateAdapter(context, FacetCategory.FacetCategoryTypes.ENTERTAINMENT_TYPE);
    }

    @Named("expType")
    FacilityFacetDelegateAdapter providesExpTypeFacetAdapter(Context context) {
        return new FacilityFacetDelegateAdapter(context, FacetCategory.FacetCategoryTypes.EXPERIENCE_TYPE);
    }

    @Named("merchandise")
    FacilityFacetDelegateAdapter providesMerchandiseFacetAdapter(Context context) {
        return new FacilityFacetDelegateAdapter(context, FacetCategory.FacetCategoryTypes.MERCHANDISE);
    }

    @Named("thrill")
    FacilityFacetDelegateAdapter providesThrillFacetAdapter(Context context) {
        return new FacilityFacetDelegateAdapter(context, FacetCategory.FacetCategoryTypes.THRILL_LEVEL);
    }

    @Named("activityType")
    FacilityFacetDelegateAdapter providesactivityTypeFacetAdapter(Context context) {
        return new FacilityFacetDelegateAdapter(context, FacetCategory.FacetCategoryTypes.ACTIVITY_TYPE);
    }
}
