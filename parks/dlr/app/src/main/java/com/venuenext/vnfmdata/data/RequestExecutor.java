package com.venuenext.vnfmdata.data;

import android.content.Context;
import android.text.TextUtils;
import com.android.volley.k;
import com.android.volley.m;
import com.android.volley.n;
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
import com.venuenext.vncoredata.utils.Utils;
import com.venuenext.vncoredata.utils.VenueNextLog;
import com.venuenext.vnfmdata.FMData;
import com.venuenext.vnfmdata.data.cart.Total;
import com.venuenext.vnlocationservice.stadium.Seat;
import com.venuenext.vnlocationservice.stadium.Stadium;
import com.venuenext.vnlocationservice.venues.Venue;
import com.venuenext.vnlocationservice.venues.Venues;
import com.wdpr.ee.ra.rahybrid.util.Constants;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
@Instrumented
public class RequestExecutor {
    private static final String EXCLUDE_NUTRITIONAL_VALUES_URL_PARAMS = "&allergens=false&nutritional_values=false";
    private static RequestExecutor instance;
    private Http.JsonRequest cancelOrderRequest;
    protected Context context;
    private String lastPostData = null;
    private Http.JsonRequest loadOrderRequest;
    private NutritionRequest nutritionRequest;
    private OAuthJsonRequest<?> orderLocationsRequest;
    private OrderRequest orderRequest;
    private TotalRequest ordersTotalRequest;
    private OAuthJsonRequest<?> rushOrderRequest;
    private Http.JsonRequest standMenusRequest;
    private Http.JsonRequest standRequest;
    private Http.JsonRequest userOrderStateTransitionRequest;
    private Http.JsonRequest userUpdateRequest;

    public static class CancelOrderCallback {
        public void onResult(Order order, Http.ObjectQueryResponse objectQueryResponse) {
        }
    }

    public static class DataWrapper {
        public ProductCategory.List categories;
        public Menu menu;
        public Menu.List menus;
        public Stand stand;

        public static class Request extends OAuthJsonRequest<DataWrapper> {
            private String m_menuUuid;

            public Request(String str, String str2, p.b<DataWrapper> bVar) {
                super(0, str, null, User.getInstance().getUserAuthProvider(), bVar, null);
                this.m_menuUuid = str2;
            }

            public void deliverError(u uVar) {
                deliverResponse((Object) null);
            }

            protected p<DataWrapper> parseNetworkResponse(k kVar) {
                try {
                    return p.c(new DataWrapper(OAuthJsonRequest.parseResponseJsonObject(kVar), this.m_menuUuid), f.c(kVar));
                } catch (UnsupportedEncodingException e) {
                    return p.a(new m(e));
                } catch (JSONException e2) {
                    return p.a(new m(e2));
                }
            }
        }

        protected DataWrapper(JSONObject jSONObject, String str) {
            Stand standFromJSON = Stand.fromJSON(jSONObject);
            this.stand = standFromJSON;
            this.menu = null;
            Menu.List menus = standFromJSON.getMenus();
            this.menus = menus;
            if (menus != null && str != null) {
                for (Menu menu : menus) {
                    if (menu.getStandMenuUuid().equals(str)) {
                        this.menu = menu;
                        break;
                    }
                }
            }
            this.categories = this.stand.getCategories();
        }
    }

    public static class LoadOrderCallback {
        public void onResult(Order order, Http.ObjectQueryResponse objectQueryResponse) {
        }
    }

    public static class LocationServiceTypesCallback {
        public void onResult(List<RequestResultItem> list) {
        }
    }

    public static class NutritionCallback {
        public void onResult(NutritionResponse nutritionResponse) {
        }
    }

    public static class NutritionRequest extends OAuthJsonRequest<NutritionResponse> {
        public NutritionRequest(int i, String str, String str2, OAuth oAuth, p.b<NutritionResponse> bVar) {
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
            deliverResponse(new NutritionResponse(i, message, null, uVar));
        }

        protected p<NutritionResponse> parseNetworkResponse(k kVar) {
            try {
                String responseString = OAuthJsonRequest.parseResponseString(kVar);
                return p.c(new NutritionResponse(kVar.a, responseString, new NutritionData(new JSONObject(responseString)), null), f.c(kVar));
            } catch (UnsupportedEncodingException e) {
                return p.a(new m(e));
            } catch (JSONException e2) {
                return p.a(new m(e2));
            }
        }
    }

    public static class NutritionResponse {
        protected Exception errorException;
        protected int m_ResponseCode;
        protected String m_ResponseString;
        protected NutritionData nutritionData;

        public NutritionResponse(int i, String str, NutritionData nutritionData, Exception exc) {
            this.m_ResponseCode = i;
            this.m_ResponseString = str;
            this.nutritionData = nutritionData;
            this.errorException = exc;
        }

        public Exception getErrorException() {
            return this.errorException;
        }

        public NutritionData getNutritionData() {
            return this.nutritionData;
        }

        public int getResponseCode() {
            return this.m_ResponseCode;
        }

        public String getResponseString() {
            return this.m_ResponseString;
        }
    }

    public static class OrderRequest extends OAuthJsonRequest<OrderResponse> {
        public OrderRequest(String str, String str2, OAuth oAuth, p.b<OrderResponse> bVar) {
            super(1, str, str2, oAuth, bVar, null);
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
            deliverResponse(new OrderResponse(i, message, null, uVar));
        }

