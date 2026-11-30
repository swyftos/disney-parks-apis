package com.disney.wdpro.my_plans_ui.deeplink;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\u001a\u0016\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0001¨\u0006\u0004"}, d2 = {"child", "", "root", "link", "my-plans-ui_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class DeepLinkConstantsKt {
    @NotNull
    public static final String child(@NotNull String str, @NotNull String str2) {
        Intrinsics.checkNotNullParameter(str, "root");
        Intrinsics.checkNotNullParameter(str2, "link");
        return str + "/" + str2;
    }
}
