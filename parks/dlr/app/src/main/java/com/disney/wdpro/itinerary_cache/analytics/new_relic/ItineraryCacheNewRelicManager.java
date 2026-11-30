package com.disney.wdpro.itinerary_cache.analytics.new_relic;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.service.business.ItineraryServiceCallSource;
import com.disney.wdpro.service.business.ItineraryType;
import com.disney.wdpro.service.model.itinerary.ItineraryItem;
import com.google.common.base.k;
import com.google.common.collect.e0;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
public class ItineraryCacheNewRelicManager {
    static boolean isTestingPurpose;

    public static void recordGetItineraryResponseFromCacheError(o oVar, String str, ItineraryServiceCallSource itineraryServiceCallSource, String str2) {
        HashMap defaultValues = ItineraryCacheNewRelicUtils.getDefaultValues(str, ItineraryCacheNewRelicUtils.ACTION_TYPE_SYSTEM_ERROR);
        ItineraryCacheNewRelicUtils.addStringToBeTracked(defaultValues, ItineraryCacheNewRelicUtils.ATTRIBUTE_SOURCE_FUNCTION, itineraryServiceCallSource.getName());
        ItineraryCacheNewRelicUtils.addStringToBeTracked(defaultValues, ItineraryCacheNewRelicUtils.ATTRIBUTE_CRASH_LOG, str2);
        oVar.recordCustomEvent(ItineraryCacheNewRelicUtils.EVENT_TYPE_MY_PLANS, ItineraryCacheNewRelicUtils.EVENT_NAME_GETTING_ITINERARY_RESPONSE, defaultValues);
    }

    public static void recordGetItineraryResponseFromServiceError(o oVar, String str, ItineraryServiceCallSource itineraryServiceCallSource, String str2) {
        HashMap defaultValues = ItineraryCacheNewRelicUtils.getDefaultValues(str, ItineraryCacheNewRelicUtils.ACTION_TYPE_SYSTEM_ERROR);
        ItineraryCacheNewRelicUtils.addStringToBeTracked(defaultValues, ItineraryCacheNewRelicUtils.ATTRIBUTE_SOURCE_FUNCTION, itineraryServiceCallSource.getName());
        ItineraryCacheNewRelicUtils.addStringToBeTracked(defaultValues, ItineraryCacheNewRelicUtils.ATTRIBUTE_CRASH_LOG, str2);
        oVar.recordCustomEvent(ItineraryCacheNewRelicUtils.EVENT_TYPE_MY_PLANS, ItineraryCacheNewRelicUtils.EVENT_NAME_GETTING_ITINERARY_RESPONSE, defaultValues);
    }

    public static void recordMergeItemsOnCacheError(o oVar, String str, ItineraryServiceCallSource itineraryServiceCallSource, String str2) {
        HashMap defaultValues = ItineraryCacheNewRelicUtils.getDefaultValues(str, ItineraryCacheNewRelicUtils.ACTION_TYPE_SYSTEM_ERROR);
        ItineraryCacheNewRelicUtils.addStringToBeTracked(defaultValues, ItineraryCacheNewRelicUtils.ATTRIBUTE_SOURCE_FUNCTION, itineraryServiceCallSource.getName());
        ItineraryCacheNewRelicUtils.addStringToBeTracked(defaultValues, ItineraryCacheNewRelicUtils.ATTRIBUTE_CRASH_LOG, str2);
        oVar.recordCustomEvent(ItineraryCacheNewRelicUtils.EVENT_TYPE_MY_PLANS, ItineraryCacheNewRelicUtils.EVENT_NAME_UPDATING_MY_PLANS, defaultValues);
    }

    public static void recordMergeOnlyVQItemsInCacheError(o oVar, String str, ItineraryServiceCallSource itineraryServiceCallSource, String str2) {
        HashMap defaultValues = ItineraryCacheNewRelicUtils.getDefaultValues(str, ItineraryCacheNewRelicUtils.ACTION_TYPE_SYSTEM_ERROR);
        ItineraryCacheNewRelicUtils.addStringToBeTracked(defaultValues, ItineraryCacheNewRelicUtils.ATTRIBUTE_SOURCE_FUNCTION, itineraryServiceCallSource.getName());
        ItineraryCacheNewRelicUtils.addStringToBeTracked(defaultValues, ItineraryCacheNewRelicUtils.ATTRIBUTE_CRASH_LOG, str2);
        oVar.recordCustomEvent(ItineraryCacheNewRelicUtils.EVENT_TYPE_MY_PLANS, ItineraryCacheNewRelicUtils.EVENT_NAME_UPDATING_VQ_DATA_ONLY, defaultValues);
    }

