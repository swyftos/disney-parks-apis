package com.onetrust.otpublishers.headless.cmp;

import android.util.Base64;
import com.bumptech.glide.load.Key;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import java.nio.charset.Charset;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public final class b {
    public static String a(String str) {
        Intrinsics.checkNotNullParameter(str, "otConsentData");
        Charset charsetForName = Charset.forName(Key.STRING_CHARSET_NAME);
        Intrinsics.checkNotNullExpressionValue(charsetForName, "forName(charsetName)");
        byte[] bytes = str.getBytes(charsetForName);
        Intrinsics.checkNotNullExpressionValue(bytes, "this as java.lang.String).getBytes(charset)");
        String strEncodeToString = Base64.encodeToString(bytes, 2);
        OTLogger.a("OTCMP", "generateOTConsentString: " + strEncodeToString);
        Intrinsics.checkNotNull(strEncodeToString);
        return strEncodeToString;
    }
}
