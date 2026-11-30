package com.venuenext.vnfmdata.facade;

import android.app.Application;
import com.venuenext.vncore.error.VNError;
import com.venuenext.vncoredata.utils.Utils;
import com.venuenext.vnfmdata.FMData;
import com.venuenext.vnfmdata.data.Menu;
import com.venuenext.vnfmdata.data.Order;
import com.venuenext.vnfmdata.data.Stand;
import com.venuenext.vnfmdata.data.cart.Cart2;
import com.venuenext.vnfmdata.data.cart.Cart2Entry;
import com.venuenext.vnfmdata.data.cart.PTSTOrderData;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: hkdl-dex\classes7.dex */
public class FMLogicDataManager implements Serializable {
    private static FMLogicDataManager instance;
    private Application appContext;
    private Cart2 cart;
    private List<FMLogicDataListener> listeners = new ArrayList();

    protected FMLogicDataManager(Application application) {
        this.appContext = application;
        FMDataManager.getInstance().addListener(new FMDataListener() { // from class: com.venuenext.vnfmdata.facade.FMLogicDataManager.1
            @Override // com.venuenext.vnfmdata.facade.FMDataListener
            public void onOrderAdded(Order order) {
                FMLogicDataManager.this.notifyListenersOnUiThread("onOrderAdded", order);
            }

            @Override // com.venuenext.vnfmdata.facade.FMDataListener
            public void onOrderUpdated(Order order) {
                FMLogicDataManager.this.notifyListenersOnUiThread("onOrderUpdated", order);
            }

            @Override // com.venuenext.vnfmdata.facade.FMDataListener
            public void onOrdersChanged() {
                FMLogicDataManager.this.notifyListenersOnUiThread("onOrdersChanged", null);
            }

            @Override // com.venuenext.vnfmdata.facade.FMDataListener
            public void onOrdersListStatusChanged(Integer num) {
                FMLogicDataManager.this.notifyListenersOnUiThread("onOrdersListStatusChanged", num);
            }

            @Override // com.venuenext.vnfmdata.facade.FMDataListener
            public void onPaymentMethodChanged() {
                FMLogicDataManager.this.notifyListenersOnUiThread("onPaymentMethodChanged", null);
            }
        });
    }

    private void addPaymentMethodData(JSONObject jSONObject, String str) {
    }

    public static void clearInstance() {
        instance = null;
    }

    private JSONObject constructPostData(Cart2 cart2, String str, String str2, String str3, String str4, boolean z, JSONArray jSONArray, Map<String, Object> map) {
        Object obj;
        JSONObject postData = cart2.getPostData();
        if (str2 != null) {
            obj = str2;
        } else {
            try {
                obj = JSONObject.NULL;
            } catch (JSONException e) {
                e.printStackTrace();
                return postData;
            }
        }
        postData.put("first_name", obj);
        postData.put("last_name", str3 != null ? str3 : JSONObject.NULL);
        postData.put("email", str4 != null ? str4 : JSONObject.NULL);
        postData.put("phone", str != null ? str : JSONObject.NULL);
        JSONObject jSONObject = new JSONObject();
        if (z) {
            jSONObject.put("season_ticket_holder", z);
        }
        if (jSONObject.length() > 0) {
            postData.put("user_attributes", jSONObject);
        }
        if (jSONArray != null) {
            postData.put("payments", jSONArray);
        }
        if (map != null && map.size() > 0) {
            for (String str5 : map.keySet()) {
                Object obj2 = map.get(str5);
                if (obj2 instanceof Map) {
                    postData.put(str5, new JSONObject((Map) obj2));
                } else if (obj2 instanceof List) {
                    postData.put(str5, new JSONArray((Collection) obj2));
                } else {
                    postData.put(str5, obj2);
                }
            }
        }
        return postData;
    }

    public static FMLogicDataManager getInstance() {
        return instance;
    }

    public static FMLogicDataManager initInstance(Application application) {
        FMLogicDataManager fMLogicDataManager = instance;
        if (fMLogicDataManager != null) {
            return fMLogicDataManager;
        }
        try {
            String str = FMData.getInstance().fbmService.fmLogicClassName;
            if (str == null) {
                FMLogicDataManager fMLogicDataManager2 = new FMLogicDataManager(application);
                instance = fMLogicDataManager2;
                return fMLogicDataManager2;
            }
            FMLogicDataManager fMLogicDataManager3 = (FMLogicDataManager) Class.forName(str).getConstructor(Application.class).newInstance(application);
            instance = fMLogicDataManager3;
            return fMLogicDataManager3;
        } catch (Exception e) {
            e.printStackTrace();
            return instance;
        }
    }

    public void activate() {
    }

    public VNError addCartEntry(Cart2Entry cart2Entry) {
        return this.cart.addEntry(cart2Entry);
    }

    public void addListener(FMLogicDataListener fMLogicDataListener) {
        this.listeners.add(fMLogicDataListener);
    }

    public void cancelOrder(Order order, FMCallback fMCallback) {
        FMDataManager.getInstance().cancelOrder(order, fMCallback);
    }

    public boolean containsListener(FMLogicDataListener fMLogicDataListener) {
        return this.listeners.contains(fMLogicDataListener);
    }

