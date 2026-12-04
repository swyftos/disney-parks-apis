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
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dlp-dex\classes2.dex */
public final class C0222m7 extends AbstractC0281s7 {

    @NotNull
    public final HttpConnection c;

    @NotNull
    public final Logger d;

    public C0222m7(DeviceInfo deviceInfo, Configuration configuration) {
        HttpConnection httpConnection = new HttpConnection();
        Intrinsics.checkNotNullParameter(httpConnection, "httpConnection");
        Intrinsics.checkNotNullParameter(deviceInfo, "deviceInfo");
        Intrinsics.checkNotNullParameter(configuration, "configuration");
        super(deviceInfo, configuration);
        this.c = httpConnection;
        this.d = new Logger("TelemetryQASubscriber");
    }

    @Override // com.contentsquare.android.sdk.AbstractC0281s7
    @NotNull
    public final JSONObject a(@NotNull C0232n7 c0232n7) {
        Intrinsics.checkNotNullParameter(c0232n7, "telemetryReport");
        return c0232n7.a;
    }

    @Override // com.contentsquare.android.sdk.AbstractC0281s7
    @NotNull
    public final JSONObject b(@NotNull C0232n7 c0232n7) {
        String str;
        Intrinsics.checkNotNullParameter(c0232n7, "telemetryReport");
        Intrinsics.checkNotNullParameter(c0232n7, "telemetryReport");
        JSONObject jSONObject = c0232n7.a;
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
