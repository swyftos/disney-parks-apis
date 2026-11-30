package com.disney.wdpro.facilityui.fragments.detail;

import com.disney.wdpro.commons.adapter.RecyclerViewType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public class FacilitySection implements RecyclerViewType {
    public static final String ACCESSIBILITY_INFO_SECTION = "accessibility_section";
    public static final String ACTIVITY_ENTRY = "activity_entry";
    public static final String ACTIVITY_TYPE_SECTION = "activity_type_section";
    public static final String AGE_SECTION = "age_section";
    public static final String BUSINESS_STATUS_SECTION = "business_status_section";
    public static final String COUPON_SECTION = "coupon_section";
    public static final String CTA_SECTION = "cta_section";
    public static final String CUISINE_SECTION = "cuisine_section";
    public static final String DESCRIPTION_SECTION = "description_section";
    public static final String DINING_EXP_SECTION = "dining_exp_section";
    public static final String DINING_PLANS = "dining_plans_section";
    public static final String DISCOUNTS_SECTION = "discounts_section";
    public static final String DISNEY_FASTPASS_SERVICE_SECTION = "disney_fastpass_service_section";
    public static final String DISTANCE_NAVIGATION = "distance_navigation";
    public static final String DSP_BOOKING_DISTANCE_NAVIGATION_SECTION = "dsp_booking_distance_navigation_section";
    public static final String DSP_BOOKING_FACILITY_STATUS_SECTION = "dsp_booking_facility_status_section";
    public static final String DSP_BOOKING_TIMESLOT_SECTION = "dsp_booking_timeslot_section";
    public static final String DSP_BOOKING_TITLE_SECTION = "dsp_booking_title_section";
    public static final String ENTERTAINMENT_DURATION_SECTION = "entertainment_duration_section";
    public static final String ENTERTAINMENT_TYPE_SECTION = "entertainment_type_section";
    public static final String EVENTS_DATE_SECTION = "events_date_section";
    public static final String EXPERIENCE_TYPE_SECTION = "experience";
    public static final String HEADER_SECTION = "header_section";
    public static final String HEIGHT_SECTION = "height_section";
    public static final String HOT_FOOD_SECTION = "hot_food_section";
    public static final String HOT_MERCHANDISE_SECTION = "hot_merchandise_section";
    public static final String HOW_TO_GET_FP_SECTION = "how_to_get_fp_section";
    public static final String IMAGE_SECTION = "image_section";
    public static final String IMPORTANT_INFO_SECTION = "important_info_section";
    public static final String MERCHANDISE_SECTION = "merchandise_section";
    public static final String PERFORMANCES_SECTION = "performances_section";
    public static final String POPULAR_FOOD_SECTION = "popular_food_section";
    public static final String PRICE_RANGE_SECTION = "price_range_section";
    public static final String PROMOTION_SECTION = "promotion_section";
    public static final String ROW_DETAIL = "row_detail";
    public static final String SCHEDULE_SECTION = "schedule_section";
    public static final String SHOW_FIND_IT_SECTION = "show_find_it_section";
    public static final String SHOW_MULTI_LOCATION_SECTION = "show_multi_location_section";
    public static final String SHOW_NEARBY_SECTION = "show_nearby_section";
    public static final String SHOW_TIME_SECTION = "show_time_section";
    public static final String STANDBY_PASS_SECTION = "standby_pass_section";
    public static final String THRILL_SECTION = "thrill_section";
    public static final String TITLE_SECTION = "title_section";
    public static final String TOUR_PRICE_SECTION = "tour_price_section";
    public static final String TOUR_TIMES_SECTION = "tour_times_section";
    public static final String TRANSPARENT_SECTION = "transparent_section";
    public static final String WAIT_TIMES_FAST_PASS_RETURN_TIMES_SECTION = "wait_times_fast_pass_return_times_section";
    public static final String WAIT_TIME_AND_CTA_SECTION = "wait_time_and_cta_section";
    public static final String WAIT_TIME_SECTION = "wait_time_section";
    private final String value;

    @Retention(RetentionPolicy.SOURCE)
    public @interface Section {
    }

    public FacilitySection(String str) {
        this.value = str;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && (obj instanceof FacilitySection) && this.value == ((FacilitySection) obj).value;
    }

    public String getValue() {
        return this.value;
    }

    @Override // com.disney.wdpro.commons.adapter.RecyclerViewType
    public int getViewType() {
        return this.value.hashCode();
    }
}
