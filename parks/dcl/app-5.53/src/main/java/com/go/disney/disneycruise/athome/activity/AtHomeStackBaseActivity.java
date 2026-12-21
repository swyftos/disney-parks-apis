package com.go.disney.disneycruise.athome.activity;

import android.content.ComponentCallbacks2;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.ViewModelProviders;
import com.disney.wdpro.aligator.NavigationEntry;
import com.disney.wdpro.aligator.Navigator;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.profile_ui.ProfileConfiguration;
import com.disney.wdpro.profile_ui.manager.ProfileManager;
import com.go.disney.disneycruise.R$string;
import com.go.disney.disneycruise.app.DclActivity;
import com.go.disney.disneycruise.app.navigation.viewmodels.ShipNetworkViewModel;
import com.go.disney.disneycruise.athome.AtHomeComponentProvider;
import com.go.disney.disneycruise.athome.R;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.athome.fragment.AtHomeBaseFragment;
import com.go.disney.disneycruise.athome.model.TokenValidationResponse;
import com.go.disney.disneycruise.athome.presenter.LoginCancelPlugin;
import com.go.disney.disneycruise.athome.profile.AtHomeNavigationListener;
import com.go.disney.disneycruise.athome.utils.AtHomeAnalytics;
import com.go.disney.disneycruise.athome.utils.UserReservations;
import com.go.disney.disneycruise.athome.utils.ViewUtils;
import com.go.disney.disneycruise.athome.vendomatic.AtHomeConfigPreference;
import com.go.disney.disneycruise.athome.viewmodel.AtHomeStackBaseActivityViewModel;
import com.go.disney.disneycruise.athome.viewmodel.AtHomeStackBaseActivityViewModelFactory;
import com.go.disney.disneycruise.athome.viewmodel.AuthenticationViewModel;
import com.go.disney.disneycruise.athome.viewmodel.AuthenticationViewModelFactory;
import com.go.disney.disneycruise.di.DclCommonsComponent;
import com.go.disney.disneycruise.di.DclCommonsComponentProvider;
import com.go.disney.disneycruise.network.NetworkConnectionHelper;
import com.go.disney.disneycruise.util.ApiHeaderProvider;
import com.go.disney.disneycruise.util.BannerHelper;
import com.go.disney.disneycruise.util.OneTrustEmbarkInitializer;
import com.go.disney.disneycruise.util.OneTrustEmbarkInitializerProvider;
import com.go.disney.disneycruise.util.ShipConnectivityLiveData;
import com.go.disney.disneycruise.widget.ContentLoadingDialog;
import com.go.disney.disneycruise.widget.ErrorBanner;
import com.squareup.otto.StickyEventBus;
import javax.inject.Inject;
import javax.inject.Named;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmField;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AtHomeStackBaseActivity.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000Ø\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0017\u0018\u0000 ¤\u00012\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004:\u0002¤\u0001B\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\b\u0010\u0006J\u000f\u0010\t\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\t\u0010\u0006J\u000f\u0010\n\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\n\u0010\u0006J\u0011\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0002¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u000e\u0010\u0006J\u000f\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0019\u0010\u0014\u001a\u00020\u00072\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0014¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0007H\u0014¢\u0006\u0004\b\u0016\u0010\u0006J\u000f\u0010\u0017\u001a\u00020\u0007H\u0014¢\u0006\u0004\b\u0017\u0010\u0006J\u000f\u0010\u0018\u001a\u00020\u0007H\u0014¢\u0006\u0004\b\u0018\u0010\u0006J\r\u0010\u0019\u001a\u00020\u0007¢\u0006\u0004\b\u0019\u0010\u0006J!\u0010\u001d\u001a\u00020\u00072\b\u0010\u001b\u001a\u0004\u0018\u00010\u001a2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001a¢\u0006\u0004\b\u001d\u0010\u001eJ\r\u0010\u001f\u001a\u00020\u0007¢\u0006\u0004\b\u001f\u0010\u0006J\r\u0010 \u001a\u00020\u0007¢\u0006\u0004\b \u0010\u0006J\u000f\u0010!\u001a\u00020\u0007H\u0016¢\u0006\u0004\b!\u0010\u0006J\u000f\u0010\"\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\"\u0010\u0006J\r\u0010#\u001a\u00020\u0007¢\u0006\u0004\b#\u0010\u0006J\u000f\u0010$\u001a\u00020\u0007H\u0014¢\u0006\u0004\b$\u0010\u0006J\u000f\u0010%\u001a\u00020\u0007H\u0014¢\u0006\u0004\b%\u0010\u0006J\u0013\u0010'\u001a\u0006\u0012\u0002\b\u00030&H\u0016¢\u0006\u0004\b'\u0010(J\u000f\u0010)\u001a\u00020\u000fH\u0016¢\u0006\u0004\b)\u0010\u0011J\u0017\u0010+\u001a\u00020\u000f2\u0006\u0010*\u001a\u00020\u000fH\u0016¢\u0006\u0004\b+\u0010,J\u000f\u0010-\u001a\u00020\u000fH\u0016¢\u0006\u0004\b-\u0010\u0011R\"\u0010/\u001a\u00020.8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b/\u00100\u001a\u0004\b1\u00102\"\u0004\b3\u00104R\"\u00106\u001a\u0002058\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b6\u00107\u001a\u0004\b8\u00109\"\u0004\b:\u0010;R\"\u0010=\u001a\u00020<8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b=\u0010>\u001a\u0004\b?\u0010@\"\u0004\bA\u0010BR\"\u0010D\u001a\u00020C8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bD\u0010E\u001a\u0004\bF\u0010G\"\u0004\bH\u0010IR\"\u0010K\u001a\u00020J8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bK\u0010L\u001a\u0004\bM\u0010N\"\u0004\bO\u0010PR\"\u0010R\u001a\u00020Q8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bR\u0010S\u001a\u0004\bT\u0010U\"\u0004\bV\u0010WR\"\u0010Y\u001a\u00020X8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bY\u0010Z\u001a\u0004\b[\u0010\\\"\u0004\b]\u0010^R(\u0010`\u001a\u00020_8\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0004\b`\u0010a\u0012\u0004\bf\u0010\u0006\u001a\u0004\bb\u0010c\"\u0004\bd\u0010eR(\u0010g\u001a\u00020_8\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0004\bg\u0010a\u0012\u0004\bj\u0010\u0006\u001a\u0004\bh\u0010c\"\u0004\bi\u0010eR\"\u0010l\u001a\u00020k8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bl\u0010m\u001a\u0004\bn\u0010o\"\u0004\bp\u0010qR$\u0010s\u001a\u0004\u0018\u00010r8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bs\u0010t\u001a\u0004\bu\u0010v\"\u0004\bw\u0010xR\u0018\u0010z\u001a\u0004\u0018\u00010y8\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\bz\u0010{R%\u0010}\u001a\u00020|8\u0006@\u0006X\u0087.¢\u0006\u0015\n\u0004\b}\u0010~\u001a\u0005\b\u007f\u0010\u0080\u0001\"\u0006\b\u0081\u0001\u0010\u0082\u0001R\u001c\u0010\u0084\u0001\u001a\u0005\u0018\u00010\u0083\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0084\u0001\u0010\u0085\u0001R*\u0010\u0087\u0001\u001a\u00030\u0086\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b\u0087\u0001\u0010\u0088\u0001\u001a\u0006\b\u0089\u0001\u0010\u008a\u0001\"\u0006\b\u008b\u0001\u0010\u008c\u0001R*\u0010\u008e\u0001\u001a\u00030\u008d\u00018\u0006@\u0006X\u0086.¢\u0006\u0018\n\u0006\b\u008e\u0001\u0010\u008f\u0001\u001a\u0006\b\u0090\u0001\u0010\u0091\u0001\"\u0006\b\u0092\u0001\u0010\u0093\u0001R*\u0010\u0095\u0001\u001a\u00030\u0094\u00018\u0006@\u0006X\u0086.¢\u0006\u0018\n\u0006\b\u0095\u0001\u0010\u0096\u0001\u001a\u0006\b\u0097\u0001\u0010\u0098\u0001\"\u0006\b\u0099\u0001\u0010\u009a\u0001R\u0019\u0010\u009b\u0001\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u009b\u0001\u0010\u009c\u0001R\u0019\u0010\u009d\u0001\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u009d\u0001\u0010\u009c\u0001R\u0018\u0010\u009f\u0001\u001a\u00030\u009e\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u009f\u0001\u0010 \u0001R\u0018\u0010¢\u0001\u001a\u00030¡\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¢\u0001\u0010£\u0001¨\u0006¥\u0001"}, d2 = {"Lcom/go/disney/disneycruise/athome/activity/AtHomeStackBaseActivity;", "Lcom/go/disney/disneycruise/app/DclActivity;", "Lcom/go/disney/disneycruise/widget/ErrorBanner$OnInteractionListener;", "", "Lcom/go/disney/disneycruise/athome/viewmodel/AuthenticationViewModel$AuthenticationCallback;", "<init>", "()V", "", "resolveSilentSignIn", "cancelSilentSignInResolution", "updateProfileUi", "Landroidx/fragment/app/Fragment;", "currentFragment", "()Landroidx/fragment/app/Fragment;", "launchOnBoardExperience", "", "logoutAndNavigateToSplashScreenActivity", "()Z", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "onStart", "onResume", "onPause", "cancelLoginCheckTask", "", "message", "title", "showErrorBanner", "(Ljava/lang/String;Ljava/lang/String;)V", "showGeneralServiceErrorBanner", "hideErrorBanner", "onErrorBannerRetry", "onErrorBannerDismiss", "showSignIn", "showLoader", "hideLoader", "Lcom/disney/wdpro/aligator/NavigationEntry;", "getCancelSignInNavigation", "()Lcom/disney/wdpro/aligator/NavigationEntry;", "onAuthenticationSuccess", "creatingAccount", "onAuthenticationError", "(Z)Z", "onAuthenticationCancel", "Lcom/squareup/otto/StickyEventBus;", "bus", "Lcom/squareup/otto/StickyEventBus;", "getBus", "()Lcom/squareup/otto/StickyEventBus;", "setBus", "(Lcom/squareup/otto/StickyEventBus;)V", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "authenticationManager", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "getAuthenticationManager", "()Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "setAuthenticationManager", "(Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;)V", "Lcom/go/disney/disneycruise/util/ShipConnectivityLiveData;", "shipConnectivityLiveData", "Lcom/go/disney/disneycruise/util/ShipConnectivityLiveData;", "getShipConnectivityLiveData", "()Lcom/go/disney/disneycruise/util/ShipConnectivityLiveData;", "setShipConnectivityLiveData", "(Lcom/go/disney/disneycruise/util/ShipConnectivityLiveData;)V", "Lcom/go/disney/disneycruise/athome/utils/AtHomeAnalytics;", "atHomeAnalytics", "Lcom/go/disney/disneycruise/athome/utils/AtHomeAnalytics;", "getAtHomeAnalytics", "()Lcom/go/disney/disneycruise/athome/utils/AtHomeAnalytics;", "setAtHomeAnalytics", "(Lcom/go/disney/disneycruise/athome/utils/AtHomeAnalytics;)V", "Lcom/go/disney/disneycruise/util/ApiHeaderProvider;", "apiHeaderProvider", "Lcom/go/disney/disneycruise/util/ApiHeaderProvider;", "getApiHeaderProvider", "()Lcom/go/disney/disneycruise/util/ApiHeaderProvider;", "setApiHeaderProvider", "(Lcom/go/disney/disneycruise/util/ApiHeaderProvider;)V", "Lcom/go/disney/disneycruise/athome/vendomatic/AtHomeConfigPreference;", "atHomeConfigPreference", "Lcom/go/disney/disneycruise/athome/vendomatic/AtHomeConfigPreference;", "getAtHomeConfigPreference", "()Lcom/go/disney/disneycruise/athome/vendomatic/AtHomeConfigPreference;", "setAtHomeConfigPreference", "(Lcom/go/disney/disneycruise/athome/vendomatic/AtHomeConfigPreference;)V", "Lcom/go/disney/disneycruise/athome/profile/AtHomeNavigationListener;", "atHomeNavigationListener", "Lcom/go/disney/disneycruise/athome/profile/AtHomeNavigationListener;", "getAtHomeNavigationListener", "()Lcom/go/disney/disneycruise/athome/profile/AtHomeNavigationListener;", "setAtHomeNavigationListener", "(Lcom/go/disney/disneycruise/athome/profile/AtHomeNavigationListener;)V", "Landroid/content/Intent;", "landingPageIntent", "Landroid/content/Intent;", "getLandingPageIntent", "()Landroid/content/Intent;", "setLandingPageIntent", "(Landroid/content/Intent;)V", "getLandingPageIntent$annotations", "onBoardExperienceIntent", "getOnBoardExperienceIntent", "setOnBoardExperienceIntent", "getOnBoardExperienceIntent$annotations", "Lcom/disney/wdpro/profile_ui/manager/ProfileManager;", "profileManager", "Lcom/disney/wdpro/profile_ui/manager/ProfileManager;", "getProfileManager", "()Lcom/disney/wdpro/profile_ui/manager/ProfileManager;", "setProfileManager", "(Lcom/disney/wdpro/profile_ui/manager/ProfileManager;)V", "Lcom/go/disney/disneycruise/app/navigation/viewmodels/ShipNetworkViewModel;", "shipNetworkViewModel", "Lcom/go/disney/disneycruise/app/navigation/viewmodels/ShipNetworkViewModel;", "getShipNetworkViewModel", "()Lcom/go/disney/disneycruise/app/navigation/viewmodels/ShipNetworkViewModel;", "setShipNetworkViewModel", "(Lcom/go/disney/disneycruise/app/navigation/viewmodels/ShipNetworkViewModel;)V", "Lcom/go/disney/disneycruise/athome/model/TokenValidationResponse;", "response", "Lcom/go/disney/disneycruise/athome/model/TokenValidationResponse;", "Lcom/disney/wdpro/profile_ui/ProfileConfiguration;", "profileConfiguration", "Lcom/disney/wdpro/profile_ui/ProfileConfiguration;", "getProfileConfiguration", "()Lcom/disney/wdpro/profile_ui/ProfileConfiguration;", "setProfileConfiguration", "(Lcom/disney/wdpro/profile_ui/ProfileConfiguration;)V", "Lcom/go/disney/disneycruise/widget/ContentLoadingDialog;", "contentLoadingDialog", "Lcom/go/disney/disneycruise/widget/ContentLoadingDialog;", "Lcom/go/disney/disneycruise/athome/viewmodel/AtHomeStackBaseActivityViewModelFactory;", "viewModelFactory", "Lcom/go/disney/disneycruise/athome/viewmodel/AtHomeStackBaseActivityViewModelFactory;", "getViewModelFactory", "()Lcom/go/disney/disneycruise/athome/viewmodel/AtHomeStackBaseActivityViewModelFactory;", "setViewModelFactory", "(Lcom/go/disney/disneycruise/athome/viewmodel/AtHomeStackBaseActivityViewModelFactory;)V", "Lcom/go/disney/disneycruise/athome/viewmodel/AtHomeStackBaseActivityViewModel;", "atHomeStackBaseActivityViewModel", "Lcom/go/disney/disneycruise/athome/viewmodel/AtHomeStackBaseActivityViewModel;", "getAtHomeStackBaseActivityViewModel", "()Lcom/go/disney/disneycruise/athome/viewmodel/AtHomeStackBaseActivityViewModel;", "setAtHomeStackBaseActivityViewModel", "(Lcom/go/disney/disneycruise/athome/viewmodel/AtHomeStackBaseActivityViewModel;)V", "Lcom/go/disney/disneycruise/athome/viewmodel/AuthenticationViewModel;", "authenticationViewModel", "Lcom/go/disney/disneycruise/athome/viewmodel/AuthenticationViewModel;", "getAuthenticationViewModel", "()Lcom/go/disney/disneycruise/athome/viewmodel/AuthenticationViewModel;", "setAuthenticationViewModel", "(Lcom/go/disney/disneycruise/athome/viewmodel/AuthenticationViewModel;)V", "signInInProgress", "Z", "signInScreenWasShown", "Landroid/os/Handler;", "signInResultHandler", "Landroid/os/Handler;", "Ljava/lang/Runnable;", "resolveSilentSignInRunnable", "Ljava/lang/Runnable;", "Companion", "dcl-athome_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public class AtHomeStackBaseActivity extends DclActivity implements ErrorBanner.OnInteractionListener, AuthenticationViewModel.AuthenticationCallback {
    private static final long SIGN_IN_RESULT_GRACE_MS = 750;

    @Inject
    public ApiHeaderProvider apiHeaderProvider;

    @Inject
    public AtHomeAnalytics atHomeAnalytics;

    @Inject
    public AtHomeConfigPreference atHomeConfigPreference;

    @Inject
    public AtHomeNavigationListener atHomeNavigationListener;
    public AtHomeStackBaseActivityViewModel atHomeStackBaseActivityViewModel;

    @Inject
    public AuthenticationManager authenticationManager;
    public AuthenticationViewModel authenticationViewModel;

    @Inject
    public StickyEventBus bus;
    private ContentLoadingDialog contentLoadingDialog;

    @Inject
    public Intent landingPageIntent;

    @Inject
    public Intent onBoardExperienceIntent;

    @Inject
    public ProfileConfiguration profileConfiguration;

    @Inject
    public ProfileManager profileManager;

    @JvmField
    public TokenValidationResponse response;

    @Inject
    public ShipConnectivityLiveData shipConnectivityLiveData;
    private ShipNetworkViewModel shipNetworkViewModel;
    private boolean signInInProgress;
    private boolean signInScreenWasShown;

    @Inject
    public AtHomeStackBaseActivityViewModelFactory viewModelFactory;
    public static final int $stable = 8;
    private final Handler signInResultHandler = new Handler(Looper.getMainLooper());
    private final Runnable resolveSilentSignInRunnable = new Runnable() { // from class: com.go.disney.disneycruise.athome.activity.AtHomeStackBaseActivity$$ExternalSyntheticLambda0
        @Override // java.lang.Runnable
        public final void run() {
            this.f$0.resolveSilentSignIn();
        }
    };

    @Named("LandingPageIntent")
    public static /* synthetic */ void getLandingPageIntent$annotations() {
    }

    @Named("OnboardExperienceIntent")
    public static /* synthetic */ void getOnBoardExperienceIntent$annotations() {
    }

    public /* bridge */ /* synthetic */ void navigate(String str) {
        super.navigate(str);
    }

    public void onErrorBannerDismiss() {
    }

    @Override // com.go.disney.disneycruise.widget.ErrorBanner.OnInteractionListener
    public void onErrorBannerRetry() {
    }

    public final StickyEventBus getBus() {
        StickyEventBus stickyEventBus = this.bus;
        if (stickyEventBus != null) {
            return stickyEventBus;
        }
        Intrinsics.throwUninitializedPropertyAccessException("bus");
        return null;
    }

    public final void setBus(StickyEventBus stickyEventBus) {
        Intrinsics.checkNotNullParameter(stickyEventBus, "<set-?>");
        this.bus = stickyEventBus;
    }

    public final AuthenticationManager getAuthenticationManager() {
        AuthenticationManager authenticationManager = this.authenticationManager;
        if (authenticationManager != null) {
            return authenticationManager;
        }
        Intrinsics.throwUninitializedPropertyAccessException("authenticationManager");
        return null;
    }

    public final void setAuthenticationManager(AuthenticationManager authenticationManager) {
        Intrinsics.checkNotNullParameter(authenticationManager, "<set-?>");
        this.authenticationManager = authenticationManager;
    }

    public final ShipConnectivityLiveData getShipConnectivityLiveData() {
        ShipConnectivityLiveData shipConnectivityLiveData = this.shipConnectivityLiveData;
        if (shipConnectivityLiveData != null) {
            return shipConnectivityLiveData;
        }
        Intrinsics.throwUninitializedPropertyAccessException("shipConnectivityLiveData");
        return null;
    }

    public final void setShipConnectivityLiveData(ShipConnectivityLiveData shipConnectivityLiveData) {
        Intrinsics.checkNotNullParameter(shipConnectivityLiveData, "<set-?>");
        this.shipConnectivityLiveData = shipConnectivityLiveData;
    }

    public final AtHomeAnalytics getAtHomeAnalytics() {
        AtHomeAnalytics atHomeAnalytics = this.atHomeAnalytics;
        if (atHomeAnalytics != null) {
            return atHomeAnalytics;
        }
        Intrinsics.throwUninitializedPropertyAccessException("atHomeAnalytics");
        return null;
    }

    public final void setAtHomeAnalytics(AtHomeAnalytics atHomeAnalytics) {
        Intrinsics.checkNotNullParameter(atHomeAnalytics, "<set-?>");
        this.atHomeAnalytics = atHomeAnalytics;
    }

    public final ApiHeaderProvider getApiHeaderProvider() {
        ApiHeaderProvider apiHeaderProvider = this.apiHeaderProvider;
        if (apiHeaderProvider != null) {
            return apiHeaderProvider;
        }
        Intrinsics.throwUninitializedPropertyAccessException("apiHeaderProvider");
        return null;
    }

    public final void setApiHeaderProvider(ApiHeaderProvider apiHeaderProvider) {
        Intrinsics.checkNotNullParameter(apiHeaderProvider, "<set-?>");
        this.apiHeaderProvider = apiHeaderProvider;
    }

    public final AtHomeConfigPreference getAtHomeConfigPreference() {
        AtHomeConfigPreference atHomeConfigPreference = this.atHomeConfigPreference;
        if (atHomeConfigPreference != null) {
            return atHomeConfigPreference;
        }
        Intrinsics.throwUninitializedPropertyAccessException("atHomeConfigPreference");
        return null;
    }

    public final void setAtHomeConfigPreference(AtHomeConfigPreference atHomeConfigPreference) {
        Intrinsics.checkNotNullParameter(atHomeConfigPreference, "<set-?>");
        this.atHomeConfigPreference = atHomeConfigPreference;
    }

    public final AtHomeNavigationListener getAtHomeNavigationListener() {
        AtHomeNavigationListener atHomeNavigationListener = this.atHomeNavigationListener;
        if (atHomeNavigationListener != null) {
            return atHomeNavigationListener;
        }
        Intrinsics.throwUninitializedPropertyAccessException("atHomeNavigationListener");
        return null;
    }

    public final void setAtHomeNavigationListener(AtHomeNavigationListener atHomeNavigationListener) {
        Intrinsics.checkNotNullParameter(atHomeNavigationListener, "<set-?>");
        this.atHomeNavigationListener = atHomeNavigationListener;
    }

    public final Intent getLandingPageIntent() {
        Intent intent = this.landingPageIntent;
        if (intent != null) {
            return intent;
        }
        Intrinsics.throwUninitializedPropertyAccessException("landingPageIntent");
        return null;
    }

    public final void setLandingPageIntent(Intent intent) {
        Intrinsics.checkNotNullParameter(intent, "<set-?>");
        this.landingPageIntent = intent;
    }

    public final Intent getOnBoardExperienceIntent() {
        Intent intent = this.onBoardExperienceIntent;
        if (intent != null) {
            return intent;
        }
        Intrinsics.throwUninitializedPropertyAccessException("onBoardExperienceIntent");
        return null;
    }

    public final void setOnBoardExperienceIntent(Intent intent) {
        Intrinsics.checkNotNullParameter(intent, "<set-?>");
        this.onBoardExperienceIntent = intent;
    }

    public final ProfileManager getProfileManager() {
        ProfileManager profileManager = this.profileManager;
        if (profileManager != null) {
            return profileManager;
        }
        Intrinsics.throwUninitializedPropertyAccessException("profileManager");
        return null;
    }

    public final void setProfileManager(ProfileManager profileManager) {
        Intrinsics.checkNotNullParameter(profileManager, "<set-?>");
        this.profileManager = profileManager;
    }

    public final ShipNetworkViewModel getShipNetworkViewModel() {
        return this.shipNetworkViewModel;
    }

    public final void setShipNetworkViewModel(ShipNetworkViewModel shipNetworkViewModel) {
        this.shipNetworkViewModel = shipNetworkViewModel;
    }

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

    public final AtHomeStackBaseActivityViewModelFactory getViewModelFactory() {
        AtHomeStackBaseActivityViewModelFactory atHomeStackBaseActivityViewModelFactory = this.viewModelFactory;
        if (atHomeStackBaseActivityViewModelFactory != null) {
            return atHomeStackBaseActivityViewModelFactory;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModelFactory");
        return null;
    }

    public final void setViewModelFactory(AtHomeStackBaseActivityViewModelFactory atHomeStackBaseActivityViewModelFactory) {
        Intrinsics.checkNotNullParameter(atHomeStackBaseActivityViewModelFactory, "<set-?>");
        this.viewModelFactory = atHomeStackBaseActivityViewModelFactory;
    }

    public final AtHomeStackBaseActivityViewModel getAtHomeStackBaseActivityViewModel() {
        AtHomeStackBaseActivityViewModel atHomeStackBaseActivityViewModel = this.atHomeStackBaseActivityViewModel;
        if (atHomeStackBaseActivityViewModel != null) {
            return atHomeStackBaseActivityViewModel;
        }
        Intrinsics.throwUninitializedPropertyAccessException("atHomeStackBaseActivityViewModel");
        return null;
    }

    public final void setAtHomeStackBaseActivityViewModel(AtHomeStackBaseActivityViewModel atHomeStackBaseActivityViewModel) {
        Intrinsics.checkNotNullParameter(atHomeStackBaseActivityViewModel, "<set-?>");
        this.atHomeStackBaseActivityViewModel = atHomeStackBaseActivityViewModel;
    }

    public final AuthenticationViewModel getAuthenticationViewModel() {
        AuthenticationViewModel authenticationViewModel = this.authenticationViewModel;
        if (authenticationViewModel != null) {
            return authenticationViewModel;
        }
        Intrinsics.throwUninitializedPropertyAccessException("authenticationViewModel");
        return null;
    }

    public final void setAuthenticationViewModel(AuthenticationViewModel authenticationViewModel) {
        Intrinsics.checkNotNullParameter(authenticationViewModel, "<set-?>");
        this.authenticationViewModel = authenticationViewModel;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.go.disney.disneycruise.app.DclActivity, com.go.disney.disneycruise.app.navigation.DclBaseActivity
    protected void onCreate(Bundle savedInstanceState) {
        LiveData<Boolean> shipNetworkObserver;
        OneTrustEmbarkInitializer oneTrustEmbarkInitializerProvideOneTrustEmbarkInitializer;
        super.onCreate(savedInstanceState);
        ComponentCallbacks2 application = getApplication();
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.go.disney.disneycruise.athome.AtHomeComponentProvider");
        ((AtHomeComponentProvider) application).getAtHomeComponent().inject(this);
        ComponentCallbacks2 application2 = getApplication();
        OneTrustEmbarkInitializerProvider oneTrustEmbarkInitializerProvider = application2 instanceof OneTrustEmbarkInitializerProvider ? (OneTrustEmbarkInitializerProvider) application2 : null;
        if (oneTrustEmbarkInitializerProvider != null && (oneTrustEmbarkInitializerProvideOneTrustEmbarkInitializer = oneTrustEmbarkInitializerProvider.provideOneTrustEmbarkInitializer()) != null) {
            oneTrustEmbarkInitializerProvideOneTrustEmbarkInitializer.onAtHomeExperienceStarted();
        }
        setAtHomeStackBaseActivityViewModel((AtHomeStackBaseActivityViewModel) ViewModelProviders.of(this, getViewModelFactory()).get(AtHomeStackBaseActivityViewModel.class));
        Navigator navigator = new Navigator(this, savedInstanceState, R.id.fragment_container, getAtHomeNavigationListener());
        ComponentCallbacks2 application3 = getApplication();
        Intrinsics.checkNotNull(application3, "null cannot be cast to non-null type com.go.disney.disneycruise.di.DclCommonsComponentProvider");
        DclCommonsComponent dclCommonsComponent = ((DclCommonsComponentProvider) application3).getDclCommonsComponent();
        this.shipNetworkViewModel = ShipNetworkViewModel.INSTANCE.getInstance(this);
        final NetworkConnectionHelper networkConnectionHelperProvideNetworkConnectionHelper = dclCommonsComponent.provideNetworkConnectionHelper();
        ShipNetworkViewModel shipNetworkViewModel = this.shipNetworkViewModel;
        if (shipNetworkViewModel != null && (shipNetworkObserver = shipNetworkViewModel.getShipNetworkObserver()) != null) {
            shipNetworkObserver.observe(this, new AtHomeStackBaseActivity$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.go.disney.disneycruise.athome.activity.AtHomeStackBaseActivity$$ExternalSyntheticLambda1
                public final Object invoke(Object obj) {
                    return AtHomeStackBaseActivity.onCreate$lambda$1(networkConnectionHelperProvideNetworkConnectionHelper, this, (Boolean) obj);
                }
            }));
        }
        hideErrorBanner();
        getAtHomeStackBaseActivityViewModel().getShowLoader().observe(this, new AtHomeStackBaseActivity$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.go.disney.disneycruise.athome.activity.AtHomeStackBaseActivity$$ExternalSyntheticLambda2
            public final Object invoke(Object obj) {
                return AtHomeStackBaseActivity.onCreate$lambda$2(this.f$0, (Boolean) obj);
            }
        }));
        getAtHomeStackBaseActivityViewModel().getShowSignIn().observe(this, new AtHomeStackBaseActivity$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.go.disney.disneycruise.athome.activity.AtHomeStackBaseActivity$$ExternalSyntheticLambda3
            public final Object invoke(Object obj) {
                return AtHomeStackBaseActivity.onCreate$lambda$3(this.f$0, (Boolean) obj);
            }
        }));
        getAtHomeStackBaseActivityViewModel().getUpdatedProfileData().observe(this, new AtHomeStackBaseActivity$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.go.disney.disneycruise.athome.activity.AtHomeStackBaseActivity$$ExternalSyntheticLambda4
            public final Object invoke(Object obj) {
                return AtHomeStackBaseActivity.onCreate$lambda$4(this.f$0, (Boolean) obj);
            }
        }));
        setAuthenticationViewModel((AuthenticationViewModel) ViewModelProviders.of(this, new AuthenticationViewModelFactory(navigator, getProfileConfiguration(), getAtHomeAnalytics(), this)).get(AuthenticationViewModel.class));
        ContentLoadingDialog contentLoadingDialog = new ContentLoadingDialog(this);
        this.contentLoadingDialog = contentLoadingDialog;
        contentLoadingDialog.setMessage(R$string.loading_ellipsis);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreate$lambda$1(NetworkConnectionHelper networkConnectionHelper, AtHomeStackBaseActivity atHomeStackBaseActivity, Boolean bool) {
        if (networkConnectionHelper.isConnectedToShipNetwork()) {
            atHomeStackBaseActivity.launchOnBoardExperience();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreate$lambda$2(AtHomeStackBaseActivity atHomeStackBaseActivity, Boolean bool) {
        if (bool.booleanValue()) {
            atHomeStackBaseActivity.showLoader();
        } else {
            atHomeStackBaseActivity.hideLoader();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreate$lambda$3(AtHomeStackBaseActivity atHomeStackBaseActivity, Boolean bool) {
        if (bool.booleanValue()) {
            atHomeStackBaseActivity.showSignIn();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreate$lambda$4(AtHomeStackBaseActivity atHomeStackBaseActivity, Boolean bool) {
        if (bool.booleanValue()) {
            atHomeStackBaseActivity.updateProfileUi();
        }
        return Unit.INSTANCE;
    }

    @Override // com.go.disney.disneycruise.app.navigation.DclBaseActivity
    protected void onStart() {
        super.onStart();
        if (getAuthenticationManager().isUserAuthenticated()) {
            return;
        }
        getAtHomeConfigPreference().setLowTrustModeState(true);
        getNavigator().to(getLandingPageIntent()).addFlags(268468224).navigate();
    }

    @Override // com.go.disney.disneycruise.app.navigation.DclBaseActivity
    protected void onResume() {
        super.onResume();
        getBus().register(this);
        getAtHomeStackBaseActivityViewModel().onResume();
        if (this.signInInProgress) {
            if (this.signInScreenWasShown) {
                this.signInScreenWasShown = false;
                this.signInResultHandler.postDelayed(this.resolveSilentSignInRunnable, SIGN_IN_RESULT_GRACE_MS);
                return;
            }
            return;
        }
        if (getAuthenticationManager().isUserAuthenticated() && !(this instanceof DclWebViewActivity)) {
            getAtHomeStackBaseActivityViewModel().performHighTrustCheck();
        } else {
            if (getAuthenticationManager().isUserAuthenticated()) {
                return;
            }
            getNavigator().navigateTo(getCancelSignInNavigation());
        }
    }

    @Override // com.go.disney.disneycruise.app.navigation.DclBaseActivity
    protected void onPause() {
        super.onPause();
        getBus().unregister(this);
        getAtHomeStackBaseActivityViewModel().onPause();
        this.signInResultHandler.removeCallbacks(this.resolveSilentSignInRunnable);
        if (this.signInInProgress) {
            this.signInScreenWasShown = true;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void resolveSilentSignIn() {
        if (this.signInInProgress) {
            if (!getAuthenticationManager().isUserAuthenticated() || getAtHomeStackBaseActivityViewModel().isLowTrust()) {
                logoutAndNavigateToSplashScreenActivity();
            } else {
                onAuthenticationSuccess();
            }
        }
    }

    private final void cancelSilentSignInResolution() {
        this.signInScreenWasShown = false;
        this.signInResultHandler.removeCallbacks(this.resolveSilentSignInRunnable);
    }

    public final void cancelLoginCheckTask() {
        getAtHomeStackBaseActivityViewModel().clearGuestData();
        getAtHomeStackBaseActivityViewModel().cancelLoginCheckTask();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void showErrorBanner(String message, String title) {
        if (message == null || title == null) {
            return;
        }
        BannerHelper bannerHelper = getBannerHelper();
        Boolean bool = Boolean.FALSE;
        bannerHelper.showServiceErrorBanner(this, message, title, bool, bool, this, Boolean.TRUE, null, null, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void showGeneralServiceErrorBanner() {
        BannerHelper.showGeneralServiceErrorBanner$default(getBannerHelper(), this, Boolean.FALSE, null, null, null, null, false, 96, null);
    }

    public final void hideErrorBanner() {
        getBannerHelper().hideCurrentErrorBanner();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void showSignIn() {
        if (this.signInInProgress) {
            getAtHomeStackBaseActivityViewModel().resetLoader();
            hideLoader();
            return;
        }
        this.signInInProgress = true;
        hideErrorBanner();
        getAtHomeConfigPreference().setLowTrustModeState(true);
        getApiHeaderProvider().deleteConversationID();
        AuthenticationViewModel.navigateToLogin$default(getAuthenticationViewModel(), this, false, 2, null);
    }

    protected void showLoader() {
        ContentLoadingDialog contentLoadingDialog = this.contentLoadingDialog;
        if (contentLoadingDialog != null) {
            contentLoadingDialog.show();
        }
    }

    protected void hideLoader() {
        ContentLoadingDialog contentLoadingDialog = this.contentLoadingDialog;
        if (contentLoadingDialog != null) {
            contentLoadingDialog.dismiss();
        }
    }

    private final void updateProfileUi() {
        Fragment fragmentCurrentFragment = currentFragment();
        if (fragmentCurrentFragment instanceof AtHomeBaseFragment) {
            ((AtHomeBaseFragment) fragmentCurrentFragment).updateProfileUi();
        }
    }

    private final Fragment currentFragment() {
        Fragment fragmentFindFragmentById = getSupportFragmentManager().findFragmentById(R.id.fragment_container);
        return fragmentFindFragmentById == null ? getSupportFragmentManager().findFragmentById(R.id.container) : fragmentFindFragmentById;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public NavigationEntry<?> getCancelSignInNavigation() {
        NavigationEntry<?> signInCancelNavigationEntry = new LoginCancelPlugin().getSignInCancelNavigationEntry(this);
        Intrinsics.checkNotNullExpressionValue(signInCancelNavigationEntry, "getSignInCancelNavigationEntry(...)");
        return signInCancelNavigationEntry;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void launchOnBoardExperience() {
        OneTrustEmbarkInitializer oneTrustEmbarkInitializerProvideOneTrustEmbarkInitializer;
        getAtHomeStackBaseActivityViewModel().cancelLoginCheckTask();
        ComponentCallbacks2 application = getApplication();
        OneTrustEmbarkInitializerProvider oneTrustEmbarkInitializerProvider = application instanceof OneTrustEmbarkInitializerProvider ? (OneTrustEmbarkInitializerProvider) application : null;
        if (oneTrustEmbarkInitializerProvider != null && (oneTrustEmbarkInitializerProvideOneTrustEmbarkInitializer = oneTrustEmbarkInitializerProvider.provideOneTrustEmbarkInitializer()) != null) {
            oneTrustEmbarkInitializerProvideOneTrustEmbarkInitializer.initOnEmbarkToOnboard();
        }
        ViewUtils.INSTANCE.launchOnBoardExperience(this, getApiHeaderProvider(), getOnBoardExperienceIntent());
    }

    @Override // com.go.disney.disneycruise.athome.viewmodel.AuthenticationViewModel.AuthenticationCallback
    public boolean onAuthenticationSuccess() {
        this.signInInProgress = false;
        cancelSilentSignInResolution();
        getAtHomeStackBaseActivityViewModel().cancelLoginCheckTask();
        getAtHomeStackBaseActivityViewModel().resetLoader();
        hideLoader();
        if (getAuthenticationManager().isUserAuthenticated()) {
            getAtHomeConfigPreference().setLowTrustModeState(false);
            UserReservations.getInstance().onDataChanged();
            getAtHomeStackBaseActivityViewModel().fetchProfile();
            return true;
        }
        getNavigator().navigateTo(getCancelSignInNavigation());
        return true;
    }

    @Override // com.go.disney.disneycruise.athome.viewmodel.AuthenticationViewModel.AuthenticationCallback
    public boolean onAuthenticationError(boolean creatingAccount) {
        this.signInInProgress = false;
        cancelSilentSignInResolution();
        getAtHomeStackBaseActivityViewModel().cancelLoginCheckTask();
        getAtHomeStackBaseActivityViewModel().resetLoader();
        hideLoader();
        if (!getAuthenticationManager().isUserAuthenticated() || getAtHomeStackBaseActivityViewModel().isLowTrust()) {
            return logoutAndNavigateToSplashScreenActivity();
        }
        return onAuthenticationSuccess();
    }

    @Override // com.go.disney.disneycruise.athome.viewmodel.AuthenticationViewModel.AuthenticationCallback
    public boolean onAuthenticationCancel() {
        return logoutAndNavigateToSplashScreenActivity();
    }

    private final boolean logoutAndNavigateToSplashScreenActivity() {
        this.signInInProgress = true;
        cancelSilentSignInResolution();
        getAtHomeStackBaseActivityViewModel().cancelLoginCheckTask();
        getAtHomeStackBaseActivityViewModel().resetLoader();
        hideLoader();
        getNavigator().navigateTo(getCancelSignInNavigation());
        return true;
    }
}
