package com.venuenext.vnfmdata.facade;

import android.app.Application;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import com.venuenext.vncore.error.VNError;
import com.venuenext.vncore.error.VNErrorCode;
import com.venuenext.vncoredata.data.http.Http;
import com.venuenext.vncoredata.data.http.Requests;
import com.venuenext.vncoredata.utils.VenueNextLog;
import com.venuenext.vnfmdata.data.Menu;
import com.venuenext.vnfmdata.data.NutritionData;
import com.venuenext.vnfmdata.data.Order;
import com.venuenext.vnfmdata.data.Orders;
import com.venuenext.vnfmdata.data.RequestExecutor;
import com.venuenext.vnfmdata.data.Stand;
import com.venuenext.vnfmdata.data.cart.Cart2;
import com.venuenext.vnfmdata.data.cart.Total;
import com.venuenext.vnfmdata.utils.Utils;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: hkdl-dex\classes7.dex */
@Instrumented
public class FMDataManager {
    private static FMDataManager instance;
    private Application appContext;
    private CopyOnWriteArrayList<FMDataListener> listeners = new CopyOnWriteArrayList<>();

    protected FMDataManager(Application application) {
        this.appContext = application;
    }

    private void addUserAccountAttributes(JSONObject jSONObject, boolean z) throws JSONException {
        JSONObject jSONObject2 = (jSONObject == null || !jSONObject.has("user_attributes")) ? new JSONObject() : jSONObject.optJSONObject("user_attributes");
        if (jSONObject2 == null) {
            VenueNextLog.e(this, "addUserAccountAttributes: got user_attributes but they are null");
            jSONObject2 = new JSONObject();
        }
        jSONObject2.put("season_ticket_holder", z);
        jSONObject.put("user_attributes", jSONObject2);
    }

    public static void clearInstance() {
        instance = null;
    }

    public static FMDataManager getInstance() {
        return instance;
    }

    public static FMDataManager initInstance(Application application) {
        if (instance == null) {
            instance = new FMDataManager(application);
        }
        return instance;
    }

    protected void addListener(FMDataListener fMDataListener) {
        this.listeners.add(fMDataListener);
    }

    protected void cancelOrder(Order order, final FMCallback fMCallback) {
        RequestExecutor.getInstance(null).cancelOrder(order, new RequestExecutor.CancelOrderCallback() { // from class: com.venuenext.vnfmdata.facade.FMDataManager.2
            @Override // com.venuenext.vnfmdata.data.RequestExecutor.CancelOrderCallback
            public void onResult(Order order2, Http.ObjectQueryResponse objectQueryResponse) {
                if (order2 != null) {
                    FMCallback.SuccessListener successListener = fMCallback.successListener;
                    if (successListener != null) {
                        successListener.onResult(order2);
                        return;
                    }
                    return;
                }
                if (fMCallback.errorListener != null) {
                    String string = objectQueryResponse.getString();
                    fMCallback.errorListener.onError(VNError.buildServerResponseError(objectQueryResponse.getError(), VNErrorCode.ServerResponseError_CancelOrder, null, string, objectQueryResponse.getResponseCode()));
                }
            }
        });
    }

    public int getHttpStaleInSecs() {
        return Requests.getInstance().getHttpRequestStaleInSecs();
    }

    public int getHttpTimeoutInSecs() {
        return Requests.getInstance().getHttpRequestTimeoutInSecs();
    }

    protected Order getOrder(String str) {
        return Orders.getInstance().getOrder(str);
    }

    protected Order.List getOrders() {
        return Orders.getInstance().getOrders();
    }

    protected Order.List getTodayOrders() {
        return Orders.getInstance().getTodayOrders();
    }

    protected void loadNutrition(JSONObject jSONObject, final FMCallback fMCallback) {
        RequestExecutor.getInstance(null).loadNutrition(jSONObject != null ? JSONObjectInstrumentation.toString(jSONObject) : null, new RequestExecutor.NutritionCallback() { // from class: com.venuenext.vnfmdata.facade.FMDataManager.9
            @Override // com.venuenext.vnfmdata.data.RequestExecutor.NutritionCallback
            public void onResult(RequestExecutor.NutritionResponse nutritionResponse) {
                NutritionData nutritionData = nutritionResponse.getNutritionData();
                int responseCode = nutritionResponse.getResponseCode();
                if (responseCode >= 200 && responseCode < 400) {
                    FMCallback.SuccessListener successListener = fMCallback.successListener;
                    if (successListener != null) {
                        successListener.onResult(nutritionData);
                        return;
                    }
                    return;
                }
                if (fMCallback.errorListener != null) {
                    fMCallback.errorListener.onError(VNError.buildServerResponseError(nutritionResponse.getErrorException(), VNErrorCode.ServerResponseError_Nutrition, null, nutritionResponse.getResponseString(), responseCode));
                }
            }
        });
    }

