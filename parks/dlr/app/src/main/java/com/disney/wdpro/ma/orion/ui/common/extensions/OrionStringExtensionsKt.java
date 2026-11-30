package com.disney.wdpro.ma.orion.ui.common.extensions;

import com.disney.wdpro.ma.orion.ui.common.analytics.helpers.OrionGlobalCtaAnalyticsHelper;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0001¨\u0006\u0002"}, d2 = {"toNbspString", "", "orion-ui_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class OrionStringExtensionsKt {
    @NotNull
    public static final String toNbspString(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        return StringsKt.replace$default(str, OrionGlobalCtaAnalyticsHelper.EMPTY_SPACE, " ", false, 4, (Object) null);
    }
}