    public Cart2 createCart(PTSTOrderData pTSTOrderData, String str, Stand stand, Menu menu, List<Cart2Entry> list) {
        Cart2 cart2 = new Cart2(str, pTSTOrderData, stand, menu, null, null, list);
        this.cart = cart2;
        cart2.addListener(new FMLogicCartListener());
        return this.cart;
    }

    public void deactivate() {
    }

    public Cart2 getCart() {
        return this.cart;
    }

    public String getCurrentPaymentMethodName() {
        return null;
    }

    public int getHttpStaleInSecs() {
        return FMDataManager.getInstance().getHttpStaleInSecs();
    }

    public int getHttpTimeoutInSecs() {
        return FMDataManager.getInstance().getHttpTimeoutInSecs();
    }

    public Order getOrder(String str) {
        return FMDataManager.getInstance().getOrder(str);
    }

    public Order.List getOrders() {
        return FMDataManager.getInstance().getOrders();
    }

    public Order.List getTodayOrders() {
        return FMDataManager.getInstance().getTodayOrders();
    }

    public boolean isSeasonTicketHolder() {
        return false;
    }

    public void loadNutrition(JSONObject jSONObject, FMCallback fMCallback) {
        FMDataManager.getInstance().loadNutrition(jSONObject, fMCallback);
    }

    public void loadOrder(String str, FMCallback fMCallback) {
        FMDataManager.getInstance().loadOrder(str, fMCallback);
    }

    public void loadRecommendations(Cart2 cart2, boolean z, FMCallback fMCallback) {
        loadRecommendations(cart2, new String[0], z, fMCallback);
    }

    public void loadStandMenus(String str, int i, String str2, String str3, String str4, FMCallback fMCallback) {
        FMDataManager.getInstance().loadStandMenus(str, i, str2, str3, str4, fMCallback);
    }

    public void loadStands(int i, int i2, FMCallback fMCallback) {
        FMDataManager.getInstance().loadStands(i, i2, fMCallback);
    }

    public void loadTotal(Cart2 cart2, String str, boolean z, FMCallback fMCallback) {
        FMDataManager.getInstance().loadTotal(cart2, str, z, fMCallback);
    }

    public void notifyListeners(String str, Object obj) {
        for (FMLogicDataListener fMLogicDataListener : this.listeners) {
            if (str.equals("onOrdersChanged")) {
                fMLogicDataListener.onOrdersChanged();
            } else if (str.equals("onOrderAdded")) {
                fMLogicDataListener.onOrderAdded((Order) obj);
            } else if (str.equals("onOrderUpdated")) {
                fMLogicDataListener.onOrderUpdated((Order) obj);
            } else if (str.equals("onOrdersListStatusChanged")) {
                fMLogicDataListener.onOrdersListStatusChanged((Integer) obj);
            } else if (str.equals("onCart2EntryQuantityChanged")) {
                fMLogicDataListener.onCart2EntryQuantityChanged();
            } else if (str.equals("onCart2TotalChanged")) {
                fMLogicDataListener.onCart2TotalChanged();
            } else if (str.equals("onPaymentMethodChanged")) {
                fMLogicDataListener.onPaymentMethodChanged();
            }
        }
    }

    protected void notifyListenersOnUiThread(final String str, final Object obj) {
        Application application;
        if (Utils.Thread.isUiThread() || (application = this.appContext) == null) {
            notifyListeners(str, obj);
        } else {
            Utils.Thread.runOnUiThread(application, new Runnable() { // from class: com.venuenext.vnfmdata.facade.FMLogicDataManager.2
                @Override // java.lang.Runnable
                public void run() {
                    FMLogicDataManager.this.notifyListeners(str, obj);
                }
            });
        }
    }

    public void placeOrder(Cart2 cart2, String str, String str2, String str3, String str4, JSONArray jSONArray, boolean z, Map<String, Object> map, FMCallback fMCallback) {
        FMDataManager.getInstance().placeOrder(constructPostData(cart2, str, str2, str3, str4, z, jSONArray, map), fMCallback);
    }

    public void removeCartEntry(Cart2Entry cart2Entry) {
        this.cart.removeEntry(cart2Entry);
    }

    public void removeListener(FMLogicDataListener fMLogicDataListener) {
        this.listeners.remove(fMLogicDataListener);
    }

    public VNError replaceCartEntry(Cart2Entry cart2Entry) {
        return this.cart.replaceEntry(cart2Entry);
    }

    public void saveProfileInfo(String str, String str2, String str3) {
    }

    public void setCart(Cart2 cart2) {
        this.cart = cart2;
    }

    public void setHttpStaleInSecs(int i) {
        FMDataManager.getInstance().setHttpStaleInSecs(i);
    }

    public void setHttpTimeoutInSecs(int i) {
        FMDataManager.getInstance().setHttpTimeoutInSecs(i);
    }

    public void userOrderStateTransition(String str, FMCallback fMCallback) {
        FMDataManager.getInstance().userOrderStateTransition(str, fMCallback);
    }

    public void loadRecommendations(Cart2 cart2, String[] strArr, boolean z, FMCallback fMCallback) {
        FMDataManager.getInstance().loadRecommendations(cart2, strArr, z, fMCallback);
    }

    public void userOrderStateTransition(String str, Map map, FMCallback fMCallback) {
        FMDataManager.getInstance().userOrderStateTransition(str, map, fMCallback);
    }
}
