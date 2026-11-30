package com.disney.wdpro.ma.detail.ui.detail.nonstandard.navigation;

import android.content.Context;
import com.disney.wdpro.aligator.DeepLinkNavigationEntry;
import com.disney.wdpro.aligator.c;
import com.disney.wdpro.commons.deeplink.w;
import com.disney.wdpro.ma.detail.ui.common.ScreenNavigationHelper;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import ya0.o0;

/* JADX INFO: loaded from: dlr-dex\classes7.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/ma/detail/ui/detail/nonstandard/navigation/MARedeemScreenNavigatorImpl;", "Lcom/disney/wdpro/ma/detail/ui/detail/nonstandard/navigation/MARedeemScreenNavigator;", "context", "Landroid/content/Context;", "screenNavigationHelper", "Lcom/disney/wdpro/ma/detail/ui/common/ScreenNavigationHelper;", "<init>", "(Landroid/content/Context;Lcom/disney/wdpro/ma/detail/ui/common/ScreenNavigationHelper;)V", "navigateToRedeem", "", "planId", "", "ma-detail-ui_release"}, k = 1, mv = {2, 2, o0.UNKNOWN_PREFIX_VALUE}, xi = 48)
public final class MARedeemScreenNavigatorImpl implements MARedeemScreenNavigator {

    @NotNull
    private final Context context;

    @NotNull
    private final ScreenNavigationHelper screenNavigationHelper;

    @Inject
    public MARedeemScreenNavigatorImpl(@NotNull Context context, @NotNull ScreenNavigationHelper screenNavigationHelper) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(screenNavigationHelper, "screenNavigationHelper");
        this.context = context;
        this.screenNavigationHelper = screenNavigationHelper;
    }

    @Override // com.disney.wdpro.ma.detail.ui.detail.nonstandard.navigation.MARedeemScreenNavigator
    public void navigateToRedeem(@NotNull String planId) {
        Intrinsics.checkNotNullParameter(planId, "planId");
        String string = com.disney.wdpro.commons.deeplink.o0.a(this.context, w.REDEMPTION.getLink()).buildUpon().appendQueryParameter("id", planId).build().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        if (string.length() > 0) {
            DeepLinkNavigationEntry deepLinkNavigationEntryK = new DeepLinkNavigationEntry.b(string).l().k();
            c navigator = this.screenNavigationHelper.getNavigator();
            if (navigator != null) {
                navigator.o(deepLinkNavigationEntryK);
            }
        }
    }
}
