package com.go.disney.disneycruise.athome.activity;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import com.disney.wdpro.aligator.IntentNavigationEntry;
import com.disney.wdpro.aligator.NavigationEntry;
import com.disney.wdpro.aligator.Navigator;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.profile_ui.ProfileConfiguration;
import com.disney.wdpro.profile_ui.manager.ProfileManager;
import com.go.disney.disneycruise.R$string;
import com.go.disney.disneycruise.app.navigation.DclFoundationBaseActivity;
import com.go.disney.disneycruise.app.navigation.viewmodels.ShipNetworkViewModel;
import com.go.disney.disneycruise.athome.AtHomeComponent;
import com.go.disney.disneycruise.athome.AtHomeComponentProvider;
import com.go.disney.disneycruise.athome.R;
import com.go.disney.disneycruise.athome.fragment.AtHomeBaseFragment;
import com.go.disney.disneycruise.athome.manager.AccountSettingListener;
import com.go.disney.disneycruise.athome.presenter.LoginCancelPlugin;
import com.go.disney.disneycruise.athome.utils.AtHomeAnalytics;
import com.go.disney.disneycruise.athome.utils.UserReservations;
import com.go.disney.disneycruise.athome.utils.ViewUtils;
import com.go.disney.disneycruise.athome.utils.WebConstants;
import com.go.disney.disneycruise.athome.vendomatic.AtHomeConfigPreference;
import com.go.disney.disneycruise.athome.viewmodel.AtHomeFoundationBaseActivityViewModel;
import com.go.disney.disneycruise.athome.viewmodel.AtHomeFoundationBaseActivityViewModelFactory;
import com.go.disney.disneycruise.athome.viewmodel.AuthenticationViewModel;
import com.go.disney.disneycruise.athome.viewmodel.AuthenticationViewModelFactory;
import com.go.disney.disneycruise.data.model.ReportPrefs;
import com.go.disney.disneycruise.di.DclCommonsComponent;
import com.go.disney.disneycruise.di.DclCommonsComponentProvider;
import com.go.disney.disneycruise.fcm.FcmTokenData;
import com.go.disney.disneycruise.network.NetworkConnectionHelper;
import com.go.disney.disneycruise.util.ApiHeaderProvider;
import com.go.disney.disneycruise.util.BannerHelper;
import com.go.disney.disneycruise.util.OneTrustEmbarkInitializerProvider;
import com.go.disney.disneycruise.util.ShipConnectivityLiveData;
import com.go.disney.disneycruise.widget.ContentLoadingDialog;
import com.go.disney.disneycruise.widget.ErrorBanner;
import com.squareup.otto.StickyEventBus;
import java.util.HashMap;
import java.util.Map;
import javax.inject.Inject;
import javax.inject.Named;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public class AtHomeFoundationBaseActivity extends DclFoundationBaseActivity implements ErrorBanner.OnInteractionListener, AuthenticationViewModel.AuthenticationCallback, AccountSettingListener {
    private static final long SIGN_IN_RESULT_GRACE_MS = 750;
    private static boolean finishActivity;

    @Inject
    protected ApiHeaderProvider apiHeaderProvider;

    @Inject
    public AtHomeAnalytics atHomeAnalytics;
    protected AtHomeFoundationBaseActivityViewModel atHomeFoundationBaseActivityViewModel;

    @Inject
    public AtHomeConfigPreference athomeConfigPreference;

    @Inject
    protected AuthenticationManager authenticationManager;
    private AuthenticationViewModel authenticationViewModel;

    @Inject
    protected StickyEventBus bus;
    private ContentLoadingDialog contentLoadingDialog;
    private DclCommonsComponent dclCommonsComponent;

    @Inject
    protected FcmTokenData fcmTokenData;

    @Inject
    @Named("LandingPageIntent")
    Intent landingPageIntent;
    private NetworkConnectionHelper networkConnectionHelper;

    @Inject
    @Named("OnboardExperienceIntent")
    Intent onBoardExperienceIntent;

    @Inject
    protected ProfileConfiguration profileConfiguration;

    @Inject
    protected ProfileManager profileManager;

    @Inject
    ShipConnectivityLiveData shipConnectivityLiveData;
    protected ShipNetworkViewModel shipNetworkViewModel;
    private boolean shouldHideErrorBanner;
    private boolean signInInProgress;
    private boolean signInScreenWasShown;

    @Inject
    protected AtHomeFoundationBaseActivityViewModelFactory viewModelFactory;
    private final Handler signInResultHandler = new Handler(Looper.getMainLooper());
    private final Runnable resolveSilentSignInRunnable = new Runnable() { // from class: com.go.disney.disneycruise.athome.activity.AtHomeFoundationBaseActivity$$ExternalSyntheticLambda0
        @Override // java.lang.Runnable
        public final void run() {
            this.f$0.resolveSilentSignIn();
        }
    };

    public /* bridge */ /* synthetic */ void navigate(String str) {
        super.navigate(str);
    }

    @Override // com.go.disney.disneycruise.widget.ErrorBanner.OnInteractionListener
    public void onErrorBannerRetry() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.go.disney.disneycruise.app.navigation.DclFoundationBaseActivity, com.go.disney.disneycruise.app.navigation.DclBaseActivity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        getWindow().clearFlags(512);
        AtHomeComponent atHomeComponent = ((AtHomeComponentProvider) getApplication()).getAtHomeComponent();
        atHomeComponent.inject(this);
        if (getApplication() instanceof OneTrustEmbarkInitializerProvider) {
            ((OneTrustEmbarkInitializerProvider) getApplication()).provideOneTrustEmbarkInitializer().onAtHomeExperienceStarted();
        }
        this.atHomeFoundationBaseActivityViewModel = (AtHomeFoundationBaseActivityViewModel) ViewModelProviders.of(this, this.viewModelFactory).get(AtHomeFoundationBaseActivityViewModel.class);
        Navigator navigator = new Navigator(this, savedInstanceState, R.id.fragment_container, atHomeComponent.provideAtHomeNavigationListener());
        this.dclCommonsComponent = ((DclCommonsComponentProvider) getApplication()).getDclCommonsComponent();
        this.shipNetworkViewModel = ShipNetworkViewModel.INSTANCE.getInstance(this);
        this.networkConnectionHelper = this.dclCommonsComponent.provideNetworkConnectionHelper();
        this.shipNetworkViewModel.getShipNetworkObserver().observe(this, new Observer() { // from class: com.go.disney.disneycruise.athome.activity.AtHomeFoundationBaseActivity$$ExternalSyntheticLambda1
            public final void onChanged(Object obj) {
                this.f$0.lambda$onCreate$0((Boolean) obj);
            }
        });
        hideErrorBanner();
        this.atHomeFoundationBaseActivityViewModel.getShowLoader().observe(this, new Observer() { // from class: com.go.disney.disneycruise.athome.activity.AtHomeFoundationBaseActivity$$ExternalSyntheticLambda2
            public final void onChanged(Object obj) {
                this.f$0.lambda$onCreate$1((Boolean) obj);
            }
        });
        this.atHomeFoundationBaseActivityViewModel.getShowSignIn().observe(this, new Observer() { // from class: com.go.disney.disneycruise.athome.activity.AtHomeFoundationBaseActivity$$ExternalSyntheticLambda3
            public final void onChanged(Object obj) {
                this.f$0.lambda$onCreate$2((Boolean) obj);
            }
        });
        this.atHomeFoundationBaseActivityViewModel.getUpdatedProfileData().observe(this, new Observer() { // from class: com.go.disney.disneycruise.athome.activity.AtHomeFoundationBaseActivity$$ExternalSyntheticLambda4
            public final void onChanged(Object obj) {
                this.f$0.lambda$onCreate$3((Boolean) obj);
            }
        });
        this.authenticationViewModel = (AuthenticationViewModel) ViewModelProviders.of(this, new AuthenticationViewModelFactory(navigator, this.profileConfiguration, this.atHomeAnalytics, this)).get(AuthenticationViewModel.class);
        ContentLoadingDialog contentLoadingDialog = new ContentLoadingDialog(this);
        this.contentLoadingDialog = contentLoadingDialog;
        contentLoadingDialog.setMessage(R$string.loading_ellipsis);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onCreate$0(Boolean bool) {
        if (this.networkConnectionHelper.isConnectedToShipNetwork()) {
            launchOnBoardExperience();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onCreate$1(Boolean bool) {
        if (bool.booleanValue()) {
            showLoader();
        } else {
            hideLoader();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onCreate$2(Boolean bool) {
        if (bool.booleanValue()) {
            showSignIn();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onCreate$3(Boolean bool) {
        if (bool.booleanValue()) {
            updateProfileUi();
        }
    }

    @Override // com.go.disney.disneycruise.app.navigation.DclBaseActivity
    protected void onStart() {
        super.onStart();
        if (!this.authenticationManager.isUserAuthenticated() || (this.atHomeFoundationBaseActivityViewModel.isLowTrust() && !this.networkConnectionHelper.isConnectedToAnyNetwork())) {
            this.athomeConfigPreference.setLowTrustModeState(true);
            this.authenticationManager.logout();
            IntentNavigationEntry.Builder builder = this.navigator.to(this.landingPageIntent);
            int i = com.disney.wdpro.R.anim.do_nothing;
            builder.withAnimations(new NavigationEntry.CustomAnimations(i, i)).addFlags(268468224).navigate();
        }
    }

    @Override // com.go.disney.disneycruise.app.navigation.DclBaseActivity
    protected void onResume() {
        super.onResume();
        this.bus.register(this);
        this.atHomeFoundationBaseActivityViewModel.onResume();
        if (this.signInInProgress) {
            if (this.signInScreenWasShown) {
                this.signInScreenWasShown = false;
                this.signInResultHandler.postDelayed(this.resolveSilentSignInRunnable, SIGN_IN_RESULT_GRACE_MS);
            }
        } else {
            performHighTrustCheck();
        }
        if (!this.authenticationManager.isUserAuthenticated() || (this.atHomeFoundationBaseActivityViewModel.isLowTrust() && !this.networkConnectionHelper.isConnectedToAnyNetwork())) {
            this.navigator.navigateTo(getCancelSignInNavigation());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void resolveSilentSignIn() {
        if (this.signInInProgress) {
            if (!this.authenticationManager.isUserAuthenticated() || this.atHomeFoundationBaseActivityViewModel.isLowTrust()) {
                logoutAndNavigateToSplashScreenActivity();
            } else {
                onAuthenticationSuccess();
            }
        }
    }

    public void performHighTrustCheck(Function0<Unit> method) {
        if (this.signInInProgress) {
            return;
        }
        this.atHomeFoundationBaseActivityViewModel.resetLoader();
        this.atHomeFoundationBaseActivityViewModel.performHighTrustCheck(method);
    }

    public void performHighTrustCheck() {
        if (this.signInInProgress) {
            return;
        }
        this.atHomeFoundationBaseActivityViewModel.performHighTrustCheck();
    }

    @Override // com.go.disney.disneycruise.app.navigation.DclBaseActivity
    protected void onPause() {
        super.onPause();
        this.bus.unregister(this);
        this.atHomeFoundationBaseActivityViewModel.onPause();
        this.signInResultHandler.removeCallbacks(this.resolveSilentSignInRunnable);
        if (this.signInInProgress) {
            this.signInScreenWasShown = true;
        }
    }

    protected void onDestroy() {
        super.onDestroy();
        this.atHomeAnalytics.setVoyageAttributes("N/A", "N/A");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.go.disney.disneycruise.athome.manager.AccountSettingListener
    public void navigateToMyAccount() {
        this.authenticationViewModel.navigateToAccountSettings(this);
    }

    public void avoidCheckHighTrust(boolean highTrustCheck) {
        this.atHomeFoundationBaseActivityViewModel.setAvoidHighTrustCheck(highTrustCheck);
    }

    public void cancelLoginCheckTask() {
        this.atHomeFoundationBaseActivityViewModel.cancelLoginCheckTask();
    }

    @Override // com.go.disney.disneycruise.app.navigation.DclFoundationBaseActivity, com.go.disney.disneycruise.app.navigation.DclBaseActivity
    public void addFragment(Fragment fragment, int containerId) {
        FragmentTransaction fragmentTransactionBeginTransaction = getSupportFragmentManager().beginTransaction();
        fragmentTransactionBeginTransaction.add(containerId, fragment);
        fragmentTransactionBeginTransaction.commit();
    }

    public void removeFragment(Fragment fragment) {
        FragmentTransaction fragmentTransactionBeginTransaction = getSupportFragmentManager().beginTransaction();
        fragmentTransactionBeginTransaction.remove(fragment);
        fragmentTransactionBeginTransaction.commitAllowingStateLoss();
    }

    public void replaceLottieFragment(Fragment fragment, int containerId, String tag) {
        if (tag == null) {
            tag = fragment.getClass().getSimpleName();
        }
        FragmentTransaction fragmentTransactionBeginTransaction = getSupportFragmentManager().beginTransaction();
        fragmentTransactionBeginTransaction.setCustomAnimations(R.anim.slide_in_from_right_fragment, R.anim.slide_out_to_left_fragment, R.anim.slide_in_from_left_fragment, R.anim.slide_out_to_right_fragment);
        fragmentTransactionBeginTransaction.replace(containerId, fragment, tag);
        fragmentTransactionBeginTransaction.addToBackStack(tag);
        fragmentTransactionBeginTransaction.commit();
    }

    public void replaceFragment(Fragment fragment, int containerId) {
        FragmentTransaction fragmentTransactionBeginTransaction = getSupportFragmentManager().beginTransaction();
        fragmentTransactionBeginTransaction.setCustomAnimations(com.disney.wdpro.R.anim.slide_in_from_right, com.disney.wdpro.R.anim.slide_out_to_left, com.disney.wdpro.R.anim.slide_in_from_left, com.disney.wdpro.R.anim.slide_out_to_right);
        fragmentTransactionBeginTransaction.replace(containerId, fragment, fragment.getClass().getSimpleName());
        fragmentTransactionBeginTransaction.addToBackStack((String) null);
        fragmentTransactionBeginTransaction.commit();
    }

    @Override // com.go.disney.disneycruise.app.navigation.DclBaseActivity
    public void replaceFragmentWithNoAnimation(Fragment fragment, int containerId) {
        FragmentTransaction fragmentTransactionBeginTransaction = getSupportFragmentManager().beginTransaction();
        fragmentTransactionBeginTransaction.replace(containerId, fragment, fragment.getClass().getSimpleName());
        fragmentTransactionBeginTransaction.addToBackStack((String) null);
        fragmentTransactionBeginTransaction.commit();
    }

    public void replaceFragment(Fragment fragment, int containerId, String tag) {
        if (tag == null) {
            tag = fragment.getClass().getSimpleName();
        }
        FragmentTransaction fragmentTransactionBeginTransaction = getSupportFragmentManager().beginTransaction();
        fragmentTransactionBeginTransaction.setCustomAnimations(com.disney.wdpro.R.anim.slide_in_from_right, com.disney.wdpro.R.anim.slide_out_to_left, com.disney.wdpro.R.anim.slide_in_from_left, com.disney.wdpro.R.anim.slide_out_to_right);
        fragmentTransactionBeginTransaction.replace(containerId, fragment, tag);
        fragmentTransactionBeginTransaction.addToBackStack(tag);
        fragmentTransactionBeginTransaction.commit();
    }

    public void replaceFragmentWithFade(Fragment fragment, int containerId, String tag) {
        if (tag == null) {
            tag = fragment.getClass().getSimpleName();
        }
        FragmentTransaction fragmentTransactionBeginTransaction = getSupportFragmentManager().beginTransaction();
        int i = R.anim.gje_fade_in_fragment;
        int i2 = R.anim.gje_fade_out_fragment;
        fragmentTransactionBeginTransaction.setCustomAnimations(i, i2, i, i2);
        fragmentTransactionBeginTransaction.replace(containerId, fragment, tag);
        fragmentTransactionBeginTransaction.addToBackStack(tag);
        fragmentTransactionBeginTransaction.commit();
    }

    @Override // com.go.disney.disneycruise.app.navigation.DclBaseActivity
    public void onBackPressed() {
        hideErrorBannerIfNeeded();
        super.onBackPressed();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void showErrorBanner(View view, String message, String title, boolean shouldHideErrorBanner) {
        if (message == null || title == null) {
            return;
        }
        finishActivity = false;
        this.shouldHideErrorBanner = shouldHideErrorBanner;
        BannerHelper bannerHelper = this.bannerHelper;
        Boolean bool = Boolean.FALSE;
        bannerHelper.showServiceErrorBanner((Activity) this, (CharSequence) message, (CharSequence) title, bool, bool, (ErrorBanner.OnInteractionListener) this, Boolean.TRUE, (Map<String, ? extends Object>) null, (Exception) null, (Fragment) null, new ReportPrefs(false, null));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void showErrorBanner(String message, String title) {
        if (message == null || title == null) {
            return;
        }
        finishActivity = true;
        BannerHelper bannerHelper = this.bannerHelper;
        Boolean bool = Boolean.FALSE;
        bannerHelper.showServiceErrorBanner(this, message, title, bool, bool, this, Boolean.TRUE, null, null, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void showErrorBanner(String message, String title, String screenDetailedName, boolean shouldHideErrorBanner, String url) {
        if (message == null || title == null) {
            return;
        }
        HashMap map = new HashMap();
        map.put(WebConstants.SCREEN_DETAILED_NAME, screenDetailedName);
        finishActivity = false;
        this.shouldHideErrorBanner = shouldHideErrorBanner;
        BannerHelper bannerHelper = this.bannerHelper;
        Boolean bool = Boolean.FALSE;
        bannerHelper.showServiceErrorBanner((Activity) this, (CharSequence) message, (CharSequence) title, bool, bool, (ErrorBanner.OnInteractionListener) this, Boolean.TRUE, (Map<String, ? extends Object>) map, (Exception) null, (Fragment) null, new ReportPrefs(false, url));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void showGeneralServiceErrorBanner(boolean shouldHideErrorBanner) {
        finishActivity = false;
        this.shouldHideErrorBanner = shouldHideErrorBanner;
        this.bannerHelper.showGeneralServiceErrorBanner(this, this, null, null, null);
    }

    public void hideErrorBanner() {
        BannerHelper bannerHelper = this.bannerHelper;
        if (bannerHelper != null) {
            bannerHelper.hideCurrentErrorBanner();
        }
        if (this.shouldHideErrorBanner) {
            this.shouldHideErrorBanner = false;
        }
    }

    protected void hideErrorBannerIfNeeded() {
        if (this.shouldHideErrorBanner) {
            hideErrorBanner();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.go.disney.disneycruise.widget.ErrorBanner.OnInteractionListener
    public void onErrorBannerDismiss() {
        if ((!isFinishing() || !isDestroyed()) && finishActivity) {
            finish();
        }
        if (this.shouldHideErrorBanner) {
            this.shouldHideErrorBanner = false;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void showSignIn() {
        if (this.signInInProgress) {
            this.atHomeFoundationBaseActivityViewModel.resetLoader();
            hideLoader();
            return;
        }
        this.signInInProgress = true;
        hideErrorBanner();
        this.athomeConfigPreference.setLowTrustModeState(true);
        this.apiHeaderProvider.deleteConversationID();
        this.authenticationViewModel.navigateToLogin(this);
    }

    public void showLoader() {
        this.contentLoadingDialog.show();
    }

    public void hideLoader() {
        this.contentLoadingDialog.dismiss();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public NavigationEntry getCancelSignInNavigation() {
        return new LoginCancelPlugin().getSignInCancelNavigationEntry(this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void launchOnBoardExperience() {
        this.atHomeFoundationBaseActivityViewModel.cancelLoginCheckTask();
        if (getApplication() instanceof OneTrustEmbarkInitializerProvider) {
            ((OneTrustEmbarkInitializerProvider) getApplication()).provideOneTrustEmbarkInitializer().initOnEmbarkToOnboard();
        }
        ViewUtils.INSTANCE.launchOnBoardExperience(this, this.apiHeaderProvider, this.onBoardExperienceIntent);
    }

    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super/*androidx.fragment.app.FragmentActivity*/.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 234) {
            if (resultCode == -3) {
                UserReservations.getInstance().onDataChanged();
            }
        } else {
            if (resultCode != -1 || requestCode == 11) {
                return;
            }
            UserReservations.getInstance().onDataChanged();
        }
    }

    @Override // com.go.disney.disneycruise.app.navigation.DclFoundationBaseActivity
    protected int getContentViewResId() {
        return super.getContentViewResId();
    }

    @Override // com.go.disney.disneycruise.app.navigation.DclFoundationBaseActivity
    protected int getMenuResId() {
        return super.getMenuResId();
    }

    private void updateProfileUi() {
        Fragment fragmentCurrentFragment = currentFragment();
        if (fragmentCurrentFragment instanceof AtHomeBaseFragment) {
            ((AtHomeBaseFragment) fragmentCurrentFragment).updateProfileUi();
        }
    }

    private Fragment currentFragment() {
        return getSupportFragmentManager().findFragmentById(R.id.fragment_container);
    }

    @Override // com.go.disney.disneycruise.athome.viewmodel.AuthenticationViewModel.AuthenticationCallback
    public boolean onAuthenticationSuccess() {
        this.signInInProgress = false;
        cancelSilentSignInResolution();
        this.atHomeFoundationBaseActivityViewModel.cancelLoginCheckTask();
        this.atHomeFoundationBaseActivityViewModel.resetLoader();
        hideLoader();
        if (this.authenticationManager.isUserAuthenticated()) {
            this.athomeConfigPreference.setLowTrustModeState(false);
            UserReservations.getInstance().onDataChanged();
            return true;
        }
        this.navigator.navigateTo(getCancelSignInNavigation());
        return true;
    }

    @Override // com.go.disney.disneycruise.athome.viewmodel.AuthenticationViewModel.AuthenticationCallback
    public boolean onAuthenticationError(boolean creatingAccount) {
        this.signInInProgress = false;
        cancelPendingSignIn();
        if (!this.authenticationManager.isUserAuthenticated() || this.atHomeFoundationBaseActivityViewModel.isLowTrust()) {
            return logoutAndNavigateToSplashScreenActivity();
        }
        return onAuthenticationSuccess();
    }

    @Override // com.go.disney.disneycruise.athome.viewmodel.AuthenticationViewModel.AuthenticationCallback
    public boolean onAuthenticationCancel() {
        return logoutAndNavigateToSplashScreenActivity();
    }

    private boolean logoutAndNavigateToSplashScreenActivity() {
        this.signInInProgress = true;
        cancelPendingSignIn();
        this.navigator.navigateTo(getCancelSignInNavigation());
        return true;
    }

    private void cancelPendingSignIn() {
        cancelSilentSignInResolution();
        this.atHomeFoundationBaseActivityViewModel.cancelLoginCheckTask();
        this.atHomeFoundationBaseActivityViewModel.resetLoader();
        hideLoader();
    }

    private void cancelSilentSignInResolution() {
        this.signInScreenWasShown = false;
        this.signInResultHandler.removeCallbacks(this.resolveSilentSignInRunnable);
    }
}
