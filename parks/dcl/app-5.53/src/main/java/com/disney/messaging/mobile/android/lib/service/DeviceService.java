package com.disney.messaging.mobile.android.lib.service;

import android.content.Context;
import android.text.TextUtils;
import com.disney.messaging.mobile.android.lib.config.ContextProvider;
import com.disney.messaging.mobile.android.lib.model.guest.DeliveryProfile;
import com.disney.messaging.mobile.android.lib.model.guest.Guest;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Instrumented
public class DeviceService {
    private Context context;
    private VersionService versionService;
    private String PROFILE_PREFS = "PROFILE_PREFS";
    private String APP_VERSION_CONCAT = "-appVersion";

    public DeviceService(ContextProvider contextProvider, VersionService versionService) {
        this.context = contextProvider.getApplicationContext();
        this.versionService = versionService;
    }

    public DeliveryProfile getProfileThatUsedThisDevice(Guest guest) {
        for (DeliveryProfile deliveryProfile : guest.getDeliveryProfiles()) {
            if (profileUsedThisDevice(deliveryProfile)) {
                return deliveryProfile;
            }
        }
        return null;
    }

    private boolean profileUsedThisDevice(DeliveryProfile deliveryProfile) {
        String string = this.context.getSharedPreferences(this.PROFILE_PREFS, 0).getString(deliveryProfile.getId() + this.APP_VERSION_CONCAT, "");
        LogInstrumentation.v("UM Lib", "Checking for sharedPrefs for " + deliveryProfile.getId() + ", rec = " + string);
        return !TextUtils.isEmpty(string);
    }

    public void updateCurrentDevice(DeliveryProfile deliveryProfile) {
        saveProfile(deliveryProfile);
    }

    public void saveProfile(DeliveryProfile deliveryProfile) {
        this.versionService.saveVersionForProfile(deliveryProfile.getId());
    }
}
