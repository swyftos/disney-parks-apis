package com.disney.wdpro.ma.orion.ui.pam.jam.navigation;

import android.content.Context;
import android.content.Intent;
import com.disney.wdpro.aligator.IntentNavigationEntry;
import com.disney.wdpro.aligator.c;
import com.disney.wdpro.aligator.d;
import com.disney.wdpro.ma.orion.ui.common.ScreenNavigationHelper;
import com.disney.wdpro.ma.orion.ui.pam.OrionFlutterActivityConfig;
import com.disney.wdpro.ma.orion.ui.pam.activities.OrionFlutterPamModifyBundleProductActivity;
import com.disney.wdpro.ma.orion.ui.pam.activities.OrionFlutterPamModifySinglePassActivity;
import com.disney.wdpro.ma.orion.ui.pam.activities.OrionFlutterPremierModifyActivity;
import com.disney.wdpro.support.anim.f;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016J\u0010\u0010\f\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016J\u0010\u0010\r\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016J\u0010\u0010\u000e\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\u0010H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/pam/jam/navigation/OrionPamJamPurchaseFragmentNavigator;", "Lcom/disney/wdpro/ma/orion/ui/pam/jam/navigation/OrionPamJamPurchaseScreenNavigator;", "context", "Landroid/content/Context;", "helper", "Lcom/disney/wdpro/ma/orion/ui/common/ScreenNavigationHelper;", "<init>", "(Landroid/content/Context;Lcom/disney/wdpro/ma/orion/ui/common/ScreenNavigationHelper;)V", "navigateToPamModifySinglePassFlow", "", "config", "Lcom/disney/wdpro/ma/orion/ui/pam/OrionFlutterActivityConfig;", "navigateToPamModifyBundleProductFlow", "navigateToPremierModifyFlow", "finishNavigation", "intent", "Landroid/content/Intent;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OrionPamJamPurchaseFragmentNavigator implements OrionPamJamPurchaseScreenNavigator {
    public static final int $stable = 8;

    @NotNull
    private final Context context;

    @NotNull
    private final ScreenNavigationHelper helper;

    public OrionPamJamPurchaseFragmentNavigator(@NotNull Context context, @NotNull ScreenNavigationHelper screenNavigationHelper) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(screenNavigationHelper, "helper");
        this.context = context;
        this.helper = screenNavigationHelper;
    }

    private final void finishNavigation(Intent intent) {
        IntentNavigationEntry.b bVarW;
        IntentNavigationEntry.b bVarW2;
        IntentNavigationEntry.b bVarWithAnimations;
        c navigator = this.helper.getNavigator();
        if (navigator == null || (bVarW = navigator.w(intent)) == null || (bVarW2 = bVarW.w(d.STACK)) == null || (bVarWithAnimations = bVarW2.withAnimations(new f())) == null) {
            return;
        }
        bVarWithAnimations.navigate();
    }

    @Override // com.disney.wdpro.ma.orion.ui.pam.jam.navigation.OrionPamJamPurchaseScreenNavigator
    public void navigateToPamModifyBundleProductFlow(@NotNull OrionFlutterActivityConfig config) {
        Intrinsics.checkNotNullParameter(config, "config");
        finishNavigation(OrionFlutterPamModifyBundleProductActivity.INSTANCE.newIntent(this.context, config));
    }

    @Override // com.disney.wdpro.ma.orion.ui.pam.jam.navigation.OrionPamJamPurchaseScreenNavigator
    public void navigateToPamModifySinglePassFlow(@NotNull OrionFlutterActivityConfig config) {
        Intrinsics.checkNotNullParameter(config, "config");
        finishNavigation(OrionFlutterPamModifySinglePassActivity.INSTANCE.newIntent(this.context, config));
    }

    @Override // com.disney.wdpro.ma.orion.ui.pam.jam.navigation.OrionPamJamPurchaseScreenNavigator
    public void navigateToPremierModifyFlow(@NotNull OrionFlutterActivityConfig config) {
        Intrinsics.checkNotNullParameter(config, "config");
        finishNavigation(OrionFlutterPremierModifyActivity.INSTANCE.newIntent(this.context, config));
    }
}
