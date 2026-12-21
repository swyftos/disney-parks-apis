package com.onetrust.otpublishers.headless.cmp;

import android.util.Base64;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import java.nio.charset.Charset;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public final class c {
    public static String a(String str) {
        Intrinsics.checkNotNullParameter(str, "otConsentData");
        Charset charsetForName = Charset.forName("UTF-8");
        Intrinsics.checkNotNullExpressionValue(charsetForName, "forName(charsetName)");
        byte[] bytes = str.getBytes(charsetForName);
        Intrinsics.checkNotNullExpressionValue(bytes, "this as java.lang.String).getBytes(charset)");
        String strEncodeToString = Base64.encodeToString(bytes, 2);
        OTLogger.a("OTCMP", "generateOTConsentString: " + strEncodeToString);
        return strEncodeToString;
    }
}
