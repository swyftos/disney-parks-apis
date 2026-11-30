package com.venuenext.vncoredata.data;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.Application;
import com.venuenext.vncoredata.data.storage.StorageUtil;
import com.venuenext.vncoredata.utils.VenueNextLog;
import com.venuenext.vnlocationservice.Analytics;
import java.net.URI;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Timer;
import java.util.TimerTask;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: hkdl-dex\classes7.dex */
@SuppressLint({"DefaultLocale"})
public class WebSocketActivity extends DataActivity implements WebSocket.Listener {
    private static final Long DEFAULT_STUCK_STATE_WINDOW_MILLIS = 60000L;
    protected static WebSocketActivity g_Instance;
    private String closeReason;
    private boolean isStuckRecoveryStrategyEnabled;
    Map<String, Loadable> m_LoadMap;
    protected WebSocket m_WebSocket;
    protected int m_WebSocketStatus;
    private String openReason;
    private Timer stuckStateNotificationTimer;
    private boolean webSocketEnabled;

    public static class Listener extends DataActivity.Listener {
        public void onAdsChanged() {
        }

        public void onEnvironmentUpdated() {
        }

        public void onLightShowChanged(JSONObject jSONObject) {
        }

        public void onLoyaltyQRCodeUpdated() {
        }

        public void onLoyaltyUpdated() {
        }

        public void onMessage(JSONObject jSONObject) {
        }

        public void onNavigationRequest(JSONObject jSONObject) {
        }

        public void onOrdersUpdated(JSONObject jSONObject) {
        }

        public void onPersonasChanged(JSONObject jSONObject) {
        }

        public void onRequestBeaconStrength(JSONObject jSONObject) {
        }

        public void onRequestLocation() {
        }

        public void onSocketStatusChanged() {
        }

        public void onStuckState() {
        }

        public void onTicketsChanged() {
        }

        public void onUIConfigUpdated() {
        }

        public void onUpdate(JSONObject jSONObject) {
        }

        public void onUserLocationChanged(JSONObject jSONObject) {
        }

        public void onVenuesChanged(JSONObject jSONObject) {
        }

        public void onWebsocketConnect(String str) {
        }

        public void onWebsocketError(String str) {
        }

        public void onWebsocketSuccessfullDisconnect(String str) {
        }

        public void onWebsocketUnsuccessfullDisconnect(String str) {
        }

        public void onLoyaltyUpdated(JSONObject jSONObject) {
        }
    }

    private abstract class Loadable {
        public boolean m_AutoLoad;
        public int m_Status = 0;

        public Loadable(boolean z) {
            this.m_AutoLoad = z;
        }

        public abstract void load(JSONObject jSONObject, Object obj) throws JSONException;
    }

    public static class SocketStatus {
        public static final int Connected = 2;
        public static final int Connecting = 1;
        public static final int Failed = 3;
        public static final int Reconnecting = 4;
        public static final int Unknown = 0;
    }

    public WebSocketActivity(Application application) {
        super(application);
        this.m_LoadMap = new HashMap();
        this.webSocketEnabled = true;
        this.isStuckRecoveryStrategyEnabled = true;
        this.stuckStateNotificationTimer = null;
        initLoadable();
    }

    public static void clearInstance() {
        g_Instance = null;
    }

    private void clearStuckStateNotifierTimer() {
        Timer timer = this.stuckStateNotificationTimer;
        if (timer != null) {
            timer.cancel();
            this.stuckStateNotificationTimer = null;
        }
    }

    public static WebSocketActivity getInstance() {
        return g_Instance;
    }