    public static void recordRetrieveItineraryItems(o oVar, String str, double d, List<ItineraryItem> list, ItineraryServiceCallSource itineraryServiceCallSource) {
        HashMap defaultValues = ItineraryCacheNewRelicUtils.getDefaultValues(str, ItineraryCacheNewRelicUtils.ACTION_TYPE_SYSTEM_LOG);
        Iterator it = e0.p(list).y(new k() { // from class: com.disney.wdpro.itinerary_cache.analytics.new_relic.a
            public final Object apply(Object obj) {
                ItineraryItem itineraryItem = (ItineraryItem) obj;
                return Integer.valueOf((itineraryItem == null || itineraryItem.getGuests() == null) ? 0 : itineraryItem.getGuests().size());
            }
        }).iterator();
        int iIntValue = 0;
        while (it.hasNext()) {
            iIntValue += ((Integer) it.next()).intValue();
        }
        ItineraryCacheNewRelicUtils.addStringToBeTracked(defaultValues, ItineraryCacheNewRelicUtils.ATTRIBUTE_TOTAL_PLANS_DATABASE, String.valueOf(list.size()));
        ItineraryCacheNewRelicUtils.addStringToBeTracked(defaultValues, ItineraryCacheNewRelicUtils.ATTRIBUTE_PROCESS_DURATION, String.valueOf(d));
        ItineraryCacheNewRelicUtils.addStringToBeTracked(defaultValues, ItineraryCacheNewRelicUtils.ATTRIBUTE_TOTAL_FRIENDS_AND_FAMILY, String.valueOf(iIntValue));
        ItineraryCacheNewRelicUtils.addStringToBeTracked(defaultValues, ItineraryCacheNewRelicUtils.ATTRIBUTE_SOURCE_FUNCTION, itineraryServiceCallSource.getName());
        Map<String, Integer> allPlanTypes = ItineraryCacheNewRelicUtils.getAllPlanTypes(list);
        for (ItineraryType itineraryType : ItineraryType.values()) {
            String itemType = itineraryType.getItemType();
            ItineraryCacheNewRelicUtils.addStringToBeTracked(defaultValues, ItineraryCacheNewRelicUtils.ATTRIBUTE_ENTITY_TYPE, itemType);
            ItineraryCacheNewRelicUtils.addStringToBeTracked(defaultValues, ItineraryCacheNewRelicUtils.ATTRIBUTE_SUCCESSFUL_ENTITIES, allPlanTypes.get(itemType).toString());
            if (!isTestingPurpose) {
                oVar.recordCustomEvent(ItineraryCacheNewRelicUtils.EVENT_TYPE_MY_PLANS, ItineraryCacheNewRelicUtils.EVENT_NAME_SERVICE_CALL, defaultValues);
            }
        }
    }

    public static void recordUpdateItineraryResponseOnCacheError(o oVar, String str, ItineraryServiceCallSource itineraryServiceCallSource, String str2) {
        HashMap defaultValues = ItineraryCacheNewRelicUtils.getDefaultValues(str, ItineraryCacheNewRelicUtils.ACTION_TYPE_SYSTEM_ERROR);
        ItineraryCacheNewRelicUtils.addStringToBeTracked(defaultValues, ItineraryCacheNewRelicUtils.ATTRIBUTE_SOURCE_FUNCTION, itineraryServiceCallSource.getName());
        ItineraryCacheNewRelicUtils.addStringToBeTracked(defaultValues, ItineraryCacheNewRelicUtils.ATTRIBUTE_CRASH_LOG, str2);
        oVar.recordCustomEvent(ItineraryCacheNewRelicUtils.EVENT_TYPE_MY_PLANS, ItineraryCacheNewRelicUtils.EVENT_NAME_UPDATING_ITINERARY_RESPONSE, defaultValues);
    }
}
