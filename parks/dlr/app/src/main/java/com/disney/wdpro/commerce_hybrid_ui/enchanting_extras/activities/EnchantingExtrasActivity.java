package com.disney.wdpro.commerce_hybrid_ui.enchanting_extras.activities;

import android.content.ActivityNotFoundException;
import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.webkit.CookieManager;
import com.disney.wdpro.aligator.DeepLinkNavigationEntry;
import com.disney.wdpro.aligator.FragmentNavigationEntry;
import com.disney.wdpro.aligator.c;
import com.disney.wdpro.aligator.d;
import com.disney.wdpro.commerce_hybrid_ui.R;
import com.disney.wdpro.commerce_hybrid_ui.common.di.CommerceHybridComponentProvider;
import com.disney.wdpro.commerce_hybrid_ui.common.utils.StringUtils;
import com.disney.wdpro.commerce_hybrid_ui.enchanting_extras.config.EnchantingExtrasConstants;
import com.disney.wdpro.commerce_hybrid_ui.enchanting_extras.fragment.EnchantingExtrasDownScreenFragment;
import com.disney.wdpro.commerce_hybrid_ui.enchanting_extras.fragment.EnchantingExtrasFragment;
import com.disney.wdpro.commerce_hybrid_ui.enchanting_extras.utils.HybridUtilities;
import com.disney.wdpro.commerce_hybrid_ui.universal_checkout.managers.UniversalCheckoutDataManager;
import com.disney.wdpro.commerce_hybrid_ui.universal_checkout.utils.ActivityResultUtils;
import com.disney.wdpro.commons.config.RemoteConfiguration;
import com.disney.wdpro.commons.config.RemoteConfigurationKt;
import com.disney.wdpro.commons.utils.a;
import com.disney.wdpro.commons.utils.b0;
import com.disney.wdpro.profile_ui.ProfileConfiguration;
import com.disney.wdpro.profile_ui.lightbox.LightBoxCallbacks;
import com.disney.wdpro.profile_ui.manager.ProfileManager;
import com.disney.wdpro.support.activities.f;
import com.disney.wdpro.support.anim.e;
import com.google.common.collect.n1;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import com.squareup.otto.Subscribe;
import java.io.Serializable;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes31.dex */
@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u001c\u0018\u0000 W2\u00020\u00012\u00020\u0002:\u0001WB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0019\u0010\f\u001a\u00020\u00072\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0014¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u000e\u0010\u0004J\u000f\u0010\u000f\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u000f\u0010\u0004J)\u0010\u0015\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u00102\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0014¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u0007H\u0014¢\u0006\u0004\b\u0017\u0010\u0004J\u000f\u0010\u0018\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0018\u0010\u0004J\u000f\u0010\u0019\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0019\u0010\u0004J\u000f\u0010\u001a\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u001a\u0010\u0004J/\u0010!\u001a\u00020\u00072\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001d\u001a\u00020\u001b2\u0006\u0010\u001e\u001a\u00020\u001b2\u0006\u0010 \u001a\u00020\u001fH\u0016¢\u0006\u0004\b!\u0010\"J\u0017\u0010%\u001a\u00020\u00072\u0006\u0010$\u001a\u00020#H\u0007¢\u0006\u0004\b%\u0010&R\"\u0010(\u001a\u00020'8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R\"\u0010/\u001a\u00020.8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b/\u00100\u001a\u0004\b1\u00102\"\u0004\b3\u00104R\"\u00106\u001a\u0002058\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b6\u00107\u001a\u0004\b8\u00109\"\u0004\b:\u0010;R\"\u0010=\u001a\u00020<8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b=\u0010>\u001a\u0004\b?\u0010@\"\u0004\bA\u0010BR\"\u0010C\u001a\u00020\u00058\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\bC\u0010D\u001a\u0004\bE\u0010F\"\u0004\bG\u0010\tR\u0018\u0010H\u001a\u0004\u0018\u00010\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bH\u0010IR\u0018\u0010J\u001a\u0004\u0018\u00010\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bJ\u0010IR\u0018\u0010K\u001a\u0004\u0018\u00010\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bK\u0010IR\u0018\u0010L\u001a\u0004\u0018\u00010\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bL\u0010IR\u0018\u0010M\u001a\u0004\u0018\u00010\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bM\u0010IR\u0018\u0010N\u001a\u0004\u0018\u00010\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bN\u0010IR\u0018\u0010O\u001a\u0004\u0018\u00010\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bO\u0010IR\u0018\u0010P\u001a\u0004\u0018\u00010\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bP\u0010IR\u0018\u0010Q\u001a\u0004\u0018\u00010\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bQ\u0010IR\u0014\u0010R\u001a\u00020\u00108\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\bR\u0010SR\u0014\u0010T\u001a\u00020\u00108\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\bT\u0010SR\u0014\u0010U\u001a\u00020\u001f8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bU\u0010V¨\u0006X"}, d2 = {"Lcom/disney/wdpro/commerce_hybrid_ui/enchanting_extras/activities/EnchantingExtrasActivity;", "Lcom/disney/wdpro/support/activities/f;", "Lcom/disney/wdpro/commerce_hybrid_ui/enchanting_extras/fragment/EnchantingExtrasFragment$OnEnchantingExtrasFragmentListener;", "<init>", "()V", "Landroid/content/Context;", "base", "", "attachBaseContext", "(Landroid/content/Context;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "onBackPressed", "finish", "", "requestCode", "resultCode", "Landroid/content/Intent;", "data", "onActivityResult", "(IILandroid/content/Intent;)V", "onDestroy", "onDismissPressed", "onBackNavigation", "onLoginPressed", "", "park", "facilityId", "entityType", "", "withBackNavigation", "navigateToFinderDetail", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V", "Lcom/disney/wdpro/profile_ui/manager/ProfileManager$LoginDataEvent;", "loginDataEvent", "onLoginEvent", "(Lcom/disney/wdpro/profile_ui/manager/ProfileManager$LoginDataEvent;)V", "Lcom/disney/wdpro/commons/config/RemoteConfiguration;", "remoteConfiguration", "Lcom/disney/wdpro/commons/config/RemoteConfiguration;", "getRemoteConfiguration", "()Lcom/disney/wdpro/commons/config/RemoteConfiguration;", "setRemoteConfiguration", "(Lcom/disney/wdpro/commons/config/RemoteConfiguration;)V", "Lcom/disney/wdpro/commons/utils/a;", "appVersionUtils", "Lcom/disney/wdpro/commons/utils/a;", "getAppVersionUtils", "()Lcom/disney/wdpro/commons/utils/a;", "setAppVersionUtils", "(Lcom/disney/wdpro/commons/utils/a;)V", "Lcom/disney/wdpro/profile_ui/ProfileConfiguration;", "profileConfiguration", "Lcom/disney/wdpro/profile_ui/ProfileConfiguration;", "getProfileConfiguration", "()Lcom/disney/wdpro/profile_ui/ProfileConfiguration;", "setProfileConfiguration", "(Lcom/disney/wdpro/profile_ui/ProfileConfiguration;)V", "Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/managers/UniversalCheckoutDataManager;", "universalCheckoutDataManager", "Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/managers/UniversalCheckoutDataManager;", "getUniversalCheckoutDataManager", "()Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/managers/UniversalCheckoutDataManager;", "setUniversalCheckoutDataManager", "(Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/managers/UniversalCheckoutDataManager;)V", "originalContext", "Landroid/content/Context;", "getOriginalContext", "()Landroid/content/Context;", "setOriginalContext", "entryPointId", "Ljava/lang/String;", EnchantingExtrasActivity.BUNDLE_URL_FRIENDLY_ID, "presentationType", EnchantingExtrasActivity.BUNDLE_AGE_GROUPS, EnchantingExtrasActivity.BUNDLE_QUANTITIES, "startDate", EnchantingExtrasActivity.BUNDLE_END_DATE, "timeString", EnchantingExtrasActivity.BUNDLE_DEEPLINK, "finishExitAnimation", "I", "finishEnterAnimation", "isScreenEnabled", "()Z", "Companion", "commerce-hybrid-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@Instrumented
public final class EnchantingExtrasActivity extends f implements EnchantingExtrasFragment.OnEnchantingExtrasFragmentListener {

    @NotNull
    private static final String BUNDLE_AGE_GROUPS = "ageGroups";

    @NotNull
    private static final String BUNDLE_DEEPLINK = "deeplink";

    @NotNull
    private static final String BUNDLE_END_DATE = "endDate";

    @NotNull
    private static final String BUNDLE_ENTRY_POINT_KEY = "entryPoint";

    @NotNull
    private static final String BUNDLE_PRESENTATION = "presentation";

    @NotNull
    private static final String BUNDLE_QUANTITIES = "quantities";

    @NotNull
    private static final String BUNDLE_START_DATE = "startDate";

    @NotNull
    private static final String BUNDLE_TIME = "time";

    @NotNull
    private static final String BUNDLE_URL_FRIENDLY_ID = "urlFriendlyId";

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Nullable
    private String ageGroups;

    @Inject
    public a appVersionUtils;

    @Nullable
    private String deeplink;

    @Nullable
    private String endDate;

    @Nullable
    private String entryPointId;
    public Context originalContext;

    @Nullable
    private String presentationType;

    @Inject
    public ProfileConfiguration profileConfiguration;

    @Nullable
    private String quantities;

    @Inject
    public RemoteConfiguration remoteConfiguration;

    @Nullable
    private String startDate;

    @Nullable
    private String timeString;

    @Inject
    public UniversalCheckoutDataManager universalCheckoutDataManager;

    @Nullable
    private String urlFriendlyId;
    private final int finishExitAnimation = R.anim.slide_out_to_right;
    private final int finishEnterAnimation = R.anim.do_nothing;

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J&\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u00052\b\u0010\u0013\u001a\u0004\u0018\u00010\u0005H\u0007J\u001e\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0005H\u0007Jb\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u00052\b\u0010\u0013\u001a\u0004\u0018\u00010\u00052\b\u0010\u0014\u001a\u0004\u0018\u00010\u00052\b\u0010\u0015\u001a\u0004\u0018\u00010\u00052\b\u0010\u0016\u001a\u0004\u0018\u00010\u00052\b\u0010\u0017\u001a\u0004\u0018\u00010\u00052\b\u0010\u0018\u001a\u0004\u0018\u00010\u00052\b\u0010\u0019\u001a\u0004\u0018\u00010\u0005H\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u001a"}, d2 = {"Lcom/disney/wdpro/commerce_hybrid_ui/enchanting_extras/activities/EnchantingExtrasActivity$Companion;", "", "<init>", "()V", "BUNDLE_ENTRY_POINT_KEY", "", "BUNDLE_URL_FRIENDLY_ID", "BUNDLE_PRESENTATION", "BUNDLE_AGE_GROUPS", "BUNDLE_QUANTITIES", "BUNDLE_START_DATE", "BUNDLE_END_DATE", "BUNDLE_TIME", "BUNDLE_DEEPLINK", "createIntent", "Landroid/content/Intent;", "context", "Landroid/content/Context;", "entryPointId", EnchantingExtrasActivity.BUNDLE_URL_FRIENDLY_ID, EnchantingExtrasActivity.BUNDLE_AGE_GROUPS, EnchantingExtrasActivity.BUNDLE_QUANTITIES, "startDate", EnchantingExtrasActivity.BUNDLE_END_DATE, EnchantingExtrasActivity.BUNDLE_TIME, EnchantingExtrasActivity.BUNDLE_DEEPLINK, "commerce-hybrid-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @NotNull
        public final Intent createIntent(@Nullable Context context, @Nullable String entryPointId, @Nullable String urlFriendlyId) {
            Intent intent = new Intent(context, (Class<?>) EnchantingExtrasActivity.class);
            intent.putExtra("entryPoint", entryPointId);
            intent.putExtra(EnchantingExtrasActivity.BUNDLE_URL_FRIENDLY_ID, urlFriendlyId);
            intent.putExtra("aligator_extra_activity_type", (Serializable) d.STACK);
            return intent;
        }

        private Companion() {
        }

        @JvmStatic
        @Nullable
        public final Intent createIntent(@Nullable Context context, @Nullable String entryPointId) {
            return createIntent(context, entryPointId, null);
        }

        @JvmStatic
        @NotNull
        public final Intent createIntent(@Nullable Context context, @Nullable String entryPointId, @Nullable String urlFriendlyId, @Nullable String ageGroups, @Nullable String quantities, @Nullable String startDate, @Nullable String endDate, @Nullable String time, @Nullable String deeplink) {
            Intent intent = new Intent(context, (Class<?>) EnchantingExtrasActivity.class);
            intent.putExtra("entryPoint", entryPointId);
            intent.putExtra(EnchantingExtrasActivity.BUNDLE_URL_FRIENDLY_ID, urlFriendlyId);
            intent.putExtra(EnchantingExtrasActivity.BUNDLE_AGE_GROUPS, ageGroups);
            intent.putExtra(EnchantingExtrasActivity.BUNDLE_QUANTITIES, quantities);
            intent.putExtra("startDate", startDate);
            intent.putExtra(EnchantingExtrasActivity.BUNDLE_END_DATE, endDate);
            intent.putExtra(EnchantingExtrasActivity.BUNDLE_TIME, time);
            intent.putExtra(EnchantingExtrasActivity.BUNDLE_DEEPLINK, deeplink);
            intent.putExtra("aligator_extra_activity_type", (Serializable) d.STACK);
            return intent;
        }
    }

    @JvmStatic
    @Nullable
    public static final Intent createIntent(@Nullable Context context, @Nullable String str) {
        return INSTANCE.createIntent(context, str);
    }

    private final boolean isScreenEnabled() {
        if (Intrinsics.areEqual(EnchantingExtrasConstants.LIST_PAGE_ENTRYPOINT, this.entryPointId) && getAppVersionUtils().b(RemoteConfigurationKt.getAsString(getRemoteConfiguration(), "minAppVersionForEECListingScreenAndroid"), false)) {
            return true;
        }
        return (Intrinsics.areEqual(EnchantingExtrasConstants.CONFIG_PAGE_ENTRYPOINT, this.entryPointId) && getAppVersionUtils().b(RemoteConfigurationKt.getAsString(getRemoteConfiguration(), "minAppVersionForEECConfigScreenAndroid"), false)) || Intrinsics.areEqual(EnchantingExtrasConstants.PROFILE_PAGE_ENTRYPOINT, this.entryPointId) || Intrinsics.areEqual("checkout-landing-page", this.entryPointId);
    }

    public void attachBaseContext(@NotNull Context base) {
        Intrinsics.checkNotNullParameter(base, "base");
        super/*com.disney.wdpro.commons.d*/.attachBaseContext(base);
        setOriginalContext(base);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void finish() {
        super.finish();
        overridePendingTransition(this.finishEnterAnimation, this.finishExitAnimation);
    }

    @NotNull
    public final a getAppVersionUtils() {
        a aVar = this.appVersionUtils;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("appVersionUtils");
        return null;
    }

    @NotNull
    public final Context getOriginalContext() {
        Context context = this.originalContext;
        if (context != null) {
            return context;
        }
        Intrinsics.throwUninitializedPropertyAccessException("originalContext");
        return null;
    }

    @NotNull
    public final ProfileConfiguration getProfileConfiguration() {
        ProfileConfiguration profileConfiguration = this.profileConfiguration;
        if (profileConfiguration != null) {
            return profileConfiguration;
        }
        Intrinsics.throwUninitializedPropertyAccessException("profileConfiguration");
        return null;
    }

    @NotNull
    public final RemoteConfiguration getRemoteConfiguration() {
        RemoteConfiguration remoteConfiguration = this.remoteConfiguration;
        if (remoteConfiguration != null) {
            return remoteConfiguration;
        }
        Intrinsics.throwUninitializedPropertyAccessException("remoteConfiguration");
        return null;
    }

    @NotNull
    public final UniversalCheckoutDataManager getUniversalCheckoutDataManager() {
        UniversalCheckoutDataManager universalCheckoutDataManager = this.universalCheckoutDataManager;
        if (universalCheckoutDataManager != null) {
            return universalCheckoutDataManager;
        }
        Intrinsics.throwUninitializedPropertyAccessException("universalCheckoutDataManager");
        return null;
    }

    @Override // com.disney.wdpro.commerce_hybrid_ui.enchanting_extras.fragment.EnchantingExtrasFragment.OnEnchantingExtrasFragmentListener
    public void navigateToFinderDetail(@NotNull String park, @NotNull String facilityId, @NotNull String entityType, boolean withBackNavigation) {
        Intrinsics.checkNotNullParameter(park, "park");
        Intrinsics.checkNotNullParameter(facilityId, "facilityId");
        Intrinsics.checkNotNullParameter(entityType, "entityType");
        Uri finderPathUri = StringUtils.getFinderPathUri(park, facilityId, entityType);
        DeepLinkNavigationEntry.b bVar = new DeepLinkNavigationEntry.b(finderPathUri);
        Bundle bundle = new Bundle();
        bundle.putSerializable("aligator_extra_activity_type", d.STACK);
        if (withBackNavigation) {
            bundle.putStringArrayList(EnchantingExtrasConstants.BACK_NAVIGATION_IDENTIFIERS_KEY, n1.l(new String[]{"bookreservation"}));
        }
        bVar.o(bundle);
        LogInstrumentation.d("EECDetailPlugin", "Uri: " + finderPathUri);
        try {
            ((com.disney.wdpro.commons.d) this).navigator.o(bVar.k());
        } catch (ActivityNotFoundException unused) {
        }
    }

    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        EnchantingExtrasFragment enchantingExtrasFragmentN0 = getSupportFragmentManager().n0(R.id.fragment_container);
        EnchantingExtrasFragment enchantingExtrasFragment = enchantingExtrasFragmentN0 instanceof EnchantingExtrasFragment ? enchantingExtrasFragmentN0 : null;
        if (enchantingExtrasFragment != null) {
            enchantingExtrasFragment.onActivityResult(ActivityResultUtils.INSTANCE.internalAndroidRequestCodeToFragment(requestCode), resultCode, data);
        }
        super/*com.disney.wdpro.commons.d*/.onActivityResult(requestCode, resultCode, data);
    }

    @Override // com.disney.wdpro.commerce_hybrid_ui.enchanting_extras.fragment.EnchantingExtrasFragment.OnEnchantingExtrasFragmentListener
    public void onBackNavigation() {
        onBackPressed();
    }

    public void onBackPressed() {
        EnchantingExtrasFragment enchantingExtrasFragmentN0 = getSupportFragmentManager().n0(R.id.fragment_container);
        if (!(enchantingExtrasFragmentN0 instanceof EnchantingExtrasFragment)) {
            super.onBackPressed();
            return;
        }
        EnchantingExtrasFragment enchantingExtrasFragment = enchantingExtrasFragmentN0;
        String webViewUrl = enchantingExtrasFragment.getWebViewUrl();
        if (enchantingExtrasFragment.isModalOpened()) {
            enchantingExtrasFragment.sendBackButtonEvent();
            return;
        }
        if (enchantingExtrasFragment.isConfirmationLoaded()) {
            enchantingExtrasFragment.dismiss();
            return;
        }
        if ((StringsKt.equals(EnchantingExtrasConstants.LIST_PAGE_ENTRYPOINT, this.entryPointId, true) && StringsKt.endsWith$default(webViewUrl, "enchanting-extras-collection", false, 2, (Object) null)) || ((StringsKt.equals(EnchantingExtrasConstants.LIST_PAGE_ENTRYPOINT, this.entryPointId, true) && StringsKt.endsWith$default(webViewUrl, EnchantingExtrasConstants.ENCHANTING_EXTRAS_COLLECTION_NATIVE_LOADER, false, 2, (Object) null)) || (StringsKt.equals(EnchantingExtrasConstants.CONFIG_PAGE_ENTRYPOINT, this.entryPointId, true) && (StringsKt.endsWith$default(webViewUrl, HybridUtilities.REFERRER_DETAIL, false, 2, (Object) null) || StringsKt.contains$default(webViewUrl, "enchanting-extras-collection", false, 2, (Object) null))))) {
            super.onBackPressed();
            return;
        }
        if (StringsKt.contains$default(webViewUrl, "enchanting-extras-collection", false, 2, (Object) null)) {
            enchantingExtrasFragment.navigateToListScreen();
        } else if (enchantingExtrasFragment.canWebViewGoBack()) {
            enchantingExtrasFragment.webViewGoBack();
        } else {
            super.onBackPressed();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        ComponentCallbacks2 application = getApplication();
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.disney.wdpro.commerce_hybrid_ui.common.di.CommerceHybridComponentProvider");
        ((CommerceHybridComponentProvider) application).getCommerceHybridComponent().inject(this);
        Bundle extras = getIntent().getExtras();
        if (extras != null) {
            this.entryPointId = extras.getString("entryPoint");
            this.urlFriendlyId = extras.getString(BUNDLE_URL_FRIENDLY_ID);
            this.presentationType = extras.getString(BUNDLE_PRESENTATION);
            this.ageGroups = extras.getString(BUNDLE_AGE_GROUPS);
            this.quantities = extras.getString(BUNDLE_QUANTITIES);
            this.startDate = extras.getString("startDate");
            this.endDate = extras.getString(BUNDLE_END_DATE);
            this.timeString = extras.getString(BUNDLE_TIME);
            this.deeplink = extras.getString(BUNDLE_DEEPLINK);
        }
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_common_hybrid_without_loader);
        try {
            getStackComponent().getToolbar().hide();
        } catch (UnsupportedOperationException e) {
            e.getMessage();
        }
        if (!isScreenEnabled()) {
            ((com.disney.wdpro.commons.d) this).navigator.v(EnchantingExtrasDownScreenFragment.INSTANCE.newInstance()).m().navigate();
            return;
        }
        c cVar = ((com.disney.wdpro.commons.d) this).navigator;
        EnchantingExtrasFragment.Companion companion = EnchantingExtrasFragment.INSTANCE;
        String str = this.entryPointId;
        Intrinsics.checkNotNull(str);
        FragmentNavigationEntry.b bVarM = cVar.v(companion.newInstance(str, this.urlFriendlyId, this.presentationType, this.ageGroups, this.quantities, this.startDate, this.endDate, this.timeString, this.deeplink)).m();
        if (StringsKt.equals(EnchantingExtrasConstants.CONFIG_PAGE_ENTRYPOINT, this.entryPointId, true)) {
            bVarM.withAnimations(new e());
        }
        bVarM.navigate();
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

    @Override // com.disney.wdpro.commerce_hybrid_ui.enchanting_extras.fragment.EnchantingExtrasFragment.OnEnchantingExtrasFragmentListener
    public void onDismissPressed() {
        finish();
    }

    @Subscribe
    public final void onLoginEvent(@NotNull ProfileManager.LoginDataEvent loginDataEvent) {
        Intrinsics.checkNotNullParameter(loginDataEvent, "loginDataEvent");
        EnchantingExtrasFragment enchantingExtrasFragmentN0 = getSupportFragmentManager().n0(R.id.fragment_container);
        if (enchantingExtrasFragmentN0 instanceof EnchantingExtrasFragment) {
            enchantingExtrasFragmentN0.onLoginEvent(loginDataEvent.isSuccess());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.commerce_hybrid_ui.enchanting_extras.fragment.EnchantingExtrasFragment.OnEnchantingExtrasFragmentListener
    public void onLoginPressed() {
        ProfileConfiguration profileConfiguration = getProfileConfiguration();
        Intrinsics.checkNotNull(profileConfiguration);
        navigate((String) null, profileConfiguration.getProfileNavEntriesBuilderProvider().getNavigationEntryForSecondarySignIn(this).withCallbacks(new LightBoxCallbacks() { // from class: com.disney.wdpro.commerce_hybrid_ui.enchanting_extras.activities.EnchantingExtrasActivity.onLoginPressed.1
            public boolean onCancel() {
                EnchantingExtrasFragment enchantingExtrasFragmentN0 = EnchantingExtrasActivity.this.getSupportFragmentManager().n0(R.id.fragment_container);
                if (enchantingExtrasFragmentN0 instanceof EnchantingExtrasFragment) {
                    EnchantingExtrasFragment enchantingExtrasFragment = enchantingExtrasFragmentN0;
                    enchantingExtrasFragment.onFinishLoadingScreen();
                    String webViewUrl = enchantingExtrasFragment.getWebViewUrl();
                    if (webViewUrl != null && StringsKt.contains$default(webViewUrl, "checkout-booking", false, 2, (Object) null)) {
                        enchantingExtrasFragment.webViewGoBack();
                    }
                }
                return true;
            }

            public boolean onError() {
                return false;
            }

            public boolean onSuccess() {
                return false;
            }
        }).build());
    }

    public final void setAppVersionUtils(@NotNull a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "<set-?>");
        this.appVersionUtils = aVar;
    }

    public final void setOriginalContext(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "<set-?>");
        this.originalContext = context;
    }

    public final void setProfileConfiguration(@NotNull ProfileConfiguration profileConfiguration) {
        Intrinsics.checkNotNullParameter(profileConfiguration, "<set-?>");
        this.profileConfiguration = profileConfiguration;
    }

    public final void setRemoteConfiguration(@NotNull RemoteConfiguration remoteConfiguration) {
        Intrinsics.checkNotNullParameter(remoteConfiguration, "<set-?>");
        this.remoteConfiguration = remoteConfiguration;
    }

    public final void setUniversalCheckoutDataManager(@NotNull UniversalCheckoutDataManager universalCheckoutDataManager) {
        Intrinsics.checkNotNullParameter(universalCheckoutDataManager, "<set-?>");
        this.universalCheckoutDataManager = universalCheckoutDataManager;
    }

    @JvmStatic
    @NotNull
    public static final Intent createIntent(@Nullable Context context, @Nullable String str, @Nullable String str2) {
        return INSTANCE.createIntent(context, str, str2);
    }

    @JvmStatic
    @NotNull
    public static final Intent createIntent(@Nullable Context context, @Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable String str6, @Nullable String str7, @Nullable String str8) {
        return INSTANCE.createIntent(context, str, str2, str3, str4, str5, str6, str7, str8);
    }
}
