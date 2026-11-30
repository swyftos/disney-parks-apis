package com.go.disney.disneycruise.athome.viewmodel;

import android.content.Context;
import androidx.lifecycle.ViewModel;
import com.disney.wdpro.aligator.Navigator;
import com.disney.wdpro.profile_ui.ProfileConfiguration;
import com.disney.wdpro.profile_ui.lightbox.LightBoxCallbacks;
import com.disney.wdpro.profile_ui.lightbox.LightBoxNavigationEntry;
import com.disney.wdpro.support.anim.SlidingUpAnimation;
import com.go.disney.disneycruise.athome.utils.AtHomeAnalytics;
import com.go.disney.disneycruise.onboard.childpermission.ui.viewmodel.ChildPermissionToggleViewModel;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AuthenticationViewModel.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001:\u0001\u001bB'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\u000e\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fJ\u001a\u0010\u0010\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\b\b\u0002\u0010\u0011\u001a\u00020\u0012H\u0007J\u000e\u0010\u0013\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fJ\b\u0010\u0014\u001a\u00020\u0015H\u0002J\u0012\u0010\u0016\u001a\u00020\u00152\b\b\u0002\u0010\u0017\u001a\u00020\u0012H\u0002J\b\u0010\u0018\u001a\u00020\u0012H\u0002J\u0012\u0010\u0019\u001a\u00020\u00122\b\b\u0002\u0010\u0017\u001a\u00020\u0012H\u0002J\b\u0010\u001a\u001a\u00020\u0012H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001c"}, d2 = {"Lcom/go/disney/disneycruise/athome/viewmodel/AuthenticationViewModel;", "Landroidx/lifecycle/ViewModel;", ChildPermissionToggleViewModel.KEY_APP_NAME, "Lcom/disney/wdpro/aligator/Navigator;", "profileConfiguration", "Lcom/disney/wdpro/profile_ui/ProfileConfiguration;", "atHomeAnalytics", "Lcom/go/disney/disneycruise/athome/utils/AtHomeAnalytics;", "authenticationCallback", "Lcom/go/disney/disneycruise/athome/viewmodel/AuthenticationViewModel$AuthenticationCallback;", "<init>", "(Lcom/disney/wdpro/aligator/Navigator;Lcom/disney/wdpro/profile_ui/ProfileConfiguration;Lcom/go/disney/disneycruise/athome/utils/AtHomeAnalytics;Lcom/go/disney/disneycruise/athome/viewmodel/AuthenticationViewModel$AuthenticationCallback;)V", "navigateToAccountSettings", "", "activity", "Landroid/content/Context;", "navigateToLogin", "loginCheck", "", "navigateToCreateAccount", "accountCallback", "Lcom/disney/wdpro/profile_ui/lightbox/LightBoxCallbacks;", "generateCallbacks", "creatingAccount", "onAuthSuccess", "onAuthError", "onAuthCancel", "AuthenticationCallback", "dcl-athome_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AuthenticationViewModel extends ViewModel {
    public static final int $stable = 8;
    private final AtHomeAnalytics atHomeAnalytics;
    private final AuthenticationCallback authenticationCallback;
    private final Navigator navigator;
    private final ProfileConfiguration profileConfiguration;

    /* JADX INFO: compiled from: AuthenticationViewModel.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\u0010\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0003H\u0016J\b\u0010\u0006\u001a\u00020\u0003H\u0016ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0007À\u0006\u0001"}, d2 = {"Lcom/go/disney/disneycruise/athome/viewmodel/AuthenticationViewModel$AuthenticationCallback;", "", "onAuthenticationSuccess", "", "onAuthenticationError", "creatingAccount", "onAuthenticationCancel", "dcl-athome_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public interface AuthenticationCallback {
        default boolean onAuthenticationCancel() {
            return true;
        }

        default boolean onAuthenticationError(boolean creatingAccount) {
            return true;
        }

        default boolean onAuthenticationSuccess() {
            return true;
        }
    }

    @JvmOverloads
    public final void navigateToLogin(Context activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        navigateToLogin$default(this, activity, false, 2, null);
    }

    public AuthenticationViewModel(Navigator navigator, ProfileConfiguration profileConfiguration, AtHomeAnalytics atHomeAnalytics, AuthenticationCallback authenticationCallback) {
        Intrinsics.checkNotNullParameter(navigator, "navigator");
        Intrinsics.checkNotNullParameter(profileConfiguration, "profileConfiguration");
        Intrinsics.checkNotNullParameter(atHomeAnalytics, "atHomeAnalytics");
        Intrinsics.checkNotNullParameter(authenticationCallback, "authenticationCallback");
        this.navigator = navigator;
        this.profileConfiguration = profileConfiguration;
        this.atHomeAnalytics = atHomeAnalytics;
        this.authenticationCallback = authenticationCallback;
    }

    public final void navigateToAccountSettings(Context activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.navigator.navigateTo(this.profileConfiguration.getProfileNavEntriesBuilderProvider().getNavigationEntryForAccountSettings(activity).withCallbacks(accountCallback()).withAnimations(new SlidingUpAnimation()).build2());
    }

    public static /* synthetic */ void navigateToLogin$default(AuthenticationViewModel authenticationViewModel, Context context, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        authenticationViewModel.navigateToLogin(context, z);
    }

    @JvmOverloads
    public final void navigateToLogin(Context activity, boolean loginCheck) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        LightBoxNavigationEntry.Builder builderWithAnimations = this.profileConfiguration.getProfileNavEntriesBuilderProvider().getNavigationEntryForSecondarySignIn(activity).withCallbacks(generateCallbacks$default(this, false, 1, null)).withAnimations(new SlidingUpAnimation());
        if (loginCheck) {
            builderWithAnimations.withLoginCheck();
        }
        this.navigator.navigateTo(builderWithAnimations.build2());
    }

    public final void navigateToCreateAccount(Context activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.navigator.navigateTo(this.profileConfiguration.getProfileNavEntriesBuilderProvider().getNavigationEntryForCreateAccount(activity).withCallbacks(generateCallbacks(true)).withAnimations(new SlidingUpAnimation()).build2());
    }

    private final LightBoxCallbacks accountCallback() {
        return new LightBoxCallbacks() { // from class: com.go.disney.disneycruise.athome.viewmodel.AuthenticationViewModel.accountCallback.1
            @Override // com.disney.wdpro.profile_ui.lightbox.LightBoxCallbacks
            public boolean onCancel() {
                return true;
            }

            @Override // com.disney.wdpro.profile_ui.lightbox.LightBoxCallbacks
            public boolean onError() {
                return true;
            }

            @Override // com.disney.wdpro.profile_ui.lightbox.LightBoxCallbacks
            public boolean onSuccess() {
                return AuthenticationViewModel.this.authenticationCallback.onAuthenticationSuccess();
            }
        };
    }

    static /* synthetic */ LightBoxCallbacks generateCallbacks$default(AuthenticationViewModel authenticationViewModel, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        return authenticationViewModel.generateCallbacks(z);
    }

    private final LightBoxCallbacks generateCallbacks(final boolean creatingAccount) {
        return new LightBoxCallbacks() { // from class: com.go.disney.disneycruise.athome.viewmodel.AuthenticationViewModel.generateCallbacks.1
            @Override // com.disney.wdpro.profile_ui.lightbox.LightBoxCallbacks
            public boolean onSuccess() {
                return AuthenticationViewModel.this.onAuthSuccess();
            }

            @Override // com.disney.wdpro.profile_ui.lightbox.LightBoxCallbacks
            public boolean onError() {
                return AuthenticationViewModel.this.onAuthError(creatingAccount);
            }

            @Override // com.disney.wdpro.profile_ui.lightbox.LightBoxCallbacks
            public boolean onCancel() {
                return AuthenticationViewModel.this.onAuthCancel();
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean onAuthSuccess() {
        this.atHomeAnalytics.recordSuccessAccountActivity();
        return this.authenticationCallback.onAuthenticationSuccess();
    }

    static /* synthetic */ boolean onAuthError$default(AuthenticationViewModel authenticationViewModel, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        return authenticationViewModel.onAuthError(z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean onAuthError(boolean creatingAccount) {
        this.atHomeAnalytics.recordFailureAccountActivity();
        return this.authenticationCallback.onAuthenticationError(creatingAccount);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean onAuthCancel() {
        this.atHomeAnalytics.recordCanceledAccountActivity();
        return this.authenticationCallback.onAuthenticationCancel();
    }
}
