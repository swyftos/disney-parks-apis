package com.venuenext.vnlocationservice.utils;

import com.venuenext.vnlocationservice.Analytics;
import com.wdpr.ee.ra.rahybrid.util.Constants;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public class Utils {
    public static String buildPropertyValueFromActionParams(String str, JSONObject jSONObject) {
        if (!str.startsWith("action.params.")) {
            return str;
        }
        Object valueFrom = com.venuenext.vncoredata.utils.Utils.JSON.getValueFrom(jSONObject, str.substring(14, str.length()));
        if (valueFrom != null) {
            return valueFrom.toString();
        }
        return null;
    }

    public static String constructAnalyticsActionParamValue(String str, Object obj) {
        return String.format("{\"name\":\"%s\", \"params\":%s}", str, constructAnalyticsParams(obj));
    }

    private static String constructAnalyticsParams(Object obj) {
        StringBuilder sb = new StringBuilder();
        sb.append(Constants.URL_TOKEN_CHARACTER_START);
        if (obj instanceof JSONObject) {
            JSONObject jSONObject = (JSONObject) obj;
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                try {
                    Object obj2 = jSONObject.get(next);
                    if (obj2 instanceof JSONObject) {
                        obj2 = "<dictionary>";
                    } else if (obj2 instanceof JSONArray) {
                        obj2 = "<array>";
                    }
                    String string = obj2 != null ? obj2.toString() : null;
                    if (sb.lastIndexOf("\"") == sb.length() - 1) {
                        sb.append(",");
                    }
                    sb.append(String.format("\"%s\":\"%s\"", next, string));
                } catch (JSONException e) {
                    e.printStackTrace();
                }
            }
        }
        sb.append(Constants.URL_TOKEN_CHARACTER_END);
        return sb.toString();
    }

    /* JADX WARN: Code duplicated, block: B:101:0x01d9  */
    /* JADX WARN: Code duplicated, block: B:103:0x01f1  */
    /* JADX WARN: Code duplicated, block: B:105:0x01fb  */
    /* JADX WARN: Code duplicated, block: B:107:0x0200  */
    /* JADX WARN: Code duplicated, block: B:110:0x0209  */
    /* JADX WARN: Code duplicated, block: B:112:0x0215  */
    /* JADX WARN: Code duplicated, block: B:114:0x021f  */
    /* JADX WARN: Code duplicated, block: B:116:0x0224  */
    /* JADX WARN: Code duplicated, block: B:119:0x022d  */
    /* JADX WARN: Code duplicated, block: B:121:0x0239  */
    /* JADX WARN: Code duplicated, block: B:123:0x0243  */
    /* JADX WARN: Code duplicated, block: B:125:0x0248  */
    /* JADX WARN: Code duplicated, block: B:128:0x0251  */
    /* JADX WARN: Code duplicated, block: B:130:0x025d A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:132:0x0260  */
    /* JADX WARN: Code duplicated, block: B:134:0x026c A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:138:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:73:0x0160  */
    /* JADX WARN: Code duplicated, block: B:75:0x016e  */
    /* JADX WARN: Code duplicated, block: B:77:0x0175  */
    /* JADX WARN: Code duplicated, block: B:80:0x0186  */
    /* JADX WARN: Code duplicated, block: B:82:0x019a  */
    /* JADX WARN: Code duplicated, block: B:84:0x01a1  */
    /* JADX WARN: Code duplicated, block: B:86:0x01a6  */
    /* JADX WARN: Code duplicated, block: B:89:0x01ac  */
    /* JADX WARN: Code duplicated, block: B:91:0x01b8 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:93:0x01bb  */
    /* JADX WARN: Code duplicated, block: B:95:0x01c7 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:97:0x01ca  */
    /* JADX WARN: Code duplicated, block: B:99:0x01d6 A[RETURN] */
    public static String getExternalEventNameFor(String str, Map<String, String> map) {
        String valueForKey;
        String valueForKey2;
        String valueForKey3;
        String valueForKey4;
        String valueForKey5;
        String valueForKey6;
        String valueForKey7;
        String valueForKey8;
        String valueForKey9;
        String valueForKey10;
        String valueForKey11;
        if (com.venuenext.vncoredata.utils.Utils.Str.isEmpty(str)) {
            return null;
        }
        String valueForKey12 = getValueForKey("Category", str);
        String valueForKey13 = getValueForKey("Action_Name", str);
        if (com.venuenext.vncoredata.utils.Utils.Str.isEmpty(valueForKey13)) {
            return null;
        }
        if (valueForKey12 == null) {
            valueForKey12 = com.venuenext.vncoredata.utils.Utils.Str.EMPTY_STRING;
        }
        if (valueForKey12.equals(Analytics.Categories.F_AND_B.getLabel()) || valueForKey13.equals(Analytics.Actions.ADD_TO_CART.getLabel())) {
            valueForKey = getValueForKey("product_type", str);
            valueForKey2 = getValueForKey("service_type", str);
            if (valueForKey != null) {
                map.put("Product_Type", valueForKey);
            }
            if (valueForKey2 != null) {
                map.put("Service_Type", valueForKey2);
            }
            if (valueForKey13.equals(Analytics.Actions.ADD_TO_CART.getLabel())) {
                valueForKey9 = getValueForKey("item_name", str);
                valueForKey10 = getValueForKey("item_uuid", str);
                valueForKey11 = getValueForKey("item_type", str);
                if (valueForKey9 != null) {
                    map.put("Item_Name", valueForKey9);
                }
                if (valueForKey10 != null) {
                    map.put("item_uuid", valueForKey10);
                }
                if (valueForKey11 != null) {
                    return "Adds_an_Item_to_their_Cart";
                }
                map.put("item_type", valueForKey11);
                return "Adds_an_Item_to_their_Cart";
            }
            if (valueForKey13.equals(Analytics.Actions.FM_SELECTION.getLabel())) {
                return "Viewed_an_Order_Menu";
            }
            if (valueForKey13.equals(Analytics.Actions.FOOD_RECOMMENDATION_SELECTIONS.getLabel())) {
                return "Added_a_Recommended_Item";
            }
            if (valueForKey13.equals(Analytics.Actions.FOOD_ORDER_INITIATED.getLabel())) {
                return "Initiated_an_Order";
            }
            if (valueForKey13.equals(Analytics.Actions.FOOD_ORDER_SUBMISSION_EXPRESS.getLabel())) {
                valueForKey7 = getValueForKey("total_price", str);
                valueForKey8 = getValueForKey("item_count", str);
                if (valueForKey7 != null) {
                    map.put("Total_Revenue", valueForKey7);
                }
                if (valueForKey8 != null) {
                    map.put("Total_Items_in_Order", valueForKey8);
                }
                map.put("Order_Type", "Express");
                return "Submitted_an_Order";
            }
            if (valueForKey13.equals(Analytics.Actions.FOOD_ORDER_SUBMISSION_DELIVERY.getLabel())) {
                valueForKey5 = getValueForKey("total_price", str);
                valueForKey6 = getValueForKey("item_count", str);
                if (valueForKey5 != null) {
                    map.put("Total_Revenue", valueForKey5);
                }
                if (valueForKey6 != null) {
                    map.put("Total_Items_in_Order", valueForKey6);
                }
                map.put("Order_Type", "Delivery");
                return "Submitted_an_Order";
            }
            if (valueForKey13.equals(Analytics.Actions.FOOD_ORDER_SUBMISSION_WITHRECOMMENDATION.getLabel())) {
                valueForKey3 = getValueForKey("total_price", str);
                valueForKey4 = getValueForKey("item_count", str);
                if (valueForKey3 != null) {
                    map.put("Total_Revenue", valueForKey3);
                }
                if (valueForKey4 != null) {
                    map.put("Total_Items_in_Order", valueForKey4);
                }
                map.put("Order_Type", "With Recommendation");
                return "Submitted_an_Order";
            }
            if (valueForKey13.equals(Analytics.Actions.FOOD_ORDER_DELIVERY_PROBLEM.getLabel())) {
                return "Reported_an_Ordering_Problem";
            }
            if (valueForKey13.equals(Analytics.Actions.FOOD_ORDER_CANCEL.getLabel())) {
                return "Abandoned_Cart";
            }
        } else {
            Analytics.Actions actions = Analytics.Actions.ITEM_DETAIL;
            if (valueForKey13.equals(actions.getLabel())) {
                valueForKey = getValueForKey("product_type", str);
                valueForKey2 = getValueForKey("service_type", str);
                if (valueForKey != null) {
                    map.put("Product_Type", valueForKey);
                }
                if (valueForKey2 != null) {
                    map.put("Service_Type", valueForKey2);
                }
                if (valueForKey13.equals(Analytics.Actions.ADD_TO_CART.getLabel())) {
                    valueForKey9 = getValueForKey("item_name", str);
                    valueForKey10 = getValueForKey("item_uuid", str);
                    valueForKey11 = getValueForKey("item_type", str);
                    if (valueForKey9 != null) {
                        map.put("Item_Name", valueForKey9);
                    }
                    if (valueForKey10 != null) {
                        map.put("item_uuid", valueForKey10);
                    }
                    if (valueForKey11 != null) {
                        return "Adds_an_Item_to_their_Cart";
                    }
                    map.put("item_type", valueForKey11);
                    return "Adds_an_Item_to_their_Cart";
                }
                if (valueForKey13.equals(Analytics.Actions.FM_SELECTION.getLabel())) {
                    return "Viewed_an_Order_Menu";
                }
                if (valueForKey13.equals(Analytics.Actions.FOOD_RECOMMENDATION_SELECTIONS.getLabel())) {
                    return "Added_a_Recommended_Item";
                }
                if (valueForKey13.equals(Analytics.Actions.FOOD_ORDER_INITIATED.getLabel())) {
                    return "Initiated_an_Order";
                }
                if (valueForKey13.equals(Analytics.Actions.FOOD_ORDER_SUBMISSION_EXPRESS.getLabel())) {
                    valueForKey7 = getValueForKey("total_price", str);
                    valueForKey8 = getValueForKey("item_count", str);
                    if (valueForKey7 != null) {
                        map.put("Total_Revenue", valueForKey7);
                    }
                    if (valueForKey8 != null) {
                        map.put("Total_Items_in_Order", valueForKey8);
                    }
                    map.put("Order_Type", "Express");
                    return "Submitted_an_Order";
                }
                if (valueForKey13.equals(Analytics.Actions.FOOD_ORDER_SUBMISSION_DELIVERY.getLabel())) {
                    valueForKey5 = getValueForKey("total_price", str);
                    valueForKey6 = getValueForKey("item_count", str);
                    if (valueForKey5 != null) {
                        map.put("Total_Revenue", valueForKey5);
                    }
                    if (valueForKey6 != null) {
                        map.put("Total_Items_in_Order", valueForKey6);
                    }
                    map.put("Order_Type", "Delivery");
                    return "Submitted_an_Order";
                }
                if (valueForKey13.equals(Analytics.Actions.FOOD_ORDER_SUBMISSION_WITHRECOMMENDATION.getLabel())) {
                    valueForKey3 = getValueForKey("total_price", str);
                    valueForKey4 = getValueForKey("item_count", str);
                    if (valueForKey3 != null) {
                        map.put("Total_Revenue", valueForKey3);
                    }
                    if (valueForKey4 != null) {
                        map.put("Total_Items_in_Order", valueForKey4);
                    }
                    map.put("Order_Type", "With Recommendation");
                    return "Submitted_an_Order";
                }
                if (valueForKey13.equals(Analytics.Actions.FOOD_ORDER_DELIVERY_PROBLEM.getLabel())) {
                    return "Reported_an_Ordering_Problem";
                }
                if (valueForKey13.equals(Analytics.Actions.FOOD_ORDER_CANCEL.getLabel())) {
                    return "Abandoned_Cart";
                }
            } else if (valueForKey12.equals(Analytics.Categories.MOBILE.getLabel())) {
                if (valueForKey13.equals(actions.getLabel())) {
                    return "Viewed_a_Marketplace_Item";
                }
            } else if (valueForKey12.equals(Analytics.Categories.EXPLORE.getLabel())) {
                if (valueForKey13.equals(Analytics.Actions.EXPLORE_REQUEST.getLabel())) {
                    return "Explored_Venue_Maps";
                }
            } else if (valueForKey12.equals(Analytics.Categories.MARKETPLACE.getLabel())) {
                if (valueForKey13.equals(Analytics.Actions.COUPON_WALLET.getLabel())) {
                    return "Purchased_a_Marketplace_Item";
                }
            } else if (valueForKey12.equals(Analytics.Categories.TICKETS.getLabel())) {
                if (valueForKey13.equals(Analytics.Actions.TICKET_CREATE_ACCOUNT.getLabel()) || valueForKey13.equals(Analytics.Actions.TICKET_LINK_ACCOUNT.getLabel())) {
                    return "Launch_Ticketing_SDK";
                }
                if (valueForKey13.equals(Analytics.Actions.TICKET_TRANSFER_INITIATED.getLabel())) {
                    String valueForKey14 = getValueForKey(Analytics.Properties.TICKET_GAME_COUNT.getLabel(), str);
                    String valueForKey15 = getValueForKey(Analytics.Properties.TICKET_PARKING_COUNT.getLabel(), str);
                    int i = com.venuenext.vncoredata.utils.Utils.Str.isNotEmpty(valueForKey14) ? Integer.parseInt(valueForKey14) : 0;
                    int i2 = com.venuenext.vncoredata.utils.Utils.Str.isNotEmpty(valueForKey15) ? Integer.parseInt(valueForKey15) : 0;
                    if (i > 0) {
                        return "Transferred_Event_Ticket";
                    }
                    if (i2 > 0) {
                        return "Transferred_Parking_Pass";
                    }
                }
            } else if (valueForKey12.equals(Analytics.Categories.FIND_AND_SUBSCRIBE)) {
                if (valueForKey13.equals(Analytics.Actions.FIND_SUBSCRIBE)) {
                    String label = Analytics.Properties.FIND_AND_SUBSCRIBE_RESPONSE_CODE.getLabel();
                    String valueForKey16 = getValueForKey(label, str);
                    String label2 = Analytics.Properties.FIND_AND_SUBSCRIBE_LOCATION_TRIGGER.getLabel();
                    String valueForKey17 = getValueForKey(label2, str);
                    map.put(label, valueForKey16);
                    map.put(label2, valueForKey17);
                    return valueForKey13;
                }
            } else {
                if (valueForKey13.equals(Analytics.Actions.PAGE_VIEW.getLabel())) {
                    map.put("Page_Name", getValueForKey(Analytics.Properties.PAGE_NAME.getLabel(), str));
                    map.put("Previous_Page_Name", getValueForKey(Analytics.Properties.PREVIOUS_PAGE_NAME.getLabel(), str));
                    return valueForKey13;
                }
                if (valueForKey13.equals("Click")) {
                    return processClickAction(valueForKey13, str, map);
                }
            }
        }
        return null;
    }

    public static String getValueForKey(String str, String str2) {
        if (!com.venuenext.vncoredata.utils.Utils.Str.isEmpty(str) && !com.venuenext.vncoredata.utils.Utils.Str.isEmpty(str2)) {
            Iterator it = Arrays.asList(str2.split("\n")).iterator();
            while (it.hasNext()) {
                List listAsList = Arrays.asList(((String) it.next()).split("="));
                if (listAsList != null && !listAsList.isEmpty() && str.equals(listAsList.get(0))) {
                    return ((String) listAsList.get(listAsList.size() - 1)).replaceAll("\"", com.venuenext.vncoredata.utils.Utils.Str.EMPTY_STRING);
                }
            }
        }
        return null;
    }

    private static String processClickAction(String str, String str2, Map<String, String> map) {
        String valueForKey = getValueForKey("Click_Name", str2);
        if (valueForKey.equals("start_ticket_selection")) {
            return processStartTicketSelection(str, str2, map);
        }
        if (valueForKey.equals("dismiss_ticket_selection")) {
            return processDismissTicketSelection(str, str2, map);
        }
        if (valueForKey.equals("start_checkout")) {
            return processStartCheckout(str, str2, map);
        }
        if (valueForKey.equals("complete_checkout")) {
            return processCompleteCheckout(str, str2, map);
        }
        if (valueForKey.equals("dismiss_checkout")) {
            return processDismissCheckout(str, str2, map);
        }
        return null;
    }

    private static String processCompleteCheckout(String str, String str2, Map<String, String> map) {
        String valueForKey = getValueForKey("feature", str2);
        String valueForKey2 = getValueForKey("subfeature", str2);
        String valueForKey3 = getValueForKey("tm_host_id", str2);
        String valueForKey4 = getValueForKey("tm_discovery_id", str2);
        String valueForKey5 = getValueForKey("total_amount", str2);
        String valueForKey6 = getValueForKey("total_quantity", str2);
        String valueForKey7 = getValueForKey("currency", str2);
        if (valueForKey != null) {
            map.put("feature", valueForKey);
        }
        if (valueForKey2 != null) {
            map.put("subfeature", valueForKey2);
        }
        if (valueForKey3 != null) {
            map.put("tm_host_id", valueForKey3);
        }
        if (valueForKey4 != null) {
            map.put("tm_discovery_id", valueForKey4);
        }
        if (valueForKey5 != null) {
            map.put("total_amount", valueForKey5);
        }
        if (valueForKey6 != null) {
            map.put("total_quantity", valueForKey6);
        }
        if (valueForKey7 != null) {
            map.put("currency", valueForKey7);
        }
        return str;
    }

    private static String processDismissCheckout(String str, String str2, Map<String, String> map) {
        String valueForKey = getValueForKey("feature", str2);
        String valueForKey2 = getValueForKey("subfeature", str2);
        String valueForKey3 = getValueForKey("dismiss_reason", str2);
        if (valueForKey != null) {
            map.put("feature", valueForKey);
        }
        if (valueForKey2 != null) {
            map.put("subfeature", valueForKey2);
        }
        if (valueForKey3 != null) {
            map.put("dismiss_reason", valueForKey3);
        }
        return str;
    }

    private static String processDismissTicketSelection(String str, String str2, Map<String, String> map) {
        String valueForKey = getValueForKey("feature", str2);
        String valueForKey2 = getValueForKey("subfeature", str2);
        if (valueForKey != null) {
            map.put("feature", valueForKey);
        }
        if (valueForKey2 != null) {
            map.put("subfeature", valueForKey2);
        }
        return str;
    }

    private static String processStartCheckout(String str, String str2, Map<String, String> map) {
        String valueForKey = getValueForKey("feature", str2);
        String valueForKey2 = getValueForKey("subfeature", str2);
        if (valueForKey != null) {
            map.put("feature", valueForKey);
        }
        if (valueForKey2 != null) {
            map.put("subfeature", valueForKey2);
        }
        return str;
    }

    private static String processStartTicketSelection(String str, String str2, Map<String, String> map) {
        String valueForKey = getValueForKey("feature", str2);
        String valueForKey2 = getValueForKey("subfeature", str2);
        String valueForKey3 = getValueForKey("tm_host_id", str2);
        String valueForKey4 = getValueForKey("tm_discovery_id", str2);
        if (valueForKey != null) {
            map.put("feature", valueForKey);
        }
        if (valueForKey2 != null) {
            map.put("subfeature", valueForKey2);
        }
        if (valueForKey3 != null) {
            map.put("tm_host_id", valueForKey3);
        }
        if (valueForKey4 != null) {
            map.put("tm_discovery_id", valueForKey4);
        }
        return str;
    }
}
