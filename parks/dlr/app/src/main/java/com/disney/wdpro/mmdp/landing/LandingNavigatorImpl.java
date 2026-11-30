package com.disney.wdpro.mmdp.landing;

import android.content.Context;
import com.disney.wdpro.aligator.IntentNavigationEntry;
import com.disney.wdpro.aligator.c;
import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import com.disney.wdpro.mmdp.common.navigation.ScreenNavigationHelper;
import com.disney.wdpro.mmdp.partyselection.MmdpPartySelectionFragment;
import com.disney.wdpro.mmdp.stack.MmdpStackFlowActivity;
import com.disney.wdpro.support.anim.d;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes20.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\b\u0010\n\u001a\u00020\u000bH\u0016J\b\u0010\f\u001a\u00020\u000bH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\r"}, d2 = {"Lcom/disney/wdpro/mmdp/landing/LandingNavigatorImpl;", "Lcom/disney/wdpro/mmdp/landing/LandingNavigator;", "screenNavigationHelper", "Lcom/disney/wdpro/mmdp/common/navigation/ScreenNavigationHelper;", "context", "Landroid/content/Context;", "<init>", "(Lcom/disney/wdpro/mmdp/common/navigation/ScreenNavigationHelper;Landroid/content/Context;)V", "getContext", "()Landroid/content/Context;", "toPartySelectionScreenAsNext", "", "toPartySelectionScreenAsStack", "mmdp-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
public final class LandingNavigatorImpl implements LandingNavigator {

    @NotNull
    private final Context context;

    @NotNull
    private final ScreenNavigationHelper screenNavigationHelper;

    @Inject
    public LandingNavigatorImpl(@NotNull ScreenNavigationHelper screenNavigationHelper, @NotNull Context context) {
        Intrinsics.checkNotNullParameter(screenNavigationHelper, "screenNavigationHelper");
        Intrinsics.checkNotNullParameter(context, "context");
        this.screenNavigationHelper = screenNavigationHelper;
        this.context = context;
    }

    @NotNull
    public final Context getContext() {
        return this.context;
    }

    @Override // com.disney.wdpro.mmdp.landing.LandingNavigator
    public void toPartySelectionScreenAsNext() {
        c navigator = this.screenNavigationHelper.getNavigator();
        if (navigator != null) {
            navigator.o(MmdpPartySelectionFragment.Companion.createNavigationEntry$default(MmdpPartySelectionFragment.INSTANCE, false, null, 2, null));
        }
    }

    @Override // com.disney.wdpro.mmdp.landing.LandingNavigator
    public void toPartySelectionScreenAsStack() {
        IntentNavigationEntry.b bVarW;
        IntentNavigationEntry.b bVarV;
        IntentNavigationEntry.b bVarWithAnimations;
        c navigator = this.screenNavigationHelper.getNavigator();
        if (navigator == null || (bVarW = navigator.w(MmdpStackFlowActivity.Companion.createIntent$default(MmdpStackFlowActivity.INSTANCE, this.context, true, null, 4, null))) == null || (bVarV = bVarW.v(MmdpStackFlowActivity.SET_UP_MAGIC_MOBILE_REQUEST_CODE)) == null || (bVarWithAnimations = bVarV.withAnimations(new d())) == null) {
            return;
        }
        bVarWithAnimations.navigate();
    }
}
