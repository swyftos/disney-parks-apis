package com.disney.wdpro.profile_ui.ui.activities;

import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.disney.wdpro.aligator.FragmentNavigationEntry;
import com.disney.wdpro.aligator.NavigationEntry;
import com.disney.wdpro.profile_ui.ProfileConfiguration;
import com.disney.wdpro.profile_ui.adapters.MembershipLinksDelegateAdapter;
import com.disney.wdpro.profile_ui.di.ProfileUIComponentProvider;
import com.disney.wdpro.profile_ui.manager.ProfilePluginProvider;
import com.disney.wdpro.profile_ui.ui.activities.base.HelperBaymaxDesign;
import com.disney.wdpro.profile_ui.ui.activities.base.ProfileFoundationStackActivity;
import com.disney.wdpro.profile_ui.ui.activities.base.SignInCancelListener;
import com.disney.wdpro.profile_ui.utils.NavigationUtils;
import com.disney.wdpro.profile_ui.utils.SharedTransitionHelper;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0016\u0018\u0000  2\u00020\u00012\u00020\u00022\u00020\u0003:\u0001 B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0012\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bH\u0014J\b\u0010\u001c\u001a\u00020\u0019H\u0016J\b\u0010\u001d\u001a\u00020\u0019H\u0016J\f\u0010\u001e\u001a\u0006\u0012\u0002\b\u00030\u001fH\u0016R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0084\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001c\u0010\f\u001a\u0004\u0018\u00010\rX\u0084\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0012\u001a\u00020\u0013X\u0084.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017¨\u0006!"}, d2 = {"Lcom/disney/wdpro/profile_ui/ui/activities/ProfileSecondLevelActivity;", "Lcom/disney/wdpro/profile_ui/ui/activities/base/ProfileFoundationStackActivity;", "Lcom/disney/wdpro/profile_ui/adapters/MembershipLinksDelegateAdapter$OnMembershipLinkClickedListener;", "Lcom/disney/wdpro/profile_ui/ui/activities/base/SignInCancelListener;", "<init>", "()V", "transitionHelper", "Lcom/disney/wdpro/profile_ui/utils/SharedTransitionHelper;", "getTransitionHelper", "()Lcom/disney/wdpro/profile_ui/utils/SharedTransitionHelper;", "setTransitionHelper", "(Lcom/disney/wdpro/profile_ui/utils/SharedTransitionHelper;)V", "navigationUtils", "Lcom/disney/wdpro/profile_ui/utils/NavigationUtils;", "getNavigationUtils", "()Lcom/disney/wdpro/profile_ui/utils/NavigationUtils;", "setNavigationUtils", "(Lcom/disney/wdpro/profile_ui/utils/NavigationUtils;)V", "profilePluginProvider", "Lcom/disney/wdpro/profile_ui/manager/ProfilePluginProvider;", "getProfilePluginProvider", "()Lcom/disney/wdpro/profile_ui/manager/ProfilePluginProvider;", "setProfilePluginProvider", "(Lcom/disney/wdpro/profile_ui/manager/ProfilePluginProvider;)V", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "onLinkMainEntrancePassClick", "onLinkAnnualPassClick", "getCancelSignInNavigation", "Lcom/disney/wdpro/aligator/NavigationEntry;", "Companion", "profile-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public class ProfileSecondLevelActivity extends ProfileFoundationStackActivity implements MembershipLinksDelegateAdapter.OnMembershipLinkClickedListener, SignInCancelListener {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Nullable
    private NavigationUtils navigationUtils;
    protected ProfilePluginProvider profilePluginProvider;

    @Nullable
    private SharedTransitionHelper transitionHelper;

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\t¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/profile_ui/ui/activities/ProfileSecondLevelActivity$Companion;", "", "<init>", "()V", "createIntent", "Landroid/content/Intent;", "context", "Landroid/content/Context;", "pendingNavigation", "Lcom/disney/wdpro/aligator/FragmentNavigationEntry;", "profile-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final Intent createIntent(@NotNull Context context, @Nullable FragmentNavigationEntry pendingNavigation) {
            Intrinsics.checkNotNullParameter(context, "context");
            return ProfileFoundationStackActivity.INSTANCE.createStackIntent(context, ProfileSecondLevelActivity.class, pendingNavigation);
        }

        private Companion() {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NotNull
    public NavigationEntry<?> getCancelSignInNavigation() {
        NavigationEntry<?> signInCancelNavigationEntry = getProfilePluginProvider().getSignInCancelNavigationEntry(this);
        Intrinsics.checkNotNull(signInCancelNavigationEntry);
        return signInCancelNavigationEntry;
    }

    @Nullable
    protected final NavigationUtils getNavigationUtils() {
        return this.navigationUtils;
    }

    @NotNull
    protected final ProfilePluginProvider getProfilePluginProvider() {
        ProfilePluginProvider profilePluginProvider = this.profilePluginProvider;
        if (profilePluginProvider != null) {
            return profilePluginProvider;
        }
        Intrinsics.throwUninitializedPropertyAccessException("profilePluginProvider");
        return null;
    }

    @Nullable
    protected final SharedTransitionHelper getTransitionHelper() {
        return this.transitionHelper;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.profile_ui.ui.activities.base.ProfileFoundationStackActivity
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        HelperBaymaxDesign.Companion companion = HelperBaymaxDesign.INSTANCE;
        if (companion.getDefaultBaymaxDesign(this) == ProfileConfiguration.BaymaxType.BAYMAX_APP.toScreenDesign()) {
            super.onCreate(savedInstanceState);
            ComponentCallbacks2 application = getApplication();
            Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.disney.wdpro.profile_ui.di.ProfileUIComponentProvider");
            setProfilePluginProvider(((ProfileUIComponentProvider) application).getProfileUiComponent().getProfilePluginProvider());
            return;
        }
        this.transitionHelper = companion.initSharedTransitionHelper(this);
        super.onCreate(savedInstanceState);
        getWindow().getDecorView().setBackgroundColor(-1);
        ComponentCallbacks2 application2 = getApplication();
        Intrinsics.checkNotNull(application2, "null cannot be cast to non-null type com.disney.wdpro.profile_ui.di.ProfileUIComponentProvider");
        setProfilePluginProvider(((ProfileUIComponentProvider) application2).getProfileUiComponent().getProfilePluginProvider());
        SharedTransitionHelper sharedTransitionHelper = this.transitionHelper;
        Intrinsics.checkNotNull(sharedTransitionHelper);
        com.disney.wdpro.aligator.c cVar = ((com.disney.wdpro.commons.d) this).navigator;
        Intrinsics.checkNotNullExpressionValue(cVar, "navigator");
        this.navigationUtils = new NavigationUtils(this, sharedTransitionHelper, cVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onLinkAnnualPassClick() {
        Intent linkAnnualPassIntent = getProfilePluginProvider().getLinkAnnualPassIntent(this);
        if (linkAnnualPassIntent != null) {
            NavigationUtils navigationUtils = this.navigationUtils;
            Intrinsics.checkNotNull(navigationUtils);
            navigationUtils.navigateToSecondLevelActivity(linkAnnualPassIntent);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onLinkMainEntrancePassClick() {
        Intent linkMainEntrancePassIntent = getProfilePluginProvider().getLinkMainEntrancePassIntent(this);
        if (linkMainEntrancePassIntent != null) {
            NavigationUtils navigationUtils = this.navigationUtils;
            Intrinsics.checkNotNull(navigationUtils);
            navigationUtils.navigateToSecondLevelActivity(linkMainEntrancePassIntent);
        }
    }

    protected final void setNavigationUtils(@Nullable NavigationUtils navigationUtils) {
        this.navigationUtils = navigationUtils;
    }

    protected final void setProfilePluginProvider(@NotNull ProfilePluginProvider profilePluginProvider) {
        Intrinsics.checkNotNullParameter(profilePluginProvider, "<set-?>");
        this.profilePluginProvider = profilePluginProvider;
    }

    protected final void setTransitionHelper(@Nullable SharedTransitionHelper sharedTransitionHelper) {
        this.transitionHelper = sharedTransitionHelper;
    }
}