    public static JSONObject getSampleData() {
        try {
            return new JSONObject("{\n\t\"team_matchup\" : [\n\t\t{ \"name\":\"PTS\", \"score_dimension\":\"PPG.AVG.\", \"visiting\" : { \"score\":102}, \"home\" : { \"score\":118} },\n\t\t{ \"name\":\"AST\", \"score_dimension\":\"APG.AVG.\", \"visiting\" : { \"score\":20 }, \"home\" : { \"score\":24 } },\n\t\t{ \"name\":\"DEP\", \"score_dimension\":\"APG.AVG.\", \"visiting\" : { \"score\":34 }, \"home\" : { \"score\":27 } },\n\t\t{ \"name\":\"PTS\", \"score_dimension\":\"XYZ.AVG.\", \"visiting\" : { \"score\":6  }, \"home\" : { \"score\":8  } }\n\t],\n\t\"game_stats\" : [\n\t\t{ \"name\":\"AST\", \"score_dimension\":\"AST.AVG.\", \"visiting\" : { \"score\":150}, \"home\" : { \"score\":223} },\n\t\t{ \"name\":\"EPS\", \"score_dimension\":\"EPS.AVG.\", \"visiting\" : { \"score\":3  }, \"home\" : { \"score\":5  } },\n\t\t{ \"name\":\"BBQ\", \"score_dimension\":\"BBQ.AVG.\", \"visiting\" : { \"score\":210}, \"home\" : { \"score\":156} },\n\t\t{ \"name\":\"LTR\", \"score_dimension\":\"LTR.AVG.\", \"visiting\" : { \"score\":120}, \"home\" : { \"score\":168} },\n\t\t{ \"name\":\"QRT\", \"score_dimension\":\"QTR.AVG.\", \"visiting\" : { \"score\":135}, \"home\" : { \"score\":87 } },\n\t\t{ \"name\":\"MQS\", \"score_dimension\":\"MQS.AVG.\", \"visiting\" : { \"score\":14 }, \"home\" : { \"score\":25 } }\n\t],\n\t\"team_leaders\" : [\n\t\t{ \"name\":\"PTS\", \"score_dimension\":\"PTS\", \"visiting\" : { \"score\":102,  \"player\" : { \"name\":\"John Paul\",      \"icon\":\"sample_team_leader.png\"}}, \"home\" : { \"score\":118,  \"player\" : { \"name\":\"Mark Hennessy\", \"icon\":\"sample_team_leader.png\"}}},\n\t\t{ \"name\":\"AST\", \"score_dimension\":\"AST\", \"visiting\" : { \"score\":23,   \"player\" : { \"name\":\"Edan Rosenberg\", \"icon\":\"sample_team_leader.png\"}}, \"home\" : { \"score\":32,   \"player\" : { \"name\":\"Myles Cagney\",  \"icon\":\"sample_team_leader.png\"}}},\n\t\t{ \"name\":\"REB\", \"score_dimension\":\"REB\", \"visiting\" : { \"score\":3.14, \"player\" : { \"name\":\"Emily Paul\",     \"icon\":\"sample_team_leader.png\"}}, \"home\" : { \"score\":4.20, \"player\" : { \"name\":\"Misho\",         \"icon\":\"sample_team_leader.png\"}}},\n\t\t{ \"name\":\"SSW\", \"score_dimension\":\"SSW\", \"visiting\" : { \"score\":24,   \"player\" : { \"name\":\"Jay Smith\",      \"icon\":\"sample_team_leader.png\"}}, \"home\" : { \"score\":28,   \"player\" : { \"name\":\"Petyo\",         \"icon\":\"sample_team_leader.png\"}}}\n\t],\n\t\"scores\" : [\n\t\t{ \"name\":\"1\", \"visiting\" : { \"score\":27 }, \"home\" : { \"score\":26 } },\n\t\t{ \"name\":\"2\", \"visiting\" : { \"score\":18 }, \"home\" : { \"score\":27 } },\n\t\t{ \"name\":\"3\", \"visiting\" : { \"score\":25 }, \"home\" : { \"score\":18 } },\n\t\t{ \"name\":\"4\", \"visiting\" : { \"score\":31 }, \"home\" : { \"score\":24 } },\n\t\t{ \"name\":\"T\", \"visiting\" : { \"score\":101}, \"home\" : { \"score\":108} }\n\t]\n}");
        } catch (JSONException e) {
            e.printStackTrace();
            return null;
        }
    }

    public static WebSocketActivity initInstance(Application application) {
        WebSocketActivity webSocketActivity = new WebSocketActivity(application);
        g_Instance = webSocketActivity;
        return webSocketActivity;
    }