    protected void loadOrder(String str, final FMCallback fMCallback) {
        RequestExecutor.getInstance(null).loadOrder(str, new RequestExecutor.LoadOrderCallback() { // from class: com.venuenext.vnfmdata.facade.FMDataManager.3
            @Override // com.venuenext.vnfmdata.data.RequestExecutor.LoadOrderCallback
            public void onResult(Order order, Http.ObjectQueryResponse objectQueryResponse) {
                if (order != null) {
                    fMCallback.successListener.onResult(order);
                    return;
                }
                if (fMCallback.errorListener != null) {
                    String string = objectQueryResponse.getString();
                    fMCallback.errorListener.onError(VNError.buildServerResponseError(objectQueryResponse.getError(), VNErrorCode.ErrorCode_Unknown, null, string, objectQueryResponse.getResponseCode()));
                }
            }
        });
    }

    protected void loadRecommendations(Cart2 cart2, boolean z, FMCallback fMCallback) {
        loadRecommendations(cart2, new String[0], z, fMCallback);
    }

    protected void loadStandMenus(String str, int i, String str2, String str3, String str4, final FMCallback fMCallback) {
        RequestExecutor.getInstance(null).loadStandMenus(str, i, str2, str3, str4, new RequestExecutor.StandMenusCallback() { // from class: com.venuenext.vnfmdata.facade.FMDataManager.6
            @Override // com.venuenext.vnfmdata.data.RequestExecutor.StandMenusCallback
            public void onResult(Stand stand, Menu.List list, Http.ObjectQueryResponse objectQueryResponse) {
                if (stand != null) {
                    FMCallback.SuccessListener successListener = fMCallback.successListener;
                    if (successListener != null) {
                        successListener.onResult(stand);
                        return;
                    }
                    return;
                }
                if (fMCallback.errorListener != null) {
                    String string = objectQueryResponse.getString();
                    fMCallback.errorListener.onError(VNError.buildServerResponseError(objectQueryResponse.getError(), VNErrorCode.ServerResponseError_LoadStandMenus, null, string, objectQueryResponse.getResponseCode()));
                }
            }
        });
    }

    protected void loadStands(int i, int i2, final FMCallback fMCallback) {
        RequestExecutor.getInstance(null).loadStands(i, i2, new RequestExecutor.StandCallback() { // from class: com.venuenext.vnfmdata.facade.FMDataManager.5
            @Override // com.venuenext.vnfmdata.data.RequestExecutor.StandCallback
            public void onResult(Stand.List list, Http.ObjectQueryResponse objectQueryResponse) {
                if (list != null) {
                    FMCallback.SuccessListener successListener = fMCallback.successListener;
                    if (successListener != null) {
                        successListener.onResult(list);
                        return;
                    }
                    return;
                }
                if (fMCallback.errorListener != null) {
                    String string = objectQueryResponse.getString();
                    fMCallback.errorListener.onError(VNError.buildServerResponseError(objectQueryResponse.getError(), VNErrorCode.ServerResponseError_LoadStands, null, string, objectQueryResponse.getResponseCode()));
                }
            }
        });
    }

    protected void loadTotal(Cart2 cart2, String str, boolean z, final FMCallback fMCallback) {
        Object obj;
        JSONObject postData = cart2.getPostData();
        if (str != null) {
            obj = str;
        } else {
            try {
                obj = JSONObject.NULL;
            } catch (Exception unused) {
            }
        }
        postData.put("email", obj);
        addUserAccountAttributes(postData, z);
        RequestExecutor.getInstance(null).loadTotal(postData != null ? JSONObjectInstrumentation.toString(postData) : null, new RequestExecutor.TotalOrderCallback() { // from class: com.venuenext.vnfmdata.facade.FMDataManager.7
            @Override // com.venuenext.vnfmdata.data.RequestExecutor.TotalOrderCallback
            public void onResult(RequestExecutor.TotalResponse totalResponse) {
                Total total = totalResponse.getTotal();
                if (total != null) {
                    FMCallback.SuccessListener successListener = fMCallback.successListener;
                    if (successListener != null) {
                        successListener.onResult(total);
                        return;
                    }
                    return;
                }
                if (fMCallback.errorListener != null) {
                    String responseString = totalResponse.getResponseString();
                    fMCallback.errorListener.onError(VNError.buildServerResponseError(totalResponse.getErrorException(), VNErrorCode.ServerResponseError_Total, null, responseString, totalResponse.getResponseCode()));
                }
            }
        });
    }

