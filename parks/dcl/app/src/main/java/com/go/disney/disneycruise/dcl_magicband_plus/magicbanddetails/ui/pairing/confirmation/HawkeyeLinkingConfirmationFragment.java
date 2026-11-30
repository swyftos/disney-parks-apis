package com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.pairing.confirmation;

import android.content.ComponentCallbacks2;
import android.content.Intent;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.URLUtil;
import android.widget.ImageView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.adobe.marketing.mobile.internal.configuration.ConfigurationDownloader;
import com.airbnb.lottie.LottieAnimationView;
import com.airbnb.lottie.LottieListener;
import com.disney.wdpro.R$anim;
import com.disney.wdpro.aligator.FragmentNavigationEntry;
import com.disney.wdpro.aligator.NavigationEntry;
import com.disney.wdpro.aligator.Navigator;
import com.disney.wdpro.aligator.ScreenType;
import com.disney.wdpro.ma.support.hyperion.button.MAHyperionButton;
import com.disney.wdpro.ma.view_commons.extensions.MATextViewExtensions;
import com.disney.wdpro.support.anim.SnowballNextFlowAnimation;
import com.go.disney.disneycruise.app.navigation.DclBaseActivity;
import com.go.disney.disneycruise.common.ext.KotlinExtensionsKt;
import com.go.disney.disneycruise.dcl_magicband_plus.R$id;
import com.go.disney.disneycruise.dcl_magicband_plus.R$layout;
import com.go.disney.disneycruise.dcl_magicband_plus.R$raw;
import com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.analytics.ManagementOptionsAnalytics;
import com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.di.management_options.ManagementOptionComponentProvider;
import com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.mbp_update.HawkeyeMagicBandPlusUpdateActivity;
import com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.mbp_update.HawkeyeUpdateScreenParams;
import com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.mbp_update.HawkeyeUpdateType;
import com.go.disney.disneycruise.onboard.childpermission.ui.viewmodel.ChildPermissionToggleViewModel;
import com.go.disney.disneycruise.onboard.data.magicband.model.Assets;
import com.go.disney.disneycruise.onboard.data.magicband.model.MagicBandConfiguration;
import com.go.disney.disneycruise.onboard.data.magicband.model.PairingScreen;
import com.newrelic.agent.android.api.v2.TraceFieldInterface;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.tracing.Trace;
import com.newrelic.agent.android.tracing.TraceMachine;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import java.io.Serializable;
import java.util.NoSuchElementException;
import javax.inject.Inject;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.bouncycastle.asn1.cmp.PKIFailureInfo;

