package com.disney.wdpro.park.settings;

import android.content.Context;
import android.content.SharedPreferences;
import com.disney.wdpro.commons.R;
import com.disney.wdpro.commons.utils.SharedPreferenceUtility;
import com.disney.wdpro.dlog.DLog;
import com.disney.wdpro.facility.i18n.DisneyLocale;
import com.disney.wdpro.hybrid_framework.ui.activity.HybridWebViewActivity;
import com.disney.wdpro.park.settings.Environment;
import com.google.common.base.Predicate;
import com.google.common.collect.Maps;
import com.google.gson.Gson;
import java.io.InputStreamReader;
import java.io.Reader;
import java.lang.reflect.Type;
import java.nio.charset.Charset;
import java.util.Calendar;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public abstract class Settings<T extends Environment> {
    private static final String CURRENT_ENV = "current_env";
    private static final String DDP_PREFIX = "d";
    private static final String PREFS_NAME = "settings";
    private Map<String, T> availableEnvironments;
    private Config config;
    private T currentEnvironment;
    private DisneyLocale locale;

    public static /* synthetic */ boolean $r8$lambda$jNSFQIXfYLnFSB24ZZt9jnMLeMk(String str) {
        return !str.equalsIgnoreCase("local");
    }

    public Settings(Context context, DisneyLocale disneyLocale) {
        init(context);
        this.locale = disneyLocale;
    }

    private void init(Context context) {
        Gson gson = new Gson();
        this.availableEnvironments = Maps.filterKeys((Map) gson.fromJson(readFile(context, R.raw.environments), getMapType()), new Predicate() { // from class: com.disney.wdpro.park.settings.Settings$$ExternalSyntheticLambda0
            @Override // com.google.common.base.Predicate
            public final boolean apply(Object obj) {
                return Settings.$r8$lambda$jNSFQIXfYLnFSB24ZZt9jnMLeMk((String) obj);
            }
        });
        Config configFromPreferences = readConfigFromPreferences(context);
        this.config = configFromPreferences;
        if (configFromPreferences == null) {
            Config config = (Config) gson.fromJson(readFile(context, com.disney.wdpro.park.R.raw.default_config), Config.class);
            this.config = config;
            if (!this.availableEnvironments.containsKey(config.getSelectedEnvironment())) {
                throw new IllegalArgumentException("The selected default environment is not available.");
            }
            saveConfigToPreferences(context);
        }
        DLog.setLoggingLevel(this.config.getLoggingLevel() + 2);
    }

    private Config readConfigFromPreferences(Context context) {
        SharedPreferences sharedPreferences = context.getSharedPreferences(PREFS_NAME, 0);
        if (sharedPreferences.contains(CURRENT_ENV)) {
            return (Config) new Gson().fromJson(sharedPreferences.getString(CURRENT_ENV, ""), Config.class);
        }
        return null;
    }

    private Reader readFile(Context context, int i) {
        return new InputStreamReader(context.getResources().openRawResource(i), Charset.forName("UTF-8"));
    }

    private void saveConfigToPreferences(Context context) {
        context.getSharedPreferences(PREFS_NAME, 0).edit().putString(CURRENT_ENV, new Gson().toJson(this.config)).commit();
    }

    public void changeDdpPrefix(Context context, String str) {
        this.config.setDdpPrefix(str);
        saveConfigToPreferences(context);
    }

    public void changeEnvironment(Context context, String str) {
        if (!this.availableEnvironments.containsKey(str)) {
            throw new IllegalArgumentException("Selected environment does not exist");
        }
        this.config.setSelectedEnvironment(str);
        saveConfigToPreferences(context);
    }

    public void changeLogLevel(Context context, int i) {
        this.config.setLoggingLevel(i);
        DLog.setLoggingLevel(i + 2);
        saveConfigToPreferences(context);
    }

    protected abstract T createNewEnvironment(Environment environment);

    public void enableInParkTestMode(Context context, boolean z) {
        this.config.enableInParkTestMode(z);
        saveConfigToPreferences(context);
    }

    public void enableRepeatGeofencing(Context context, boolean z) {
        this.config.enableRepeatGeofencing(z);
        saveConfigToPreferences(context);
    }

    public Set<String> getAvailableEnvironments() {
        return this.availableEnvironments.keySet();
    }

    public String getChangeTabItemsByTabCategory() {
        return this.config.getChangeTabItemsByTabCategory();
    }

    public Config getConfig() {
        return this.config;
    }

    public String getDdpPrefix() {
        return this.config.getDdpPrefix();
    }

    public String getDdpPrefixInUrl() {
        return "d" + getDdpPrefix();
    }

    public Config.FeatureState getDineBookingState() {
        return this.config.getDineBookingState();
    }

    public Config.FeatureState getDineModsState() {
        return this.config.getDineModsState();
    }

    public boolean getDisplayPois() {
        return this.config.isDisplayPois();
    }

    public T getEnvironment() {
        if (this.currentEnvironment == null) {
            try {
                this.currentEnvironment = (T) createNewEnvironment(this.availableEnvironments.get(this.config.getSelectedEnvironment()));
            } catch (ClassCastException unused) {
                throw new IllegalArgumentException("There is a problem with the Environment type.");
            }
        }
        return this.currentEnvironment;
    }

    public String getEnvironmentName() {
        return this.config.getSelectedEnvironment();
    }

    public String getHybridURL(Context context, int i, String str) {
        if (getSoftLaunchEnabled() && getConfig().getSelectedEnvironment().equalsIgnoreCase("production")) {
            str = context.getResources().getString(i);
        }
        if (getConfig().getSelectedEnvironment().equalsIgnoreCase("dev")) {
            return String.format(str, getDdpPrefixInUrl(), getEnvironment().isSimplifiedChinese() ? "" : "en/");
        }
        return String.format(str, getEnvironment().isSimplifiedChinese() ? "" : "en/");
    }

    public String getHybridURLForChinese(String str) {
        if (getConfig().getSelectedEnvironment().equalsIgnoreCase("dev")) {
            return String.format(str, getDdpPrefixInUrl(), getEnvironment().isSimplifiedChinese() ? "zh/" : "en/");
        }
        return String.format(str, getEnvironment().isSimplifiedChinese() ? "zh/" : "en/");
    }

    public String getLocalAddress() {
        return this.config.getLocalAddress();
    }

    public String getLocalTabRouterForHome() {
        return this.config.getLocalTabRouterForHome();
    }

    public String getLocalTabRouterForMall() {
        return this.config.getLocalTabRouterForMall();
    }

    public String getLocalTabRouterForMyCenter() {
        return this.config.getLocalTabRouterForMyCenter();
    }

    protected abstract Type getMapType();

    public boolean getSoftLaunchEnabled() {
        return this.config.getSoftLaunchEnabled();
    }

    public boolean getSslRequiredEnabled() {
        return this.config.isSslRequiredEnable();
    }

    public boolean getTicketSalesScreenshotEnabled() {
        return this.config.getTicketSalesScreenshotEnabled();
    }

    public Calendar getTicketSalesSellableOnDate() {
        return this.config.getTicketSalesSellableOnDate();
    }

    public boolean getWebViewDebuggable() {
        return this.config.isWebViewDebugEnable();
    }

    public boolean getWebViewWaterMarkEnable() {
        return this.config.isWebViewWaterMarkEnable();
    }

    public boolean isBuyPassEnable() {
        return this.config.isBuyPassEnable();
    }

    public boolean isDisplayPropertyBoundsEnabled() {
        return this.config.isDisplayPropertyBoundsEnabled();
    }

    public boolean isForceTicketSalesHybrid() {
        return this.config.isForceTicketSalesHybrid();
    }

    public boolean isHttpMonitorEnabled() {
        return this.config.isHttpMonitorEnabled();
    }

    public boolean isInParkTestModeEnabled() {
        return this.config.isInParkTestModeEnabled();
    }

    public boolean isLaunchAnimationEnabled() {
        return this.config.isLaunchAnimationEnabled();
    }

    public boolean isLogcatToFile() {
        return this.config.isLogcatToFileEnable();
    }

    public boolean isSafeCrashModelEnabled() {
        return this.config.isSafeCrashModelEnabled();
    }

    public boolean isStrictMode() {
        return this.config.isStrictMode();
    }

    public boolean repeatGeofencingEnabled() {
        return this.config.repeatGeofencingEnabled();
    }

    public void setBuyPassEnable(Context context, boolean z) {
        this.config.setBuyPassEnable(z);
        saveConfigToPreferences(context);
    }

    public void setChangeTabItemsByTabCategory(Context context, String str) {
        this.config.setChangeTabItemsByTabCategory(str);
        saveConfigToPreferences(context);
    }

    public void setDineBookingState(Context context, Config.FeatureState featureState) {
        this.config.setDineBookingState(featureState);
        saveConfigToPreferences(context);
    }

    public void setDineModsState(Context context, Config.FeatureState featureState) {
        this.config.setDineModsState(featureState);
        saveConfigToPreferences(context);
    }

    public void setDisplayPois(Context context, boolean z) {
        this.config.setDisplayPois(z);
        saveConfigToPreferences(context);
    }

    public void setDisplayPropertyBoundsEnabled(Context context, boolean z) {
        this.config.setDisplayPropertyBoundsEnabled(z);
        saveConfigToPreferences(context);
    }

    public void setForceTicketSalesHybrid(Context context, boolean z) {
        this.config.setForceTicketSalesHybrid(z);
        saveConfigToPreferences(context);
    }

    public void setHttpMonitorToggle(Context context, boolean z) {
        this.config.setHttpMonitorEnabled(z);
        saveConfigToPreferences(context);
    }

    public void setLaunchAnimation(Context context, boolean z) {
        this.config.setLaunchAnimationEnabled(z);
        saveConfigToPreferences(context);
    }

    public void setLocalAddress(Context context, String str) {
        this.config.setLocalAddress(str);
        saveConfigToPreferences(context);
    }

    public void setLocalTabRouterForHome(Context context, String str) {
        this.config.setLocalTabRouterForHome(str);
        saveConfigToPreferences(context);
    }

    public void setLocalTabRouterForMall(Context context, String str) {
        this.config.setLocalTabRouterForMall(str);
        saveConfigToPreferences(context);
    }

    public void setLocalTabRouterForMyCenter(Context context, String str) {
        this.config.setLocalTabRouterForMyCenter(str);
        saveConfigToPreferences(context);
    }

    public void setLogcatToFileEnable(Context context, boolean z) {
        this.config.enableLogcatToFile(z);
        saveConfigToPreferences(context);
    }

    public void setSafeCrash(Context context, boolean z) {
        this.config.setSafeCrashModelEnabled(z);
        saveConfigToPreferences(context);
    }

    public void setSoftLaunchEnabled(Context context, boolean z) {
        this.config.setSoftLaunchEnabled(z);
        saveConfigToPreferences(context);
    }

    public void setSslRequiredEnabled(Context context, boolean z) {
        this.config.setSslRequiredEnable(z);
        saveConfigToPreferences(context);
    }

    public void setStrictMode(Context context, boolean z) {
        this.config.setStrictMode(z);
        saveConfigToPreferences(context);
    }

    public void setTicketSalesScreenshotEnabled(Context context, boolean z) {
        this.config.setTicketSalesScreenshotEnabled(z);
        SharedPreferenceUtility.putBoolean(context, HybridWebViewActivity.SP_SCREENSHOT_ENABLED_KEY, z);
        saveConfigToPreferences(context);
    }

    public void setTicketSalesSellableOnDate(Context context, Calendar calendar) {
        this.config.setTicketSalesSellableOnDate(calendar);
        saveConfigToPreferences(context);
    }

    public void setWebViewDebuggable(Context context, boolean z) {
        this.config.setWebViewDebugEnable(z);
        saveConfigToPreferences(context);
    }

    public void setWebViewWaterMarkEnable(Context context, boolean z) {
        this.config.setWebViewWaterMarkEnable(z);
        saveConfigToPreferences(context);
    }
}
