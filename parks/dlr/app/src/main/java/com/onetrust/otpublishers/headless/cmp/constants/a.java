package com.onetrust.otpublishers.headless.cmp.constants;

import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
public final class a {
    public static void a(@Nullable Object obj, @NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "name");
        if (obj != null) {
            return;
        }
        OTLogger.g("SafeUnWrapUtil", "Null value detected: " + str);
    }
}
