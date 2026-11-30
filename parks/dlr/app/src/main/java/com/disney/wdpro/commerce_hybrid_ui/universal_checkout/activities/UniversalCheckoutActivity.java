package com.disney.wdpro.commerce_hybrid_ui.universal_checkout.activities;

import android.app.Activity;
import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.webkit.CookieManager;
import androidx.fragment.app.Fragment;
import com.disney.wdpro.commerce_hybrid_ui.R;
import com.disney.wdpro.commerce_hybrid_ui.common.di.CommerceHybridComponentProvider;
import com.disney.wdpro.commerce_hybrid_ui.universal_checkout.analytics.UniversalCheckoutAnalyticsConfiguration;
import com.disney.wdpro.commerce_hybrid_ui.universal_checkout.fragments.UniversalCheckoutDownScreenFragment;
import com.disney.wdpro.commerce_hybrid_ui.universal_checkout.fragments.UniversalCheckoutFragment;
import com.disney.wdpro.commerce_hybrid_ui.universal_checkout.utils.ActivityResultUtils;
import com.disney.wdpro.commerce_hybrid_ui.universal_checkout.utils.HybridUtilities;
import com.disney.wdpro.commons.utils.b0;
import com.disney.wdpro.profile_ui.manager.ProfileManager;
import com.squareup.otto.Subscribe;
import java.io.Serializable;
import java.util.Calendar;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes31.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\r\u0018\u0000 #2\u00020\u0001:\u0001#B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\u000b\u001a\u00020\u00062\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0014¢\u0006\u0004\b\u000b\u0010\fJ)\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\r2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0014¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0014\u0010\u0003J\u000f\u0010\u0015\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u0015\u0010\u0003J\u000f\u0010\u0016\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0016\u0010\u0003J\u0017\u0010\u0019\u001a\u00020\u00062\u0006\u0010\u0018\u001a\u00020\u0017H\u0007¢\u0006\u0004\b\u0019\u0010\u001aR(\u0010\u001c\u001a\u0004\u0018\u00010\u00042\b\u0010\u001b\u001a\u0004\u0018\u00010\u00048\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0016\u0010 \u001a\u00020\r8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b \u0010!R\u0016\u0010\"\u001a\u00020\r8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\"\u0010!¨\u0006$"}, d2 = {"Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/activities/UniversalCheckoutActivity;", "Lcom/disney/wdpro/support/activities/f;", "<init>", "()V", "Landroid/content/Context;", "base", "", "attachBaseContext", "(Landroid/content/Context;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "", "requestCode", "resultCode", "Landroid/content/Intent;", "data", "onActivityResult", "(IILandroid/content/Intent;)V", "onBackPressed", "onDestroy", "finish", "Lcom/disney/wdpro/profile_ui/manager/ProfileManager$LoginDataEvent;", "loginDataEvent", "onLoginEvent", "(Lcom/disney/wdpro/profile_ui/manager/ProfileManager$LoginDataEvent;)V", "value", "originalContext", "Landroid/content/Context;", "getOriginalContext", "()Landroid/content/Context;", "finishExitAnimation", "I", "finishEnterAnimation", "Companion", "commerce-hybrid-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class UniversalCheckoutActivity extends com.disney.wdpro.support.activities.f {

    @NotNull
    private static final String BUNDLE_UC_ANALYTICS_CONFIGURATION_KEY = "ucAnalyticsConfiguration";

    @NotNull
    private static final String BUNDLE_UC_CONFIGURATION_KEY = "ucConfiguration";

    @NotNull
    private static final String BUNDLE_UC_CUSTOM_HELP_PHONE_NUMBER_TYPE = "customHelpPhoneNumberType";

    @NotNull
    private static final String BUNDLE_UC_ENTER_EXIT_ANIMATION_KEY = "enterExitAnimationKey";

    @NotNull
    private static final String BUNDLE_UC_EXIT_ANIMATION_KEY = "exitAnimationKey";

    @NotNull
    private static final String BUNDLE_UC_SYSTEM_TIME_KEY = "setSystemTime";

    @NotNull
    private static final String BUNDLE_UC_TOGGLE_KEY = "ucToggle";

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int ERROR_CREATE_ORDER = 1;
    public static final int ERROR_UNDERAGE = 2;
    public static final int RESULT_FINISH_SUCCESS = 3;
    public static final int RESULT_MODS = 5;
    public static final int RESULT_MODS_HUB = 6;
    public static final int RESULT_TICKET_SALES = 4;
    public static final int UC_REQUEST_CODE = 9687;
    private int finishEnterAnimation;
    private int finishExitAnimation;

    @Nullable
    private Context originalContext;

    @Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JX\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\r2\b\u0010\u0019\u001a\u0004\u0018\u00010\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001c2\u0006\u0010\u001d\u001a\u00020\u001e2\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\r2\b\b\u0002\u0010 \u001a\u00020\u00052\b\b\u0002\u0010!\u001a\u00020\u0005H\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\rX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\rX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\rX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\rX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\rX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\rX\u0082T¢\u0006\u0002\n\u0000¨\u0006\""}, d2 = {"Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/activities/UniversalCheckoutActivity$Companion;", "", "<init>", "()V", "UC_REQUEST_CODE", "", "ERROR_CREATE_ORDER", "ERROR_UNDERAGE", "RESULT_FINISH_SUCCESS", "RESULT_TICKET_SALES", "RESULT_MODS", "RESULT_MODS_HUB", "BUNDLE_UC_CONFIGURATION_KEY", "", "BUNDLE_UC_TOGGLE_KEY", "BUNDLE_UC_ANALYTICS_CONFIGURATION_KEY", "BUNDLE_UC_SYSTEM_TIME_KEY", "BUNDLE_UC_CUSTOM_HELP_PHONE_NUMBER_TYPE", "BUNDLE_UC_ENTER_EXIT_ANIMATION_KEY", "BUNDLE_UC_EXIT_ANIMATION_KEY", "createIntent", "Landroid/content/Intent;", "currentActivity", "Landroid/app/Activity;", UniversalCheckoutActivity.BUNDLE_UC_CONFIGURATION_KEY, "systemTime", "Ljava/util/Calendar;", "analyticsConfiguration", "Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/analytics/UniversalCheckoutAnalyticsConfiguration;", "isUCEnabled", "", UniversalCheckoutActivity.BUNDLE_UC_CUSTOM_HELP_PHONE_NUMBER_TYPE, "finishEnterAnimation", "finishExitAnimation", "commerce-hybrid-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ Intent createIntent$default(Companion companion, Activity activity, String str, Calendar calendar, UniversalCheckoutAnalyticsConfiguration universalCheckoutAnalyticsConfiguration, boolean z, String str2, int i, int i2, int i3, Object obj) {
            return companion.createIntent(activity, str, calendar, universalCheckoutAnalyticsConfiguration, z, (i3 & 32) != 0 ? null : str2, (i3 & 64) != 0 ? 0 : i, (i3 & 128) != 0 ? 0 : i2);
        }

        @JvmStatic
        @JvmOverloads
        @NotNull
        public final Intent createIntent(@Nullable Activity activity, @Nullable String str, @Nullable Calendar calendar, @Nullable UniversalCheckoutAnalyticsConfiguration universalCheckoutAnalyticsConfiguration, boolean z) {
            return createIntent$default(this, activity, str, calendar, universalCheckoutAnalyticsConfiguration, z, null, 0, 0, 224, null);
        }

        private Companion() {
        }

        @JvmStatic
        @JvmOverloads
        @NotNull
        public final Intent createIntent(@Nullable Activity activity, @Nullable String str, @Nullable Calendar calendar, @Nullable UniversalCheckoutAnalyticsConfiguration universalCheckoutAnalyticsConfiguration, boolean z, @Nullable String str2) {
            return createIntent$default(this, activity, str, calendar, universalCheckoutAnalyticsConfiguration, z, str2, 0, 0, 192, null);
        }

        @JvmStatic
        @JvmOverloads
        @NotNull
        public final Intent createIntent(@Nullable Activity activity, @Nullable String str, @Nullable Calendar calendar, @Nullable UniversalCheckoutAnalyticsConfiguration universalCheckoutAnalyticsConfiguration, boolean z, @Nullable String str2, int i) {
            return createIntent$default(this, activity, str, calendar, universalCheckoutAnalyticsConfiguration, z, str2, i, 0, 128, null);
        }

        @JvmStatic
        @JvmOverloads
        @NotNull
        public final Intent createIntent(@Nullable Activity currentActivity, @Nullable String ucConfiguration, @Nullable Calendar systemTime, @Nullable UniversalCheckoutAnalyticsConfiguration analyticsConfiguration, boolean isUCEnabled, @Nullable String customHelpPhoneNumberType, int finishEnterAnimation, int finishExitAnimation) {
            Intent intent = new Intent(currentActivity, (Class<?>) UniversalCheckoutActivity.class);
            intent.putExtra(UniversalCheckoutActivity.BUNDLE_UC_CONFIGURATION_KEY, ucConfiguration);
            intent.putExtra(UniversalCheckoutActivity.BUNDLE_UC_SYSTEM_TIME_KEY, systemTime);
            intent.putExtra(UniversalCheckoutActivity.BUNDLE_UC_ANALYTICS_CONFIGURATION_KEY, analyticsConfiguration);
            intent.putExtra(UniversalCheckoutActivity.BUNDLE_UC_TOGGLE_KEY, isUCEnabled);
            intent.putExtra("aligator_extra_activity_type", (Serializable) com.disney.wdpro.aligator.d.STACK);
            intent.putExtra(UniversalCheckoutActivity.BUNDLE_UC_CUSTOM_HELP_PHONE_NUMBER_TYPE, customHelpPhoneNumberType);
            intent.putExtra(UniversalCheckoutActivity.BUNDLE_UC_ENTER_EXIT_ANIMATION_KEY, finishEnterAnimation);
            intent.putExtra(UniversalCheckoutActivity.BUNDLE_UC_EXIT_ANIMATION_KEY, finishExitAnimation);
            return intent;
        }
    }

    @JvmStatic
    @JvmOverloads
    @NotNull
    public static final Intent createIntent(@Nullable Activity activity, @Nullable String str, @Nullable Calendar calendar, @Nullable UniversalCheckoutAnalyticsConfiguration universalCheckoutAnalyticsConfiguration, boolean z) {
        return INSTANCE.createIntent(activity, str, calendar, universalCheckoutAnalyticsConfiguration, z);
    }

    public void attachBaseContext(@Nullable Context base) {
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

    @Nullable
    public final Context getOriginalContext() {
        return this.originalContext;
    }

    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super/*com.disney.wdpro.commons.d*/.onActivityResult(requestCode, resultCode, data);
        Fragment fragmentN0 = getSupportFragmentManager().n0(R.id.fragment_container);
        Intrinsics.checkNotNull(fragmentN0);
        fragmentN0.onActivityResult(ActivityResultUtils.INSTANCE.internalAndroidRequestCodeToFragment(requestCode), resultCode, data);
    }

    public void onBackPressed() {
        UniversalCheckoutFragment universalCheckoutFragmentN0 = getSupportFragmentManager().n0(R.id.fragment_container);
        if (!(universalCheckoutFragmentN0 instanceof UniversalCheckoutFragment)) {
            super.onBackPressed();
            return;
        }
        UniversalCheckoutFragment universalCheckoutFragment = universalCheckoutFragmentN0;
        if (universalCheckoutFragment.isModalOpened()) {
            universalCheckoutFragment.sendBackButtonEvent();
            return;
        }
        if (universalCheckoutFragment.isConfirmationLoaded()) {
            universalCheckoutFragment.dismiss();
            return;
        }
        if (universalCheckoutFragment.shouldShowDismissModal()) {
            universalCheckoutFragment.sendMessageToShowDismissModal();
        } else if (universalCheckoutFragment.canWebViewGoBack()) {
            universalCheckoutFragment.webViewGoBack();
        } else {
            super.onBackPressed();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        String string;
        boolean z;
        Calendar calendar;
        UniversalCheckoutAnalyticsConfiguration universalCheckoutAnalyticsConfiguration;
        String string2;
        ComponentCallbacks2 application = getApplication();
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.disney.wdpro.commerce_hybrid_ui.common.di.CommerceHybridComponentProvider");
        ((CommerceHybridComponentProvider) application).getCommerceHybridComponent().inject(this);
        Bundle extras = getIntent().getExtras();
        if (extras != null) {
            string = extras.getString(BUNDLE_UC_CONFIGURATION_KEY);
            calendar = (Calendar) extras.getSerializable(BUNDLE_UC_SYSTEM_TIME_KEY);
            universalCheckoutAnalyticsConfiguration = (UniversalCheckoutAnalyticsConfiguration) extras.getSerializable(BUNDLE_UC_ANALYTICS_CONFIGURATION_KEY);
            z = extras.getBoolean(BUNDLE_UC_TOGGLE_KEY);
            string2 = extras.getString(BUNDLE_UC_CUSTOM_HELP_PHONE_NUMBER_TYPE);
            this.finishEnterAnimation = extras.getInt(BUNDLE_UC_ENTER_EXIT_ANIMATION_KEY);
            this.finishExitAnimation = extras.getInt(BUNDLE_UC_EXIT_ANIMATION_KEY);
        } else {
            string = null;
            z = false;
            calendar = null;
            universalCheckoutAnalyticsConfiguration = null;
            string2 = null;
        }
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_common_hybrid_without_loader);
        try {
            getStackComponent().getToolbar().hide();
        } catch (UnsupportedOperationException e) {
            e.getMessage();
        }
        if (z) {
            ((com.disney.wdpro.commons.d) this).navigator.v(UniversalCheckoutFragment.INSTANCE.newInstance(string, calendar, universalCheckoutAnalyticsConfiguration, string2)).m().navigate();
        } else {
            ((com.disney.wdpro.commons.d) this).navigator.v(UniversalCheckoutDownScreenFragment.INSTANCE.newInstance()).m().navigate();
        }
    }

    protected void onDestroy() {
        if (b0.INSTANCE.a()) {
            HybridUtilities hybridUtilities = HybridUtilities.INSTANCE;
            CookieManager cookieManager = CookieManager.getInstance();
            Intrinsics.checkNotNullExpressionValue(cookieManager, "getInstance(...)");
            hybridUtilities.clearCookies(cookieManager);
        }
        super/*androidx.appcompat.app.d*/.onDestroy();
    }

    @Subscribe
    public final void onLoginEvent(@NotNull ProfileManager.LoginDataEvent loginDataEvent) {
        Intrinsics.checkNotNullParameter(loginDataEvent, "loginDataEvent");
        UniversalCheckoutFragment universalCheckoutFragmentN0 = getSupportFragmentManager().n0(R.id.fragment_container);
        if (universalCheckoutFragmentN0 instanceof UniversalCheckoutFragment) {
            universalCheckoutFragmentN0.onLoginEvent(loginDataEvent.isSuccess());
        }
    }

    @JvmStatic
    @JvmOverloads
    @NotNull
    public static final Intent createIntent(@Nullable Activity activity, @Nullable String str, @Nullable Calendar calendar, @Nullable UniversalCheckoutAnalyticsConfiguration universalCheckoutAnalyticsConfiguration, boolean z, @Nullable String str2) {
        return INSTANCE.createIntent(activity, str, calendar, universalCheckoutAnalyticsConfiguration, z, str2);
    }

    @JvmStatic
    @JvmOverloads
    @NotNull
    public static final Intent createIntent(@Nullable Activity activity, @Nullable String str, @Nullable Calendar calendar, @Nullable UniversalCheckoutAnalyticsConfiguration universalCheckoutAnalyticsConfiguration, boolean z, @Nullable String str2, int i) {
        return INSTANCE.createIntent(activity, str, calendar, universalCheckoutAnalyticsConfiguration, z, str2, i);
    }

    @JvmStatic
    @JvmOverloads
    @NotNull
    public static final Intent createIntent(@Nullable Activity activity, @Nullable String str, @Nullable Calendar calendar, @Nullable UniversalCheckoutAnalyticsConfiguration universalCheckoutAnalyticsConfiguration, boolean z, @Nullable String str2, int i, int i2) {
        return INSTANCE.createIntent(activity, str, calendar, universalCheckoutAnalyticsConfiguration, z, str2, i, i2);
    }
}
