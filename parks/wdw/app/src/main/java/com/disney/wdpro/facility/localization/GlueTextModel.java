package com.disney.wdpro.facility.localization;

import com.disney.wdpro.facility.model.ResortConfigurationModel;
import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public class GlueTextModel implements GlueTextDataMap {

    @SerializedName("accessibility")
    @Expose
    private Map<String, String> accessibility;

    @SerializedName("actionSheet")
    @Expose
    private Map<String, String> actionSheet;

    @SerializedName("androidPermissionsDialogs")
    @Expose
    private Map<String, String> androidPermissionsDialogs;

    @SerializedName("app")
    @Expose
    private Map<String, String> app;

    @SerializedName("calendar")
    @Expose
    private Map<String, String> calendar;

    @SerializedName("checkBox")
    @Expose
    private Map<String, String> checkBox;

    @SerializedName("checkList")
    @Expose
    private Map<String, String> checklist;

    @SerializedName("commons")
    @Expose
    private Map<String, String> commons;

    @SerializedName("confirmPanel")
    @Expose
    private Map<String, String> confirmPanel;

    @SerializedName("couchBase")
    @Expose
    private Map<String, String> couchBase;

    @SerializedName("deviceNotificationsPreferences")
    @Expose
    private Map<String, String> deviceNotificationsPreferences;

    @SerializedName("dineClaim")
    @Expose
    private Map<String, String> dineClaim;

    @SerializedName(ResortConfigurationModel.ERROR_KEY)
    @Expose
    private Map<String, String> error;

    @SerializedName("finderDefaults")
    @Expose
    private Map<String, String> finderDefaults;

    @SerializedName("finderDetail")
    @Expose
    private Map<String, String> finderDetail;

    @SerializedName("finderFilter")
    @Expose
    private Map<String, String> finderFilter;

    @SerializedName("finderList")
    @Expose
    private Map<String, String> finderList;

    @SerializedName("finderMap")
    @Expose
    private Map<String, String> finderMap;

    @SerializedName("finderParkHours")
    @Expose
    private Map<String, String> finderParkHours;

    @SerializedName("finderSearch")
    @Expose
    private Map<String, String> finderSearch;

    @SerializedName("finderWayFinding")
    @Expose
    private Map<String, String> finderWayFinding;

    @SerializedName("firstExperience")
    @Expose
    private Map<String, String> firstExperience;

    @SerializedName("linkToAccount")
    @Expose
    private Map<String, String> linkToAccount;

    @SerializedName("mobileOrder")
    @Expose
    private Map<String, String> mobileOrder;

    @SerializedName("permissions")
    @Expose
    private Map<String, String> permissions;

    @SerializedName("pullToRefresh")
    @Expose
    private Map<String, String> pullToRefresh;

    @SerializedName("resortClaim")
    @Expose
    private Map<String, String> resortClaim;

    @SerializedName("scheduleType")
    @Expose
    private Map<String, String> scheduleType;

    @SerializedName("tabBar")
    @Expose
    private Map<String, String> tabBar;

    @SerializedName("videoPlayer")
    @Expose
    private Map<String, String> videoPlayer;
    private final String APP = "app";
    private final String ERROR = ResortConfigurationModel.ERROR_KEY;
    private final String FINDER_DEFAULTS = "finderDefaults";
    private final String FINDER_DETAIL = "finderDetail";
    private final String FINDER_FILTER = "finderFilter";
    private final String FINDER_LIST = "finderList";
    private final String FINDER_MAP = "finderMap";
    private final String FINDER_PARK_HOURS = "finderParkHours";
    private final String FINDER_SEARCH = "finderSearch";
    private final String FINDER_WAY_FINDING = "finderWayFinding";
    private final String SCHEDULE_TYPE = "scheduleType";
    private final String LINK_TO_ACCOUNT = "linkToAccount";
    private final String ACCESSIBILITY = "accessibility";
    private final String VIDEO_PLAYER = "videoPlayer";
    private final String FIRST_EXPERIENCE = "firstExperience";
    private final String ANDROID_PERMISSIONS_DIALOGS = "androidPermissionsDialogs";
    private final String PERMISSIONS = "permissions";
    private final String CHECKLIST = "checkList";
    private final String COUCHBASE = "couchBase";
    private final String DINE_CLAIM = "dineClaim";
    private final String MOBILE_ORDER = "mobileOrder";
    private final String RESORT_CLAIM = "resortClaim";
    private final String ACTION_SHEET = "actionSheet";
    private final String COMMONS = "commons";
    private final String TAB_BAR = "tabBar";
    private final String CONFIRM_PANEL = "confirmPanel";
    private final String PULL_TO_REFRESH = "pullToRefresh";
    private final String CALENDAR = "calendar";
    private final String CHECK_BOX = "checkBox";
    private final String DEVICE_NOTIFICATIONS_PREFERENCES = "deviceNotificationsPreferences";
    private final HashMap<String, Map<String, String>> glueTextMap = new HashMap<>();

    public Map<String, String> getAccessibility() {
        return this.accessibility;
    }

    public Map<String, String> getActionSheet() {
        return this.actionSheet;
    }

    public Map<String, String> getAndroidPermissionsDialogs() {
        return this.androidPermissionsDialogs;
    }

    public Map<String, String> getApp() {
        return this.app;
    }

    public Map<String, String> getCalendar() {
        return this.calendar;
    }

    public Map<String, String> getCheckBox() {
        return this.checkBox;
    }

    public Map<String, String> getChecklist() {
        return this.checklist;
    }

    public Map<String, String> getCommons() {
        return this.commons;
    }

    public Map<String, String> getConfirmPanel() {
        return this.confirmPanel;
    }

    public Map<String, String> getCouchBase() {
        return this.couchBase;
    }

    public Map<String, String> getDeviceNotificationsPreferences() {
        return this.deviceNotificationsPreferences;
    }

    public Map<String, String> getDineClaim() {
        return this.dineClaim;
    }

    public Map<String, String> getError() {
        return this.error;
    }

    public Map<String, String> getFinderDefaults() {
        return this.finderDefaults;
    }

    public Map<String, String> getFinderDetail() {
        return this.finderDetail;
    }

    public Map<String, String> getFinderFilter() {
        return this.finderFilter;
    }

    public Map<String, String> getFinderList() {
        return this.finderList;
    }

    public Map<String, String> getFinderMap() {
        return this.finderMap;
    }

    public Map<String, String> getFinderParkHours() {
        return this.finderParkHours;
    }

    public Map<String, String> getFinderSearch() {
        return this.finderSearch;
    }

    public Map<String, String> getFinderWayFinding() {
        return this.finderWayFinding;
    }

    public Map<String, String> getFirstExperience() {
        return this.firstExperience;
    }

    public Map<String, String> getLinkToAccount() {
        return this.linkToAccount;
    }

    public Map<String, String> getMobileOrder() {
        return this.mobileOrder;
    }

    public Map<String, String> getPermissions() {
        return this.permissions;
    }

    public Map<String, String> getPullToRefresh() {
        return this.pullToRefresh;
    }

    public Map<String, String> getResortClaim() {
        return this.resortClaim;
    }

    public Map<String, String> getScheduleType() {
        return this.scheduleType;
    }

    public Map<String, String> getTabBar() {
        return this.tabBar;
    }

    public Map<String, String> getVideoPlayer() {
        return this.videoPlayer;
    }

    @Override // com.disney.wdpro.facility.localization.GlueTextDataMap
    public HashMap<String, Map<String, String>> getGlueTextMap() {
        if (this.glueTextMap.size() == 0) {
            this.glueTextMap.put("app", getApp());
            this.glueTextMap.put(ResortConfigurationModel.ERROR_KEY, getError());
            this.glueTextMap.put("finderDefaults", getFinderDefaults());
            this.glueTextMap.put("finderDetail", getFinderDetail());
            this.glueTextMap.put("finderFilter", getFinderFilter());
            this.glueTextMap.put("finderList", getFinderList());
            this.glueTextMap.put("finderMap", getFinderMap());
            this.glueTextMap.put("finderParkHours", getFinderParkHours());
            this.glueTextMap.put("finderSearch", getFinderSearch());
            this.glueTextMap.put("finderWayFinding", getFinderWayFinding());
            this.glueTextMap.put("scheduleType", getScheduleType());
            this.glueTextMap.put("linkToAccount", getLinkToAccount());
            this.glueTextMap.put("accessibility", getAccessibility());
            this.glueTextMap.put("videoPlayer", getVideoPlayer());
            this.glueTextMap.put("firstExperience", getFirstExperience());
            this.glueTextMap.put("androidPermissionsDialogs", getAndroidPermissionsDialogs());
            this.glueTextMap.put("checkList", getChecklist());
            this.glueTextMap.put("couchBase", getCouchBase());
            this.glueTextMap.put("dineClaim", getDineClaim());
            this.glueTextMap.put("mobileOrder", getMobileOrder());
            this.glueTextMap.put("resortClaim", getResortClaim());
            this.glueTextMap.put("actionSheet", getActionSheet());
            this.glueTextMap.put("permissions", getPermissions());
            this.glueTextMap.put("commons", getCommons());
            this.glueTextMap.put("tabBar", getTabBar());
            this.glueTextMap.put("confirmPanel", getConfirmPanel());
            this.glueTextMap.put("pullToRefresh", getPullToRefresh());
            this.glueTextMap.put("calendar", getCalendar());
            this.glueTextMap.put("checkBox", getCheckBox());
            this.glueTextMap.put("deviceNotificationsPreferences", getDeviceNotificationsPreferences());
        }
        return this.glueTextMap;
    }
}
