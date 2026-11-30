package com.onetrust.otpublishers.headless.cmp;

import android.util.Base64;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import java.nio.charset.Charset;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
public final class b {
    @NotNull
    public static String a(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "otConsentData");
        Charset charsetForName = Charset.forName("UTF-8");
        Intrinsics.checkNotNullExpressionValue(charsetForName, "forName(charsetName)");
        byte[] bytes = str.getBytes(charsetForName);
        Intrinsics.checkNotNullExpressionValue(bytes, "this as java.lang.String).getBytes(charset)");
        String strEncodeToString = Base64.encodeToString(bytes, 2);
        OTLogger.c("OTCMP", "generateOTConsentString: " + strEncodeToString);
        Intrinsics.checkNotNull(strEncodeToString);
        return strEncodeToString;
    }
}
