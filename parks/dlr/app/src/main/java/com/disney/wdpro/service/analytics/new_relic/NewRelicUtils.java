package com.disney.wdpro.service.analytics.new_relic;

import com.disney.wdpro.service.business.ItineraryType;
import com.disney.wdpro.service.dto.ItineraryDTO;
import com.disney.wdpro.service.model.itinerary.ItineraryItem;
import com.google.common.base.y;
import com.google.common.collect.e0;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
public final class NewRelicUtils {
    public static final String ACTION_TYPE_SYSTEM_ERROR = "systemError";
    public static final String ACTION_TYPE_SYSTEM_LOG = "systemLog";
    public static final String ACTION_TYPE_SYSTEM_WARNING = "systemWarning";
    public static final String ACTION_TYPE_USER = "systemUser";
    public static final String ATTRIBUTE_ACTION_TYPE = "actionType";
    public static final String ATTRIBUTE_COMPONENT_NAME_VALUE = "component";
    public static final String ATTRIBUTE_COMPONENT_VERSION = "componentVersion";
    public static final String ATTRIBUTE_DESTINATION_CODE = "destinationCode";
    public static final String ATTRIBUTE_ENTITY_TYPE = "entityType";
    public static final String ATTRIBUTE_ENVIRONMENT = "servicesEnvironment";
    public static final String ATTRIBUTE_FACILITY_ID = "facilityId";
    public static final String ATTRIBUTE_FAILED_ENTITIES = "entitiesFailed";
    public static final String ATTRIBUTE_ITINERARY_ID = "itineraryId";
    public static final String ATTRIBUTE_PROCESS_DURATION = "processDuration";
    public static final String ATTRIBUTE_SOURCE_FUNCTION = "sourceFunction";
    public static final String ATTRIBUTE_STATUS_CODE = "statusCode";
    public static final String ATTRIBUTE_SUCCESSFUL_ENTITIES = "entitiesSuccessful";
    public static final String ATTRIBUTE_SWID = "swid";
    public static final String ATTRIBUTE_TOTAL_FRIENDS_AND_FAMILY = "totalFriendsAndFamily";
    public static final String ATTRIBUTE_TOTAL_PLANS = "totalPlans";
    public static final String ATTRIBUTE_TOTAL_PLANS_SERVICES = "totalPlansFromService";
    public static final String COMPONENT_NAME = "bookingServices";
    public static final String EVENT_NAME_SERVICE_CALL = "Itinerary Service Call Completed";
    public static final String EVENT_NAME_SERVICE_CALL_RESPONSE_CODE = "Itinerary Service Response Code";
    public static final String EVENT_TYPE_MY_PLANS = "Mobile_Itinerary";

    public static void addStringToBeTracked(Map<String, Object> map, String str, String str2) {
        if (y.b(str2)) {
            return;
        }
        map.put(str, str2);
    }

    public static void addToMapItems(String str, Map<String, Integer> map) {
        if (map.get(str) != null) {
            map.put(str, Integer.valueOf(map.get(str).intValue() + 1));
        }
    }

    public static Map<String, Integer> getAllPlanTypes(List<ItineraryDTO.ItemDTO> list) {
        Map<String, Integer> defaultPlanTypesMap = getDefaultPlanTypesMap();
        Iterator<ItineraryDTO.ItemDTO> it = list.iterator();
        while (it.hasNext()) {
            addToMapItems(it.next().getType(), defaultPlanTypesMap);
        }
        return defaultPlanTypesMap;
    }

    public static Map<String, Integer> getDefaultPlanTypesMap() {
        HashMap map = new HashMap();
        for (ItineraryType itineraryType : ItineraryType.values()) {
            map.put(itineraryType.getItemType(), 0);
        }
        return map;
    }

    public static HashMap getDefaultValues(String str, String str2) {
        HashMap map = new HashMap();
        addStringToBeTracked(map, ATTRIBUTE_ENVIRONMENT, str);
        addStringToBeTracked(map, ATTRIBUTE_ACTION_TYPE, str2);
        addStringToBeTracked(map, ATTRIBUTE_COMPONENT_VERSION, "8.26.0");
        addStringToBeTracked(map, ATTRIBUTE_COMPONENT_NAME_VALUE, COMPONENT_NAME);
        return map;
    }

    public static Map<String, Integer> getPlanTypeErrors(Map<String, Integer> map, Map<String, Integer> map2) {
        Map<String, Integer> defaultPlanTypesMap = getDefaultPlanTypesMap();
        for (Map.Entry<String, Integer> entry : defaultPlanTypesMap.entrySet()) {
            defaultPlanTypesMap.put(entry.getKey(), Integer.valueOf(map.get(entry.getKey()).intValue() - map2.get(entry.getKey()).intValue()));
        }
        return defaultPlanTypesMap;
    }

    public static Map<String, Integer> getPlanTypeSuccess(e0<ItineraryItem> e0Var) {
        Map<String, Integer> defaultPlanTypesMap = getDefaultPlanTypesMap();
        Iterator it = e0Var.iterator();
        while (it.hasNext()) {
            addToMapItems(((ItineraryItem) it.next()).getType(), defaultPlanTypesMap);
        }
        return defaultPlanTypesMap;
    }
}
