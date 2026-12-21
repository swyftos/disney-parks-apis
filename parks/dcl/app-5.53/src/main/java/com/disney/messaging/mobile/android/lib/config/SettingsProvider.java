package com.disney.messaging.mobile.android.lib.config;

import com.disney.messaging.mobile.android.lib.hook.UmConfigurationHolder;
import com.disney.messaging.mobile.android.lib.model.errors.InvalidSettingError;
import com.disney.messaging.mobile.android.lib.model.errors.MissingSettingError;
import com.disney.messaging.mobile.android.lib.model.inbox.DomainId;
import com.disney.messaging.mobile.android.lib.util.UmLog;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Instrumented
public class SettingsProvider {
    private final String LOCATION_SERVICE_UPDATE_SERVER_FREQUENCY_COARSE = "COARSE";
    private final String LOCATION_SERVICE_UPDATE_SERVER_FREQUENCY_MEDIUM = "MEDIUM";
    private final String LOCATION_SERVICE_UPDATE_SERVER_FREQUENCY_BEST = "BEST";
    private final String APP_ID = "App id";
    private final String BU = "Business Unit";

    public String getInboxDomainId() {
        return UmConfigurationHolder.getUmConfigurationProvider().getInboxId();
    }

    public int getDefaultInboxPageSize() {
        return UmConfigurationHolder.getUmConfigurationProvider().getDefaultInboxListPageSize();
    }

    public boolean hasInboxDomainId() {
        return !getInboxDomainId().equals(DomainId.NODOMAINID.getName());
    }

    public String getAuthzEndpoint() {
        return UmConfigurationHolder.getUmConfigurationProvider().getAuthzServiceUrl();
    }

    public String getEndpoint() {
        return UmConfigurationHolder.getUmConfigurationProvider().getUmServiceBaseUrl();
    }

    public String getApplicationId() {
        return checkIfNeedToBeDefined(UmConfigurationHolder.getUmConfigurationProvider().getAppId(), "App id");
    }

    public boolean isLocationServiceEnabled() {
        return UmConfigurationHolder.getUmConfigurationProvider().isLocationServicesEnabled();
    }

    public boolean isLocationServiceBackgroundUpdatesEnabled() {
        return UmConfigurationHolder.getUmConfigurationProvider().isLocationServicesBackgroundUpdatesEnabled();
    }

    public boolean isLocationServiceFuzzEnabled() {
        return UmConfigurationHolder.getUmConfigurationProvider().isLocationServicesFuzzEnabled();
    }

    /* JADX WARN: Code duplicated, block: B:19:0x003e  */
    public int getLocationServicesUpdateUMServerInterval() {
        byte b;
        String locationServicesUpdateServerFrequency = UmConfigurationHolder.getUmConfigurationProvider().getLocationServicesUpdateServerFrequency();
        try {
            int iHashCode = locationServicesUpdateServerFrequency.hashCode();
            if (iHashCode != -2024701067) {
                if (iHashCode != 2035172) {
                    if (iHashCode == 1993129135 && locationServicesUpdateServerFrequency.equals("COARSE")) {
                        b = 2;
                    } else {
                        b = -1;
                    }
                } else if (locationServicesUpdateServerFrequency.equals("BEST")) {
                    b = 0;
                } else {
                    b = -1;
                }
            } else if (locationServicesUpdateServerFrequency.equals("MEDIUM")) {
                b = 1;
            } else {
                b = -1;
            }
            if (b == 0) {
                return 60;
            }
            if (b != 1) {
                return b != 2 ? 60 : 300;
            }
            return 180;
        } catch (IllegalArgumentException unused) {
            LogInstrumentation.e("UM Lib", "Wrong locationServicesUpdateUMServerFrequency in settings file");
            return 60;
        }
    }

    public int getLocationObfuscationMeters() {
        int locationServicesObfuscationMeters = UmConfigurationHolder.getUmConfigurationProvider().getLocationServicesObfuscationMeters();
        if (locationServicesObfuscationMeters >= 0) {
            return locationServicesObfuscationMeters;
        }
        throw new InvalidSettingError("Location Obfuscation Meters");
    }

    public boolean isAutoGuestEnabled() {
        return UmConfigurationHolder.getUmConfigurationProvider().isAutoGuestEnabled();
    }

    public UmLog.LogLevel getLogLevel() {
        try {
            return UmLog.LogLevel.valueOf(UmConfigurationHolder.getUmConfigurationProvider().getLogLevel());
        } catch (IllegalArgumentException unused) {
            LogInstrumentation.e("UM Lib", "Wrong LogLevel in settings file");
            return UmLog.LogLevel.ERROR;
        }
    }

    private String checkIfNeedToBeDefined(String str, String str2) {
        if ("NEED_TO_BE_DEFINED".equalsIgnoreCase(str)) {
            throw new MissingSettingError(str2);
        }
        return str;
    }
}
