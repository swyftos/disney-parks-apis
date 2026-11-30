package com.disney.wdpro.park.settings;

import java.util.Calendar;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public class Config {
    private boolean buyPassEnable;
    private String changeTabItemsByTabCategory;
    private String ddpPrefix;
    private FeatureState dineBookingState;
    private FeatureState dineModsState;
    private boolean displayPois;
    private boolean displayPropertyBoundsEnabled;
    private boolean enableInParkTestMode;
    private boolean forceTicketSalesHybrid;
    private boolean isHttpMonitorEnabled;
    private boolean isLaunchAnimationEnabled;
    private boolean isSafeCrashModelEnabled;
    private boolean isStrictMode;
    private String localAddress;
    private String localTabRouterForHome;
    private String localTabRouterForMall;
    private String localTabRouterForMyCenter;
    private Log log;
    private boolean logcatToFileEnable;
    private boolean repeatGeofencingEnabled;
    private String selectedEnvironment;
    private int serviceTimeout;
    private boolean softLaunchEnabled;
    private boolean sslRequiredEnable;
    private boolean ticketSalesScreenshotEnabled;
    private Calendar ticketSalesSellableOnDate;
    private boolean webViewDebugEnable;
    private boolean webViewWaterMarkEnable;

    public enum FeatureState {
        ENABLED,
        DISABLED,
        REMOTE_CONFIG;

        public static String[] STATES = createArray();

        private static String[] createArray() {
            String[] strArr = new String[values().length];
            for (int i = 0; i < values().length; i++) {
                strArr[i] = values()[i].toString();
            }
            return strArr;
        }

        public static FeatureState from(String str) {
            if (str.equals(STATES[0])) {
                return ENABLED;
            }
            return str.equals(STATES[1]) ? DISABLED : REMOTE_CONFIG;
        }
    }

    private class Log {
        int level;

        private Log() {
        }
    }

    public Config() {
        this.isHttpMonitorEnabled = true;
    }

    public Config(Config config) {
        this.isHttpMonitorEnabled = true;
        this.selectedEnvironment = config.selectedEnvironment;
        this.dineBookingState = config.dineBookingState;
        this.dineModsState = config.dineModsState;
        this.ticketSalesScreenshotEnabled = config.ticketSalesScreenshotEnabled;
        this.ticketSalesSellableOnDate = config.ticketSalesSellableOnDate;
        this.softLaunchEnabled = config.softLaunchEnabled;
        this.displayPropertyBoundsEnabled = config.displayPropertyBoundsEnabled;
        this.displayPois = config.displayPois;
        this.enableInParkTestMode = config.enableInParkTestMode;
        this.repeatGeofencingEnabled = config.repeatGeofencingEnabled;
        this.log = config.log;
        this.serviceTimeout = config.serviceTimeout;
        this.isStrictMode = config.isStrictMode;
        this.isSafeCrashModelEnabled = config.isSafeCrashModelEnabled;
        this.isLaunchAnimationEnabled = config.isLaunchAnimationEnabled;
        this.isHttpMonitorEnabled = config.isHttpMonitorEnabled;
        this.forceTicketSalesHybrid = config.forceTicketSalesHybrid;
        this.sslRequiredEnable = config.sslRequiredEnable;
        this.webViewDebugEnable = config.webViewDebugEnable;
        this.logcatToFileEnable = config.logcatToFileEnable;
        this.buyPassEnable = config.buyPassEnable;
        this.webViewWaterMarkEnable = config.webViewWaterMarkEnable;
        this.localAddress = config.localAddress;
        this.localTabRouterForHome = config.localTabRouterForHome;
        this.localTabRouterForMall = config.localTabRouterForMall;
        this.localTabRouterForMyCenter = config.localTabRouterForMyCenter;
        this.changeTabItemsByTabCategory = config.changeTabItemsByTabCategory;
        this.ddpPrefix = config.ddpPrefix;
    }

    public void enableInParkTestMode(boolean z) {
        this.enableInParkTestMode = z;
    }

    public void enableLogcatToFile(boolean z) {
        this.logcatToFileEnable = z;
    }

    public void enableRepeatGeofencing(boolean z) {
        this.repeatGeofencingEnabled = z;
    }

    public String getChangeTabItemsByTabCategory() {
        return this.changeTabItemsByTabCategory;
    }

    public String getDdpPrefix() {
        String str = this.ddpPrefix;
        return str == null ? "1" : str;
    }

    public FeatureState getDineBookingState() {
        return this.dineBookingState;
    }

    public FeatureState getDineModsState() {
        return this.dineModsState;
    }

    public String getLocalAddress() {
        return this.localAddress;
    }

    public String getLocalTabRouterForHome() {
        return this.localTabRouterForHome;
    }

    public String getLocalTabRouterForMall() {
        return this.localTabRouterForMall;
    }

    public String getLocalTabRouterForMyCenter() {
        return this.localTabRouterForMyCenter;
    }

    public int getLoggingLevel() {
        Log log = this.log;
        if (log != null) {
            return log.level;
        }
        return 0;
    }

    public String getSelectedEnvironment() {
        return this.selectedEnvironment;
    }

    public int getServiceTimeOut() {
        return this.serviceTimeout;
    }

    public boolean getSoftLaunchEnabled() {
        return this.softLaunchEnabled;
    }

    public boolean getTicketSalesScreenshotEnabled() {
        return this.ticketSalesScreenshotEnabled;
    }

    public Calendar getTicketSalesSellableOnDate() {
        return this.ticketSalesSellableOnDate;
    }

    public boolean isBuyPassEnable() {
        return this.buyPassEnable;
    }

    public boolean isDisplayPois() {
        return this.displayPois;
    }

    public boolean isDisplayPropertyBoundsEnabled() {
        return this.displayPropertyBoundsEnabled;
    }

    public boolean isForceTicketSalesHybrid() {
        return this.forceTicketSalesHybrid;
    }

    public boolean isHttpMonitorEnabled() {
        return this.isHttpMonitorEnabled;
    }

    public boolean isInParkTestModeEnabled() {
        return this.enableInParkTestMode;
    }

    public boolean isLaunchAnimationEnabled() {
        return this.isLaunchAnimationEnabled;
    }

    public boolean isLogcatToFileEnable() {
        return this.logcatToFileEnable;
    }

    public boolean isSafeCrashModelEnabled() {
        return this.isSafeCrashModelEnabled;
    }

    public boolean isSslRequiredEnable() {
        return this.sslRequiredEnable;
    }

    public boolean isStrictMode() {
        return this.isStrictMode;
    }

    public boolean isWebViewDebugEnable() {
        return this.webViewDebugEnable;
    }

    public boolean isWebViewWaterMarkEnable() {
        return this.webViewWaterMarkEnable;
    }

    public boolean repeatGeofencingEnabled() {
        return this.repeatGeofencingEnabled;
    }

    public void setBuyPassEnable(boolean z) {
        this.buyPassEnable = z;
    }

    public void setChangeTabItemsByTabCategory(String str) {
        this.changeTabItemsByTabCategory = str;
    }

    public void setDdpPrefix(String str) {
        this.ddpPrefix = str;
    }

    public void setDineBookingState(FeatureState featureState) {
        this.dineBookingState = featureState;
    }

    public void setDineModsState(FeatureState featureState) {
        this.dineModsState = featureState;
    }

    public void setDisplayPois(boolean z) {
        this.displayPois = z;
    }

    public void setDisplayPropertyBoundsEnabled(boolean z) {
        this.displayPropertyBoundsEnabled = z;
    }

    public void setForceTicketSalesHybrid(boolean z) {
        this.forceTicketSalesHybrid = z;
    }

    public void setHttpMonitorEnabled(boolean z) {
        this.isHttpMonitorEnabled = z;
    }

    public void setLaunchAnimationEnabled(boolean z) {
        this.isLaunchAnimationEnabled = z;
    }

    public void setLocalAddress(String str) {
        this.localAddress = str;
    }

    public void setLocalTabRouterForHome(String str) {
        this.localTabRouterForHome = str;
    }

    public void setLocalTabRouterForMall(String str) {
        this.localTabRouterForMall = str;
    }

    public void setLocalTabRouterForMyCenter(String str) {
        this.localTabRouterForMyCenter = str;
    }

    public void setLoggingLevel(int i) {
        if (this.log == null) {
            this.log = new Log();
        }
        this.log.level = i;
    }

    public void setSafeCrashModelEnabled(boolean z) {
        this.isSafeCrashModelEnabled = z;
    }

    public void setSelectedEnvironment(String str) {
        this.selectedEnvironment = str;
    }

    public void setSoftLaunchEnabled(boolean z) {
        this.softLaunchEnabled = z;
    }

    public void setSslRequiredEnable(boolean z) {
        this.sslRequiredEnable = z;
    }

    public void setStrictMode(boolean z) {
        this.isStrictMode = z;
    }

    public void setTicketSalesScreenshotEnabled(boolean z) {
        this.ticketSalesScreenshotEnabled = z;
    }

    public void setTicketSalesSellableOnDate(Calendar calendar) {
        this.ticketSalesSellableOnDate = calendar;
    }

    public void setWebViewDebugEnable(boolean z) {
        this.webViewDebugEnable = z;
    }

    public void setWebViewWaterMarkEnable(boolean z) {
        this.webViewWaterMarkEnable = z;
    }
}
