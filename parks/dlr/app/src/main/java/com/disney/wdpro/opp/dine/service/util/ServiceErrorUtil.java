package com.disney.wdpro.opp.dine.service.util;

import com.disney.wdpro.httpclient.h0;
import com.disney.wdpro.httpclient.i0;
import com.disney.wdpro.opp.dine.data.services.util.CollectionUtils;
import com.disney.wdpro.opp.dine.mvvm.menu.adapter.MenuCategoryMessageDA;
import com.disney.wdpro.opp.dine.mvvm.menu.adapter.ZeroMenuProductsMessageDA;
import com.disney.wdpro.opp.dine.service.model.OppErrorCategories;
import com.google.common.base.y;
import com.google.common.collect.n1;
import java.util.List;
import x4.e;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
public final class ServiceErrorUtil {
    private static final List<e<String, Integer>> VN_ERROR_PRIORITY_LIST = n1.l(new e[]{e.a(OppErrorCategories.RECENT_ORDER, 110), e.a(OppErrorCategories.DUPLICATE_ORDER, 105), e.a(OppErrorCategories.MISSING_PARAMETERS, 102), e.a(OppErrorCategories.INVALID_ORDER_PARAMETERS, 106), e.a(OppErrorCategories.SERVICE_ERROR_RETRYABLE, 107), e.a(OppErrorCategories.INVALID_PARAMETERS, 104), e.a(OppErrorCategories.SERVICES_ERROR, 101), e.a(OppErrorCategories.SERVICES_UNAVAILABLE, 108)});
    private static final List<e<String, Integer>> MOO_ERROR_PRIORITY_LIST = n1.l(new e[]{e.a("INSUFFICIENT_COUPONS", Integer.valueOf(ZeroMenuProductsMessageDA.VIEW_TYPE)), e.a("REVERSAL_COUPON_REDEMPTION_FAILED", Integer.valueOf(MenuCategoryMessageDA.VIEW_TYPE)), e.a("REVERSAL_COUPON_REDEMPTION_FAILED_DUPLICATE_ORDER", 1006), e.a("SYSTEM_ERROR", 101), e.a("UNEXPECTED_ERROR", 101), e.a("SYSTEM_UNAVAILABLE", 108), e.a("FIELD_VALIDATION_ERROR", 104), e.a("MAX_BOOKINGS_ARRIVAL_WINDOW_ERROR", 1007), e.a("ARRIVAL_WINDOW_NO_INVENTORY_AVAILABLE", 1008), e.a(OppErrorCategories.ORDER_SUBMISSION_FAILURE, 1010), e.a("UPDATE_ORDER_ARRIVAL_WINDOW_FAILURE", 1009), e.a("GET_SESSION_WITHOUT_PAYMENT_AUTHORIZATION", 1011), e.a("EMPTY_MENU_FOR_GUEST_WITHIN_REGULAR_OPERATING_HOURS", 1012), e.a("SPECIAL_EVENT_AFFILIATION_REQUIRED", 1013)});

    private static h0.a findMatchingErrorInErrorList(h0.a aVar, String str) {
        if (aVar != null && str.equalsIgnoreCase(aVar.getTypeId())) {
            return aVar;
        }
        return null;
    }

    private static e<Integer, h0.a> findMatchingErrorPair(h0.a aVar, List<e<String, Integer>> list) {
        h0.a aVarFindMatchingErrorInErrorList;
        for (e<String, Integer> eVar : list) {
            String str = (String) eVar.a;
            if (!y.b(str) && (aVarFindMatchingErrorInErrorList = findMatchingErrorInErrorList(aVar, str)) != null) {
                return e.a((Integer) eVar.b, aVarFindMatchingErrorInErrorList);
            }
        }
        return null;
    }

    public static int getErrorCodeFromErrorCategory(List<String> list) {
        if (CollectionUtils.isNullOrEmpty(list)) {
            return -1;
        }
        for (e<String, Integer> eVar : VN_ERROR_PRIORITY_LIST) {
            if (list.contains(eVar.a)) {
                Integer num = (Integer) eVar.b;
                if (num == null) {
                    break;
                }
                return num.intValue();
            }
        }
        return -1;
    }

    public static e<Integer, h0.a> getErrorCodeFromMooErrors(List<? extends h0.a> list) {
        if (CollectionUtils.isNullOrEmpty(list)) {
            return e.a(-1, new i0.a());
        }
        h0.a aVar = list.get(0);
        e<Integer, h0.a> eVarFindMatchingErrorPair = findMatchingErrorPair(aVar, VN_ERROR_PRIORITY_LIST);
        if (eVarFindMatchingErrorPair == null) {
            eVarFindMatchingErrorPair = findMatchingErrorPair(aVar, MOO_ERROR_PRIORITY_LIST);
        }
        return eVarFindMatchingErrorPair != null ? eVarFindMatchingErrorPair : e.a(-1, new i0.a());
    }

    public static boolean hasLineItemInventoryError(List<? extends h0.a> list) {
        if (CollectionUtils.isNullOrEmpty(list)) {
            return false;
        }
        for (h0.a aVar : list) {
            if (aVar != null) {
                String typeId = aVar.getTypeId();
                if (!y.b(typeId) && "LINE_ITEM/MENU_ITEM_NO_INVENTORY_ERROR".equalsIgnoreCase(typeId)) {
                    return true;
                }
            }
        }
        return false;
    }

    public static boolean isErrorInList(List<String> list, String str) {
        return !CollectionUtils.isNullOrEmpty(list) && list.contains(str);
    }

    public static boolean isInventoryRelatedSubmitFailure(int i, List<? extends h0.a> list) {
        if (i != 1010) {
            return false;
        }
        return hasLineItemInventoryError(list);
    }
}
