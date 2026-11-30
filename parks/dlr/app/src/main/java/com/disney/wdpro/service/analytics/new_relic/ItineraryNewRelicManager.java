package com.disney.wdpro.service.analytics.new_relic;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.service.business.ItineraryServiceCallSource;
import com.disney.wdpro.service.business.ItineraryType;
import com.disney.wdpro.service.dto.ItineraryDTO;
import com.disney.wdpro.service.model.itinerary.ItineraryItem;
import com.google.common.base.k;
import com.google.common.collect.e0;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
public class ItineraryNewRelicManager {
    static boolean isTestingPurpose;

    public static void recordRetrieveItineraryItems(o oVar, String str, double d, List<ItineraryDTO.ItemDTO> list, e0<ItineraryItem> e0Var, ItineraryServiceCallSource itineraryServiceCallSource) {
        Iterator it = e0Var.y(new k() { // from class: com.disney.wdpro.service.analytics.new_relic.a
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
        NewRelicUtils.addStringToBeTracked(defaultValues, NewRelicUtils.ATTRIBUTE_TOTAL_PLANS, String.valueOf(e0Var.size()));
        NewRelicUtils.addStringToBeTracked(defaultValues, NewRelicUtils.ATTRIBUTE_PROCESS_DURATION, String.valueOf(d));
        NewRelicUtils.addStringToBeTracked(defaultValues, NewRelicUtils.ATTRIBUTE_TOTAL_FRIENDS_AND_FAMILY, String.valueOf(iIntValue));
        NewRelicUtils.addStringToBeTracked(defaultValues, NewRelicUtils.ATTRIBUTE_SOURCE_FUNCTION, itineraryServiceCallSource.getName());
        Map<String, Integer> planTypeSuccess = NewRelicUtils.getPlanTypeSuccess(e0Var);
        Map<String, Integer> planTypeErrors = NewRelicUtils.getPlanTypeErrors(NewRelicUtils.getAllPlanTypes(list), planTypeSuccess);
        for (ItineraryType itineraryType : ItineraryType.values()) {
            String itemType = itineraryType.getItemType();
            NewRelicUtils.addStringToBeTracked(defaultValues, NewRelicUtils.ATTRIBUTE_ENTITY_TYPE, itemType);
            NewRelicUtils.addStringToBeTracked(defaultValues, NewRelicUtils.ATTRIBUTE_FAILED_ENTITIES, planTypeErrors.get(itemType).toString());
            NewRelicUtils.addStringToBeTracked(defaultValues, NewRelicUtils.ATTRIBUTE_SUCCESSFUL_ENTITIES, planTypeSuccess.get(itemType).toString());
            if (!isTestingPurpose) {
                oVar.recordCustomEvent(NewRelicUtils.EVENT_TYPE_MY_PLANS, NewRelicUtils.EVENT_NAME_SERVICE_CALL, defaultValues);
            }
        }
    }

    public static void recordStatusCode(o oVar, String str, int i) {
        HashMap defaultValues = NewRelicUtils.getDefaultValues(str, NewRelicUtils.ACTION_TYPE_SYSTEM_LOG);
        NewRelicUtils.addStringToBeTracked(defaultValues, "statusCode", String.valueOf(i));
        if (isTestingPurpose) {
            return;
        }
        oVar.recordCustomEvent(NewRelicUtils.EVENT_TYPE_MY_PLANS, NewRelicUtils.EVENT_NAME_SERVICE_CALL_RESPONSE_CODE, defaultValues);
    }
}
