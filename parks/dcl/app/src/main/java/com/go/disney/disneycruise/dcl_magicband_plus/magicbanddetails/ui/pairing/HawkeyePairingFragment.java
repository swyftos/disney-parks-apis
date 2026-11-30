package com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.pairing;

import android.app.AlertDialog;
import android.content.ComponentCallbacks2;
import android.content.DialogInterface;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.URLUtil;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.airbnb.lottie.LottieAnimationView;
import com.airbnb.lottie.LottieListener;
import com.disney.wdpro.aligator.Navigator;
import com.disney.wdpro.ma.accessibility.ViewAccessibilityExtensionsKt;
import com.disney.wdpro.ma.view_commons.R$string;
import com.disney.wdpro.ma.view_commons.ViewExtensionsKt;
import com.go.disney.disneycruise.app.DclFragment;
import com.go.disney.disneycruise.app.navigation.DclBaseActivity;
import com.go.disney.disneycruise.common.DclViewModelFactory;
import com.go.disney.disneycruise.common.ext.KotlinExtensionsKt;
import com.go.disney.disneycruise.dcl_magicband_plus.R$drawable;
import com.go.disney.disneycruise.dcl_magicband_plus.R$id;
import com.go.disney.disneycruise.dcl_magicband_plus.R$layout;
import com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.analytics.ManagementOptionsAnalytics;
import com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.di.management_options.ManagementOptionComponentProvider;
import com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.mbp_update.HawkeyeUpdateType;
import com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.pairing.confirmation.HawkeyeLinkingConfirmationFragment;
import com.go.disney.disneycruise.onboard.childpermission.ui.viewmodel.ChildPermissionToggleViewModel;
import com.go.disney.disneycruise.onboard.data.magicband.model.Assets;
import com.go.disney.disneycruise.onboard.data.magicband.model.MagicBandConfiguration;
import com.go.disney.disneycruise.onboard.data.magicband.model.MagicBandManageBandContent;
import com.go.disney.disneycruise.onboard.data.magicband.model.PairingScreen;
import com.go.disney.disneycruise.onboard.model.MagicBandUpdateMediaInformationResponse;
import com.squareup.picasso.Picasso;
import com.squareup.picasso.RequestCreator;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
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

