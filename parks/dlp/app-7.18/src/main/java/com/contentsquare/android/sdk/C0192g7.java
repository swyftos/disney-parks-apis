package com.contentsquare.android.sdk;

import com.contentsquare.android.core.features.config.Configuration;
import com.contentsquare.android.core.features.logging.Logger;
import com.contentsquare.android.core.system.DeviceInfo;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.contentsquare.android.sdk.g7, reason: case insensitive filesystem */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
public final class C0192g7 extends AbstractC0311s7 {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0192g7(@NotNull DeviceInfo deviceInfo, @NotNull Configuration configuration) {
        super(deviceInfo, configuration);
        Intrinsics.checkNotNullParameter(deviceInfo, "deviceInfo");
        Intrinsics.checkNotNullParameter(configuration, "configuration");
        new Logger("TelemetryLocalSubscriber");
    }

    @Override // com.contentsquare.android.sdk.AbstractC0311s7
    @NotNull
    public final JSONObject b(@NotNull C0262n7 c0262n7) {
        Intrinsics.checkNotNullParameter(c0262n7, "telemetryReport");
        return new JSONObject();
    }
}
