package com.onetrust.otpublishers.headless.Internal.Helper;

import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public final /* synthetic */ class e {
    public static void a(Exception exc, StringBuilder sb, int i, String str) {
        sb.append(exc.getMessage());
        OTLogger.a(str, i, sb.toString());
    }
}
