package com.onetrust.otpublishers.headless.cmp.constants;

import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public final class a {
    public static void a(Object obj, String str) {
        Intrinsics.checkNotNullParameter(str, "name");
        if (obj != null) {
            return;
        }
        OTLogger.c("SafeUnWrapUtil", "Null value detected: " + str);
    }
}
