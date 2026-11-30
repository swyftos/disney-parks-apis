package com.disney.cruise.disneycruise.onboard.authentication;

import android.app.AlertDialog;
import android.app.Application;
import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.DecelerateInterpolator;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.biometric.BiometricPrompt;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.cruise.disneycruise.DclApplication;
import com.disney.cruise.disneycruise.R$layout;
import com.disney.cruise.disneycruise.R$string;
import com.disney.cruise.disneycruise.activities.LandingPageActivity;
import com.disney.cruise.disneycruise.adapters.LinkStateroomAdapter;
import com.disney.cruise.disneycruise.fragments.MinorPermissionsTutorialFragment;
import com.disney.cruise.disneycruise.onboard.authentication.viewmodel.LinkStateroomViewModel;
import com.disney.cruise.disneycruise.onboard.authentication.viewmodel.LinkStateroomViewModelFactory;
import com.disney.cruise.disneycruise.onboard.authentication.viewmodel.LoadAtHomeDataViewModel;
import com.disney.cruise.disneycruise.onboard.authentication.viewmodel.LoadAtHomeDataViewModelFactory;
import com.disney.wdpro.aligator.NavigationEntry;
import com.disney.wdpro.aligator.Navigator;
import com.go.disney.disneycruise.R$id;
import com.go.disney.disneycruise.biometrics.AuthenticationCallback;
import com.go.disney.disneycruise.data.model.AtHomeToOnboardLoginData;
import com.go.disney.disneycruise.data.model.Resource;
import com.go.disney.disneycruise.di.DclCommonsComponentProvider;
import com.go.disney.disneycruise.onboard.R;
import com.go.disney.disneycruise.onboard.app.BaseFragment;
import com.go.disney.disneycruise.onboard.childpermission.ui.listener.OnLinkStateroomListener;
import com.go.disney.disneycruise.onboard.childpermission.ui.viewmodel.ChildPermissionToggleViewModel;
import com.go.disney.disneycruise.onboard.pin.data.model.PinUiModel;
import com.go.disney.disneycruise.onboard.pin.di.InjectorKt;
import com.go.disney.disneycruise.onboard.pin.ui.viewmodel.PinViewModel;
import com.go.disney.disneycruise.onboard.remote.RemoteConfig;
import com.go.disney.disneycruise.settings.ShipTimeCache;
import com.go.disney.disneycruise.widget.ContentLoadingDialog;
import java.util.Calendar;
import javax.inject.Inject;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LinkStateroomFragment.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000Þ\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 \u0084\u00012\u00020\u0001:\u0002\u0084\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0003J\u001d\u0010\n\u001a\u00020\u00042\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0019\u0010\u000e\u001a\u00020\u00042\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0014\u0010\u0003J\u000f\u0010\u0015\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0015\u0010\u0003J\u000f\u0010\u0016\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0016\u0010\u0003J\u000f\u0010\u0017\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0017\u0010\u0003J\u000f\u0010\u0018\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0018\u0010\u0003J\u000f\u0010\u0019\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0019\u0010\u0003J\u0017\u0010\u001c\u001a\u00020\u00042\u0006\u0010\u001b\u001a\u00020\u001aH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010\u001e\u001a\u00020\u00042\u0006\u0010\u001b\u001a\u00020\u001aH\u0002¢\u0006\u0004\b\u001e\u0010\u001dJ\u000f\u0010\u001f\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u001f\u0010\u0003J\u000f\u0010 \u001a\u00020\u0004H\u0002¢\u0006\u0004\b \u0010\u0003J\u000f\u0010!\u001a\u00020\u0004H\u0002¢\u0006\u0004\b!\u0010\u0003J\u000f\u0010\"\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\"\u0010\u0003J\u000f\u0010#\u001a\u00020\u0004H\u0002¢\u0006\u0004\b#\u0010\u0003J\u000f\u0010$\u001a\u00020\u0004H\u0002¢\u0006\u0004\b$\u0010\u0003J\u0019\u0010&\u001a\u00020\u00042\b\u0010\u001b\u001a\u0004\u0018\u00010%H\u0002¢\u0006\u0004\b&\u0010'J\u0019\u0010*\u001a\u00020\u00042\b\u0010)\u001a\u0004\u0018\u00010(H\u0016¢\u0006\u0004\b*\u0010+J\u0017\u0010.\u001a\u00020\u00042\u0006\u0010-\u001a\u00020,H\u0016¢\u0006\u0004\b.\u0010/J-\u00104\u001a\u0004\u0018\u00010\u001a2\u0006\u00101\u001a\u0002002\b\u00103\u001a\u0004\u0018\u0001022\b\u0010)\u001a\u0004\u0018\u00010(H\u0016¢\u0006\u0004\b4\u00105J!\u00106\u001a\u00020\u00042\u0006\u0010\u001b\u001a\u00020\u001a2\b\u0010)\u001a\u0004\u0018\u00010(H\u0016¢\u0006\u0004\b6\u00107J\u000f\u00108\u001a\u00020\u0004H\u0014¢\u0006\u0004\b8\u0010\u0003R\u0018\u0010:\u001a\u0004\u0018\u0001098\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b:\u0010;R\u0018\u0010=\u001a\u0004\u0018\u00010<8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b=\u0010>R\u0018\u0010@\u001a\u0004\u0018\u00010?8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b@\u0010AR\u0016\u0010C\u001a\u00020B8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bC\u0010DR\u0016\u0010F\u001a\u00020E8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bF\u0010GR\u0018\u0010I\u001a\u0004\u0018\u00010H8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bI\u0010JR\u0018\u0010L\u001a\u0004\u0018\u00010K8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bL\u0010MR\u0016\u0010O\u001a\u00020N8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bO\u0010PR\u0018\u0010R\u001a\u0004\u0018\u00010Q8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bR\u0010SR\u0016\u0010T\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bT\u0010UR\u0016\u0010V\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bV\u0010UR\u0018\u0010W\u001a\u0004\u0018\u00010\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bW\u0010XR\u0016\u0010Y\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bY\u0010UR\u0016\u0010[\u001a\u00020Z8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b[\u0010\\R\"\u0010^\u001a\u00020]8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b^\u0010_\u001a\u0004\b`\u0010a\"\u0004\bb\u0010cR\u001b\u0010i\u001a\u00020d8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\be\u0010f\u001a\u0004\bg\u0010hR\u001b\u0010n\u001a\u00020j8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bk\u0010f\u001a\u0004\bl\u0010mR\"\u0010p\u001a\u00020o8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bp\u0010q\u001a\u0004\br\u0010s\"\u0004\bt\u0010uR\"\u0010w\u001a\u00020v8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bw\u0010x\u001a\u0004\by\u0010z\"\u0004\b{\u0010|R&\u0010~\u001a\u00020}8\u0006@\u0006X\u0086.¢\u0006\u0016\n\u0004\b~\u0010\u007f\u001a\u0006\b\u0080\u0001\u0010\u0081\u0001\"\u0006\b\u0082\u0001\u0010\u0083\u0001¨\u0006\u0085\u0001"}, d2 = {"Lcom/disney/cruise/disneycruise/onboard/authentication/LinkStateroomFragment;", "Lcom/go/disney/disneycruise/onboard/app/BaseFragment;", "<init>", "()V", "", "showMinorErrorView", "hideMinorErrorView", "Lcom/go/disney/disneycruise/data/model/Resource$Error;", "", "status", "processResourceStatus", "(Lcom/go/disney/disneycruise/data/model/Resource$Error;)V", "Lcom/disney/cruise/disneycruise/onboard/authentication/viewmodel/LinkStateroomViewModel$AuthenticationProcessViewState;", "authenticationProcessStatus", "processAuthenticationStatus", "(Lcom/disney/cruise/disneycruise/onboard/authentication/viewmodel/LinkStateroomViewModel$AuthenticationProcessViewState;)V", "", "value", "processPinScreenResult", "(Z)V", "showLoader", "hideLoader", "hideLoaderInstantly", "showConnectivityHeader", "showForceLoginConfirmationDialog", "showAccountNotEnabledAlert", "Landroid/view/View;", "view", "showRequestBiometricUseDialog", "(Landroid/view/View;)V", "startAuthenticationRequest", "proceedLogin", "onChangeNetworkTap", "showConfirmationDialog", "onChangeNetworkConfirmed", "trackAction", "trackErrorBanner", "Landroidx/constraintlayout/widget/ConstraintLayout;", "slideInFromTop", "(Landroidx/constraintlayout/widget/ConstraintLayout;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/content/Context;", "context", "onAttach", "(Landroid/content/Context;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "trackState", "Lcom/go/disney/disneycruise/onboard/childpermission/ui/listener/OnLinkStateroomListener;", "mListener", "Lcom/go/disney/disneycruise/onboard/childpermission/ui/listener/OnLinkStateroomListener;", "Landroid/widget/Button;", "sequentialButton", "Landroid/widget/Button;", "Lcom/go/disney/disneycruise/widget/ContentLoadingDialog;", "loaderDialog", "Lcom/go/disney/disneycruise/widget/ContentLoadingDialog;", "Lcom/disney/cruise/disneycruise/onboard/authentication/viewmodel/LinkStateroomViewModel;", "linkStateroomViewModel", "Lcom/disney/cruise/disneycruise/onboard/authentication/viewmodel/LinkStateroomViewModel;", "Lcom/go/disney/disneycruise/onboard/pin/ui/viewmodel/PinViewModel;", "pinViewModel", "Lcom/go/disney/disneycruise/onboard/pin/ui/viewmodel/PinViewModel;", "Landroid/widget/LinearLayout;", "authenticationContainer", "Landroid/widget/LinearLayout;", "Landroidx/appcompat/widget/LinearLayoutCompat;", "tryAgainFooterView", "Landroidx/appcompat/widget/LinearLayoutCompat;", "Lcom/disney/cruise/disneycruise/onboard/authentication/viewmodel/LoadAtHomeDataViewModel;", "loadAtHomeDataViewModel", "Lcom/disney/cruise/disneycruise/onboard/authentication/viewmodel/LoadAtHomeDataViewModel;", "Lcom/go/disney/disneycruise/data/model/AtHomeToOnboardLoginData;", "savedAtHomeData", "Lcom/go/disney/disneycruise/data/model/AtHomeToOnboardLoginData;", "biometricsEnabled", "Z", "deviceCredentialsEnabled", "biometricsAccepted", "Ljava/lang/Boolean;", "atHomeDataMatch", "Lcom/go/disney/disneycruise/settings/ShipTimeCache;", "shipTimeCache", "Lcom/go/disney/disneycruise/settings/ShipTimeCache;", "Lcom/go/disney/disneycruise/onboard/remote/RemoteConfig;", "remoteConfig", "Lcom/go/disney/disneycruise/onboard/remote/RemoteConfig;", "getRemoteConfig", "()Lcom/go/disney/disneycruise/onboard/remote/RemoteConfig;", "setRemoteConfig", "(Lcom/go/disney/disneycruise/onboard/remote/RemoteConfig;)V", "Lcom/disney/cruise/disneycruise/adapters/LinkStateroomAdapter;", "adapter$delegate", "Lkotlin/Lazy;", "getAdapter", "()Lcom/disney/cruise/disneycruise/adapters/LinkStateroomAdapter;", "adapter", "Lcom/disney/cruise/disneycruise/fragments/MinorPermissionsTutorialFragment;", "halfStackDialog$delegate", "getHalfStackDialog", "()Lcom/disney/cruise/disneycruise/fragments/MinorPermissionsTutorialFragment;", "halfStackDialog", "Lcom/disney/cruise/disneycruise/onboard/authentication/viewmodel/LinkStateroomViewModelFactory;", "linkStateroomViewModelFactory", "Lcom/disney/cruise/disneycruise/onboard/authentication/viewmodel/LinkStateroomViewModelFactory;", "getLinkStateroomViewModelFactory", "()Lcom/disney/cruise/disneycruise/onboard/authentication/viewmodel/LinkStateroomViewModelFactory;", "setLinkStateroomViewModelFactory", "(Lcom/disney/cruise/disneycruise/onboard/authentication/viewmodel/LinkStateroomViewModelFactory;)V", "Lcom/disney/cruise/disneycruise/onboard/authentication/viewmodel/LoadAtHomeDataViewModelFactory;", "loadAtHomeDataViewModelFactory", "Lcom/disney/cruise/disneycruise/onboard/authentication/viewmodel/LoadAtHomeDataViewModelFactory;", "getLoadAtHomeDataViewModelFactory", "()Lcom/disney/cruise/disneycruise/onboard/authentication/viewmodel/LoadAtHomeDataViewModelFactory;", "setLoadAtHomeDataViewModelFactory", "(Lcom/disney/cruise/disneycruise/onboard/authentication/viewmodel/LoadAtHomeDataViewModelFactory;)V", "Lcom/disney/wdpro/aligator/Navigator;", ChildPermissionToggleViewModel.KEY_APP_NAME, "Lcom/disney/wdpro/aligator/Navigator;", "getNavigator", "()Lcom/disney/wdpro/aligator/Navigator;", "setNavigator", "(Lcom/disney/wdpro/aligator/Navigator;)V", "Companion", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class LinkStateroomFragment extends BaseFragment {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final String TAG = LinkStateroomFragment.class.getSimpleName();
    private boolean atHomeDataMatch;
    private LinearLayout authenticationContainer;
    private Boolean biometricsAccepted;
    private boolean biometricsEnabled;
    private boolean deviceCredentialsEnabled;
    private LinkStateroomViewModel linkStateroomViewModel;

    @Inject
    public LinkStateroomViewModelFactory linkStateroomViewModelFactory;
    private LoadAtHomeDataViewModel loadAtHomeDataViewModel;

    @Inject
    public LoadAtHomeDataViewModelFactory loadAtHomeDataViewModelFactory;
    private ContentLoadingDialog loaderDialog;
    private OnLinkStateroomListener mListener;
    public Navigator navigator;
    private PinViewModel pinViewModel;

    @Inject
    public RemoteConfig remoteConfig;
    private AtHomeToOnboardLoginData savedAtHomeData;
    private Button sequentialButton;
    private ShipTimeCache shipTimeCache;
    private LinearLayoutCompat tryAgainFooterView;

    /* JADX INFO: renamed from: adapter$delegate, reason: from kotlin metadata */
    private final Lazy adapter = LazyKt.lazy(new Function0() { // from class: com.disney.cruise.disneycruise.onboard.authentication.LinkStateroomFragment$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return LinkStateroomFragment.adapter_delegate$lambda$1(this.f$0);
        }
    });

    /* JADX INFO: renamed from: halfStackDialog$delegate, reason: from kotlin metadata */
    private final Lazy halfStackDialog = LazyKt.lazy(new Function0() { // from class: com.disney.cruise.disneycruise.onboard.authentication.LinkStateroomFragment$$ExternalSyntheticLambda2
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return LinkStateroomFragment.halfStackDialog_delegate$lambda$2();
        }
    });

    /* JADX INFO: compiled from: LinkStateroomFragment.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[LinkStateroomViewModel.AuthenticationProcessViewState.values().length];
            try {
                iArr[LinkStateroomViewModel.AuthenticationProcessViewState.START_CHILD_PERMISSION_FLOW.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[LinkStateroomViewModel.AuthenticationProcessViewState.START_DASHBOARD_OR_PIN_CREATION.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[LinkStateroomViewModel.AuthenticationProcessViewState.CONFLICT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[LinkStateroomViewModel.AuthenticationProcessViewState.FORBIDDEN_ERROR.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[LinkStateroomViewModel.AuthenticationProcessViewState.UNAUTHORIZED_ERROR.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[LinkStateroomViewModel.AuthenticationProcessViewState.GENERAL_ERROR.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            $EnumSwitchMapping$0 = iArr;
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
    public final LinkStateroomAdapter getAdapter() {
        return (LinkStateroomAdapter) this.adapter.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final LinkStateroomAdapter adapter_delegate$lambda$1(final LinkStateroomFragment linkStateroomFragment) {
        RemoteConfig remoteConfig = linkStateroomFragment.getRemoteConfig();
        AtHomeToOnboardLoginData atHomeToOnboardLoginData = linkStateroomFragment.savedAtHomeData;
        ShipTimeCache shipTimeCache = linkStateroomFragment.shipTimeCache;
        if (shipTimeCache == null) {
            Intrinsics.throwUninitializedPropertyAccessException("shipTimeCache");
            shipTimeCache = null;
        }
        return new LinkStateroomAdapter(remoteConfig, atHomeToOnboardLoginData, shipTimeCache, new Function0() { // from class: com.disney.cruise.disneycruise.onboard.authentication.LinkStateroomFragment$$ExternalSyntheticLambda6
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return LinkStateroomFragment.adapter_delegate$lambda$1$lambda$0(this.f$0);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit adapter_delegate$lambda$1$lambda$0(LinkStateroomFragment linkStateroomFragment) {
        linkStateroomFragment.onChangeNetworkTap();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final MinorPermissionsTutorialFragment getHalfStackDialog() {
        return (MinorPermissionsTutorialFragment) this.halfStackDialog.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MinorPermissionsTutorialFragment halfStackDialog_delegate$lambda$2() {
        return MinorPermissionsTutorialFragment.INSTANCE.newInstance();
    }

    public final LinkStateroomViewModelFactory getLinkStateroomViewModelFactory() {
        LinkStateroomViewModelFactory linkStateroomViewModelFactory = this.linkStateroomViewModelFactory;
        if (linkStateroomViewModelFactory != null) {
            return linkStateroomViewModelFactory;
        }
        Intrinsics.throwUninitializedPropertyAccessException("linkStateroomViewModelFactory");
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

    public final Navigator getNavigator() {
        Navigator navigator = this.navigator;
        if (navigator != null) {
            return navigator;
        }
        Intrinsics.throwUninitializedPropertyAccessException(ChildPermissionToggleViewModel.KEY_APP_NAME);
        return null;
    }

    public final void setNavigator(Navigator navigator) {
        Intrinsics.checkNotNullParameter(navigator, "<set-?>");
        this.navigator = navigator;
    }

    @Override // com.go.disney.disneycruise.onboard.app.BaseFragment, com.go.disney.disneycruise.app.DclFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        LoadAtHomeDataViewModel loadAtHomeDataViewModel;
        super.onCreate(savedInstanceState);
        Application application = requireActivity().getApplication();
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.disney.cruise.disneycruise.DclApplication");
        ((DclApplication) application).getDclOnBoardAuthenticationComponent().inject(this);
        this.shipTimeCache = getDclCommonsComponent().provideShipTimeCache();
        ComponentCallbacks2 application2 = requireActivity().getApplication();
        Intrinsics.checkNotNull(application2, "null cannot be cast to non-null type com.go.disney.disneycruise.di.DclCommonsComponentProvider");
        setNavigator(new Navigator(this, savedInstanceState, R$id.fragment_container, ((DclCommonsComponentProvider) application2).getDclCommonsComponent().provideNavigationListener()));
        this.linkStateroomViewModel = (LinkStateroomViewModel) ViewModelProviders.of(this, getLinkStateroomViewModelFactory()).get(LinkStateroomViewModel.class);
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
        PinViewModel pinViewModel = (PinViewModel) ViewModelProviders.of(this, InjectorKt.getPinComponent(this).providePinViewModelFactory()).get(PinViewModel.class);
        this.pinViewModel = pinViewModel;
        if (pinViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pinViewModel");
            pinViewModel = null;
        }
        pinViewModel.getActionsLiveData().observe(this, new Observer() { // from class: com.disney.cruise.disneycruise.onboard.authentication.LinkStateroomFragment$$ExternalSyntheticLambda3
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                LinkStateroomFragment.onCreate$lambda$3(this.f$0, (PinUiModel) obj);
            }
        });
        getAdapter().setOnFormStateChangeListener(new LinkStateroomAdapter.OnFormStateChangeListener() { // from class: com.disney.cruise.disneycruise.onboard.authentication.LinkStateroomFragment.onCreate.2
            @Override // com.disney.cruise.disneycruise.adapters.LinkStateroomAdapter.OnFormStateChangeListener
            public void onFormFieldSelected() {
                LinkStateroomFragment.this.hideCurrentErrorBanner();
            }

            @Override // com.disney.cruise.disneycruise.adapters.LinkStateroomAdapter.OnFormStateChangeListener
            public void onFormStateChanged(boolean completed) {
                String string;
                if (completed) {
                    LinearLayoutCompat linearLayoutCompat = LinkStateroomFragment.this.tryAgainFooterView;
                    if (linearLayoutCompat != null && linearLayoutCompat.getVisibility() == 0) {
                        Button button = LinkStateroomFragment.this.sequentialButton;
                        if (button != null) {
                            button.requestFocus();
                        }
                        string = LinkStateroomFragment.this.getString(R$string.try_again);
                        Intrinsics.checkNotNull(string);
                    } else {
                        string = LinkStateroomFragment.this.getString(R$string.authentication_link_reservation_button);
                        Intrinsics.checkNotNull(string);
                    }
                } else {
                    string = LinkStateroomFragment.this.getString(R$string.authentication_accessibility_link_reservation_disabled);
                    Intrinsics.checkNotNull(string);
                }
                Button button2 = LinkStateroomFragment.this.sequentialButton;
                if (button2 != null) {
                    button2.setContentDescription(string);
                }
                Button button3 = LinkStateroomFragment.this.sequentialButton;
                if (button3 != null) {
                    button3.setEnabled(completed);
                }
            }

            @Override // com.disney.cruise.disneycruise.adapters.LinkStateroomAdapter.OnFormStateChangeListener
            public void onHandledException(Exception e) {
                LinkStateroomViewModel linkStateroomViewModel = LinkStateroomFragment.this.linkStateroomViewModel;
                if (linkStateroomViewModel == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("linkStateroomViewModel");
                    linkStateroomViewModel = null;
                }
                linkStateroomViewModel.recordHandledException(e);
            }

            @Override // com.disney.cruise.disneycruise.adapters.LinkStateroomAdapter.OnFormStateChangeListener
            public void onViewClickListener() {
                LinkStateroomViewModel linkStateroomViewModel = null;
                if (!LinkStateroomFragment.this.getHalfStackDialog().isVisible()) {
                    LinkStateroomViewModel linkStateroomViewModel2 = LinkStateroomFragment.this.linkStateroomViewModel;
                    if (linkStateroomViewModel2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("linkStateroomViewModel");
                        linkStateroomViewModel2 = null;
                    }
                    linkStateroomViewModel2.minorLocatePermissionSettingsAction$disney_dcl_release();
                }
                LinkStateroomFragment.this.getHalfStackDialog().show(LinkStateroomFragment.this.getChildFragmentManager(), MinorPermissionsTutorialFragment.INSTANCE.getTAG());
                MinorPermissionsTutorialFragment halfStackDialog = LinkStateroomFragment.this.getHalfStackDialog();
                LinkStateroomViewModel linkStateroomViewModel3 = LinkStateroomFragment.this.linkStateroomViewModel;
                if (linkStateroomViewModel3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("linkStateroomViewModel");
                } else {
                    linkStateroomViewModel = linkStateroomViewModel3;
                }
                halfStackDialog.setViewModel(linkStateroomViewModel);
            }
        });
        LinkStateroomViewModel linkStateroomViewModel = this.linkStateroomViewModel;
        if (linkStateroomViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("linkStateroomViewModel");
            linkStateroomViewModel = null;
        }
        MediatorLiveData<LinkStateroomViewModel.AuthenticationProcessViewState> authenticationProcessViewStateLiveData = linkStateroomViewModel.getAuthenticationProcessViewStateLiveData();
        if (authenticationProcessViewStateLiveData != null) {
            authenticationProcessViewStateLiveData.observe(this, new LinkStateroomFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.cruise.disneycruise.onboard.authentication.LinkStateroomFragment$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return LinkStateroomFragment.onCreate$lambda$4(this.f$0, (LinkStateroomViewModel.AuthenticationProcessViewState) obj);
                }
            }));
        }
        LinkStateroomViewModel linkStateroomViewModel2 = this.linkStateroomViewModel;
        if (linkStateroomViewModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("linkStateroomViewModel");
            linkStateroomViewModel2 = null;
        }
        MediatorLiveData<Resource.Error<Object>> resourceStateLiveData = linkStateroomViewModel2.getResourceStateLiveData();
        if (resourceStateLiveData != null) {
            resourceStateLiveData.observe(this, new LinkStateroomFragment$sam$androidx_lifecycle_Observer$0(new AnonymousClass4(this)));
        }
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
            loadAtHomeDataViewModel3.initBiometricRequest(this, new AuthenticationCallback() { // from class: com.disney.cruise.disneycruise.onboard.authentication.LinkStateroomFragment.onCreate.5
                @Override // com.go.disney.disneycruise.biometrics.AuthenticationCallback
                public void onAuthenticationError(int errorCode, CharSequence errString) {
                    Intrinsics.checkNotNullParameter(errString, "errString");
                    LoadAtHomeDataViewModel loadAtHomeDataViewModel8 = LinkStateroomFragment.this.loadAtHomeDataViewModel;
                    if (loadAtHomeDataViewModel8 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("loadAtHomeDataViewModel");
                        loadAtHomeDataViewModel8 = null;
                    }
                    loadAtHomeDataViewModel8.trackPrePopulationMatch(LinkStateroomFragment.this.biometricsEnabled, LinkStateroomFragment.this.deviceCredentialsEnabled, LinkStateroomFragment.this.biometricsAccepted, Boolean.FALSE);
                }

                @Override // com.go.disney.disneycruise.biometrics.AuthenticationCallback
                public void onAuthenticationSucceed(BiometricPrompt.AuthenticationResult result) {
                    Intrinsics.checkNotNullParameter(result, "result");
                    LoadAtHomeDataViewModel loadAtHomeDataViewModel8 = LinkStateroomFragment.this.loadAtHomeDataViewModel;
                    LoadAtHomeDataViewModel loadAtHomeDataViewModel9 = null;
                    if (loadAtHomeDataViewModel8 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("loadAtHomeDataViewModel");
                        loadAtHomeDataViewModel8 = null;
                    }
                    BiometricPrompt.CryptoObject cryptoObject = result.getCryptoObject();
                    Context contextRequireContext3 = LinkStateroomFragment.this.requireContext();
                    Intrinsics.checkNotNullExpressionValue(contextRequireContext3, "requireContext(...)");
                    if (loadAtHomeDataViewModel8.validateCryptoObject(cryptoObject, contextRequireContext3)) {
                        LoadAtHomeDataViewModel loadAtHomeDataViewModel10 = LinkStateroomFragment.this.loadAtHomeDataViewModel;
                        if (loadAtHomeDataViewModel10 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("loadAtHomeDataViewModel");
                        } else {
                            loadAtHomeDataViewModel9 = loadAtHomeDataViewModel10;
                        }
                        loadAtHomeDataViewModel9.trackPrePopulationMatch(LinkStateroomFragment.this.biometricsEnabled, LinkStateroomFragment.this.deviceCredentialsEnabled, LinkStateroomFragment.this.biometricsAccepted, Boolean.TRUE);
                        LinkStateroomFragment.this.getAdapter().prePopulateIfThereIsSavedData();
                    }
                }

                @Override // com.go.disney.disneycruise.biometrics.AuthenticationCallback
                public void onAuthenticationFailed() {
                    LoadAtHomeDataViewModel loadAtHomeDataViewModel8 = LinkStateroomFragment.this.loadAtHomeDataViewModel;
                    if (loadAtHomeDataViewModel8 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("loadAtHomeDataViewModel");
                        loadAtHomeDataViewModel8 = null;
                    }
                    loadAtHomeDataViewModel8.trackPrePopulationMatch(LinkStateroomFragment.this.biometricsEnabled, LinkStateroomFragment.this.deviceCredentialsEnabled, LinkStateroomFragment.this.biometricsAccepted, Boolean.FALSE);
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
    public static final void onCreate$lambda$3(LinkStateroomFragment linkStateroomFragment, PinUiModel pinUiModel) {
        if (pinUiModel instanceof PinUiModel.ShowPinCreation) {
            linkStateroomFragment.processPinScreenResult(((PinUiModel.ShowPinCreation) pinUiModel).getLaunch());
        }
    }

    /* JADX INFO: renamed from: com.disney.cruise.disneycruise.onboard.authentication.LinkStateroomFragment$onCreate$4, reason: invalid class name */
    /* JADX INFO: compiled from: LinkStateroomFragment.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    /* synthetic */ class AnonymousClass4 extends FunctionReferenceImpl implements Function1<Resource.Error<Object>, Unit> {
        AnonymousClass4(Object obj) {
            super(1, obj, LinkStateroomFragment.class, "processResourceStatus", "processResourceStatus(Lcom/go/disney/disneycruise/data/model/Resource$Error;)V", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Resource.Error<Object> error) {
            invoke2(error);
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(Resource.Error<Object> p0) {
            Intrinsics.checkNotNullParameter(p0, "p0");
            ((LinkStateroomFragment) this.receiver).processResourceStatus(p0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreate$lambda$4(LinkStateroomFragment linkStateroomFragment, LinkStateroomViewModel.AuthenticationProcessViewState authenticationProcessViewState) {
        linkStateroomFragment.processAuthenticationStatus(authenticationProcessViewState);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.go.disney.disneycruise.app.DclFragment, androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.onAttach(context);
        if (context instanceof OnLinkStateroomListener) {
            this.mListener = (OnLinkStateroomListener) context;
            return;
        }
        throw new RuntimeException(context + " must implement OnLinkStateroomListener");
    }

    private final void showMinorErrorView() {
        hideLoaderInstantly();
        LinearLayoutCompat linearLayoutCompat = this.tryAgainFooterView;
        if (linearLayoutCompat != null) {
            linearLayoutCompat.setVisibility(0);
        }
        Button button = this.sequentialButton;
        if (button != null) {
            button.setText(getString(R$string.try_again));
        }
        Button button2 = this.sequentialButton;
        if (button2 != null) {
            button2.setContentDescription(getString(R$string.try_again));
        }
    }

    private final void hideMinorErrorView() {
        hideLoaderInstantly();
        getAdapter().showMandatoryComponents();
        LinearLayoutCompat linearLayoutCompat = this.tryAgainFooterView;
        if (linearLayoutCompat != null) {
            linearLayoutCompat.setVisibility(8);
        }
        Button button = this.sequentialButton;
        if (button != null) {
            button.setText(getString(R$string.authentication_link_reservation_button));
        }
        Button button2 = this.sequentialButton;
        if (button2 != null) {
            button2.setContentDescription(getString(R$string.authentication_link_reservation_button));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void processResourceStatus(Resource.Error<Object> status) {
        hideLoaderInstantly();
        showGeneralServiceErrorBannerModal(new Exception(status.getMessage()));
    }

    private final void processAuthenticationStatus(LinkStateroomViewModel.AuthenticationProcessViewState authenticationProcessStatus) {
        LinearLayoutCompat linearLayoutCompat;
        PinViewModel pinViewModel = null;
        LinkStateroomViewModel linkStateroomViewModel = null;
        switch (authenticationProcessStatus == null ? -1 : WhenMappings.$EnumSwitchMapping$0[authenticationProcessStatus.ordinal()]) {
            case 1:
                hideLoaderInstantly();
                OnLinkStateroomListener onLinkStateroomListener = this.mListener;
                if (onLinkStateroomListener != null) {
                    onLinkStateroomListener.onMinorPermissionFlowStarted();
                }
                break;
            case 2:
                hideLoaderInstantly();
                PinViewModel pinViewModel2 = this.pinViewModel;
                if (pinViewModel2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("pinViewModel");
                } else {
                    pinViewModel = pinViewModel2;
                }
                pinViewModel.onAuthenticationFinished();
                break;
            case 3:
                showForceLoginConfirmationDialog();
                break;
            case 4:
                getAdapter().showUnderThirteenErrorComponent();
                LinkStateroomViewModel linkStateroomViewModel2 = this.linkStateroomViewModel;
                if (linkStateroomViewModel2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("linkStateroomViewModel");
                    linkStateroomViewModel2 = null;
                }
                if (linkStateroomViewModel2.getCanShowAccountNotEnabledAlert() && (linearLayoutCompat = this.tryAgainFooterView) != null && linearLayoutCompat.getVisibility() == 0) {
                    hideLoaderInstantly();
                    LinkStateroomViewModel linkStateroomViewModel3 = this.linkStateroomViewModel;
                    if (linkStateroomViewModel3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("linkStateroomViewModel");
                    } else {
                        linkStateroomViewModel = linkStateroomViewModel3;
                    }
                    linkStateroomViewModel.accountNotEnabledAction$disney_dcl_release();
                    showAccountNotEnabledAlert();
                } else {
                    showMinorErrorView();
                }
                break;
            case 5:
                if (getRemoteConfig().isShipSpecificWiFiEnabled()) {
                    showConnectivityHeader();
                }
                hideMinorErrorView();
                showServiceErrorBannerModal(R$string.authentication_thirteen_plus_response_error_message, R$string.authentication_thirteen_plus_response_error_message_accessibility);
                trackErrorBanner();
                break;
            case 6:
                if (getRemoteConfig().isShipSpecificWiFiEnabled()) {
                    showConnectivityHeader();
                }
                hideLoaderInstantly();
                showGeneralServiceErrorBannerModal();
                trackErrorBanner();
                break;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewInflate = inflater.inflate(R$layout.fragment_link_stateroom, container, false);
        this.authenticationContainer = (LinearLayout) viewInflate.findViewById(com.disney.cruise.disneycruise.R$id.authentication_contanier);
        RecyclerView recyclerView = (RecyclerView) viewInflate.findViewById(com.disney.cruise.disneycruise.R$id.authentication_recyclerView);
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        recyclerView.setAdapter(getAdapter());
        return viewInflate;
    }

    @Override // com.go.disney.disneycruise.app.DclFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        this.sequentialButton = (Button) view.findViewById(com.disney.cruise.disneycruise.R$id.authentication_sequential_button);
        this.tryAgainFooterView = (LinearLayoutCompat) view.findViewById(com.disney.cruise.disneycruise.R$id.try_again_footer_view);
        Button button = this.sequentialButton;
        if (button != null) {
            button.setEnabled(false);
        }
        Button button2 = this.sequentialButton;
        if (button2 != null) {
            button2.setOnClickListener(new View.OnClickListener() { // from class: com.disney.cruise.disneycruise.onboard.authentication.LinkStateroomFragment$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    LinkStateroomFragment.onViewCreated$lambda$5(this.f$0, view2);
                }
            });
        }
        ContentLoadingDialog contentLoadingDialog = new ContentLoadingDialog(getContext());
        contentLoadingDialog.setMessage(R$string.loading);
        contentLoadingDialog.setCancelable(false);
        contentLoadingDialog.setPosition(ContentLoadingDialog.Position.BOTTOM);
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
    public static final void onViewCreated$lambda$5(LinkStateroomFragment linkStateroomFragment, View view) {
        LinkStateroomViewModel linkStateroomViewModel;
        LinearLayoutCompat linearLayoutCompat = linkStateroomFragment.tryAgainFooterView;
        if (linearLayoutCompat != null && linearLayoutCompat.getVisibility() == 0) {
            LinkStateroomViewModel linkStateroomViewModel2 = linkStateroomFragment.linkStateroomViewModel;
            if (linkStateroomViewModel2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("linkStateroomViewModel");
                linkStateroomViewModel2 = null;
            }
            linkStateroomViewModel2.tryAgainAction$disney_dcl_release();
        } else {
            linkStateroomFragment.trackAction();
        }
        if (linkStateroomFragment.isConnectedToShipNetwork()) {
            LinearLayout linearLayout = linkStateroomFragment.authenticationContainer;
            if (linearLayout != null) {
                linearLayout.requestFocus();
            }
            linkStateroomFragment.showLoader();
            LinkStateroomViewModel linkStateroomViewModel3 = linkStateroomFragment.linkStateroomViewModel;
            if (linkStateroomViewModel3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("linkStateroomViewModel");
                linkStateroomViewModel = null;
            } else {
                linkStateroomViewModel = linkStateroomViewModel3;
            }
            Calendar birthDate = linkStateroomFragment.getAdapter().getBirthDate();
            linkStateroomViewModel.attemptLogin(birthDate != null ? birthDate.getTime() : null, linkStateroomFragment.getAdapter().getFirstName(), linkStateroomFragment.getAdapter().getLastName(), linkStateroomFragment.getAdapter().getStateroom());
            return;
        }
        linkStateroomFragment.showNetworkErrorBannerIfNecessary();
    }

    private final void processPinScreenResult(boolean value) {
        if (value) {
            hideLoader();
            OnLinkStateroomListener onLinkStateroomListener = this.mListener;
            if (onLinkStateroomListener != null) {
                onLinkStateroomListener.onPinFlowStarted();
                return;
            }
            return;
        }
        proceedLogin();
    }

    private final void showLoader() {
        Button button = this.sequentialButton;
        if (button != null) {
            button.setEnabled(false);
        }
        ContentLoadingDialog contentLoadingDialog = this.loaderDialog;
        if (contentLoadingDialog != null) {
            contentLoadingDialog.show();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void hideLoader() {
        Button button = this.sequentialButton;
        if (button != null) {
            button.setEnabled(true);
        }
        ContentLoadingDialog contentLoadingDialog = this.loaderDialog;
        if (contentLoadingDialog != null) {
            contentLoadingDialog.dismiss();
        }
    }

    private final void hideLoaderInstantly() {
        ContentLoadingDialog contentLoadingDialog = this.loaderDialog;
        if (contentLoadingDialog != null) {
            contentLoadingDialog.instantDismiss();
        }
        Button button = this.sequentialButton;
        if (button != null) {
            button.setEnabled(true);
        }
    }

    private final void showConnectivityHeader() {
        View view = getView();
        ShipTimeCache shipTimeCache = null;
        ConstraintLayout constraintLayout = view != null ? (ConstraintLayout) view.findViewById(com.disney.cruise.disneycruise.R$id.link_stateroom_ship_network_layout) : null;
        if (constraintLayout == null || constraintLayout.getVisibility() != 0) {
            LinkStateroomViewModel linkStateroomViewModel = this.linkStateroomViewModel;
            if (linkStateroomViewModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("linkStateroomViewModel");
                linkStateroomViewModel = null;
            }
            ShipTimeCache shipTimeCache2 = this.shipTimeCache;
            if (shipTimeCache2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("shipTimeCache");
            } else {
                shipTimeCache = shipTimeCache2;
            }
            linkStateroomViewModel.trackWiFiInfoLoad(shipTimeCache.formattedCurrentShipName());
            slideInFromTop(constraintLayout);
        }
    }

    private final void showForceLoginConfirmationDialog() {
        AlertDialog.Builder builder = new AlertDialog.Builder(requireContext());
        builder.setTitle(R$string.authentication_second_device_dialog_title);
        builder.setMessage(R$string.authentication_second_device_dialog_message);
        builder.setCancelable(false);
        builder.setPositiveButton(R$string.authentication_second_device_dialog_positive_text, new DialogInterface.OnClickListener() { // from class: com.disney.cruise.disneycruise.onboard.authentication.LinkStateroomFragment$$ExternalSyntheticLambda11
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                LinkStateroomFragment.showForceLoginConfirmationDialog$lambda$7(this.f$0, dialogInterface, i);
            }
        });
        builder.setNegativeButton(R$string.authentication_second_device_dialog_negative_text, new DialogInterface.OnClickListener() { // from class: com.disney.cruise.disneycruise.onboard.authentication.LinkStateroomFragment$$ExternalSyntheticLambda12
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                this.f$0.hideLoader();
            }
        });
        builder.create().show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showForceLoginConfirmationDialog$lambda$7(LinkStateroomFragment linkStateroomFragment, DialogInterface dialogInterface, int i) {
        LinkStateroomViewModel linkStateroomViewModel = linkStateroomFragment.linkStateroomViewModel;
        if (linkStateroomViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("linkStateroomViewModel");
            linkStateroomViewModel = null;
        }
        linkStateroomViewModel.forceLogin();
    }

    private final void showAccountNotEnabledAlert() {
        new AlertDialog.Builder(requireContext()).setTitle(R.string.account_not_enabled).setMessage(R$string.account_not_enabled_description).setCancelable(false).setPositiveButton(com.disney.wdpro.R$string.dialog_button_ok, new DialogInterface.OnClickListener() { // from class: com.disney.cruise.disneycruise.onboard.authentication.LinkStateroomFragment$$ExternalSyntheticLambda7
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                dialogInterface.cancel();
            }
        }).create().show();
    }

    private final void showRequestBiometricUseDialog(final View view) {
        new AlertDialog.Builder(requireContext()).setTitle(com.go.disney.disneycruise.R$string.request_biometric_usage_title).setMessage(com.go.disney.disneycruise.R$string.request_biometric_usage_message).setCancelable(false).setPositiveButton(com.go.disney.disneycruise.R$string.request_biometric_usage_allow_button, new DialogInterface.OnClickListener() { // from class: com.disney.cruise.disneycruise.onboard.authentication.LinkStateroomFragment$$ExternalSyntheticLambda8
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                LinkStateroomFragment.showRequestBiometricUseDialog$lambda$10(this.f$0, view, dialogInterface, i);
            }
        }).setNegativeButton(com.go.disney.disneycruise.R$string.request_biometric_usage_cancel_button, new DialogInterface.OnClickListener() { // from class: com.disney.cruise.disneycruise.onboard.authentication.LinkStateroomFragment$$ExternalSyntheticLambda9
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                LinkStateroomFragment.showRequestBiometricUseDialog$lambda$11(this.f$0, dialogInterface, i);
            }
        }).create().show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showRequestBiometricUseDialog$lambda$10(LinkStateroomFragment linkStateroomFragment, View view, DialogInterface dialogInterface, int i) {
        linkStateroomFragment.biometricsAccepted = Boolean.TRUE;
        linkStateroomFragment.startAuthenticationRequest(view);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showRequestBiometricUseDialog$lambda$11(LinkStateroomFragment linkStateroomFragment, DialogInterface dialogInterface, int i) {
        LoadAtHomeDataViewModel loadAtHomeDataViewModel = linkStateroomFragment.loadAtHomeDataViewModel;
        if (loadAtHomeDataViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("loadAtHomeDataViewModel");
            loadAtHomeDataViewModel = null;
        }
        LoadAtHomeDataViewModel.trackPrePopulationMatch$default(loadAtHomeDataViewModel, linkStateroomFragment.biometricsEnabled, linkStateroomFragment.deviceCredentialsEnabled, Boolean.FALSE, null, 8, null);
        dialogInterface.dismiss();
    }

    private final void startAuthenticationRequest(View view) {
        view.postDelayed(new Runnable() { // from class: com.disney.cruise.disneycruise.onboard.authentication.LinkStateroomFragment$$ExternalSyntheticLambda10
            @Override // java.lang.Runnable
            public final void run() {
                LinkStateroomFragment.startAuthenticationRequest$lambda$12(this.f$0);
            }
        }, 1000L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void startAuthenticationRequest$lambda$12(LinkStateroomFragment linkStateroomFragment) {
        if (linkStateroomFragment.isAdded() && linkStateroomFragment.isVisible()) {
            LoadAtHomeDataViewModel loadAtHomeDataViewModel = linkStateroomFragment.loadAtHomeDataViewModel;
            if (loadAtHomeDataViewModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("loadAtHomeDataViewModel");
                loadAtHomeDataViewModel = null;
            }
            loadAtHomeDataViewModel.startBiometricRequest();
        }
    }

    private final void proceedLogin() {
        hideLoader();
        OnLinkStateroomListener onLinkStateroomListener = this.mListener;
        if (onLinkStateroomListener != null) {
            onLinkStateroomListener.onAuthenticated();
        }
    }

    private final void onChangeNetworkTap() {
        LinkStateroomViewModel linkStateroomViewModel = this.linkStateroomViewModel;
        if (linkStateroomViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("linkStateroomViewModel");
            linkStateroomViewModel = null;
        }
        linkStateroomViewModel.trackChangeWiFi(this.atHomeDataMatch);
        showConfirmationDialog();
    }

    private final void showConfirmationDialog() {
        TextView textView = new TextView(getContext());
        textView.setText(textView.getResources().getString(R$string.ship_specific_wifi_confirmation_title));
        textView.setTextSize(24.0f);
        textView.setPadding(60, 60, 60, 24);
        textView.setTextAppearance(android.R.style.TextAppearance.Material.Title);
        textView.setSingleLine(false);
        textView.setEllipsize(null);
        new AlertDialog.Builder(requireContext()).setCustomTitle(textView).setPositiveButton(getResources().getString(R$string.ship_specific_wifi_confirmation_positive), new DialogInterface.OnClickListener() { // from class: com.disney.cruise.disneycruise.onboard.authentication.LinkStateroomFragment$$ExternalSyntheticLambda13
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                this.f$0.onChangeNetworkConfirmed();
            }
        }).setNegativeButton(getResources().getString(R$string.ship_specific_wifi_confirmation_negative), new DialogInterface.OnClickListener() { // from class: com.disney.cruise.disneycruise.onboard.authentication.LinkStateroomFragment$$ExternalSyntheticLambda14
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                dialogInterface.dismiss();
            }
        }).setCancelable(true).show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onChangeNetworkConfirmed() {
        getParentFragmentManager().popBackStack((String) null, 1);
        Intent intent = new Intent(requireActivity(), (Class<?>) LandingPageActivity.class);
        intent.putExtra("linkYourStateroomOnChangeNetwork", true);
        getNavigator().to(intent).withAnimations(new NavigationEntry.CustomAnimations(android.R.anim.fade_in, android.R.anim.fade_out)).addFlags(268468224).navigate();
    }

    private final void trackAction() {
        LinkStateroomViewModel linkStateroomViewModel = this.linkStateroomViewModel;
        if (linkStateroomViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("linkStateroomViewModel");
            linkStateroomViewModel = null;
        }
        String TAG2 = TAG;
        Intrinsics.checkNotNullExpressionValue(TAG2, "TAG");
        linkStateroomViewModel.trackAnalyticsAction(TAG2, this.atHomeDataMatch);
    }

    @Override // com.go.disney.disneycruise.onboard.app.BaseFragment
    protected void trackState() {
        LinkStateroomViewModel linkStateroomViewModel = this.linkStateroomViewModel;
        if (linkStateroomViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("linkStateroomViewModel");
            linkStateroomViewModel = null;
        }
        String TAG2 = TAG;
        Intrinsics.checkNotNullExpressionValue(TAG2, "TAG");
        linkStateroomViewModel.trackAnalyticsState(TAG2, this.atHomeDataMatch);
    }

    private final void trackErrorBanner() {
        LinkStateroomViewModel linkStateroomViewModel = this.linkStateroomViewModel;
        if (linkStateroomViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("linkStateroomViewModel");
            linkStateroomViewModel = null;
        }
        String string = getResources().getString(R$string.authentication_thirteen_plus_response_error_message);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String string2 = getResources().getString(R$string.authentication_thirteen_plus_response_error_message_accessibility);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        linkStateroomViewModel.trackGeneralErrorBannerLoad(string, string2);
    }

    private final void slideInFromTop(final ConstraintLayout view) {
        if (view != null) {
            view.setVisibility(4);
        }
        if (view != null) {
            view.post(new Runnable() { // from class: com.disney.cruise.disneycruise.onboard.authentication.LinkStateroomFragment$$ExternalSyntheticLambda5
                @Override // java.lang.Runnable
                public final void run() {
                    LinkStateroomFragment.slideInFromTop$lambda$16(view);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void slideInFromTop$lambda$16(ConstraintLayout constraintLayout) {
        constraintLayout.setTranslationY(-constraintLayout.getHeight());
        constraintLayout.setVisibility(0);
        constraintLayout.animate().translationY(0.0f).setDuration(300L).setInterpolator(new DecelerateInterpolator()).start();
    }

    /* JADX INFO: compiled from: LinkStateroomFragment.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0010\u001a\u00020\u0011R\u0018\u0010\u0004\u001a\n \u0006*\u0004\u0018\u00010\u00050\u0005X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0007R\u000e\u0010\b\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u000bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u000eX\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/disney/cruise/disneycruise/onboard/authentication/LinkStateroomFragment$Companion;", "", "<init>", "()V", "TAG", "", "kotlin.jvm.PlatformType", "Ljava/lang/String;", "MILLIS_NETWORK_HEADER_ANIMATION", "", "TRANSLATION_NETWORK_HEADER_ANIMATION", "", "NETWORK_CONNECTIVITY_DIALOG_TEXT_SIZE", "GENERAL_MARGIN_NETWORK_CONNECTIVITY_DIALOG", "", "BOTTOM_MARGIN_NETWORK_CONNECTIVITY_DIALOG", "newInstance", "Lcom/disney/cruise/disneycruise/onboard/authentication/LinkStateroomFragment;", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final LinkStateroomFragment newInstance() {
            return new LinkStateroomFragment();
        }
    }
}
