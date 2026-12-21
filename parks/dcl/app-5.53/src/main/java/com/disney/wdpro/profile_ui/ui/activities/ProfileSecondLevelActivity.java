package com.disney.wdpro.profile_ui.ui.activities;

import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.wdpro.aligator.FragmentNavigationEntry;
import com.disney.wdpro.aligator.Navigator;
import com.disney.wdpro.dlog.DLog;
import com.disney.wdpro.profile_ui.ProfileConfiguration;
import com.disney.wdpro.profile_ui.R$color;
import com.disney.wdpro.profile_ui.adapters.MembershipLinksDelegateAdapter;
import com.disney.wdpro.profile_ui.di.ProfileUIComponentProvider;
import com.disney.wdpro.profile_ui.manager.ProfilePluginProvider;
import com.disney.wdpro.profile_ui.ui.activities.base.HelperBaymaxDesign;
import com.disney.wdpro.profile_ui.utils.NavigationUtils;
import com.disney.wdpro.profile_ui.utils.SharedTransitionHelper;
import com.disney.wdpro.support.activities.SwipeToDismissWithHeaderActivity;
import com.disney.wdpro.support.util.AccessibilityUtil;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ProfileSecondLevelActivity.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\b\u0016\u0018\u0000 '2\u00020\u00012\u00020\u00022\u00020\u0003:\u0001'B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\u0005J\u0019\u0010\n\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0014¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\f\u0010\u0005J\u000f\u0010\r\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\r\u0010\u0005J\u0017\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R$\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R$\u0010\u001a\u001a\u0004\u0018\u00010\u00198\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\"\u0010!\u001a\u00020 8\u0004@\u0004X\u0084.¢\u0006\u0012\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&¨\u0006("}, d2 = {"Lcom/disney/wdpro/profile_ui/ui/activities/ProfileSecondLevelActivity;", "Lcom/disney/wdpro/support/activities/SwipeToDismissWithHeaderActivity;", "Lcom/disney/wdpro/profile_ui/adapters/MembershipLinksDelegateAdapter$OnMembershipLinkClickedListener;", "", "<init>", "()V", "", "initSharedTransitionHelper", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "onLinkMainEntrancePassClick", "onLinkAnnualPassClick", "", "screenName", "announceScreenName", "(Ljava/lang/String;)V", "Lcom/disney/wdpro/profile_ui/utils/SharedTransitionHelper;", "transitionHelper", "Lcom/disney/wdpro/profile_ui/utils/SharedTransitionHelper;", "getTransitionHelper", "()Lcom/disney/wdpro/profile_ui/utils/SharedTransitionHelper;", "setTransitionHelper", "(Lcom/disney/wdpro/profile_ui/utils/SharedTransitionHelper;)V", "Lcom/disney/wdpro/profile_ui/utils/NavigationUtils;", "navigationUtils", "Lcom/disney/wdpro/profile_ui/utils/NavigationUtils;", "getNavigationUtils", "()Lcom/disney/wdpro/profile_ui/utils/NavigationUtils;", "setNavigationUtils", "(Lcom/disney/wdpro/profile_ui/utils/NavigationUtils;)V", "Lcom/disney/wdpro/profile_ui/manager/ProfilePluginProvider;", "profilePluginProvider", "Lcom/disney/wdpro/profile_ui/manager/ProfilePluginProvider;", "getProfilePluginProvider", "()Lcom/disney/wdpro/profile_ui/manager/ProfilePluginProvider;", "setProfilePluginProvider", "(Lcom/disney/wdpro/profile_ui/manager/ProfilePluginProvider;)V", "Companion", "profile-ui_release"}, k = 1, mv = {1, 8, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public class ProfileSecondLevelActivity extends SwipeToDismissWithHeaderActivity implements MembershipLinksDelegateAdapter.OnMembershipLinkClickedListener {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private NavigationUtils navigationUtils;
    protected ProfilePluginProvider profilePluginProvider;
    private SharedTransitionHelper transitionHelper;

    protected final NavigationUtils getNavigationUtils() {
        return this.navigationUtils;
    }

    protected final ProfilePluginProvider getProfilePluginProvider() {
        ProfilePluginProvider profilePluginProvider = this.profilePluginProvider;
        if (profilePluginProvider != null) {
            return profilePluginProvider;
        }
        Intrinsics.throwUninitializedPropertyAccessException("profilePluginProvider");
        return null;
    }

    protected final void setProfilePluginProvider(ProfilePluginProvider profilePluginProvider) {
        Intrinsics.checkNotNullParameter(profilePluginProvider, "<set-?>");
        this.profilePluginProvider = profilePluginProvider;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.support.activities.SwipeToDismissWithHeaderActivity, com.disney.wdpro.support.activities.SwipeToDismissWithConfirmPanelActivity, com.disney.wdpro.support.activities.SwipeToDismissActivity, com.disney.wdpro.commons.BaseActivity
    protected void onCreate(Bundle savedInstanceState) {
        if (HelperBaymaxDesign.INSTANCE.getDefaultBaymaxDesign(this) == ProfileConfiguration.BaymaxType.BAYMAX_APP.toScreenDesign()) {
            super.onCreate(savedInstanceState);
            ComponentCallbacks2 application = getApplication();
            Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.disney.wdpro.profile_ui.di.ProfileUIComponentProvider");
            setProfilePluginProvider(((ProfileUIComponentProvider) application).getProfileUiComponent().getProfilePluginProvider());
            return;
        }
        initSharedTransitionHelper();
        super.onCreate(savedInstanceState);
        this.slidingUpPanelLayout.setBackgroundColor(getResources().getColor(R$color.white));
        getWindow().getDecorView().setBackgroundColor(-1);
        ComponentCallbacks2 application2 = getApplication();
        Intrinsics.checkNotNull(application2, "null cannot be cast to non-null type com.disney.wdpro.profile_ui.di.ProfileUIComponentProvider");
        setProfilePluginProvider(((ProfileUIComponentProvider) application2).getProfileUiComponent().getProfilePluginProvider());
        SharedTransitionHelper sharedTransitionHelper = this.transitionHelper;
        Intrinsics.checkNotNull(sharedTransitionHelper);
        Navigator navigator = this.navigator;
        Intrinsics.checkNotNullExpressionValue(navigator, "navigator");
        this.navigationUtils = new NavigationUtils(this, sharedTransitionHelper, navigator);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void initSharedTransitionHelper() {
        SharedTransitionHelper sharedTransitionHelper = new SharedTransitionHelper(this, 0, 2, null);
        SharedTransitionHelper.initSecondLevelActivityTransition$default(sharedTransitionHelper, null, 1, null);
        this.transitionHelper = sharedTransitionHelper;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onLinkMainEntrancePassClick() {
        Intent linkMainEntrancePassIntent = getProfilePluginProvider().getLinkMainEntrancePassIntent(this);
        if (linkMainEntrancePassIntent != null) {
            NavigationUtils navigationUtils = this.navigationUtils;
            Intrinsics.checkNotNull(navigationUtils);
            navigationUtils.navigateToSecondLevelActivity(linkMainEntrancePassIntent);
            return;
        }
        DLog.e("No intent defined for Link Main Entrance Pass", new Object[0]);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onLinkAnnualPassClick() {
        Intent linkAnnualPassIntent = getProfilePluginProvider().getLinkAnnualPassIntent(this);
        if (linkAnnualPassIntent != null) {
            NavigationUtils navigationUtils = this.navigationUtils;
            Intrinsics.checkNotNull(navigationUtils);
            navigationUtils.navigateToSecondLevelActivity(linkAnnualPassIntent);
            return;
        }
        DLog.e("No intent defined for Link Annual Pass", new Object[0]);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.support.activities.SwipeToDismissActivity, com.disney.wdpro.support.accessibility.AccessibilityListener
    public void announceScreenName(String screenName) {
        Intrinsics.checkNotNullParameter(screenName, "screenName");
        AccessibilityUtil.setTitleAndAnnounceScreen(this, screenName);
    }

    /* JADX INFO: compiled from: ProfileSecondLevelActivity.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0018\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\b¨\u0006\t"}, d2 = {"Lcom/disney/wdpro/profile_ui/ui/activities/ProfileSecondLevelActivity$Companion;", "", "()V", "createIntent", "Landroid/content/Intent;", "context", "Landroid/content/Context;", "pendingNavigation", "Lcom/disney/wdpro/aligator/FragmentNavigationEntry;", "profile-ui_release"}, k = 1, mv = {1, 8, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final Intent createIntent(Context context, FragmentNavigationEntry pendingNavigation) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intent intentNewIntent = SwipeToDismissWithHeaderActivity.newIntent(context, pendingNavigation);
            intentNewIntent.setClass(context, ProfileSecondLevelActivity.class);
            Intrinsics.checkNotNullExpressionValue(intentNewIntent, "newIntent(context, pendi…class.java)\n            }");
            return intentNewIntent;
        }
    }
}
