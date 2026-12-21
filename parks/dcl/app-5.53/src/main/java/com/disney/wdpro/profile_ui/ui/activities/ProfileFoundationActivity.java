package com.disney.wdpro.profile_ui.ui.activities;

import android.app.AlertDialog;
import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.wdpro.aligator.FragmentNavigationEntry;
import com.disney.wdpro.dlog.DLog;
import com.disney.wdpro.profile_ui.AnalyticsConstants;
import com.disney.wdpro.profile_ui.ProfileConfiguration;
import com.disney.wdpro.profile_ui.R$string;
import com.disney.wdpro.profile_ui.adapters.MembershipLinksDelegateAdapter;
import com.disney.wdpro.profile_ui.di.ProfileUIComponentProvider;
import com.disney.wdpro.profile_ui.ui.activities.base.HelperBaymaxDesign;
import com.disney.wdpro.profile_ui.ui.activities.base.ProfileFoundationConfig;
import com.disney.wdpro.profile_ui.ui.activities.base.ScreenBaymaxDesign;
import com.disney.wdpro.support.util.AccessibilityUtil;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: ProfileFoundationActivity.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\b\b\u0016\u0018\u0000 \u001d2\u00020\u00012\u00020\u00022\u00020\u0003:\u0001\u001dB\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0019\u0010\u000f\u001a\u00020\n2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0014¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0011\u0010\u0005J\u000f\u0010\u0012\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0012\u0010\u0005J\u0017\u0010\u0014\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0014\u0010\u0015R\"\u0010\u0017\u001a\u00020\u00168\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001c¨\u0006\u001e"}, d2 = {"Lcom/disney/wdpro/profile_ui/ui/activities/ProfileFoundationActivity;", "Lcom/disney/wdpro/profile_ui/ui/activities/base/ProfileFoundationConfig;", "Lcom/disney/wdpro/profile_ui/adapters/MembershipLinksDelegateAdapter$OnMembershipLinkClickedListener;", "", "<init>", "()V", "", "action", "Landroid/content/DialogInterface;", "dialogInterface", "", "dismissDialogWithAnalytics", "(Ljava/lang/String;Landroid/content/DialogInterface;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "onLinkMainEntrancePassClick", "onLinkAnnualPassClick", "screenName", "announceScreenName", "(Ljava/lang/String;)V", "Lcom/disney/wdpro/profile_ui/ProfileConfiguration;", "profileConfiguration", "Lcom/disney/wdpro/profile_ui/ProfileConfiguration;", "getProfileConfiguration", "()Lcom/disney/wdpro/profile_ui/ProfileConfiguration;", "setProfileConfiguration", "(Lcom/disney/wdpro/profile_ui/ProfileConfiguration;)V", "Companion", "profile-ui_release"}, k = 1, mv = {1, 8, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public class ProfileFoundationActivity extends ProfileFoundationConfig implements MembershipLinksDelegateAdapter.OnMembershipLinkClickedListener {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public ProfileConfiguration profileConfiguration;

    public final ProfileConfiguration getProfileConfiguration() {
        ProfileConfiguration profileConfiguration = this.profileConfiguration;
        if (profileConfiguration != null) {
            return profileConfiguration;
        }
        Intrinsics.throwUninitializedPropertyAccessException("profileConfiguration");
        return null;
    }

    public final void setProfileConfiguration(ProfileConfiguration profileConfiguration) {
        Intrinsics.checkNotNullParameter(profileConfiguration, "<set-?>");
        this.profileConfiguration = profileConfiguration;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.profile_ui.ui.activities.base.ProfileFoundationConfig, com.disney.wdpro.profile_ui.ui.activities.ProfileSecondLevelActivity, com.disney.wdpro.support.activities.SwipeToDismissWithHeaderActivity, com.disney.wdpro.support.activities.SwipeToDismissWithConfirmPanelActivity, com.disney.wdpro.support.activities.SwipeToDismissActivity, com.disney.wdpro.commons.BaseActivity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ComponentCallbacks2 application = getApplication();
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.disney.wdpro.profile_ui.di.ProfileUIComponentProvider");
        setProfilePluginProvider(((ProfileUIComponentProvider) application).getProfileUiComponent().getProfilePluginProvider());
        ComponentCallbacks2 application2 = getApplication();
        Intrinsics.checkNotNull(application2, "null cannot be cast to non-null type com.disney.wdpro.profile_ui.di.ProfileUIComponentProvider");
        setProfileConfiguration(((ProfileUIComponentProvider) application2).getProfileUiComponent().getProfileConfiguration());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.profile_ui.ui.activities.ProfileSecondLevelActivity, com.disney.wdpro.profile_ui.adapters.MembershipLinksDelegateAdapter.OnMembershipLinkClickedListener
    public void onLinkMainEntrancePassClick() {
        Object objShow;
        final Intent linkMainEntrancePassIntent = getProfilePluginProvider().getLinkMainEntrancePassIntent(this);
        if (linkMainEntrancePassIntent == null) {
            objShow = null;
        } else if (Intrinsics.areEqual(linkMainEntrancePassIntent.getAction(), "android.intent.action.VIEW")) {
            this.analyticsHelper.trackAction("LinkMEP", AnalyticsConstants.PROFILE_LINK_CATEGORY_CONTEXT_ENTRY);
            if (getProfileConfiguration().isMepForWebEnabled()) {
                objShow = new AlertDialog.Builder(this).setMessage(R$string.link_pass_in_browser_confirm).setNegativeButton(R$string.dialog_cancel_button, new DialogInterface.OnClickListener() { // from class: com.disney.wdpro.profile_ui.ui.activities.ProfileFoundationActivity$$ExternalSyntheticLambda0
                    @Override // android.content.DialogInterface.OnClickListener
                    public final void onClick(DialogInterface dialogInterface, int i) {
                        ProfileFoundationActivity.onLinkMainEntrancePassClick$lambda$2$lambda$0(this.f$0, dialogInterface, i);
                    }
                }).setPositiveButton(R$string.dialog_ok_button, new DialogInterface.OnClickListener() { // from class: com.disney.wdpro.profile_ui.ui.activities.ProfileFoundationActivity$$ExternalSyntheticLambda1
                    @Override // android.content.DialogInterface.OnClickListener
                    public final void onClick(DialogInterface dialogInterface, int i) {
                        ProfileFoundationActivity.onLinkMainEntrancePassClick$lambda$2$lambda$1(this.f$0, linkMainEntrancePassIntent, dialogInterface, i);
                    }
                }).show();
            } else {
                HelperBaymaxDesign.INSTANCE.navigateUsingBaymaxConf(this, linkMainEntrancePassIntent);
                objShow = Unit.INSTANCE;
            }
        } else {
            HelperBaymaxDesign.INSTANCE.navigateUsingBaymaxConf(this, linkMainEntrancePassIntent);
            objShow = Unit.INSTANCE;
        }
        if (objShow == null) {
            DLog.e("No intent defined for Link Mep", new Object[0]);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onLinkMainEntrancePassClick$lambda$2$lambda$0(ProfileFoundationActivity profileFoundationActivity, DialogInterface dialogInterface, int i) {
        Intrinsics.checkNotNullParameter(profileFoundationActivity, "this$0");
        Intrinsics.checkNotNullExpressionValue(dialogInterface, "dialog");
        profileFoundationActivity.dismissDialogWithAnalytics("LinkMEP_Cancel", dialogInterface);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void onLinkMainEntrancePassClick$lambda$2$lambda$1(ProfileFoundationActivity profileFoundationActivity, Intent intent, DialogInterface dialogInterface, int i) {
        Intrinsics.checkNotNullParameter(profileFoundationActivity, "this$0");
        Intrinsics.checkNotNullParameter(intent, "$it");
        Intrinsics.checkNotNullExpressionValue(dialogInterface, "dialog");
        profileFoundationActivity.dismissDialogWithAnalytics("LinkMEP_Open", dialogInterface);
        HelperBaymaxDesign.INSTANCE.navigateUsingBaymaxConf(profileFoundationActivity, intent);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.profile_ui.ui.activities.ProfileSecondLevelActivity, com.disney.wdpro.profile_ui.adapters.MembershipLinksDelegateAdapter.OnMembershipLinkClickedListener
    public void onLinkAnnualPassClick() {
        Object objShow;
        Intent linkAnnualPassIntent = getProfilePluginProvider().getLinkAnnualPassIntent(this);
        if (linkAnnualPassIntent == null) {
            objShow = null;
        } else if (Intrinsics.areEqual(linkAnnualPassIntent.getAction(), "android.intent.action.VIEW")) {
            this.analyticsHelper.trackAction("LinkAP", AnalyticsConstants.PROFILE_LINK_CATEGORY_CONTEXT_ENTRY);
            objShow = new AlertDialog.Builder(this).setMessage(R$string.link_pass_in_browser_confirm).setNegativeButton(R$string.dialog_cancel_button, new DialogInterface.OnClickListener() { // from class: com.disney.wdpro.profile_ui.ui.activities.ProfileFoundationActivity$$ExternalSyntheticLambda2
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) {
                    ProfileFoundationActivity.onLinkAnnualPassClick$lambda$5$lambda$3(this.f$0, dialogInterface, i);
                }
            }).setPositiveButton(R$string.dialog_ok_button, new DialogInterface.OnClickListener() { // from class: com.disney.wdpro.profile_ui.ui.activities.ProfileFoundationActivity$$ExternalSyntheticLambda3
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) {
                    ProfileFoundationActivity.onLinkAnnualPassClick$lambda$5$lambda$4(this.f$0, dialogInterface, i);
                }
            }).show();
        } else {
            HelperBaymaxDesign.INSTANCE.navigateUsingBaymaxConf(this, linkAnnualPassIntent);
            objShow = Unit.INSTANCE;
        }
        if (objShow == null) {
            DLog.e("No intent defined for Link Annual Pass", new Object[0]);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onLinkAnnualPassClick$lambda$5$lambda$3(ProfileFoundationActivity profileFoundationActivity, DialogInterface dialogInterface, int i) {
        Intrinsics.checkNotNullParameter(profileFoundationActivity, "this$0");
        Intrinsics.checkNotNullExpressionValue(dialogInterface, "dialog");
        profileFoundationActivity.dismissDialogWithAnalytics("LinkAP_Cancel", dialogInterface);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void onLinkAnnualPassClick$lambda$5$lambda$4(ProfileFoundationActivity profileFoundationActivity, DialogInterface dialogInterface, int i) {
        Intrinsics.checkNotNullParameter(profileFoundationActivity, "this$0");
        Intrinsics.checkNotNullExpressionValue(dialogInterface, "dialog");
        profileFoundationActivity.dismissDialogWithAnalytics("LinkAP_Open", dialogInterface);
        HelperBaymaxDesign.Companion companion = HelperBaymaxDesign.INSTANCE;
        Intent intent = profileFoundationActivity.getIntent();
        Intrinsics.checkNotNullExpressionValue(intent, "intent");
        companion.navigateUsingBaymaxConf(profileFoundationActivity, intent);
    }

    private final void dismissDialogWithAnalytics(String action, DialogInterface dialogInterface) {
        this.analyticsHelper.trackAction(action, AnalyticsConstants.PROFILE_LINK_CATEGORY_CONTEXT_ENTRY);
        dialogInterface.dismiss();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.profile_ui.ui.activities.ProfileSecondLevelActivity, com.disney.wdpro.support.activities.SwipeToDismissActivity, com.disney.wdpro.support.accessibility.AccessibilityListener
    public void announceScreenName(String screenName) {
        Intrinsics.checkNotNullParameter(screenName, "screenName");
        AccessibilityUtil.setTitleAndAnnounceScreen(this, screenName);
    }

    /* JADX INFO: compiled from: ProfileFoundationActivity.kt */
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J)\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\t\u001a\u00020\bH\u0007¢\u0006\u0004\b\u000b\u0010\fJ3\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\t\u001a\u00020\bH\u0007¢\u0006\u0004\b\u000b\u0010\u000fR\u0014\u0010\u0011\u001a\u00020\u00108\u0000X\u0080T¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/profile_ui/ui/activities/ProfileFoundationActivity$Companion;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Lcom/disney/wdpro/aligator/FragmentNavigationEntry;", "pendingNavigation", "", "showBottomBar", "Landroid/content/Intent;", "createDefaultIntent", "(Landroid/content/Context;Lcom/disney/wdpro/aligator/FragmentNavigationEntry;Z)Landroid/content/Intent;", "Lcom/disney/wdpro/profile_ui/ui/activities/base/ScreenBaymaxDesign$Type;", "screenBaymaxDesign", "(Landroid/content/Context;Lcom/disney/wdpro/aligator/FragmentNavigationEntry;Lcom/disney/wdpro/profile_ui/ui/activities/base/ScreenBaymaxDesign$Type;Z)Landroid/content/Intent;", "", "PENDING_NAVIGATION", "Ljava/lang/String;", "profile-ui_release"}, k = 1, mv = {1, 8, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    @SourceDebugExtension({"SMAP\nProfileFoundationActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ProfileFoundationActivity.kt\ncom/disney/wdpro/profile_ui/ui/activities/ProfileFoundationActivity$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,139:1\n1#2:140\n*E\n"})
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        @JvmStatic
        public final Intent createDefaultIntent(Context context, FragmentNavigationEntry pendingNavigation, boolean showBottomBar) {
            Intrinsics.checkNotNullParameter(context, "context");
            return createDefaultIntent(context, pendingNavigation, ScreenBaymaxDesign.Type.BAYMAX_SCREEN, showBottomBar);
        }

        @JvmStatic
        public final Intent createDefaultIntent(Context context, FragmentNavigationEntry pendingNavigation, ScreenBaymaxDesign.Type screenBaymaxDesign, boolean showBottomBar) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(screenBaymaxDesign, "screenBaymaxDesign");
            Intent intent = new Intent();
            if (pendingNavigation != null) {
                intent.putExtra("SwipeToDismissActivity.PendingNavigation", pendingNavigation);
            }
            intent.putExtra("ProfileBaymaxDesign.ScreenShowBottomBar", showBottomBar);
            intent.putExtra("ProfileBaymaxDesign.ScreenBaymaxConfigKey", screenBaymaxDesign);
            intent.setClass(context, ProfileFoundationActivity.class);
            return intent;
        }
    }
}
