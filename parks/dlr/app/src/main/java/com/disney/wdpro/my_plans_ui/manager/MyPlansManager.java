package com.disney.wdpro.my_plans_ui.manager;

import com.disney.wdpro.commons.t;
import com.disney.wdpro.midichlorian.annotations.UIEvent;
import com.disney.wdpro.service.model.commons.ItineraryResponse;
import com.disney.wdpro.service.model.non_dine_reservable_experience.NDREItem;
import com.disney.wdpro.service.model.resort_dlr.DlrResortItem;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
public interface MyPlansManager {

    public static class EnchantingExtrasEvent extends t {
    }

    public static class MyPlansEvent extends t<ItineraryResponse> {
        private Long startTime;

        public Long getStartTime() {
            return this.startTime;
        }

        public void setStartTime(Long l) {
            this.startTime = l;
        }
    }

    public static class NonStdRedeemCTAEvent extends t<String> {
    }

    public static class OlciCTAEvent extends t<String> {
    }

    public static class OrderFoodCTAEvent extends t {
    }

    public static class PlanFromCacheEvent extends t<NDREItem> {
        private String planId;

        public PlanFromCacheEvent(String str) {
            this.planId = str;
        }

        public String getPlanId() {
            return this.planId;
        }
    }

    public static class StartCheckInCTAEvent extends t<DlrResortItem> {
    }

    public static class StdRedeemCTAEvent extends t<String> {
    }

    @UIEvent
    EnchantingExtrasEvent cancelReservation(String str);

    @UIEvent
    PlanFromCacheEvent getEECPlanFromCache(String str);

    @UIEvent
    NonStdRedeemCTAEvent nonStdRedeemCtaClicked(String str);

    @UIEvent
    OrderFoodCTAEvent orderFoodCtaClicked();

    @UIEvent
    StdRedeemCTAEvent redeemCtaClicked(String str);

    @UIEvent
    MyPlansEvent retrieveMyPlans(boolean z, Long l);

    @UIEvent
    MyPlansEvent retrieveMyPlans(boolean z, String str, Long l);

    @UIEvent
    StartCheckInCTAEvent startCheckInCTAEventClicked(DlrResortItem dlrResortItem);

    @UIEvent
    OlciCTAEvent unlockDoorCTAEventClicked(String str);
}
