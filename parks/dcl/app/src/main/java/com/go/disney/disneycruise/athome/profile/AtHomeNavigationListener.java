package com.go.disney.disneycruise.athome.profile;

import android.app.Activity;
import android.net.Uri;
import android.os.Bundle;
import com.disney.wdpro.aligator.DeepLinkNavigationEntry;
import com.disney.wdpro.aligator.NavigationEntry;
import com.disney.wdpro.aligator.Navigator;
import com.disney.wdpro.profile_ui.listeners.ProfileNavigationListener;
import com.go.disney.disneycruise.deeplink.DeepLinkDispatcher;
import com.go.disney.disneycruise.deeplink.config.DeepLinkData;
import com.go.disney.disneycruise.onboard.childpermission.ui.viewmodel.ChildPermissionToggleViewModel;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AtHomeNavigationListener.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u001c\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\n\u0010\f\u001a\u0006\u0012\u0002\b\u00030\rH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/go/disney/disneycruise/athome/profile/AtHomeNavigationListener;", "Lcom/disney/wdpro/aligator/Navigator$NavigationListener;", "deepLinkDispatcher", "Lcom/go/disney/disneycruise/deeplink/DeepLinkDispatcher;", "profileNavigationListener", "Lcom/disney/wdpro/profile_ui/listeners/ProfileNavigationListener;", "<init>", "(Lcom/go/disney/disneycruise/deeplink/DeepLinkDispatcher;Lcom/disney/wdpro/profile_ui/listeners/ProfileNavigationListener;)V", "onNavigate", "", ChildPermissionToggleViewModel.KEY_APP_NAME, "Lcom/disney/wdpro/aligator/Navigator;", "navigationEntry", "Lcom/disney/wdpro/aligator/NavigationEntry;", "dcl-athome_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AtHomeNavigationListener implements Navigator.NavigationListener {
    public static final int $stable = 8;
    private final DeepLinkDispatcher deepLinkDispatcher;
    private final ProfileNavigationListener profileNavigationListener;

    @Inject
    public AtHomeNavigationListener(DeepLinkDispatcher deepLinkDispatcher, ProfileNavigationListener profileNavigationListener) {
        Intrinsics.checkNotNullParameter(deepLinkDispatcher, "deepLinkDispatcher");
        Intrinsics.checkNotNullParameter(profileNavigationListener, "profileNavigationListener");
        this.deepLinkDispatcher = deepLinkDispatcher;
        this.profileNavigationListener = profileNavigationListener;
    }

    @Override // com.disney.wdpro.aligator.Navigator.NavigationListener
    public boolean onNavigate(Navigator navigator, NavigationEntry<?> navigationEntry) {
        Intrinsics.checkNotNullParameter(navigator, "navigator");
        Intrinsics.checkNotNullParameter(navigationEntry, "navigationEntry");
        if (this.profileNavigationListener.onNavigate(navigator, navigationEntry)) {
            return true;
        }
        if (!(navigationEntry instanceof DeepLinkNavigationEntry)) {
            return false;
        }
        DeepLinkNavigationEntry deepLinkNavigationEntry = (DeepLinkNavigationEntry) navigationEntry;
        if (deepLinkNavigationEntry.willLaunchWithImplicitIntent()) {
            return false;
        }
        Bundle bundle = deepLinkNavigationEntry.getBundle();
        if (bundle == null) {
            bundle = new Bundle();
        }
        bundle.putBoolean("is_deep_link_flag", true);
        Uri target = deepLinkNavigationEntry.getTarget();
        Intrinsics.checkNotNullExpressionValue(target, "getTarget(...)");
        DeepLinkData deepLinkData = new DeepLinkData(target, bundle);
        DeepLinkDispatcher deepLinkDispatcher = this.deepLinkDispatcher;
        Activity activity = navigator.getActivity();
        Intrinsics.checkNotNullExpressionValue(activity, "getActivity(...)");
        deepLinkDispatcher.handle(activity, deepLinkData);
        return true;
    }
}
