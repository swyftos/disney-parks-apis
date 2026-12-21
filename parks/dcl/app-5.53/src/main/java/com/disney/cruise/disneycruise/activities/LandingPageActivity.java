package com.disney.cruise.disneycruise.activities;

import android.R;
import android.app.AlertDialog;
import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.ViewModelProviders;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.cruise.disneycruise.R$string;
import com.disney.cruise.disneycruise.fragments.LandingPageFragment;
import com.disney.cruise.disneycruise.onboard.authentication.di.DclOnBoardAuthenticationComponentProvider;
import com.disney.cruise.disneycruise.viewmodels.LandingPageViewModel;
import com.disney.cruise.disneycruise.viewmodels.viewstate.LandingPageViewState;
import com.disney.wdpro.aligator.NavigationEntry;
import com.disney.wdpro.aligator.Navigator;
import com.disney.wdpro.commons.ParkAppConfiguration;
import com.disney.wdpro.commons.R$id;
import com.disney.wdpro.commons.di.CommonsComponentProvider;
import com.disney.wdpro.profile_ui.ProfileConfiguration;
import com.go.disney.disneycruise.app.DclActivity;
import com.go.disney.disneycruise.app.about.AboutAppActivity;
import com.go.disney.disneycruise.athome.activity.DclFoundationAtHomeActivity;
import com.go.disney.disneycruise.athome.utils.AtHomeAnalytics;
import com.go.disney.disneycruise.athome.viewmodel.AuthenticationViewModel;
import com.go.disney.disneycruise.athome.viewmodel.AuthenticationViewModelFactory;
import com.go.disney.disneycruise.data.model.AtHomeToOnboardLoginData;
import com.go.disney.disneycruise.di.DclCommonsComponent;
import com.go.disney.disneycruise.di.DclCommonsComponentProvider;
import com.go.disney.disneycruise.embarking.AtHomeToOnboardDataSource;
import com.go.disney.disneycruise.network.NetworkConnectionHelper;
import com.go.disney.disneycruise.settings.GtmConfig;
import com.go.disney.disneycruise.util.BannerHelper;
import com.go.disney.disneycruise.util.VersionUtil;
import com.go.disney.disneycruise.widget.ContentLoadingDialog;
import com.go.disney.disneycruise.widget.ErrorBanner;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

