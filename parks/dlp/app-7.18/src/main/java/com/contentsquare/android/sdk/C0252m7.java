package com.contentsquare.android.sdk;

import com.contentsquare.android.core.features.config.Configuration;
import com.contentsquare.android.core.features.http.HttpConnection;
import com.contentsquare.android.core.features.http.HttpResponse;
import com.contentsquare.android.core.features.logging.Logger;
import com.contentsquare.android.core.system.DeviceInfo;
import com.contentsquare.android.core.utils.UriBuilder;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.contentsquare.android.sdk.m7, reason: case insensitive filesystem */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
public final class C0252m7 extends AbstractC0311s7 {

    @NotNull
    public final HttpConnection c;

    @NotNull
    public final Logger d;

    public C0252m7(DeviceInfo deviceInfo, Configuration configuration) {
        HttpConnection httpConnection = new HttpConnection();
        Intrinsics.checkNotNullParameter(httpConnection, "httpConnection");
        Intrinsics.checkNotNullParameter(deviceInfo, "deviceInfo");
        Intrinsics.checkNotNullParameter(configuration, "configuration");
        super(deviceInfo, configuration);
        this.c = httpConnection;
        this.d = new Logger("TelemetryQASubscriber");
    }

    @Override // com.contentsquare.android.sdk.AbstractC0311s7
    @NotNull
    public final JSONObject a(@NotNull C0262n7 c0262n7) {
        Intrinsics.checkNotNullParameter(c0262n7, "telemetryReport");
        return c0262n7.a;
    }

    @Override // com.contentsquare.android.sdk.AbstractC0311s7
    @NotNull
    public final JSONObject b(@NotNull C0262n7 c0262n7) {
        String str;
        Intrinsics.checkNotNullParameter(c0262n7, "telemetryReport");
        Intrinsics.checkNotNullParameter(c0262n7, "telemetryReport");
        JSONObject jSONObject = c0262n7.a;
        String string = jSONObject.toString();
        Intrinsics.checkNotNullExpressionValue(string, "subscriberData.toString()");
        HttpResponse httpResponsePerformPostWithJson$default = HttpConnection.performPostWithJson$default(this.c, UriBuilder.buildLogSdkMetricUrl$default(UriBuilder.INSTANCE, null, true, 1, null), string, null, 4, null);
        boolean zSuccess = httpResponsePerformPostWithJson$default.success();
        Logger logger = this.d;
        if (zSuccess) {
            str = "Telemetry report successfully sent to Qa server: " + jSONObject;
        } else {
            str = "Could not send the telemetry report to Qa server: " + httpResponsePerformPostWithJson$default.getStatus() + '|' + httpResponsePerformPostWithJson$default.getStringResponse();
        }
        logger.p(str);
        return jSONObject;
    }
}
