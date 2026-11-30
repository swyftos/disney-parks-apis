package com.disney.cruise.disneycruise.feature.linkreservation;

import android.app.Application;
import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import com.disney.cruise.disneycruise.DclApplication;
import com.disney.cruise.disneycruise.R$id;
import com.disney.cruise.disneycruise.R$layout;
import com.disney.cruise.disneycruise.fragments.ShipTimeHelpFragment;
import com.disney.cruise.disneycruise.onboard.authentication.AuthenticationActivity;
import com.disney.cruise.disneycruise.viewmodels.AuthenticationStatusViewModel;
import com.disney.cruise.disneycruise.viewmodels.AuthenticationStatusViewModelFactory;
import com.disney.cruise.disneycruise.viewmodels.OnBoardFoundationActivityViewModel;
import com.disney.cruise.disneycruise.viewmodels.OnBoardFoundationActivityViewModelFactory;
import com.disney.cruise.disneycruise.views.DeactivatedMinorDialog;
import com.go.disney.disneycruise.app.navigation.DclFoundationBaseActivity;
import com.go.disney.disneycruise.app.navigation.TabValue;
import com.go.disney.disneycruise.app.navigation.viewmodels.ShipNetworkViewModel;
import com.go.disney.disneycruise.chat.presentation.activities.ChatInboxActivity;
import com.go.disney.disneycruise.common.DclViewModelFactory;
import com.go.disney.disneycruise.common.ext.KotlinExtensionsKt;
import com.go.disney.disneycruise.common.view.ChatIconBaymaxView;
import com.go.disney.disneycruise.common.view.ShipTimeClockView;
import com.go.disney.disneycruise.onboard.app.BaseFragment;
import com.go.disney.disneycruise.onboard.childpermission.ui.ChildPermissionsActivity;
import com.go.disney.disneycruise.onboard.di.DclOnBoardCommonsComponentProvider;
import com.go.disney.disneycruise.onboard.remote.RemoteConfig;
import com.go.disney.disneycruise.util.AccessibilityUtils;
import java.io.Serializable;
import javax.inject.Inject;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: LinkYourReservationFragment.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000´\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 f2\u00020\u0001:\u0001fB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0003J\u000f\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\f\u0010\rJ\u0019\u0010\u0010\u001a\u00020\u00042\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J-\u0010\u0017\u001a\u0004\u0018\u00010\u00162\u0006\u0010\u0013\u001a\u00020\u00122\b\u0010\u0015\u001a\u0004\u0018\u00010\u00142\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\b\u0017\u0010\u0018J!\u0010\u001a\u001a\u00020\u00042\u0006\u0010\u0019\u001a\u00020\u00162\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ)\u0010 \u001a\u00020\u00042\u0006\u0010\u001c\u001a\u00020\u00072\u0006\u0010\u001d\u001a\u00020\u00072\b\u0010\u001f\u001a\u0004\u0018\u00010\u001eH\u0016¢\u0006\u0004\b \u0010!J\u000f\u0010\"\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\"\u0010\u0003J\r\u0010#\u001a\u00020\u0004¢\u0006\u0004\b#\u0010\u0003R\u0016\u0010%\u001a\u00020$8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b%\u0010&R\u0016\u0010(\u001a\u00020'8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010)R(\u0010,\u001a\b\u0012\u0004\u0012\u00020+0*8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/\"\u0004\b0\u00101R\"\u00103\u001a\u0002028\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b3\u00104\u001a\u0004\b5\u00106\"\u0004\b7\u00108R\"\u0010:\u001a\u0002098\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b:\u0010;\u001a\u0004\b<\u0010=\"\u0004\b>\u0010?R#\u0010F\u001a\n A*\u0004\u0018\u00010@0@8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bB\u0010C\u001a\u0004\bD\u0010ER\u001b\u0010J\u001a\u00020+8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bG\u0010C\u001a\u0004\bH\u0010IR\u001b\u0010O\u001a\u00020K8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bL\u0010C\u001a\u0004\bM\u0010NR\u001b\u0010T\u001a\u00020P8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bQ\u0010C\u001a\u0004\bR\u0010SR\u001d\u0010Y\u001a\u0004\u0018\u00010U8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bV\u0010C\u001a\u0004\bW\u0010XR\u0018\u0010[\u001a\u0004\u0018\u00010Z8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b[\u0010\\R\u0018\u0010^\u001a\u0004\u0018\u00010]8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b^\u0010_R\u0018\u0010a\u001a\u0004\u0018\u00010`8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\ba\u0010bR\u0018\u0010d\u001a\u0004\u0018\u00010c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bd\u0010e¨\u0006g"}, d2 = {"Lcom/disney/cruise/disneycruise/feature/linkreservation/LinkYourReservationFragment;", "Lcom/go/disney/disneycruise/onboard/app/BaseFragment;", "<init>", "()V", "", "loadChat", "launchAuthenticationActivity", "", "getLayoutId", "()I", "Landroid/content/Context;", "context", "onAttach", "(Landroid/content/Context;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "requestCode", "resultCode", "Landroid/content/Intent;", "data", "onActivityResult", "(IILandroid/content/Intent;)V", "trackState", "setTextAccessibilityFocus", "Lcom/go/disney/disneycruise/app/navigation/TabValue;", "tabId", "Lcom/go/disney/disneycruise/app/navigation/TabValue;", "", "shouldShowChat", "Z", "Lcom/go/disney/disneycruise/common/DclViewModelFactory;", "Lcom/disney/cruise/disneycruise/feature/linkreservation/LinkYourReservationFragmentViewModel;", "linkYourReservationFragmentViewModelFactory", "Lcom/go/disney/disneycruise/common/DclViewModelFactory;", "getLinkYourReservationFragmentViewModelFactory", "()Lcom/go/disney/disneycruise/common/DclViewModelFactory;", "setLinkYourReservationFragmentViewModelFactory", "(Lcom/go/disney/disneycruise/common/DclViewModelFactory;)V", "Lcom/disney/cruise/disneycruise/viewmodels/OnBoardFoundationActivityViewModelFactory;", "activityViewModelFactory", "Lcom/disney/cruise/disneycruise/viewmodels/OnBoardFoundationActivityViewModelFactory;", "getActivityViewModelFactory", "()Lcom/disney/cruise/disneycruise/viewmodels/OnBoardFoundationActivityViewModelFactory;", "setActivityViewModelFactory", "(Lcom/disney/cruise/disneycruise/viewmodels/OnBoardFoundationActivityViewModelFactory;)V", "Lcom/disney/cruise/disneycruise/viewmodels/AuthenticationStatusViewModelFactory;", "authenticationStatusViewModelFactory", "Lcom/disney/cruise/disneycruise/viewmodels/AuthenticationStatusViewModelFactory;", "getAuthenticationStatusViewModelFactory", "()Lcom/disney/cruise/disneycruise/viewmodels/AuthenticationStatusViewModelFactory;", "setAuthenticationStatusViewModelFactory", "(Lcom/disney/cruise/disneycruise/viewmodels/AuthenticationStatusViewModelFactory;)V", "Lcom/go/disney/disneycruise/onboard/remote/RemoteConfig;", "kotlin.jvm.PlatformType", "remoteConfig$delegate", "Lkotlin/Lazy;", "getRemoteConfig", "()Lcom/go/disney/disneycruise/onboard/remote/RemoteConfig;", "remoteConfig", "linkYourReservationFragmentViewModel$delegate", "getLinkYourReservationFragmentViewModel", "()Lcom/disney/cruise/disneycruise/feature/linkreservation/LinkYourReservationFragmentViewModel;", "linkYourReservationFragmentViewModel", "Lcom/disney/cruise/disneycruise/viewmodels/AuthenticationStatusViewModel;", "authenticationStatusViewModel$delegate", "getAuthenticationStatusViewModel", "()Lcom/disney/cruise/disneycruise/viewmodels/AuthenticationStatusViewModel;", "authenticationStatusViewModel", "Lcom/go/disney/disneycruise/app/navigation/viewmodels/ShipNetworkViewModel;", "shipNetworkViewModel$delegate", "getShipNetworkViewModel", "()Lcom/go/disney/disneycruise/app/navigation/viewmodels/ShipNetworkViewModel;", "shipNetworkViewModel", "Lcom/disney/cruise/disneycruise/viewmodels/OnBoardFoundationActivityViewModel;", "onBoardFoundationActivityViewModel$delegate", "getOnBoardFoundationActivityViewModel", "()Lcom/disney/cruise/disneycruise/viewmodels/OnBoardFoundationActivityViewModel;", "onBoardFoundationActivityViewModel", "Lcom/go/disney/disneycruise/common/view/ShipTimeClockView;", "shipTimeClockButton", "Lcom/go/disney/disneycruise/common/view/ShipTimeClockView;", "Landroid/widget/Button;", "linkReservationButton", "Landroid/widget/Button;", "Landroid/widget/TextView;", "exploreActivityTextView", "Landroid/widget/TextView;", "Lcom/go/disney/disneycruise/common/view/ChatIconBaymaxView;", "linkYourReservationChatIcon", "Lcom/go/disney/disneycruise/common/view/ChatIconBaymaxView;", "Companion", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nLinkYourReservationFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LinkYourReservationFragment.kt\ncom/disney/cruise/disneycruise/feature/linkreservation/LinkYourReservationFragment\n+ 2 ViewModelExtensions.kt\ncom/go/disney/disneycruise/common/ext/ViewModelExtensionsKt\n+ 3 ViewModelExtensions.kt\ncom/go/disney/disneycruise/common/ext/ViewModelExtensionsKt$getViewModel$1\n*L\n1#1,236:1\n11#2,3:237\n14#2:241\n11#3:240\n*S KotlinDebug\n*F\n+ 1 LinkYourReservationFragment.kt\ncom/disney/cruise/disneycruise/feature/linkreservation/LinkYourReservationFragment\n*L\n62#1:237,3\n62#1:241\n62#1:240\n*E\n"})
public final class LinkYourReservationFragment extends BaseFragment {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    @Inject
    public OnBoardFoundationActivityViewModelFactory activityViewModelFactory;

