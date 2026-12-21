package com.contentsquare.android.sdk;

import com.amplitude.android.TrackingOptions;
import com.amplitude.common.android.AndroidContextProvider;
import com.amplitude.core.events.Plan;
import com.contentsquare.android.core.features.config.Configuration;
import com.contentsquare.android.core.features.config.model.JsonConfig;
import com.contentsquare.android.core.system.DeviceInfo;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.contentsquare.android.sdk.s7, reason: case insensitive filesystem */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
public abstract class AbstractC0311s7 {

    @NotNull
    public final DeviceInfo a;

    @NotNull
    public final Configuration b;

    public AbstractC0311s7(@NotNull DeviceInfo deviceInfo, @NotNull Configuration configuration) {
        Intrinsics.checkNotNullParameter(deviceInfo, "deviceInfo");
        Intrinsics.checkNotNullParameter(configuration, "configuration");
        this.a = deviceInfo;
        this.b = configuration;
    }

    @NotNull
    public JSONObject a(@NotNull C0262n7 c0262n7) {
        Intrinsics.checkNotNullParameter(c0262n7, "telemetryReport");
        JSONObject jSONObject = new JSONObject();
        JsonConfig.ProjectConfiguration projectConfig = this.b.getProjectConfig();
        if (projectConfig != null) {
            jSONObject.put("pid", projectConfig.getCsProjectId());
        }
        jSONObject.put("application", this.a.getBuildInformation().getApplicationName());
        jSONObject.put("level", "info");
        jSONObject.put(Plan.AMP_PLAN_VERSION, this.a.getBuildInformation().getSdkVersion());
        jSONObject.put("date", System.currentTimeMillis());
        String deviceModel = this.a.getDeviceModel();
        if (deviceModel == null) {
            deviceModel = "";
        }
        jSONObject.put(TrackingOptions.AMP_TRACKING_OPTION_DEVICE_MODEL, deviceModel);
        jSONObject.put("os_type", AndroidContextProvider.OS_NAME);
        jSONObject.put(TrackingOptions.AMP_TRACKING_OPTION_OS_VERSION, this.a.getDeviceOs());
        jSONObject.put("os_api", this.a.getDeviceOsApi());
        jSONObject.put("bundle_id", this.a.getBuildInformation().getApplicationId());
        jSONObject.put("app_version", this.a.getBuildInformation().getApplicationVersion());
        jSONObject.put("app_build_version", this.a.getBuildInformation().getApplicationVersionCode());
        jSONObject.put("report", c0262n7.a);
        return jSONObject;
    }

    @NotNull
    public abstract JSONObject b(@NotNull C0262n7 c0262n7);
}
