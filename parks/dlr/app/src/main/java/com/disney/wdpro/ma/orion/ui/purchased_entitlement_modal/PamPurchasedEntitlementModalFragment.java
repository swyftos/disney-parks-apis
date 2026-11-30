package com.disney.wdpro.ma.orion.ui.purchased_entitlement_modal;

import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.r;
import androidx.fragment.app.s0;
import androidx.lifecycle.s;
import androidx.lifecycle.w1;
import androidx.lifecycle.x1;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.ma.orion.ui.R;
import com.disney.wdpro.ma.orion.ui.booked_experiences.adapter.OrionBookedExperienceModalAdapter;
import com.disney.wdpro.ma.orion.ui.common.deeplinks.OrionDeepLinkCommonUtilsKt;
import com.disney.wdpro.ma.orion.ui.common.ui.loader.OrionVistaLoaderOverlay;
import com.disney.wdpro.ma.orion.ui.pam.half_stack.adapter.PamPurchasedModifyCtaComposableConfigDelegateAdapter;
import com.disney.wdpro.ma.orion.ui.purchased_entitlement_modal.adapter.delegates.PamPurchasedEntitlementBookedStatusRowDelegateAdapter;
import com.disney.wdpro.ma.orion.ui.purchased_entitlement_modal.adapter.delegates.PamPurchasedEntitlementHeaderDelegateAdapter;
import com.disney.wdpro.ma.orion.ui.purchased_entitlement_modal.config.PamPurchasedEntitlementModalNavData;
import com.disney.wdpro.ma.orion.ui.purchased_entitlement_modal.di.PamPurchasedEntitlementModalActivitySubcomponentProvider;
import com.disney.wdpro.ma.orion.ui.purchased_entitlement_modal.di.PamPurchasedEntitlementModalFragmentModule;
import com.disney.wdpro.ma.support.core.vm.MAViewModelFactory;
import com.disney.wdpro.ma.support.list_ui.adapter.delegates.MAHorzLineDelegateAdapter;
import com.disney.wdpro.ma.view_commons.dimension.MADimensionSpec;
import com.disney.wdpro.ma.view_commons.dimension.MADimensionSpecTransformer;
import com.disney.wdpro.ma.view_commons.modal.MABottomSheetActivity;
import com.newrelic.agent.android.api.v2.TraceFieldInterface;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.tracing.Trace;
import com.newrelic.agent.android.tracing.TraceMachine;
import java.util.ArrayList;
import javax.inject.Inject;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000\u0098\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 Q2\u00020\u00012\u00020\u0002:\u0001QB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0004J\u000f\u0010\u0007\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0007\u0010\u0004J\u0017\u0010\n\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0011\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0019\u0010\u0016\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J!\u0010\u001a\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ-\u0010#\u001a\u0004\u0018\u00010\"2\u0006\u0010\u001d\u001a\u00020\u001c2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001e2\b\u0010!\u001a\u0004\u0018\u00010 H\u0016¢\u0006\u0004\b#\u0010$J!\u0010&\u001a\u00020\u00052\u0006\u0010%\u001a\u00020\"2\b\u0010!\u001a\u0004\u0018\u00010 H\u0016¢\u0006\u0004\b&\u0010'J\u000f\u0010(\u001a\u00020\u0005H\u0016¢\u0006\u0004\b(\u0010\u0004J\u000f\u0010)\u001a\u00020\u0005H\u0016¢\u0006\u0004\b)\u0010\u0004R(\u0010,\u001a\b\u0012\u0004\u0012\u00020+0*8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/\"\u0004\b0\u00101R(\u00104\u001a\b\u0012\u0004\u0012\u000203028\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\b4\u00105\u001a\u0004\b6\u00107\"\u0004\b8\u00109R\"\u0010;\u001a\u00020:8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\b;\u0010<\u001a\u0004\b=\u0010>\"\u0004\b?\u0010@R\u0016\u0010B\u001a\u00020A8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bB\u0010CR\u0018\u0010E\u001a\u0004\u0018\u00010D8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bE\u0010FR\u001b\u0010K\u001a\u00020+8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bG\u0010H\u001a\u0004\bI\u0010JR\u001b\u0010P\u001a\u00020L8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bM\u0010H\u001a\u0004\bN\u0010O¨\u0006R"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/purchased_entitlement_modal/PamPurchasedEntitlementModalFragment;", "Landroidx/fragment/app/Fragment;", "Lcom/disney/wdpro/ma/view_commons/modal/MABottomSheetActivity$MABottomSheetDismissListener;", "<init>", "()V", "", "initRecyclerView", "initDependencyInjection", "Lcom/disney/wdpro/ma/orion/ui/purchased_entitlement_modal/config/PamPurchasedEntitlementModalNavData;", "navData", "initViewModel", "(Lcom/disney/wdpro/ma/orion/ui/purchased_entitlement_modal/config/PamPurchasedEntitlementModalNavData;)V", "Lcom/disney/wdpro/ma/orion/ui/purchased_entitlement_modal/PamPurchasedEntitlementModalViewModel$PamPurchasedEntitlementNavState;", "state", "handleNavState", "(Lcom/disney/wdpro/ma/orion/ui/purchased_entitlement_modal/PamPurchasedEntitlementModalViewModel$PamPurchasedEntitlementNavState;)V", "Lcom/disney/wdpro/ma/orion/ui/purchased_entitlement_modal/PamPurchasedEntitlementModalViewModel$PamPurchasedEntitlementModalScreenState;", "handleUiState", "(Lcom/disney/wdpro/ma/orion/ui/purchased_entitlement_modal/PamPurchasedEntitlementModalViewModel$PamPurchasedEntitlementModalScreenState;)V", "", "key", "Landroidx/fragment/app/r;", "sendBackKey", "(Ljava/lang/String;)Landroidx/fragment/app/r;", "Landroid/os/Parcelable;", "data", "sendBackParcelableData", "(Ljava/lang/String;Landroid/os/Parcelable;)Landroidx/fragment/app/r;", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onDestroyView", "onBottomSheetDismissed", "Lcom/disney/wdpro/ma/support/core/vm/MAViewModelFactory;", "Lcom/disney/wdpro/ma/orion/ui/purchased_entitlement_modal/PamPurchasedEntitlementModalViewModel;", "viewModelFactory", "Lcom/disney/wdpro/ma/support/core/vm/MAViewModelFactory;", "getViewModelFactory$orion_ui_release", "()Lcom/disney/wdpro/ma/support/core/vm/MAViewModelFactory;", "setViewModelFactory$orion_ui_release", "(Lcom/disney/wdpro/ma/support/core/vm/MAViewModelFactory;)V", "Lcom/disney/wdpro/ma/view_commons/dimension/MADimensionSpecTransformer;", "Lcom/disney/wdpro/ma/view_commons/dimension/MADimensionSpec$MADimensionInPx;", "pixelDimensionTransformer", "Lcom/disney/wdpro/ma/view_commons/dimension/MADimensionSpecTransformer;", "getPixelDimensionTransformer$orion_ui_release", "()Lcom/disney/wdpro/ma/view_commons/dimension/MADimensionSpecTransformer;", "setPixelDimensionTransformer$orion_ui_release", "(Lcom/disney/wdpro/ma/view_commons/dimension/MADimensionSpecTransformer;)V", "Lcom/disney/wdpro/commons/x;", "time", "Lcom/disney/wdpro/commons/x;", "getTime$orion_ui_release", "()Lcom/disney/wdpro/commons/x;", "setTime$orion_ui_release", "(Lcom/disney/wdpro/commons/x;)V", "Landroidx/recyclerview/widget/RecyclerView;", "bookedExperienceModalRecyclerView", "Landroidx/recyclerview/widget/RecyclerView;", "Lcom/disney/wdpro/ma/orion/ui/common/ui/loader/OrionVistaLoaderOverlay;", "loaderOverlay", "Lcom/disney/wdpro/ma/orion/ui/common/ui/loader/OrionVistaLoaderOverlay;", "viewModel$delegate", "Lkotlin/Lazy;", "getViewModel", "()Lcom/disney/wdpro/ma/orion/ui/purchased_entitlement_modal/PamPurchasedEntitlementModalViewModel;", "viewModel", "Lcom/disney/wdpro/ma/orion/ui/booked_experiences/adapter/OrionBookedExperienceModalAdapter;", "adapter$delegate", "getAdapter", "()Lcom/disney/wdpro/ma/orion/ui/booked_experiences/adapter/OrionBookedExperienceModalAdapter;", "adapter", "Companion", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@Instrumented
@SourceDebugExtension({"SMAP\nPamPurchasedEntitlementModalFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PamPurchasedEntitlementModalFragment.kt\ncom/disney/wdpro/ma/orion/ui/purchased_entitlement_modal/PamPurchasedEntitlementModalFragment\n+ 2 FragmentViewModelLazy.kt\nandroidx/fragment/app/FragmentViewModelLazyKt\n+ 3 BundleExtensions.kt\ncom/disney/wdpro/ma/support/core/extensions/BundleExtensionsKt\n*L\n1#1,259:1\n106#2,15:260\n9#3,4:275\n*S KotlinDebug\n*F\n+ 1 PamPurchasedEntitlementModalFragment.kt\ncom/disney/wdpro/ma/orion/ui/purchased_entitlement_modal/PamPurchasedEntitlementModalFragment\n*L\n64#1:260,15\n89#1:275,4\n*E\n"})
public final class PamPurchasedEntitlementModalFragment extends Fragment implements MABottomSheetActivity.MABottomSheetDismissListener, TraceFieldInterface {

