package com.disney.cruise.disneycruise.onboard.authentication;

import android.app.Application;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;
import androidx.appcompat.app.AlertDialog;
import androidx.biometric.BiometricPrompt;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.cruise.disneycruise.DclApplication;
import com.disney.cruise.disneycruise.R$id;
import com.disney.cruise.disneycruise.R$layout;
import com.disney.cruise.disneycruise.R$string;
import com.disney.cruise.disneycruise.adapters.AuthenticationAdapter;
import com.disney.cruise.disneycruise.analytics.MyAccountMetricsAnalytics;
import com.disney.cruise.disneycruise.onboard.authentication.di.InjectorKt;
import com.disney.cruise.disneycruise.onboard.authentication.viewmodel.AuthenticationViewModel;
import com.disney.cruise.disneycruise.onboard.authentication.viewmodel.AuthenticationViewModelFactory;
import com.disney.cruise.disneycruise.onboard.authentication.viewmodel.LoadAtHomeDataViewModel;
import com.disney.cruise.disneycruise.onboard.authentication.viewmodel.LoadAtHomeDataViewModelFactory;
import com.go.disney.disneycruise.biometrics.AuthenticationCallback;
import com.go.disney.disneycruise.data.model.AtHomeToOnboardLoginData;
import com.go.disney.disneycruise.onboard.analytics.OnBoardMetricsAnalyticsHelper;
import com.go.disney.disneycruise.onboard.app.BaseFragment;
import com.go.disney.disneycruise.onboard.di.DclOnBoardCommonsComponent;
import com.go.disney.disneycruise.onboard.pin.data.model.PinUiModel;
import com.go.disney.disneycruise.onboard.pin.di.DclOnBoardPinComponent;
import com.go.disney.disneycruise.onboard.pin.ui.viewmodel.PinViewModel;
import com.go.disney.disneycruise.onboard.remote.RemoteConfig;
import com.go.disney.disneycruise.widget.ContentLoadingDialog;
import javax.inject.Inject;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AuthenticationFragment.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000¨\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 b2\u00020\u0001:\u0002cbB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\r\u0010\u0003J\u000f\u0010\u000e\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000e\u0010\u0003J\u000f\u0010\u000f\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000f\u0010\u0003J\u000f\u0010\u0010\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0010\u0010\u0003J\u000f\u0010\u0011\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0011\u0010\u0003J\u0017\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0016\u0010\u0015J\u000f\u0010\u0017\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0017\u0010\u0003J\u0019\u0010\u001a\u001a\u00020\u00062\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001e\u001a\u00020\u00062\u0006\u0010\u001d\u001a\u00020\u001cH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ-\u0010$\u001a\u0004\u0018\u00010\u00122\u0006\u0010!\u001a\u00020 2\b\u0010#\u001a\u0004\u0018\u00010\"2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018H\u0016¢\u0006\u0004\b$\u0010%J!\u0010&\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u00122\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018H\u0016¢\u0006\u0004\b&\u0010'J\u000f\u0010(\u001a\u00020\u0006H\u0014¢\u0006\u0004\b(\u0010\u0003R\u0018\u0010*\u001a\u0004\u0018\u00010)8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010+R\u0018\u0010-\u001a\u0004\u0018\u00010,8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b-\u0010.R\u0016\u00100\u001a\u00020/8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b0\u00101R\u0018\u00103\u001a\u0004\u0018\u0001028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b3\u00104R\u0016\u00106\u001a\u0002058\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b6\u00107R\u0016\u00109\u001a\u0002088\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b9\u0010:R\u0016\u0010<\u001a\u00020;8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b<\u0010=R\u0018\u0010?\u001a\u0004\u0018\u00010>8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b?\u0010@R\u0016\u0010A\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bA\u0010BR\u0016\u0010C\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bC\u0010BR\u0018\u0010D\u001a\u0004\u0018\u00010\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bD\u0010ER\u0016\u0010F\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bF\u0010BR\"\u0010H\u001a\u00020G8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bH\u0010I\u001a\u0004\bJ\u0010K\"\u0004\bL\u0010MR\u001b\u0010S\u001a\u00020N8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bO\u0010P\u001a\u0004\bQ\u0010RR\"\u0010U\u001a\u00020T8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bU\u0010V\u001a\u0004\bW\u0010X\"\u0004\bY\u0010ZR\"\u0010\\\u001a\u00020[8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\\\u0010]\u001a\u0004\b^\u0010_\"\u0004\b`\u0010a¨\u0006d"}, d2 = {"Lcom/disney/cruise/disneycruise/onboard/authentication/AuthenticationFragment;", "Lcom/go/disney/disneycruise/onboard/app/BaseFragment;", "<init>", "()V", "Lcom/disney/cruise/disneycruise/onboard/authentication/viewmodel/AuthenticationViewModel$AuthenticationProcessStatus;", "authenticationProcessStatus", "", "processAuthenticationStatus", "(Lcom/disney/cruise/disneycruise/onboard/authentication/viewmodel/AuthenticationViewModel$AuthenticationProcessStatus;)V", "", "value", "processPinScreenResult", "(Z)V", "showLoader", "hideLoader", "hideLoaderInstantly", "showForceLoginConfirmationDialog", "trackAction", "Landroid/view/View;", "view", "showRequestBiometricUseDialog", "(Landroid/view/View;)V", "startAuthenticationRequest", "proceedLogin", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/content/Context;", "context", "onAttach", "(Landroid/content/Context;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "trackState", "Lcom/disney/cruise/disneycruise/onboard/authentication/AuthenticationFragment$OnAuthenticationListener;", "mListener", "Lcom/disney/cruise/disneycruise/onboard/authentication/AuthenticationFragment$OnAuthenticationListener;", "Lcom/disney/cruise/disneycruise/analytics/MyAccountMetricsAnalytics;", "myAccountMetricsAnalytics", "Lcom/disney/cruise/disneycruise/analytics/MyAccountMetricsAnalytics;", "Landroid/widget/Button;", "sequentialButton", "Landroid/widget/Button;", "Lcom/go/disney/disneycruise/widget/ContentLoadingDialog;", "loaderDialog", "Lcom/go/disney/disneycruise/widget/ContentLoadingDialog;", "Lcom/disney/cruise/disneycruise/onboard/authentication/viewmodel/AuthenticationViewModel;", "authenticationViewModel", "Lcom/disney/cruise/disneycruise/onboard/authentication/viewmodel/AuthenticationViewModel;", "Lcom/go/disney/disneycruise/onboard/pin/ui/viewmodel/PinViewModel;", "pinViewModel", "Lcom/go/disney/disneycruise/onboard/pin/ui/viewmodel/PinViewModel;", "Lcom/disney/cruise/disneycruise/onboard/authentication/viewmodel/LoadAtHomeDataViewModel;", "loadAtHomeDataViewModel", "Lcom/disney/cruise/disneycruise/onboard/authentication/viewmodel/LoadAtHomeDataViewModel;", "Lcom/go/disney/disneycruise/data/model/AtHomeToOnboardLoginData;", "savedAtHomeData", "Lcom/go/disney/disneycruise/data/model/AtHomeToOnboardLoginData;", "biometricsEnabled", "Z", "deviceCredentialsEnabled", "biometricsAccepted", "Ljava/lang/Boolean;", "atHomeDataMatch", "Lcom/go/disney/disneycruise/onboard/remote/RemoteConfig;", "remoteConfig", "Lcom/go/disney/disneycruise/onboard/remote/RemoteConfig;", "getRemoteConfig", "()Lcom/go/disney/disneycruise/onboard/remote/RemoteConfig;", "setRemoteConfig", "(Lcom/go/disney/disneycruise/onboard/remote/RemoteConfig;)V", "Lcom/disney/cruise/disneycruise/adapters/AuthenticationAdapter;", "adapter$delegate", "Lkotlin/Lazy;", "getAdapter", "()Lcom/disney/cruise/disneycruise/adapters/AuthenticationAdapter;", "adapter", "Lcom/disney/cruise/disneycruise/onboard/authentication/viewmodel/AuthenticationViewModelFactory;", "authenticationViewModelFactory", "Lcom/disney/cruise/disneycruise/onboard/authentication/viewmodel/AuthenticationViewModelFactory;", "getAuthenticationViewModelFactory", "()Lcom/disney/cruise/disneycruise/onboard/authentication/viewmodel/AuthenticationViewModelFactory;", "setAuthenticationViewModelFactory", "(Lcom/disney/cruise/disneycruise/onboard/authentication/viewmodel/AuthenticationViewModelFactory;)V", "Lcom/disney/cruise/disneycruise/onboard/authentication/viewmodel/LoadAtHomeDataViewModelFactory;", "loadAtHomeDataViewModelFactory", "Lcom/disney/cruise/disneycruise/onboard/authentication/viewmodel/LoadAtHomeDataViewModelFactory;", "getLoadAtHomeDataViewModelFactory", "()Lcom/disney/cruise/disneycruise/onboard/authentication/viewmodel/LoadAtHomeDataViewModelFactory;", "setLoadAtHomeDataViewModelFactory", "(Lcom/disney/cruise/disneycruise/onboard/authentication/viewmodel/LoadAtHomeDataViewModelFactory;)V", "Companion", "OnAuthenticationListener", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AuthenticationFragment extends BaseFragment {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final String TAG = AuthenticationFragment.class.getSimpleName();

    /* JADX INFO: renamed from: adapter$delegate, reason: from kotlin metadata */
    private final Lazy adapter = LazyKt.lazy(new Function0() { // from class: com.disney.cruise.disneycruise.onboard.authentication.AuthenticationFragment$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return AuthenticationFragment.adapter_delegate$lambda$0(this.f$0);
        }
    });
    private boolean atHomeDataMatch;
    private AuthenticationViewModel authenticationViewModel;

    @Inject
    public AuthenticationViewModelFactory authenticationViewModelFactory;
    private Boolean biometricsAccepted;
    private boolean biometricsEnabled;
    private boolean deviceCredentialsEnabled;
    private LoadAtHomeDataViewModel loadAtHomeDataViewModel;

    @Inject
    public LoadAtHomeDataViewModelFactory loadAtHomeDataViewModelFactory;
    private ContentLoadingDialog loaderDialog;
    private OnAuthenticationListener mListener;
    private MyAccountMetricsAnalytics myAccountMetricsAnalytics;
    private PinViewModel pinViewModel;

    @Inject
    public RemoteConfig remoteConfig;
    private AtHomeToOnboardLoginData savedAtHomeData;
    private Button sequentialButton;

    /* JADX INFO: compiled from: AuthenticationFragment.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0003H&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0005À\u0006\u0001"}, d2 = {"Lcom/disney/cruise/disneycruise/onboard/authentication/AuthenticationFragment$OnAuthenticationListener;", "", "onAuthenticated", "", "onPinFlowStarted", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public interface OnAuthenticationListener {
        void onAuthenticated();

        void onPinFlowStarted();
    }

    /* JADX INFO: compiled from: AuthenticationFragment.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[AuthenticationViewModel.AuthenticationProcessStatus.values().length];
            try {
                iArr[AuthenticationViewModel.AuthenticationProcessStatus.SUCCESS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[AuthenticationViewModel.AuthenticationProcessStatus.CONFLICT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[AuthenticationViewModel.AuthenticationProcessStatus.ADULT_ERROR.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[AuthenticationViewModel.AuthenticationProcessStatus.MINOR_ERROR.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[AuthenticationViewModel.AuthenticationProcessStatus.GENERAL_ERROR.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[AuthenticationAdapter.FormType.values().length];
            try {
                iArr2[AuthenticationAdapter.FormType.UNDER_THIRTEEN.ordinal()] = 1;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[AuthenticationAdapter.FormType.THIRTEEN_PLUS.ordinal()] = 2;
            } catch (NoSuchFieldError unused7) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    public final RemoteConfig getRemoteConfig() {
        RemoteConfig remoteConfig = this.remoteConfig;
        if (remoteConfig != null) {
            return remoteConfig;
        }
        Intrinsics.throwUninitializedPropertyAccessException("remoteConfig");
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final AuthenticationAdapter adapter_delegate$lambda$0(AuthenticationFragment authenticationFragment) {
        return new AuthenticationAdapter(authenticationFragment.getRemoteConfig(), authenticationFragment.savedAtHomeData);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final AuthenticationAdapter getAdapter() {
        return (AuthenticationAdapter) this.adapter.getValue();
    }

    public final AuthenticationViewModelFactory getAuthenticationViewModelFactory() {
        AuthenticationViewModelFactory authenticationViewModelFactory = this.authenticationViewModelFactory;
        if (authenticationViewModelFactory != null) {
            return authenticationViewModelFactory;
        }
        Intrinsics.throwUninitializedPropertyAccessException("authenticationViewModelFactory");
        return null;
    }

    public final LoadAtHomeDataViewModelFactory getLoadAtHomeDataViewModelFactory() {
        LoadAtHomeDataViewModelFactory loadAtHomeDataViewModelFactory = this.loadAtHomeDataViewModelFactory;
        if (loadAtHomeDataViewModelFactory != null) {
            return loadAtHomeDataViewModelFactory;
        }
        Intrinsics.throwUninitializedPropertyAccessException("loadAtHomeDataViewModelFactory");
        return null;
    }

    @Override // com.go.disney.disneycruise.onboard.app.BaseFragment, com.go.disney.disneycruise.app.DclFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        LoadAtHomeDataViewModel loadAtHomeDataViewModel;
        super.onCreate(savedInstanceState);
        DclOnBoardCommonsComponent commonsComponent = InjectorKt.getCommonsComponent(this);
        DclOnBoardPinComponent pinComponent = com.go.disney.disneycruise.onboard.pin.di.InjectorKt.getPinComponent(this);
        Application application = requireActivity().getApplication();
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.disney.cruise.disneycruise.DclApplication");
        ((DclApplication) application).getDclOnBoardAuthenticationComponent().inject(this);
        OnBoardMetricsAnalyticsHelper onBoardMetricsAnalyticsHelperProvideOnBoardMetricsAnalyticsHelper = commonsComponent.provideOnBoardMetricsAnalyticsHelper();
        Intrinsics.checkNotNullExpressionValue(onBoardMetricsAnalyticsHelperProvideOnBoardMetricsAnalyticsHelper, "provideOnBoardMetricsAnalyticsHelper(...)");
        this.myAccountMetricsAnalytics = new MyAccountMetricsAnalytics(onBoardMetricsAnalyticsHelperProvideOnBoardMetricsAnalyticsHelper);
        this.authenticationViewModel = (AuthenticationViewModel) ViewModelProviders.of(this, getAuthenticationViewModelFactory()).get(AuthenticationViewModel.class);
        LoadAtHomeDataViewModel loadAtHomeDataViewModel2 = (LoadAtHomeDataViewModel) ViewModelProviders.of(this, getLoadAtHomeDataViewModelFactory()).get(LoadAtHomeDataViewModel.class);
        this.loadAtHomeDataViewModel = loadAtHomeDataViewModel2;
        LoadAtHomeDataViewModel loadAtHomeDataViewModel3 = null;
        if (loadAtHomeDataViewModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("loadAtHomeDataViewModel");
            loadAtHomeDataViewModel2 = null;
        }
        this.savedAtHomeData = loadAtHomeDataViewModel2.getSavedAtHomeData();
        LoadAtHomeDataViewModel loadAtHomeDataViewModel4 = this.loadAtHomeDataViewModel;
        if (loadAtHomeDataViewModel4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("loadAtHomeDataViewModel");
            loadAtHomeDataViewModel4 = null;
        }
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        this.biometricsEnabled = loadAtHomeDataViewModel4.hasBiometricToAuth(contextRequireContext);
        LoadAtHomeDataViewModel loadAtHomeDataViewModel5 = this.loadAtHomeDataViewModel;
        if (loadAtHomeDataViewModel5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("loadAtHomeDataViewModel");
            loadAtHomeDataViewModel5 = null;
        }
        Context contextRequireContext2 = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext2, "requireContext(...)");
        this.deviceCredentialsEnabled = loadAtHomeDataViewModel5.hasDeviceCredentialsToAuth(contextRequireContext2);
        PinViewModel pinViewModel = (PinViewModel) ViewModelProviders.of(this, pinComponent.providePinViewModelFactory()).get(PinViewModel.class);
        this.pinViewModel = pinViewModel;
        if (pinViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pinViewModel");
            pinViewModel = null;
        }
        pinViewModel.getActionsLiveData().observe(this, new Observer() { // from class: com.disney.cruise.disneycruise.onboard.authentication.AuthenticationFragment$$ExternalSyntheticLambda2
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                AuthenticationFragment.onCreate$lambda$1(this.f$0, (PinUiModel) obj);
            }
        });
        getAdapter().setOnFormStateChangeListener(new AuthenticationAdapter.OnFormStateChangeListener() { // from class: com.disney.cruise.disneycruise.onboard.authentication.AuthenticationFragment.onCreate.2
            @Override // com.disney.cruise.disneycruise.adapters.AuthenticationAdapter.OnFormStateChangeListener
            public void onFormFieldSelected() {
                AuthenticationFragment.this.hideCurrentErrorBanner();
            }

            @Override // com.disney.cruise.disneycruise.adapters.AuthenticationAdapter.OnFormStateChangeListener
            public void onFormStateChanged(boolean completed) {
                String string;
                if (completed) {
                    string = AuthenticationFragment.this.getString(R$string.authentication_link_reservation_button);
                    Intrinsics.checkNotNull(string);
                } else {
                    string = AuthenticationFragment.this.getString(R$string.authentication_accessibility_link_reservation_disabled);
                    Intrinsics.checkNotNull(string);
                }
                Button button = AuthenticationFragment.this.sequentialButton;
                Button button2 = null;
                if (button == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("sequentialButton");
                    button = null;
                }
                button.setContentDescription(string);
                Button button3 = AuthenticationFragment.this.sequentialButton;
                if (button3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("sequentialButton");
                } else {
                    button2 = button3;
                }
                button2.setEnabled(completed);
            }

            @Override // com.disney.cruise.disneycruise.adapters.AuthenticationAdapter.OnFormStateChangeListener
            public void onHandledException(Exception e) {
                Intrinsics.checkNotNullParameter(e, "e");
                MyAccountMetricsAnalytics myAccountMetricsAnalytics = AuthenticationFragment.this.myAccountMetricsAnalytics;
                if (myAccountMetricsAnalytics != null) {
                    myAccountMetricsAnalytics.recordHandledException(e);
                }
            }
        });
        AuthenticationViewModel authenticationViewModel = this.authenticationViewModel;
        if (authenticationViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("authenticationViewModel");
            authenticationViewModel = null;
        }
        authenticationViewModel.getAuthenticationProcessStatusLiveData().observe(this, new AuthenticationFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.cruise.disneycruise.onboard.authentication.AuthenticationFragment$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return AuthenticationFragment.onCreate$lambda$2(this.f$0, (AuthenticationViewModel.AuthenticationProcessStatus) obj);
            }
        }));
        if (this.savedAtHomeData == null) {
            LoadAtHomeDataViewModel loadAtHomeDataViewModel6 = this.loadAtHomeDataViewModel;
            if (loadAtHomeDataViewModel6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("loadAtHomeDataViewModel");
            } else {
                loadAtHomeDataViewModel3 = loadAtHomeDataViewModel6;
            }
            loadAtHomeDataViewModel3.trackPrePopulationMatchFailed(this.biometricsEnabled, this.deviceCredentialsEnabled);
            return;
        }
        if (this.biometricsEnabled || this.deviceCredentialsEnabled) {
            this.atHomeDataMatch = true;
            LoadAtHomeDataViewModel loadAtHomeDataViewModel7 = this.loadAtHomeDataViewModel;
            if (loadAtHomeDataViewModel7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("loadAtHomeDataViewModel");
            } else {
                loadAtHomeDataViewModel3 = loadAtHomeDataViewModel7;
            }
            loadAtHomeDataViewModel3.initBiometricRequest(this, new AuthenticationCallback() { // from class: com.disney.cruise.disneycruise.onboard.authentication.AuthenticationFragment.onCreate.4
                @Override // com.go.disney.disneycruise.biometrics.AuthenticationCallback
                public void onAuthenticationError(int errorCode, CharSequence errString) {
                    Intrinsics.checkNotNullParameter(errString, "errString");
                    LoadAtHomeDataViewModel loadAtHomeDataViewModel8 = AuthenticationFragment.this.loadAtHomeDataViewModel;
                    if (loadAtHomeDataViewModel8 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("loadAtHomeDataViewModel");
                        loadAtHomeDataViewModel8 = null;
                    }
                    loadAtHomeDataViewModel8.trackPrePopulationMatch(AuthenticationFragment.this.biometricsEnabled, AuthenticationFragment.this.deviceCredentialsEnabled, AuthenticationFragment.this.biometricsAccepted, Boolean.FALSE);
                }

                @Override // com.go.disney.disneycruise.biometrics.AuthenticationCallback
                public void onAuthenticationSucceed(BiometricPrompt.AuthenticationResult result) {
                    Intrinsics.checkNotNullParameter(result, "result");
                    LoadAtHomeDataViewModel loadAtHomeDataViewModel8 = AuthenticationFragment.this.loadAtHomeDataViewModel;
                    if (loadAtHomeDataViewModel8 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("loadAtHomeDataViewModel");
                        loadAtHomeDataViewModel8 = null;
                    }
                    loadAtHomeDataViewModel8.trackPrePopulationMatch(AuthenticationFragment.this.biometricsEnabled, AuthenticationFragment.this.deviceCredentialsEnabled, AuthenticationFragment.this.biometricsAccepted, Boolean.TRUE);
                    AuthenticationFragment.this.getAdapter().prepopulateData();
                }

                @Override // com.go.disney.disneycruise.biometrics.AuthenticationCallback
                public void onAuthenticationFailed() {
                    LoadAtHomeDataViewModel loadAtHomeDataViewModel8 = AuthenticationFragment.this.loadAtHomeDataViewModel;
                    if (loadAtHomeDataViewModel8 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("loadAtHomeDataViewModel");
                        loadAtHomeDataViewModel8 = null;
                    }
                    loadAtHomeDataViewModel8.trackPrePopulationMatch(AuthenticationFragment.this.biometricsEnabled, AuthenticationFragment.this.deviceCredentialsEnabled, AuthenticationFragment.this.biometricsAccepted, Boolean.FALSE);
                }
            });
            return;
        }
        this.atHomeDataMatch = true;
        LoadAtHomeDataViewModel loadAtHomeDataViewModel8 = this.loadAtHomeDataViewModel;
        if (loadAtHomeDataViewModel8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("loadAtHomeDataViewModel");
            loadAtHomeDataViewModel = null;
        } else {
            loadAtHomeDataViewModel = loadAtHomeDataViewModel8;
        }
        LoadAtHomeDataViewModel.trackPrePopulationMatch$default(loadAtHomeDataViewModel, this.biometricsEnabled, this.deviceCredentialsEnabled, null, null, 12, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreate$lambda$1(AuthenticationFragment authenticationFragment, PinUiModel pinUiModel) {
        if (pinUiModel instanceof PinUiModel.ShowPinCreation) {
            authenticationFragment.processPinScreenResult(((PinUiModel.ShowPinCreation) pinUiModel).getLaunch());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreate$lambda$2(AuthenticationFragment authenticationFragment, AuthenticationViewModel.AuthenticationProcessStatus authenticationProcessStatus) {
        authenticationFragment.processAuthenticationStatus(authenticationProcessStatus);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.go.disney.disneycruise.app.DclFragment, androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.onAttach(context);
        if (context instanceof OnAuthenticationListener) {
            this.mListener = (OnAuthenticationListener) context;
            return;
        }
        throw new RuntimeException(context + " must implement OnAuthenticationListener");
    }

    private final void processAuthenticationStatus(AuthenticationViewModel.AuthenticationProcessStatus authenticationProcessStatus) {
        int i = authenticationProcessStatus == null ? -1 : WhenMappings.$EnumSwitchMapping$0[authenticationProcessStatus.ordinal()];
        if (i == 1) {
            PinViewModel pinViewModel = this.pinViewModel;
            if (pinViewModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("pinViewModel");
                pinViewModel = null;
            }
            pinViewModel.onAuthenticationFinished();
            return;
        }
        if (i == 2) {
            showForceLoginConfirmationDialog();
            return;
        }
        if (i == 3) {
            hideLoaderInstantly();
            showServiceErrorBannerModal(R$string.authentication_thirteen_plus_response_error_message, R$string.authentication_thirteen_plus_response_error_message_accessibility);
        } else if (i == 4) {
            hideLoaderInstantly();
            showServiceErrorBannerModal(R$string.authentication_under_thirteen_response_error_message);
        } else {
            if (i != 5) {
                return;
            }
            hideLoaderInstantly();
            showGeneralServiceErrorBannerModal();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return inflater.inflate(R$layout.fragment_authentication, container, false);
    }

    @Override // com.go.disney.disneycruise.app.DclFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        final LinearLayout linearLayout = (LinearLayout) view.findViewById(R$id.authentication_contanier);
        RecyclerView recyclerView = (RecyclerView) view.findViewById(R$id.authentication_recyclerView);
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        recyclerView.setAdapter(getAdapter());
        Button button = (Button) view.findViewById(R$id.authentication_sequential_button);
        this.sequentialButton = button;
        Button button2 = null;
        if (button == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sequentialButton");
            button = null;
        }
        button.setEnabled(false);
        Button button3 = this.sequentialButton;
        if (button3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sequentialButton");
        } else {
            button2 = button3;
        }
        button2.setOnClickListener(new View.OnClickListener() { // from class: com.disney.cruise.disneycruise.onboard.authentication.AuthenticationFragment$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                AuthenticationFragment.onViewCreated$lambda$3(this.f$0, linearLayout, view2);
            }
        });
        ContentLoadingDialog contentLoadingDialog = new ContentLoadingDialog(getContext());
        contentLoadingDialog.setMessage(R$string.loading);
        contentLoadingDialog.setCancelable(false);
        contentLoadingDialog.setPosition(ContentLoadingDialog.Position.BOTTOM);
        contentLoadingDialog.setCancelable(false);
        this.loaderDialog = contentLoadingDialog;
        if (this.savedAtHomeData != null) {
            if (this.biometricsEnabled) {
                showRequestBiometricUseDialog(view);
            } else if (this.deviceCredentialsEnabled) {
                startAuthenticationRequest(view);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onViewCreated$lambda$3(AuthenticationFragment authenticationFragment, LinearLayout linearLayout, View view) {
        AuthenticationViewModel authenticationViewModel;
        authenticationFragment.trackAction();
        if (authenticationFragment.isConnectedToShipNetwork()) {
            linearLayout.requestFocus();
            authenticationFragment.showLoader();
            AuthenticationAdapter.FormType formType = authenticationFragment.getAdapter().getFormType();
            int i = formType == null ? -1 : WhenMappings.$EnumSwitchMapping$1[formType.ordinal()];
            AuthenticationViewModel authenticationViewModel2 = null;
            if (i == 1) {
                AuthenticationViewModel authenticationViewModel3 = authenticationFragment.authenticationViewModel;
                if (authenticationViewModel3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("authenticationViewModel");
                } else {
                    authenticationViewModel2 = authenticationViewModel3;
                }
                authenticationViewModel2.attemptLoginMinor(Long.valueOf(authenticationFragment.getAdapter().getPermissionPin()));
                return;
            }
            if (i != 2) {
                return;
            }
            AuthenticationViewModel authenticationViewModel4 = authenticationFragment.authenticationViewModel;
            if (authenticationViewModel4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("authenticationViewModel");
                authenticationViewModel = null;
            } else {
                authenticationViewModel = authenticationViewModel4;
            }
            authenticationViewModel.attemptLogin(authenticationFragment.getAdapter().getBirthDate().getTime(), authenticationFragment.getAdapter().getFirstName(), authenticationFragment.getAdapter().getLastName(), authenticationFragment.getAdapter().getStateroom());
            return;
        }
        authenticationFragment.showNetworkErrorBannerIfNecessary();
    }

    private final void processPinScreenResult(boolean value) {
        if (value) {
            hideLoader();
            OnAuthenticationListener onAuthenticationListener = this.mListener;
            if (onAuthenticationListener != null) {
                onAuthenticationListener.onPinFlowStarted();
                return;
            }
            return;
        }
        proceedLogin();
    }

    private final void showLoader() {
        Button button = this.sequentialButton;
        if (button == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sequentialButton");
            button = null;
        }
        button.setVisibility(4);
        ContentLoadingDialog contentLoadingDialog = this.loaderDialog;
        if (contentLoadingDialog != null) {
            contentLoadingDialog.show();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void hideLoader() {
        ContentLoadingDialog contentLoadingDialog = this.loaderDialog;
        if (contentLoadingDialog != null) {
            contentLoadingDialog.dismiss();
        }
        Button button = this.sequentialButton;
        if (button == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sequentialButton");
            button = null;
        }
        button.setVisibility(0);
    }

    private final void hideLoaderInstantly() {
        ContentLoadingDialog contentLoadingDialog = this.loaderDialog;
        if (contentLoadingDialog != null) {
            contentLoadingDialog.instantDismiss();
        }
        Button button = this.sequentialButton;
        if (button == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sequentialButton");
            button = null;
        }
        button.setVisibility(0);
    }

    private final void showForceLoginConfirmationDialog() {
        AlertDialog.Builder builder = new AlertDialog.Builder(requireContext());
        builder.setTitle(R$string.authentication_second_device_dialog_title);
        builder.setMessage(R$string.authentication_second_device_dialog_message);
        builder.setCancelable(false);
        builder.setPositiveButton(R$string.authentication_second_device_dialog_positive_text, new DialogInterface.OnClickListener() { // from class: com.disney.cruise.disneycruise.onboard.authentication.AuthenticationFragment$$ExternalSyntheticLambda4
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                AuthenticationFragment.showForceLoginConfirmationDialog$lambda$5(this.f$0, dialogInterface, i);
            }
        });
        builder.setNegativeButton(R$string.authentication_second_device_dialog_negative_text, new DialogInterface.OnClickListener() { // from class: com.disney.cruise.disneycruise.onboard.authentication.AuthenticationFragment$$ExternalSyntheticLambda5
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                this.f$0.hideLoader();
            }
        });
        AlertDialog alertDialogCreate = builder.create();
        Intrinsics.checkNotNullExpressionValue(alertDialogCreate, "create(...)");
        alertDialogCreate.show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showForceLoginConfirmationDialog$lambda$5(AuthenticationFragment authenticationFragment, DialogInterface dialogInterface, int i) {
        AuthenticationViewModel authenticationViewModel = authenticationFragment.authenticationViewModel;
        if (authenticationViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("authenticationViewModel");
            authenticationViewModel = null;
        }
        authenticationViewModel.forceLogin();
    }

    private final void trackAction() {
        AuthenticationViewModel authenticationViewModel = this.authenticationViewModel;
        if (authenticationViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("authenticationViewModel");
            authenticationViewModel = null;
        }
        authenticationViewModel.trackAnalyticsAction(TAG, this.atHomeDataMatch);
    }

    private final void showRequestBiometricUseDialog(final View view) {
        new android.app.AlertDialog.Builder(requireContext()).setTitle(com.go.disney.disneycruise.R$string.request_biometric_usage_title).setMessage(com.go.disney.disneycruise.R$string.request_biometric_usage_message).setCancelable(false).setPositiveButton(com.go.disney.disneycruise.R$string.request_biometric_usage_allow_button, new DialogInterface.OnClickListener() { // from class: com.disney.cruise.disneycruise.onboard.authentication.AuthenticationFragment$$ExternalSyntheticLambda7
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                AuthenticationFragment.showRequestBiometricUseDialog$lambda$7(this.f$0, view, dialogInterface, i);
            }
        }).setNegativeButton(com.go.disney.disneycruise.R$string.request_biometric_usage_cancel_button, new DialogInterface.OnClickListener() { // from class: com.disney.cruise.disneycruise.onboard.authentication.AuthenticationFragment$$ExternalSyntheticLambda8
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                AuthenticationFragment.showRequestBiometricUseDialog$lambda$8(this.f$0, dialogInterface, i);
            }
        }).create().show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showRequestBiometricUseDialog$lambda$7(AuthenticationFragment authenticationFragment, View view, DialogInterface dialogInterface, int i) {
        authenticationFragment.biometricsAccepted = Boolean.TRUE;
        authenticationFragment.startAuthenticationRequest(view);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showRequestBiometricUseDialog$lambda$8(AuthenticationFragment authenticationFragment, DialogInterface dialogInterface, int i) {
        LoadAtHomeDataViewModel loadAtHomeDataViewModel = authenticationFragment.loadAtHomeDataViewModel;
        if (loadAtHomeDataViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("loadAtHomeDataViewModel");
            loadAtHomeDataViewModel = null;
        }
        LoadAtHomeDataViewModel.trackPrePopulationMatch$default(loadAtHomeDataViewModel, authenticationFragment.biometricsEnabled, authenticationFragment.deviceCredentialsEnabled, Boolean.FALSE, null, 8, null);
        dialogInterface.dismiss();
    }

    private final void startAuthenticationRequest(View view) {
        view.postDelayed(new Runnable() { // from class: com.disney.cruise.disneycruise.onboard.authentication.AuthenticationFragment$$ExternalSyntheticLambda6
            @Override // java.lang.Runnable
            public final void run() {
                AuthenticationFragment.startAuthenticationRequest$lambda$9(this.f$0);
            }
        }, 1000L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void startAuthenticationRequest$lambda$9(AuthenticationFragment authenticationFragment) {
        if (authenticationFragment.isAdded() && authenticationFragment.isVisible()) {
            LoadAtHomeDataViewModel loadAtHomeDataViewModel = authenticationFragment.loadAtHomeDataViewModel;
            if (loadAtHomeDataViewModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("loadAtHomeDataViewModel");
                loadAtHomeDataViewModel = null;
            }
            loadAtHomeDataViewModel.startBiometricRequest();
        }
    }

    private final void proceedLogin() {
        hideLoader();
        OnAuthenticationListener onAuthenticationListener = this.mListener;
        if (onAuthenticationListener != null) {
            onAuthenticationListener.onAuthenticated();
        }
    }

    @Override // com.go.disney.disneycruise.onboard.app.BaseFragment
    protected void trackState() {
        AuthenticationViewModel authenticationViewModel = this.authenticationViewModel;
        if (authenticationViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("authenticationViewModel");
            authenticationViewModel = null;
        }
        authenticationViewModel.trackAnalyticsState(TAG, this.atHomeDataMatch);
    }

    /* JADX INFO: compiled from: AuthenticationFragment.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\b\u001a\u00020\tR\u0018\u0010\u0004\u001a\n \u0006*\u0004\u0018\u00010\u00050\u0005X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0007¨\u0006\n"}, d2 = {"Lcom/disney/cruise/disneycruise/onboard/authentication/AuthenticationFragment$Companion;", "", "<init>", "()V", "TAG", "", "kotlin.jvm.PlatformType", "Ljava/lang/String;", "newInstance", "Lcom/disney/cruise/disneycruise/onboard/authentication/AuthenticationFragment;", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final AuthenticationFragment newInstance() {
            return new AuthenticationFragment();
        }
    }
}
