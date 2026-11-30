package com.disney.wdpro.profile_ui.ui.activities;

import android.app.AlertDialog;
import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.os.Parcelable;
import com.disney.wdpro.aligator.FragmentNavigationEntry;
import com.disney.wdpro.aligator.NavigationEntry;
import com.disney.wdpro.profile_ui.AnalyticsConstants;
import com.disney.wdpro.profile_ui.R;
import com.disney.wdpro.profile_ui.adapters.MembershipLinksDelegateAdapter;
import com.disney.wdpro.profile_ui.di.ProfileUIComponentProvider;
import com.disney.wdpro.profile_ui.ui.activities.base.HelperBaymaxDesign;
import com.disney.wdpro.profile_ui.ui.activities.base.ProfileFoundationConfig;
import com.disney.wdpro.profile_ui.ui.activities.base.ProfileFoundationStackActivity;
import com.disney.wdpro.profile_ui.ui.activities.base.ScreenBaymaxDesign;
import com.disney.wdpro.profile_ui.ui.activities.base.SignInCancelListener;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0016\u0018\u0000 \u00132\u00020\u00012\u00020\u00022\u00020\u0003:\u0001\u0013B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0012\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0014J\b\u0010\n\u001a\u00020\u0007H\u0016J\b\u0010\u000b\u001a\u00020\u0007H\u0016J\u0018\u0010\f\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0002J\f\u0010\u0011\u001a\u0006\u0012\u0002\b\u00030\u0012H\u0016¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/profile_ui/ui/activities/ProfileFoundationActivity;", "Lcom/disney/wdpro/profile_ui/ui/activities/base/ProfileFoundationConfig;", "Lcom/disney/wdpro/profile_ui/adapters/MembershipLinksDelegateAdapter$OnMembershipLinkClickedListener;", "Lcom/disney/wdpro/profile_ui/ui/activities/base/SignInCancelListener;", "<init>", "()V", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "onLinkMainEntrancePassClick", "onLinkAnnualPassClick", "dismissDialogWithAnalytics", "action", "", "dialogInterface", "Landroid/content/DialogInterface;", "getCancelSignInNavigation", "Lcom/disney/wdpro/aligator/NavigationEntry;", "Companion", "profile-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public class ProfileFoundationActivity extends ProfileFoundationConfig implements MembershipLinksDelegateAdapter.OnMembershipLinkClickedListener, SignInCancelListener {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    public static final String PENDING_NAVIGATION = "SwipeToDismissActivity.PendingNavigation";

    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\"\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\f\u001a\u00020\rH\u0007J\u001c\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0007J\"\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u000e\u001a\u00020\u000fH\u0007J,\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u000e\u001a\u00020\u000f2\b\b\u0002\u0010\f\u001a\u00020\rH\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0080T¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/profile_ui/ui/activities/ProfileFoundationActivity$Companion;", "", "<init>", "()V", "PENDING_NAVIGATION", "", "createDefaultIntent", "Landroid/content/Intent;", "context", "Landroid/content/Context;", "pendingNavigation", "Lcom/disney/wdpro/aligator/FragmentNavigationEntry;", "showBottomBar", "", "screenBaymaxDesign", "Lcom/disney/wdpro/profile_ui/ui/activities/base/ScreenBaymaxDesign$Type;", "profile-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nProfileFoundationActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ProfileFoundationActivity.kt\ncom/disney/wdpro/profile_ui/ui/activities/ProfileFoundationActivity$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,130:1\n1#2:131\n*E\n"})
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ Intent createDefaultIntent$default(Companion companion, Context context, FragmentNavigationEntry fragmentNavigationEntry, int i, Object obj) {
            if ((i & 2) != 0) {
                fragmentNavigationEntry = null;
            }
            return companion.createDefaultIntent(context, fragmentNavigationEntry);
        }

        @JvmStatic
        @NotNull
        public final Intent createDefaultIntent(@NotNull Context context, @Nullable FragmentNavigationEntry pendingNavigation, boolean showBottomBar) {
            Intrinsics.checkNotNullParameter(context, "context");
            return createDefaultIntent(context, pendingNavigation, ScreenBaymaxDesign.Type.BAYMAX_SCREEN, showBottomBar);
        }

        private Companion() {
        }

        public static /* synthetic */ Intent createDefaultIntent$default(Companion companion, Context context, FragmentNavigationEntry fragmentNavigationEntry, ScreenBaymaxDesign.Type type, boolean z, int i, Object obj) {
            if ((i & 8) != 0) {
                z = true;
            }
            return companion.createDefaultIntent(context, fragmentNavigationEntry, type, z);
        }

        @JvmStatic
        @NotNull
        public final Intent createDefaultIntent(@NotNull Context context, @Nullable FragmentNavigationEntry pendingNavigation) {
            Intrinsics.checkNotNullParameter(context, "context");
            return createDefaultIntent(context, pendingNavigation, HelperBaymaxDesign.INSTANCE.getDefaultBaymaxDesign(context), true);
        }

        @JvmStatic
        @NotNull
        public final Intent createDefaultIntent(@NotNull Context context, @Nullable FragmentNavigationEntry pendingNavigation, @NotNull ScreenBaymaxDesign.Type screenBaymaxDesign) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(screenBaymaxDesign, "screenBaymaxDesign");
            return createDefaultIntent(context, pendingNavigation, screenBaymaxDesign, true);
        }

        @JvmStatic
        @NotNull
        public final Intent createDefaultIntent(@NotNull Context context, @Nullable FragmentNavigationEntry pendingNavigation, @NotNull ScreenBaymaxDesign.Type screenBaymaxDesign, boolean showBottomBar) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(screenBaymaxDesign, "screenBaymaxDesign");
            Intent intent = new Intent();
            if (pendingNavigation != null) {
                intent.putExtra("SwipeToDismissActivity.PendingNavigation", (Parcelable) pendingNavigation);
            }
            intent.putExtra(HelperBaymaxDesign.SHOW_BOTTOM_BAR, showBottomBar);
            intent.putExtra(HelperBaymaxDesign.SCREEN_BAYMAX_DESIGN_CONFIG_KEY, screenBaymaxDesign);
            ProfileFoundationStackActivity.INSTANCE.applyScreenType(intent, screenBaymaxDesign);
            intent.setClass(context, ProfileFoundationActivity.class);
            return intent;
        }
    }

    @JvmStatic
    @NotNull
    public static final Intent createDefaultIntent(@NotNull Context context, @Nullable FragmentNavigationEntry fragmentNavigationEntry) {
        return INSTANCE.createDefaultIntent(context, fragmentNavigationEntry);
    }

    private final void dismissDialogWithAnalytics(String action, DialogInterface dialogInterface) {
        ((com.disney.wdpro.commons.d) this).analyticsHelper.e(action, new Map.Entry[]{AnalyticsConstants.PROFILE_LINK_CATEGORY_CONTEXT_ENTRY});
        dialogInterface.dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onLinkAnnualPassClick$lambda$0$0(ProfileFoundationActivity profileFoundationActivity, DialogInterface dialogInterface, int i) {
        Intrinsics.checkNotNull(dialogInterface);
        profileFoundationActivity.dismissDialogWithAnalytics(AnalyticsConstants.ACTION_LINK_AP_CANCEL, dialogInterface);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void onLinkAnnualPassClick$lambda$0$1(ProfileFoundationActivity profileFoundationActivity, DialogInterface dialogInterface, int i) {
        Intrinsics.checkNotNull(dialogInterface);
        profileFoundationActivity.dismissDialogWithAnalytics(AnalyticsConstants.ACTION_LINK_AP_OPEN, dialogInterface);
        HelperBaymaxDesign.Companion companion = HelperBaymaxDesign.INSTANCE;
        Intent intent = profileFoundationActivity.getIntent();
        Intrinsics.checkNotNullExpressionValue(intent, "getIntent(...)");
        companion.navigateUsingBaymaxConf(profileFoundationActivity, intent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onLinkMainEntrancePassClick$lambda$0$0(ProfileFoundationActivity profileFoundationActivity, DialogInterface dialogInterface, int i) {
        Intrinsics.checkNotNull(dialogInterface);
        profileFoundationActivity.dismissDialogWithAnalytics(AnalyticsConstants.ACTION_LINK_MEP_CANCEL, dialogInterface);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void onLinkMainEntrancePassClick$lambda$0$1(ProfileFoundationActivity profileFoundationActivity, Intent intent, DialogInterface dialogInterface, int i) {
        Intrinsics.checkNotNull(dialogInterface);
        profileFoundationActivity.dismissDialogWithAnalytics(AnalyticsConstants.ACTION_LINK_MEP_OPEN, dialogInterface);
        HelperBaymaxDesign.INSTANCE.navigateUsingBaymaxConf(profileFoundationActivity, intent);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.profile_ui.ui.activities.ProfileSecondLevelActivity, com.disney.wdpro.profile_ui.ui.activities.base.SignInCancelListener
    @NotNull
    public NavigationEntry<?> getCancelSignInNavigation() {
        NavigationEntry<?> signInCancelNavigationEntry = getProfilePluginProvider().getSignInCancelNavigationEntry(this);
        Intrinsics.checkNotNull(signInCancelNavigationEntry);
        return signInCancelNavigationEntry;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.profile_ui.ui.activities.base.ProfileFoundationConfig, com.disney.wdpro.profile_ui.ui.activities.ProfileSecondLevelActivity, com.disney.wdpro.profile_ui.ui.activities.base.ProfileFoundationStackActivity
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ComponentCallbacks2 application = getApplication();
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.disney.wdpro.profile_ui.di.ProfileUIComponentProvider");
        setProfilePluginProvider(((ProfileUIComponentProvider) application).getProfileUiComponent().getProfilePluginProvider());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.profile_ui.ui.activities.ProfileSecondLevelActivity, com.disney.wdpro.profile_ui.adapters.MembershipLinksDelegateAdapter.OnMembershipLinkClickedListener
    public void onLinkAnnualPassClick() {
        Intent linkAnnualPassIntent = getProfilePluginProvider().getLinkAnnualPassIntent(this);
        if (linkAnnualPassIntent != null) {
            if (Intrinsics.areEqual(linkAnnualPassIntent.getAction(), "android.intent.action.VIEW")) {
                ((com.disney.wdpro.commons.d) this).analyticsHelper.e(AnalyticsConstants.ACTION_LINK_AP, new Map.Entry[]{AnalyticsConstants.PROFILE_LINK_CATEGORY_CONTEXT_ENTRY});
                new AlertDialog.Builder(this).setMessage(R.string.link_pass_in_browser_confirm).setNegativeButton(R.string.dialog_cancel_button, new DialogInterface.OnClickListener() { // from class: com.disney.wdpro.profile_ui.ui.activities.c
                    @Override // android.content.DialogInterface.OnClickListener
                    public final void onClick(DialogInterface dialogInterface, int i) {
                        ProfileFoundationActivity.onLinkAnnualPassClick$lambda$0$0(this.a, dialogInterface, i);
                    }
                }).setPositiveButton(R.string.dialog_ok_button, new DialogInterface.OnClickListener() { // from class: com.disney.wdpro.profile_ui.ui.activities.d
                    @Override // android.content.DialogInterface.OnClickListener
                    public final void onClick(DialogInterface dialogInterface, int i) {
                        ProfileFoundationActivity.onLinkAnnualPassClick$lambda$0$1(this.a, dialogInterface, i);
                    }
                }).show();
            } else {
                HelperBaymaxDesign.INSTANCE.navigateUsingBaymaxConf(this, linkAnnualPassIntent);
                Unit unit = Unit.INSTANCE;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.profile_ui.ui.activities.ProfileSecondLevelActivity, com.disney.wdpro.profile_ui.adapters.MembershipLinksDelegateAdapter.OnMembershipLinkClickedListener
    public void onLinkMainEntrancePassClick() {
        final Intent linkMainEntrancePassIntent = getProfilePluginProvider().getLinkMainEntrancePassIntent(this);
        if (linkMainEntrancePassIntent != null) {
            if (Intrinsics.areEqual(linkMainEntrancePassIntent.getAction(), "android.intent.action.VIEW")) {
                ((com.disney.wdpro.commons.d) this).analyticsHelper.e(AnalyticsConstants.ACTION_LINK_MEP, new Map.Entry[]{AnalyticsConstants.PROFILE_LINK_CATEGORY_CONTEXT_ENTRY});
                new AlertDialog.Builder(this).setMessage(R.string.link_pass_in_browser_confirm).setNegativeButton(R.string.dialog_cancel_button, new DialogInterface.OnClickListener() { // from class: com.disney.wdpro.profile_ui.ui.activities.a
                    @Override // android.content.DialogInterface.OnClickListener
                    public final void onClick(DialogInterface dialogInterface, int i) {
                        ProfileFoundationActivity.onLinkMainEntrancePassClick$lambda$0$0(this.a, dialogInterface, i);
                    }
                }).setPositiveButton(R.string.dialog_ok_button, new DialogInterface.OnClickListener() { // from class: com.disney.wdpro.profile_ui.ui.activities.b
                    @Override // android.content.DialogInterface.OnClickListener
                    public final void onClick(DialogInterface dialogInterface, int i) {
                        ProfileFoundationActivity.onLinkMainEntrancePassClick$lambda$0$1(this.a, linkMainEntrancePassIntent, dialogInterface, i);
                    }
                }).show();
            } else {
                HelperBaymaxDesign.INSTANCE.navigateUsingBaymaxConf(this, linkMainEntrancePassIntent);
                Unit unit = Unit.INSTANCE;
            }
        }
    }

    @JvmStatic
    @NotNull
    public static final Intent createDefaultIntent(@NotNull Context context, @Nullable FragmentNavigationEntry fragmentNavigationEntry, @NotNull ScreenBaymaxDesign.Type type) {
        return INSTANCE.createDefaultIntent(context, fragmentNavigationEntry, type);
    }

    @JvmStatic
    @NotNull
    public static final Intent createDefaultIntent(@NotNull Context context, @Nullable FragmentNavigationEntry fragmentNavigationEntry, @NotNull ScreenBaymaxDesign.Type type, boolean z) {
        return INSTANCE.createDefaultIntent(context, fragmentNavigationEntry, type, z);
    }

    @JvmStatic
    @NotNull
    public static final Intent createDefaultIntent(@NotNull Context context, @Nullable FragmentNavigationEntry fragmentNavigationEntry, boolean z) {
        return INSTANCE.createDefaultIntent(context, fragmentNavigationEntry, z);
    }
}