    @Inject
    public AuthenticationStatusViewModelFactory authenticationStatusViewModelFactory;
    private TextView exploreActivityTextView;
    private Button linkReservationButton;
    private ChatIconBaymaxView linkYourReservationChatIcon;

    @Inject
    public DclViewModelFactory<LinkYourReservationFragmentViewModel> linkYourReservationFragmentViewModelFactory;
    private ShipTimeClockView shipTimeClockButton;
    private boolean shouldShowChat;
    private TabValue tabId;

    /* JADX INFO: renamed from: remoteConfig$delegate, reason: from kotlin metadata */
    private final Lazy remoteConfig = LazyKt.lazy(new Function0() { // from class: com.disney.cruise.disneycruise.feature.linkreservation.LinkYourReservationFragment$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return LinkYourReservationFragment.remoteConfig_delegate$lambda$0(this.f$0);
        }
    });

    /* JADX INFO: renamed from: linkYourReservationFragmentViewModel$delegate, reason: from kotlin metadata */
    private final Lazy linkYourReservationFragmentViewModel = KotlinExtensionsKt.lazySingleThread(new Function0() { // from class: com.disney.cruise.disneycruise.feature.linkreservation.LinkYourReservationFragment$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return LinkYourReservationFragment.linkYourReservationFragmentViewModel_delegate$lambda$1(this.f$0);
        }
    });

    /* JADX INFO: renamed from: authenticationStatusViewModel$delegate, reason: from kotlin metadata */
    private final Lazy authenticationStatusViewModel = LazyKt.lazy(new Function0() { // from class: com.disney.cruise.disneycruise.feature.linkreservation.LinkYourReservationFragment$$ExternalSyntheticLambda2
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return LinkYourReservationFragment.authenticationStatusViewModel_delegate$lambda$2(this.f$0);
        }
    });

    /* JADX INFO: renamed from: shipNetworkViewModel$delegate, reason: from kotlin metadata */
    private final Lazy shipNetworkViewModel = LazyKt.lazy(new Function0() { // from class: com.disney.cruise.disneycruise.feature.linkreservation.LinkYourReservationFragment$$ExternalSyntheticLambda3
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return LinkYourReservationFragment.shipNetworkViewModel_delegate$lambda$3(this.f$0);
        }
    });

    /* JADX INFO: renamed from: onBoardFoundationActivityViewModel$delegate, reason: from kotlin metadata */
    private final Lazy onBoardFoundationActivityViewModel = LazyKt.lazy(new Function0() { // from class: com.disney.cruise.disneycruise.feature.linkreservation.LinkYourReservationFragment$$ExternalSyntheticLambda4
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return LinkYourReservationFragment.onBoardFoundationActivityViewModel_delegate$lambda$5(this.f$0);
        }
    });

    public final DclViewModelFactory<LinkYourReservationFragmentViewModel> getLinkYourReservationFragmentViewModelFactory() {
        DclViewModelFactory<LinkYourReservationFragmentViewModel> dclViewModelFactory = this.linkYourReservationFragmentViewModelFactory;
        if (dclViewModelFactory != null) {
            return dclViewModelFactory;
        }
        Intrinsics.throwUninitializedPropertyAccessException("linkYourReservationFragmentViewModelFactory");
        return null;
    }

    public final OnBoardFoundationActivityViewModelFactory getActivityViewModelFactory() {
        OnBoardFoundationActivityViewModelFactory onBoardFoundationActivityViewModelFactory = this.activityViewModelFactory;
        if (onBoardFoundationActivityViewModelFactory != null) {
            return onBoardFoundationActivityViewModelFactory;
        }
        Intrinsics.throwUninitializedPropertyAccessException("activityViewModelFactory");
        return null;
    }

    public final AuthenticationStatusViewModelFactory getAuthenticationStatusViewModelFactory() {
        AuthenticationStatusViewModelFactory authenticationStatusViewModelFactory = this.authenticationStatusViewModelFactory;
        if (authenticationStatusViewModelFactory != null) {
            return authenticationStatusViewModelFactory;
        }
        Intrinsics.throwUninitializedPropertyAccessException("authenticationStatusViewModelFactory");
        return null;
    }

    private final RemoteConfig getRemoteConfig() {
        return (RemoteConfig) this.remoteConfig.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final RemoteConfig remoteConfig_delegate$lambda$0(LinkYourReservationFragment linkYourReservationFragment) {
        ComponentCallbacks2 application = linkYourReservationFragment.requireActivity().getApplication();
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.go.disney.disneycruise.onboard.di.DclOnBoardCommonsComponentProvider");
        return ((DclOnBoardCommonsComponentProvider) application).getDclOnBoardCommonsComponent().provideRemoteConfig();
    }

    private final LinkYourReservationFragmentViewModel getLinkYourReservationFragmentViewModel() {
        return (LinkYourReservationFragmentViewModel) this.linkYourReservationFragmentViewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final LinkYourReservationFragmentViewModel linkYourReservationFragmentViewModel_delegate$lambda$1(LinkYourReservationFragment linkYourReservationFragment) {
        return (LinkYourReservationFragmentViewModel) ViewModelProviders.of(linkYourReservationFragment, linkYourReservationFragment.getLinkYourReservationFragmentViewModelFactory()).get(LinkYourReservationFragmentViewModel.class);
    }

    private final AuthenticationStatusViewModel getAuthenticationStatusViewModel() {
        return (AuthenticationStatusViewModel) this.authenticationStatusViewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final AuthenticationStatusViewModel authenticationStatusViewModel_delegate$lambda$2(LinkYourReservationFragment linkYourReservationFragment) {
        return (AuthenticationStatusViewModel) ViewModelProviders.of(linkYourReservationFragment, linkYourReservationFragment.getAuthenticationStatusViewModelFactory()).get(AuthenticationStatusViewModel.class);
    }

    private final ShipNetworkViewModel getShipNetworkViewModel() {
        return (ShipNetworkViewModel) this.shipNetworkViewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ShipNetworkViewModel shipNetworkViewModel_delegate$lambda$3(LinkYourReservationFragment linkYourReservationFragment) {
        ShipNetworkViewModel.Companion companion = ShipNetworkViewModel.INSTANCE;
        FragmentActivity fragmentActivityRequireActivity = linkYourReservationFragment.requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        return companion.getInstance(fragmentActivityRequireActivity);
    }

    private final OnBoardFoundationActivityViewModel getOnBoardFoundationActivityViewModel() {
        return (OnBoardFoundationActivityViewModel) this.onBoardFoundationActivityViewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final OnBoardFoundationActivityViewModel onBoardFoundationActivityViewModel_delegate$lambda$5(LinkYourReservationFragment linkYourReservationFragment) {
        FragmentActivity activity = linkYourReservationFragment.getActivity();
        if (activity != null) {
            return (OnBoardFoundationActivityViewModel) ViewModelProviders.of(activity, linkYourReservationFragment.getActivityViewModelFactory()).get(OnBoardFoundationActivityViewModel.class);
        }
        return null;
    }

    @Override // com.go.disney.disneycruise.app.DclFragment, androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        Serializable serializable;
        Intrinsics.checkNotNullParameter(context, "context");
        super.onAttach(context);
        if (!(context instanceof DclFoundationBaseActivity)) {
            throw new RuntimeException("Foundation fragments need to implement DclFoundationBaseActivity");
        }
        Bundle arguments = getArguments();
        if (arguments == null || (serializable = arguments.getSerializable("tabId")) == null) {
            return;
        }
        this.tabId = (TabValue) serializable;
    }

    @Override // com.go.disney.disneycruise.onboard.app.BaseFragment, com.go.disney.disneycruise.app.DclFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Application application = requireActivity().getApplication();
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.disney.cruise.disneycruise.DclApplication");
        ((DclApplication) application).getDclOnBoardAuthenticationComponent().inject(this);
        getAuthenticationStatusViewModel().init();
        getAuthenticationStatusViewModel().getGuestStateLiveData().observe(this, new Observer() { // from class: com.disney.cruise.disneycruise.feature.linkreservation.LinkYourReservationFragment$$ExternalSyntheticLambda5
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                LinkYourReservationFragment.onCreate$lambda$7(this.f$0, (AuthenticationStatusViewModel.UserAuthenticationState) obj);
            }
        });
        getLinkYourReservationFragmentViewModel().getLinkYourReservationViewState().observe(this, new Observer() { // from class: com.disney.cruise.disneycruise.feature.linkreservation.LinkYourReservationFragment$$ExternalSyntheticLambda6
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                LinkYourReservationFragment.onCreate$lambda$8(this.f$0, (LinkYourReservationViewState) obj);
            }
        });
        if (getRemoteConfig().isShipTimeDisplayEnabled()) {
            getShipNetworkViewModel().getShipTime().observe(this, new Observer() { // from class: com.disney.cruise.disneycruise.feature.linkreservation.LinkYourReservationFragment$$ExternalSyntheticLambda7
                @Override // androidx.lifecycle.Observer
                public final void onChanged(Object obj) {
                    LinkYourReservationFragment.onCreate$lambda$9(this.f$0, (String) obj);
                }
            });
            getShipNetworkViewModel().isShipTimeErrorState().observe(this, new Observer() { // from class: com.disney.cruise.disneycruise.feature.linkreservation.LinkYourReservationFragment$$ExternalSyntheticLambda8
                @Override // androidx.lifecycle.Observer
                public final void onChanged(Object obj) {
                    LinkYourReservationFragment.onCreate$lambda$10(this.f$0, (Boolean) obj);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreate$lambda$7(LinkYourReservationFragment linkYourReservationFragment, AuthenticationStatusViewModel.UserAuthenticationState userAuthenticationState) {
        linkYourReservationFragment.getLinkYourReservationFragmentViewModel().onGuestStateChanged(userAuthenticationState);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreate$lambda$8(LinkYourReservationFragment linkYourReservationFragment, LinkYourReservationViewState linkYourReservationViewState) {
        Button button = linkYourReservationFragment.linkReservationButton;
        if (button != null) {
            button.setClickable(true);
        }
        ChatIconBaymaxView chatIconBaymaxView = linkYourReservationFragment.linkYourReservationChatIcon;
        if (chatIconBaymaxView != null) {
            chatIconBaymaxView.setClickable(true);
        }
        if (linkYourReservationViewState instanceof LinkYourReservationViewState.DeactivatedMinorState) {
            DeactivatedMinorDialog.show(linkYourReservationFragment.getContext());
        } else if (linkYourReservationViewState instanceof LinkYourReservationViewState.UnauthenticatedState) {
            linkYourReservationFragment.launchAuthenticationActivity();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreate$lambda$9(LinkYourReservationFragment linkYourReservationFragment, String shipTime) {
        Intrinsics.checkNotNullParameter(shipTime, "shipTime");
        ShipTimeClockView shipTimeClockView = linkYourReservationFragment.shipTimeClockButton;
        if (shipTimeClockView != null) {
            shipTimeClockView.setTimeString(shipTime);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreate$lambda$10(LinkYourReservationFragment linkYourReservationFragment, Boolean bool) {
        ShipTimeClockView shipTimeClockView = linkYourReservationFragment.shipTimeClockButton;
        if (shipTimeClockView != null) {
            shipTimeClockView.setErrorState(bool.booleanValue());
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return inflater.inflate(getLayoutId(), container, false);
    }

    @Override // com.go.disney.disneycruise.app.DclFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        this.shipTimeClockButton = (ShipTimeClockView) view.findViewById(R$id.shipTimeClockButton);
        this.linkReservationButton = (Button) view.findViewById(R$id.linkReservationButton);
        this.exploreActivityTextView = (TextView) view.findViewById(R$id.exploreActivityTextView);
        this.linkYourReservationChatIcon = (ChatIconBaymaxView) view.findViewById(R$id.linkYourReservationChatIcon);
        setTextAccessibilityFocus();
        Button button = this.linkReservationButton;
        if (button != null) {
            button.setOnClickListener(new View.OnClickListener() { // from class: com.disney.cruise.disneycruise.feature.linkreservation.LinkYourReservationFragment$$ExternalSyntheticLambda9
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    LinkYourReservationFragment.onViewCreated$lambda$11(this.f$0, view2);
                }
            });
        }
        if (getRemoteConfig().isShipTimeDisplayEnabled()) {
            ShipTimeClockView shipTimeClockView = this.shipTimeClockButton;
            if (shipTimeClockView != null) {
                shipTimeClockView.setClickable(true);
            }
            ShipTimeClockView shipTimeClockView2 = this.shipTimeClockButton;
            if (shipTimeClockView2 != null) {
                shipTimeClockView2.setOnClickListener(new View.OnClickListener() { // from class: com.disney.cruise.disneycruise.feature.linkreservation.LinkYourReservationFragment$$ExternalSyntheticLambda10
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        LinkYourReservationFragment.onViewCreated$lambda$12(this.f$0, view2);
                    }
                });
            }
        } else {
            ShipTimeClockView shipTimeClockView3 = this.shipTimeClockButton;
            if (shipTimeClockView3 != null) {
                shipTimeClockView3.setVisibility(8);
            }
        }
        ChatIconBaymaxView chatIconBaymaxView = this.linkYourReservationChatIcon;
        if (chatIconBaymaxView != null) {
            chatIconBaymaxView.setOnClickListener(new View.OnClickListener() { // from class: com.disney.cruise.disneycruise.feature.linkreservation.LinkYourReservationFragment$$ExternalSyntheticLambda11
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    LinkYourReservationFragment.onViewCreated$lambda$13(this.f$0, view2);
                }
            });
        }
        TextView textView = this.exploreActivityTextView;
        if (textView != null) {
            textView.setOnClickListener(new View.OnClickListener() { // from class: com.disney.cruise.disneycruise.feature.linkreservation.LinkYourReservationFragment$$ExternalSyntheticLambda12
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    LinkYourReservationFragment.onViewCreated$lambda$14(this.f$0, view2);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onViewCreated$lambda$11(LinkYourReservationFragment linkYourReservationFragment, View view) {
        view.setClickable(false);
        linkYourReservationFragment.shouldShowChat = false;
        linkYourReservationFragment.getLinkYourReservationFragmentViewModel().trackGoToLinkYourStateroomAction();
        linkYourReservationFragment.getAuthenticationStatusViewModel().refreshGuestState();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onViewCreated$lambda$12(LinkYourReservationFragment linkYourReservationFragment, View view) {
        FragmentManager childFragmentManager = linkYourReservationFragment.getChildFragmentManager();
        ShipTimeHelpFragment.Companion companion = ShipTimeHelpFragment.INSTANCE;
        if (childFragmentManager.findFragmentByTag(companion.getTAG()) == null) {
            linkYourReservationFragment.getLinkYourReservationFragmentViewModel().trackDashboardTapShipTimeAction();
            companion.newInstance().show(linkYourReservationFragment.getChildFragmentManager(), companion.getTAG());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onViewCreated$lambda$13(LinkYourReservationFragment linkYourReservationFragment, View view) {
        view.setClickable(false);
        linkYourReservationFragment.shouldShowChat = true;
        linkYourReservationFragment.getLinkYourReservationFragmentViewModel().trackDashboardTapChatAction();
        linkYourReservationFragment.getAuthenticationStatusViewModel().refreshGuestState();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onViewCreated$lambda$14(LinkYourReservationFragment linkYourReservationFragment, View view) {
        linkYourReservationFragment.foundationListener.selectTabById(TabValue.EXPLORE, false);
        linkYourReservationFragment.getLinkYourReservationFragmentViewModel().trackExploreActivitiesAction();
    }

    private final void loadChat() {
        Intent intent = new Intent(getActivity(), (Class<?>) ChatInboxActivity.class);
        intent.setFlags(65536);
        startSecondLevelActivity(intent);
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (resultCode == -1 || resultCode == 120) {
            OnBoardFoundationActivityViewModel onBoardFoundationActivityViewModel = getOnBoardFoundationActivityViewModel();
            if (onBoardFoundationActivityViewModel != null) {
                onBoardFoundationActivityViewModel.onGuestAuthenticated();
            }
            OnBoardFoundationActivityViewModel onBoardFoundationActivityViewModel2 = getOnBoardFoundationActivityViewModel();
            if (onBoardFoundationActivityViewModel2 != null) {
                TabValue tabValue = this.tabId;
                if (tabValue == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("tabId");
                    tabValue = null;
                }
                onBoardFoundationActivityViewModel2.onTabItemTapped(tabValue.getTabId(), false);
            }
            if (requestCode == 100 && resultCode == -1 && this.shouldShowChat) {
                loadChat();
            }
        }
    }

    private final void launchAuthenticationActivity() {
        Intent intent = new Intent(getActivity(), (Class<?>) AuthenticationActivity.class);
        if (this.shouldShowChat) {
            intent.putExtra(ChildPermissionsActivity.LOAD_CHAT_FLAG, true);
        }
        startSecondLevelActivityForResult(intent, 100);
    }

    private final int getLayoutId() {
        return R$layout.fragment_link_your_reservation;
    }

    @Override // com.go.disney.disneycruise.onboard.app.BaseFragment
    protected void trackState() {
        getLinkYourReservationFragmentViewModel().trackNoStateroomLinkedState();
    }

    public final void setTextAccessibilityFocus() {
        AccessibilityUtils accessibilityUtils = AccessibilityUtils.INSTANCE;
        ChatIconBaymaxView chatIconBaymaxView = this.linkYourReservationChatIcon;
        Intrinsics.checkNotNull(chatIconBaymaxView);
        accessibilityUtils.setAccessibilityFocus(chatIconBaymaxView, 500L, true);
    }

    /* JADX INFO: compiled from: LinkYourReservationFragment.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/disney/cruise/disneycruise/feature/linkreservation/LinkYourReservationFragment$Companion;", "", "<init>", "()V", "TAB_ID", "", "newInstance", "Lcom/disney/cruise/disneycruise/feature/linkreservation/LinkYourReservationFragment;", "tabId", "Lcom/go/disney/disneycruise/app/navigation/TabValue;", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        @JvmStatic
        public final LinkYourReservationFragment newInstance(TabValue tabId) {
            Intrinsics.checkNotNullParameter(tabId, "tabId");
            LinkYourReservationFragment linkYourReservationFragment = new LinkYourReservationFragment();
            Bundle bundle = new Bundle();
            bundle.putSerializable("tabId", tabId);
            linkYourReservationFragment.setArguments(bundle);
            return linkYourReservationFragment;
        }
    }
}
