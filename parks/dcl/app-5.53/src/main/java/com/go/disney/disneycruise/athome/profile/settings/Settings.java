package com.go.disney.disneycruise.athome.profile.settings;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.SharedPreferences;
import com.disney.wdpro.commons.ParkAppConfiguration;
import com.disney.wdpro.commons.security.DecryptionHandler;
import com.disney.wdpro.dlog.DLog;
import com.go.disney.disneycruise.R$string;
import com.go.disney.disneycruise.athome.R;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.newrelic.agent.android.instrumentation.GsonInstrumentation;
import com.newrelic.agent.android.instrumentation.Instrumented;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import javax.inject.Inject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Instrumented
public class Settings {
    private static final String CURRENT_ENV = "current_env";
    private static final String ENCRYPTED_FILE_NAME = "environments.bin";
    private static final String PREFS_NAME = "settings";
    private static final String RELEASE_BUILD_TYPE = "release";
    private Map<String, Environment> availableEnvironments;
    private Config config;
    private final DecryptionHandler decryptionHandler;
    private final ParkAppConfiguration parkAppConfiguration;

    @Inject
    public Settings(Context context, DecryptionHandler decryptionHandler, ParkAppConfiguration parkAppConfiguration) {
        this.decryptionHandler = decryptionHandler;
        this.parkAppConfiguration = parkAppConfiguration;
        init(context);
    }

    @SuppressLint({"ResourceType"})
    private void init(Context context) {
        this.availableEnvironments = (Map) GsonInstrumentation.fromJson(new Gson(), readEncryptedFile(ENCRYPTED_FILE_NAME), new TypeToken<HashMap<String, Environment>>() { // from class: com.go.disney.disneycruise.athome.profile.settings.Settings.1
        }.getType());
        Config configFromPreferences = readConfigFromPreferences(context);
        this.config = configFromPreferences;
        if (configFromPreferences == null) {
            if (!"release".equals(this.parkAppConfiguration.getAppBuildInfo())) {
                this.config = new Config(context.getResources().getString(R.string.default_at_home_environment), context.getResources().getInteger(R.integer.default_logLevel), context.getResources().getInteger(R.integer.default_serviceTimeout));
            } else {
                this.config = new Config(context.getResources().getString(R$string.production_level_env), context.getResources().getInteger(R.integer.default_logLevel), context.getResources().getInteger(R.integer.default_serviceTimeout));
            }
            if (!this.availableEnvironments.containsKey(this.config.getSelectedEnvironment())) {
                throw new IllegalArgumentException("The selected default environment is not available.");
            }
            saveConfigToPreferences(context);
        }
        DLog.setLoggingLevel(this.config.getLogLevel());
    }

    private String readEncryptedFile(String encryptedFileName) {
        return this.decryptionHandler.decryptAssetFile(encryptedFileName);
    }

    public Set<String> getAvailableEnvironments() {
        return this.availableEnvironments.keySet();
    }

    public Environment getUMEnvironment(Context context) {
        if (!this.parkAppConfiguration.isRelease() && this.availableEnvironments.containsKey(context.getString(R$string.stage_level_env))) {
            return new Environment(this.availableEnvironments.get(context.getString(R$string.stage_level_env)));
        }
        return getEnvironment();
    }

    public void changeEnvironment(Context context, String newEnvironment) {
        if (this.availableEnvironments.containsKey(newEnvironment)) {
            this.config.setSelectedEnvironment(newEnvironment);
            saveConfigToPreferences(context, true);
            return;
        }
        throw new IllegalArgumentException("Selected environment does not exist");
    }

    public void enableScreenRecording(Context context, boolean enabled) {
        this.config.setScreenRecordingEnabled(enabled);
        saveConfigToPreferences(context);
    }

    public boolean isScreenRecordingEnabled() {
        return this.config.isScreenRecordingEnabled();
    }

    public void enablePhoneOnPaymentMethods(Context context, boolean enabled) {
        this.config.setPhoneOnPaymentMethodsEnabled(enabled);
        saveConfigToPreferences(context);
    }

    public boolean isPaymentMethodPhoneEnabled() {
        return this.config.isPhoneOnPaymentMethodsEnabled();
    }

    public void enableInternationalPhoneNumbers(Context context, boolean enabled) {
        this.config.setInternationalPhonesEnabled(enabled);
        saveConfigToPreferences(context);
    }

    public boolean isInternationalPhoneNumbersEnabled() {
        return this.config.isInternationalPhonesEnabled();
    }

    public String getEnvironmentName() {
        return this.config.getSelectedEnvironment();
    }

    public Config getConfig() {
        return this.config;
    }

    public Environment getEnvironment() {
        return new Environment(this.availableEnvironments.get(this.config.getSelectedEnvironment()));
    }

    private void saveConfigToPreferences(Context context) {
        saveConfigToPreferences(context, false);
    }

    private void saveConfigToPreferences(Context context, boolean synchronous) {
        SharedPreferences.Editor editorPutString = context.getSharedPreferences(PREFS_NAME, 0).edit().putString(CURRENT_ENV, GsonInstrumentation.toJson(new Gson(), this.config));
        if (synchronous) {
            editorPutString.commit();
        } else {
            editorPutString.apply();
        }
        DLog.d("Config saved to preferences", new Object[]{this.config});
    }

    private Config readConfigFromPreferences(Context context) {
        SharedPreferences sharedPreferences = context.getSharedPreferences(PREFS_NAME, 0);
        if (sharedPreferences.contains(CURRENT_ENV)) {
            return (Config) GsonInstrumentation.fromJson(new Gson(), sharedPreferences.getString(CURRENT_ENV, ""), Config.class);
        }
        return null;
    }

    public void setProxyEnabled(Context context, boolean enabled) {
        this.config.setProxyEnabled(enabled);
        saveConfigToPreferences(context);
    }

    public void changeProxyIp(Context context, String ip) {
        this.config.setProxyIp(ip);
        saveConfigToPreferences(context);
    }

    public String getProxyIp() {
        return this.config.getProxyIp();
    }

    public void changeProxyPort(Context context, String port) {
        this.config.setProxyPort(port);
        saveConfigToPreferences(context);
    }

    public String getProxyPort() {
        return this.config.getProxyPort();
    }
}