    private void initLoadable() {
        if (this.m_LoadMap.isEmpty()) {
            boolean z = false;
            this.m_LoadMap.put("reset", new Loadable(z) { // from class: com.venuenext.vncoredata.data.WebSocketActivity.1
                @Override // com.venuenext.vncoredata.data.WebSocketActivity.Loadable
                public void load(JSONObject jSONObject, Object obj) {
                    WebSocketActivity.this.ClearData();
                }
            });
            this.m_LoadMap.put("update", new Loadable(z) { // from class: com.venuenext.vncoredata.data.WebSocketActivity.2
                @Override // com.venuenext.vncoredata.data.WebSocketActivity.Loadable
                public void load(JSONObject jSONObject, Object obj) {
                    WebSocketActivity.this.checkUpdate(jSONObject);
                    WebSocketActivity.this.notifyListenersOnUiThread("onUpdate", jSONObject);
                }
            });
            this.m_LoadMap.put("request", new Loadable(z) { // from class: com.venuenext.vncoredata.data.WebSocketActivity.3
                @Override // com.venuenext.vncoredata.data.WebSocketActivity.Loadable
                public void load(JSONObject jSONObject, Object obj) {
                    WebSocketActivity.this.checkRequest(jSONObject);
                }
            });
        }
    }

    protected static String makeNotifyUrl(String str) {
        Environments.Environment environment = Environments.getInstance().getEnvironment();
        if (environment == null || environment.getNotifyHost() == null || environment.getNotifyHost().length() <= 0) {
            return null;
        }
        return environment.getNotifyHost().concat(str);
    }

    private void scheduleStuckStateNotifierTimer() {
        if (this.stuckStateNotificationTimer == null && this.isStuckRecoveryStrategyEnabled) {
            this.stuckStateNotificationTimer = new Timer();
            this.stuckStateNotificationTimer.schedule(new TimerTask() { // from class: com.venuenext.vncoredata.data.WebSocketActivity.5
                @Override // java.util.TimerTask, java.lang.Runnable
                public void run() {
                    WebSocketActivity webSocketActivity = WebSocketActivity.this;
                    if (webSocketActivity.m_WebSocketStatus >= 3) {
                        webSocketActivity.notifyListenersOnUiThread("onStuckState");
                    }
                }
            }, 0L, DEFAULT_STUCK_STATE_WINDOW_MILLIS.longValue());
        }
    }

    public void ClearData() {
        VenueNextLog.d(this, "Clear data");
    }

    protected String acknowledgeData(JSONObject jSONObject) {
        return acknowledgeData(jSONObject, null);
    }

    @Override // com.venuenext.vncoredata.data.DataActivity, com.venuenext.vncoredata.data.AppActivity
    public void activate() {
        super.activate();
    }

    protected void checkRequest(JSONObject jSONObject) {
        String strOptString;
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("request");
        if (jSONObjectOptJSONObject == null || !jSONObjectOptJSONObject.has("resource") || (strOptString = jSONObjectOptJSONObject.optString("resource")) == null) {
            return;
        }
        if (strOptString.compareToIgnoreCase("user_location") == 0) {
            notifyListenersOnUiThread("onRequestLocation");
        } else if (strOptString.compareToIgnoreCase("beacon_strength") == 0) {
            notifyListenersOnUiThread("onRequestBeaconStrength", jSONObjectOptJSONObject);
        }
    }

    protected void checkUpdate(JSONObject jSONObject) {
        String strOptString;
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("update");
        if (jSONObjectOptJSONObject == null || !jSONObjectOptJSONObject.has("resource") || (strOptString = jSONObjectOptJSONObject.optString("resource")) == null) {
            return;
        }
        if (strOptString.compareToIgnoreCase("orders") == 0) {
            notifyListenersOnUiThread("onOrdersUpdated", jSONObjectOptJSONObject);
            return;
        }
        if (strOptString.compareToIgnoreCase("tickets") == 0) {
            notifyListenersOnUiThread("onTicketsChanged");
            return;
        }
        if (strOptString.compareToIgnoreCase("loyalty") == 0) {
            notifyListenersOnUiThread("onLoyaltyUpdated");
            notifyListenersOnUiThread("onLoyaltyUpdated", jSONObjectOptJSONObject);
            return;
        }
        if (strOptString.compareToIgnoreCase("loyalty_qr_code") == 0) {
            notifyListenersOnUiThread("onLoyaltyQRCodeUpdated");
            return;
        }
        if (strOptString.compareToIgnoreCase("user") == 0) {
            notifyListenersOnUiThread("onUserInfoUpdated", jSONObjectOptJSONObject);
            return;
        }
        if (strOptString.compareToIgnoreCase("ui_config") == 0) {
            notifyListenersOnUiThread("onUIConfigUpdated");
            return;
        }
        if (strOptString.compareToIgnoreCase(StorageUtil.StorageKeyNames.ENVIRONMENT) == 0) {
            notifyListenersOnUiThread("onEnvironmentUpdated");
            return;
        }
        if (strOptString.compareToIgnoreCase("navigation") == 0) {
            notifyListenersOnUiThread("onNavigationRequest", jSONObjectOptJSONObject.optJSONObject(Analytics.DataStore.COLUMN));
            return;
        }
        if (strOptString.compareToIgnoreCase("user_location") == 0) {
            notifyListenersOnUiThread("onUserLocationChanged", jSONObjectOptJSONObject);
            return;
        }
        if (strOptString.compareToIgnoreCase("light_show") == 0) {
            notifyListenersOnUiThread("onLightShowChanged", jSONObjectOptJSONObject);
            return;
        }
        if (strOptString.compareToIgnoreCase("venues") == 0) {
            notifyListenersOnUiThread("onVenuesChanged", jSONObjectOptJSONObject);
        } else if (strOptString.compareToIgnoreCase("personas") == 0) {
            notifyListenersOnUiThread("onPersonasChanged", jSONObjectOptJSONObject);
        } else if (strOptString.compareToIgnoreCase("ads") == 0) {
            notifyListenersOnUiThread("onAdsChanged", jSONObjectOptJSONObject);
        }
    }

