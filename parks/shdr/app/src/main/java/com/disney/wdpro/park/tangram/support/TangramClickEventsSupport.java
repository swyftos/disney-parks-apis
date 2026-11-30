package com.disney.wdpro.park.tangram.support;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import android.view.View;
import com.disney.wdpro.aligator.IntentNavigationEntry;
import com.disney.wdpro.commons.navigation.NavigationExecutor;
import com.disney.wdpro.commons.utils.SharedPreferenceUtility;
import com.disney.wdpro.media_player_lib.utils.PlayerUtils;
import com.disney.wdpro.myplanrevamp.utlis.ViewUtils;
import com.disney.wdpro.profile_ui.ui.anim.SlidingFromRightAnimation;
import com.disney.wdpro.support.acp.ACPUtils;
import com.disney.wdpro.support.dialog.MulanStyleDialog;
import com.disney.wdpro.support.dialog.TncDialog;
import com.disney.wdpro.support.util.AccessibilityUtil;
import com.disney.wdpro.support.util.Utils;
import com.disney.wdpro.tangram.config.model.BaseData;
import com.disney.wdpro.tangram.config.model.RouteData;
import com.disney.wdpro.tangram.support.ClickEventsSupport;
import com.networkbench.agent.impl.floatbtnmanager.ActionFloatingViewItem;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0018\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0016J\u0018\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\f\u001a\u00020\rH\u0002J \u0010\u0012\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u0015\u001a\u00020\u0016H\u0002J\"\u0010\u0017\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\b\u0010\u0018\u001a\u0004\u0018\u00010\u00192\u0006\u0010\u001a\u001a\u00020\u001bH\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u001c"}, d2 = {"Lcom/disney/wdpro/park/tangram/support/TangramClickEventsSupport;", "Lcom/disney/wdpro/tangram/support/ClickEventsSupport;", "acpUtils", "Lcom/disney/wdpro/support/acp/ACPUtils;", "<init>", "(Lcom/disney/wdpro/support/acp/ACPUtils;)V", "getAcpUtils", "()Lcom/disney/wdpro/support/acp/ACPUtils;", "handleNavigation", "", "targetView", "Landroid/view/View;", "routeData", "Lcom/disney/wdpro/tangram/config/model/RouteData;", "navigateTo", "", ActionFloatingViewItem.a, "Landroid/app/Activity;", "navigateToDeeplink", "intent", "Landroid/content/Intent;", "context", "Landroid/content/Context;", "onClickHandle", "baseData", "Lcom/disney/wdpro/tangram/config/model/BaseData;", "eventType", "", "park-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class TangramClickEventsSupport extends ClickEventsSupport {
    private final ACPUtils acpUtils;

    public TangramClickEventsSupport(ACPUtils acpUtils) {
        Intrinsics.checkNotNullParameter(acpUtils, "acpUtils");
        this.acpUtils = acpUtils;
    }

    private final void navigateTo(final Activity activity, final RouteData routeData) {
        final Intent routerClickIntent = RouterUtil.INSTANCE.getRouterClickIntent(activity, routeData.getPath());
        if (routerClickIntent == null) {
            return;
        }
        boolean z = SharedPreferenceUtility.getBoolean(activity, Utils.PRIVACY_POLICY, false);
        String privacyPolicyAcceptedRequired = routeData.getPrivacyPolicyAcceptedRequired();
        if (z || TextUtils.isEmpty(privacyPolicyAcceptedRequired)) {
            navigateToDeeplink(routerClickIntent, routeData, activity);
        } else {
            TncDialog.showTncPopupDialogUtil$default(activity, new MulanStyleDialog.ClickButtonListener() { // from class: com.disney.wdpro.park.tangram.support.TangramClickEventsSupport.navigateTo.1
                @Override // com.disney.wdpro.support.dialog.MulanStyleDialog.ClickButtonListener
                public void onCancelTextClick() {
                }

                @Override // com.disney.wdpro.support.dialog.MulanStyleDialog.ClickButtonListener
                public void onNegativeButtonClick() {
                }

                @Override // com.disney.wdpro.support.dialog.MulanStyleDialog.ClickButtonListener
                public void onPositiveButtonClick() {
                    TangramClickEventsSupport.this.navigateToDeeplink(routerClickIntent, routeData, activity);
                }
            }, new MulanStyleDialog.ClickLinkListener() { // from class: com.disney.wdpro.park.tangram.support.TangramClickEventsSupport.navigateTo.2
                @Override // com.disney.wdpro.support.dialog.MulanStyleDialog.ClickLinkListener
                public void onLinkClick(String url) {
                    Intrinsics.checkNotNullParameter(url, "url");
                    ViewUtils.navigateToTncHybridWebpage$default(ViewUtils.INSTANCE, activity, url, false, 4, null);
                }
            }, null, TncDialog.getAcpTncVersion(this.acpUtils), null, 32, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public final void navigateToDeeplink(Intent intent, RouteData routeData, final Context context) {
        final IntentNavigationEntry.Builder builder = (IntentNavigationEntry.Builder) new IntentNavigationEntry.Builder(intent).withAnimations(new SlidingFromRightAnimation());
        if (Intrinsics.areEqual(routeData.getRequiredLogin(), Boolean.TRUE)) {
            builder.withLoginCheck();
        }
        if (AccessibilityUtil.getInstance(context).isAccessibilityService() && Intrinsics.areEqual(routeData.isAccessibilitySupport(), Boolean.FALSE)) {
            AccessibilityUtil.getInstance(context).showAccessibilityDialog(context, new AccessibilityUtil.DialogButtonCallback() { // from class: com.disney.wdpro.park.tangram.support.TangramClickEventsSupport$$ExternalSyntheticLambda0
                @Override // com.disney.wdpro.support.util.AccessibilityUtil.DialogButtonCallback
                public final void onNegativeButtonClick() {
                    TangramClickEventsSupport.navigateToDeeplink$lambda$1$lambda$0(context, builder);
                }
            });
            return;
        }
        NavigationExecutor navigationExecutor = context instanceof NavigationExecutor ? (NavigationExecutor) context : null;
        if (navigationExecutor != null) {
            navigationExecutor.navigate(null, builder.build());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void navigateToDeeplink$lambda$1$lambda$0(Context context, IntentNavigationEntry.Builder builder) {
        NavigationExecutor navigationExecutor = context instanceof NavigationExecutor ? (NavigationExecutor) context : null;
        if (navigationExecutor != null) {
            navigationExecutor.navigate(null, builder.build());
        }
    }

    public final ACPUtils getAcpUtils() {
        return this.acpUtils;
    }

    @Override // com.disney.wdpro.tangram.support.ClickEventsSupport
    public boolean handleNavigation(View targetView, RouteData routeData) {
        Intrinsics.checkNotNullParameter(targetView, "targetView");
        Intrinsics.checkNotNullParameter(routeData, "routeData");
        if (!Intrinsics.areEqual("deeplink", routeData.getMethod()) || !RouterUtil.INSTANCE.isDeepLink(routeData.getPath())) {
            return false;
        }
        Activity activityScanForActivity = PlayerUtils.scanForActivity(targetView.getContext());
        Intrinsics.checkNotNull(activityScanForActivity);
        navigateTo(activityScanForActivity, routeData);
        return true;
    }

    @Override // com.disney.wdpro.tangram.support.CellClickHandle
    public boolean onClickHandle(View targetView, BaseData baseData, int eventType) {
        Intrinsics.checkNotNullParameter(targetView, "targetView");
        return true;
    }
}
