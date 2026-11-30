package com.venuenext.vnfmdata.utils;

import android.text.TextUtils;
import android.text.format.DateUtils;
import com.android.volley.k;
import com.android.volley.m;
import com.android.volley.p;
import com.android.volley.toolbox.f;
import com.android.volley.u;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import com.venuenext.vncoredata.data.Environments;
import com.venuenext.vncoredata.data.User;
import com.venuenext.vncoredata.data.http.Http;
import com.venuenext.vncoredata.data.http.OAuth;
import com.venuenext.vncoredata.data.http.OAuthJsonRequest;
import com.venuenext.vncoredata.data.http.Requests;
import com.venuenext.vncoredata.utils.VenueNextLog;
import com.venuenext.vnfmdata.data.Menu;
import com.venuenext.vnfmdata.data.NutritionData;
import com.venuenext.vnfmdata.data.Order;
import com.venuenext.vnfmdata.data.Product;
import com.venuenext.vnfmdata.data.ProductGroup;
import com.venuenext.vnfmdata.data.Stand;
import com.venuenext.vnlocationservice.Analytics;
import com.venuenext.vnlocationservice.stadium.Seat;
import com.venuenext.vnlocationservice.stadium.Stadium;
import com.wdpr.ee.ra.rahybrid.util.Constants;
import java.io.Serializable;
import java.io.UnsupportedEncodingException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public class Utils {

    public static class LogAnalytics {
        private static Analytics.Categories getCategoryByProductType(int i) {
            if (i != 1 && i == 2) {
                return Analytics.Categories.MERCHANDISE;
            }
            return Analytics.Categories.F_AND_B;
        }

        public static void orderCancelled() {
            Analytics.getInstance().send(Analytics.Categories.F_AND_B, Analytics.Actions.FOOD_ORDER_CANCEL, (Analytics.Property[]) null);
        }

        public static void orderInitiated(Stand stand) {
            Analytics.getInstance().send(getCategoryByProductType(stand.getProductType()), Analytics.Actions.FOOD_ORDER_INITIATED, new Analytics.Property[]{new Analytics.Property(Analytics.Properties.FOOD_STAND_GUID, stand.getStandUuid())});
        }

        public static void orderSubmission(Order order, int i) {
            if (order.getOrderUuid() != null) {
                Analytics.Categories categoryByProductType = getCategoryByProductType(order.getProductType());
                if (order.getVendorType() == 2) {
                    Analytics.getInstance().send(categoryByProductType, Analytics.Actions.FOOD_ORDER_SUBMISSION_DELIVERY, new Analytics.Property[]{new Analytics.Property(Analytics.Properties.FOOD_STAND_GUID, order.getStandUuid()), new Analytics.Property(Analytics.Properties.FOOD_ORDER_GUID, order.getOrderUuid()), new Analytics.Property(Analytics.Properties.FOOD_RETURN_CODE, i), new Analytics.Property(Analytics.Properties.FOOD_SEAT, order.getSeat() != null ? order.getSeat().toShortString() : null), new Analytics.Property(Analytics.Properties.FOOD_DELIVERY_ESTIMATE, 10), new Analytics.Property(Analytics.Properties.PRODUCT_TYPE, Product.Type.toString(order.getProductType()))});
                } else {
                    Analytics.getInstance().send(categoryByProductType, Analytics.Actions.FOOD_ORDER_SUBMISSION_EXPRESS, new Analytics.Property[]{new Analytics.Property(Analytics.Properties.FOOD_STAND_GUID, order.getStandUuid()), new Analytics.Property(Analytics.Properties.FOOD_ORDER_GUID, order.getOrderUuid()), new Analytics.Property(Analytics.Properties.FOOD_RETURN_CODE, i), new Analytics.Property(Analytics.Properties.FOOD_TOTAL_PRICE, order.getTotalPrice()), new Analytics.Property(Analytics.Properties.FOOD_ITEM_COUNT, order.getItems().size()), new Analytics.Property(Analytics.Properties.PRODUCT_TYPE, Product.Type.toString(order.getProductType()))});
                }
            }
        }

        public static void orderSubmissionFailed(Stand stand, int i) {
            Analytics.Categories categoryByProductType = getCategoryByProductType(stand.getProductType());
            if (stand.getServiceType() == 2) {
                Seat seat = Stadium.getInstance().getSeat();
                Analytics.getInstance().send(categoryByProductType, Analytics.Actions.FOOD_ORDER_SUBMISSION_DELIVERY, new Analytics.Property[]{new Analytics.Property(Analytics.Properties.FOOD_STAND_GUID, stand.getStandUuid()), new Analytics.Property(Analytics.Properties.FOOD_ORDER_GUID, (String) null), new Analytics.Property(Analytics.Properties.FOOD_RETURN_CODE, i), new Analytics.Property(Analytics.Properties.FOOD_SEAT, seat != null ? seat.toShortString() : null), new Analytics.Property(Analytics.Properties.FOOD_DELIVERY_ESTIMATE, 10), new Analytics.Property(Analytics.Properties.PRODUCT_TYPE, Product.Type.toString(stand.getProductType()))});
            } else {
                Analytics.getInstance().send(categoryByProductType, Analytics.Actions.FOOD_ORDER_SUBMISSION_DELIVERY, new Analytics.Property[]{new Analytics.Property(Analytics.Properties.FOOD_STAND_GUID, stand.getStandUuid()), new Analytics.Property(Analytics.Properties.FOOD_ORDER_GUID, (String) null), new Analytics.Property(Analytics.Properties.FOOD_RETURN_CODE, i), new Analytics.Property(Analytics.Properties.PRODUCT_TYPE, Product.Type.toString(stand.getProductType()))});
            }
            Analytics.getInstance().send(categoryByProductType, Analytics.Actions.FOOD_ORDER_DELIVERY_PROBLEM, (Analytics.Property[]) null);
        }

        public static void orderWithRecommendation(String str, String str2) {
            Analytics.getInstance().send(Analytics.Categories.F_AND_B, Analytics.Actions.FOOD_ORDER_SUBMISSION_WITHRECOMMENDATION, new Analytics.Property[]{new Analytics.Property(Analytics.Properties.ORDER_UUID, str), new Analytics.Property(Analytics.Properties.FOOD_REQUEST_ID, str2)});
        }

        public static void recommendationSelections(int i, List<String> list, String str) {
            Analytics.Properties properties;
            Analytics.Properties properties2;
            Analytics.Actions actions;
            String strJoin = (list == null || list.size() <= 0) ? com.venuenext.vncoredata.utils.Utils.Str.EMPTY_STRING : TextUtils.join(",", list);
            Analytics.Categories categoryByProductType = getCategoryByProductType(i);
            if (i == 1) {
                properties = Analytics.Properties.FOOD_SELECTION_UUIDS;
                properties2 = Analytics.Properties.FOOD_REQUEST_ID;
                actions = Analytics.Actions.FOOD_RECOMMENDATION_SELECTIONS;
            } else {
                properties = Analytics.Properties.MERCHANDISE_SELECTION_UUIDS;
                properties2 = Analytics.Properties.MERCHANDISE_REQUEST_ID;
                actions = Analytics.Actions.MERCHANDISE_RECOMMENDATION_SELECTIONS;
            }
            Analytics.getInstance().send(categoryByProductType, actions, new Analytics.Property[]{new Analytics.Property(properties, strJoin), new Analytics.Property(properties2, str)});
        }
    }

    public static class Modifiers {
        public static boolean primaryPrice(int i, int i2) {
            return i <= 0 || i > i2;
        }
    }

    public static class NutritionUtils {
        public static Map<String, Object> buildNutritionValues(boolean z, NutritionData nutritionData, String str) {
            NutritionData.NutritionDetail.List list;
            HashMap map = new HashMap();
            map.put("product_group.nutrition.available", String.valueOf(z));
            HashMap map2 = new HashMap();
            ArrayList arrayList = new ArrayList();
            if (nutritionData != null && (list = nutritionData.nutritionDetails) != null) {
                for (NutritionData.NutritionDetail nutritionDetail : list) {
                    HashMap map3 = new HashMap();
                    map3.put("nutrition.display_name", nutritionDetail.displayName);
                    map3.put("nutrition.display_value", nutritionDetail.displayValue);
                    arrayList.add(map3);
                }
            }
            JSONObject jSONObject = new JSONObject();
            JSONObject jSONObject2 = new JSONObject();
            try {
                jSONObject.put("content", arrayList);
                map2.put("nutrition_list", jSONObject);
                jSONObject2.put("content", map2);
            } catch (JSONException e) {
                e.printStackTrace();
            }
            map.put(str, jSONObject2);
            map.put(str + ".progress.active", "0");
            return map;
        }
    }

    @Instrumented
    public static class Recommendations {

        public static class RecommendationsListener {
            public void onResult(SuggestionResponse suggestionResponse) {
            }
        }

        public static class RecommendationsRequest extends OAuthJsonRequest<SuggestionResponse> {
            public RecommendationsRequest(int i, String str, String str2, OAuth oAuth, p.b<SuggestionResponse> bVar) {
                super(i, str, str2, oAuth, bVar, null);
            }

            public void deliverError(u uVar) {
                String message;
                int i;
                k kVar = uVar.a;
                if (kVar != null) {
                    i = kVar.a;
                    try {
                        message = OAuthJsonRequest.parseResponseString(kVar);
                    } catch (UnsupportedEncodingException e) {
                        message = e.getMessage();
                    }
                } else {
                    message = uVar.getMessage();
                    i = 1000;
                }
                deliverResponse(new SuggestionResponse(i, message, null, uVar));
            }

            protected p<SuggestionResponse> parseNetworkResponse(k kVar) {
                try {
                    String responseString = OAuthJsonRequest.parseResponseString(kVar);
                    return p.c(new SuggestionResponse(kVar.a, responseString, new Suggestion(new JSONObject(responseString)), null), f.c(kVar));
                } catch (UnsupportedEncodingException e) {
                    return p.a(new m(e));
                } catch (JSONException e2) {
                    return p.a(new m(e2));
                }
            }
        }

        public static class Suggestion implements Serializable {
            private List<String> itemNames;
            private List<String> items;
            private String message;
            private String requestId;
            private int status;

            public Suggestion(JSONObject jSONObject) {
                if (jSONObject != null) {
                    this.message = com.venuenext.vncoredata.utils.Utils.JSON.optString(jSONObject, "message", null);
                    this.requestId = com.venuenext.vncoredata.utils.Utils.JSON.optString(jSONObject, "request_id", null);
                    this.status = com.venuenext.vncoredata.utils.Utils.JSON.optInt(jSONObject, "status", 0);
                    JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("items");
                    if (jSONArrayOptJSONArray != null) {
                        this.items = com.venuenext.vncoredata.utils.Utils.JSON.optList(jSONArrayOptJSONArray);
                    }
                    JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray("item_names");
                    if (jSONArrayOptJSONArray2 != null) {
                        this.itemNames = com.venuenext.vncoredata.utils.Utils.JSON.optList(jSONArrayOptJSONArray2);
                    }
                }
            }

            public List<String> getItemNames() {
                return this.itemNames;
            }

            public List<String> getItems() {
                return this.items;
            }

            public String getMessage() {
                return this.message;
            }

            public String getRequestId() {
                return this.requestId;
            }

            public int getStatus() {
                return this.status;
            }
        }

        public static class SuggestionResponse {
            protected Exception errorException;
            protected int m_ResponseCode;
            protected String m_ResponseString;
            protected Suggestion suggestion;

            public SuggestionResponse(int i, String str, Suggestion suggestion, Exception exc) {
                this.m_ResponseCode = i;
                this.m_ResponseString = str;
                this.suggestion = suggestion;
                this.errorException = exc;
            }

            public Exception getErrorException() {
                return this.errorException;
            }

            public int getResponseCode() {
                return this.m_ResponseCode;
            }

            public String getResponseString() {
                return this.m_ResponseString;
            }

            public Suggestion getSuggestion() {
                return this.suggestion;
            }
        }

        public static ProductGroup.List getProductGroups(Suggestion suggestion, Menu menu) {
            if (suggestion == null || suggestion.getItems() == null || suggestion.getItems().size() == 0) {
                return null;
            }
            return menu.getProductGroups(suggestion.getItems());
        }

        private static Suggestion getTestData() {
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("message", "This is a message");
                jSONObject.put("request_id", "1234");
                jSONObject.put("status", 1);
                JSONArray jSONArray = new JSONArray();
                jSONArray.put("ea69af04-bb80-4b9b-8802-11b523094b46");
                jSONArray.put("3082ba33-0c4d-4079-9829-8e579be3da0e");
                jSONObject.put("items", jSONArray);
                return new Suggestion(jSONObject);
            } catch (JSONException e) {
                e.printStackTrace();
                return null;
            }
        }

        public static void loadRecommendations(JSONObject jSONObject, final RecommendationsListener recommendationsListener) {
            Requests.getInstance().getQueue().add(new RecommendationsRequest(1, String.format("%sv3/orders/suggest", Environments.getInstance().getEnvironment().getStadiumHost()), jSONObject != null ? JSONObjectInstrumentation.toString(jSONObject) : null, User.getInstance().getUserAuthProvider(), new p.b<SuggestionResponse>() { // from class: com.venuenext.vnfmdata.utils.Utils.Recommendations.1
                public void onResponse(SuggestionResponse suggestionResponse) {
                    recommendationsListener.onResult(suggestionResponse);
                }
            }));
        }

        public static void logOrderWithRecommendation(Order order, String str) {
            Analytics.getInstance().send(Analytics.Categories.F_AND_B, Analytics.Actions.FOOD_ORDER_SUBMISSION_WITHRECOMMENDATION, new Analytics.Property[]{new Analytics.Property(Analytics.Properties.ORDER_UUID, order.getOrderUuid()), new Analytics.Property(Analytics.Properties.FOOD_REQUEST_ID, str), new Analytics.Property(Analytics.Properties.PRODUCT_TYPE, Product.Type.toString(order.getProductType()))});
        }

        public static void logRecommendationAnalytics(int i, List<String> list, String str) {
            String strJoin = (list == null || list.size() <= 0) ? com.venuenext.vncoredata.utils.Utils.Str.EMPTY_STRING : TextUtils.join(",", list);
            if (i == 2) {
                Analytics.getInstance().send(Analytics.Categories.MERCHANDISE, Analytics.Actions.MERCHANDISE_RECOMMENDATION_SELECTIONS, new Analytics.Property[]{new Analytics.Property(Analytics.Properties.MERCHANDISE_SELECTION_UUIDS, strJoin), new Analytics.Property(Analytics.Properties.MERCHANDISE_REQUEST_ID, str)});
            } else {
                Analytics.getInstance().send(Analytics.Categories.F_AND_B, Analytics.Actions.FOOD_RECOMMENDATION_SELECTIONS, new Analytics.Property[]{new Analytics.Property(Analytics.Properties.FOOD_SELECTION_UUIDS, strJoin), new Analytics.Property(Analytics.Properties.FOOD_REQUEST_ID, str)});
            }
        }
    }

    public static class TimeSlots {

        public static class Slots extends HashMap<String, SlotsList> {
            public Slots(Http.ObjectQueryResponse objectQueryResponse) {
                if (objectQueryResponse != null) {
                    objectQueryResponse.toString();
                    JSONObject object = objectQueryResponse.getObject();
                    if (object != null) {
                        Iterator<String> itKeys = object.keys();
                        while (itKeys.hasNext()) {
                            String next = itKeys.next();
                            try {
                                put(next, new SlotsList(object.getJSONArray(next)));
                            } catch (JSONException e) {
                                e.printStackTrace();
                            }
                        }
                    }
                }
            }

            private SlotsList getOnlyFutureSlots(Date date, Menu menu, SlotsList slotsList) {
                if (slotsList == null) {
                    return null;
                }
                Calendar calendar = Calendar.getInstance();
                calendar.setTimeInMillis(date.getTime());
                calendar.get(11);
                calendar.get(12);
                SlotsList slotsList2 = new SlotsList();
                for (TimeSlot timeSlot : slotsList) {
                    timeSlot.getSlotInMillis();
                    matchMenuTimeInterval(menu, timeSlot);
                    boolean zContains = timeSlot.getStandMenuUuids() != null ? timeSlot.getStandMenuUuids().contains(menu.getStandMenuUuid()) : false;
                    VenueNextLog.d(this, "MatchSlot : result=true");
                    if (zContains) {
                        slotsList2.add(timeSlot);
                    }
                }
                Collections.sort(slotsList2);
                return slotsList2;
            }

            private boolean matchMenuTimeInterval(Menu menu, TimeSlot timeSlot) {
                if (menu != null && timeSlot != null && menu.getStartTime() != null && menu.getEndTime() != null) {
                    SimpleDateFormat simpleDateFormat = new SimpleDateFormat("hh:mm");
                    try {
                        Date date = timeSlot.getDate();
                        Date date2 = simpleDateFormat.parse(menu.getStartTime());
                        Date date3 = simpleDateFormat.parse(menu.getEndTime());
                        if (date2 != null && date3 != null && date != null) {
                            VenueNextLog.d(this, "MatchSlot : slot=" + date.toString() + " start=" + date2.toString() + " end=" + date3.toString());
                            return date.getTime() < date3.getTime() && date.getTime() > date2.getTime();
                        }
                    } catch (ParseException e) {
                        e.printStackTrace();
                    }
                }
                return false;
            }

            public SlotsList getForDate(Date date, Menu menu) {
                if (date == null || size() <= 0) {
                    return null;
                }
                SlotsList slotsList = get(new SimpleDateFormat(com.venuenext.vncoredata.utils.Utils.DateTime.DATE_FORMAT_2).format(Long.valueOf(date.getTime())));
                return DateUtils.isToday(date.getTime()) ? getOnlyFutureSlots(date, menu, slotsList) : slotsList;
            }
        }

        public static class SlotsList extends ArrayList<TimeSlot> implements Serializable {
            public SlotsList() {
            }

            public SlotsList(JSONArray jSONArray) {
                if (jSONArray == null || jSONArray.length() <= 0) {
                    return;
                }
                for (int i = 0; i < jSONArray.length(); i++) {
                    try {
                        add(new TimeSlot(jSONArray.getJSONObject(i)));
                    } catch (JSONException e) {
                        e.printStackTrace();
                    }
                }
            }
        }

        public static class TimeSlot implements Comparable<TimeSlot>, Serializable {
            private JSONObject mData;
            private List m_StandMenuUuids;
            private String slot;
            private String slotType;

            public TimeSlot(JSONObject jSONObject) {
                this.mData = jSONObject;
                JSONArray jSONArray = null;
                String strOptString = com.venuenext.vncoredata.utils.Utils.JSON.optString(jSONObject, "slot", null);
                setSlot(strOptString);
                setSlotType(strOptString);
                if (jSONObject != null) {
                    try {
                        jSONArray = jSONObject.getJSONArray("stand_menu_uuids");
                    } catch (JSONException e) {
                        e.printStackTrace();
                        return;
                    }
                }
                this.m_StandMenuUuids = com.venuenext.vncoredata.utils.Utils.JSON.optList(jSONArray);
            }

            /* JADX INFO: Access modifiers changed from: private */
            public Date getDate() {
                SimpleDateFormat simpleDateFormat = new SimpleDateFormat(com.venuenext.vncoredata.utils.Utils.DateTime.TIME_FORMAT);
                try {
                    if (getSlot() != null) {
                        return simpleDateFormat.parse(getSlot());
                    }
                    return null;
                } catch (ParseException e) {
                    e.printStackTrace();
                    return null;
                }
            }

            private void setSlot(String str) {
                try {
                    this.slot = str.split(Constants.SINGLE_SPACE)[0];
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }

            private void setSlotType(String str) {
                try {
                    this.slotType = str.split(Constants.SINGLE_SPACE)[1];
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }

            public boolean equals(Object obj) {
                return (obj instanceof TimeSlot) && ((TimeSlot) obj).getDate().equals(getDate());
            }

            public JSONObject getData() {
                return this.mData;
            }

            public String getSlot() {
                return String.format("%s %s", this.slot, this.slotType);
            }

            public long getSlotInMillis() {
                String str = this.slot;
                if (str != null && this.slotType != null) {
                    try {
                        String[] strArrSplit = str.split(":");
                        long j = Integer.parseInt(strArrSplit[0]);
                        if (this.slotType.equals("PM") && j < 12) {
                            j += 12;
                        }
                        return (j * 3600000) + (((long) Integer.parseInt(strArrSplit[1])) * 60000);
                    } catch (Exception unused) {
                    }
                }
                return 0L;
            }

            public String getSlotType() {
                return this.slotType;
            }

            public List getStandMenuUuids() {
                return this.m_StandMenuUuids;
            }

            @Override // java.lang.Comparable
            public int compareTo(TimeSlot timeSlot) {
                String str = this.slotType;
                if (str.equals(timeSlot.slotType)) {
                    return Long.valueOf(getSlotInMillis()).compareTo(Long.valueOf(timeSlot.getSlotInMillis()));
                }
                return str.equals("AM") ? -1 : 1;
            }
        }

        public static class TimeSlotListener {
            public void onResult(Slots slots) {
            }
        }

        public static void loadTimeSlots(String str, final TimeSlotListener timeSlotListener) {
            Requests.getInstance().getQueue().add(new Http.JsonRequest(String.format("%sv2/stands/%s/availability", Environments.getInstance().getEnvironment().getStadiumHost(), str), User.getInstance().getUserAuthProvider(), new p.b<Http.ObjectQueryResponse>() { // from class: com.venuenext.vnfmdata.utils.Utils.TimeSlots.1
                public void onResponse(Http.ObjectQueryResponse objectQueryResponse) {
                    if (objectQueryResponse != null) {
                        timeSlotListener.onResult(new Slots(objectQueryResponse));
                    }
                }
            }));
        }
    }
}
