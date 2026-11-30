package com.disney.wdpro.mmdp.common.analytics.ext;

import com.disney.wdpro.mmdp.common.analytics.MmdpAnalyticsConstants;
import com.disney.wdpro.mmdp.common.navigation.MmdpNavigationEventListener;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes20.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\u001a\f\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u0000¨\u0006\u0003"}, d2 = {"toAnalyticsAction", "", "Lcom/disney/wdpro/mmdp/common/navigation/MmdpNavigationEventListener$NavigationEvent;", "mmdp-lib_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class NavigationEventExtensionsKt {
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @NotNull
    public static final String toAnalyticsAction(@NotNull MmdpNavigationEventListener.NavigationEvent navigationEvent) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(navigationEvent, "<this>");
        if (navigationEvent instanceof MmdpNavigationEventListener.NavigationEvent.DeviceBackButtonClicked) {
            return MmdpAnalyticsConstants.ACTION_BACK;
        }
        if (navigationEvent instanceof MmdpNavigationEventListener.NavigationEvent.NavigationBarBackClicked) {
            return MmdpAnalyticsConstants.ACTION_CLOSE;
        }
        throw new NoWhenBranchMatchedException();
    }
}
