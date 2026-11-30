package com.disney.wdpro.ma.detail.ui.detail.nonstandard.navigation;

import android.content.Context;
import android.net.Uri;
import com.disney.wdpro.aligator.DeepLinkNavigationEntry;
import com.disney.wdpro.aligator.c;
import com.disney.wdpro.commons.deeplink.w;
import com.disney.wdpro.ma.detail.ui.common.ScreenNavigationHelper;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ya0.o0;

/* JADX INFO: loaded from: dlr-dex\classes7.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/disney/wdpro/ma/detail/ui/detail/nonstandard/navigation/MAEntitlementCancelScreenNavigatorImpl;", "Lcom/disney/wdpro/ma/detail/ui/detail/nonstandard/navigation/MAEntitlementCancelScreenNavigator;", "context", "Landroid/content/Context;", "screenNavigationHelper", "Lcom/disney/wdpro/ma/detail/ui/common/ScreenNavigationHelper;", "<init>", "(Landroid/content/Context;Lcom/disney/wdpro/ma/detail/ui/common/ScreenNavigationHelper;)V", "navigateToCancelScreen", "", "id", "", "completionDeepLink", "ma-detail-ui_release"}, k = 1, mv = {2, 2, o0.UNKNOWN_PREFIX_VALUE}, xi = 48)
public final class MAEntitlementCancelScreenNavigatorImpl implements MAEntitlementCancelScreenNavigator {

    @NotNull
    private final Context context;

    @NotNull
    private final ScreenNavigationHelper screenNavigationHelper;

    @Inject
    public MAEntitlementCancelScreenNavigatorImpl(@NotNull Context context, @NotNull ScreenNavigationHelper screenNavigationHelper) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(screenNavigationHelper, "screenNavigationHelper");
        this.context = context;
        this.screenNavigationHelper = screenNavigationHelper;
    }

    @Override // com.disney.wdpro.ma.detail.ui.detail.nonstandard.navigation.MAEntitlementCancelScreenNavigator
    public void navigateToCancelScreen(@NotNull String id, @Nullable String completionDeepLink) {
        Intrinsics.checkNotNullParameter(id, "id");
        Uri.Builder builderAppendQueryParameter = com.disney.wdpro.commons.deeplink.o0.a(this.context, w.FDS_CANCEL.getLink()).buildUpon().appendQueryParameter("id", id);
        if (completionDeepLink != null && completionDeepLink.length() != 0) {
            builderAppendQueryParameter.appendQueryParameter("completionDeepLink", completionDeepLink);
        }
        String string = builderAppendQueryParameter.build().toString();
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
