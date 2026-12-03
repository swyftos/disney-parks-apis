package com.braze.models.outgoing;

import Ka.a;
import com.braze.configuration.BrazeConfigurationProvider;
import com.braze.enums.DeviceKey;
import com.braze.support.BrazeLogger;
import kotlin.jvm.internal.t;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class g {
    public final void a(BrazeConfigurationProvider brazeConfigurationProvider, JSONObject jSONObject, final DeviceKey deviceKey, Object obj) {
        t.f(brazeConfigurationProvider, "configurationProvider");
        t.f(jSONObject, "deviceExport");
        t.f(deviceKey, "exportKey");
        if (!brazeConfigurationProvider.isDeviceObjectAllowlistEnabled() || brazeConfigurationProvider.getDeviceObjectAllowlist().contains(deviceKey)) {
            jSONObject.putOpt(deviceKey.getKey(), obj);
        } else {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.V, (Throwable) null, false, new a() { // from class: R2.h
                public final Object invoke() {
                    return com.braze.models.outgoing.g.a(deviceKey);
                }
            }, 6, (Object) null);
        }
    }

    public static final String a(DeviceKey deviceKey) {
        return "Not adding device key <" + deviceKey + "> to export due to allowlist restrictions.";
    }
}