/* JADX INFO: compiled from: HawkeyeLinkingConfirmationFragment.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u008a\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 D2\u00020\u00012\u00020\u0002:\u0002EDB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\n\u0010\u0004J\u000f\u0010\u000b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u000b\u0010\u0004J\u0019\u0010\u000e\u001a\u00020\u00072\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0010\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0010\u0010\tJ-\u0010\u0017\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0012\u001a\u00020\u00112\b\u0010\u0014\u001a\u0004\u0018\u00010\u00132\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J!\u0010\u0019\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u00052\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u0019\u0010\u001b\u001a\u00020\u00072\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0016¢\u0006\u0004\b\u001b\u0010\u001cR\"\u0010\u001e\u001a\u00020\u001d8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R\u0016\u0010%\u001a\u00020$8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b%\u0010&R\u0016\u0010(\u001a\u00020'8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b(\u0010)R\u0016\u0010+\u001a\u00020*8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b+\u0010,R\u0018\u0010.\u001a\u0004\u0018\u00010-8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b.\u0010/R\u0018\u00101\u001a\u0004\u0018\u0001008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u00102R\u0018\u00104\u001a\u0004\u0018\u0001038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b4\u00105R\u0018\u00106\u001a\u0004\u0018\u0001038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b6\u00105R\u0018\u00108\u001a\u0004\u0018\u0001078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b8\u00109R\u0018\u0010;\u001a\u0004\u0018\u00010:8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b;\u0010<R\u0018\u0010=\u001a\u0004\u0018\u0001078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b=\u00109R\u001b\u0010C\u001a\u00020>8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b?\u0010@\u001a\u0004\bA\u0010B¨\u0006F"}, d2 = {"Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/pairing/confirmation/HawkeyeLinkingConfirmationFragment;", "Landroidx/fragment/app/Fragment;", "Lcom/disney/wdpro/ma/view_commons/extensions/MATextViewExtensions;", "<init>", "()V", "Landroid/view/View;", "view", "", "setUpViews", "(Landroid/view/View;)V", "initViewModel", "updateAssets", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/pairing/confirmation/HawkeyeLinkingConfirmationViewModel$HawkeyeLinkingConfirmationState;", "state", "handleViewState", "(Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/pairing/confirmation/HawkeyeLinkingConfirmationViewModel$HawkeyeLinkingConfirmationState;)V", "initCloseButton", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onCreate", "(Landroid/os/Bundle;)V", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/analytics/ManagementOptionsAnalytics;", "analytics", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/analytics/ManagementOptionsAnalytics;", "getAnalytics$dcl_magicband_plus_release", "()Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/analytics/ManagementOptionsAnalytics;", "setAnalytics$dcl_magicband_plus_release", "(Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/analytics/ManagementOptionsAnalytics;)V", "Lcom/disney/wdpro/aligator/Navigator;", ChildPermissionToggleViewModel.KEY_APP_NAME, "Lcom/disney/wdpro/aligator/Navigator;", "Lcom/go/disney/disneycruise/onboard/data/magicband/model/Assets;", "assets", "Lcom/go/disney/disneycruise/onboard/data/magicband/model/Assets;", "Lcom/go/disney/disneycruise/onboard/data/magicband/model/MagicBandConfiguration;", "configuration", "Lcom/go/disney/disneycruise/onboard/data/magicband/model/MagicBandConfiguration;", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/pairing/confirmation/HawkeyeLinkingConfirmationFragment$LinkingConfirmationParams;", "linkData", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/pairing/confirmation/HawkeyeLinkingConfirmationFragment$LinkingConfirmationParams;", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/mbp_update/HawkeyeUpdateType;", "updateType", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/mbp_update/HawkeyeUpdateType;", "Lcom/airbnb/lottie/LottieAnimationView;", "animationView", "Lcom/airbnb/lottie/LottieAnimationView;", "fire", "Lcom/disney/wdpro/ma/support/hyperion/button/MAHyperionButton;", "update_button", "Lcom/disney/wdpro/ma/support/hyperion/button/MAHyperionButton;", "Landroid/widget/ImageView;", OTUXParamsKeys.OT_UX_CLOSE_BUTTON, "Landroid/widget/ImageView;", "done_button", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/pairing/confirmation/HawkeyeLinkingConfirmationViewModel;", "viewModel$delegate", "Lkotlin/Lazy;", "getViewModel", "()Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/pairing/confirmation/HawkeyeLinkingConfirmationViewModel;", "viewModel", "Companion", "LinkingConfirmationParams", "dcl-magicband-plus_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Instrumented
@SourceDebugExtension({"SMAP\nHawkeyeLinkingConfirmationFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HawkeyeLinkingConfirmationFragment.kt\ncom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/pairing/confirmation/HawkeyeLinkingConfirmationFragment\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,197:1\n230#2,2:198\n230#2,2:200\n*S KotlinDebug\n*F\n+ 1 HawkeyeLinkingConfirmationFragment.kt\ncom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/pairing/confirmation/HawkeyeLinkingConfirmationFragment\n*L\n94#1:198,2\n102#1:200,2\n*E\n"})
public final class HawkeyeLinkingConfirmationFragment extends Fragment implements MATextViewExtensions, TraceFieldInterface {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public Trace _nr_trace;

    @Inject
    public ManagementOptionsAnalytics analytics;
    private LottieAnimationView animationView;
    private Assets assets;
    private ImageView closeButton;
    private MagicBandConfiguration configuration;
    private MAHyperionButton done_button;
    private LottieAnimationView fire;
    private LinkingConfirmationParams linkData;
    private Navigator navigator;
    private HawkeyeUpdateType updateType;
    private MAHyperionButton update_button;

    /* JADX INFO: renamed from: viewModel$delegate, reason: from kotlin metadata */
    private final Lazy viewModel = KotlinExtensionsKt.lazySingleThread(new Function0() { // from class: com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.pairing.confirmation.HawkeyeLinkingConfirmationFragment$$ExternalSyntheticLambda2
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return HawkeyeLinkingConfirmationFragment.viewModel_delegate$lambda$0();
        }
    });

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.fragment.app.Fragment
    public void onStop() {
        super.onStop();
    }

    public final ManagementOptionsAnalytics getAnalytics$dcl_magicband_plus_release() {
        ManagementOptionsAnalytics managementOptionsAnalytics = this.analytics;
        if (managementOptionsAnalytics != null) {
            return managementOptionsAnalytics;
        }
        Intrinsics.throwUninitializedPropertyAccessException("analytics");
        return null;
    }

    private final HawkeyeLinkingConfirmationViewModel getViewModel() {
        return (HawkeyeLinkingConfirmationViewModel) this.viewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final HawkeyeLinkingConfirmationViewModel viewModel_delegate$lambda$0() {
        return new HawkeyeLinkingConfirmationViewModel();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        try {
            TraceMachine.enterMethod(this._nr_trace, "HawkeyeLinkingConfirmationFragment#onCreateView", null);
        } catch (NoSuchFieldError unused) {
            TraceMachine.enterMethod(null, "HawkeyeLinkingConfirmationFragment#onCreateView", null);
        }
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewInflate = inflater.inflate(R$layout.fragment_hawkeye_linking_confirmation, container, false);
        Intrinsics.checkNotNull(viewInflate);
        setUpViews(viewInflate);
        initCloseButton(viewInflate);
        TraceMachine.exitMethod();
        return viewInflate;
    }

    private final void setUpViews(View view) {
        this.animationView = (LottieAnimationView) view.findViewById(R$id.animationView);
        this.update_button = (MAHyperionButton) view.findViewById(R$id.update_button);
        this.closeButton = (ImageView) view.findViewById(R$id.closeButton);
        this.done_button = (MAHyperionButton) view.findViewById(R$id.done_button);
        this.fire = (LottieAnimationView) view.findViewById(R$id.fire);
    }

    /* JADX INFO: renamed from: com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.pairing.confirmation.HawkeyeLinkingConfirmationFragment$initViewModel$1, reason: invalid class name */
    /* JADX INFO: compiled from: HawkeyeLinkingConfirmationFragment.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function1<HawkeyeLinkingConfirmationViewModel.HawkeyeLinkingConfirmationState, Unit> {
        AnonymousClass1(Object obj) {
            super(1, obj, HawkeyeLinkingConfirmationFragment.class, "handleViewState", "handleViewState(Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/pairing/confirmation/HawkeyeLinkingConfirmationViewModel$HawkeyeLinkingConfirmationState;)V", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(HawkeyeLinkingConfirmationViewModel.HawkeyeLinkingConfirmationState hawkeyeLinkingConfirmationState) {
            invoke2(hawkeyeLinkingConfirmationState);
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(HawkeyeLinkingConfirmationViewModel.HawkeyeLinkingConfirmationState hawkeyeLinkingConfirmationState) {
            ((HawkeyeLinkingConfirmationFragment) this.receiver).handleViewState(hawkeyeLinkingConfirmationState);
        }
    }

    private final void initViewModel() {
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        Intrinsics.checkNotNull(fragmentActivityRequireActivity, "null cannot be cast to non-null type com.go.disney.disneycruise.app.navigation.DclBaseActivity");
        this.navigator = ((DclBaseActivity) fragmentActivityRequireActivity).getNavigator();
        getViewModel().getViewStateLiveData().observe(getViewLifecycleOwner(), new HawkeyeLinkingConfirmationFragment$sam$androidx_lifecycle_Observer$0(new AnonymousClass1(this)));
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        initViewModel();
        Bundle arguments = getArguments();
        Serializable serializable = arguments != null ? arguments.getSerializable("assets") : null;
        Intrinsics.checkNotNull(serializable, "null cannot be cast to non-null type com.go.disney.disneycruise.onboard.data.magicband.model.Assets");
        this.assets = (Assets) serializable;
        Bundle arguments2 = getArguments();
        Serializable serializable2 = arguments2 != null ? arguments2.getSerializable(ConfigurationDownloader.CONFIG_CACHE_NAME) : null;
        Intrinsics.checkNotNull(serializable2, "null cannot be cast to non-null type com.go.disney.disneycruise.onboard.data.magicband.model.MagicBandConfiguration");
        this.configuration = (MagicBandConfiguration) serializable2;
        Bundle arguments3 = getArguments();
        this.linkData = arguments3 != null ? (LinkingConfirmationParams) arguments3.getParcelable("LINKING_CONFIRMATION_DATA_ARG") : null;
        Bundle arguments4 = getArguments();
        this.updateType = arguments4 != null ? (HawkeyeUpdateType) arguments4.getParcelable("updatetype") : null;
        updateAssets();
        getViewModel().checkUpdate(this.updateType);
    }

    private final void updateAssets() {
        Assets assets = this.assets;
        Assets assets2 = null;
        if (assets == null) {
            Intrinsics.throwUninitializedPropertyAccessException("assets");
            assets = null;
        }
        for (PairingScreen pairingScreen : assets.getPairingScreen()) {
            if (Intrinsics.areEqual(pairingScreen.getId(), "bandPairingCompleteBackground")) {
                if (URLUtil.isValidUrl(pairingScreen.getUrl())) {
                    LottieAnimationView lottieAnimationView = this.animationView;
                    if (lottieAnimationView != null) {
                        lottieAnimationView.setFailureListener(new LottieListener() { // from class: com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.pairing.confirmation.HawkeyeLinkingConfirmationFragment$$ExternalSyntheticLambda4
                            @Override // com.airbnb.lottie.LottieListener
                            public final void onResult(Object obj) {
                                HawkeyeLinkingConfirmationFragment.updateAssets$lambda$3$lambda$2(this.f$0, (Throwable) obj);
                            }
                        });
                    }
                    LottieAnimationView lottieAnimationView2 = this.animationView;
                    if (lottieAnimationView2 != null) {
                        lottieAnimationView2.setAnimationFromUrl(pairingScreen.getUrl());
                    }
                }
                Assets assets3 = this.assets;
                if (assets3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("assets");
                } else {
                    assets2 = assets3;
                }
                for (PairingScreen pairingScreen2 : assets2.getPairingScreen()) {
                    if (Intrinsics.areEqual(pairingScreen2.getId(), "fireworks1")) {
                        if (URLUtil.isValidUrl(pairingScreen2.getUrl())) {
                            LottieAnimationView lottieAnimationView3 = this.fire;
                            if (lottieAnimationView3 != null) {
                                lottieAnimationView3.setFailureListener(new LottieListener() { // from class: com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.pairing.confirmation.HawkeyeLinkingConfirmationFragment$$ExternalSyntheticLambda5
                                    @Override // com.airbnb.lottie.LottieListener
                                    public final void onResult(Object obj) {
                                        HawkeyeLinkingConfirmationFragment.updateAssets$lambda$6$lambda$5(this.f$0, (Throwable) obj);
                                    }
                                });
                            }
                            LottieAnimationView lottieAnimationView4 = this.fire;
                            if (lottieAnimationView4 != null) {
                                lottieAnimationView4.setAnimationFromUrl(pairingScreen2.getUrl());
                                return;
                            }
                            return;
                        }
                        return;
                    }
                }
                throw new NoSuchElementException("Collection contains no element matching the predicate.");
            }
        }
        throw new NoSuchElementException("Collection contains no element matching the predicate.");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void updateAssets$lambda$3$lambda$2(HawkeyeLinkingConfirmationFragment hawkeyeLinkingConfirmationFragment, Throwable th) {
        LottieAnimationView lottieAnimationView = hawkeyeLinkingConfirmationFragment.animationView;
        if (lottieAnimationView != null) {
            lottieAnimationView.setAnimation(R$raw.hawkeye_bluetooth_pairing_celebration_background_lottie);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void updateAssets$lambda$6$lambda$5(HawkeyeLinkingConfirmationFragment hawkeyeLinkingConfirmationFragment, Throwable th) {
        LottieAnimationView lottieAnimationView = hawkeyeLinkingConfirmationFragment.fire;
        if (lottieAnimationView != null) {
            lottieAnimationView.setAnimation(R$raw.hawkeye_bluetooth_pairing_celebration_fireworks_green_lottie);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void handleViewState(HawkeyeLinkingConfirmationViewModel.HawkeyeLinkingConfirmationState state) {
        if (state != null) {
            if (!Intrinsics.areEqual(state, HawkeyeLinkingConfirmationViewModel.HawkeyeLinkingConfirmationState.UpdateAvailable.INSTANCE)) {
                throw new NoWhenBranchMatchedException();
            }
            MAHyperionButton mAHyperionButton = this.update_button;
            if (mAHyperionButton != null) {
                mAHyperionButton.setVisibility(0);
            }
            MAHyperionButton mAHyperionButton2 = this.update_button;
            if (mAHyperionButton2 != null) {
                mAHyperionButton2.setOnClickListener(new View.OnClickListener() { // from class: com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.pairing.confirmation.HawkeyeLinkingConfirmationFragment$$ExternalSyntheticLambda3
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        HawkeyeLinkingConfirmationFragment.handleViewState$lambda$8$lambda$7(this.f$0, view);
                    }
                });
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void handleViewState$lambda$8$lambda$7(HawkeyeLinkingConfirmationFragment hawkeyeLinkingConfirmationFragment, View view) {
        hawkeyeLinkingConfirmationFragment.getAnalytics$dcl_magicband_plus_release().trackUpdateThisMagicBandAction();
        HawkeyeUpdateScreenParams updateScreenParams = hawkeyeLinkingConfirmationFragment.getViewModel().getUpdateScreenParams(hawkeyeLinkingConfirmationFragment.linkData);
        Assets assets = hawkeyeLinkingConfirmationFragment.assets;
        MagicBandConfiguration magicBandConfiguration = null;
        if (assets == null) {
            Intrinsics.throwUninitializedPropertyAccessException("assets");
            assets = null;
        }
        updateScreenParams.setAssets(assets);
        MagicBandConfiguration magicBandConfiguration2 = hawkeyeLinkingConfirmationFragment.configuration;
        if (magicBandConfiguration2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("configuration");
        } else {
            magicBandConfiguration = magicBandConfiguration2;
        }
        updateScreenParams.setConfiguration(magicBandConfiguration);
        Intent intentAddFlags = HawkeyeMagicBandPlusUpdateActivity.INSTANCE.createIntent(hawkeyeLinkingConfirmationFragment.getContext(), updateScreenParams).putExtra("aligator_extra_activity_type", ScreenType.STACK).addFlags(67108864).addFlags(PKIFailureInfo.duplicateCertReq);
        Intrinsics.checkNotNullExpressionValue(intentAddFlags, "addFlags(...)");
        hawkeyeLinkingConfirmationFragment.requireActivity().onBackPressed();
        hawkeyeLinkingConfirmationFragment.requireActivity().startActivity(intentAddFlags);
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        TraceMachine.startTracing("HawkeyeLinkingConfirmationFragment");
        try {
            TraceMachine.enterMethod(this._nr_trace, "HawkeyeLinkingConfirmationFragment#onCreate", null);
        } catch (NoSuchFieldError unused) {
            TraceMachine.enterMethod(null, "HawkeyeLinkingConfirmationFragment#onCreate", null);
        }
        super.onCreate(savedInstanceState);
        ComponentCallbacks2 application = requireActivity().getApplication();
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.di.management_options.ManagementOptionComponentProvider");
        ((ManagementOptionComponentProvider) application).getManagementOptionComponent().inject(this);
        TraceMachine.exitMethod();
    }

    private final void initCloseButton(View view) {
        ImageView imageView = this.closeButton;
        if (imageView != null) {
            imageView.setOnClickListener(new View.OnClickListener() { // from class: com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.pairing.confirmation.HawkeyeLinkingConfirmationFragment$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    HawkeyeLinkingConfirmationFragment.initCloseButton$lambda$9(this.f$0, view2);
                }
            });
        }
        MAHyperionButton mAHyperionButton = this.done_button;
        if (mAHyperionButton != null) {
            mAHyperionButton.setOnClickListener(new View.OnClickListener() { // from class: com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.pairing.confirmation.HawkeyeLinkingConfirmationFragment$$ExternalSyntheticLambda1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    HawkeyeLinkingConfirmationFragment.initCloseButton$lambda$10(this.f$0, view2);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initCloseButton$lambda$9(HawkeyeLinkingConfirmationFragment hawkeyeLinkingConfirmationFragment, View view) {
        hawkeyeLinkingConfirmationFragment.getAnalytics$dcl_magicband_plus_release().trackPairingCelebrationMagicBandsAction();
        hawkeyeLinkingConfirmationFragment.requireActivity().setResult(-1);
        hawkeyeLinkingConfirmationFragment.requireActivity().onBackPressed();
        hawkeyeLinkingConfirmationFragment.requireActivity().overridePendingTransition(R$anim.do_nothing, R$anim.pull_down_to_bottom);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initCloseButton$lambda$10(HawkeyeLinkingConfirmationFragment hawkeyeLinkingConfirmationFragment, View view) {
        hawkeyeLinkingConfirmationFragment.getAnalytics$dcl_magicband_plus_release().trackCloseCelebrationMagicBandsAction();
        hawkeyeLinkingConfirmationFragment.requireActivity().setResult(-1);
        hawkeyeLinkingConfirmationFragment.requireActivity().onBackPressed();
        hawkeyeLinkingConfirmationFragment.requireActivity().overridePendingTransition(R$anim.do_nothing, R$anim.pull_down_to_bottom);
    }

    /* JADX INFO: compiled from: HawkeyeLinkingConfirmationFragment.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u001d\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\f\u0010\rJ\r\u0010\u000e\u001a\u00020\t¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\u0012\u0010\u000fJ\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0018\u001a\u0004\b\u0019\u0010\u0011R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0018\u001a\u0004\b\u001a\u0010\u0011¨\u0006\u001b"}, d2 = {"Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/pairing/confirmation/HawkeyeLinkingConfirmationFragment$LinkingConfirmationParams;", "Landroid/os/Parcelable;", "", "guestId", "deviceVid", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "Landroid/os/Parcel;", "dest", "", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "toString", "()Ljava/lang/String;", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getGuestId", "getDeviceVid", "dcl-magicband-plus_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class LinkingConfirmationParams implements Parcelable {
        public static final Parcelable.Creator<LinkingConfirmationParams> CREATOR = new Creator();
        private final String deviceVid;
        private final String guestId;

        /* JADX INFO: compiled from: HawkeyeLinkingConfirmationFragment.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        public static final class Creator implements Parcelable.Creator<LinkingConfirmationParams> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final LinkingConfirmationParams createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                return new LinkingConfirmationParams(parcel.readString(), parcel.readString());
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final LinkingConfirmationParams[] newArray(int i) {
                return new LinkingConfirmationParams[i];
            }
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof LinkingConfirmationParams)) {
                return false;
            }
            LinkingConfirmationParams linkingConfirmationParams = (LinkingConfirmationParams) other;
            return Intrinsics.areEqual(this.guestId, linkingConfirmationParams.guestId) && Intrinsics.areEqual(this.deviceVid, linkingConfirmationParams.deviceVid);
        }

        public int hashCode() {
            return (this.guestId.hashCode() * 31) + this.deviceVid.hashCode();
        }

        public String toString() {
            return "LinkingConfirmationParams(guestId=" + this.guestId + ", deviceVid=" + this.deviceVid + ")";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeString(this.guestId);
            dest.writeString(this.deviceVid);
        }

        public LinkingConfirmationParams(String guestId, String deviceVid) {
            Intrinsics.checkNotNullParameter(guestId, "guestId");
            Intrinsics.checkNotNullParameter(deviceVid, "deviceVid");
            this.guestId = guestId;
            this.deviceVid = deviceVid;
        }

        public final String getDeviceVid() {
            return this.deviceVid;
        }
    }

    /* JADX INFO: compiled from: HawkeyeLinkingConfirmationFragment.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J0\u0010\u000b\u001a\u0006\u0012\u0002\b\u00030\f2\u0006\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014H\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/pairing/confirmation/HawkeyeLinkingConfirmationFragment$Companion;", "", "<init>", "()V", "LINKING_CONFIRMATION_DATA_ARG", "", "ASSETS", "CONFIG", "UPDATETYPE", "ASSET_BACKGROUND", "ASSET_FIREWORK_1", "getNavigationEntry", "Lcom/disney/wdpro/aligator/NavigationEntry;", "params", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/pairing/confirmation/HawkeyeLinkingConfirmationFragment$LinkingConfirmationParams;", "assets", "Lcom/go/disney/disneycruise/onboard/data/magicband/model/Assets;", "magicBandConfiguration", "Lcom/go/disney/disneycruise/onboard/data/magicband/model/MagicBandConfiguration;", "updateType", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/mbp_update/HawkeyeUpdateType;", "dcl-magicband-plus_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        @JvmStatic
        public final NavigationEntry<?> getNavigationEntry(LinkingConfirmationParams params, Assets assets, MagicBandConfiguration magicBandConfiguration, HawkeyeUpdateType updateType) {
            Intrinsics.checkNotNullParameter(params, "params");
            Intrinsics.checkNotNullParameter(magicBandConfiguration, "magicBandConfiguration");
            HawkeyeLinkingConfirmationFragment hawkeyeLinkingConfirmationFragment = new HawkeyeLinkingConfirmationFragment();
            Bundle bundle = new Bundle();
            bundle.putParcelable("LINKING_CONFIRMATION_DATA_ARG", params);
            bundle.putSerializable("assets", assets);
            bundle.putSerializable(ConfigurationDownloader.CONFIG_CACHE_NAME, magicBandConfiguration);
            bundle.putParcelable("updatetype", updateType);
            hawkeyeLinkingConfirmationFragment.setArguments(bundle);
            NavigationEntry<Fragment> navigationEntryBuild2 = new FragmentNavigationEntry.Builder(hawkeyeLinkingConfirmationFragment).withContainerId(R$id.fragment_container).withAnimations(new SnowballNextFlowAnimation()).clearHistory().noPush().build2();
            Intrinsics.checkNotNullExpressionValue(navigationEntryBuild2, "build(...)");
            return navigationEntryBuild2;
        }
    }
}
