package com.contentsquare.android.sdk;

import com.contentsquare.android.core.features.config.Configuration;
import com.contentsquare.android.core.features.logging.Logger;
import com.contentsquare.android.core.system.DeviceInfo;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.contentsquare.android.sdk.g7, reason: case insensitive filesystem */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dlp-dex\classes2.dex */
public final class C0162g7 extends AbstractC0281s7 {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0162g7(@NotNull DeviceInfo deviceInfo, @NotNull Configuration configuration) {
        super(deviceInfo, configuration);
        Intrinsics.checkNotNullParameter(deviceInfo, "deviceInfo");
        Intrinsics.checkNotNullParameter(configuration, "configuration");
        new Logger("TelemetryLocalSubscriber");
    }

    @Override // com.contentsquare.android.sdk.AbstractC0281s7
    @NotNull
    public final JSONObject b(@NotNull C0232n7 c0232n7) {
        Intrinsics.checkNotNullParameter(c0232n7, "telemetryReport");
        return new JSONObject();
    }
}