/* JADX INFO: compiled from: LandingPageActivity.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000|\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 Z2\u00020\u00012\u00020\u00022\u00020\u0003:\u0001ZB\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\n\u0010\u0005J\u000f\u0010\u000b\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000b\u0010\u0005J\u000f\u0010\f\u001a\u00020\tH\u0002¢\u0006\u0004\b\f\u0010\u0005J\u000f\u0010\r\u001a\u00020\tH\u0002¢\u0006\u0004\b\r\u0010\u0005J\u000f\u0010\u000e\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000e\u0010\u0005J\u000f\u0010\u000f\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000f\u0010\u0005J\u000f\u0010\u0010\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0010\u0010\u0005J\u000f\u0010\u0011\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0011\u0010\u0005J\u000f\u0010\u0012\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0012\u0010\u0005J\u000f\u0010\u0013\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0013\u0010\u0005J\u000f\u0010\u0014\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0014\u0010\u0005J\u000f\u0010\u0015\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0015\u0010\u0005J\u000f\u0010\u0016\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0016\u0010\u0005J\u000f\u0010\u0017\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0017\u0010\u0005J\u0019\u0010\u001a\u001a\u00020\t2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\tH\u0014¢\u0006\u0004\b\u001c\u0010\u0005J\u000f\u0010\u001d\u001a\u00020\tH\u0014¢\u0006\u0004\b\u001d\u0010\u0005J\u0017\u0010\u001f\u001a\u00020\t2\u0006\u0010\u001e\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010!\u001a\u00020\tH\u0016¢\u0006\u0004\b!\u0010\u0005J\u000f\u0010\"\u001a\u00020\tH\u0016¢\u0006\u0004\b\"\u0010\u0005J\u000f\u0010#\u001a\u00020\tH\u0016¢\u0006\u0004\b#\u0010\u0005J\u000f\u0010$\u001a\u00020\tH\u0016¢\u0006\u0004\b$\u0010\u0005J\u000f\u0010%\u001a\u00020\u0006H\u0016¢\u0006\u0004\b%\u0010\bJ\u0017\u0010'\u001a\u00020\u00062\u0006\u0010&\u001a\u00020\u0006H\u0016¢\u0006\u0004\b'\u0010(J\u000f\u0010)\u001a\u00020\u0006H\u0016¢\u0006\u0004\b)\u0010\bR\"\u0010+\u001a\u00020*8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.\"\u0004\b/\u00100R\"\u00102\u001a\u0002018\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b2\u00103\u001a\u0004\b4\u00105\"\u0004\b6\u00107R\"\u00109\u001a\u0002088\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b9\u0010:\u001a\u0004\b;\u0010<\"\u0004\b=\u0010>R\"\u0010@\u001a\u00020?8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b@\u0010A\u001a\u0004\bB\u0010C\"\u0004\bD\u0010ER\u0016\u0010G\u001a\u00020F8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bG\u0010HR\u0016\u0010J\u001a\u00020I8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bJ\u0010KR\u0016\u0010M\u001a\u00020L8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bM\u0010NR\u0016\u0010P\u001a\u00020O8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bP\u0010QR\u0016\u0010S\u001a\u00020R8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bS\u0010TR\u0016\u0010V\u001a\u00020U8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bV\u0010WR\u0016\u0010X\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bX\u0010Y¨\u0006["}, d2 = {"Lcom/disney/cruise/disneycruise/activities/LandingPageActivity;", "Lcom/go/disney/disneycruise/app/DclActivity;", "Lcom/disney/cruise/disneycruise/fragments/LandingPageFragment$LandingPageCTAListener;", "Lcom/go/disney/disneycruise/athome/viewmodel/AuthenticationViewModel$AuthenticationCallback;", "<init>", "()V", "", "isUpgradeRequired", "()Z", "", "showKillSwitchAlert", "launchOnBoardExperience", "navigateToConfirmationScreen", "navigateConnectToShipScreen", "launchAtHomeExperience", "presentAboutThisApp", "initializeContentLoadingDialog", "initializeAuthenticationViewModel", "showLoader", "hideLoader", "observeLandingPageViewState", "navigateToAtHomeExperience", "applyLandingStatusBar", "applyLandingStatusBarColor", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "onStart", "onPostResume", "hasFocus", "onWindowFocusChanged", "(Z)V", "finish", "onClickAtHome", "onClickOnBoard", "onClickAboutApp", "onAuthenticationSuccess", "creatingAccount", "onAuthenticationError", "(Z)Z", "onAuthenticationCancel", "Lcom/disney/cruise/disneycruise/viewmodels/LandingPageViewModel;", "landingPageViewModel", "Lcom/disney/cruise/disneycruise/viewmodels/LandingPageViewModel;", "getLandingPageViewModel", "()Lcom/disney/cruise/disneycruise/viewmodels/LandingPageViewModel;", "setLandingPageViewModel", "(Lcom/disney/cruise/disneycruise/viewmodels/LandingPageViewModel;)V", "Lcom/disney/wdpro/profile_ui/ProfileConfiguration;", "profileConfiguration", "Lcom/disney/wdpro/profile_ui/ProfileConfiguration;", "getProfileConfiguration", "()Lcom/disney/wdpro/profile_ui/ProfileConfiguration;", "setProfileConfiguration", "(Lcom/disney/wdpro/profile_ui/ProfileConfiguration;)V", "Lcom/go/disney/disneycruise/athome/utils/AtHomeAnalytics;", "atHomeAnalytics", "Lcom/go/disney/disneycruise/athome/utils/AtHomeAnalytics;", "getAtHomeAnalytics", "()Lcom/go/disney/disneycruise/athome/utils/AtHomeAnalytics;", "setAtHomeAnalytics", "(Lcom/go/disney/disneycruise/athome/utils/AtHomeAnalytics;)V", "Lcom/go/disney/disneycruise/embarking/AtHomeToOnboardDataSource;", "atHomeToOnboardDataSource", "Lcom/go/disney/disneycruise/embarking/AtHomeToOnboardDataSource;", "getAtHomeToOnboardDataSource", "()Lcom/go/disney/disneycruise/embarking/AtHomeToOnboardDataSource;", "setAtHomeToOnboardDataSource", "(Lcom/go/disney/disneycruise/embarking/AtHomeToOnboardDataSource;)V", "Lcom/go/disney/disneycruise/athome/viewmodel/AuthenticationViewModel;", "authenticationViewModel", "Lcom/go/disney/disneycruise/athome/viewmodel/AuthenticationViewModel;", "Lcom/disney/wdpro/aligator/Navigator$NavigationListener;", "navigationListener", "Lcom/disney/wdpro/aligator/Navigator$NavigationListener;", "Lcom/go/disney/disneycruise/widget/ContentLoadingDialog;", "contentLoadingDialog", "Lcom/go/disney/disneycruise/widget/ContentLoadingDialog;", "Lcom/go/disney/disneycruise/network/NetworkConnectionHelper;", "networkConnectionHelper", "Lcom/go/disney/disneycruise/network/NetworkConnectionHelper;", "Lcom/go/disney/disneycruise/settings/GtmConfig;", "gtmConfig", "Lcom/go/disney/disneycruise/settings/GtmConfig;", "Lcom/disney/wdpro/commons/ParkAppConfiguration;", "appConfiguration", "Lcom/disney/wdpro/commons/ParkAppConfiguration;", "isChangingShipNetwork", "Z", "Companion", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class LandingPageActivity extends DclActivity implements LandingPageFragment.LandingPageCTAListener, AuthenticationViewModel.AuthenticationCallback {
    private ParkAppConfiguration appConfiguration;

    @Inject
    public AtHomeAnalytics atHomeAnalytics;

    @Inject
    public AtHomeToOnboardDataSource atHomeToOnboardDataSource;
    private AuthenticationViewModel authenticationViewModel;
    private ContentLoadingDialog contentLoadingDialog;
    private GtmConfig gtmConfig;
    private boolean isChangingShipNetwork;

    @Inject
    public LandingPageViewModel landingPageViewModel;
    private Navigator.NavigationListener navigationListener;
    private NetworkConnectionHelper networkConnectionHelper;

    @Inject
    public ProfileConfiguration profileConfiguration;

    public final LandingPageViewModel getLandingPageViewModel() {
        LandingPageViewModel landingPageViewModel = this.landingPageViewModel;
        if (landingPageViewModel != null) {
            return landingPageViewModel;
        }
        Intrinsics.throwUninitializedPropertyAccessException("landingPageViewModel");
        return null;
    }

    public final ProfileConfiguration getProfileConfiguration() {
        ProfileConfiguration profileConfiguration = this.profileConfiguration;
        if (profileConfiguration != null) {
            return profileConfiguration;
        }
        Intrinsics.throwUninitializedPropertyAccessException("profileConfiguration");
        return null;
    }

    public final AtHomeAnalytics getAtHomeAnalytics() {
        AtHomeAnalytics atHomeAnalytics = this.atHomeAnalytics;
        if (atHomeAnalytics != null) {
            return atHomeAnalytics;
        }
        Intrinsics.throwUninitializedPropertyAccessException("atHomeAnalytics");
        return null;
    }

    public final AtHomeToOnboardDataSource getAtHomeToOnboardDataSource() {
        AtHomeToOnboardDataSource atHomeToOnboardDataSource = this.atHomeToOnboardDataSource;
        if (atHomeToOnboardDataSource != null) {
            return atHomeToOnboardDataSource;
        }
        Intrinsics.throwUninitializedPropertyAccessException("atHomeToOnboardDataSource");
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        applyLandingStatusBar();
        addFragment(LandingPageFragment.INSTANCE.newInstance());
        DclCommonsComponentProvider application = getApplication();
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.go.disney.disneycruise.di.DclCommonsComponentProvider");
        DclCommonsComponent dclCommonsComponent = application.getDclCommonsComponent();
        this.networkConnectionHelper = dclCommonsComponent.provideNetworkConnectionHelper();
        ComponentCallbacks2 application2 = getApplication();
        Intrinsics.checkNotNull(application2, "null cannot be cast to non-null type com.disney.cruise.disneycruise.onboard.authentication.di.DclOnBoardAuthenticationComponentProvider");
        ((DclOnBoardAuthenticationComponentProvider) application2).getDclOnBoardAuthenticationComponent().inject(this);
        this.gtmConfig = dclCommonsComponent.provideGtmConfig();
        this.appConfiguration = dclCommonsComponent.provideApplicationConfiguration();
        ComponentCallbacks2 application3 = getApplication();
        Intrinsics.checkNotNull(application3, "null cannot be cast to non-null type com.disney.wdpro.commons.di.CommonsComponentProvider");
        this.navigationListener = ((CommonsComponentProvider) application3).getCommonsComponent().getNavigationListener();
        int i = R$id.fragment_container;
        Navigator.NavigationListener navigationListener = this.navigationListener;
        if (navigationListener == null) {
            Intrinsics.throwUninitializedPropertyAccessException("navigationListener");
            navigationListener = null;
        }
        setNavigator(new Navigator((FragmentActivity) this, savedInstanceState, i, navigationListener));
        initializeAuthenticationViewModel();
        initializeContentLoadingDialog();
        observeLandingPageViewState();
        boolean booleanExtra = getIntent().getBooleanExtra("linkYourStateroomOnChangeNetwork", false);
        this.isChangingShipNetwork = booleanExtra;
        if (booleanExtra) {
            onClickOnBoard();
        }
    }

    protected void onStart() {
        super/*com.go.disney.disneycruise.app.navigation.DclBaseActivity*/.onStart();
        if (isUpgradeRequired()) {
            showKillSwitchAlert();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onPostResume() {
        super/*androidx.appcompat.app.AppCompatActivity*/.onPostResume();
        getWindow().getDecorView().post(new Runnable() { // from class: com.disney.cruise.disneycruise.activities.LandingPageActivity$$ExternalSyntheticLambda2
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.applyLandingStatusBarColor();
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onWindowFocusChanged(boolean hasFocus) {
        super/*android.app.Activity*/.onWindowFocusChanged(hasFocus);
        if (hasFocus) {
            applyLandingStatusBarColor();
        }
    }

    private final boolean isUpgradeRequired() {
        GtmConfig gtmConfig = this.gtmConfig;
        ParkAppConfiguration parkAppConfiguration = null;
        if (gtmConfig == null) {
            Intrinsics.throwUninitializedPropertyAccessException("gtmConfig");
            gtmConfig = null;
        }
        String appMinSupportedVersionName = gtmConfig.getAppMinSupportedVersionName();
        Intrinsics.checkNotNullExpressionValue(appMinSupportedVersionName, "getAppMinSupportedVersionName(...)");
        ParkAppConfiguration parkAppConfiguration2 = this.appConfiguration;
        if (parkAppConfiguration2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("appConfiguration");
        } else {
            parkAppConfiguration = parkAppConfiguration2;
        }
        return VersionUtil.compareVersion(parkAppConfiguration.getAppVersionName(), appMinSupportedVersionName) == 1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void showKillSwitchAlert() {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setCancelable(false);
        builder.setTitle(R$string.kill_switch_alert_title);
        builder.setMessage(R$string.kill_switch_alert_body_message);
        builder.setPositiveButton(R$string.kill_switch_alert_cta, new DialogInterface.OnClickListener() { // from class: com.disney.cruise.disneycruise.activities.LandingPageActivity$$ExternalSyntheticLambda1
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                LandingPageActivity.showKillSwitchAlert$lambda$1(this.f$0, dialogInterface, i);
            }
        });
        builder.show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void showKillSwitchAlert$lambda$1(LandingPageActivity landingPageActivity, DialogInterface dialogInterface, int i) {
        GtmConfig gtmConfig = landingPageActivity.gtmConfig;
        if (gtmConfig == null) {
            Intrinsics.throwUninitializedPropertyAccessException("gtmConfig");
            gtmConfig = null;
        }
        Uri uri = Uri.parse(gtmConfig.getAppPlayStoreUrl());
        Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
        landingPageActivity.startActivity(new Intent("android.intent.action.VIEW", uri));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void finish() {
        super.finish();
        overridePendingTransition(R.anim.fade_in, R.anim.fade_out);
    }

    @Override // com.disney.cruise.disneycruise.fragments.LandingPageFragment.LandingPageCTAListener
    public void onClickAtHome() {
        launchAtHomeExperience();
    }

    @Override // com.disney.cruise.disneycruise.fragments.LandingPageFragment.LandingPageCTAListener
    public void onClickOnBoard() {
        launchOnBoardExperience();
    }

    @Override // com.disney.cruise.disneycruise.fragments.LandingPageFragment.LandingPageCTAListener
    public void onClickAboutApp() {
        presentAboutThisApp();
    }

    private final void launchOnBoardExperience() {
        NetworkConnectionHelper networkConnectionHelper = this.networkConnectionHelper;
        if (networkConnectionHelper == null) {
            Intrinsics.throwUninitializedPropertyAccessException("networkConnectionHelper");
            networkConnectionHelper = null;
        }
        if (networkConnectionHelper.isConnectedToShipNetwork() && !this.isChangingShipNetwork) {
            navigateToConfirmationScreen();
        } else {
            navigateConnectToShipScreen();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void navigateToConfirmationScreen() {
        startActivity(new Intent((Context) this, (Class<?>) ConfirmationScreenActivity.class));
        finish();
        overridePendingTransition(R.anim.fade_in, R.anim.fade_out);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void navigateConnectToShipScreen() {
        String shipName;
        Intent intent = new Intent((Context) this, (Class<?>) ShipConnectActivity.class);
        AtHomeToOnboardLoginData atHomeToOnboardLoginData = getAtHomeToOnboardDataSource().getAtHomeToOnboardLoginData();
        if (atHomeToOnboardLoginData != null && (shipName = atHomeToOnboardLoginData.getShipName()) != null) {
            Bundle bundle = new Bundle();
            bundle.putString("shipName", shipName);
            intent.putExtras(bundle);
        }
        intent.putExtra("linkYourStateroomOnChangeNetwork", this.isChangingShipNetwork);
        startSecondLevelActivity(intent);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void launchAtHomeExperience() {
        getLandingPageViewModel().loadAtHome();
        AuthenticationViewModel authenticationViewModel = this.authenticationViewModel;
        if (authenticationViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("authenticationViewModel");
            authenticationViewModel = null;
        }
        AuthenticationViewModel.navigateToLogin$default(authenticationViewModel, this, false, 2, (Object) null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void presentAboutThisApp() {
        Intent intent = new Intent((Context) this, (Class<?>) AboutAppActivity.class);
        intent.putExtra("appstate", "Pre-Voyage");
        startSecondLevelActivity(intent);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void initializeContentLoadingDialog() {
        ContentLoadingDialog contentLoadingDialog = new ContentLoadingDialog(this);
        this.contentLoadingDialog = contentLoadingDialog;
        contentLoadingDialog.setMessage(com.go.disney.disneycruise.R.string.loading_ellipsis);
    }

    private final void initializeAuthenticationViewModel() {
        this.authenticationViewModel = ViewModelProviders.of(this, new AuthenticationViewModelFactory(getNavigator(), getProfileConfiguration(), getAtHomeAnalytics(), this)).get(AuthenticationViewModel.class);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showLoader() {
        ContentLoadingDialog contentLoadingDialog = this.contentLoadingDialog;
        if (contentLoadingDialog == null) {
            Intrinsics.throwUninitializedPropertyAccessException("contentLoadingDialog");
            contentLoadingDialog = null;
        }
        contentLoadingDialog.show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void hideLoader() {
        ContentLoadingDialog contentLoadingDialog = this.contentLoadingDialog;
        if (contentLoadingDialog == null) {
            Intrinsics.throwUninitializedPropertyAccessException("contentLoadingDialog");
            contentLoadingDialog = null;
        }
        contentLoadingDialog.dismiss();
    }

    /* JADX INFO: renamed from: com.disney.cruise.disneycruise.activities.LandingPageActivity$observeLandingPageViewState$1, reason: invalid class name */
    /* JADX INFO: compiled from: LandingPageActivity.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    @DebugMetadata(c = "com.disney.cruise.disneycruise.activities.LandingPageActivity$observeLandingPageViewState$1", f = "LandingPageActivity.kt", i = {}, l = {205}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return LandingPageActivity.this.new AnonymousClass1(continuation);
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX INFO: renamed from: com.disney.cruise.disneycruise.activities.LandingPageActivity$observeLandingPageViewState$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: LandingPageActivity.kt */
        @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Lcom/disney/cruise/disneycruise/viewmodels/viewstate/LandingPageViewState;"}, k = 3, mv = {2, 1, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
        @DebugMetadata(c = "com.disney.cruise.disneycruise.activities.LandingPageActivity$observeLandingPageViewState$1$1", f = "LandingPageActivity.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        static final class C00251 extends SuspendLambda implements Function2<LandingPageViewState, Continuation<? super Unit>, Object> {
            /* synthetic */ Object L$0;
            int label;
            final /* synthetic */ LandingPageActivity this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C00251(LandingPageActivity landingPageActivity, Continuation<? super C00251> continuation) {
                super(2, continuation);
                this.this$0 = landingPageActivity;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                C00251 c00251 = new C00251(this.this$0, continuation);
                c00251.L$0 = obj;
                return c00251;
            }

            public final Object invoke(LandingPageViewState landingPageViewState, Continuation<? super Unit> continuation) {
                return create(landingPageViewState, continuation).invokeSuspend(Unit.INSTANCE);
            }

            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                LandingPageViewState landingPageViewState = (LandingPageViewState) this.L$0;
                if (Intrinsics.areEqual(landingPageViewState, LandingPageViewState.ErrorState.INSTANCE)) {
                    this.this$0.hideLoader();
                    BannerHelper.showGeneralServiceErrorBanner$default(this.this$0.getBannerHelper(), this.this$0, (ErrorBanner.OnInteractionListener) null, (Map) null, (Exception) null, (Fragment) null, 28, (Object) null);
                } else if (Intrinsics.areEqual(landingPageViewState, LandingPageViewState.AtHomeSuccessState.INSTANCE)) {
                    this.this$0.navigateToAtHomeExperience();
                    this.this$0.hideLoader();
                } else if (Intrinsics.areEqual(landingPageViewState, LandingPageViewState.CancelState.INSTANCE)) {
                    this.this$0.hideLoader();
                } else if (Intrinsics.areEqual(landingPageViewState, LandingPageViewState.LoadingState.INSTANCE)) {
                    this.this$0.showLoader();
                } else {
                    throw new NoWhenBranchMatchedException();
                }
                return Unit.INSTANCE;
            }
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Flow<LandingPageViewState> voyageState = LandingPageActivity.this.getLandingPageViewModel().getVoyageState();
                C00251 c00251 = new C00251(LandingPageActivity.this, null);
                this.label = 1;
                if (FlowKt.collectLatest(voyageState, c00251, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    private final void observeLandingPageViewState() {
        LifecycleOwnerKt.getLifecycleScope(this).launchWhenCreated(new AnonymousClass1(null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public final void navigateToAtHomeExperience() {
        hideLoader();
        getNavigator().to(new Intent((Context) this, (Class<?>) DclFoundationAtHomeActivity.class)).withAnimations(new NavigationEntry.CustomAnimations(R.anim.fade_in, R.anim.fade_out)).addFlags(268468224).navigate();
    }

    public boolean onAuthenticationSuccess() {
        getLandingPageViewModel().onAuthenticationSuccess();
        return true;
    }

    public boolean onAuthenticationError(boolean creatingAccount) {
        getLandingPageViewModel().onAuthenticationError(creatingAccount);
        return true;
    }

    public boolean onAuthenticationCancel() {
        getLandingPageViewModel().onAuthenticationCancel();
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void applyLandingStatusBar() {
        LandingStatusBar.INSTANCE.apply(this);
        getWindow().getDecorView().post(new Runnable() { // from class: com.disney.cruise.disneycruise.activities.LandingPageActivity$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.applyLandingStatusBarColor();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public final void applyLandingStatusBarColor() {
        LandingStatusBar.INSTANCE.apply(this);
    }
}
