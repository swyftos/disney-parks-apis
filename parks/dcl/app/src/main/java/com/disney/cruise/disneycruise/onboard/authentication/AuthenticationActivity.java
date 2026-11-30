package com.disney.cruise.disneycruise.onboard.authentication;

import android.app.Application;
import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProviders;
import androidx.p001activity.OnBackPressedCallback;
import com.disney.cruise.disneycruise.DclApplication;
import com.disney.cruise.disneycruise.R$string;
import com.disney.cruise.disneycruise.onboard.authentication.viewmodel.AuthenticationMainViewModel;
import com.disney.cruise.disneycruise.onboard.authentication.viewmodel.AuthenticationMainViewModelFactory;
import com.disney.wdpro.R$anim;
import com.go.disney.disneycruise.R$color;
import com.go.disney.disneycruise.R$id;
import com.go.disney.disneycruise.app.DclActivity;
import com.go.disney.disneycruise.app.navigation.DclBaseActivity;
import com.go.disney.disneycruise.cache.GuestData;
import com.go.disney.disneycruise.onboard.childpermission.ui.ChildPermissionPDFragment;
import com.go.disney.disneycruise.onboard.childpermission.ui.ChildPermissionsActivity;
import com.go.disney.disneycruise.onboard.childpermission.ui.ChildPrivacyDisclosureActivity;
import com.go.disney.disneycruise.onboard.childpermission.ui.fragments.ChildPermissionToggleFragment;
import com.go.disney.disneycruise.onboard.childpermission.ui.fragments.ChildPrivacyDisclosureFragment;
import com.go.disney.disneycruise.onboard.childpermission.ui.listener.OnLinkStateroomListener;
import com.go.disney.disneycruise.onboard.childpermission.ui.model.ChildPermissionsFlowType;
import com.go.disney.disneycruise.onboard.di.DclOnBoardCommonsComponent;
import com.go.disney.disneycruise.onboard.di.DclOnBoardCommonsComponentProvider;
import com.go.disney.disneycruise.onboard.pin.data.model.PinFlowType;
import com.go.disney.disneycruise.onboard.pin.ui.PinCreationFragment;
import com.go.disney.disneycruise.onboard.settings.MinorPermissionsSettings;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AuthenticationActivity.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 22\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004:\u00012B\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\b\u0010\u0006J\u0019\u0010\u000b\u001a\u00020\u00072\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0014¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\r\u0010\u0006J\u000f\u0010\u000e\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u000e\u0010\u0006J\u000f\u0010\u000f\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u000f\u0010\u0006J\u000f\u0010\u0010\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0010\u0010\u0006J\u000f\u0010\u0011\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0011\u0010\u0006J\u0019\u0010\u0014\u001a\u00020\u00072\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0014¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0016\u0010\u0006R\u0016\u0010\u0018\u001a\u00020\u00178\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\"\u0010\u001b\u001a\u00020\u001a8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R\"\u0010\"\u001a\u00020!8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R\u0016\u0010)\u001a\u00020(8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b)\u0010*R\u0016\u0010,\u001a\u00020+8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b,\u0010-R\u0016\u00101\u001a\u0004\u0018\u00010.8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b/\u00100¨\u00063"}, d2 = {"Lcom/disney/cruise/disneycruise/onboard/authentication/AuthenticationActivity;", "Lcom/go/disney/disneycruise/app/DclActivity;", "Lcom/disney/cruise/disneycruise/onboard/authentication/AuthenticationFragment$OnAuthenticationListener;", "Lcom/go/disney/disneycruise/onboard/childpermission/ui/listener/OnLinkStateroomListener;", "Lcom/go/disney/disneycruise/onboard/pin/ui/PinCreationFragment$OnPinCreatedListener;", "<init>", "()V", "", "finishAuthenticationProcess", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "onAuthenticated", "onPinFlowStarted", "onMinorPermissionFlowStarted", "onChildPermissionToggleStarted", "onChildPrivacyDisclosure", "Landroid/content/Intent;", "intent", "onNewIntent", "(Landroid/content/Intent;)V", "onPinCreated", "Lcom/go/disney/disneycruise/cache/GuestData;", "guestData", "Lcom/go/disney/disneycruise/cache/GuestData;", "Lcom/disney/cruise/disneycruise/onboard/authentication/viewmodel/AuthenticationMainViewModelFactory;", "viewModelFactory", "Lcom/disney/cruise/disneycruise/onboard/authentication/viewmodel/AuthenticationMainViewModelFactory;", "getViewModelFactory", "()Lcom/disney/cruise/disneycruise/onboard/authentication/viewmodel/AuthenticationMainViewModelFactory;", "setViewModelFactory", "(Lcom/disney/cruise/disneycruise/onboard/authentication/viewmodel/AuthenticationMainViewModelFactory;)V", "Lcom/disney/cruise/disneycruise/onboard/authentication/viewmodel/AuthenticationMainViewModel;", "authenticationMainViewModel", "Lcom/disney/cruise/disneycruise/onboard/authentication/viewmodel/AuthenticationMainViewModel;", "getAuthenticationMainViewModel", "()Lcom/disney/cruise/disneycruise/onboard/authentication/viewmodel/AuthenticationMainViewModel;", "setAuthenticationMainViewModel", "(Lcom/disney/cruise/disneycruise/onboard/authentication/viewmodel/AuthenticationMainViewModel;)V", "Lcom/go/disney/disneycruise/onboard/settings/MinorPermissionsSettings;", "minorPermissionsSettings", "Lcom/go/disney/disneycruise/onboard/settings/MinorPermissionsSettings;", "", "isDeeplinkLogin", "Z", "Landroidx/fragment/app/Fragment;", "getCurrentFragment", "()Landroidx/fragment/app/Fragment;", "currentFragment", "Companion", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AuthenticationActivity extends DclActivity implements AuthenticationFragment.OnAuthenticationListener, OnLinkStateroomListener, PinCreationFragment.OnPinCreatedListener {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public AuthenticationMainViewModel authenticationMainViewModel;
    private GuestData guestData;
    private boolean isDeeplinkLogin;
    private MinorPermissionsSettings minorPermissionsSettings;

    @Inject
    public AuthenticationMainViewModelFactory viewModelFactory;

    /* JADX INFO: Access modifiers changed from: private */
    public final Fragment getCurrentFragment() {
        return getSupportFragmentManager().findFragmentById(R$id.fragment_container);
    }

    public final AuthenticationMainViewModelFactory getViewModelFactory() {
        AuthenticationMainViewModelFactory authenticationMainViewModelFactory = this.viewModelFactory;
        if (authenticationMainViewModelFactory != null) {
            return authenticationMainViewModelFactory;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModelFactory");
        return null;
    }

    public final AuthenticationMainViewModel getAuthenticationMainViewModel() {
        AuthenticationMainViewModel authenticationMainViewModel = this.authenticationMainViewModel;
        if (authenticationMainViewModel != null) {
            return authenticationMainViewModel;
        }
        Intrinsics.throwUninitializedPropertyAccessException("authenticationMainViewModel");
        return null;
    }

    public final void setAuthenticationMainViewModel(AuthenticationMainViewModel authenticationMainViewModel) {
        Intrinsics.checkNotNullParameter(authenticationMainViewModel, "<set-?>");
        this.authenticationMainViewModel = authenticationMainViewModel;
    }

    @Override // com.go.disney.disneycruise.app.DclActivity, com.go.disney.disneycruise.app.navigation.DclBaseActivity, androidx.fragment.app.FragmentActivity, androidx.p001activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Application application = getApplication();
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.disney.cruise.disneycruise.DclApplication");
        ((DclApplication) application).getDclOnBoardAuthenticationComponent().inject(this);
        setAuthenticationMainViewModel((AuthenticationMainViewModel) ViewModelProviders.of(this, getViewModelFactory()).get(AuthenticationMainViewModel.class));
        ComponentCallbacks2 application2 = getApplication();
        Intrinsics.checkNotNull(application2, "null cannot be cast to non-null type com.go.disney.disneycruise.onboard.di.DclOnBoardCommonsComponentProvider");
        DclOnBoardCommonsComponent dclOnBoardCommonsComponent = ((DclOnBoardCommonsComponentProvider) application2).getDclOnBoardCommonsComponent();
        this.guestData = dclOnBoardCommonsComponent.provideGuestData();
        this.minorPermissionsSettings = dclOnBoardCommonsComponent.provideMinorPermissionsSettings();
        getDispatcher().addCallback(this, new OnBackPressedCallback() { // from class: com.disney.cruise.disneycruise.onboard.authentication.AuthenticationActivity.onCreate.1
            {
                super(true);
            }

            @Override // androidx.p001activity.OnBackPressedCallback
            public void handleOnBackPressed() {
                if (AuthenticationActivity.this.getCurrentFragment() instanceof ChildPermissionToggleFragment) {
                    return;
                }
                if (!(AuthenticationActivity.this.getCurrentFragment() instanceof ChildPrivacyDisclosureFragment)) {
                    AuthenticationActivity.this.finishAuthenticationProcess();
                }
                if (AuthenticationActivity.this.getCurrentFragment() instanceof PinCreationFragment) {
                    AuthenticationActivity.this.getAuthenticationMainViewModel().trackCreatePinBackButtonAction();
                }
                setEnabled(false);
                AuthenticationActivity.this.getDispatcher().onBackPressed();
                setEnabled(true);
            }
        });
        setupHeader(getString(R$string.authentication_header));
        setStatusBarColor(R$color.primary);
        setLightStatusBarMode();
        getHeaderView().setOnUpNavigationButtonClickListener(new View.OnClickListener() { // from class: com.disney.cruise.disneycruise.onboard.authentication.AuthenticationActivity$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AuthenticationActivity.onCreate$lambda$0(this.f$0, view);
            }
        });
        if (getSupportFragmentManager().findFragmentById(R$id.fragment_container) == null) {
            MinorPermissionsSettings minorPermissionsSettings = this.minorPermissionsSettings;
            if (minorPermissionsSettings == null) {
                Intrinsics.throwUninitializedPropertyAccessException("minorPermissionsSettings");
                minorPermissionsSettings = null;
            }
            if (minorPermissionsSettings.isMinorPermissionFeatureEnabled()) {
                addFragment(LinkStateroomFragment.INSTANCE.newInstance());
            } else {
                addFragment(AuthenticationFragment.INSTANCE.newInstance());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreate$lambda$0(AuthenticationActivity authenticationActivity, View view) {
        if (authenticationActivity.getCurrentFragment() instanceof PinCreationFragment) {
            authenticationActivity.getAuthenticationMainViewModel().trackCreatePinDismissAction();
        } else if ((authenticationActivity.getCurrentFragment() instanceof LinkStateroomFragment) || (authenticationActivity.getCurrentFragment() instanceof AuthenticationFragment)) {
            authenticationActivity.getAuthenticationMainViewModel().trackLinkReservationDismissAction();
        }
        authenticationActivity.finishAuthenticationProcess();
        authenticationActivity.onDismissButtonPressed();
    }

    @Override // com.disney.cruise.disneycruise.onboard.authentication.AuthenticationFragment.OnAuthenticationListener, com.go.disney.disneycruise.onboard.childpermission.ui.listener.OnLinkStateroomListener
    public void onAuthenticated() {
        finishAuthenticationProcess();
    }

    @Override // com.disney.cruise.disneycruise.onboard.authentication.AuthenticationFragment.OnAuthenticationListener, com.go.disney.disneycruise.onboard.childpermission.ui.listener.OnLinkStateroomListener
    public void onPinFlowStarted() {
        PinCreationFragment pinCreationFragmentNewInstance = PinCreationFragment.newInstance(PinFlowType.AUTHENTICATION_FLOW);
        Intrinsics.checkNotNullExpressionValue(pinCreationFragmentNewInstance, "newInstance(...)");
        replaceFragment(pinCreationFragmentNewInstance, false);
    }

    @Override // com.go.disney.disneycruise.onboard.childpermission.ui.listener.OnLinkStateroomListener
    public void onMinorPermissionFlowStarted() {
        replaceFragment(ChildPermissionPDFragment.INSTANCE.newInstance(ChildPermissionsFlowType.AUTHENTICATION_FLOW), false);
    }

    @Override // com.go.disney.disneycruise.onboard.childpermission.ui.listener.OnLinkStateroomListener
    public void onChildPermissionToggleStarted() {
        replaceFragment(ChildPermissionToggleFragment.INSTANCE.newInstance(ChildPermissionsFlowType.AUTHENTICATION_FLOW), false);
    }

    @Override // com.go.disney.disneycruise.onboard.childpermission.ui.listener.OnLinkStateroomListener
    public void onChildPrivacyDisclosure() {
        startActivity(new Intent(this, (Class<?>) ChildPrivacyDisclosureActivity.class));
        overridePendingTransition(R$anim.pull_up_from_bottom, R$anim.do_nothing);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void finishAuthenticationProcess() {
        GuestData guestData = this.guestData;
        if (guestData == null) {
            Intrinsics.throwUninitializedPropertyAccessException("guestData");
            guestData = null;
        }
        if (guestData.isAuthenticated()) {
            Intent intent = getIntent();
            if (intent.getBooleanExtra(ChildPermissionsActivity.LOAD_CHAT_FLAG, false)) {
                intent.putExtra(ChildPermissionsActivity.LOAD_CHAT_FLAG, true);
            }
            if (this.isDeeplinkLogin) {
                setResult(120, intent);
            } else {
                setResult(-1, intent);
            }
            finish();
            getAuthenticationMainViewModel().showWelcomeMessage();
        }
    }

    @Override // androidx.p001activity.ComponentActivity, android.app.Activity
    protected void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        this.isDeeplinkLogin = true;
    }

    @Override // com.go.disney.disneycruise.onboard.pin.ui.PinCreationFragment.OnPinCreatedListener
    public void onPinCreated() {
        finishAuthenticationProcess();
    }

    /* JADX INFO: compiled from: AuthenticationActivity.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001a\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\u000fH\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/disney/cruise/disneycruise/onboard/authentication/AuthenticationActivity$Companion;", "", "<init>", "()V", "AUTHENTICATION_DELAY", "", "DEEPLINK_FLUTTER", "", "DEEPLINK_OK", "", "getAuthenticationIntent", "Landroid/content/Intent;", "context", "Landroid/content/Context;", "isDeeplink", "", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        @JvmStatic
        public final Intent getAuthenticationIntent(Context context, boolean isDeeplink) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intent intent = new Intent(context, (Class<?>) AuthenticationActivity.class);
            intent.putExtra("isDeeplinkFlutter", isDeeplink);
            intent.putExtra(DclBaseActivity.EXTRA_LEVEL_2_FLAG, true);
            return intent;
        }
    }
}
