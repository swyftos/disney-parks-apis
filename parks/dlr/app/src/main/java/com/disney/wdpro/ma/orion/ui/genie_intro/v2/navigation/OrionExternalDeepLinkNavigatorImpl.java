package com.disney.wdpro.ma.orion.ui.genie_intro.v2.navigation;

import com.disney.wdpro.aligator.c;
import com.disney.wdpro.ma.orion.ui.common.ScreenNavigationHelper;
import com.disney.wdpro.ma.orion.ui.common.deeplinks.OrionExternalDeepLinkFactory;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0001\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/genie_intro/v2/navigation/OrionExternalDeepLinkNavigatorImpl;", "Lcom/disney/wdpro/ma/orion/ui/genie_intro/v2/navigation/OrionExternalDeepLinkNavigator;", "deepLinkFactory", "Lcom/disney/wdpro/ma/orion/ui/common/deeplinks/OrionExternalDeepLinkFactory;", "screenNavigationHelper", "Lcom/disney/wdpro/ma/orion/ui/common/ScreenNavigationHelper;", "<init>", "(Lcom/disney/wdpro/ma/orion/ui/common/deeplinks/OrionExternalDeepLinkFactory;Lcom/disney/wdpro/ma/orion/ui/common/ScreenNavigationHelper;)V", "navigateToDeeplink", "", "deeplinkId", "", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OrionExternalDeepLinkNavigatorImpl implements OrionExternalDeepLinkNavigator {
    public static final int $stable = 8;

    @NotNull
    private final OrionExternalDeepLinkFactory deepLinkFactory;

    @NotNull
    private final ScreenNavigationHelper screenNavigationHelper;

    public OrionExternalDeepLinkNavigatorImpl(@NotNull OrionExternalDeepLinkFactory orionExternalDeepLinkFactory, @NotNull ScreenNavigationHelper screenNavigationHelper) {
        Intrinsics.checkNotNullParameter(orionExternalDeepLinkFactory, "deepLinkFactory");
        Intrinsics.checkNotNullParameter(screenNavigationHelper, "screenNavigationHelper");
        this.deepLinkFactory = orionExternalDeepLinkFactory;
        this.screenNavigationHelper = screenNavigationHelper;
    }

    @Override // com.disney.wdpro.ma.orion.ui.genie_intro.v2.navigation.OrionExternalDeepLinkNavigator
    public void navigateToDeeplink(@NotNull String deeplinkId) {
        c navigator;
        Intrinsics.checkNotNullParameter(deeplinkId, "deeplinkId");
        OrionExternalDeepLinkFactory.OrionDeepLinkKey orionDeepLinkKeyResolveKeyString = this.deepLinkFactory.resolveKeyString(deeplinkId);
        if (orionDeepLinkKeyResolveKeyString == null || (navigator = this.screenNavigationHelper.getNavigator()) == null) {
            return;
        }
        navigator.o(this.deepLinkFactory.getNavigationEntry(new OrionExternalDeepLinkFactory.OrionDeepLinkConfig.DeepLinkUrlConfig(orionDeepLinkKeyResolveKeyString)));
    }
}
