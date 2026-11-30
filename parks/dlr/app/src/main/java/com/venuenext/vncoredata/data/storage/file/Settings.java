package com.venuenext.vncoredata.data.storage.file;

import android.app.Application;
import android.content.Context;
import android.location.Location;
import android.net.wifi.WifiInfo;
import android.net.wifi.WifiManager;
import android.os.Build;
import android.preference.PreferenceManager;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import com.venuenext.vncoredata.CoreDataModule;
import com.venuenext.vncoredata.data.DataActivity;
import com.venuenext.vncoredata.data.storage.StorageUtil;
import com.venuenext.vncoredata.utils.Utils;
import com.wdpr.ee.ra.rahybrid.util.Constants;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
@Instrumented
public class Settings extends DataActivity {
    private static final String LOCATION_PREFIX = "last_known_location_";
    protected static Settings g_Instance;
    protected String m_ApplicationName;
    protected String m_ApplicationVersion;
    protected Context m_Context;
    protected JSONObject m_Data;
    private String m_DeviceMacAddress;
    private String m_DeviceName;
    protected String m_KeyPrefix;

    public static class Listener extends DataActivity.Listener {
        public void onMyInfoDataStatusChanged() {
        }

        public void onSeasonTicketHolderChanged() {
        }

        public void onTMAccountChanged() {
        }

        public void onTMUserEmailChanged() {
        }
    }

    public Settings(Application application, String str, String str2) {
        super(application);
        this.m_DeviceName = null;
        this.m_DeviceMacAddress = null;
        this.m_Context = application;
        this.m_ApplicationName = str;
        this.m_ApplicationVersion = str2;
        this.m_KeyPrefix = null;
        this.m_Data = null;
    }

    public static void clearInstance() {
        g_Instance = null;
    }

    private JSONObject cloneJSONObject(JSONObject jSONObject) {
        JSONArray jSONArrayNames;
        if (jSONObject == null || (jSONArrayNames = jSONObject.names()) == null) {
            return null;
        }
        int length = jSONArrayNames.length();
        String[] strArr = new String[length];
        for (int i = 0; i < length; i++) {
            strArr[i] = jSONArrayNames.optString(i);
        }
        try {
            return new JSONObject(jSONObject, strArr);
        } catch (JSONException e) {
            FileStorage.getInstance().notifyListeners("onCaughtException", e);
            return null;
        }
    }

    public static Settings getInstance() {
        return g_Instance;
    }

    public static Settings initInstance(Application application, String str, String str2) {
        try {
            Settings settings = (Settings) Class.forName(CoreDataModule.getInstance().getCoreDataService().settingsClassName).getConstructor(Application.class, String.class, String.class).newInstance(application, str, str2);
            g_Instance = settings;
            return settings;
        } catch (Exception unused) {
            Settings settings2 = new Settings(application, str, str2);
            g_Instance = settings2;
            return settings2;
        }
    }

    public String UIConfigSpecialModeValue() {
        return getString("ui_config_special_mode_value");
    }

    public boolean UIConfigSpecialModeValueBoolean() {
        return getBoolean("ui_config_special_mode_value_boolean");
    }