    @NotNull
    private static final String PAM_PURCHASED_MODAL_NAV_DATA_KEY = "pamPurchasedModalNavData";

    @NotNull
    public static final String PAM_PURCHASED_MODAL_NAV_SWITCH_TO_MY_DAY_TAB = "PAM_PURCHASED_MODAL_NAV_SWITCH_TO_MY_DAY_TAB";

    @NotNull
    public static final String PAM_PURCHASED_MODAL_NAV_TO_FLEX_BOOKING_FLOW = "PAM_PURCHASED_MODAL_NAV_TO_FLEX_BOOKING_FLOW";

    @NotNull
    public static final String PAM_PURCHASED_MODAL_NAV_TO_FLEX_CANCEL = "PAM_PURCHASED_MODAL_NAV_TO_FLEX_CANCEL";

    @NotNull
    public static final String PAM_PURCHASED_MODAL_NAV_TO_FLEX_DETAILS = "PAM_PURCHASED_MODAL_NAV_TO_FLEX_DETAILS";

    @NotNull
    public static final String PAM_PURCHASED_MODAL_NAV_TO_FLEX_MODS = "PAM_PURCHASED_MODAL_NAV_TO_FLEX_MODS";

    @NotNull
    public static final String PAM_PURCHASED_MODAL_NAV_TO_FLEX_REDEEM = "PAM_PURCHASED_MODAL_NAV_TO_FLEX_REDEEM";

