package com.disney.wdpro.commerce_hybrid_ui.universal_checkout.activities;

import android.app.Activity;
import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.webkit.CookieManager;
import androidx.fragment.app.Fragment;
import bo.a;
import bp.b0;
import com.disney.wdpro.aligator.d;
import com.disney.wdpro.commerce_hybrid_ui.universal_checkout.fragments.UniversalCheckoutFragment;
import com.disney.wdpro.commerce_hybrid_ui.universal_checkout.utils.c;
import com.disney.wdpro.profile_ui.manager.ProfileManager;
import com.disney.wdpro.support.activities.f;
import com.squareup.otto.Subscribe;
import java.util.Calendar;
import jn.b;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000e\u0018\u0000 #2\u00020\u0001:\u0001$B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\u000b\u001a\u00020\u00062\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0014¢\u0006\u0004\b\u000b\u0010\fJ)\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\r2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0014¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0014\u0010\u0003J\u000f\u0010\u0015\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u0015\u0010\u0003J\u000f\u0010\u0016\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0016\u0010\u0003J\u0017\u0010\u0019\u001a\u00020\u00062\u0006\u0010\u0018\u001a\u00020\u0017H\u0007¢\u0006\u0004\b\u0019\u0010\u001aR(\u0010\u001c\u001a\u0004\u0018\u00010\u00042\b\u0010\u001b\u001a\u0004\u0018\u00010\u00048\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0016\u0010 \u001a\u00020\r8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b \u0010!R\u0016\u0010\"\u001a\u00020\r8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\"\u0010!¨\u0006%"}, d2 = {"Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/activities/UniversalCheckoutActivity;", "Lcom/disney/wdpro/support/activities/f;", "<init>", "()V", "Landroid/content/Context;", "base", "", "attachBaseContext", "(Landroid/content/Context;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "", "requestCode", "resultCode", "Landroid/content/Intent;", "data", "onActivityResult", "(IILandroid/content/Intent;)V", "onBackPressed", "onDestroy", "finish", "Lcom/disney/wdpro/profile_ui/manager/ProfileManager$LoginDataEvent;", "loginDataEvent", "onLoginEvent", "(Lcom/disney/wdpro/profile_ui/manager/ProfileManager$LoginDataEvent;)V", "value", "originalContext", "Landroid/content/Context;", "P1", "()Landroid/content/Context;", "finishExitAnimation", "I", "finishEnterAnimation", "Companion", "a", "commerce-hybrid-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class UniversalCheckoutActivity extends f {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private int finishEnterAnimation;
    private int finishExitAnimation;
    private Context originalContext;

    /* JADX INFO: renamed from: com.disney.wdpro.commerce_hybrid_ui.universal_checkout.activities.UniversalCheckoutActivity$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0013\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J_\u0010\u0013\u001a\u00020\u00122\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\r\u001a\u00020\f2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\u0010\u001a\u00020\u000f2\b\b\u0002\u0010\u0011\u001a\u00020\u000fH\u0007¢\u0006\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0015\u001a\u00020\u000f8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0017\u001a\u00020\u000f8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0017\u0010\u0016R\u0014\u0010\u0018\u001a\u00020\u000f8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0018\u0010\u0016R\u0014\u0010\u0019\u001a\u00020\u000f8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0019\u0010\u0016R\u0014\u0010\u001a\u001a\u00020\u000f8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001a\u0010\u0016R\u0014\u0010\u001b\u001a\u00020\u000f8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001b\u0010\u0016R\u0014\u0010\u001c\u001a\u00020\u000f8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001c\u0010\u0016R\u0014\u0010\u001d\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0014\u0010\u001f\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001f\u0010\u001eR\u0014\u0010 \u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b \u0010\u001eR\u0014\u0010!\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b!\u0010\u001eR\u0014\u0010\"\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b\"\u0010\u001eR\u0014\u0010#\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b#\u0010\u001eR\u0014\u0010$\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b$\u0010\u001e¨\u0006%"}, d2 = {"Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/activities/UniversalCheckoutActivity$a;", "", "<init>", "()V", "Landroid/app/Activity;", "currentActivity", "", "ucConfiguration", "Ljava/util/Calendar;", "systemTime", "Lbo/a;", "analyticsConfiguration", "", "isUCEnabled", "customHelpPhoneNumberType", "", "finishEnterAnimation", "finishExitAnimation", "Landroid/content/Intent;", "a", "(Landroid/app/Activity;Ljava/lang/String;Ljava/util/Calendar;Lbo/a;ZLjava/lang/String;II)Landroid/content/Intent;", "UC_REQUEST_CODE", "I", "ERROR_CREATE_ORDER", "ERROR_UNDERAGE", "RESULT_FINISH_SUCCESS", "RESULT_TICKET_SALES", "RESULT_MODS", "RESULT_MODS_HUB", "BUNDLE_UC_CONFIGURATION_KEY", "Ljava/lang/String;", "BUNDLE_UC_TOGGLE_KEY", "BUNDLE_UC_ANALYTICS_CONFIGURATION_KEY", "BUNDLE_UC_SYSTEM_TIME_KEY", "BUNDLE_UC_CUSTOM_HELP_PHONE_NUMBER_TYPE", "BUNDLE_UC_ENTER_EXIT_ANIMATION_KEY", "BUNDLE_UC_EXIT_ANIMATION_KEY", "commerce-hybrid-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @JvmOverloads
        public final Intent a(Activity currentActivity, String ucConfiguration, Calendar systemTime, a analyticsConfiguration, boolean isUCEnabled, String customHelpPhoneNumberType, int finishEnterAnimation, int finishExitAnimation) {
            Intent intent = new Intent(currentActivity, (Class<?>) UniversalCheckoutActivity.class);
            intent.putExtra("ucConfiguration", ucConfiguration);
            intent.putExtra("setSystemTime", systemTime);
            intent.putExtra("ucAnalyticsConfiguration", analyticsConfiguration);
            intent.putExtra("ucToggle", isUCEnabled);
            intent.putExtra("aligator_extra_activity_type", d.STACK);
            intent.putExtra("customHelpPhoneNumberType", customHelpPhoneNumberType);
            intent.putExtra("enterExitAnimationKey", finishEnterAnimation);
            intent.putExtra("exitAnimationKey", finishExitAnimation);
            return intent;
        }

        private Companion() {
        }
    }

    /* JADX INFO: renamed from: P1, reason: from getter */
    public final Context getOriginalContext() {
        return this.originalContext;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void attachBaseContext(Context base) {
        super/*com.disney.wdpro.commons.d*/.attachBaseContext(base);
        this.originalContext = base;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void finish() {
        int i;
        super.finish();
        int i2 = this.finishExitAnimation;
        if (i2 == 0 || (i = this.finishEnterAnimation) == 0) {
            return;
        }
        overridePendingTransition(i, i2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super/*com.disney.wdpro.commons.d*/.onActivityResult(requestCode, resultCode, data);
        Fragment fragmentN0 = getSupportFragmentManager().n0(zm.d.fragment_container);
        Intrinsics.checkNotNull(fragmentN0);
        fragmentN0.onActivityResult(com.disney.wdpro.commerce_hybrid_ui.universal_checkout.utils.a.INSTANCE.a(requestCode), resultCode, data);
    }

    public void onBackPressed() {
        Fragment fragmentN0 = getSupportFragmentManager().n0(zm.d.fragment_container);
        if (!(fragmentN0 instanceof UniversalCheckoutFragment)) {
            super.onBackPressed();
            return;
        }
        UniversalCheckoutFragment universalCheckoutFragment = (UniversalCheckoutFragment) fragmentN0;
        if (universalCheckoutFragment.x2()) {
            universalCheckoutFragment.sendBackButtonEvent();
            return;
        }
        if (universalCheckoutFragment.w2()) {
            universalCheckoutFragment.dismiss();
            return;
        }
        if (universalCheckoutFragment.E2()) {
            universalCheckoutFragment.D2();
        } else if (universalCheckoutFragment.q2()) {
            universalCheckoutFragment.F2();
        } else {
            super.onBackPressed();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onCreate(Bundle savedInstanceState) {
        ComponentCallbacks2 application = getApplication();
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.disney.wdpro.commerce_hybrid_ui.common.di.CommerceHybridComponentProvider");
        ((b) application).a();
        throw null;
    }

    protected void onDestroy() {
        if (b0.INSTANCE.a()) {
            c cVar = c.INSTANCE;
            CookieManager cookieManager = CookieManager.getInstance();
            Intrinsics.checkNotNullExpressionValue(cookieManager, "getInstance(...)");
            cVar.b(cookieManager);
        }
        super/*androidx.appcompat.app.d*/.onDestroy();
    }

    @Subscribe
    public final void onLoginEvent(ProfileManager.LoginDataEvent loginDataEvent) {
        Intrinsics.checkNotNullParameter(loginDataEvent, "loginDataEvent");
        Fragment fragmentN0 = getSupportFragmentManager().n0(zm.d.fragment_container);
        if (fragmentN0 instanceof UniversalCheckoutFragment) {
            ((UniversalCheckoutFragment) fragmentN0).B2(loginDataEvent.isSuccess());
        }
    }
}
