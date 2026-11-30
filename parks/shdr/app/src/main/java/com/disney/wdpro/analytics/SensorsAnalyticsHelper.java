package com.disney.wdpro.analytics;

import android.app.Application;
import android.app.NotificationManager;
import android.content.Context;
import android.preference.PreferenceManager;
import android.text.TextUtils;
import cn.jpush.android.api.JThirdPlatFormInterface;
import com.disney.wdpro.commons.utils.SharedPreferenceUtility;
import com.disney.wdpro.hybrid_framework.ui.analytics.EasyLoginConstants;
import com.disney.wdpro.myplanrevamp.tracking.MyPlanTrackingConstants;
import com.disney.wdpro.tangram.config.api.RemoteTangramApiClientImpl;
import com.disney.wdpro.tangram.util.TangramUtils;
import com.disney.wdpro.zootopia_ui_lib.ZootopiaConstants;
import com.google.common.base.Preconditions;
import com.google.common.base.Strings;
import com.google.common.collect.Maps;
import com.sensorsdata.analytics.android.sdk.SensorsDataAPI;
import com.sensorsdata.sf.ui.view.UIProperty;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public class SensorsAnalyticsHelper implements AnalyticsHelper {
    private static boolean initCompleted;
    private Map<String, String> analyticsDefaultContext;
    private AnalyticsListener analyticsListener;
    private Context context;
    private final CrashHelper crashHelper;
    private final AnalyticsEnvironment environment;
    private boolean isSensorsEnable;
    private NotificationManager notificationManager;
    private String previousAction;
    private String previousScreenType = "";
    private String previousState;

    public SensorsAnalyticsHelper(AnalyticsEnvironment analyticsEnvironment, CrashHelper crashHelper, AnalyticsListener analyticsListener, Context context) {
        this.isSensorsEnable = true;
        this.environment = (AnalyticsEnvironment) Preconditions.checkNotNull(analyticsEnvironment);
        this.crashHelper = (CrashHelper) Preconditions.checkNotNull(crashHelper);
        this.analyticsListener = analyticsListener;
        HashMap mapNewHashMap = Maps.newHashMap();
        this.analyticsDefaultContext = mapNewHashMap;
        mapNewHashMap.put("site", "Android");
        this.analyticsDefaultContext.put("store", "SHDRConsumer");
        this.analyticsDefaultContext.put("platform_type", ZootopiaConstants.VALUE_ZOOTOPIA_APP_ID);
        this.analyticsDefaultContext.put(JThirdPlatFormInterface.KEY_PLATFORM, ZootopiaConstants.VALUE_ZOOTOPIA_APP_ID);
        PreferenceManager.getDefaultSharedPreferences(context).getBoolean(SharedPreferenceUtility.ACP_RETRIEVED_KEY, false);
        this.isSensorsEnable = !PreferenceManager.getDefaultSharedPreferences(context).getBoolean("sensorsToggleOffKey", false);
        this.notificationManager = (NotificationManager) context.getSystemService(MyPlanTrackingConstants.NOTIFICATION_POPUP_NAME);
    }

    private String getAnalyticsSwid() {
        String swid = this.environment.getSwid();
        return Strings.isNullOrEmpty(swid) ? "SwidNotPassed" : swid;
    }

    private Map mergeWithDefault(Map map) {
        return map;
    }

    private void sendTrackAction(String str, Map map) {
        map.put(UIProperty.action, str);
        SensorsDataAPI.sharedInstance().track("Click", AnalyticsLibConstants.mapToJSONObj(map));
        AnalyticsListener analyticsListener = this.analyticsListener;
        if (analyticsListener != null) {
            analyticsListener.onTrackAction("Click", map);
        }
    }

    private void sendTrackEvent(String str, Map map) {
        SensorsDataAPI.sharedInstance().track(str, AnalyticsLibConstants.mapToJSONObj(map));
        AnalyticsListener analyticsListener = this.analyticsListener;
        if (analyticsListener != null) {
            analyticsListener.onTrackAction(str, map);
        }
    }

    private void sendTrackState(String str, Map map) {
        map.put("page", str);
        SensorsDataAPI.sharedInstance().track("PageView", AnalyticsLibConstants.mapToJSONObj(map));
        AnalyticsListener analyticsListener = this.analyticsListener;
        if (analyticsListener != null) {
            analyticsListener.onTrackState("PageView", map);
        }
    }

    private void trackAction(String str, Map map, boolean z) {
        if (this.isSensorsEnable) {
            Preconditions.checkState(!Strings.isNullOrEmpty(str), "Action must be specified.");
            Map defaultContext = getDefaultContext();
            if (z) {
                map = mergeWithDefault(map);
            } else if (map == null) {
                map = defaultContext;
            }
            if (initCompleted) {
                sendTrackAction(str, map);
                this.previousAction = str;
            }
            this.crashHelper.sendBreadcrumb(str);
        }
    }

    private void trackEvent(String str, Map map, boolean z) {
        if (this.isSensorsEnable) {
            Preconditions.checkState(!Strings.isNullOrEmpty(str), "event must be specified.");
            Map defaultContext = getDefaultContext();
            if (z) {
                map = mergeWithDefault(map);
            } else if (map == null) {
                map = defaultContext;
            }
            if (initCompleted) {
                sendTrackEvent(str, map);
                if (map.containsKey("page_name")) {
                    this.previousState = (String) map.getOrDefault("page_name", "");
                }
                if (!"page_view".equals(str)) {
                    this.previousAction = str;
                }
                if (map.containsKey("screen_type")) {
                    this.previousScreenType = (String) map.getOrDefault("screen_type", "");
                }
            }
            this.crashHelper.sendBreadcrumb(str);
        }
    }

    @Override // com.disney.wdpro.analytics.AnalyticsHelper
    public Map getDefaultContext() {
        return new HashMap();
    }

    @Override // com.disney.wdpro.analytics.AnalyticsHelper
    public String getPreviousScreenType() {
        return this.previousScreenType;
    }

    @Override // com.disney.wdpro.analytics.AnalyticsHelper
    public synchronized void init(Application application) {
        if (initCompleted) {
            return;
        }
        this.context = application;
        initCompleted = true;
    }

    @Override // com.disney.wdpro.analytics.AnalyticsHelper
    public void lifecyclePause() {
    }

    @Override // com.disney.wdpro.analytics.AnalyticsHelper
    public void lifecycleStart(Application application) {
    }

    @Override // com.disney.wdpro.analytics.AnalyticsHelper
    public synchronized Map refreshDefaultContext() {
        String str;
        String str2;
        String str3;
        String str4;
        boolean z;
        boolean zContains;
        boolean zContains2;
        try {
            this.analyticsDefaultContext.put("swid", getAnalyticsSwid());
            this.analyticsDefaultContext.put("language", this.environment.getAppLanguage());
            String str5 = this.previousState;
            if (str5 != null) {
                this.analyticsDefaultContext.put("previous.page", str5);
            }
            String str6 = this.previousAction;
            if (str6 != null) {
                this.analyticsDefaultContext.put("previous.action", str6);
            }
            String guestPositionPoiListNames = this.environment.getGuestPositionPoiListNames();
            if (this.environment.isInHomePage()) {
                str = "No";
                str2 = "No";
                str3 = "No";
                str4 = "No";
            } else if (this.environment.isLocationGranted()) {
                boolean z2 = false;
                if (TextUtils.isEmpty(guestPositionPoiListNames)) {
                    z = false;
                    zContains = false;
                    zContains2 = false;
                } else {
                    boolean zContains3 = guestPositionPoiListNames.contains("SHDRInProperty");
                    zContains = guestPositionPoiListNames.contains("SHDRInPark");
                    zContains2 = guestPositionPoiListNames.contains("SHDRInDT");
                    z = guestPositionPoiListNames.contains("SHDRInHotel");
                    z2 = zContains3;
                }
                String str7 = z2 ? "Yes" : "No";
                String str8 = zContains ? "Yes" : "No";
                String str9 = zContains2 ? "Yes" : "No";
                str4 = z ? "Yes" : "No";
                str = str7;
                str2 = str8;
                str3 = str9;
            } else if (this.environment.isFinderLocationRequested()) {
                str = "No";
                str2 = "No";
                str3 = "No";
                str4 = "No";
            } else {
                str = EasyLoginConstants.NA;
                str2 = EasyLoginConstants.NA;
                str3 = EasyLoginConstants.NA;
                str4 = EasyLoginConstants.NA;
            }
            this.analyticsDefaultContext.put("is_in_property", str);
            this.analyticsDefaultContext.put("is_in_park", str2);
            this.analyticsDefaultContext.put("is_in_disneytown", str3);
            this.analyticsDefaultContext.put("is_in_hotel", str4);
            if (this.environment.isDebugMode()) {
                String lowerCase = this.environment.getCurrentEnvironment().toLowerCase();
                if (lowerCase.contains("latest")) {
                    this.analyticsDefaultContext.put("test_environment", "latest");
                } else if (lowerCase.contains("stage")) {
                    this.analyticsDefaultContext.put("test_environment", "stage");
                }
            }
            this.analyticsDefaultContext.put(RemoteTangramApiClientImpl.SP_HOMEPAGE_USER_GROUP, this.environment.getUserGroupValue(TangramUtils.HOME_PAGE_CATEGORY));
            this.analyticsDefaultContext.put(RemoteTangramApiClientImpl.SP_ME_USER_GROUP, this.environment.getUserGroupValue("My Center"));
            this.analyticsDefaultContext.put(RemoteTangramApiClientImpl.SP_TOTAL_USER_GROUP, this.environment.getUserGroupValue("Total"));
            NotificationManager notificationManager = this.notificationManager;
            if (notificationManager != null) {
                this.analyticsDefaultContext.put("is_notification_on", notificationManager.areNotificationsEnabled() ? "yes" : "no");
            }
        } catch (Throwable th) {
            throw th;
        }
        return Maps.newHashMap(this.analyticsDefaultContext);
    }

    @Override // com.disney.wdpro.analytics.AnalyticsHelper
    public void trackAction(String str, Map map) {
        if (this.isSensorsEnable) {
            trackAction(str, map, true);
        }
    }

    @Override // com.disney.wdpro.analytics.AnalyticsHelper
    public final void trackAction(String str, Map.Entry... entryArr) {
        if (this.isSensorsEnable) {
            Map defaultContext = getDefaultContext();
            if (entryArr != null) {
                for (Map.Entry entry : entryArr) {
                    defaultContext.put((String) entry.getKey(), (String) entry.getValue());
                }
            }
            trackAction(str, defaultContext, true);
        }
    }

    @Override // com.disney.wdpro.analytics.AnalyticsHelper
    public void trackEvent(String str, Map map) {
        if (this.isSensorsEnable) {
            trackEvent(str, map, true);
        }
    }

    @Override // com.disney.wdpro.analytics.AnalyticsHelper
    public void trackEvent(String str, Map.Entry... entryArr) {
        if (this.isSensorsEnable) {
            Map defaultContext = getDefaultContext();
            if (entryArr != null) {
                for (Map.Entry entry : entryArr) {
                    defaultContext.put((String) entry.getKey(), (String) entry.getValue());
                }
            }
            trackEvent(str, defaultContext, true);
        }
    }

    @Override // com.disney.wdpro.analytics.AnalyticsHelper
    public void trackSetUniqueId(String str) {
        SensorsDataAPI.sharedInstance().login(str);
    }

    @Override // com.disney.wdpro.analytics.AnalyticsHelper
    public void trackStateWithSTEM(String str, String str2, Map map) {
        if (this.isSensorsEnable && !"ignore".equals(str)) {
            Map mapMergeWithDefault = mergeWithDefault(map);
            if (!Strings.isNullOrEmpty(str)) {
                if (initCompleted) {
                    sendTrackState(str, mapMergeWithDefault);
                    this.previousState = str;
                }
                this.crashHelper.sendBreadcrumb(str, true);
                return;
            }
            this.crashHelper.recordHandledException(new IllegalStateException(str2 + " - Fragment returned null or empty getAnalyticsPageName (and did not specify IGNORE)"));
        }
    }

    @Override // com.disney.wdpro.analytics.AnalyticsHelper
    public final void trackStateWithSTEM(String str, String str2, Map.Entry... entryArr) {
        if (this.isSensorsEnable) {
            Map defaultContext = getDefaultContext();
            if (entryArr != null) {
                for (Map.Entry entry : entryArr) {
                    defaultContext.put((String) entry.getKey(), (String) entry.getValue());
                }
            }
            trackStateWithSTEM(str, str2, defaultContext);
        }
    }
}