    @NotNull
    public static final String PAM_PURCHASED_MODAL_NAV_TO_ILL_DETAILS = "PAM_PURCHASED_MODAL_NAV_TO_ILL_DETAILS";

    @NotNull
    public static final String PAM_PURCHASED_MODAL_NAV_TO_ILL_PURCHASE_FLOW = "PAM_PURCHASED_MODAL_NAV_TO_ILL_PURCHASE_FLOW";

    @NotNull
    public static final String PAM_PURCHASED_MODAL_NAV_TO_VQ_DETAILS = "PAM_PURCHASED_MODAL_NAV_TO_VQ_DETAILS";

    @NotNull
    public static final String PAM_PURCHASED_MODAL_NAV_TO_VQ_JOIN_ANOTHER = "PAM_PURCHASED_MODAL_NAV_TO_VQ_JOIN_ANOTHER";

    @NotNull
    public static final String PAM_PURCHASED_MODAL_NAV_TO_VQ_LEAVE_QUEUE = "PAM_PURCHASED_MODAL_NAV_TO_VQ_LEAVE_QUEUE";

    @NotNull
    public static final String PAM_PURCHASED_MODAL_NAV_TO_VQ_REDEEM = "PAM_PURCHASED_MODAL_NAV_TO_VQ_REDEEM";
    public Trace _nr_trace;