    @Override // com.venuenext.vncoredata.data.DataActivity, com.venuenext.vncoredata.data.AppActivity
    public void clear() {
        super.clear();
        exit("Clear");
    }

    @Override // com.venuenext.vncoredata.data.DataActivity, com.venuenext.vncoredata.data.AppActivity
    public void deactivate() {
        super.deactivate();
    }

    public void exit(String str) {
        VenueNextLog.d(this, "Data Exit");
        WebSocket webSocket = this.m_WebSocket;
        if (webSocket != null) {
            this.m_WebSocket = null;
            this.closeReason = str;
            webSocket.disconnect();
            this.m_WebSocketStatus = 0;
        }
    }

    @Override // com.venuenext.vncoredata.data.DataActivity
    protected Class<Listener> getListenerClass() {
        return Listener.class;
    }

    public int getSocketStatus() {
        return this.m_WebSocketStatus;
    }

    @Override // com.venuenext.vncoredata.data.DataActivity, com.venuenext.vncoredata.data.AppActivity
    public void initFromStorage() {
        super.initFromStorage();
    }

    @Override // com.venuenext.vncoredata.data.DataActivity, com.venuenext.vncoredata.data.AppActivity
    public void initOnline(boolean z) {
        super.initOnline(z);
        if (z) {
            start("Start");
        }
    }

    public boolean isStarted() {
        return this.m_WebSocket != null;
    }

    public boolean isWebSocketEnabled() {
        return this.webSocketEnabled;
    }

    @Override // com.venuenext.vncoredata.data.WebSocket.Listener
    public void onConnect() {
        clearStuckStateNotifierTimer();
        if (this.m_WebSocket != null) {
            String userUUID = User.getInstance().getUserUUID();
            if (userUUID != null) {
                this.m_WebSocket.send("ClientId=" + userUUID);
            }
            this.m_WebSocketStatus = 2;
            notifyListenersOnUiThread("onSocketStatusChanged");
            updateStatus();
        }
        notifyListeners("onWebsocketConnect", this.openReason);
    }

    @Override // com.venuenext.vncoredata.data.WebSocket.Listener
    public void onDisconnect(int i, String str) {
        reConnect("Retry");
        scheduleStuckStateNotifierTimer();
        notifyListeners("onWebsocketUnsuccessfullDisconnect", str);
    }

    @Override // com.venuenext.vncoredata.data.WebSocket.Listener
    public void onError(Exception exc) {
        reConnect("Retry");
        scheduleStuckStateNotifierTimer();
        notifyListeners("onWebsocketError", exc.toString());
    }

    @Override // com.venuenext.vncoredata.data.DataActivity, com.venuenext.vncoredata.data.AppActivity
    public void onLowMemory(Activity activity) {
        super.onLowMemory(activity);
    }

    @Override // com.venuenext.vncoredata.data.WebSocket.Listener
    public void onMessage(byte[] bArr) {
    }

    @Override // com.venuenext.vncoredata.data.DataActivity, com.venuenext.vncoredata.data.AppActivity
    public void onStart(Activity activity) {
        super.onStart(activity);
    }

    @Override // com.venuenext.vncoredata.data.DataActivity, com.venuenext.vncoredata.data.AppActivity
    public void onStop(Activity activity) {
        super.onStop(activity);
        exit("Stop");
    }