    public void notifyListeners(String str, Object obj) {
        synchronized (this.listeners) {
            try {
                for (FMDataListener fMDataListener : this.listeners) {
                    if (str.equals("onOrdersChanged")) {
                        fMDataListener.onOrdersChanged();
                    } else if (str.equals("onOrderAdded")) {
                        fMDataListener.onOrderAdded((Order) obj);
                    } else if (str.equals("onOrderUpdated")) {
                        fMDataListener.onOrderUpdated((Order) obj);
                    } else if (str.equals("onOrdersListStatusChanged")) {
                        fMDataListener.onOrdersListStatusChanged((Integer) obj);
                    } else if (str.equals("onPaymentMethodChanged")) {
                        fMDataListener.onPaymentMethodChanged();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    protected void placeOrder(JSONObject jSONObject, final FMCallback fMCallback) {
        RequestExecutor.getInstance(null).placeOrder(jSONObject, new RequestExecutor.PlaceOrderCallback() { // from class: com.venuenext.vnfmdata.facade.FMDataManager.1
            @Override // com.venuenext.vnfmdata.data.RequestExecutor.PlaceOrderCallback
            public void onResult(RequestExecutor.OrderResponse orderResponse) {
                Order order = orderResponse.getOrder();
                if (order != null) {
                    Orders.getInstance().addOrder(order);
                    FMCallback.SuccessListener successListener = fMCallback.successListener;
                    if (successListener != null) {
                        successListener.onResult(order);
                        return;
                    }
                    return;
                }
                if (fMCallback.errorListener != null) {
                    String responseString = orderResponse.getResponseString();
                    fMCallback.errorListener.onError(VNError.buildServerResponseError(orderResponse.getErrorException(), VNErrorCode.ServerResponseError_PlaceOrder, null, responseString, orderResponse.getResponseCode()));
                }
            }
        });
    }

    protected void removeListener(FMDataListener fMDataListener) {
        this.listeners.remove(fMDataListener);
    }

    public void setHttpStaleInSecs(int i) {
        Requests.getInstance().setHttpRequestStaleInSecs(i);
    }

    public void setHttpTimeoutInSecs(int i) {
        Requests.getInstance().setHttpRequestTimeoutInSecs(i);
    }

    protected void userOrderStateTransition(String str, FMCallback fMCallback) {
        userOrderStateTransition(str, null, fMCallback);
    }

    protected void loadRecommendations(Cart2 cart2, String[] strArr, boolean z, final FMCallback fMCallback) {
        JSONObject recommendationsJson = cart2.toRecommendationsJson();
        try {
            recommendationsJson.put("targeted_upsell", z);
            recommendationsJson.put("affiliations", new JSONArray(strArr));
        } catch (JSONException e) {
            e.printStackTrace();
        }
        Utils.Recommendations.loadRecommendations(recommendationsJson, new Utils.Recommendations.RecommendationsListener() { // from class: com.venuenext.vnfmdata.facade.FMDataManager.8
            @Override // com.venuenext.vnfmdata.utils.Utils.Recommendations.RecommendationsListener
            public void onResult(Utils.Recommendations.SuggestionResponse suggestionResponse) {
                Utils.Recommendations.Suggestion suggestion = suggestionResponse.getSuggestion();
                if (suggestion != null) {
                    FMCallback.SuccessListener successListener = fMCallback.successListener;
                    if (successListener != null) {
                        successListener.onResult(suggestion);
                        return;
                    }
                    return;
                }
                if (fMCallback.errorListener != null) {
                    String responseString = suggestionResponse.getResponseString();
                    fMCallback.errorListener.onError(VNError.buildServerResponseError(suggestionResponse.getErrorException(), VNErrorCode.ServerResponseError_Recommendations, null, responseString, suggestionResponse.getResponseCode()));
                }
            }
        });
    }

    protected void userOrderStateTransition(String str, Map map, final FMCallback fMCallback) {
        RequestExecutor.getInstance(null).userOrderStateTransition(str, map, new RequestExecutor.UserOrderStateTransitionCallback() { // from class: com.venuenext.vnfmdata.facade.FMDataManager.4
            @Override // com.venuenext.vnfmdata.data.RequestExecutor.UserOrderStateTransitionCallback
            public void onResult(Order order, Http.ObjectQueryResponse objectQueryResponse) {
                if (order != null) {
                    FMCallback.SuccessListener successListener = fMCallback.successListener;
                    if (successListener != null) {
                        successListener.onResult(order);
                        return;
                    }
                    return;
                }
                if (fMCallback.errorListener != null) {
                    String string = objectQueryResponse.getString();
                    fMCallback.errorListener.onError(VNError.buildServerResponseError(objectQueryResponse.getError(), VNErrorCode.ServerResponseError_OrderStateTransition, null, string, objectQueryResponse.getResponseCode()));
                }
            }
        });
    }
}