        protected p<OrderResponse> parseNetworkResponse(k kVar) {
            try {
                int i = kVar.a;
                String responseString = OAuthJsonRequest.parseResponseString(kVar);
                return p.c(new OrderResponse(i, responseString, Order.fromJSON(new JSONObject(responseString)), null), f.c(kVar));
            } catch (UnsupportedEncodingException e) {
                return p.a(new m(e));
            } catch (JSONException e2) {
                return p.a(new m(e2));
            }
        }
    }

    public static class OrderResponse {
        protected Exception errorException;
        protected Order m_Order;
        protected int m_ResponseCode;
        protected String m_ResponseString;

        public OrderResponse(int i, String str, Order order, Exception exc) {
            this.m_ResponseCode = i;
            this.m_ResponseString = str;
            this.m_Order = order;
            this.errorException = exc;
        }

        public Exception getErrorException() {
            return this.errorException;
        }

        public Order getOrder() {
            return this.m_Order;
        }

        public int getResponseCode() {
            return this.m_ResponseCode;
        }

        public String getResponseString() {
            return this.m_ResponseString;
        }
    }

    public static class PlaceOrderCallback {
        public void onResult(OrderResponse orderResponse) {
        }
    }

    public static class RequestResultItem {
        public String productType;
        public String serviceType;

        public RequestResultItem(String str, String str2) {
            this.productType = str;
            this.serviceType = str2;
        }
    }

    public static class RushOrderCallback {
        public void onResult(Order order, boolean z) {
        }
    }

    public static class StandCallback {
        public void onResult(Stand.List list, Http.ObjectQueryResponse objectQueryResponse) {
        }
    }

    public static class StandDataCallback {
        public void onLoadingStatusChanged(String str) {
        }

        public void onResult(StandDataWrapper standDataWrapper) {
        }

        public void onStatusChanged(String str) {
        }
    }

    public static class StandDataLoader implements p.b<DataWrapper> {
        public StandDataCallback callback;
        public Context context;
        private n<?> menusRequest;
        private boolean menusRequestProcessed;
        public StandDataWrapper standData;
        private Http.JsonRequest standsRequest;

        public StandDataLoader(StandDataWrapper standDataWrapper, StandDataCallback standDataCallback, Context context) {
            this.standData = standDataWrapper;
            this.callback = standDataCallback;
            this.context = context;
        }