/* JADX INFO: compiled from: HawkeyePairingFragment.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u008a\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\u0018\u0000 S2\u00020\u0001:\u0001SB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0003J\u000f\u0010\u0007\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\u0003J\u000f\u0010\b\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\b\u0010\u0003J\u000f\u0010\t\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\t\u0010\u0003J\u0017\u0010\f\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0010\u0010\u0011JK\u0010\u001a\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u00122\u0006\u0010\u0016\u001a\u00020\u00122\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00040\u00172\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00040\u0017H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u001c\u0010\u0003J\u000f\u0010\u001d\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u001d\u0010\u0003J-\u0010%\u001a\u0004\u0018\u00010$2\u0006\u0010\u001f\u001a\u00020\u001e2\b\u0010!\u001a\u0004\u0018\u00010 2\b\u0010#\u001a\u0004\u0018\u00010\"H\u0016¢\u0006\u0004\b%\u0010&J\u000f\u0010'\u001a\u00020\u0004H\u0016¢\u0006\u0004\b'\u0010\u0003J!\u0010)\u001a\u00020\u00042\u0006\u0010(\u001a\u00020$2\b\u0010#\u001a\u0004\u0018\u00010\"H\u0016¢\u0006\u0004\b)\u0010*R(\u0010-\u001a\b\u0012\u0004\u0012\u00020,0+8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b-\u0010.\u001a\u0004\b/\u00100\"\u0004\b1\u00102R\"\u00104\u001a\u0002038\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\b4\u00105\u001a\u0004\b6\u00107\"\u0004\b8\u00109R\u001b\u0010>\u001a\u00020,8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b:\u0010;\u001a\u0004\b<\u0010=R\u0016\u0010@\u001a\u00020?8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b@\u0010AR\u0016\u0010B\u001a\u00020\u00128\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bB\u0010CR\u0016\u0010D\u001a\u00020\u00128\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bD\u0010CR\u0016\u0010F\u001a\u00020E8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bF\u0010GR\u0016\u0010I\u001a\u00020H8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bI\u0010JR\u0016\u0010L\u001a\u00020K8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bL\u0010MR\u0016\u0010O\u001a\u00020N8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bO\u0010PR\u0018\u0010Q\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bQ\u0010R¨\u0006T"}, d2 = {"Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/pairing/HawkeyePairingFragment;", "Lcom/go/disney/disneycruise/app/DclFragment;", "<init>", "()V", "", "initViews", "initAccessibility", "initDependencyInjection", "initViewModel", "updateAssets", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/mbp_update/HawkeyeUpdateType;", "hawkeyeUpdateType", "setUpdateType", "(Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/mbp_update/HawkeyeUpdateType;)V", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/pairing/HawkeyePairingViewModel$UiState;", "uiState", "handleUiState", "(Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/pairing/HawkeyePairingViewModel$UiState;)V", "", "title", "message", "positiveButtonText", "negativeButtonText", "Lkotlin/Function0;", "positiveButtonClickListener", "negativeButtonClickListener", "displayDialog", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)V", "showParingStateView", "showCompleteStateView", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "onBackPressed", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Lcom/go/disney/disneycruise/common/DclViewModelFactory;", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/pairing/HawkeyePairingViewModel;", "hawkeyePairingViewModelFactory", "Lcom/go/disney/disneycruise/common/DclViewModelFactory;", "getHawkeyePairingViewModelFactory", "()Lcom/go/disney/disneycruise/common/DclViewModelFactory;", "setHawkeyePairingViewModelFactory", "(Lcom/go/disney/disneycruise/common/DclViewModelFactory;)V", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/analytics/ManagementOptionsAnalytics;", "analytics", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/analytics/ManagementOptionsAnalytics;", "getAnalytics$dcl_magicband_plus_release", "()Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/analytics/ManagementOptionsAnalytics;", "setAnalytics$dcl_magicband_plus_release", "(Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/analytics/ManagementOptionsAnalytics;)V", "viewModel$delegate", "Lkotlin/Lazy;", "getViewModel", "()Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/pairing/HawkeyePairingViewModel;", "viewModel", "Lcom/disney/wdpro/aligator/Navigator;", ChildPermissionToggleViewModel.KEY_APP_NAME, "Lcom/disney/wdpro/aligator/Navigator;", "bandId", "Ljava/lang/String;", "guestId", "Lcom/go/disney/disneycruise/onboard/data/magicband/model/MagicBandManageBandContent;", "magicBandManageBandContent", "Lcom/go/disney/disneycruise/onboard/data/magicband/model/MagicBandManageBandContent;", "Lcom/go/disney/disneycruise/onboard/data/magicband/model/MagicBandConfiguration;", "magicBandConfiguration", "Lcom/go/disney/disneycruise/onboard/data/magicband/model/MagicBandConfiguration;", "Lcom/go/disney/disneycruise/onboard/model/MagicBandUpdateMediaInformationResponse;", "magicBandVersionDetails", "Lcom/go/disney/disneycruise/onboard/model/MagicBandUpdateMediaInformationResponse;", "", "showCelebrationScreen", "Z", "updateType", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/mbp_update/HawkeyeUpdateType;", "Companion", "dcl-magicband-plus_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nHawkeyePairingFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HawkeyePairingFragment.kt\ncom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/pairing/HawkeyePairingFragment\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 ViewModelExtensions.kt\ncom/go/disney/disneycruise/common/ext/ViewModelExtensionsKt\n+ 4 ViewModelExtensions.kt\ncom/go/disney/disneycruise/common/ext/ViewModelExtensionsKt$getViewModel$1\n*L\n1#1,330:1\n230#2,2:331\n230#2,2:333\n230#2,2:335\n230#2,2:337\n11#3,3:339\n14#3:343\n11#4:342\n*S KotlinDebug\n*F\n+ 1 HawkeyePairingFragment.kt\ncom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/pairing/HawkeyePairingFragment\n*L\n155#1:331,2\n165#1:333,2\n175#1:335,2\n182#1:337,2\n53#1:339,3\n53#1:343\n53#1:342\n*E\n"})
public final class HawkeyePairingFragment extends DclFragment {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    @Inject
    public ManagementOptionsAnalytics analytics;
    private String bandId;
    private String guestId;

    @Inject
    public DclViewModelFactory<HawkeyePairingViewModel> hawkeyePairingViewModelFactory;
    private MagicBandConfiguration magicBandConfiguration;
    private MagicBandManageBandContent magicBandManageBandContent;
    private MagicBandUpdateMediaInformationResponse magicBandVersionDetails;
    private Navigator navigator;
    private boolean showCelebrationScreen;
    private HawkeyeUpdateType updateType;

    /* JADX INFO: renamed from: viewModel$delegate, reason: from kotlin metadata */
    private final Lazy viewModel = KotlinExtensionsKt.lazySingleThread(new Function0() { // from class: com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.pairing.HawkeyePairingFragment$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return HawkeyePairingFragment.viewModel_delegate$lambda$0(this.f$0);
        }
    });

    public final DclViewModelFactory<HawkeyePairingViewModel> getHawkeyePairingViewModelFactory() {
        DclViewModelFactory<HawkeyePairingViewModel> dclViewModelFactory = this.hawkeyePairingViewModelFactory;
        if (dclViewModelFactory != null) {
            return dclViewModelFactory;
        }
        Intrinsics.throwUninitializedPropertyAccessException("hawkeyePairingViewModelFactory");
        return null;
    }

    public final ManagementOptionsAnalytics getAnalytics$dcl_magicband_plus_release() {
        ManagementOptionsAnalytics managementOptionsAnalytics = this.analytics;
        if (managementOptionsAnalytics != null) {
            return managementOptionsAnalytics;
        }
        Intrinsics.throwUninitializedPropertyAccessException("analytics");
        return null;
    }

    private final HawkeyePairingViewModel getViewModel() {
        return (HawkeyePairingViewModel) this.viewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final HawkeyePairingViewModel viewModel_delegate$lambda$0(HawkeyePairingFragment hawkeyePairingFragment) {
        return (HawkeyePairingViewModel) ViewModelProviders.of(hawkeyePairingFragment, hawkeyePairingFragment.getHawkeyePairingViewModelFactory()).get(HawkeyePairingViewModel.class);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return inflater.inflate(R$layout.fragment_hawkeye_pairing, container, false);
    }

    private final void initViews() {
        ImageView imageView;
        ImageView imageView2;
        TextView textView;
        View view = getView();
        if (view != null && (textView = (TextView) view.findViewById(R$id.magic_band_pairing_value)) != null) {
            String str = this.bandId;
            if (str == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bandId");
                str = null;
            }
            textView.setText(str);
        }
        String string = getResources().getString(R$string.ma_button_accessibility_role);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        View view2 = getView();
        if (view2 != null && (imageView2 = (ImageView) view2.findViewById(R$id.closeButton)) != null) {
            ViewAccessibilityExtensionsKt.setRoleDescription(imageView2, string);
        }
        View view3 = getView();
        if (view3 != null && (imageView = (ImageView) view3.findViewById(R$id.closeButton)) != null) {
            ViewExtensionsKt.setOnDebouncedClickListener$default(imageView, 0, new Function0() { // from class: com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.pairing.HawkeyePairingFragment$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return HawkeyePairingFragment.initViews$lambda$1(this.f$0);
                }
            }, 1, null);
        }
        initAccessibility();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit initViews$lambda$1(HawkeyePairingFragment hawkeyePairingFragment) {
        hawkeyePairingFragment.onBackPressed();
        return Unit.INSTANCE;
    }

    private final void initAccessibility() {
        ConstraintLayout constraintLayout;
        ConstraintLayout constraintLayout2;
        LinearLayout linearLayout;
        TextView textView;
        LinearLayout linearLayout2;
        LottieAnimationView lottieAnimationView;
        View view = getView();
        if (view != null && (lottieAnimationView = (LottieAnimationView) view.findViewById(R$id.magic_band_animation)) != null) {
            lottieAnimationView.setContentDescription(getString(com.go.disney.disneycruise.dcl_magicband_plus.R$string.magicband_accessibility_lottie_pairing_description));
        }
        View view2 = getView();
        if (view2 != null && (linearLayout2 = (LinearLayout) view2.findViewById(R$id.magic_band_scanning_band_linear_layout)) != null) {
            Resources resources = getResources();
            int i = com.go.disney.disneycruise.dcl_magicband_plus.R$string.magicband_accessibility_scanning_band_label;
            String str = this.bandId;
            if (str == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bandId");
                str = null;
            }
            linearLayout2.setContentDescription(resources.getString(i, str));
        }
        View view3 = getView();
        if (view3 != null && (textView = (TextView) view3.findViewById(R$id.magic_band_pairing_tittle)) != null) {
            textView.setContentDescription(getString(com.go.disney.disneycruise.R$string.accessibility_label_comma_separate_heading, getString(com.go.disney.disneycruise.dcl_magicband_plus.R$string.magicband_pairing_steps_title)));
        }
        View view4 = getView();
        if (view4 != null && (linearLayout = (LinearLayout) view4.findViewById(R$id.magic_band_steps_group)) != null) {
            linearLayout.setContentDescription(getString(com.go.disney.disneycruise.dcl_magicband_plus.R$string.magicband_pairing_benefits_accessibility_label, getString(com.go.disney.disneycruise.dcl_magicband_plus.R$string.magicband_pairing_step_1), getString(com.go.disney.disneycruise.dcl_magicband_plus.R$string.magicband_pairing_step_2), getString(com.go.disney.disneycruise.dcl_magicband_plus.R$string.magicband_pairing_step_3), getString(com.go.disney.disneycruise.dcl_magicband_plus.R$string.magicband_pairing_step_4)));
        }
        View view5 = getView();
        if (view5 != null && (constraintLayout2 = (ConstraintLayout) view5.findViewById(R$id.magic_band_title_image_group)) != null) {
            constraintLayout2.setContentDescription(getString(com.go.disney.disneycruise.dcl_magicband_plus.R$string.magicband_scanning_pair_title_label) + getString(com.go.disney.disneycruise.dcl_magicband_plus.R$string.magicband_accessibility_mb_image_description));
        }
        View view6 = getView();
        if (view6 == null || (constraintLayout = (ConstraintLayout) view6.findViewById(R$id.magic_band_capabilities_group)) == null) {
            return;
        }
        constraintLayout.setContentDescription(getString(com.go.disney.disneycruise.dcl_magicband_plus.R$string.magicband_pairing_benefit_2_label) + getString(com.go.disney.disneycruise.dcl_magicband_plus.R$string.magicband_pairing_benefit_3_label));
    }

    @Override // com.go.disney.disneycruise.app.DclFragment, com.go.disney.disneycruise.app.navigation.BackPressHandler
    public void onBackPressed() {
        super.onBackPressed();
        getViewModel().onBackPressed();
    }

    private final void initDependencyInjection() {
        ComponentCallbacks2 application = requireActivity().getApplication();
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.di.management_options.ManagementOptionComponentProvider");
        ((ManagementOptionComponentProvider) application).getManagementOptionComponent().inject(this);
    }

    /* JADX INFO: renamed from: com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.pairing.HawkeyePairingFragment$initViewModel$1, reason: invalid class name */
    /* JADX INFO: compiled from: HawkeyePairingFragment.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function1<HawkeyePairingViewModel.UiState, Unit> {
        AnonymousClass1(Object obj) {
            super(1, obj, HawkeyePairingFragment.class, "handleUiState", "handleUiState(Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/pairing/HawkeyePairingViewModel$UiState;)V", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(HawkeyePairingViewModel.UiState uiState) {
            invoke2(uiState);
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(HawkeyePairingViewModel.UiState p0) {
            Intrinsics.checkNotNullParameter(p0, "p0");
            ((HawkeyePairingFragment) this.receiver).handleUiState(p0);
        }
    }

    /* JADX INFO: renamed from: com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.pairing.HawkeyePairingFragment$initViewModel$2, reason: invalid class name */
    /* JADX INFO: compiled from: HawkeyePairingFragment.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    /* synthetic */ class AnonymousClass2 extends FunctionReferenceImpl implements Function1<HawkeyeUpdateType, Unit> {
        AnonymousClass2(Object obj) {
            super(1, obj, HawkeyePairingFragment.class, "setUpdateType", "setUpdateType(Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/mbp_update/HawkeyeUpdateType;)V", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(HawkeyeUpdateType hawkeyeUpdateType) {
            invoke2(hawkeyeUpdateType);
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(HawkeyeUpdateType p0) {
            Intrinsics.checkNotNullParameter(p0, "p0");
            ((HawkeyePairingFragment) this.receiver).setUpdateType(p0);
        }
    }

    private final void initViewModel() {
        HawkeyePairingFlowActivity.HawkeyePairingData hawkeyePairingData;
        MagicBandUpdateMediaInformationResponse magicBandUpdateMediaInformationResponse;
        boolean z;
        getViewModel().getUiStateLiveData().observe(getViewLifecycleOwner(), new HawkeyePairingFragment$sam$androidx_lifecycle_Observer$0(new AnonymousClass1(this)));
        getViewModel().getUpdateTypeLiveData().observe(getViewLifecycleOwner(), new HawkeyePairingFragment$sam$androidx_lifecycle_Observer$0(new AnonymousClass2(this)));
        DclBaseActivity dclBaseActivity = (DclBaseActivity) getActivity();
        Intrinsics.checkNotNull(dclBaseActivity);
        this.navigator = dclBaseActivity.getNavigator();
        Bundle arguments = getArguments();
        if (arguments != null && (z = arguments.getBoolean("PAIRING_CELEBRATION_FLAG"))) {
            this.showCelebrationScreen = z;
        }
        Bundle arguments2 = getArguments();
        Serializable serializable = arguments2 != null ? arguments2.getSerializable("PAIRING_MEDIA_KEY") : null;
        Intrinsics.checkNotNull(serializable, "null cannot be cast to non-null type com.go.disney.disneycruise.onboard.data.magicband.model.MagicBandManageBandContent");
        this.magicBandManageBandContent = (MagicBandManageBandContent) serializable;
        Bundle arguments3 = getArguments();
        Serializable serializable2 = arguments3 != null ? arguments3.getSerializable("PAIRING_CONFIG_KEY") : null;
        Intrinsics.checkNotNull(serializable2, "null cannot be cast to non-null type com.go.disney.disneycruise.onboard.data.magicband.model.MagicBandConfiguration");
        this.magicBandConfiguration = (MagicBandConfiguration) serializable2;
        Bundle arguments4 = getArguments();
        Serializable serializable3 = arguments4 != null ? arguments4.getSerializable("MAGICBAND_VERSION") : null;
        MagicBandUpdateMediaInformationResponse magicBandUpdateMediaInformationResponse2 = serializable3 instanceof MagicBandUpdateMediaInformationResponse ? (MagicBandUpdateMediaInformationResponse) serializable3 : null;
        if (magicBandUpdateMediaInformationResponse2 == null) {
            magicBandUpdateMediaInformationResponse2 = new MagicBandUpdateMediaInformationResponse(null, null, null, null, 15, null);
        }
        this.magicBandVersionDetails = magicBandUpdateMediaInformationResponse2;
        Bundle arguments5 = getArguments();
        if (arguments5 != null && (hawkeyePairingData = (HawkeyePairingFlowActivity.HawkeyePairingData) arguments5.getParcelable("PAIRING_DATA_KEY")) != null) {
            this.bandId = hawkeyePairingData.getVisualId();
            this.guestId = hawkeyePairingData.getGuestId();
            HawkeyePairingViewModel viewModel = getViewModel();
            String guestId = hawkeyePairingData.getGuestId();
            String visualId = hawkeyePairingData.getVisualId();
            String displayVisualId = hawkeyePairingData.getDisplayVisualId();
            boolean z2 = this.showCelebrationScreen;
            MagicBandUpdateMediaInformationResponse magicBandUpdateMediaInformationResponse3 = this.magicBandVersionDetails;
            if (magicBandUpdateMediaInformationResponse3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("magicBandVersionDetails");
                magicBandUpdateMediaInformationResponse = null;
            } else {
                magicBandUpdateMediaInformationResponse = magicBandUpdateMediaInformationResponse3;
            }
            viewModel.initialize(guestId, visualId, displayVisualId, z2, magicBandUpdateMediaInformationResponse);
        }
        updateAssets();
    }

    private final void updateAssets() {
        PairingScreen pairingScreen;
        PairingScreen pairingScreen2;
        PairingScreen pairingScreen3;
        PairingScreen pairingScreen4;
        TextView textView;
        TextView textView2;
        ArrayList<PairingScreen> pairingScreen5;
        ArrayList<PairingScreen> pairingScreen6;
        LottieAnimationView lottieAnimationView;
        LottieAnimationView lottieAnimationView2;
        ArrayList<PairingScreen> pairingScreen7;
        LottieAnimationView lottieAnimationView3;
        LottieAnimationView lottieAnimationView4;
        ArrayList<PairingScreen> pairingScreen8;
        MagicBandManageBandContent magicBandManageBandContent = this.magicBandManageBandContent;
        MagicBandManageBandContent magicBandManageBandContent2 = null;
        if (magicBandManageBandContent == null) {
            Intrinsics.throwUninitializedPropertyAccessException("magicBandManageBandContent");
            magicBandManageBandContent = null;
        }
        Assets assets = magicBandManageBandContent.getAssets();
        if (assets == null || (pairingScreen8 = assets.getPairingScreen()) == null) {
            pairingScreen = null;
        } else {
            Iterator<T> it = pairingScreen8.iterator();
            do {
                if (!it.hasNext()) {
                    throw new NoSuchElementException("Collection contains no element matching the predicate.");
                }
                pairingScreen = (PairingScreen) it.next();
            } while (!Intrinsics.areEqual(pairingScreen.getId(), "bandPairingBackgroundLottie"));
        }
        if (URLUtil.isValidUrl(pairingScreen != null ? pairingScreen.getUrl() : null)) {
            View view = getView();
            if (view != null && (lottieAnimationView4 = (LottieAnimationView) view.findViewById(R$id.background_animation)) != null) {
                lottieAnimationView4.setFailureListener(new LottieListener() { // from class: com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.pairing.HawkeyePairingFragment$$ExternalSyntheticLambda5
                    @Override // com.airbnb.lottie.LottieListener
                    public final void onResult(Object obj) {
                        HawkeyePairingFragment.updateAssets$lambda$6$lambda$5(this.f$0, (Throwable) obj);
                    }
                });
            }
            View view2 = getView();
            if (view2 != null && (lottieAnimationView3 = (LottieAnimationView) view2.findViewById(R$id.background_animation)) != null) {
                lottieAnimationView3.setAnimationFromUrl(pairingScreen != null ? pairingScreen.getUrl() : null);
            }
        }
        MagicBandManageBandContent magicBandManageBandContent3 = this.magicBandManageBandContent;
        if (magicBandManageBandContent3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("magicBandManageBandContent");
            magicBandManageBandContent3 = null;
        }
        Assets assets2 = magicBandManageBandContent3.getAssets();
        if (assets2 == null || (pairingScreen7 = assets2.getPairingScreen()) == null) {
            pairingScreen2 = null;
        } else {
            Iterator<T> it2 = pairingScreen7.iterator();
            do {
                if (!it2.hasNext()) {
                    throw new NoSuchElementException("Collection contains no element matching the predicate.");
                }
                pairingScreen2 = (PairingScreen) it2.next();
            } while (!Intrinsics.areEqual(pairingScreen2.getId(), "bandPairingLottie"));
        }
        if (URLUtil.isValidUrl(pairingScreen2 != null ? pairingScreen2.getUrl() : null)) {
            View view3 = getView();
            if (view3 != null && (lottieAnimationView2 = (LottieAnimationView) view3.findViewById(R$id.magic_band_animation)) != null) {
                lottieAnimationView2.setFailureListener(new LottieListener() { // from class: com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.pairing.HawkeyePairingFragment$$ExternalSyntheticLambda6
                    @Override // com.airbnb.lottie.LottieListener
                    public final void onResult(Object obj) {
                        HawkeyePairingFragment.updateAssets$lambda$9$lambda$8(this.f$0, (Throwable) obj);
                    }
                });
            }
            View view4 = getView();
            if (view4 != null && (lottieAnimationView = (LottieAnimationView) view4.findViewById(R$id.magic_band_animation)) != null) {
                lottieAnimationView.setAnimationFromUrl(pairingScreen2 != null ? pairingScreen2.getUrl() : null);
            }
        }
        MagicBandManageBandContent magicBandManageBandContent4 = this.magicBandManageBandContent;
        if (magicBandManageBandContent4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("magicBandManageBandContent");
            magicBandManageBandContent4 = null;
        }
        Assets assets3 = magicBandManageBandContent4.getAssets();
        if (assets3 == null || (pairingScreen6 = assets3.getPairingScreen()) == null) {
            pairingScreen3 = null;
        } else {
            Iterator<T> it3 = pairingScreen6.iterator();
            do {
                if (!it3.hasNext()) {
                    throw new NoSuchElementException("Collection contains no element matching the predicate.");
                }
                pairingScreen3 = (PairingScreen) it3.next();
            } while (!Intrinsics.areEqual(pairingScreen3.getId(), "batteryIcon"));
        }
        RequestCreator requestCreatorPlaceholder = Picasso.get().load(pairingScreen3 != null ? pairingScreen3.getUrl() : null).placeholder(R$drawable.magic_band_battery);
        View view5 = getView();
        requestCreatorPlaceholder.into(view5 != null ? (ImageView) view5.findViewById(R$id.imageViewBattery) : null);
        MagicBandManageBandContent magicBandManageBandContent5 = this.magicBandManageBandContent;
        if (magicBandManageBandContent5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("magicBandManageBandContent");
            magicBandManageBandContent5 = null;
        }
        Assets assets4 = magicBandManageBandContent5.getAssets();
        if (assets4 == null || (pairingScreen5 = assets4.getPairingScreen()) == null) {
            pairingScreen4 = null;
        } else {
            Iterator<T> it4 = pairingScreen5.iterator();
            do {
                if (!it4.hasNext()) {
                    throw new NoSuchElementException("Collection contains no element matching the predicate.");
                }
                pairingScreen4 = (PairingScreen) it4.next();
            } while (!Intrinsics.areEqual(pairingScreen4.getId(), "wandIcon"));
        }
        RequestCreator requestCreatorPlaceholder2 = Picasso.get().load(pairingScreen4 != null ? pairingScreen4.getUrl() : null).placeholder(R$drawable.magic_band_wand);
        View view6 = getView();
        requestCreatorPlaceholder2.into(view6 != null ? (ImageView) view6.findViewById(R$id.imageViewBand) : null);
        MagicBandManageBandContent magicBandManageBandContent6 = this.magicBandManageBandContent;
        if (magicBandManageBandContent6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("magicBandManageBandContent");
            magicBandManageBandContent6 = null;
        }
        String pairingLegalFootprint = magicBandManageBandContent6.getPairingLegalFootprint();
        View view7 = getView();
        if (view7 != null && (textView2 = (TextView) view7.findViewById(R$id.magic_band_legal_information)) != null) {
            textView2.setText(pairingLegalFootprint);
        }
        MagicBandManageBandContent magicBandManageBandContent7 = this.magicBandManageBandContent;
        if (magicBandManageBandContent7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("magicBandManageBandContent");
        } else {
            magicBandManageBandContent2 = magicBandManageBandContent7;
        }
        String pairingLegalFootprintAccessibility = magicBandManageBandContent2.getPairingLegalFootprintAccessibility();
        View view8 = getView();
        if (view8 == null || (textView = (TextView) view8.findViewById(R$id.magic_band_legal_information)) == null) {
            return;
        }
        textView.setContentDescription(pairingLegalFootprintAccessibility);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void updateAssets$lambda$6$lambda$5(HawkeyePairingFragment hawkeyePairingFragment, Throwable th) {
        LottieAnimationView lottieAnimationView;
        View view = hawkeyePairingFragment.getView();
        if (view == null || (lottieAnimationView = (LottieAnimationView) view.findViewById(R$id.background_animation)) == null) {
            return;
        }
        lottieAnimationView.setAnimation("lottie_pairing_background.json");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void updateAssets$lambda$9$lambda$8(HawkeyePairingFragment hawkeyePairingFragment, Throwable th) {
        LottieAnimationView lottieAnimationView;
        View view = hawkeyePairingFragment.getView();
        if (view == null || (lottieAnimationView = (LottieAnimationView) view.findViewById(R$id.magic_band_animation)) == null) {
            return;
        }
        lottieAnimationView.setAnimation("lottie_pairing_magic_band.json");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setUpdateType(HawkeyeUpdateType hawkeyeUpdateType) {
        this.updateType = hawkeyeUpdateType;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void handleUiState(HawkeyePairingViewModel.UiState uiState) {
        if ((uiState instanceof HawkeyePairingViewModel.UiState.PairingUnsuccessful) || Intrinsics.areEqual(uiState, HawkeyePairingViewModel.UiState.BluetoothScanningTimedOut.INSTANCE)) {
            displayDialog(getText(com.go.disney.disneycruise.dcl_magicband_plus.R$string.magicband_unsuccessful_pair_title).toString(), getText(com.go.disney.disneycruise.dcl_magicband_plus.R$string.magicband_unsuccessful_pair_message).toString(), getText(com.go.disney.disneycruise.dcl_magicband_plus.R$string.magicband_unsuccessful_pair_posetive_button_text).toString(), getText(com.go.disney.disneycruise.dcl_magicband_plus.R$string.magicband_unsuccessful_pair_negetive_button_text).toString(), new Function0() { // from class: com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.pairing.HawkeyePairingFragment$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return HawkeyePairingFragment.handleUiState$lambda$16(this.f$0);
                }
            }, new Function0() { // from class: com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.pairing.HawkeyePairingFragment$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return HawkeyePairingFragment.handleUiState$lambda$17(this.f$0);
                }
            });
            return;
        }
        if (uiState instanceof HawkeyePairingViewModel.UiState.PairingInProgress) {
            showParingStateView();
            getAnalytics$dcl_magicband_plus_release().trackPairingInProgressMagicBandsAction();
        } else {
            if (uiState instanceof HawkeyePairingViewModel.UiState.PairingCompleted) {
                getAnalytics$dcl_magicband_plus_release().trackPairingCompleteMagicBandsAction();
                FragmentActivity activity = getActivity();
                if (activity != null) {
                    activity.setResult(-1);
                }
                showCompleteStateView();
                return;
            }
            if (!(uiState instanceof HawkeyePairingViewModel.UiState.SkipPairing)) {
                throw new NoWhenBranchMatchedException();
            }
            onBackPressed();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit handleUiState$lambda$16(HawkeyePairingFragment hawkeyePairingFragment) {
        hawkeyePairingFragment.getAnalytics$dcl_magicband_plus_release().trackBluetoothPairMagicBandsAction();
        hawkeyePairingFragment.getViewModel().retryScanAndPair();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit handleUiState$lambda$17(HawkeyePairingFragment hawkeyePairingFragment) {
        hawkeyePairingFragment.getAnalytics$dcl_magicband_plus_release().trackBluetoothSkipForNowMagicBandsAction();
        hawkeyePairingFragment.getViewModel().skipPairingClicked();
        return Unit.INSTANCE;
    }

    private final void displayDialog(String title, String message, String positiveButtonText, String negativeButtonText, final Function0<Unit> positiveButtonClickListener, final Function0<Unit> negativeButtonClickListener) {
        AlertDialog.Builder builder = new AlertDialog.Builder(requireActivity());
        builder.setTitle(title);
        builder.setMessage(message);
        builder.setPositiveButton(positiveButtonText, new DialogInterface.OnClickListener() { // from class: com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.pairing.HawkeyePairingFragment$$ExternalSyntheticLambda8
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                positiveButtonClickListener.invoke();
            }
        });
        builder.setNegativeButton(negativeButtonText, new DialogInterface.OnClickListener() { // from class: com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.pairing.HawkeyePairingFragment$$ExternalSyntheticLambda9
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                negativeButtonClickListener.invoke();
            }
        });
        builder.setCancelable(false);
        builder.create().show();
    }

    private final void showParingStateView() {
        LottieAnimationView lottieAnimationView;
        TextView textView;
        TextView textView2;
        ConstraintLayout constraintLayout;
        ConstraintLayout constraintLayout2;
        View view = getView();
        if (view != null && (constraintLayout2 = (ConstraintLayout) view.findViewById(R$id.magic_band_searching_states_layout)) != null) {
            constraintLayout2.setVisibility(8);
        }
        View view2 = getView();
        if (view2 != null && (constraintLayout = (ConstraintLayout) view2.findViewById(R$id.magic_band_paring_state_layout)) != null) {
            constraintLayout.setVisibility(0);
        }
        View view3 = getView();
        if (view3 != null && (textView2 = (TextView) view3.findViewById(R$id.magic_band_pairing_state_tittle)) != null) {
            textView2.setText(getString(com.go.disney.disneycruise.dcl_magicband_plus.R$string.magicband_pairing_state_label));
        }
        View view4 = getView();
        if (view4 != null && (textView = (TextView) view4.findViewById(R$id.pairing_complete_icon)) != null) {
            textView.setVisibility(8);
        }
        View view5 = getView();
        if (view5 == null || (lottieAnimationView = (LottieAnimationView) view5.findViewById(R$id.mickey_loader)) == null) {
            return;
        }
        lottieAnimationView.setVisibility(0);
    }

    private final void showCompleteStateView() {
        LottieAnimationView lottieAnimationView;
        TextView textView;
        TextView textView2;
        ConstraintLayout constraintLayout;
        ConstraintLayout constraintLayout2;
        View view = getView();
        if (view != null && (constraintLayout2 = (ConstraintLayout) view.findViewById(R$id.magic_band_searching_states_layout)) != null) {
            constraintLayout2.setVisibility(8);
        }
        View view2 = getView();
        if (view2 != null && (constraintLayout = (ConstraintLayout) view2.findViewById(R$id.magic_band_paring_state_layout)) != null) {
            constraintLayout.setVisibility(0);
        }
        View view3 = getView();
        if (view3 != null && (textView2 = (TextView) view3.findViewById(R$id.magic_band_pairing_state_tittle)) != null) {
            textView2.setText(getString(com.go.disney.disneycruise.dcl_magicband_plus.R$string.magicband_pairing_complete_state_label));
        }
        View view4 = getView();
        if (view4 != null && (textView = (TextView) view4.findViewById(R$id.pairing_complete_icon)) != null) {
            textView.setVisibility(0);
        }
        View view5 = getView();
        if (view5 != null && (lottieAnimationView = (LottieAnimationView) view5.findViewById(R$id.mickey_loader)) != null) {
            lottieAnimationView.setVisibility(8);
        }
        if (this.showCelebrationScreen) {
            new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.pairing.HawkeyePairingFragment$$ExternalSyntheticLambda7
                @Override // java.lang.Runnable
                public final void run() {
                    HawkeyePairingFragment.showCompleteStateView$lambda$22(this.f$0);
                }
            }, 500L);
        } else {
            requireActivity().setResult(-1);
            requireActivity().onBackPressed();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showCompleteStateView$lambda$22(HawkeyePairingFragment hawkeyePairingFragment) {
        Navigator navigator = hawkeyePairingFragment.navigator;
        MagicBandConfiguration magicBandConfiguration = null;
        if (navigator == null) {
            Intrinsics.throwUninitializedPropertyAccessException(ChildPermissionToggleViewModel.KEY_APP_NAME);
            navigator = null;
        }
        HawkeyeLinkingConfirmationFragment.Companion companion = HawkeyeLinkingConfirmationFragment.INSTANCE;
        String str = hawkeyePairingFragment.guestId;
        if (str == null) {
            Intrinsics.throwUninitializedPropertyAccessException("guestId");
            str = null;
        }
        String str2 = hawkeyePairingFragment.bandId;
        if (str2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bandId");
            str2 = null;
        }
        HawkeyeLinkingConfirmationFragment.LinkingConfirmationParams linkingConfirmationParams = new HawkeyeLinkingConfirmationFragment.LinkingConfirmationParams(str, str2);
        MagicBandManageBandContent magicBandManageBandContent = hawkeyePairingFragment.magicBandManageBandContent;
        if (magicBandManageBandContent == null) {
            Intrinsics.throwUninitializedPropertyAccessException("magicBandManageBandContent");
            magicBandManageBandContent = null;
        }
        Assets assets = magicBandManageBandContent.getAssets();
        MagicBandConfiguration magicBandConfiguration2 = hawkeyePairingFragment.magicBandConfiguration;
        if (magicBandConfiguration2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("magicBandConfiguration");
        } else {
            magicBandConfiguration = magicBandConfiguration2;
        }
        navigator.navigateTo(companion.getNavigationEntry(linkingConfirmationParams, assets, magicBandConfiguration, hawkeyePairingFragment.updateType));
    }

    @Override // com.go.disney.disneycruise.app.DclFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        final AppCompatActivity appCompatActivity = fragmentActivityRequireActivity instanceof AppCompatActivity ? (AppCompatActivity) fragmentActivityRequireActivity : null;
        if (appCompatActivity != null) {
            initDependencyInjection();
            initViewModel();
            initViews();
            ImageView imageView = (ImageView) view.findViewById(R$id.closeButton);
            if (imageView != null) {
                imageView.setOnClickListener(new View.OnClickListener() { // from class: com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.pairing.HawkeyePairingFragment$$ExternalSyntheticLambda1
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        appCompatActivity.onBackPressed();
                    }
                });
            }
        }
        getAnalytics$dcl_magicband_plus_release().trackPairMagicBandState();
    }

    /* JADX INFO: compiled from: HawkeyePairingFragment.kt */
    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J2\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014H\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/pairing/HawkeyePairingFragment$Companion;", "", "<init>", "()V", "ASSET_BAND_PAIRING", "", "ASSET_BACKGROUND_PAIRING", "ASSET_BAND_ICON", "ASSET_BATTERY_ICON", "newInstance", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/pairing/HawkeyePairingFragment;", "data", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/pairing/HawkeyePairingFlowActivity$HawkeyePairingData;", "celebrationScreenFlag", "", "assets", "Lcom/go/disney/disneycruise/onboard/data/magicband/model/MagicBandManageBandContent;", "magicBandConfiguration", "Lcom/go/disney/disneycruise/onboard/data/magicband/model/MagicBandConfiguration;", "magicBandVersionDetails", "Lcom/go/disney/disneycruise/onboard/model/MagicBandUpdateMediaInformationResponse;", "dcl-magicband-plus_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        @JvmStatic
        public final HawkeyePairingFragment newInstance(HawkeyePairingFlowActivity.HawkeyePairingData data, boolean celebrationScreenFlag, MagicBandManageBandContent assets, MagicBandConfiguration magicBandConfiguration, MagicBandUpdateMediaInformationResponse magicBandVersionDetails) {
            Intrinsics.checkNotNullParameter(data, "data");
            Intrinsics.checkNotNullParameter(assets, "assets");
            Intrinsics.checkNotNullParameter(magicBandConfiguration, "magicBandConfiguration");
            HawkeyePairingFragment hawkeyePairingFragment = new HawkeyePairingFragment();
            Bundle bundle = new Bundle();
            bundle.putParcelable("PAIRING_DATA_KEY", data);
            bundle.putBoolean("PAIRING_CELEBRATION_FLAG", celebrationScreenFlag);
            bundle.putSerializable("PAIRING_MEDIA_KEY", assets);
            bundle.putSerializable("PAIRING_CONFIG_KEY", magicBandConfiguration);
            bundle.putSerializable("MAGICBAND_VERSION", magicBandVersionDetails);
            hawkeyePairingFragment.setArguments(bundle);
            return hawkeyePairingFragment;
        }
    }
}
