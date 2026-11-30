package com.disney.wdpro.mmdp;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes20.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u001a\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0001H\u0000\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"LOG_TAG", "", "showLog", "", "message", "mmdp-lib_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class ConstantsKt {

    @NotNull
    public static final String LOG_TAG = "MMDP";

    public static final void showLog(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "message");
    }
}