    protected void commit() {
        synchronized (this.m_Data) {
            try {
                JSONObject jSONObject = this.m_Data;
                if (jSONObject != null) {
                    JSONObject jSONObjectCloneJSONObject = cloneJSONObject(jSONObject);
                    FileStorage.getInstance().setData(FileStorage.DataType.SETTINGS, jSONObjectCloneJSONObject != null ? JSONObjectInstrumentation.toString(jSONObjectCloneJSONObject) : null);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public String getApplicationName() {
        return this.m_ApplicationName;
    }

    public String getApplicationVersion() {
        return this.m_ApplicationVersion;
    }

    public String getAttendedEvent() {
        return getString("event_attended");
    }

    public boolean getBoolean(String str) {
        if (this.m_Data == null) {
            load();
        }
        return this.m_Data.optBoolean(makeKey(str), false);
    }

    public String getCachedAppName() {
        return getString("app_name");
    }

    public boolean getCanopyAuthenticated() {
        return getBoolean("canopy_user_authenticated");
    }

    public String getConfigLocation() {
        return getString("config_location", "unknown");
    }

    public String getConfigPhase() {
        return getString("config_phase", "none");
    }

    @Override // com.venuenext.vncoredata.data.DataActivity
    public Context getContext() {
        return this.m_Context;
    }

    public int getDefaultCamera() {
        return getInt("default_camera", -1);
    }

    public String getDeviceMacAddress() {
        String str = this.m_DeviceMacAddress;
        if (str == null || str.length() == 0) {
            String string = getString("device_mac_address");
            this.m_DeviceMacAddress = string;
            if (string == null || string.length() == 0) {
                WifiManager wifiManager = (WifiManager) this.m_Context.getSystemService("wifi");
                WifiInfo connectionInfo = wifiManager == null ? null : wifiManager.getConnectionInfo();
                String macAddress = connectionInfo != null ? connectionInfo.getMacAddress() : null;
                if (macAddress != null && macAddress.length() > 0) {
                    this.m_DeviceMacAddress = macAddress;
                    putString("device_mac_address", macAddress);
                }
            }
        }
        return this.m_DeviceMacAddress;
    }

    public String getDeviceName() {
        String str = this.m_DeviceName;
        if (str == null || str.length() == 0) {
            String string = getString("device_name");
            this.m_DeviceName = string;
            if (string == null || string.length() == 0) {
                String str2 = Build.MANUFACTURER;
                String str3 = Build.MODEL;
                if (str3.toUpperCase().startsWith(str2.toUpperCase())) {
                    this.m_DeviceName = str3;
                } else {
                    this.m_DeviceName = str2 + Constants.SINGLE_SPACE + str3;
                }
                String str4 = this.m_DeviceName;
                if (str4 != null && str4.length() > 0) {
                    char cCharAt = this.m_DeviceName.charAt(0);
                    if (!Character.isUpperCase(cCharAt)) {
                        this.m_DeviceName = Character.toUpperCase(cCharAt) + this.m_DeviceName.substring(1);
                    }
                    putString("device_name", this.m_DeviceName);
                }
            }
        }
        return this.m_DeviceName;
    }

    public String getEnvironment() {
        return getString(StorageUtil.StorageKeyNames.ENVIRONMENT);
    }

    public int getEventStatus() {
        return getInt("event_status", 0);
    }

    public String getEventStatusStr() {
        return getString("event_status_str");
    }

    protected String getExternalSecretId() {
        return getString("external_secret_id");
    }

    protected String getExternalUserToken() {
        return getString("external_user_token");
    }

    public String getFindAndSubscribeEventUuid() {
        return getString("find_and_subscribe_reported_event_uuid");
    }

    public String getFlickrData() {
        return getString("flickr_data");
    }

    public String getGameEventFilter(String str) {
        return getString(String.format("game_event_selected_filter_%s", str), Utils.Str.EMPTY_STRING);
    }

    public boolean getHasDinePlan() {
        return getBoolean("has_dine_plan");
    }

    public String getIGData() {
        return getString("instagram_data");
    }

    public int getInt(String str, int i) {
        if (this.m_Data == null) {
            load();
        }
        return this.m_Data.optInt(makeKey(str), i);
    }

    public JSONObject getLastFanEngagementGame() {
        String string = getString("last_fan_engagement_game");
        if (string == null) {
            return null;
        }
        try {
            return new JSONObject(string);
        } catch (JSONException e) {
            FileStorage.getInstance().notifyListeners("onCaughtException", e);
            e.printStackTrace();
            return null;
        }
    }

    public Location getLastKnownLocation() {
        String string = getString("last_known_location_provider");
        if (string == null) {
            return null;
        }
        Location location = new Location(string);
        location.setLatitude(Double.valueOf(getString("last_known_location_latitude")).doubleValue());
        location.setLongitude(Double.valueOf(getString("last_known_location_longitude")).doubleValue());
        location.setAltitude(Double.valueOf(getString("last_known_location_altitude")).doubleValue());
        return location;
    }

    public String getLastLocation() {
        return getString("last_location");
    }

    public String getLastRequestedConfig() {
        return getString("last_requested_config");
    }

    public String getLinkedAccountData(String str) {
        return getString(str + "social_network");
    }

    @Override // com.venuenext.vncoredata.data.DataActivity
    protected Class<Listener> getListenerClass() {
        return Listener.class;
    }

    public String getLocationId() {
        return getString("location_id");
    }

    public long getLong(String str, long j) {
        if (this.m_Data == null) {
            load();
        }
        return this.m_Data.optLong(makeKey(str), j);
    }

    public String getLoyaltyWalkupCode() {
        return getString("loyalty_walkup");
    }

    public String getMeetUp() {
        return getString("meet_up");
    }

    public String getNavigationStaticOrigin() {
        return getString("navigation_static_origin");
    }

    public String getNinersUserEmail() {
        return getString("niners_email");
    }

    public String getParkSpot() {
        return getString("spot");
    }

    public String getPreviewMode() {
        return getString("ui_config_preview_mode", null);
    }

    public String getProfilePic() {
        return getString("profile_pic");
    }

    public String getReportedAvailAppVersion() {
        return getString("reported_avail_app_version", Utils.Str.EMPTY_STRING);
    }

    public String getSettingKeyPrefix() {
        return this.m_KeyPrefix;
    }

    public String getString(String str, String str2) {
        if (this.m_Data == null) {
            load();
        }
        return this.m_Data.optString(makeKey(str), str2);
    }

    public JSONObject getTMAccount() {
        String string = getString("tm_account");
        try {
            return string != null ? new JSONObject(string) : new JSONObject();
        } catch (JSONException e) {
            FileStorage.getInstance().notifyListeners("onCaughtException", e);
            return new JSONObject();
        }
    }

    public JSONObject getTicketAccount() {
        String string = getString("ticket_account");
        try {
            return string != null ? new JSONObject(string) : new JSONObject();
        } catch (JSONException e) {
            FileStorage.getInstance().notifyListeners("onCaughtException", e);
            return new JSONObject();
        }
    }

    public String getTicketmasterUserAccountNumber() {
        return getString("ticketmaster_account_number");
    }

    public String getTicketmasterUserEmail() {
        return getString("ticketmaster_email");
    }

    public String getTickets() {
        return getString("tickets");
    }

    public String getUIConfig() {
        return getString("ui_config");
    }

    public String getUIConfigAll() {
        return getString("ui_config_all");
    }

    public String getUIConfigDefaultMode() {
        return getString("ui_config_default_mode");
    }

    public String getUIConfigSelectedEntry() {
        return getString("ui_config_selected_entry");
    }

    public String getUiConfigName() {
        return getString("ui_config_name");
    }

    public boolean getUseAccessible() {
        return getBoolean("accessible");
    }

    public String getUserCCPassword() {
        return getString("cc_password");
    }

    public String getUserCCPin() {
        return getString("cc_pin");
    }

    public String getUserCCTracke() {
        return getString("user_freedom_pay_tracke");
    }

    public String getUserEmail() {
        return getString("user_email");
    }

    public String getUserOrdersEmail() {
        return getString("user_orders_email");
    }

    public String getUserSeatVenueUuid() {
        return getString("stadium_seat_venue_uuid");
    }

    protected String getUserSecret() {
        return getString("user_secret");
    }

    public String getUserStadiumSeat() {
        return getString("stadium_seat");
    }

    protected String getUserToken() {
        return getString("user_token", null);
    }

    public String getUserUUID() {
        return getString("user_uuid");
    }

    public boolean has(String str) {
        if (this.m_Data == null) {
            load();
        }
        return this.m_Data.has(makeKey(str));
    }

    public boolean isFirstLaunchIntroComplete() {
        return getBoolean("first_launch_into_complete");
    }

    public boolean isLoyaltyLogoutForced() {
        return getBoolean("loyalty_logout_forced");
    }

    public boolean isMyInfoFilled() {
        return getBoolean("my_info_filled");
    }

    public boolean isPostUIConfigProcessed() {
        return getBoolean("post_ui_config_processed");
    }

    public boolean isTrackerOn() {
        return getBoolean("tracker");
    }

    public boolean isUsingTestData() {
        return getBoolean("use_test_data");
    }

    protected void load() {
        if (this.m_Data == null) {
            Object data = FileStorage.getInstance().getData(FileStorage.DataType.SETTINGS);
            if (data == null) {
                this.m_Data = new JSONObject(PreferenceManager.getDefaultSharedPreferences(getContext()).getAll());
                commit();
            } else {
                try {
                    this.m_Data = new JSONObject((String) data);
                } catch (JSONException e) {
                    FileStorage.getInstance().notifyListeners("onCaughtException", e);
                }
            }
        }
    }

    protected String makeKey(String str) {
        String str2 = this.m_KeyPrefix;
        return str2 != null ? str2.concat(str) : str;
    }

    public void populateUserEmailWithTM(String str) {
        String userEmail = getUserEmail();
        if (userEmail == null || userEmail.isEmpty()) {
            putString("user_email", str);
            notifyListeners("onTMAccountChanged");
        }
    }

    public void putBoolean(String str, boolean z) {
        if (this.m_Data == null) {
            load();
        }
        try {
            String strMakeKey = makeKey(str);
            if (this.m_Data.optBoolean(strMakeKey, false) != z) {
                this.m_Data.put(strMakeKey, z);
                commit();
            }
        } catch (JSONException e) {
            FileStorage.getInstance().notifyListeners("onCaughtException", e);
        }
    }

    public void putGameEventFilter(String str, String str2) {
        putString(String.format("game_event_selected_filter_%s", str2), str);
    }

    public void putInt(String str, int i) {
        if (this.m_Data == null) {
            load();
        }
        try {
            String strMakeKey = makeKey(str);
            if (this.m_Data.optInt(strMakeKey) != i) {
                this.m_Data.put(strMakeKey, i);
                commit();
            }
        } catch (JSONException e) {
            FileStorage.getInstance().notifyListeners("onCaughtException", e);
        }
    }

    public void putLong(String str, long j) {
        if (this.m_Data == null) {
            load();
        }
        try {
            String strMakeKey = makeKey(str);
            if (this.m_Data.optLong(strMakeKey) != j) {
                this.m_Data.put(strMakeKey, j);
                commit();
            }
        } catch (JSONException e) {
            FileStorage.getInstance().notifyListeners("onCaughtException", e);
        }
    }

    public void putString(String str, String str2) {
        if (this.m_Data == null) {
            load();
        }
        try {
            String strMakeKey = makeKey(str);
            String strOptString = this.m_Data.optString(strMakeKey, null);
            if (str2 == null) {
                if (strOptString != null) {
                    this.m_Data.remove(strMakeKey);
                    commit();
                    return;
                }
                return;
            }
            if (strOptString != null && strOptString.equals(str2)) {
                return;
            }
            this.m_Data.put(strMakeKey, str2);
            commit();
        } catch (JSONException e) {
            FileStorage.getInstance().notifyListeners("onCaughtException", e);
        }
    }

    public void remove(String str) {
        if (this.m_Data == null) {
            load();
        }
        String strMakeKey = makeKey(str);
        if (this.m_Data.has(strMakeKey)) {
            this.m_Data.remove(strMakeKey);
            commit();
        }
    }

    public void reset() {
        this.m_Data = new JSONObject();
        commit();
    }

    public void setAttendedEvent(String str) {
        putString("event_attended", str);
    }

    public void setCachedAppName(String str) {
        putString("app_name", str);
    }

    public void setCanopyAuthenticated(boolean z) {
        putBoolean("canopy_user_authenticated", z);
    }

    public void setConfigLocation(String str) {
        putString("config_location", str);
    }

    public void setConfigPhase(String str) {
        putString("config_phase", str);
    }

    public void setDefaultCamera(int i) {
        putInt("default_camera", i);
    }

    public void setDeviceMacAddress(String str) {
        if (str == null || str.length() <= 0 || Utils.Str.equals(this.m_DeviceMacAddress, str)) {
            return;
        }
        this.m_DeviceMacAddress = str;
        putString("device_mac_address", str);
    }

    public void setEnvironment(String str) {
        putString(StorageUtil.StorageKeyNames.ENVIRONMENT, str);
    }

    public void setEventStatus(int i, String str) {
        if (i != 0) {
            putInt("event_status", i);
            putString("event_status_str", str);
        } else {
            remove("event_status");
            remove("event_status_str");
        }
    }

    protected void setExternalSecretId(String str) {
        putString("external_secret_id", str);
    }

    protected void setExternalUserToken(String str) {
        putString("external_user_token", str);
    }

    public void setFindAndSubscribeEventUuid(String str) {
        putString("find_and_subscribe_reported_event_uuid", str);
    }

    public void setFirstLaunchIntroComplete(boolean z) {
        putBoolean("first_launch_into_complete", z);
    }

    public void setFlickrData(String str) {
        putString("flickr_data", str);
    }

    public void setHasDinePlan(boolean z) {
        putBoolean("has_dine_plan", z);
    }

    public void setIGData(String str) {
        putString("instagram_data", str);
    }

    public void setLastFanEngagementGame(JSONObject jSONObject) {
        putString("last_fan_engagement_game", jSONObject == null ? Utils.Str.EMPTY_STRING : JSONObjectInstrumentation.toString(jSONObject));
    }

    public void setLastKnownLocation(Location location) {
        if (location == null) {
            putString("last_known_location_provider", null);
            return;
        }
        Location jsonFriendlyLocation = Utils.Location.getJsonFriendlyLocation(location);
        putString("last_known_location_provider", jsonFriendlyLocation.getProvider());
        putString("last_known_location_latitude", String.valueOf(jsonFriendlyLocation.getLatitude()));
        putString("last_known_location_longitude", String.valueOf(jsonFriendlyLocation.getLongitude()));
        putString("last_known_location_altitude", String.valueOf(jsonFriendlyLocation.getAltitude()));
    }

    public void setLastLocation(String str) {
        putString("last_location", str);
    }

    public void setLastRequestedConfig(String str) {
        putString("last_requested_config", str);
    }

    public void setLinkedAccountData(String str, String str2) {
        putString(str + "social_network", str2);
    }

    public void setLocationId(String str) {
        putString("location_id", str);
    }

    public void setLoyaltyLogoutForced(boolean z) {
        putBoolean("loyalty_logout_forced", z);
    }

    public void setLoyaltyWalkupCode(String str) {
        putString("loyalty_walkup", str);
    }

    public void setMeetUp(String str) {
        putString("meet_up", str);
    }

    public void setMyInfoFilled(boolean z) {
        putBoolean("my_info_filled", z);
        notifyListenersOnUiThread("onMyInfoDataStatusChanged");
    }

    public void setNavigationStaticOrigin(String str) {
        putString("navigation_static_origin", str);
    }

    public void setNinersUserEmail(String str) {
        putString("niners_email", str);
    }

    public void setParkSpot(String str) {
        putString("spot", str);
    }

    public void setPostUIConfigProcessed(boolean z) {
        putBoolean("post_ui_config_processed", z);
    }

    public void setPreviewMode(String str) {
        putString("ui_config_preview_mode", str);
    }

    public void setProfilePic(String str) {
        putString("profile_pic", str);
    }

    public void setReportedAvailAppVersion(String str) {
        putString("reported_avail_app_version", str);
    }

    public void setSettingKeyPrefix(String str) {
        this.m_KeyPrefix = str;
    }

    public void setTMAccount(JSONObject jSONObject) {
        putString("tm_account", jSONObject != null ? JSONObjectInstrumentation.toString(jSONObject) : null);
        notifyListeners("onTMAccountChanged");
    }

    public void setTicketAccount(JSONObject jSONObject) {
        putString("ticket_account", jSONObject != null ? JSONObjectInstrumentation.toString(jSONObject) : null);
        notifyListeners("onTMAccountChanged");
    }

    public void setTicketmasterUserAccountNumber(String str) {
        putString("ticketmaster_account_number", str);
    }

    public void setTicketmasterUserEmail(String str) {
        putString("ticketmaster_email", str);
        notifyListeners("onTMUserEmailChanged");
    }

    public void setTickets(String str) {
        putString("tickets", str);
    }

    public void setTrackerOn(boolean z) {
        putBoolean("tracker", z);
    }

    public void setUIConfig(String str) {
        putString("ui_config", str);
    }

    public void setUIConfigAll(String str) {
        putString("ui_config_all", str);
    }

    public void setUIConfigDefaultMode(String str) {
        putString("ui_config_default_mode", str);
    }

    public void setUIConfigSelectedEntry(String str) {
        putString("ui_config_selected_entry", str);
    }

    public void setUIConfigSpecialModeValue(String str) {
        putString("ui_config_special_mode_value", str);
    }

    public void setUiConfigName(String str) {
        putString("ui_config_name", str);
    }

    public void setUseAccessible(boolean z) {
        putBoolean("accessible", z);
    }

    public void setUserCCPassword(String str) {
        putString("cc_password", str);
    }

    public void setUserCCPin(String str) {
        putString("cc_pin", str);
    }

    public void setUserCCTracke(String str) {
        putString("user_freedom_pay_tracke", str);
    }

    public void setUserEmail(String str) {
        putString("user_email", str);
    }

    public void setUserOrdersEmail(String str) {
        putString("user_orders_email", str);
    }

    public void setUserSeatVenueUuid(String str) {
        putString("stadium_seat_venue_uuid", str);
    }

    protected void setUserSecret(String str) {
        putString("user_secret", str);
    }

    public void setUserStadiumSeat(String str) {
        putString("stadium_seat", str);
    }

    protected void setUserToken(String str) {
        putString("user_token", str);
    }

    protected void setUserUUID(String str) {
        putString("user_uuid", str);
    }

    public void setUsingTestData(boolean z) {
        putBoolean("use_test_data", z);
    }

    public void setUIConfigSpecialModeValue(boolean z) {
        putBoolean("ui_config_special_mode_value_boolean", z);
    }

    public String getString(String str) {
        return getString(str, null);
    }
}
