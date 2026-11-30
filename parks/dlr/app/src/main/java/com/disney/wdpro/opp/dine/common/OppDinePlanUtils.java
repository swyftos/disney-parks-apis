package com.disney.wdpro.opp.dine.common;

import com.disney.wdpro.opp.dine.data.services.order.model.Facility;
import com.disney.wdpro.opp.dine.data.services.order.model.FacilityCoupon;
import com.disney.wdpro.opp.dine.data.services.order.moo.model.CouponDetail;
import com.disney.wdpro.opp.dine.data.services.order.moo.model.DinePlan;
import com.disney.wdpro.opp.dine.data.services.util.CollectionUtils;
import com.google.common.base.t;
import com.google.common.base.y;
import com.google.common.collect.e0;
import java.util.List;
import java.util.Locale;

/* JADX INFO: loaded from: dlr-dex\classes15.dex */
public class OppDinePlanUtils {
    private static final int SINGLE_COUPON_COST = 1;

    private OppDinePlanUtils() {
    }

    public static String generateCouponKey(String str, int i) {
        return String.format(Locale.US, "%s%d", str, Integer.valueOf(i));
    }

    public static DinePlanBannerStatus getDinePlanBannerStatus(OppSession oppSession) {
        DinePlanStatus dinePlanStatus = oppSession.getDinePlanStatus();
        int dinePlanGuestStatus = dinePlanStatus.getDinePlanGuestStatus();
        int dinePlanFacilityStatus = dinePlanStatus.getDinePlanFacilityStatus();
        if (dinePlanGuestStatus == 0 || dinePlanGuestStatus == 1) {
            return DinePlanBannerStatus.NO_DINE_PLAN;
        }
        if (dinePlanGuestStatus == 2) {
            return DinePlanBannerStatus.ZERO_BALANCE;
        }
        if (dinePlanGuestStatus == 3) {
            return DinePlanBannerStatus.DENIED;
        }
        if (dinePlanGuestStatus == 5) {
            return DinePlanBannerStatus.MULTIPLE_RESERVATIONS;
        }
        return dinePlanFacilityStatus == 1 ? DinePlanBannerStatus.DOUBLE_ENTITLEMENT : DinePlanBannerStatus.ACCEPTED;
    }

    public static int getDinePlanCouponType(String str) {
        if (y.b(str)) {
            return -1;
        }
        str.getClass();
        switch (str) {
            case "DA":
            case "DC":
            case "DP":
            case "QA":
            case "QC":
            case "QS":
            case "TA":
            case "TC":
                return 1;
            case "RM":
                return 3;
            case "SN":
                return 2;
            default:
                return -1;
        }
    }

    public static int getDinePlanFacilityStatus(Facility facility) {
        return isDoubleEntitlementFacility(facility) ? 1 : 0;
    }

    public static int getDinePlanGuestStatus(DinePlan dinePlan, Facility facility) {
        if (dinePlan == null || facility == null) {
            return 0;
        }
        if (CollectionUtils.isNullOrEmpty(dinePlan.getCouponDetails())) {
            return 1;
        }
        if (dinePlan.getAvailableCoupons() == 0) {
            return 2;
        }
        if (isDinePlanAcceptedInFacility(facility, dinePlan)) {
            return dinePlan.hasMultipleReservations() ? 5 : 4;
        }
        return 3;
    }

    private static boolean isDinePlanAcceptedInFacility(Facility facility, DinePlan dinePlan) {
        List<FacilityCoupon> facilityCoupons = facility.getFacilityCoupons();
        List<CouponDetail> couponDetails = dinePlan.getCouponDetails();
        if (CollectionUtils.isNullOrEmpty(facilityCoupons)) {
            return false;
        }
        for (CouponDetail couponDetail : couponDetails) {
            for (FacilityCoupon facilityCoupon : facilityCoupons) {
                String couponCode = facilityCoupon.getCouponCode();
                if (!y.b(couponCode) && couponCode.equals(couponDetail.getCouponCode()) && facilityCoupon.getYear() == couponDetail.getCouponYear()) {
                    return true;
                }
            }
        }
        return false;
    }

    private static boolean isDoubleEntitlementFacility(Facility facility) {
        List facilityCoupons = facility.getFacilityCoupons();
        return !CollectionUtils.isNullOrEmpty(facilityCoupons) && e0.p(facilityCoupons).o(new t<FacilityCoupon>() { // from class: com.disney.wdpro.opp.dine.util.OppDinePlanUtils.1
            public boolean apply(FacilityCoupon facilityCoupon) {
                return facilityCoupon != null && facilityCoupon.getEntitlementCost() > 1;
            }
        }).d();
    }
}
