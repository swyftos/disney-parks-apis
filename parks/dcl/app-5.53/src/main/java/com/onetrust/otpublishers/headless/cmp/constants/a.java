package com.onetrust.otpublishers.headless.cmp.constants;

import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public final class a {
    public static void a(Object obj, String str) {
        Intrinsics.checkNotNullParameter(str, "name");
        if (obj != null) {
            return;
        }
        OTLogger.c("SafeUnWrapUtil", "Null value detected: " + str);
    }
}
