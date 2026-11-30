package com.disney.wdpro.ma.detail.ui.detail.nonstandard.navigation;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ya0.o0;

/* JADX INFO: loaded from: dlr-dex\classes7.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u001c\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005H&¨\u0006\u0007À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/ma/detail/ui/detail/nonstandard/navigation/MAEntitlementCancelScreenNavigator;", "", "navigateToCancelScreen", "", "id", "", "completionDeepLink", "ma-detail-ui_release"}, k = 1, mv = {2, 2, o0.UNKNOWN_PREFIX_VALUE}, xi = 48)
public interface MAEntitlementCancelScreenNavigator {

    @Metadata(k = 3, mv = {2, 2, o0.UNKNOWN_PREFIX_VALUE}, xi = 48)
    public static final class DefaultImpls {
    }

    static /* synthetic */ void navigateToCancelScreen$default(MAEntitlementCancelScreenNavigator mAEntitlementCancelScreenNavigator, String str, String str2, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: navigateToCancelScreen");
        }
        if ((i & 2) != 0) {
            str2 = null;
        }
        mAEntitlementCancelScreenNavigator.navigateToCancelScreen(str, str2);
    }

    void navigateToCancelScreen(@NotNull String id, @Nullable String completionDeepLink);
}