    /* JADX INFO: renamed from: adapter$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy adapter;
    private RecyclerView bookedExperienceModalRecyclerView;

    @Nullable
    private OrionVistaLoaderOverlay loaderOverlay;

    @Inject
    public MADimensionSpecTransformer<MADimensionSpec.MADimensionInPx> pixelDimensionTransformer;

    @Inject
    public x time;

    /* JADX INFO: renamed from: viewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy viewModel;

    @Inject
    public MAViewModelFactory<PamPurchasedEntitlementModalViewModel> viewModelFactory;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007R\u000e\u0010\b\u001a\u00020\tX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\tX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\tX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\tX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\tX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\tX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\tX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\tX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\tX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\tX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\tX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\tX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/purchased_entitlement_modal/PamPurchasedEntitlementModalFragment$Companion;", "", "<init>", "()V", "newInstance", "Lcom/disney/wdpro/ma/orion/ui/purchased_entitlement_modal/PamPurchasedEntitlementModalFragment;", "navData", "Lcom/disney/wdpro/ma/orion/ui/purchased_entitlement_modal/config/PamPurchasedEntitlementModalNavData;", PamPurchasedEntitlementModalFragment.PAM_PURCHASED_MODAL_NAV_SWITCH_TO_MY_DAY_TAB, "", PamPurchasedEntitlementModalFragment.PAM_PURCHASED_MODAL_NAV_TO_FLEX_BOOKING_FLOW, PamPurchasedEntitlementModalFragment.PAM_PURCHASED_MODAL_NAV_TO_ILL_PURCHASE_FLOW, PamPurchasedEntitlementModalFragment.PAM_PURCHASED_MODAL_NAV_TO_FLEX_DETAILS, PamPurchasedEntitlementModalFragment.PAM_PURCHASED_MODAL_NAV_TO_FLEX_MODS, PamPurchasedEntitlementModalFragment.PAM_PURCHASED_MODAL_NAV_TO_FLEX_CANCEL, PamPurchasedEntitlementModalFragment.PAM_PURCHASED_MODAL_NAV_TO_ILL_DETAILS, PamPurchasedEntitlementModalFragment.PAM_PURCHASED_MODAL_NAV_TO_VQ_DETAILS, PamPurchasedEntitlementModalFragment.PAM_PURCHASED_MODAL_NAV_TO_VQ_JOIN_ANOTHER, PamPurchasedEntitlementModalFragment.PAM_PURCHASED_MODAL_NAV_TO_VQ_LEAVE_QUEUE, PamPurchasedEntitlementModalFragment.PAM_PURCHASED_MODAL_NAV_TO_VQ_REDEEM, PamPurchasedEntitlementModalFragment.PAM_PURCHASED_MODAL_NAV_TO_FLEX_REDEEM, "PAM_PURCHASED_MODAL_NAV_DATA_KEY", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final PamPurchasedEntitlementModalFragment newInstance(@NotNull PamPurchasedEntitlementModalNavData navData) {
            Intrinsics.checkNotNullParameter(navData, "navData");
            PamPurchasedEntitlementModalFragment pamPurchasedEntitlementModalFragment = new PamPurchasedEntitlementModalFragment();
            Bundle bundle = new Bundle();
            bundle.putParcelable(PamPurchasedEntitlementModalFragment.PAM_PURCHASED_MODAL_NAV_DATA_KEY, navData);
            pamPurchasedEntitlementModalFragment.setArguments(bundle);
            return pamPurchasedEntitlementModalFragment;
        }

        private Companion() {
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.ma.orion.ui.purchased_entitlement_modal.PamPurchasedEntitlementModalFragment$initViewModel$1, reason: invalid class name */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    static final /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function1<PamPurchasedEntitlementModalViewModel.PamPurchasedEntitlementModalScreenState, Unit> {
        AnonymousClass1(Object obj) {
            super(1, obj, PamPurchasedEntitlementModalFragment.class, "handleUiState", "handleUiState(Lcom/disney/wdpro/ma/orion/ui/purchased_entitlement_modal/PamPurchasedEntitlementModalViewModel$PamPurchasedEntitlementModalScreenState;)V", 0);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public /* bridge */ /* synthetic */ Object invoke(Object obj) throws NoWhenBranchMatchedException {
            invoke((PamPurchasedEntitlementModalViewModel.PamPurchasedEntitlementModalScreenState) obj);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public final void invoke(PamPurchasedEntitlementModalViewModel.PamPurchasedEntitlementModalScreenState pamPurchasedEntitlementModalScreenState) throws NoWhenBranchMatchedException {
            Intrinsics.checkNotNullParameter(pamPurchasedEntitlementModalScreenState, "p0");
            ((PamPurchasedEntitlementModalFragment) ((CallableReference) this).receiver).handleUiState(pamPurchasedEntitlementModalScreenState);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.ma.orion.ui.purchased_entitlement_modal.PamPurchasedEntitlementModalFragment$initViewModel$2, reason: invalid class name */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    static final /* synthetic */ class AnonymousClass2 extends FunctionReferenceImpl implements Function1<PamPurchasedEntitlementModalViewModel.PamPurchasedEntitlementNavState, Unit> {
        AnonymousClass2(Object obj) {
            super(1, obj, PamPurchasedEntitlementModalFragment.class, "handleNavState", "handleNavState(Lcom/disney/wdpro/ma/orion/ui/purchased_entitlement_modal/PamPurchasedEntitlementModalViewModel$PamPurchasedEntitlementNavState;)V", 0);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public /* bridge */ /* synthetic */ Object invoke(Object obj) throws NoWhenBranchMatchedException {
            invoke((PamPurchasedEntitlementModalViewModel.PamPurchasedEntitlementNavState) obj);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public final void invoke(PamPurchasedEntitlementModalViewModel.PamPurchasedEntitlementNavState pamPurchasedEntitlementNavState) throws NoWhenBranchMatchedException {
            Intrinsics.checkNotNullParameter(pamPurchasedEntitlementNavState, "p0");
            ((PamPurchasedEntitlementModalFragment) ((CallableReference) this).receiver).handleNavState(pamPurchasedEntitlementNavState);
        }
    }

    public PamPurchasedEntitlementModalFragment() {
        Function0 function0 = new Function0() { // from class: com.disney.wdpro.ma.orion.ui.purchased_entitlement_modal.a
            public final Object invoke() {
                return this.a.getViewModelFactory$orion_ui_release();
            }
        };
        final Function0<Fragment> function1 = new Function0<Fragment>() { // from class: com.disney.wdpro.ma.orion.ui.purchased_entitlement_modal.PamPurchasedEntitlementModalFragment$special$$inlined$viewModels$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @NotNull
            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final Fragment m783invoke() {
                return this;
            }
        };
        final Lazy lazy = LazyKt.lazy(LazyThreadSafetyMode.NONE, new Function0<x1>() { // from class: com.disney.wdpro.ma.orion.ui.purchased_entitlement_modal.PamPurchasedEntitlementModalFragment$special$$inlined$viewModels$default$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @NotNull
            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final x1 m784invoke() {
                return (x1) function1.invoke();
            }
        });
        final Function0 function2 = null;
        this.viewModel = s0.b(this, Reflection.getOrCreateKotlinClass(PamPurchasedEntitlementModalViewModel.class), new Function0<w1>() { // from class: com.disney.wdpro.ma.orion.ui.purchased_entitlement_modal.PamPurchasedEntitlementModalFragment$special$$inlined$viewModels$default$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @NotNull
            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final w1 m785invoke() {
                return s0.a(lazy).getViewModelStore();
            }
        }, new Function0<z5.a>() { // from class: com.disney.wdpro.ma.orion.ui.purchased_entitlement_modal.PamPurchasedEntitlementModalFragment$special$$inlined$viewModels$default$4
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @NotNull
            public final z5.a invoke() {
                z5.a aVar;
                Function0 function3 = function2;
                if (function3 != null && (aVar = (z5.a) function3.invoke()) != null) {
                    return aVar;
                }
                s sVarA = s0.a(lazy);
                s sVar = sVarA instanceof s ? sVarA : null;
                return sVar != null ? sVar.getDefaultViewModelCreationExtras() : z5.a.b.c;
            }
        }, function0);
        this.adapter = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.ma.orion.ui.purchased_entitlement_modal.b
            public final Object invoke() {
                return PamPurchasedEntitlementModalFragment.adapter_delegate$lambda$0(this.a);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final OrionBookedExperienceModalAdapter adapter_delegate$lambda$0(PamPurchasedEntitlementModalFragment pamPurchasedEntitlementModalFragment) {
        Pair pair = TuplesKt.to(1012, new PamPurchasedEntitlementBookedStatusRowDelegateAdapter(pamPurchasedEntitlementModalFragment.getPixelDimensionTransformer$orion_ui_release()));
        MAHorzLineDelegateAdapter.Companion companion = MAHorzLineDelegateAdapter.Companion;
        return new OrionBookedExperienceModalAdapter(MapsKt.mutableMapOf(new Pair[]{pair, TuplesKt.to(Integer.valueOf(companion.getVIEW_TYPE()), new MAHorzLineDelegateAdapter()), TuplesKt.to(1011, new PamPurchasedEntitlementHeaderDelegateAdapter(pamPurchasedEntitlementModalFragment.getTime$orion_ui_release())), TuplesKt.to(1013, new PamPurchasedModifyCtaComposableConfigDelegateAdapter()), TuplesKt.to(Integer.valueOf(companion.getVIEW_TYPE()), new MAHorzLineDelegateAdapter())}));
    }

    private final OrionBookedExperienceModalAdapter getAdapter() {
        return (OrionBookedExperienceModalAdapter) this.adapter.getValue();
    }

    private final PamPurchasedEntitlementModalViewModel getViewModel() {
        return (PamPurchasedEntitlementModalViewModel) this.viewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void handleNavState(PamPurchasedEntitlementModalViewModel.PamPurchasedEntitlementNavState state) throws NoWhenBranchMatchedException {
        if (state instanceof PamPurchasedEntitlementModalViewModel.PamPurchasedEntitlementNavState.NavigateToPurchaseAnotherFlow) {
            getViewModel().navigateWithDeepLink(((PamPurchasedEntitlementModalViewModel.PamPurchasedEntitlementNavState.NavigateToPurchaseAnotherFlow) state).getPurchaseAnother().getData().getDeepLink());
            r activity = getActivity();
            if (activity != null) {
                activity.finish();
                return;
            }
            return;
        }
        if (state instanceof PamPurchasedEntitlementModalViewModel.PamPurchasedEntitlementNavState.NavigateToAudioTales) {
            getViewModel().navigateWithDeepLink(((PamPurchasedEntitlementModalViewModel.PamPurchasedEntitlementNavState.NavigateToAudioTales) state).getAudioTales().getData().getDeepLink());
            r activity2 = getActivity();
            if (activity2 != null) {
                activity2.finish();
                return;
            }
            return;
        }
        if (state instanceof PamPurchasedEntitlementModalViewModel.PamPurchasedEntitlementNavState.NavigateToModifyFlow) {
            getViewModel().navigateToModifyProductFlow(((PamPurchasedEntitlementModalViewModel.PamPurchasedEntitlementNavState.NavigateToModifyFlow) state).getData());
            r activity3 = getActivity();
            if (activity3 != null) {
                activity3.finish();
                return;
            }
            return;
        }
        if (state instanceof PamPurchasedEntitlementModalViewModel.PamPurchasedEntitlementNavState.NavigateToPhotoPassLenses) {
            getViewModel().navigateWithDeepLink(((PamPurchasedEntitlementModalViewModel.PamPurchasedEntitlementNavState.NavigateToPhotoPassLenses) state).getPhotoPassLenses().getData().getDeepLink());
            r activity4 = getActivity();
            if (activity4 != null) {
                activity4.finish();
                return;
            }
            return;
        }
        if (state instanceof PamPurchasedEntitlementModalViewModel.PamPurchasedEntitlementNavState.NavigateToPhotoPassPhotos) {
            getViewModel().navigateWithDeepLink(((PamPurchasedEntitlementModalViewModel.PamPurchasedEntitlementNavState.NavigateToPhotoPassPhotos) state).getPhotoPassPhotos().getData().getDeepLink());
            r activity5 = getActivity();
            if (activity5 != null) {
                activity5.finish();
                return;
            }
            return;
        }
        if (state instanceof PamPurchasedEntitlementModalViewModel.PamPurchasedEntitlementNavState.NavigateToRedeem) {
            getViewModel().navigateToRedeemFlow(((PamPurchasedEntitlementModalViewModel.PamPurchasedEntitlementNavState.NavigateToRedeem) state).getRedeemPlanId());
            r activity6 = getActivity();
            if (activity6 != null) {
                activity6.finish();
                return;
            }
            return;
        }
        if (state instanceof PamPurchasedEntitlementModalViewModel.PamPurchasedEntitlementNavState.NavigateToExperienceTracker) {
            PamPurchasedEntitlementModalViewModel viewModel = getViewModel();
            PamPurchasedEntitlementModalViewModel.PamPurchasedEntitlementNavState.NavigateToExperienceTracker navigateToExperienceTracker = (PamPurchasedEntitlementModalViewModel.PamPurchasedEntitlementNavState.NavigateToExperienceTracker) state;
            String deepLink = navigateToExperienceTracker.getExperience().getData().getDeepLink();
            String selectedDate = navigateToExperienceTracker.getSelectedDate();
            if (selectedDate == null) {
                selectedDate = "";
            }
            Pair pair = TuplesKt.to("{selectedDate}", selectedDate);
            String productId = navigateToExperienceTracker.getProductId();
            viewModel.navigateWithDeepLink(OrionDeepLinkCommonUtilsKt.replace(deepLink, pair, TuplesKt.to("{productId}", productId != null ? productId : "")));
            r activity7 = getActivity();
            if (activity7 != null) {
                activity7.finish();
                return;
            }
            return;
        }
        if (state instanceof PamPurchasedEntitlementModalViewModel.PamPurchasedEntitlementNavState.NavigateToShowParty) {
            PamPurchasedEntitlementModalViewModel.PamPurchasedEntitlementNavState.NavigateToShowParty navigateToShowParty = (PamPurchasedEntitlementModalViewModel.PamPurchasedEntitlementNavState.NavigateToShowParty) state;
            getViewModel().navigateToShowPartyModel(navigateToShowParty.getShowParty().getTitleText(), navigateToShowParty.getShowParty().getTitleAccessibility(), navigateToShowParty.getShowParty().getShowPartyGuests());
            r activity8 = getActivity();
            if (activity8 != null) {
                activity8.finish();
                return;
            }
            return;
        }
        if (!(state instanceof PamPurchasedEntitlementModalViewModel.PamPurchasedEntitlementNavState.NavigateToChangeDatePark)) {
            throw new NoWhenBranchMatchedException();
        }
        PamPurchasedEntitlementModalViewModel viewModel2 = getViewModel();
        PamPurchasedEntitlementModalViewModel.PamPurchasedEntitlementNavState.NavigateToChangeDatePark navigateToChangeDatePark = (PamPurchasedEntitlementModalViewModel.PamPurchasedEntitlementNavState.NavigateToChangeDatePark) state;
        String deepLink2 = navigateToChangeDatePark.getChangeDatePark().getData().getDeepLink();
        String orderId = navigateToChangeDatePark.getOrderDetails().getOrderId();
        if (orderId == null) {
            orderId = "";
        }
        Pair pair2 = TuplesKt.to("{orderId}", orderId);
        String orderItemId = navigateToChangeDatePark.getOrderDetails().getOrderItemId();
        viewModel2.navigateWithDeepLink(OrionDeepLinkCommonUtilsKt.replace(deepLink2, pair2, TuplesKt.to("{orderItemId}", orderItemId != null ? orderItemId : "")));
        r activity9 = getActivity();
        if (activity9 != null) {
            activity9.finish();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void handleUiState(PamPurchasedEntitlementModalViewModel.PamPurchasedEntitlementModalScreenState state) throws NoWhenBranchMatchedException {
        View view = null;
        if (state instanceof PamPurchasedEntitlementModalViewModel.PamPurchasedEntitlementModalScreenState.DisplayOptions) {
            OrionVistaLoaderOverlay orionVistaLoaderOverlay = this.loaderOverlay;
            if (orionVistaLoaderOverlay != null) {
                orionVistaLoaderOverlay.dismiss(false);
            }
            View view2 = this.bookedExperienceModalRecyclerView;
            if (view2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bookedExperienceModalRecyclerView");
            } else {
                view = view2;
            }
            view.setVisibility(0);
            getAdapter().submitList(((PamPurchasedEntitlementModalViewModel.PamPurchasedEntitlementModalScreenState.DisplayOptions) state).getOptions());
            return;
        }
        if (!(state instanceof PamPurchasedEntitlementModalViewModel.PamPurchasedEntitlementModalScreenState.Loading)) {
            if (!Intrinsics.areEqual(state, PamPurchasedEntitlementModalViewModel.PamPurchasedEntitlementModalScreenState.ScreenContentError.INSTANCE)) {
                throw new NoWhenBranchMatchedException();
            }
            r activity = getActivity();
            if (activity != null) {
                activity.finish();
                return;
            }
            return;
        }
        View view3 = this.bookedExperienceModalRecyclerView;
        if (view3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bookedExperienceModalRecyclerView");
        } else {
            view = view3;
        }
        view.setVisibility(8);
        OrionVistaLoaderOverlay orionVistaLoaderOverlay2 = this.loaderOverlay;
        if (orionVistaLoaderOverlay2 != null) {
            OrionVistaLoaderOverlay.show$default(orionVistaLoaderOverlay2, ((PamPurchasedEntitlementModalViewModel.PamPurchasedEntitlementModalScreenState.Loading) state).getMessage(), null, null, false, 14, null);
        }
    }

    private final void initDependencyInjection() {
        PamPurchasedEntitlementModalActivitySubcomponentProvider activity = getActivity();
        Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type com.disney.wdpro.ma.orion.ui.purchased_entitlement_modal.di.PamPurchasedEntitlementModalActivitySubcomponentProvider");
        activity.pamPurchasedEntitlementModalActivitySubcomponent().getPamPurchasedEntitlementModalFragmentSubcomponentBuilder().bookedExperienceModule(new PamPurchasedEntitlementModalFragmentModule(this)).build().inject(this);
    }

    private final void initRecyclerView() {
        RecyclerView recyclerView = this.bookedExperienceModalRecyclerView;
        RecyclerView recyclerView2 = null;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bookedExperienceModalRecyclerView");
            recyclerView = null;
        }
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        RecyclerView recyclerView3 = this.bookedExperienceModalRecyclerView;
        if (recyclerView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bookedExperienceModalRecyclerView");
        } else {
            recyclerView2 = recyclerView3;
        }
        recyclerView2.setAdapter(getAdapter());
    }

    private final void initViewModel(PamPurchasedEntitlementModalNavData navData) {
        getViewModel().getScreenState().observe(getViewLifecycleOwner(), new PamPurchasedEntitlementModalFragmentKt$sam$androidx_lifecycle_Observer$0(new AnonymousClass1(this)));
        getViewModel().getNavState().observe(getViewLifecycleOwner(), new PamPurchasedEntitlementModalFragmentKt$sam$androidx_lifecycle_Observer$0(new AnonymousClass2(this)));
        getViewModel().initialize(navData);
    }

    private final r sendBackKey(String key) {
        r activity = getActivity();
        if (activity == null) {
            return null;
        }
        activity.setResult(-1, new Intent().putExtra(key, true));
        activity.onBackPressed();
        return activity;
    }

    private final r sendBackParcelableData(String key, Parcelable data) {
        r activity = getActivity();
        if (activity == null) {
            return null;
        }
        activity.setResult(-1, new Intent().putExtra(key, data));
        activity.onBackPressed();
        return activity;
    }

    @NotNull
    public final MADimensionSpecTransformer<MADimensionSpec.MADimensionInPx> getPixelDimensionTransformer$orion_ui_release() {
        MADimensionSpecTransformer<MADimensionSpec.MADimensionInPx> mADimensionSpecTransformer = this.pixelDimensionTransformer;
        if (mADimensionSpecTransformer != null) {
            return mADimensionSpecTransformer;
        }
        Intrinsics.throwUninitializedPropertyAccessException("pixelDimensionTransformer");
        return null;
    }

    @NotNull
    public final x getTime$orion_ui_release() {
        x xVar = this.time;
        if (xVar != null) {
            return xVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("time");
        return null;
    }

    @NotNull
    public final MAViewModelFactory<PamPurchasedEntitlementModalViewModel> getViewModelFactory$orion_ui_release() {
        MAViewModelFactory<PamPurchasedEntitlementModalViewModel> mAViewModelFactory = this.viewModelFactory;
        if (mAViewModelFactory != null) {
            return mAViewModelFactory;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModelFactory");
        return null;
    }

    public void onBottomSheetDismissed() {
        getViewModel().onHalfStackDismiss();
    }

    @Nullable
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        try {
            TraceMachine.enterMethod(this._nr_trace, "PamPurchasedEntitlementModalFragment#onCreateView", (ArrayList) null);
        } catch (NoSuchFieldError unused) {
            TraceMachine.enterMethod((Trace) null, "PamPurchasedEntitlementModalFragment#onCreateView", (ArrayList) null);
        }
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewInflate = inflater.inflate(R.layout.fragment_pam_purchased_entitlement_experience_modal, container, false);
        TraceMachine.exitMethod();
        return viewInflate;
    }

    public void onDestroyView() {
        this.loaderOverlay = null;
        super.onDestroyView();
    }

    protected void onStart() {
        super.onStart();
    }

    protected void onStop() {
        super.onStop();
    }

    public void onViewCreated(@NotNull View view, @Nullable Bundle savedInstanceState) {
        PamPurchasedEntitlementModalNavData pamPurchasedEntitlementModalNavData;
        Parcelable parcelable;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        Bundle arguments = getArguments();
        OrionVistaLoaderOverlay orionVistaLoaderOverlay = null;
        if (arguments != null) {
            if (Build.VERSION.SDK_INT >= 33) {
                parcelable = (Parcelable) arguments.getParcelable(PAM_PURCHASED_MODAL_NAV_DATA_KEY, PamPurchasedEntitlementModalNavData.class);
            } else {
                Parcelable parcelable2 = arguments.getParcelable(PAM_PURCHASED_MODAL_NAV_DATA_KEY);
                if (!(parcelable2 instanceof PamPurchasedEntitlementModalNavData)) {
                    parcelable2 = null;
                }
                parcelable = (PamPurchasedEntitlementModalNavData) parcelable2;
            }
            pamPurchasedEntitlementModalNavData = (PamPurchasedEntitlementModalNavData) parcelable;
        } else {
            pamPurchasedEntitlementModalNavData = null;
        }
        if (pamPurchasedEntitlementModalNavData == null) {
            throw new IllegalArgumentException("Required value was null.");
        }
        RecyclerView recyclerViewFindViewById = view.findViewById(R.id.pamPurchasedEntitlementRecyclerView);
        Intrinsics.checkNotNullExpressionValue(recyclerViewFindViewById, "findViewById(...)");
        this.bookedExperienceModalRecyclerView = recyclerViewFindViewById;
        OrionVistaLoaderOverlay orionVistaLoaderOverlay2 = (OrionVistaLoaderOverlay) view.findViewById(R.id.pamEntitlementExperienceLoader);
        if (orionVistaLoaderOverlay2 != null) {
            OrionVistaLoaderOverlay.configure$default(orionVistaLoaderOverlay2, "OrionPamPurchasedEntitlementModalLoader", Reflection.getOrCreateKotlinClass(PamPurchasedEntitlementModalFragment.class).getSimpleName(), null, null, 12, null);
            orionVistaLoaderOverlay = orionVistaLoaderOverlay2;
        }
        this.loaderOverlay = orionVistaLoaderOverlay;
        initDependencyInjection();
        initViewModel(pamPurchasedEntitlementModalNavData);
        initRecyclerView();
    }

    public final void setPixelDimensionTransformer$orion_ui_release(@NotNull MADimensionSpecTransformer<MADimensionSpec.MADimensionInPx> mADimensionSpecTransformer) {
        Intrinsics.checkNotNullParameter(mADimensionSpecTransformer, "<set-?>");
        this.pixelDimensionTransformer = mADimensionSpecTransformer;
    }

    public final void setTime$orion_ui_release(@NotNull x xVar) {
        Intrinsics.checkNotNullParameter(xVar, "<set-?>");
        this.time = xVar;
    }

    public final void setViewModelFactory$orion_ui_release(@NotNull MAViewModelFactory<PamPurchasedEntitlementModalViewModel> mAViewModelFactory) {
        Intrinsics.checkNotNullParameter(mAViewModelFactory, "<set-?>");
        this.viewModelFactory = mAViewModelFactory;
    }
}
