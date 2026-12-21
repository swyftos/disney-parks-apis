package com.onetrust.otpublishers.headless.Internal.Log;

import android.os.Build;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public final class a {
    public static void a() {
        OTLogger.b("***********************************", "DEVICE LOGS -***********************************");
        OTLogger.b("MODEL", Build.MODEL);
        OTLogger.b("Manufacture", Build.MANUFACTURER);
        OTLogger.b("SDK", Build.VERSION.SDK);
        OTLogger.b("BRAND", Build.BRAND);
        OTLogger.b("Version Code", Build.VERSION.RELEASE);
        OTLogger.b("***********************************", "SDK LOGS -***********************************");
    }
}
