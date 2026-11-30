package com.venuenext.vnfmdata.data;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.SystemClock;
import com.android.volley.p;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.JSONArrayInstrumentation;
import com.venuenext.vncoredata.MessageDispatcher;
import com.venuenext.vncoredata.data.DataActivity;
import com.venuenext.vncoredata.data.Environments;
import com.venuenext.vncoredata.data.User;
import com.venuenext.vncoredata.data.WebSocketActivity;
import com.venuenext.vncoredata.data.http.Http;
import com.venuenext.vncoredata.data.http.Requests;
import com.venuenext.vncoredata.data.storage.file.FileStorage;
import com.venuenext.vncoredata.utils.Utils;
import com.venuenext.vncoredata.utils.VenueNextLog;
import com.venuenext.vnfmdata.FMData;
import com.venuenext.vnfmdata.facade.FMDataManager;
import com.venuenext.vnlocationservice.Analytics;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Timer;
import java.util.TimerTask;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public class Orders extends DataActivity {
    protected static Orders g_Instance;
    protected Data.Listener m_DataListner;
    protected WebSocketActivity.Listener m_GameListner;
    protected OrdersData m_OrdersData;

    private static abstract class Data {
        protected String contentTag;
        protected Object m_Data;
        protected Listener m_Listener;
        protected Http.JsonRequest m_Request;
        protected int m_Status;
        protected Type m_Type;
        protected String requestTag;

        public static class Listener {
            public void onDataChanged(Data data) {
            }

            public void onStatusChanged(Data data) {
            }
        }

        protected enum Type {
            Vendor,
            POI,
            Order,
            Section
        }

        protected Data(Type type, Listener listener) {
            this.m_Type = type;
            this.m_Listener = listener;
        }

        protected boolean canLoad() {
            Environments.Environment environment = Environments.getInstance().getEnvironment();
            return (environment == null || environment.getStadiumHost() == null || User.getInstance().getUserAuthProvider() == null) ? false : true;
        }

        protected void clear() {
            Http.JsonRequest jsonRequest = this.m_Request;
            if (jsonRequest != null) {
                jsonRequest.cancel();
                this.m_Request = null;
            }
            this.m_Data = null;
            this.contentTag = null;
            this.requestTag = null;
            this.m_Status = 0;
        }

        protected void didLoad(Http.ObjectQueryResponse objectQueryResponse) {
            this.m_Request = null;
            if (objectQueryResponse.getError() != null) {
                setStatus(4);
                return;
            }
            this.contentTag = objectQueryResponse.getETag();
            this.requestTag = objectQueryResponse.getResponseHeaderValue("VenueNextRequestTag");
            Object objDoLoad = doLoad(objectQueryResponse);
            this.m_Data = objDoLoad;
            setStatus(objDoLoad != null ? 3 : 4);
        }

        protected abstract Object doLoad(Http.ObjectQueryResponse objectQueryResponse);

        public int getStatus() {
            return this.m_Status;
        }

        public Type getType() {
            return this.m_Type;
        }

        protected abstract String getUrl();

        protected boolean isLoading() {
            return this.m_Request != null;
        }

        public void load() {
            if (canLoad()) {
                Http.JsonRequest jsonRequest = new Http.JsonRequest(getUrl(), User.getInstance().getUserAuthProvider(), new p.b<Http.ObjectQueryResponse>() { // from class: com.venuenext.vnfmdata.data.Orders.Data.1
                    public void onResponse(Http.ObjectQueryResponse objectQueryResponse) {
                        Data.this.didLoad(objectQueryResponse);
                    }
                });
                this.m_Request = jsonRequest;
                jsonRequest.addContentTag(this.contentTag);
                this.m_Request.addHeader("VenueNextSinceRequestTag", this.requestTag);
                Requests.getInstance().getQueue().add(this.m_Request);
                setStatus(2);
            }
        }

        public void refresh() {
            if (this.m_Request == null && canLoad()) {
                load();
            }
        }

        protected void setStatus(int i) {
            if (this.m_Status != i) {
                this.m_Status = i;
                Listener listener = this.m_Listener;
                if (listener != null) {
                    listener.onStatusChanged(this);
                }
            }
        }
    }

    public static class Listener extends DataActivity.Listener {
        public void onOrderAdded(Order order) {
        }

        public void onOrderUpdated(Order order) {
        }

        public void onOrdersChanged() {
        }

        public void onOrdersListStatusChanged(Integer num) {
        }
    }

    @Instrumented
    private static class OrdersData extends Data {
        private long analyticsPollInterval;
        private boolean analyticsPollStarted;
        protected Context m_Context;
        protected long m_PollTime;
        protected Timer m_PollTimer;

        public OrdersData(Context context, Data.Listener listener) {
            super(Data.Type.Order, listener);
            this.analyticsPollStarted = false;
            this.analyticsPollInterval = 0L;
            this.m_Context = context;
        }

        private Order.List mergeOrders(Order.List list, Order.List list2) {
            if (list == null || list.isEmpty()) {
                return list2;
            }
            ArrayList<Integer> arrayList = new ArrayList();
            HashMap map = new HashMap();
            for (int i = 0; i < list.size(); i++) {
                Order order = list.get(i);
                if (order.getOrderUuid() != null) {
                    map.put(order.getOrderUuid(), Integer.valueOf(i + 1));
                } else {
                    arrayList.add(Integer.valueOf(i + 1));
                }
            }
            for (Order order2 : list2) {
                Integer num = 0;
                if (order2.getOrderUuid() == null) {
                    for (Integer num2 : arrayList) {
                        if (list.get(num2.intValue() - 1).getDateCreated().equals(order2.getDateCreated())) {
                            num = num2;
                            break;
                        }
                    }
                } else {
                    num = (Integer) map.get(order2.getOrderUuid());
                }
                if (num == null || num.intValue() <= 0) {
                    list.add(order2);
                } else {
                    list.set(num.intValue() - 1, order2);
                }
            }
            return list;
        }

        void addOrder(Order order) {
            Order.List list = getList();
            if (list == null) {
                list = new Order.List();
                this.m_Data = list;
            }
            list.add(0, order);
            Data.Listener listener = this.m_Listener;
            if (listener != null) {
                listener.onDataChanged(this);
            }
            updatePollTimer();
        }

        @Override // com.venuenext.vnfmdata.data.Orders.Data
        protected void clear() {
            super.clear();
            clearPollTimer();
        }

        protected void clearPollTimer() {
            if (this.analyticsPollStarted) {
                this.analyticsPollStarted = false;
                this.analyticsPollInterval = 0L;
                Analytics.getInstance().send(Analytics.Categories.F_AND_B, Analytics.Actions.FM_POLLING, new Analytics.Property[]{new Analytics.Property(Analytics.Properties.POLLING_STATUS, "stopped"), new Analytics.Property(Analytics.Properties.POLLING_INTERVAL_MILLISEC, this.analyticsPollInterval)});
            }
            if (this.m_PollTimer != null) {
                VenueNextLog.d(this, "Clear refresh timer");
                this.m_PollTimer.cancel();
                this.m_PollTimer = null;
                this.m_PollTime = 0L;
            }
        }

        @Override // com.venuenext.vnfmdata.data.Orders.Data
        protected void didLoad(Http.ObjectQueryResponse objectQueryResponse) {
            super.didLoad(objectQueryResponse);
            if (this.m_Status == 3 && objectQueryResponse.getList() != null) {
                FileStorage fileStorage = FileStorage.getInstance();
                FileStorage.DataType dataType = FileStorage.DataType.ORDERS;
                JSONArray list = objectQueryResponse.getList();
                fileStorage.setData(dataType, list == null ? list.toString() : JSONArrayInstrumentation.toString(list));
            }
            updatePollTimer();
        }

        @Override // com.venuenext.vnfmdata.data.Orders.Data
        protected Object doLoad(Http.ObjectQueryResponse objectQueryResponse) {
            Order.List listFromJSON = Order.List.fromJSON(objectQueryResponse.getList());
            Order.List list = getList();
            return listFromJSON == null ? list : mergeOrders(list, listFromJSON);
        }

        public synchronized Order.List getList() {
            Object obj;
            obj = this.m_Data;
            return (obj == null || !(obj instanceof Order.List)) ? null : (Order.List) obj;
        }

        @Override // com.venuenext.vnfmdata.data.Orders.Data
        protected String getUrl() {
            Environments.Environment environment = Environments.getInstance().getEnvironment();
            return String.format("%s%s/orders.json", environment != null ? environment.getStadiumHost() : null, FMData.getInstance().fbmService.ordersApiVersion);
        }

        public void loadOrdersFromStorage() {
            Object data = FileStorage.getInstance().getData(FileStorage.DataType.ORDERS);
            if (data == null || !(data instanceof String)) {
                return;
            }
            try {
                this.m_Data = Order.List.fromJSON(new JSONArray((String) data));
            } catch (JSONException e) {
                e.printStackTrace();
            }
        }

        protected void onPollTimer() {
            long j = this.m_PollTime;
            if (0 >= j || j >= SystemClock.elapsedRealtime()) {
                return;
            }
            if (!this.analyticsPollStarted) {
                this.analyticsPollStarted = true;
                Analytics.getInstance().send(Analytics.Categories.F_AND_B, Analytics.Actions.FM_POLLING, new Analytics.Property[]{new Analytics.Property(Analytics.Properties.POLLING_STATUS, "started"), new Analytics.Property(Analytics.Properties.POLLING_INTERVAL_MILLISEC, this.analyticsPollInterval)});
            }
            VenueNextLog.d(this, "on refresh timer");
            this.m_PollTime = 0L;
            if (isLoading()) {
                return;
            }
            refresh();
        }

        public void updateOrder(Order order) {
            Order.List list = getList();
            if (list != null) {
                Order order2 = list.getOrder(order.getOrderUuid());
                VenueNextLog.d(this, "orderForRemove" + order2);
                list.remove(order2);
                list.add(0, order);
            } else {
                StringBuilder sb = new StringBuilder();
                sb.append("(Unexpected case)Stadium.UpdateOrder.getList == Null: This was causing an Exception : m_Data != null =");
                sb.append(this.m_Data != null);
                VenueNextLog.d(this, sb.toString());
            }
            Data.Listener listener = this.m_Listener;
            if (listener != null) {
                listener.onDataChanged(this);
            }
            updatePollTimer();
        }

        public void updatePollTimer() {
            long jMin;
            long stadiumOrdersPendingPollInterval;
            long jMin2;
            if (FMData.getInstance().fbmService.usePollService) {
                if (Environments.getInstance() == null || Environments.getInstance().getEnvironment() == null) {
                    jMin = 60;
                    stadiumOrdersPendingPollInterval = 4;
                    jMin2 = 10;
                } else {
                    Environments.Environment environment = Environments.getInstance().getEnvironment();
                    jMin = environment.getStadiumOrdersOpenedPollInterval();
                    stadiumOrdersPendingPollInterval = environment.getStadiumOrdersPendingPollInterval();
                    jMin2 = environment.getStadiumOrdersSocketPollInterval();
                }
                if (2 < getStatus()) {
                    Order.List list = getList();
                    if (list == null || !list.hasPendingAssignedOrders()) {
                        stadiumOrdersPendingPollInterval = 0;
                    }
                    if (list != null && list.hasOpenedOrders()) {
                        if (0 < stadiumOrdersPendingPollInterval) {
                            jMin = Math.min(jMin, stadiumOrdersPendingPollInterval);
                        }
                        stadiumOrdersPendingPollInterval = jMin;
                    }
                    boolean z = true;
                    boolean z2 = WebSocketActivity.getInstance().getSocketStatus() != 2 || getStatus() == 4;
                    if (list == null || (!list.hasOpenedOrders() && !list.hasPendingAssignedOrders())) {
                        z = false;
                    }
                    if (z2 && z) {
                        if (0 < stadiumOrdersPendingPollInterval) {
                            jMin2 = Math.min(jMin2, stadiumOrdersPendingPollInterval);
                        }
                        stadiumOrdersPendingPollInterval = jMin2;
                    }
                } else {
                    stadiumOrdersPendingPollInterval = 0;
                }
                if (0 >= stadiumOrdersPendingPollInterval) {
                    clearPollTimer();
                    return;
                }
                long j = stadiumOrdersPendingPollInterval * 1000;
                if (this.m_PollTimer == null) {
                    VenueNextLog.d(this, "Setup refresh timer");
                    Timer timer = new Timer();
                    this.m_PollTimer = timer;
                    timer.schedule(new TimerTask() { // from class: com.venuenext.vnfmdata.data.Orders.OrdersData.1
                        @Override // java.util.TimerTask, java.lang.Runnable
                        public void run() {
                            Utils.Thread.runOnUiThread(OrdersData.this.m_Context, new Runnable() { // from class: com.venuenext.vnfmdata.data.Orders.OrdersData.1.1
                                @Override // java.lang.Runnable
                                public void run() {
                                    OrdersData.this.onPollTimer();
                                }
                            });
                        }
                    }, 1000L, 1000L);
                }
                this.analyticsPollInterval = j;
                long jElapsedRealtime = SystemClock.elapsedRealtime() + j;
                long j2 = this.m_PollTime;
                if (0 < j2) {
                    jElapsedRealtime = Math.min(j2, jElapsedRealtime);
                }
                this.m_PollTime = jElapsedRealtime;
            }
        }
    }

    public Orders(Application application) {
        super(application);
        this.m_GameListner = new WebSocketActivity.Listener() { // from class: com.venuenext.vnfmdata.data.Orders.1
            private void handleUpdatedOrder(JSONObject jSONObject) {
                String strOptString;
                if (jSONObject == null || (strOptString = jSONObject.optString("id")) == null) {
                    return;
                }
                RequestExecutor.getInstance(null).loadOrder(strOptString, new RequestExecutor.LoadOrderCallback() { // from class: com.venuenext.vnfmdata.data.Orders.1.1
                    @Override // com.venuenext.vnfmdata.data.RequestExecutor.LoadOrderCallback
                    public void onResult(Order order, Http.ObjectQueryResponse objectQueryResponse) {
                        if (order != null) {
                            if (Orders.this.containsOrder(order)) {
                                Orders.this.updateOrder(order);
                            } else {
                                Orders.this.addOrder(order);
                            }
                        }
                    }
                });
            }

            @Override // com.venuenext.vncoredata.data.WebSocketActivity.Listener
            public void onOrdersUpdated(JSONObject jSONObject) {
                handleUpdatedOrder(jSONObject);
            }

            @Override // com.venuenext.vncoredata.data.WebSocketActivity.Listener
            public void onSocketStatusChanged() {
                if (FMData.getInstance().fbmService.usePollService) {
                    Orders.this.m_OrdersData.updatePollTimer();
                }
                if (WebSocketActivity.getInstance().getSocketStatus() == 2) {
                    Orders.this.m_OrdersData.refresh();
                }
            }

            @Override // com.venuenext.vncoredata.data.WebSocketActivity.Listener
            public void onStuckState() {
                super.onStuckState();
                Orders.this.m_OrdersData.refresh();
            }
        };
        this.m_DataListner = new Data.Listener() { // from class: com.venuenext.vnfmdata.data.Orders.2
            @Override // com.venuenext.vnfmdata.data.Orders.Data.Listener
            public void onDataChanged(Data data) {
                Orders.this.onDataContentChanged(data);
            }

            @Override // com.venuenext.vnfmdata.data.Orders.Data.Listener
            public void onStatusChanged(Data data) {
                Orders.this.onDataStatusChanged(data);
            }
        };
        this.m_OrdersData = new OrdersData(getContext(), this.m_DataListner);
    }

    public static void clearInstance() {
        g_Instance = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean containsOrder(Order order) {
        return (order == null || getOrder(order.getOrderUuid()) == null) ? false : true;
    }

    public static Orders getInstance() {
        return g_Instance;
    }

    public static Orders initInstance(Application application) {
        Orders orders = new Orders(application);
        g_Instance = orders;
        return orders;
    }

    @Override // com.venuenext.vncoredata.data.DataActivity, com.venuenext.vncoredata.data.AppActivity
    public void activate() {
        super.activate();
        WebSocketActivity.getInstance().addListener(this.m_GameListner);
    }

    public void addOrder(Order order) {
        this.m_OrdersData.addOrder(order);
        FMDataManager.getInstance().notifyListeners("onOrderAdded", order);
    }

    @Override // com.venuenext.vncoredata.data.DataActivity, com.venuenext.vncoredata.data.AppActivity
    public void clear() {
        super.clear();
        this.m_OrdersData.clear();
    }

    @Override // com.venuenext.vncoredata.data.DataActivity, com.venuenext.vncoredata.data.AppActivity
    public void deactivate() {
        super.deactivate();
        WebSocketActivity.getInstance().removeListener(this.m_GameListner);
    }

    @Override // com.venuenext.vncoredata.data.DataActivity
    protected Class<Listener> getListenerClass() {
        return Listener.class;
    }

    public Order getOrder(String str) {
        OrdersData ordersData;
        if (str == null || (ordersData = this.m_OrdersData) == null || ordersData.getList() == null) {
            return null;
        }
        return this.m_OrdersData.getList().getOrder(str);
    }

    public Order.List getOrders() {
        return this.m_OrdersData.getList();
    }

    public int getOrdersStatus() {
        return this.m_OrdersData.getStatus();
    }

    public Order.List getTodayOrders() {
        Date dateMidnightDate = Utils.DateTime.midnightDate();
        Order.List orders = getOrders();
        Order.List list = new Order.List();
        if (orders != null) {
            for (Order order : orders) {
                if (order.isToday(dateMidnightDate)) {
                    list.addOrder(order);
                }
            }
        }
        return list;
    }

    @Override // com.venuenext.vncoredata.data.DataActivity, com.venuenext.vncoredata.data.AppActivity
    public void initFromStorage() {
        super.initFromStorage();
        if (this.m_StorageSucceeded) {
            return;
        }
        this.m_OrdersData.loadOrdersFromStorage();
        this.m_StorageSucceeded = this.m_OrdersData.getList() != null;
    }

    @Override // com.venuenext.vncoredata.data.DataActivity, com.venuenext.vncoredata.data.AppActivity
    public void initOnline(boolean z) {
        super.initOnline(z);
        if (!z || getStatus() > 1) {
            return;
        }
        this.m_OrdersData.load();
    }

    protected void onDataContentChanged(Data data) {
        if (data.getType() == Data.Type.Order) {
            notifyListenersOnUiThread("onOrdersChanged");
            notifyListeners("onOrdersChanged");
            FMDataManager.getInstance().notifyListeners("onOrdersChanged", null);
            MessageDispatcher.getInstance().notifyModuleForEvent("on_orders_changed", null);
        }
    }

    protected void onDataStatusChanged(Data data) {
        setStatus(data.getStatus());
        if (data.getType() == Data.Type.Order) {
            if (data.getStatus() == 2 || data.getStatus() == 3) {
                notifyListenersOnUiThread("onOrdersChanged");
                notifyListeners("onOrdersChanged");
                FMDataManager.getInstance().notifyListeners("onOrdersChanged", null);
                MessageDispatcher.getInstance().notifyModuleForEvent("on_orders_changed", null);
            }
        }
    }

    @Override // com.venuenext.vncoredata.data.DataActivity, com.venuenext.vncoredata.data.AppActivity
    public void onStop(Activity activity) {
        this.m_OrdersData.clearPollTimer();
    }

    @Override // com.venuenext.vncoredata.data.DataActivity, com.venuenext.vncoredata.data.AppActivity
    public void refresh() {
        super.refresh();
        this.m_OrdersData.refresh();
    }

    public void refreshOrders() {
        this.m_OrdersData.refresh();
    }

    @Override // com.venuenext.vncoredata.data.DataActivity, com.venuenext.vncoredata.data.AppActivity
    public void reload() {
        super.reload();
    }

    @Override // com.venuenext.vncoredata.data.DataActivity
    protected void setStatus(int i) {
        super.setStatus(i);
        FMDataManager.getInstance().notifyListeners("onOrdersListStatusChanged", new Integer(i));
    }

    public void updateOrder(Order order) {
        this.m_OrdersData.updateOrder(order);
        FMDataManager.getInstance().notifyListeners("onOrderUpdated", order);
    }
}
