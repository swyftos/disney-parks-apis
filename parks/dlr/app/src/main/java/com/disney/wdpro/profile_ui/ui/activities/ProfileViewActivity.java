package com.disney.wdpro.profile_ui.ui.activities;

import android.app.AlertDialog;
import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;
import androidx.core.view.w0;
import com.disney.wdpro.aligator.IntentNavigationEntry;
import com.disney.wdpro.aligator.NavigationEntry;
import com.disney.wdpro.profile_ui.AnalyticsConstants;
import com.disney.wdpro.profile_ui.ProfileBannerConstant;
import com.disney.wdpro.profile_ui.ProfileConfiguration;
import com.disney.wdpro.profile_ui.ProfileNavEntriesBuilderProvider;
import com.disney.wdpro.profile_ui.R;
import com.disney.wdpro.profile_ui.di.ProfileComponent;
import com.disney.wdpro.profile_ui.di.ProfileUIComponentProvider;
import com.disney.wdpro.profile_ui.manager.ProfileManager;
import com.disney.wdpro.profile_ui.ui.activities.base.HelperBaymaxDesign;
import com.disney.wdpro.profile_ui.ui.activities.base.ProfileFoundationBaseConfig;
import com.disney.wdpro.profile_ui.ui.activities.base.ScreenBaymaxDesign;
import com.disney.wdpro.profile_ui.ui.fragments.ProfileViewFragment;
import com.disney.wdpro.profile_ui.utils.ProfileGlueTextUtilsKt;
import com.disney.wdpro.profile_ui.wallet.ProfileWalletIdActivity;
import com.squareup.otto.Subscribe;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0007\n\u0002\b\b\b\u0016\u0018\u0000 @2\u00020\u00012\u00020\u0002:\u0001@B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0012\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014H\u0014J\b\u0010\u0015\u001a\u00020\u0016H\u0017J\u0010\u0010\u0017\u001a\u00020\u00122\u0006\u0010\u0018\u001a\u00020\u0019H\u0017J\b\u0010\u001a\u001a\u00020\u0012H\u0002J\"\u0010\u001b\u001a\u00020\u00122\u0006\u0010\u001c\u001a\u00020\u00162\u0006\u0010\u001d\u001a\u00020\u00162\b\u0010\u001e\u001a\u0004\u0018\u00010\u001fH\u0014J\u0010\u0010 \u001a\u00020\u00122\u0006\u0010!\u001a\u00020\"H\u0016J\u0010\u0010#\u001a\u00020\u00122\u0006\u0010$\u001a\u00020\"H\u0016J\b\u0010%\u001a\u00020\u0012H\u0016J\b\u0010&\u001a\u00020\u0012H\u0016J\b\u0010'\u001a\u00020\u0012H\u0016J\b\u0010(\u001a\u00020\u0012H\u0016J\b\u0010)\u001a\u00020\u0012H\u0016J\b\u0010*\u001a\u00020\u0012H\u0016J\b\u0010+\u001a\u00020\u0012H\u0016J\u0018\u0010,\u001a\u00020\u00122\u0006\u0010-\u001a\u00020.2\u0006\u0010/\u001a\u000200H\u0002J\b\u00101\u001a\u00020\u0016H\u0017J\b\u00102\u001a\u00020\u0016H\u0017J\b\u00103\u001a\u00020\u0016H\u0016J\b\u00104\u001a\u00020\u0012H\u0016J\b\u00105\u001a\u00020\u0012H\u0016J\b\u00106\u001a\u00020\u0012H\u0016J\u0010\u00107\u001a\u00020\u00122\u0006\u00108\u001a\u000209H\u0016J\b\u0010:\u001a\u00020\u0012H\u0016J\u0010\u0010;\u001a\u00020\u00122\u0006\u00108\u001a\u000209H\u0016J\b\u0010<\u001a\u00020\u0012H\u0016J\b\u0010=\u001a\u00020\u0012H\u0016J\b\u0010>\u001a\u00020\u0012H\u0016J\b\u0010?\u001a\u00020\u0012H\u0016R\u001a\u0010\u0005\u001a\u00020\u0006X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001e\u0010\u000b\u001a\u00020\f8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010¨\u0006A"}, d2 = {"Lcom/disney/wdpro/profile_ui/ui/activities/ProfileViewActivity;", "Lcom/disney/wdpro/profile_ui/ui/activities/base/ProfileFoundationBaseConfig;", "Lcom/disney/wdpro/profile_ui/ui/fragments/ProfileViewFragment$OnProfileViewListener;", "<init>", "()V", "profileNavEntriesBuilderProvider", "Lcom/disney/wdpro/profile_ui/ProfileNavEntriesBuilderProvider;", "getProfileNavEntriesBuilderProvider", "()Lcom/disney/wdpro/profile_ui/ProfileNavEntriesBuilderProvider;", "setProfileNavEntriesBuilderProvider", "(Lcom/disney/wdpro/profile_ui/ProfileNavEntriesBuilderProvider;)V", "profileConfiguration", "Lcom/disney/wdpro/profile_ui/ProfileConfiguration;", "getProfileConfiguration", "()Lcom/disney/wdpro/profile_ui/ProfileConfiguration;", "setProfileConfiguration", "(Lcom/disney/wdpro/profile_ui/ProfileConfiguration;)V", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "getLayoutResourceId", "", "onLogoutEvent", "logoutDataEvent", "Lcom/disney/wdpro/profile_ui/manager/ProfileManager$LogoutDataEvent;", "trackSignOutAction", "onActivityResult", "requestCode", "resultCode", "data", "Landroid/content/Intent;", "setScreenTitleContentDescription", "title", "", "announceScreenName", "screenName", "showAccountSettingsView", "showAvatarSelectorEditView", "showMembershipsAndPasses", "showPaymentMethodsInformationView", "showMagicBandsAndCards", "showPushNotificationPreferences", "showQrCode", "navigateToIntentNavigationEntry", "context", "Landroid/content/Context;", "intentNavigationEntry", "Lcom/disney/wdpro/aligator/IntentNavigationEntry;", "getTitleResourceId", "getTitleContentDescriptionResourceId", "getAccessibilityScreenNameResId", "hideHeader", "hideHeaderNoAnimation", "showHeader", "setHeaderOpacity", "opacity", "", "hideHeaderDivider", "disableHeaderAndSwipe", "enableHeaderAndSwipe", "hideHeaderTitle", "showHeaderDivider", "showHeaderTitle", "Companion", "profile-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public class ProfileViewActivity extends ProfileFoundationBaseConfig implements ProfileViewFragment.OnProfileViewListener {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private static final String LINK_PASS_ACTIVITY = "Link_Pass_Activity";

    @Inject
    public ProfileConfiguration profileConfiguration;
    public ProfileNavEntriesBuilderProvider profileNavEntriesBuilderProvider;

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0007J&\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\b\b\u0002\u0010\f\u001a\u00020\r2\u0006\u0010\b\u001a\u00020\tH\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/profile_ui/ui/activities/ProfileViewActivity$Companion;", "", "<init>", "()V", "LINK_PASS_ACTIVITY", "", "createLandingIntent", "Landroid/content/Intent;", "context", "Landroid/content/Context;", "entry", "Lcom/disney/wdpro/aligator/IntentNavigationEntry;", "showBottomBar", "", "profile-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nProfileViewActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ProfileViewActivity.kt\ncom/disney/wdpro/profile_ui/ui/activities/ProfileViewActivity$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,230:1\n1#2:231\n*E\n"})
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ Intent createLandingIntent$default(Companion companion, IntentNavigationEntry intentNavigationEntry, boolean z, Context context, int i, Object obj) {
            if ((i & 1) != 0) {
                intentNavigationEntry = null;
            }
            if ((i & 2) != 0) {
                z = true;
            }
            return companion.createLandingIntent(intentNavigationEntry, z, context);
        }

        @JvmStatic
        @NotNull
        public final Intent createLandingIntent(@NotNull Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intent intentCreateLandingIntent$default = ProfileFoundationBaseConfig.Companion.createLandingIntent$default(ProfileFoundationBaseConfig.INSTANCE, context, null, 2, null);
            intentCreateLandingIntent$default.setClass(context, ProfileViewActivity.class);
            return intentCreateLandingIntent$default;
        }

        private Companion() {
        }

        @JvmStatic
        @NotNull
        public final Intent createLandingIntent(@Nullable IntentNavigationEntry entry, boolean showBottomBar, @NotNull Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intent intentCreateLandingIntent$default = ProfileFoundationBaseConfig.Companion.createLandingIntent$default(ProfileFoundationBaseConfig.INSTANCE, context, null, showBottomBar, 2, null);
            if (entry != null) {
                intentCreateLandingIntent$default.putExtra(ProfileViewActivity.LINK_PASS_ACTIVITY, (Parcelable) entry);
            }
            intentCreateLandingIntent$default.setClass(context, ProfileViewActivity.class);
            return intentCreateLandingIntent$default;
        }
    }

    @JvmStatic
    @NotNull
    public static final Intent createLandingIntent(@NotNull Context context) {
        return INSTANCE.createLandingIntent(context);
    }

    private final void navigateToIntentNavigationEntry(Context context, IntentNavigationEntry intentNavigationEntry) {
        HelperBaymaxDesign.Companion companion = HelperBaymaxDesign.INSTANCE;
        Object target = intentNavigationEntry.getTarget();
        Intrinsics.checkNotNullExpressionValue(target, "getTarget(...)");
        companion.navigateUsingBaymaxConf(context, (Intent) target, intentNavigationEntry.n());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void onCreate$lambda$0$0(final ProfileViewActivity profileViewActivity, View view) {
        new AlertDialog.Builder(profileViewActivity).setMessage(ProfileGlueTextUtilsKt.asProfileGlueText(profileViewActivity.getString(R.string.profile_sign_out_message))).setNegativeButton(R.string.dialog_cancel_button, (DialogInterface.OnClickListener) null).setPositiveButton(R.string.dialog_ok_button, new DialogInterface.OnClickListener() { // from class: com.disney.wdpro.profile_ui.ui.activities.f
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                ProfileViewActivity.onCreate$lambda$0$0$0(this.a, dialogInterface, i);
            }
        }).show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreate$lambda$0$0$0(ProfileViewActivity profileViewActivity, DialogInterface dialogInterface, int i) {
        profileViewActivity.trackSignOutAction();
        profileViewActivity.getProfileManager().logoutUser();
    }

    private final void trackSignOutAction() {
        Map.Entry<String, String> entry = AnalyticsConstants.PROFILE_LINK_CATEGORY_CONTEXT_ENTRY;
        ((com.disney.wdpro.commons.d) this).analyticsHelper.b(AnalyticsConstants.ACTION_SIGN_OUT, MapsKt.mapOf(TuplesKt.to(entry.getKey(), entry.getValue())));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.profile_ui.ui.activities.base.ProfileFoundationStackActivity
    public void announceScreenName(@NotNull String screenName) {
        Intrinsics.checkNotNullParameter(screenName, "screenName");
        com.disney.wdpro.support.util.b.E(this, screenName);
    }

    @Override // com.disney.wdpro.profile_ui.ui.activities.base.ProfileFoundationStackActivity
    public void disableHeaderAndSwipe(float opacity) {
    }

    @Override // com.disney.wdpro.profile_ui.ui.activities.base.ProfileFoundationStackActivity
    public void enableHeaderAndSwipe() {
    }

    @Override // com.disney.wdpro.profile_ui.ui.activities.base.ProfileFoundationBaseConfig
    public int getAccessibilityScreenNameResId() {
        return R.array.profile_accessibility_my_account_title;
    }

    @Override // com.disney.wdpro.profile_ui.ui.activities.base.ProfileFoundationBaseConfig
    public int getLayoutResourceId() {
        return R.layout.activity_profile_view;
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
    public final ProfileNavEntriesBuilderProvider getProfileNavEntriesBuilderProvider() {
        ProfileNavEntriesBuilderProvider profileNavEntriesBuilderProvider = this.profileNavEntriesBuilderProvider;
        if (profileNavEntriesBuilderProvider != null) {
            return profileNavEntriesBuilderProvider;
        }
        Intrinsics.throwUninitializedPropertyAccessException("profileNavEntriesBuilderProvider");
        return null;
    }

    @Override // com.disney.wdpro.profile_ui.ui.activities.base.ProfileFoundationBaseConfig
    public int getTitleContentDescriptionResourceId() {
        return R.string.profile_tab_row_my_profile;
    }

    @Override // com.disney.wdpro.profile_ui.ui.activities.base.ProfileFoundationBaseConfig
    public int getTitleResourceId() {
        return R.string.profile_tab_row_my_profile;
    }

    @Override // com.disney.wdpro.profile_ui.ui.activities.base.ProfileFoundationStackActivity
    public void hideHeader() {
        getSnowballHeader().setVisibility(8);
    }

    @Override // com.disney.wdpro.profile_ui.ui.activities.base.ProfileFoundationStackActivity
    public void hideHeaderDivider() {
    }

    @Override // com.disney.wdpro.profile_ui.ui.activities.base.ProfileFoundationStackActivity
    public void hideHeaderNoAnimation() {
        getSnowballHeader().setVisibility(8);
    }

    @Override // com.disney.wdpro.profile_ui.ui.activities.base.ProfileFoundationStackActivity
    public void hideHeaderTitle() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        if (requestCode == 123 && resultCode == -1) {
            com.disney.wdpro.support.dialog.c.i(ProfileGlueTextUtilsKt.asProfileGlueText(getString(R.string.information_updated)), ProfileBannerConstant.ACCOUNT_SUCCESSFULLY_UPDATED, this).x(com.disney.wdpro.support.dialog.c.c.POSITIVE_ALERT).y();
        } else if (requestCode == 124 && resultCode == -1) {
            com.disney.wdpro.support.dialog.c.i(getString(R.string.banner_magic_band_linked), ProfileBannerConstant.MAGIC_BAND_LINKED, this).x(com.disney.wdpro.support.dialog.c.c.POSITIVE_ALERT).y();
        } else {
            super/*com.disney.wdpro.commons.d*/.onActivityResult(requestCode, resultCode, data);
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.profile_ui.ui.activities.base.ProfileFoundationBaseConfig, com.disney.wdpro.profile_ui.ui.activities.base.ProfileFoundationStackActivity
    protected void onCreate(@Nullable Bundle savedInstanceState) throws NoWhenBranchMatchedException {
        View viewInflate;
        super.onCreate(savedInstanceState);
        ComponentCallbacks2 application = getApplication();
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.disney.wdpro.profile_ui.di.ProfileUIComponentProvider");
        ProfileComponent profileUiComponent = ((ProfileUIComponentProvider) application).getProfileUiComponent();
        profileUiComponent.inject(this);
        setProfileNavEntriesBuilderProvider(profileUiComponent.getProfileConfiguration().getProfileNavEntriesBuilderProvider());
        View viewFindViewById = findViewById(android.R.id.content);
        Intrinsics.checkNotNull(viewFindViewById, "null cannot be cast to non-null type android.view.ViewGroup");
        View childAt = ((ViewGroup) viewFindViewById).getChildAt(0);
        Intrinsics.checkNotNull(childAt, "null cannot be cast to non-null type android.view.ViewGroup");
        ViewGroup viewGroup = (ViewGroup) childAt;
        w0.d(viewGroup, true);
        viewGroup.setImportantForAccessibility(1);
        if (savedInstanceState == null && !((com.disney.wdpro.commons.d) this).authenticationManager.isUserAuthenticated()) {
            finish();
            Toast.makeText((Context) this, R.string.profile_not_login_toast_message, 1).show();
        }
        if (getScreenBaymaxDesign() == ScreenBaymaxDesign.Type.NO_BAYMAX_SCREEN && (viewInflate = LayoutInflater.from(this).inflate(R.layout.signout_text_button, (ViewGroup) getSnowballHeader(), false)) != null) {
            viewInflate.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.profile_ui.ui.activities.e
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ProfileViewActivity.onCreate$lambda$0$0(this.a, view);
                }
            });
            getSnowballHeader().addRightView(viewInflate);
        }
        if (savedInstanceState == null) {
            getNavigator().v(ProfileViewFragment.INSTANCE.newInstance()).m().navigate();
        }
    }

    @Subscribe
    public void onLogoutEvent(@NotNull ProfileManager.LogoutDataEvent logoutDataEvent) {
        Intrinsics.checkNotNullParameter(logoutDataEvent, "logoutDataEvent");
        if (logoutDataEvent.isSuccess()) {
            finish();
        }
    }

    @Override // com.disney.wdpro.profile_ui.ui.activities.base.ProfileFoundationStackActivity
    public void setHeaderOpacity(float opacity) {
        getSnowballHeader().setAlpha(opacity);
    }

    public final void setProfileConfiguration(@NotNull ProfileConfiguration profileConfiguration) {
        Intrinsics.checkNotNullParameter(profileConfiguration, "<set-?>");
        this.profileConfiguration = profileConfiguration;
    }

    public final void setProfileNavEntriesBuilderProvider(@NotNull ProfileNavEntriesBuilderProvider profileNavEntriesBuilderProvider) {
        Intrinsics.checkNotNullParameter(profileNavEntriesBuilderProvider, "<set-?>");
        this.profileNavEntriesBuilderProvider = profileNavEntriesBuilderProvider;
    }

    @Override // com.disney.wdpro.profile_ui.ui.activities.base.ProfileFoundationStackActivity
    public void setScreenTitleContentDescription(@NotNull String title) {
        Intrinsics.checkNotNullParameter(title, "title");
        getSnowballHeader().setTitleContentDescription(title);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.profile_ui.ui.fragments.ProfileViewFragment.OnProfileViewListener
    public void showAccountSettingsView() {
        getNavigator().o(getProfileNavEntriesBuilderProvider().getNavigationEntryForAccountSettings(this).build());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.profile_ui.ui.fragments.ProfileViewFragment.OnProfileViewListener
    public void showAvatarSelectorEditView() {
        IntentNavigationEntry intentNavigationEntryM = getProfileNavEntriesBuilderProvider().getNavigationEntryForCharacterSelection(this).m();
        Intrinsics.checkNotNullExpressionValue(intentNavigationEntryM, "build(...)");
        navigateToIntentNavigationEntry(this, intentNavigationEntryM);
    }

    @Override // com.disney.wdpro.profile_ui.ui.activities.base.ProfileFoundationStackActivity
    public void showHeader() {
        getSnowballHeader().setVisibility(0);
    }

    @Override // com.disney.wdpro.profile_ui.ui.activities.base.ProfileFoundationStackActivity
    public void showHeaderDivider() {
    }

    @Override // com.disney.wdpro.profile_ui.ui.activities.base.ProfileFoundationStackActivity
    public void showHeaderTitle() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.profile_ui.ui.fragments.ProfileViewFragment.OnProfileViewListener
    public void showMagicBandsAndCards() {
        NavigationEntry<?> navigationEntryForMagicBandsAndMore = getProfileNavEntriesBuilderProvider().getNavigationEntryForMagicBandsAndMore(this);
        if (navigationEntryForMagicBandsAndMore != null) {
            getNavigator().o(navigationEntryForMagicBandsAndMore);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.profile_ui.ui.fragments.ProfileViewFragment.OnProfileViewListener
    public void showMembershipsAndPasses() {
        IntentNavigationEntry intentNavigationEntryM = getProfileNavEntriesBuilderProvider().getNavigationEntryForMembershipsAndPasses(this).m();
        Intrinsics.checkNotNullExpressionValue(intentNavigationEntryM, "build(...)");
        navigateToIntentNavigationEntry(this, intentNavigationEntryM);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.profile_ui.ui.fragments.ProfileViewFragment.OnProfileViewListener
    public void showPaymentMethodsInformationView() {
        IntentNavigationEntry intentNavigationEntryM = ProfileWalletIdActivity.INSTANCE.navigationEntryBuilder(this).m();
        Intrinsics.checkNotNullExpressionValue(intentNavigationEntryM, "build(...)");
        navigateToIntentNavigationEntry(this, intentNavigationEntryM);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.profile_ui.ui.fragments.ProfileViewFragment.OnProfileViewListener
    public void showPushNotificationPreferences() {
        navigate("", getProfileNavEntriesBuilderProvider().getNavigationEntryForMobileNotifications(this));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.profile_ui.ui.fragments.ProfileViewFragment.OnProfileViewListener
    public void showQrCode() {
        IntentNavigationEntry.b navigationEntryForShowQR = getProfileNavEntriesBuilderProvider().getNavigationEntryForShowQR(this);
        if (navigationEntryForShowQR != null) {
            IntentNavigationEntry intentNavigationEntryM = navigationEntryForShowQR.m();
            Intrinsics.checkNotNullExpressionValue(intentNavigationEntryM, "build(...)");
            navigateToIntentNavigationEntry(this, intentNavigationEntryM);
        }
    }

    @JvmStatic
    @NotNull
    public static final Intent createLandingIntent(@Nullable IntentNavigationEntry intentNavigationEntry, boolean z, @NotNull Context context) {
        return INSTANCE.createLandingIntent(intentNavigationEntry, z, context);
    }
}