        @Deprecated
        public static String constructMenusUrl(String str, int i) {
            String str2;
            String stadiumHost = Environments.getInstance().getEnvironment().getStadiumHost();
            String str3 = FMData.getInstance().fbmService.standMenuesApiVersion;
            String string = Stand.Type.toString(i);
            if (!str3.equals("v5")) {
                return String.format("%s%s/stands/%s/stand_menus.json", stadiumHost, str3, str);
            }
            Storage storage = Storage.getInstance();
            ArrayList arrayList = new ArrayList();
            if (storage.isFit()) {
                arrayList.add("fit");
            }
            if (storage.isVegan()) {
                arrayList.add("vegan");
            }
            if (storage.isVegetarian()) {
                arrayList.add("vegetarian");
            }
            String strJoin = TextUtils.join("%2C", arrayList);
            if (Utils.Str.lenght(strJoin) > 0) {
                str2 = "&group_criteria=" + strJoin;
            } else {
                str2 = Utils.Str.EMPTY_STRING;
            }
            return String.format("%s%s/stands/%s/stand_menus.json?service_type=%s%s%s", stadiumHost, str3, str, string, RequestExecutor.EXCLUDE_NUTRITIONAL_VALUES_URL_PARAMS, str2);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void didLoadStands(Http.ObjectQueryResponse objectQueryResponse) {
            this.standsRequest = null;
            Stand.List listFromJSON = Stand.List.fromJSON(objectQueryResponse.getList());
            if (listFromJSON != null && listFromJSON.size() > 0) {
                for (int i = 0; i < listFromJSON.size(); i++) {
                    if (listFromJSON.get(i).getActive()) {
                        this.standData.stand = listFromJSON.get(i);
                        break;
                    }
                }
            }
            StandDataWrapper standDataWrapper = this.standData;
            if (standDataWrapper.stand == null) {
                standDataWrapper.stand = new Stand();
            }
            ensureContent();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void ensureContent() {
            StandDataWrapper standDataWrapper = this.standData;
            Stand stand = standDataWrapper.stand;
            String str = standDataWrapper.standUuid;
            String str2 = standDataWrapper.standMenuUuid;
            int i = standDataWrapper.serviceType;
            int i2 = standDataWrapper.productType;
            Menu menu = standDataWrapper.menu;
            Menu.List list = standDataWrapper.menus;
            Order order = standDataWrapper.updateOrder;
            Cart cart = standDataWrapper.cart;
            if (stand == null && str == null && i != 0 && i2 != 0 && this.standsRequest == null) {
                Environments.Environment environment = Environments.getInstance().getEnvironment();
                String str3 = FMData.getInstance().fbmService.standsApiVersion;
                Venue currentVenue = Venues.getInstance().getCurrentVenue();
                if (i == 2 || i == 3) {
                    Seat seat = i == 2 ? Stadium.getInstance().getSeat() : cart.getFriendSeat();
                    String aisle = seat != null ? seat.getAisle() : null;
                    if (aisle != null) {
                        String stadiumHost = environment.getStadiumHost();
                        String uuid = currentVenue != null ? currentVenue.getUuid() : null;
                        this.standsRequest = new Http.JsonRequest(uuid != null ? String.format("%s%s/stands.json?product_type=%s&service_type=%s&aisle=%s&exclude_menu=true&venue_uuid=%s", stadiumHost, str3, Product.Type.toString(i2), Stand.Type.toString(i), aisle, uuid) : String.format("%sv3/stands.json?product_type=%s&service_type=%s&aisle=%s&exclude_menu=true", stadiumHost, Product.Type.toString(i2), Stand.Type.toString(i), aisle), User.getInstance().getUserAuthProvider(), new p.b<Http.ObjectQueryResponse>() { // from class: com.venuenext.vnfmdata.data.RequestExecutor.StandDataLoader.1
                            public void onResponse(Http.ObjectQueryResponse objectQueryResponse) {
                                StandDataLoader.this.didLoadStands(objectQueryResponse);
                            }
                        });
                        Requests.getInstance().getQueue().add(this.standsRequest);
                    }
                } else {
                    String stadiumHost2 = environment.getStadiumHost();
                    String uuid2 = currentVenue != null ? currentVenue.getUuid() : null;
                    this.standsRequest = new Http.JsonRequest(uuid2 != null ? String.format("%s%s/stands.json?product_type=%s&service_type=%s&exclude_menu=true&venue_uuid=%s", stadiumHost2, str3, Product.Type.toString(i2), Stand.Type.toString(i), uuid2) : String.format("%sv3/stands.json?product_type=%s&service_type=%s&exclude_menu=true", stadiumHost2, Product.Type.toString(i2), Stand.Type.toString(i)), User.getInstance().getUserAuthProvider(), new p.b<Http.ObjectQueryResponse>() { // from class: com.venuenext.vnfmdata.data.RequestExecutor.StandDataLoader.2
                        public void onResponse(Http.ObjectQueryResponse objectQueryResponse) {
                            StandDataLoader.this.didLoadStands(objectQueryResponse);
                        }
                    });
                    Requests.getInstance().getQueue().add(this.standsRequest);
                }
            }
            String contentStandUuid = getContentStandUuid();
            if (!this.menusRequestProcessed && contentStandUuid != null && list.size() == 0 && menu == null && this.menusRequest == null && (stand == null || stand.getActive())) {
                this.menusRequest = new DataWrapper.Request(constructMenusUrl(contentStandUuid, i), str2, this);
                Requests.getInstance().getQueue().add(this.menusRequest, Requests.getInstance().getHttpRequestTimeoutInSecs() * 1000, 1);
            }
            updateStatus();
        }

        private int getContentServiceType() {
            StandDataWrapper standDataWrapper = this.standData;
            int i = standDataWrapper.serviceType;
            if (i != 0) {
                return i;
            }
            Menu menu = standDataWrapper.menu;
            if (menu != null && menu.getServiceType() != 0) {
                return this.standData.menu.getServiceType();
            }
            Stand stand = this.standData.stand;
            if (stand == null || stand.getServiceType() == 0) {
                return 0;
            }
            return this.standData.stand.getServiceType();
        }

        private String getContentStandUuid() {
            Stand stand = this.standData.stand;
            if (stand != null && stand.getStandUuid() != null) {
                return this.standData.stand.getStandUuid();
            }
            Order order = this.standData.updateOrder;
            return (order == null || order.getStandMenuUuid() == null) ? this.standData.standUuid : this.standData.updateOrder.getStandUuid();
        }

        private int getContentUsageType() {
            Menu menu = this.standData.menu;
            if (menu != null && menu.getUsageType() != 0) {
                return this.standData.menu.getUsageType();
            }
            Order order = this.standData.updateOrder;
            return (order == null || order.getUsageType() == 0) ? Stand.UsageType.getUsageType(this.standData.serviceType) : this.standData.updateOrder.getUsageType();
        }

        /* JADX WARN: Code duplicated, block: B:19:0x0032  */
        /* JADX WARN: Code duplicated, block: B:23:0x003e A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:24:0x0040  */
        /* JADX WARN: Code duplicated, block: B:26:0x0046 A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:27:0x0048  */
        /* JADX WARN: Code duplicated, block: B:28:0x004b  */
        /* JADX WARN: Code duplicated, block: B:30:0x004e  */
        /* JADX WARN: Code duplicated, block: B:36:0x0064  */
        private void updateStatus() {
            String str;
            String str2;
            Stand stand;
            int contentServiceType = getContentServiceType();
            String str3 = null;
            if (this.standsRequest != null) {
                if (contentServiceType == 1) {
                    str2 = "Looking for Express Pickup stands near you";
                } else if (contentServiceType == 2) {
                    str2 = "Looking for In-seat delivery stand for your seat";
                } else {
                    str2 = null;
                }
            } else if (this.menusRequest != null) {
                str2 = "Loading Stand Menu";
            } else {
                Stand stand2 = this.standData.stand;
                if (stand2 == null || stand2.getStandUuid() == null) {
                    StandDataWrapper standDataWrapper = this.standData;
                    if (standDataWrapper.standUuid == null && standDataWrapper.menu == null) {
                        if (contentServiceType == 1) {
                            str = "Express Pickup not available";
                        } else if (contentServiceType == 2) {
                            str = "In-seat delivery is not available for your seat";
                        } else if (contentServiceType == 3) {
                            str = "In-seat delivery is not available for your friend";
                        } else {
                            str2 = null;
                        }
                        str3 = str;
                        str2 = null;
                    } else {
                        stand = this.standData.stand;
                        if (stand == null && !stand.getActive()) {
                            if (contentServiceType == 1) {
                                str = "Express Pickup not available";
                            } else if (contentServiceType == 2) {
                                str = "In-seat delivery is not available for your seat";
                            } else if (contentServiceType == 3) {
                                str = "In-seat delivery is not available for your friend";
                            } else {
                                str2 = null;
                            }
                            str3 = str;
                            str2 = null;
                        } else if (this.standData.menus.size() == 0 || this.standData.menu != null) {
                            str2 = null;
                        } else {
                            str = "Sorry, unable to connect to the server. Please check your connection. (menu)";
                            str3 = str;
                            str2 = null;
                        }
                    }
                } else {
                    stand = this.standData.stand;
                    if (stand == null) {
                    }
                    if (this.standData.menus.size() == 0) {
                    }
                    str2 = null;
                }
            }
            if (str3 != null) {
                this.callback.onStatusChanged(str3);
            } else if (str2 != null) {
                this.callback.onLoadingStatusChanged(str2);
            } else {
                this.callback.onResult(this.standData);
            }
        }

        public void onResponse(DataWrapper dataWrapper) {
            Order order;
            this.menusRequest = null;
            this.menusRequestProcessed = true;
            if (dataWrapper != null) {
                StandDataWrapper standDataWrapper = this.standData;
                if (standDataWrapper.stand == null) {
                    standDataWrapper.stand = dataWrapper.stand;
                }
                standDataWrapper.categories = dataWrapper.categories;
                int contentServiceType = getContentServiceType();
                StandDataWrapper standDataWrapper2 = this.standData;
                standDataWrapper2.menus = dataWrapper.menus;
                Menu menu = dataWrapper.menu;
                standDataWrapper2.menu = menu;
                if (menu == null && (order = standDataWrapper2.updateOrder) != null && order.getStandMenuUuid() != null) {
                    for (Menu menu2 : this.standData.menus) {
                        if (menu2.getStandMenuUuid().equals(this.standData.updateOrder.getStandMenuUuid())) {
                            this.standData.menu = menu2;
                            break;
                        }
                    }
                }
                StandDataWrapper standDataWrapper3 = this.standData;
                if (standDataWrapper3.menu == null && contentServiceType != 0) {
                    for (Menu menu3 : standDataWrapper3.menus) {
                        if (menu3.getServiceType() == contentServiceType) {
                            this.standData.menu = menu3;
                            break;
                        }
                    }
                }
                int contentUsageType = getContentUsageType();
                StandDataWrapper standDataWrapper4 = this.standData;
                if (standDataWrapper4.menu == null && contentUsageType != 0) {
                    for (Menu menu4 : standDataWrapper4.menus) {
                        if (menu4.getUsageType() == contentUsageType) {
                            this.standData.menu = menu4;
                            break;
                        }
                    }
                }
                StandDataWrapper standDataWrapper5 = this.standData;
                if (standDataWrapper5.menu == null && standDataWrapper5.menus.size() == 1 && contentServiceType == 0) {
                    StandDataWrapper standDataWrapper6 = this.standData;
                    standDataWrapper6.menu = standDataWrapper6.menus.get(0);
                }
            } else {
                this.standData.menus.clear();
            }
            ensureContent();
        }
    }

    public static class StandDataWrapper {
        public Cart cart;
        public ProductCategory.List categories;
        public Menu menu;
        public Menu.List menus;
        public int productType;
        public int serviceType;
        public Stand stand;
        public String standMenuUuid;
        public String standUuid;
        public Order updateOrder;

        public StandDataWrapper(String str, String str2, int i, int i2, Stand stand, Menu menu, Menu.List list, ProductCategory.List list2, Order order, Cart cart) {
            this.menus = new Menu.List();
            new ProductCategory.List();
            this.standUuid = str;
            this.standMenuUuid = str2;
            this.productType = i;
            this.serviceType = i2;
            this.stand = stand;
            this.menu = menu;
            this.menus = list;
            this.categories = list2;
            this.updateOrder = order;
            this.cart = cart;
        }
    }

    public static class StandMenusCallback {
        public void onResult(Stand stand, Menu.List list, Http.ObjectQueryResponse objectQueryResponse) {
        }
    }

    public static class TotalOrderCallback {
        public void onResult(TotalResponse totalResponse) {
        }
    }

    public static class TotalRequest extends OAuthJsonRequest<TotalResponse> {
        public TotalRequest(int i, String str, String str2, OAuth oAuth, p.b<TotalResponse> bVar) {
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
            deliverResponse(new TotalResponse(i, message, null, uVar));
        }

        protected p<TotalResponse> parseNetworkResponse(k kVar) {
            try {
                String responseString = OAuthJsonRequest.parseResponseString(kVar);
                return p.c(new TotalResponse(kVar.a, responseString, Total.createFromJson(new JSONObject(responseString)), null), f.c(kVar));
            } catch (UnsupportedEncodingException e) {
                return p.a(new m(e));
            } catch (JSONException e2) {
                return p.a(new m(e2));
            }
        }
    }

    public static class TotalResponse {
        protected Exception errorException;
        protected int m_ResponseCode;
        protected String m_ResponseString;
        protected Total total;

        public TotalResponse(int i, String str, Total total, Exception exc) {
            this.m_ResponseCode = i;
            this.m_ResponseString = str;
            this.total = total;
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

        public Total getTotal() {
            return this.total;
        }
    }

    public static class UserOrderStateTransitionCallback {
        public void onResult(Order order, Http.ObjectQueryResponse objectQueryResponse) {
        }
    }

    protected RequestExecutor(Context context) {
        this.context = context;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void didLoadLocationTypes(Http.ObjectQueryResponse objectQueryResponse, LocationServiceTypesCallback locationServiceTypesCallback) {
        this.orderLocationsRequest = null;
        ArrayList arrayList = new ArrayList();
        try {
            JSONObject jSONObject = new JSONObject(objectQueryResponse.getString());
            if (objectQueryResponse.getResponseCode() == 200 || objectQueryResponse.getResponseCode() == 304) {
                JSONArray jSONArrayOptJSONArray = jSONObject.optJSONObject("product_services").optJSONArray("product_types");
                for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                    JSONObject jSONObject2 = jSONArrayOptJSONArray.getJSONObject(i);
                    String strOptString = jSONObject2.optString("product_name");
                    JSONArray jSONArray = jSONObject2.getJSONArray("service_types");
                    for (int i2 = 0; i2 < jSONArray.length(); i2++) {
                        arrayList.add(new RequestResultItem(strOptString, jSONArray.getJSONObject(i2).getString("service_name")));
                    }
                }
            }
        } catch (NullPointerException e) {
            e.printStackTrace();
        } catch (JSONException e2) {
            e2.printStackTrace();
        }
        locationServiceTypesCallback.onResult(arrayList);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void didRushOrder(OrderResponse orderResponse, RushOrderCallback rushOrderCallback) {
        this.rushOrderRequest = null;
        int responseCode = orderResponse.getResponseCode();
        if (responseCode == 200 || responseCode == 201) {
            rushOrderCallback.onResult(orderResponse.getOrder(), true);
        } else {
            rushOrderCallback.onResult(orderResponse.getOrder(), false);
        }
    }

    private String encodeParam(String str, String str2) throws UnsupportedEncodingException {
        return String.format("&%s=%s", URLEncoder.encode(str, Constants.UTF_8), URLEncoder.encode(str2, Constants.UTF_8));
    }

    public static RequestExecutor getInstance(Context context) {
        if (instance == null) {
            instance = new RequestExecutor(context);
        }
        return instance;
    }

    private String getItemsData(Order order) {
        StringBuilder sb = new StringBuilder();
        for (Order.Item item : order.getItems()) {
            if (item.getMenuItemUuid() != null) {
                sb.append("{\"menu_item_uuid\": \"" + item.getMenuItemUuid() + "\", \"quantity\": " + item.getQuantity() + Constants.URL_TOKEN_CHARACTER_END);
                sb.append(", ");
            }
        }
        if (sb.length() > 0) {
            return sb.substring(0, sb.length() - 2);
        }
        return null;
    }

    private String getNutritionParams() {
        ArrayList arrayList = new ArrayList();
        Storage storage = Storage.getInstance();
        if (storage.isFit()) {
            arrayList.add("fit");
        }
        if (storage.isVegan()) {
            arrayList.add("vegan");
        }
        if (storage.isVegetarian()) {
            arrayList.add("vegetarian");
        }
        String strJoin = TextUtils.join("%2C", arrayList);
        if (Utils.Str.lenght(strJoin) <= 0) {
            return Utils.Str.EMPTY_STRING;
        }
        return "&group_criteria=" + strJoin;
    }

    private String getStandMenusUrl(int i, String str, String str2, String str3, String str4) {
        try {
            String stadiumHost = Environments.getInstance().getEnvironment().getStadiumHost();
            String string = Stand.Type.toString(i);
            String nutritionParams = getNutritionParams();
            String strEncodeParam = Utils.Str.EMPTY_STRING;
            String strEncodeParam2 = str2 != null ? encodeParam("start_date_time", str2) : Utils.Str.EMPTY_STRING;
            String strEncodeParam3 = str3 != null ? encodeParam("end_date_time", str3) : Utils.Str.EMPTY_STRING;
            if (str4 != null) {
                strEncodeParam = encodeParam("time_zone", str4);
            }
            return String.format("%sv5/stands/%s/stand_menus.json?service_type=%s%s%s%s%s%s", stadiumHost, str, string, EXCLUDE_NUTRITIONAL_VALUES_URL_PARAMS, nutritionParams, strEncodeParam2, strEncodeParam3, strEncodeParam);
        } catch (UnsupportedEncodingException e) {
            e.printStackTrace();
            return null;
        }
    }

    private String getStandsUrl(int i, int i2, Seat seat) {
        String str;
        Environments.Environment environment = Environments.getInstance().getEnvironment();
        String str2 = FMData.getInstance().fbmService.standsApiVersion;
        String stadiumHost = environment.getStadiumHost();
        String uuid = Venues.getInstance().getCurrentVenue().getUuid();
        String aisle = seat != null ? seat.getAisle() : null;
        if (seat != null && Utils.Str.isNotEmpty(aisle) && seat.getSection() != null && seat.getSection().startsWith("0") && !aisle.startsWith("0")) {
            aisle = String.format("0%s", aisle);
        }
        if (seat != null) {
            str = "&aisle=" + Utils.Url.encodeRfc(aisle);
        } else {
            str = Utils.Str.EMPTY_STRING;
        }
        return String.format("%s%s/stands.json?product_type=%s&service_type=%s&exclude_menu=true&venue_uuid=%s%s", stadiumHost, str2, Product.Type.toString(i), Stand.Type.toString(i2), uuid, str);
    }

    public void cancelOrder(Order order, final CancelOrderCallback cancelOrderCallback) {
        if (this.cancelOrderRequest != null) {
            return;
        }
        Environments.Environment environment = Environments.getInstance().getEnvironment();
        String stadiumHost = environment != null ? environment.getStadiumHost() : null;
        OAuth userAuthProvider = User.getInstance().getUserAuthProvider();
        if (stadiumHost == null || userAuthProvider == null) {
            return;
        }
        this.cancelOrderRequest = new Http.JsonRequest(stadiumHost + "v2/orders/" + order.getOrderUuid() + "/cancel.json", 1, User.getInstance().getUserAuthProvider(), new p.b<Http.ObjectQueryResponse>() { // from class: com.venuenext.vnfmdata.data.RequestExecutor.7
            public void onResponse(Http.ObjectQueryResponse objectQueryResponse) {
                RequestExecutor.this.didLoad(objectQueryResponse, cancelOrderCallback);
            }
        });
        Requests.getInstance().getQueue().add(this.cancelOrderRequest);
    }

    public void checkLocationServiceTypes(String str, String str2, final LocationServiceTypesCallback locationServiceTypesCallback) {
        if (str == null || str2 == null) {
            return;
        }
        OAuthJsonRequest<?> oAuthJsonRequest = this.orderLocationsRequest;
        if (oAuthJsonRequest != null) {
            oAuthJsonRequest.cancel();
        }
        Environments.Environment environment = Environments.getInstance().getEnvironment();
        this.orderLocationsRequest = new Http.JsonRequest(String.format("%sorder_location/product_service_types?venue_uuid=%s&seat_uuid=%s", environment != null ? environment.getStadiumHost() : null, str, str2), User.getInstance().getUserAuthProvider(), new p.b<Http.ObjectQueryResponse>() { // from class: com.venuenext.vnfmdata.data.RequestExecutor.3
            public void onResponse(Http.ObjectQueryResponse objectQueryResponse) {
                RequestExecutor.this.didLoadLocationTypes(objectQueryResponse, locationServiceTypesCallback);
            }
        }) { // from class: com.venuenext.vnfmdata.data.RequestExecutor.4
        };
        Requests.getInstance().getQueue().add(this.orderLocationsRequest);
    }

    protected void didLoad(Http.ObjectQueryResponse objectQueryResponse, CancelOrderCallback cancelOrderCallback) {
        Order orderFromJSON = null;
        this.cancelOrderRequest = null;
        if (objectQueryResponse != null && objectQueryResponse.getResponseCode() >= 200 && objectQueryResponse.getResponseCode() < 400 && !Utils.Str.isEmpty(objectQueryResponse.getString())) {
            try {
                orderFromJSON = Order.fromJSON(new JSONObject(objectQueryResponse.getString()));
            } catch (JSONException e) {
                e.printStackTrace();
            }
        }
        cancelOrderCallback.onResult(orderFromJSON, objectQueryResponse);
    }

    public void didLoadNutrition(NutritionResponse nutritionResponse, NutritionCallback nutritionCallback) {
        this.nutritionRequest = null;
        nutritionCallback.onResult(nutritionResponse);
    }

    protected void didLoadOrder(Http.ObjectQueryResponse objectQueryResponse, LoadOrderCallback loadOrderCallback) {
        this.loadOrderRequest = null;
        loadOrderCallback.onResult(Order.fromJSON(objectQueryResponse.getObject()), objectQueryResponse);
    }

    public void didLoadTotal(TotalResponse totalResponse, TotalOrderCallback totalOrderCallback) {
        this.ordersTotalRequest = null;
        this.lastPostData = null;
        totalOrderCallback.onResult(totalResponse);
    }

    protected void didOrderStateTransition(Http.ObjectQueryResponse objectQueryResponse, UserOrderStateTransitionCallback userOrderStateTransitionCallback) {
        this.userOrderStateTransitionRequest = null;
        userOrderStateTransitionCallback.onResult(Order.fromJSON(objectQueryResponse.getObject()), objectQueryResponse);
    }

    protected void didPostOrder(OrderResponse orderResponse, PlaceOrderCallback placeOrderCallback) {
        this.orderRequest = null;
        placeOrderCallback.onResult(orderResponse);
    }

    public void loadNutrition(String str, final NutritionCallback nutritionCallback) {
        if (this.nutritionRequest != null) {
            return;
        }
        this.nutritionRequest = new NutritionRequest(1, String.format("%smenu_items/nutrition.json", Environments.getInstance().getEnvironment().getStadiumHost()), str, User.getInstance().getUserAuthProvider(), new p.b<NutritionResponse>() { // from class: com.venuenext.vnfmdata.data.RequestExecutor.11
            public void onResponse(NutritionResponse nutritionResponse) {
                RequestExecutor.this.didLoadNutrition(nutritionResponse, nutritionCallback);
            }
        });
        Requests.getInstance().getQueue().add(this.nutritionRequest);
    }

    public void loadOrder(String str, final LoadOrderCallback loadOrderCallback) {
        if (this.loadOrderRequest != null || Utils.Str.isEmpty(str)) {
            return;
        }
        Environments.Environment environment = Environments.getInstance().getEnvironment();
        String stadiumHost = environment != null ? environment.getStadiumHost() : null;
        OAuth userAuthProvider = User.getInstance().getUserAuthProvider();
        if (stadiumHost == null || userAuthProvider == null) {
            return;
        }
        this.loadOrderRequest = new Http.JsonRequest(String.format("%sv2/orders/%s.json", stadiumHost, str), 0, userAuthProvider, new p.b<Http.ObjectQueryResponse>() { // from class: com.venuenext.vnfmdata.data.RequestExecutor.9
            public void onResponse(Http.ObjectQueryResponse objectQueryResponse) {
                RequestExecutor.this.didLoadOrder(objectQueryResponse, loadOrderCallback);
            }
        });
        Requests.getInstance().getQueue().add(this.loadOrderRequest);
    }

    public void loadStandData(StandDataWrapper standDataWrapper, StandDataCallback standDataCallback) {
        new StandDataLoader(standDataWrapper, standDataCallback, this.context).ensureContent();
    }

    public void loadStandMenus(String str, int i, String str2, String str3, String str4, final StandMenusCallback standMenusCallback) {
        this.standMenusRequest = new Http.JsonRequest(getStandMenusUrl(i, str, str2, str3, str4), User.getInstance().getUserAuthProvider(), new p.b<Http.ObjectQueryResponse>() { // from class: com.venuenext.vnfmdata.data.RequestExecutor.2
            public void onResponse(Http.ObjectQueryResponse objectQueryResponse) {
                Stand standFromJSON = null;
                RequestExecutor.this.standMenusRequest = null;
                Menu.List list = new Menu.List();
                JSONObject object = objectQueryResponse.getObject();
                if (object != null) {
                    standFromJSON = Stand.fromJSON(object);
                    list = standFromJSON.getMenus();
                }
                standMenusCallback.onResult(standFromJSON, list, objectQueryResponse);
            }
        });
        Requests.getInstance().getQueue().add(this.standMenusRequest);
    }

    public void loadStands(int i, int i2, Seat seat, final StandCallback standCallback) {
        this.standRequest = new Http.JsonRequest(getStandsUrl(i, i2, seat), User.getInstance().getUserAuthProvider(), new p.b<Http.ObjectQueryResponse>() { // from class: com.venuenext.vnfmdata.data.RequestExecutor.1
            public void onResponse(Http.ObjectQueryResponse objectQueryResponse) {
                RequestExecutor.this.standRequest = null;
                standCallback.onResult(Stand.List.fromJSON(objectQueryResponse.getList()), objectQueryResponse);
            }
        });
        Requests.getInstance().getQueue().add(this.standRequest);
    }

    public void loadTotal(String str, final TotalOrderCallback totalOrderCallback) {
        if (this.ordersTotalRequest != null) {
            String str2 = this.lastPostData;
            if (str2 != null && str2.equals(str)) {
                return;
            } else {
                this.ordersTotalRequest.cancel();
            }
        }
        this.lastPostData = str;
        this.ordersTotalRequest = new TotalRequest(1, String.format("%s%s/orders/total.json", Environments.getInstance().getEnvironment().getStadiumHost(), FMData.getInstance().fbmService.totalApiVersion), str, User.getInstance().getUserAuthProvider(), new p.b<TotalResponse>() { // from class: com.venuenext.vnfmdata.data.RequestExecutor.10
            public void onResponse(TotalResponse totalResponse) {
                RequestExecutor.this.didLoadTotal(totalResponse, totalOrderCallback);
            }
        });
        Requests.getInstance().getQueue().add(this.ordersTotalRequest);
    }

    public void placeOrder(JSONObject jSONObject, final PlaceOrderCallback placeOrderCallback) {
        if (this.orderRequest != null) {
            VenueNextLog.d(this, "Stadium: Order - omitted: active order request");
            return;
        }
        String string = jSONObject != null ? JSONObjectInstrumentation.toString(jSONObject) : null;
        if (string != null) {
            VenueNextLog.d(this, String.format("Stadium: Order - POST\n%s", string));
            this.orderRequest = new OrderRequest(String.format("%s%s/orders.json", Environments.getInstance().getEnvironment().getStadiumHost(), FMData.getInstance().fbmService.orderApiVersion), string, User.getInstance().getUserAuthProvider(), new p.b<OrderResponse>() { // from class: com.venuenext.vnfmdata.data.RequestExecutor.6
                public void onResponse(OrderResponse orderResponse) {
                    RequestExecutor.this.didPostOrder(orderResponse, placeOrderCallback);
                }
            });
            Requests.getInstance().getQueue().add(this.orderRequest);
        }
    }

    public void rushOrder(String str, Order order, final RushOrderCallback rushOrderCallback) {
        String friendName;
        String friendPhone;
        String str2;
        String str3;
        String str4;
        Environments.Environment environment = Environments.getInstance().getEnvironment();
        String str5 = null;
        String str6 = String.format("%sv2/orders/%s/rush.json", environment != null ? environment.getStadiumHost() : null, order.getOrderUuid());
        String standUuid = order.getStand().getStandUuid();
        int vendorType = order.getVendorType();
        if (vendorType == 2) {
            Seat seat = order.getSeat();
            JSONObject json = seat != null ? seat.toJSON() : null;
            if (json != null) {
                str4 = "\"seat\": " + JSONObjectInstrumentation.toString(json);
            } else {
                str4 = null;
            }
            friendPhone = null;
            str5 = str4;
            friendName = null;
        } else if (vendorType == 3) {
            Seat seat2 = order.getSeat();
            JSONObject json2 = seat2 != null ? seat2.toJSON() : null;
            if (json2 != null) {
                str5 = "\"seat\": " + JSONObjectInstrumentation.toString(json2);
            }
            friendName = order.getFriendName();
            friendPhone = order.getFriendPhone();
        } else {
            friendName = null;
            friendPhone = null;
        }
        String itemsData = getItemsData(order);
        StringBuilder sb = new StringBuilder();
        sb.append("{\"reason\":\"");
        sb.append(str);
        sb.append("\",\"stand_menu_uuid\":\"");
        sb.append(order.getStandMenuUuid());
        sb.append("\",\"stand_uuid\":\"");
        sb.append(standUuid);
        sb.append("\",\"order_menu_items\":[");
        sb.append(itemsData);
        sb.append("],");
        String str7 = Utils.Str.EMPTY_STRING;
        if (str5 != null) {
            str2 = str5 + ",";
        } else {
            str2 = Utils.Str.EMPTY_STRING;
        }
        sb.append(str2);
        sb.append(Utils.Str.EMPTY_STRING);
        if (friendName != null) {
            str3 = "\"friend_name\": \"" + friendName + "\", ";
        } else {
            str3 = Utils.Str.EMPTY_STRING;
        }
        sb.append(str3);
        if (friendPhone != null) {
            str7 = "\"friend_phone\": \"" + friendPhone + "\", ";
        }
        sb.append(str7);
        sb.append("\"email\":\"");
        sb.append(order.getEmail());
        sb.append("\"}");
        this.rushOrderRequest = new OrderRequest(str6, String.format(sb.toString(), new Object[0]), User.getInstance().getUserAuthProvider(), new p.b<OrderResponse>() { // from class: com.venuenext.vnfmdata.data.RequestExecutor.5
            public void onResponse(OrderResponse orderResponse) {
                RequestExecutor.this.didRushOrder(orderResponse, rushOrderCallback);
            }
        });
        Requests.getInstance().getQueue().add(this.rushOrderRequest);
    }

    public void updateProfileInfoEmail(String str, String str2, String str3, String str4) {
        User user = User.getInstance();
        if (user != null && this.userUpdateRequest == null) {
            JSONObject jSONObject = new JSONObject();
            try {
                if (Utils.Str.lenght(str2) > 0) {
                    jSONObject.put("first_name", str2);
                }
                if (Utils.Str.lenght(str3) > 0) {
                    jSONObject.put("last_name", str3);
                }
                if (Utils.Str.lenght(str) > 0) {
                    jSONObject.put("email", str);
                }
                if (Utils.Str.lenght(str4) > 0) {
                    jSONObject.put("phone_number", str4);
                }
            } catch (JSONException e) {
                e.printStackTrace();
            }
            this.userUpdateRequest = new Http.JsonRequest(2, user.getUserUrl(), JSONObjectInstrumentation.toString(jSONObject), user.getUserAuthProvider(), new p.b<Http.ObjectQueryResponse>() { // from class: com.venuenext.vnfmdata.data.RequestExecutor.12
                public void onResponse(Http.ObjectQueryResponse objectQueryResponse) {
                    RequestExecutor.this.userUpdateRequest = null;
                    User.getInstance().refreshProfileInfo();
                }
            });
            Requests.getInstance().getQueue().add(this.userUpdateRequest);
        }
    }

    public void userOrderStateTransition(String str, Map map, final UserOrderStateTransitionCallback userOrderStateTransitionCallback) {
        if (this.userOrderStateTransitionRequest != null || Utils.Str.isEmpty(str)) {
            return;
        }
        Environments.Environment environment = Environments.getInstance().getEnvironment();
        String stadiumHost = environment != null ? environment.getStadiumHost() : null;
        String str2 = FMData.getInstance().fbmService.orderApiVersion;
        OAuth userAuthProvider = User.getInstance().getUserAuthProvider();
        if (stadiumHost == null || userAuthProvider == null) {
            return;
        }
        this.userOrderStateTransitionRequest = new Http.JsonRequest(String.format("%s%s/orders/%s/user_state_transition.json%s", stadiumHost, str2, str, Utils.Url.convertParams(map)), 1, userAuthProvider, new p.b<Http.ObjectQueryResponse>() { // from class: com.venuenext.vnfmdata.data.RequestExecutor.8
            public void onResponse(Http.ObjectQueryResponse objectQueryResponse) {
                RequestExecutor.this.didOrderStateTransition(objectQueryResponse, userOrderStateTransitionCallback);
            }
        });
        Requests.getInstance().getQueue().add(this.userOrderStateTransitionRequest);
    }

    public void loadStands(int i, int i2, StandCallback standCallback) {
        loadStands(i, i2, null, standCallback);
    }
}