    @Override // com.venuenext.vncoredata.data.WebSocket.Listener
    public void onSuccessfulDisconnect() {
        notifyListeners("onWebsocketSuccessfullDisconnect", this.closeReason);
    }

    @Override // com.venuenext.vncoredata.data.WebSocket.Listener
    public void onUnseccessfullDisconnect(Exception exc) {
        notifyListeners("onWebsocketUnsuccessfullDisconnect", exc != null ? exc.toString() : null);
    }

    protected void reConnect(final String str) {
        VenueNextLog.d(this, "Try websocket reconnect");
        if (this.m_WebSocket != null) {
            new Timer().schedule(new TimerTask() { // from class: com.venuenext.vncoredata.data.WebSocketActivity.4
                @Override // java.util.TimerTask, java.lang.Runnable
                public void run() {
                    WebSocketActivity webSocketActivity = WebSocketActivity.this;
                    if (webSocketActivity.m_WebSocket != null) {
                        webSocketActivity.m_WebSocketStatus = 4;
                        webSocketActivity.openReason = str;
                        WebSocketActivity.this.m_WebSocket.connect();
                        WebSocketActivity.this.notifyListenersOnUiThread("onSocketStatusChanged");
                        WebSocketActivity.this.updateStatus();
                    }
                }
            }, 5000L);
        }
    }

    @Override // com.venuenext.vncoredata.data.DataActivity, com.venuenext.vncoredata.data.AppActivity
    public void refresh() {
        super.refresh();
    }

    public void send(String str) {
        WebSocket webSocket = this.m_WebSocket;
        if (webSocket == null) {
            return;
        }
        webSocket.send(str);
    }

    public void setEnableStuckWebSocketRecoveryStrategy(boolean z) {
        this.isStuckRecoveryStrategyEnabled = z;
        if (z) {
            return;
        }
        clearStuckStateNotifierTimer();
    }

    public void setWebSocketEnabled(boolean z) {
        if (this.webSocketEnabled != z) {
            this.webSocketEnabled = z;
            if (z) {
                start("Enabled");
            } else {
                exit("Disabled");
            }
        }
    }

    public void start(String str) {
        VenueNextLog.d(this, "Data start");
        if (this.webSocketEnabled && this.m_WebSocket == null) {
            String strMakeNotifyUrl = makeNotifyUrl("ws");
            if (strMakeNotifyUrl != null) {
                this.m_WebSocketStatus = 1;
                WebSocket webSocket = new WebSocket(URI.create(strMakeNotifyUrl), this, null);
                this.m_WebSocket = webSocket;
                this.openReason = str;
                webSocket.connect();
                notifyListenersOnUiThread("onSocketStatusChanged");
                updateStatus();
            }
            updateStatus();
        }
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0034  */
    protected void updateStatus() {
        char c = 0;
        int i = 0;
        for (Loadable loadable : this.m_LoadMap.values()) {
            if (loadable.m_AutoLoad && loadable.m_Status == 2) {
                i++;
            }
        }
        int i2 = this.m_WebSocketStatus;
        char c2 = 1;
        if (i2 == 1) {
            i++;
            c2 = 0;
        } else if (i2 != 2) {
            if (i2 != 3) {
                if (i2 == 4) {
                    i++;
                }
                c2 = 0;
            } else {
                c2 = 0;
                c = 1;
            }
        }
        if (c > 0) {
            setStatus(4);
        } else if (i > 0) {
            setStatus(2);
        } else if (c2 > 0) {
            setStatus(3);
        }
    }

    protected String acknowledgeData(JSONObject jSONObject, Object obj) {
        String next;
        synchronized (this) {
            next = null;
            try {
                try {
                    Iterator<String> itKeys = jSONObject.keys();
                    next = itKeys.hasNext() ? itKeys.next() : null;
                    if (next != null) {
                        VenueNextLog.d(this, String.format("Got key: %s", next));
                        Loadable loadable = this.m_LoadMap.get(next);
                        if (loadable != null) {
                            loadable.load(jSONObject, obj);
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            } catch (Exception unused) {
            }
        }
        return next;
    }

    @Override // com.venuenext.vncoredata.data.WebSocket.Listener
    public void onMessage(String str) {
        clearStuckStateNotifierTimer();
        try {
            JSONObject jSONObject = new JSONObject(str);
            notifyListeners("onMessage", jSONObject);
            acknowledgeData(jSONObject);
        } catch (Exception unused) {
        }
    }
}
