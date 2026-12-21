package com.disney.wdpro.profile_ui.ui.activities;

import android.R;
import android.app.AlertDialog;
import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;
import androidx.core.view.ViewGroupCompat;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.id.android.Guest;
import com.disney.wdpro.aligator.IntentNavigationEntry;
import com.disney.wdpro.aligator.NavigationEntry;
import com.disney.wdpro.profile_ui.AnalyticsConstants;
import com.disney.wdpro.profile_ui.ProfileConfiguration;
import com.disney.wdpro.profile_ui.ProfileNavEntriesBuilderProvider;
import com.disney.wdpro.profile_ui.R$layout;
import com.disney.wdpro.profile_ui.R$string;
import com.disney.wdpro.profile_ui.di.ProfileComponent;
import com.disney.wdpro.profile_ui.di.ProfileUIComponentProvider;
import com.disney.wdpro.profile_ui.manager.ProfileManager;
import com.disney.wdpro.profile_ui.ui.activities.base.HelperBaymaxDesign;
import com.disney.wdpro.profile_ui.ui.activities.base.ProfileFoundationBaseConfig;
import com.disney.wdpro.profile_ui.ui.activities.base.ScreenBaymaxDesign;
import com.disney.wdpro.profile_ui.ui.fragments.ProfileViewFragment;
import com.disney.wdpro.profile_ui.wallet.ProfileWalletIdActivity;
import com.disney.wdpro.support.dialog.Banner;
import com.disney.wdpro.support.util.AccessibilityUtil;
import com.squareup.otto.Subscribe;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: ProfileViewActivity.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0010\r\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\b\u0016\u0018\u0000 ?2\u00020\u00012\u00020\u0002:\u0001?B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0004J\u001f\u0010\u000b\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0019\u0010\u000f\u001a\u00020\u00052\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0014¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0017¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0016\u001a\u00020\u00052\u0006\u0010\u0015\u001a\u00020\u0014H\u0017¢\u0006\u0004\b\u0016\u0010\u0017J)\u0010\u001c\u001a\u00020\u00052\u0006\u0010\u0018\u001a\u00020\u00112\u0006\u0010\u0019\u001a\u00020\u00112\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aH\u0014¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010 \u001a\u00020\u00052\u0006\u0010\u001f\u001a\u00020\u001eH\u0016¢\u0006\u0004\b \u0010!J\u0017\u0010#\u001a\u00020\u00052\u0006\u0010\"\u001a\u00020\u001eH\u0016¢\u0006\u0004\b#\u0010!J\u000f\u0010$\u001a\u00020\u0005H\u0016¢\u0006\u0004\b$\u0010\u0004J\u000f\u0010%\u001a\u00020\u0005H\u0016¢\u0006\u0004\b%\u0010\u0004J\u000f\u0010&\u001a\u00020\u0005H\u0016¢\u0006\u0004\b&\u0010\u0004J\u000f\u0010'\u001a\u00020\u0005H\u0016¢\u0006\u0004\b'\u0010\u0004J\u000f\u0010(\u001a\u00020\u0005H\u0016¢\u0006\u0004\b(\u0010\u0004J\u000f\u0010)\u001a\u00020\u0005H\u0016¢\u0006\u0004\b)\u0010\u0004J\u000f\u0010*\u001a\u00020\u0005H\u0016¢\u0006\u0004\b*\u0010\u0004J\u000f\u0010+\u001a\u00020\u0011H\u0017¢\u0006\u0004\b+\u0010\u0013J\u000f\u0010,\u001a\u00020\u0011H\u0017¢\u0006\u0004\b,\u0010\u0013J\u000f\u0010-\u001a\u00020\u0011H\u0017¢\u0006\u0004\b-\u0010\u0013J\u0017\u0010/\u001a\u00020\u00052\u0006\u0010\u001f\u001a\u00020.H\u0016¢\u0006\u0004\b/\u00100R\"\u00102\u001a\u0002018\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b2\u00103\u001a\u0004\b4\u00105\"\u0004\b6\u00107R\"\u00109\u001a\u0002088\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b9\u0010:\u001a\u0004\b;\u0010<\"\u0004\b=\u0010>¨\u0006@"}, d2 = {"Lcom/disney/wdpro/profile_ui/ui/activities/ProfileViewActivity;", "Lcom/disney/wdpro/profile_ui/ui/activities/base/ProfileFoundationBaseConfig;", "Lcom/disney/wdpro/profile_ui/ui/fragments/ProfileViewFragment$OnProfileViewListener;", "<init>", "()V", "", "trackSignOutAction", "Landroid/content/Context;", "context", "Lcom/disney/wdpro/aligator/IntentNavigationEntry;", "intentNavigationEntry", "navigateToIntentNavigationEntry", "(Landroid/content/Context;Lcom/disney/wdpro/aligator/IntentNavigationEntry;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "", "getLayoutResourceId", "()I", "Lcom/disney/wdpro/profile_ui/manager/ProfileManager$LogoutDataEvent;", "logoutDataEvent", "onLogoutEvent", "(Lcom/disney/wdpro/profile_ui/manager/ProfileManager$LogoutDataEvent;)V", "requestCode", "resultCode", "Landroid/content/Intent;", Guest.DATA, "onActivityResult", "(IILandroid/content/Intent;)V", "", "title", "setScreenTitleContentDescription", "(Ljava/lang/String;)V", "screenName", "announceScreenName", "showAccountSettingsView", "showAvatarSelectorEditView", "showMembershipsAndPasses", "showPaymentMethodsInformationView", "showMagicBandsAndCards", "showPushNotificationPreferences", "showQrCode", "getTitleResourceId", "getTitleContentDescriptionResourceId", "getAccessibilityScreenNameResId", "", "setScreenTitle", "(Ljava/lang/CharSequence;)V", "Lcom/disney/wdpro/profile_ui/ProfileNavEntriesBuilderProvider;", "profileNavEntriesBuilderProvider", "Lcom/disney/wdpro/profile_ui/ProfileNavEntriesBuilderProvider;", "getProfileNavEntriesBuilderProvider", "()Lcom/disney/wdpro/profile_ui/ProfileNavEntriesBuilderProvider;", "setProfileNavEntriesBuilderProvider", "(Lcom/disney/wdpro/profile_ui/ProfileNavEntriesBuilderProvider;)V", "Lcom/disney/wdpro/profile_ui/ProfileConfiguration;", "profileConfiguration", "Lcom/disney/wdpro/profile_ui/ProfileConfiguration;", "getProfileConfiguration", "()Lcom/disney/wdpro/profile_ui/ProfileConfiguration;", "setProfileConfiguration", "(Lcom/disney/wdpro/profile_ui/ProfileConfiguration;)V", "Companion", "profile-ui_release"}, k = 1, mv = {1, 8, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public class ProfileViewActivity extends ProfileFoundationBaseConfig implements ProfileViewFragment.OnProfileViewListener {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    @Inject
    public ProfileConfiguration profileConfiguration;
    public ProfileNavEntriesBuilderProvider profileNavEntriesBuilderProvider;

    public final ProfileNavEntriesBuilderProvider getProfileNavEntriesBuilderProvider() {
        ProfileNavEntriesBuilderProvider profileNavEntriesBuilderProvider = this.profileNavEntriesBuilderProvider;
        if (profileNavEntriesBuilderProvider != null) {
            return profileNavEntriesBuilderProvider;
        }
        Intrinsics.throwUninitializedPropertyAccessException("profileNavEntriesBuilderProvider");
        return null;
    }

    public final void setProfileNavEntriesBuilderProvider(ProfileNavEntriesBuilderProvider profileNavEntriesBuilderProvider) {
        Intrinsics.checkNotNullParameter(profileNavEntriesBuilderProvider, "<set-?>");
        this.profileNavEntriesBuilderProvider = profileNavEntriesBuilderProvider;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.profile_ui.ui.activities.base.ProfileFoundationBaseConfig, com.disney.wdpro.commons.BaseActivity
    protected void onCreate(Bundle savedInstanceState) {
        View viewInflate;
        super.onCreate(savedInstanceState);
        ComponentCallbacks2 application = getApplication();
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.disney.wdpro.profile_ui.di.ProfileUIComponentProvider");
        ProfileComponent profileUiComponent = ((ProfileUIComponentProvider) application).getProfileUiComponent();
        profileUiComponent.inject(this);
        setProfileNavEntriesBuilderProvider(profileUiComponent.getProfileConfiguration().getProfileNavEntriesBuilderProvider());
        View viewFindViewById = findViewById(R.id.content);
        Intrinsics.checkNotNull(viewFindViewById, "null cannot be cast to non-null type android.view.ViewGroup");
        View childAt = ((ViewGroup) viewFindViewById).getChildAt(0);
        Intrinsics.checkNotNull(childAt, "null cannot be cast to non-null type android.view.ViewGroup");
        ViewGroupCompat.setTransitionGroup((ViewGroup) childAt, true);
        if (savedInstanceState == null && !this.authenticationManager.isUserAuthenticated()) {
            finish();
            Toast.makeText((Context) this, R$string.profile_not_login_toast_message, 1).show();
        }
        if (getScreenBaymaxDesign() == ScreenBaymaxDesign.Type.NO_BAYMAX_SCREEN && (viewInflate = LayoutInflater.from(this).inflate(R$layout.signout_text_button, (ViewGroup) getSnowballHeader(), false)) != null) {
            viewInflate.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.profile_ui.ui.activities.ProfileViewActivity$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ProfileViewActivity.onCreate$lambda$2$lambda$1(this.f$0, view);
                }
            });
            getSnowballHeader().addRightView(viewInflate);
        }
        if (savedInstanceState == null) {
            this.navigator.to(ProfileViewFragment.INSTANCE.newInstance()).noPush().navigate();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void onCreate$lambda$2$lambda$1(final ProfileViewActivity profileViewActivity, View view) {
        Intrinsics.checkNotNullParameter(profileViewActivity, "this$0");
        new AlertDialog.Builder(profileViewActivity).setMessage(R$string.profile_sign_out_message).setNegativeButton(R$string.dialog_cancel_button, (DialogInterface.OnClickListener) null).setPositiveButton(R$string.dialog_ok_button, new DialogInterface.OnClickListener() { // from class: com.disney.wdpro.profile_ui.ui.activities.ProfileViewActivity$$ExternalSyntheticLambda1
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                ProfileViewActivity.onCreate$lambda$2$lambda$1$lambda$0(this.f$0, dialogInterface, i);
            }
        }).show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreate$lambda$2$lambda$1$lambda$0(ProfileViewActivity profileViewActivity, DialogInterface dialogInterface, int i) {
        Intrinsics.checkNotNullParameter(profileViewActivity, "this$0");
        profileViewActivity.trackSignOutAction();
        profileViewActivity.getProfileManager().logoutUser();
    }

    @Override // com.disney.wdpro.profile_ui.ui.activities.base.ProfileFoundationBaseConfig
    public int getLayoutResourceId() {
        return R$layout.activity_profile_view;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Subscribe
    public void onLogoutEvent(ProfileManager.LogoutDataEvent logoutDataEvent) {
        Intrinsics.checkNotNullParameter(logoutDataEvent, "logoutDataEvent");
        if (logoutDataEvent.isSuccess()) {
            finish();
        }
    }

    private final void trackSignOutAction() {
        Map.Entry<String, String> entry = AnalyticsConstants.PROFILE_LINK_CATEGORY_CONTEXT_ENTRY;
        this.analyticsHelper.trackAction("SignOut", MapsKt.mapOf(TuplesKt.to(entry.getKey(), entry.getValue())));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.commons.BaseActivity
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        if (requestCode == 123 && resultCode == -1) {
            Banner.from(getString(R$string.information_updated), "ACCOUNT_SUCCESSFULLY_UPDATED", this).setHierarchy(Banner.Hierarchy.POSITIVE_ALERT).show();
        } else if (requestCode == 124 && resultCode == -1) {
            Banner.from(getString(R$string.banner_magic_band_linked), "MAGIC_BAND_LINKED", this).setHierarchy(Banner.Hierarchy.POSITIVE_ALERT).show();
        } else {
            super.onActivityResult(requestCode, resultCode, data);
        }
    }

    @Override // com.disney.wdpro.support.accessibility.AccessibilityListener
    public void setScreenTitleContentDescription(String title) {
        Intrinsics.checkNotNullParameter(title, "title");
        getSnowballHeader().setTitleContentDescription(title);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.support.accessibility.AccessibilityListener
    public void announceScreenName(String screenName) {
        Intrinsics.checkNotNullParameter(screenName, "screenName");
        AccessibilityUtil.setTitleAndAnnounceScreen(this, screenName);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.profile_ui.ui.fragments.ProfileViewFragment.OnProfileViewListener
    public void showAccountSettingsView() {
        this.navigator.navigateTo(getProfileNavEntriesBuilderProvider().getNavigationEntryForAccountSettings(this).build2());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2, types: [com.disney.wdpro.aligator.IntentNavigationEntry, java.lang.Object] */
    @Override // com.disney.wdpro.profile_ui.ui.fragments.ProfileViewFragment.OnProfileViewListener
    public void showAvatarSelectorEditView() {
        ?? Build2 = getProfileNavEntriesBuilderProvider().getNavigationEntryForCharacterSelection(this).build2();
        Intrinsics.checkNotNullExpressionValue((Object) Build2, "profileNavEntriesBuilder…\n                .build()");
        navigateToIntentNavigationEntry(this, Build2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2, types: [com.disney.wdpro.aligator.IntentNavigationEntry, java.lang.Object] */
    @Override // com.disney.wdpro.profile_ui.ui.fragments.ProfileViewFragment.OnProfileViewListener
    public void showMembershipsAndPasses() {
        ?? Build2 = getProfileNavEntriesBuilderProvider().getNavigationEntryForMembershipsAndPasses(this).build2();
        Intrinsics.checkNotNullExpressionValue((Object) Build2, "profileNavEntriesBuilder…psAndPasses(this).build()");
        navigateToIntentNavigationEntry(this, Build2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2, types: [com.disney.wdpro.aligator.IntentNavigationEntry, java.lang.Object] */
    @Override // com.disney.wdpro.profile_ui.ui.fragments.ProfileViewFragment.OnProfileViewListener
    public void showPaymentMethodsInformationView() {
        ?? Build2 = ProfileWalletIdActivity.INSTANCE.navigationEntryBuilder(this).build2();
        Intrinsics.checkNotNullExpressionValue((Object) Build2, "ProfileWalletIdActivity.…ntryBuilder(this).build()");
        navigateToIntentNavigationEntry(this, Build2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.profile_ui.ui.fragments.ProfileViewFragment.OnProfileViewListener
    public void showMagicBandsAndCards() {
        NavigationEntry<?> navigationEntryForMagicBandsAndMore = getProfileNavEntriesBuilderProvider().getNavigationEntryForMagicBandsAndMore(this);
        if (navigationEntryForMagicBandsAndMore != null) {
            this.navigator.navigateTo(navigationEntryForMagicBandsAndMore);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.profile_ui.ui.fragments.ProfileViewFragment.OnProfileViewListener
    public void showPushNotificationPreferences() {
        navigate("", getProfileNavEntriesBuilderProvider().getNavigationEntryForMobileNotifications(this));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2, types: [com.disney.wdpro.aligator.IntentNavigationEntry, java.lang.Object] */
    @Override // com.disney.wdpro.profile_ui.ui.fragments.ProfileViewFragment.OnProfileViewListener
    public void showQrCode() {
        IntentNavigationEntry.Builder navigationEntryForShowQR = getProfileNavEntriesBuilderProvider().getNavigationEntryForShowQR(this);
        if (navigationEntryForShowQR != null) {
            ?? Build2 = navigationEntryForShowQR.build2();
            Intrinsics.checkNotNullExpressionValue((Object) Build2, "it.build()");
            navigateToIntentNavigationEntry(this, Build2);
        }
    }

    private final void navigateToIntentNavigationEntry(Context context, IntentNavigationEntry intentNavigationEntry) {
        HelperBaymaxDesign.Companion companion = HelperBaymaxDesign.INSTANCE;
        Intent target = intentNavigationEntry.getTarget();
        Intrinsics.checkNotNullExpressionValue(target, "intentNavigationEntry.target");
        companion.navigateUsingBaymaxConf(context, target, intentNavigationEntry.getRequestCode());
    }

    @Override // com.disney.wdpro.profile_ui.ui.activities.base.ProfileFoundationBaseConfig
    public int getTitleResourceId() {
        return R$string.profile_tab_row_my_profile;
    }

    @Override // com.disney.wdpro.profile_ui.ui.activities.base.ProfileFoundationBaseConfig
    public int getTitleContentDescriptionResourceId() {
        return R$string.profile_tab_row_my_profile;
    }

    @Override // com.disney.wdpro.profile_ui.ui.activities.base.ProfileFoundationBaseConfig
    public int getAccessibilityScreenNameResId() {
        return R$string.profile_accessibility_my_profile_screen_name;
    }

    @Override // com.disney.wdpro.support.widget.SnowballHeaderActionsListener
    public void setScreenTitle(CharSequence title) {
        Intrinsics.checkNotNullParameter(title, "title");
        getSnowballHeader().setHeaderTitle(title);
    }

    /* JADX INFO: compiled from: ProfileViewActivity.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\u000b\u001a\u00020\n2\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0007¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u000e\u001a\u00020\r8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/profile_ui/ui/activities/ProfileViewActivity$Companion;", "", "<init>", "()V", "Lcom/disney/wdpro/aligator/IntentNavigationEntry;", "entry", "", "showBottomBar", "Landroid/content/Context;", "context", "Landroid/content/Intent;", "createLandingIntent", "(Lcom/disney/wdpro/aligator/IntentNavigationEntry;ZLandroid/content/Context;)Landroid/content/Intent;", "", "LINK_PASS_ACTIVITY", "Ljava/lang/String;", "profile-ui_release"}, k = 1, mv = {1, 8, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    @SourceDebugExtension({"SMAP\nProfileViewActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ProfileViewActivity.kt\ncom/disney/wdpro/profile_ui/ui/activities/ProfileViewActivity$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,232:1\n1#2:233\n*E\n"})
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        @JvmStatic
        public final Intent createLandingIntent(IntentNavigationEntry entry, boolean showBottomBar, Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intent intentCreateLandingIntent$default = ProfileFoundationBaseConfig.Companion.createLandingIntent$default(ProfileFoundationBaseConfig.INSTANCE, context, null, showBottomBar, 2, null);
            if (entry != null) {
                intentCreateLandingIntent$default.putExtra("Link_Pass_Activity", entry);
            }
            intentCreateLandingIntent$default.setClass(context, ProfileViewActivity.class);
            return intentCreateLandingIntent$default;
        }
    }
}
