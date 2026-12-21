package com.segment.analytics.kotlin.core.platform.plugins;

import com.segment.analytics.kotlin.core.Analytics;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes4.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\u001a\u0012\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004¨\u0006\u0005"}, d2 = {"setDeviceToken", "", "Lcom/segment/analytics/kotlin/core/Analytics;", "token", "", "core"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class DeviceTokenKt {
    public static final void setDeviceToken(@NotNull Analytics analytics, @NotNull String str) {
        Intrinsics.checkNotNullParameter(analytics, "<this>");
        Intrinsics.checkNotNullParameter(str, "token");
        DeviceToken deviceToken = (DeviceToken) analytics.find(Reflection.getOrCreateKotlinClass(DeviceToken.class));
        if (deviceToken != null) {
            deviceToken.setToken(str);
        } else {
            analytics.add(new DeviceToken(str));
        }
    }
}
