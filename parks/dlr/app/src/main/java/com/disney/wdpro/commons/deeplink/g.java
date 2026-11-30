package com.disney.wdpro.commons.deeplink;

import com.disney.wdpro.commercecheckout.util.StringUtils;
import com.disney.wdpro.dine.util.DineCrashHelper;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000\b\n\u0002\u0010\u000e\n\u0002\b\u0005\u001a\u001d\u0010\u0003\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0000¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"", "root", DineCrashHelper.DINE_ERROR_LINK, "a", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "android-ref-commons_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class g {
    @NotNull
    public static final String a(@NotNull String str, @NotNull String str2) {
        Intrinsics.checkNotNullParameter(str, "root");
        Intrinsics.checkNotNullParameter(str2, DineCrashHelper.DINE_ERROR_LINK);
        return str + StringUtils.SLASH_SYMBOL + str2;
    }
}
