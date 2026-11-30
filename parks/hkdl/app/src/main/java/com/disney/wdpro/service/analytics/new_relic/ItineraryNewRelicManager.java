package com.disney.wdpro.service.analytics.new_relic;

import com.disney.wdpro.service.business.ItineraryServiceCallSource;
import com.disney.wdpro.service.business.ItineraryType;
import com.disney.wdpro.service.dto.ItineraryDTO;
import com.disney.wdpro.service.model.itinerary.ItineraryItem;
import com.google.common.base.h;
import com.google.common.collect.x;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import qm.n;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
public class ItineraryNewRelicManager {
    static boolean isTestingPurpose;

    public static void recordRetrieveItineraryItems(n nVar, String str, double d, List<ItineraryDTO.ItemDTO> list, x<ItineraryItem> xVar, ItineraryServiceCallSource itineraryServiceCallSource) {
        Iterator it = xVar.r(new h() { // from class: com.disney.wdpro.service.analytics.new_relic.a
            public final Object apply(Object obj) {
                ItineraryItem itineraryItem = (ItineraryItem) obj;
                return Integer.valueOf((itineraryItem == null || itineraryItem.getGuests() == null) ? 0 : itineraryItem.getGuests().size());
            }
        }).iterator();
        int iIntValue = 0;
        while (it.hasNext()) {
            iIntValue += ((Integer) it.next()).intValue();
        }
        HashMap defaultValues = NewRelicUtils.getDefaultValues(str, NewRelicUtils.ACTION_TYPE_SYSTEM_LOG);
        NewRelicUtils.addStringToBeTracked(defaultValues, NewRelicUtils.ATTRIBUTE_TOTAL_PLANS_SERVICES, String.valueOf(list.size()));
        NewRelicUtils.addStringToBeTracked(defaultValues, NewRelicUtils.ATTRIBUTE_TOTAL_PLANS, String.valueOf(xVar.size()));
        NewRelicUtils.addStringToBeTracked(defaultValues, NewRelicUtils.ATTRIBUTE_PROCESS_DURATION, String.valueOf(d));
        NewRelicUtils.addStringToBeTracked(defaultValues, NewRelicUtils.ATTRIBUTE_TOTAL_FRIENDS_AND_FAMILY, String.valueOf(iIntValue));
        NewRelicUtils.addStringToBeTracked(defaultValues, NewRelicUtils.ATTRIBUTE_SOURCE_FUNCTION, itineraryServiceCallSource.getName());
        Map<String, Integer> planTypeSuccess = NewRelicUtils.getPlanTypeSuccess(xVar);
        Map<String, Integer> planTypeErrors = NewRelicUtils.getPlanTypeErrors(NewRelicUtils.getAllPlanTypes(list), planTypeSuccess);
        for (ItineraryType itineraryType : ItineraryType.values()) {
            String itemType = itineraryType.getItemType();
            NewRelicUtils.addStringToBeTracked(defaultValues, NewRelicUtils.ATTRIBUTE_ENTITY_TYPE, itemType);
            NewRelicUtils.addStringToBeTracked(defaultValues, NewRelicUtils.ATTRIBUTE_FAILED_ENTITIES, planTypeErrors.get(itemType).toString());
            NewRelicUtils.addStringToBeTracked(defaultValues, NewRelicUtils.ATTRIBUTE_SUCCESSFUL_ENTITIES, planTypeSuccess.get(itemType).toString());
            if (!isTestingPurpose) {
                nVar.recordCustomEvent(NewRelicUtils.EVENT_TYPE_MY_PLANS, NewRelicUtils.EVENT_NAME_SERVICE_CALL, defaultValues);
            }
        }
    }

    public static void recordStatusCode(n nVar, String str, int i) {
        HashMap defaultValues = NewRelicUtils.getDefaultValues(str, NewRelicUtils.ACTION_TYPE_SYSTEM_LOG);
        NewRelicUtils.addStringToBeTracked(defaultValues, NewRelicUtils.ATTRIBUTE_STATUS_CODE, String.valueOf(i));
        if (isTestingPurpose) {
            return;
        }
        nVar.recordCustomEvent(NewRelicUtils.EVENT_TYPE_MY_PLANS, NewRelicUtils.EVENT_NAME_SERVICE_CALL_RESPONSE_CODE, defaultValues);
    }
}
