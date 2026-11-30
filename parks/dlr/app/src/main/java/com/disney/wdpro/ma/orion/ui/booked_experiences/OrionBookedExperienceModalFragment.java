package com.disney.wdpro.ma.orion.ui.booked_experiences;

import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.s0;
import androidx.lifecycle.s;
import androidx.lifecycle.w1;
import androidx.lifecycle.x1;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.ma.orion.ui.R;
import com.disney.wdpro.ma.orion.ui.booked_experiences.adapter.OrionBookedExperienceModalAdapter;
import com.disney.wdpro.ma.orion.ui.booked_experiences.adapter.delegates.OrionBookedExperienceHeaderDelegateAdapter;
import com.disney.wdpro.ma.orion.ui.booked_experiences.adapter.delegates.OrionBookedExperienceOptionDelegateAdapter;
import com.disney.wdpro.ma.orion.ui.booked_experiences.config.OrionBookedExperienceModalNavData;
import com.disney.wdpro.ma.orion.ui.booked_experiences.di.OrionBookedExperienceModalActivitySubcomponentProvider;
import com.disney.wdpro.ma.orion.ui.booked_experiences.di.OrionBookedExperienceModalFragmentModule;
import com.disney.wdpro.ma.orion.ui.common.ui.loader.OrionVistaLoaderOverlay;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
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
@Metadata(d1 = {"\u0000\u0098\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 N2\u00020\u00012\u00020\u0002:\u0001NB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0004J\u000f\u0010\u0007\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0007\u0010\u0004J\u0017\u0010\n\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0011\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0019\u0010\u0016\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J!\u0010\u001a\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001e\u001a\u00020\u00052\u0006\u0010\u001d\u001a\u00020\u001cH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ-\u0010'\u001a\u0004\u0018\u00010&2\u0006\u0010!\u001a\u00020 2\b\u0010#\u001a\u0004\u0018\u00010\"2\b\u0010%\u001a\u0004\u0018\u00010$H\u0016¢\u0006\u0004\b'\u0010(J!\u0010*\u001a\u00020\u00052\u0006\u0010)\u001a\u00020&2\b\u0010%\u001a\u0004\u0018\u00010$H\u0016¢\u0006\u0004\b*\u0010+J\u000f\u0010,\u001a\u00020\u0005H\u0016¢\u0006\u0004\b,\u0010\u0004J\u000f\u0010-\u001a\u00020\u0005H\u0016¢\u0006\u0004\b-\u0010\u0004R(\u00100\u001a\b\u0012\u0004\u0012\u00020/0.8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\b0\u00101\u001a\u0004\b2\u00103\"\u0004\b4\u00105R(\u00108\u001a\b\u0012\u0004\u0012\u000207068\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\b8\u00109\u001a\u0004\b:\u0010;\"\u0004\b<\u0010=R\u0016\u0010?\u001a\u00020>8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b?\u0010@R\u0018\u0010B\u001a\u0004\u0018\u00010A8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bB\u0010CR\u001b\u0010H\u001a\u00020/8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bD\u0010E\u001a\u0004\bF\u0010GR\u001b\u0010M\u001a\u00020I8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bJ\u0010E\u001a\u0004\bK\u0010L¨\u0006O"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/booked_experiences/OrionBookedExperienceModalFragment;", "Landroidx/fragment/app/Fragment;", "Lcom/disney/wdpro/ma/view_commons/modal/MABottomSheetActivity$MABottomSheetDismissListener;", "<init>", "()V", "", "initRecyclerView", "initDependencyInjection", "Lcom/disney/wdpro/ma/orion/ui/booked_experiences/config/OrionBookedExperienceModalNavData;", "navData", "initViewModel", "(Lcom/disney/wdpro/ma/orion/ui/booked_experiences/config/OrionBookedExperienceModalNavData;)V", "Lcom/disney/wdpro/ma/orion/ui/booked_experiences/OrionBookedExperienceModalViewModel$OrionBookedExperienceNavState;", "state", "handleNavState", "(Lcom/disney/wdpro/ma/orion/ui/booked_experiences/OrionBookedExperienceModalViewModel$OrionBookedExperienceNavState;)V", "Lcom/disney/wdpro/ma/orion/ui/booked_experiences/OrionBookedExperienceModalViewModel$OrionBookedExperienceScreenState;", "handleUiState", "(Lcom/disney/wdpro/ma/orion/ui/booked_experiences/OrionBookedExperienceModalViewModel$OrionBookedExperienceScreenState;)V", "", "key", "Landroidx/fragment/app/r;", "sendBackKey", "(Ljava/lang/String;)Landroidx/fragment/app/r;", "Landroid/os/Parcelable;", "data", "sendBackParcelableData", "(Ljava/lang/String;Landroid/os/Parcelable;)Landroidx/fragment/app/r;", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "message", "showLoading", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onDestroyView", "onBottomSheetDismissed", "Lcom/disney/wdpro/ma/support/core/vm/MAViewModelFactory;", "Lcom/disney/wdpro/ma/orion/ui/booked_experiences/OrionBookedExperienceModalViewModel;", "viewModelFactory", "Lcom/disney/wdpro/ma/support/core/vm/MAViewModelFactory;", "getViewModelFactory$orion_ui_release", "()Lcom/disney/wdpro/ma/support/core/vm/MAViewModelFactory;", "setViewModelFactory$orion_ui_release", "(Lcom/disney/wdpro/ma/support/core/vm/MAViewModelFactory;)V", "Lcom/disney/wdpro/ma/view_commons/dimension/MADimensionSpecTransformer;", "Lcom/disney/wdpro/ma/view_commons/dimension/MADimensionSpec$MADimensionInPx;", "pixelDimensionTransformer", "Lcom/disney/wdpro/ma/view_commons/dimension/MADimensionSpecTransformer;", "getPixelDimensionTransformer$orion_ui_release", "()Lcom/disney/wdpro/ma/view_commons/dimension/MADimensionSpecTransformer;", "setPixelDimensionTransformer$orion_ui_release", "(Lcom/disney/wdpro/ma/view_commons/dimension/MADimensionSpecTransformer;)V", "Landroidx/recyclerview/widget/RecyclerView;", "bookedExperienceModalRecyclerView", "Landroidx/recyclerview/widget/RecyclerView;", "Lcom/disney/wdpro/ma/orion/ui/common/ui/loader/OrionVistaLoaderOverlay;", "loaderOverlay", "Lcom/disney/wdpro/ma/orion/ui/common/ui/loader/OrionVistaLoaderOverlay;", "viewModel$delegate", "Lkotlin/Lazy;", "getViewModel", "()Lcom/disney/wdpro/ma/orion/ui/booked_experiences/OrionBookedExperienceModalViewModel;", "viewModel", "Lcom/disney/wdpro/ma/orion/ui/booked_experiences/adapter/OrionBookedExperienceModalAdapter;", "adapter$delegate", "getAdapter", "()Lcom/disney/wdpro/ma/orion/ui/booked_experiences/adapter/OrionBookedExperienceModalAdapter;", "adapter", "Companion", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@Instrumented
@SourceDebugExtension({"SMAP\nOrionBookedExperienceModalFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionBookedExperienceModalFragment.kt\ncom/disney/wdpro/ma/orion/ui/booked_experiences/OrionBookedExperienceModalFragment\n+ 2 FragmentViewModelLazy.kt\nandroidx/fragment/app/FragmentViewModelLazyKt\n+ 3 BundleExtensions.kt\ncom/disney/wdpro/ma/support/core/extensions/BundleExtensionsKt\n*L\n1#1,237:1\n106#2,15:238\n9#3,4:253\n*S KotlinDebug\n*F\n+ 1 OrionBookedExperienceModalFragment.kt\ncom/disney/wdpro/ma/orion/ui/booked_experiences/OrionBookedExperienceModalFragment\n*L\n62#1:238,15\n80#1:253,4\n*E\n"})
public final class OrionBookedExperienceModalFragment extends Fragment implements MABottomSheetActivity.MABottomSheetDismissListener, TraceFieldInterface {

    @NotNull
    private static final String BOOKED_EXPERIENCE_NAV_DATA_KEY = "bookedExperienceNavData";

    @NotNull
    public static final String BOOKED_EXPERIENCE_NAV_SWITCH_TO_MY_DAY_TAB = "BOOKED_EXPERIENCE_NAV_SWITCH_TO_MY_DAY_TAB";

    @NotNull
    public static final String BOOKED_EXPERIENCE_NAV_TO_FLEX_BOOKING_FLOW = "BOOKED_EXPERIENCE_NAV_TO_FLEX_BOOKING_FLOW";

    @NotNull
    public static final String BOOKED_EXPERIENCE_NAV_TO_FLEX_CANCEL = "BOOKED_EXPERIENCE_NAV_TO_FLEX_CANCEL";

    @NotNull
    public static final String BOOKED_EXPERIENCE_NAV_TO_FLEX_DETAILS = "BOOKED_EXPERIENCE_NAV_TO_FLEX_DETAILS";

    @NotNull
    public static final String BOOKED_EXPERIENCE_NAV_TO_FLEX_MODS = "BOOKED_EXPERIENCE_NAV_TO_FLEX_MODS";

    @NotNull
    public static final String BOOKED_EXPERIENCE_NAV_TO_FLEX_REDEEM = "BOOKED_EXPERIENCE_NAV_TO_FLEX_REDEEM";

    @NotNull
    public static final String BOOKED_EXPERIENCE_NAV_TO_ILL_DETAILS = "BOOKED_EXPERIENCE_NAV_TO_ILL_DETAILS";

    @NotNull
    public static final String BOOKED_EXPERIENCE_NAV_TO_ILL_MODS = "BOOKED_EXPERIENCE_NAV_TO_ILL_MODS";

    @NotNull
    public static final String BOOKED_EXPERIENCE_NAV_TO_ILL_PURCHASE_FLOW = "BOOKED_EXPERIENCE_NAV_TO_ILL_PURCHASE_FLOW";

    @NotNull
    public static final String BOOKED_EXPERIENCE_NAV_TO_ILL_REDEEM = "BOOKED_EXPERIENCE_NAV_TO_ILL_REDEEM";

    @NotNull
    public static final String BOOKED_EXPERIENCE_NAV_TO_VQ_DETAILS = "BOOKED_EXPERIENCE_NAV_TO_VQ_DETAILS";

    @NotNull
    public static final String BOOKED_EXPERIENCE_NAV_TO_VQ_JOIN_ANOTHER = "BOOKED_EXPERIENCE_NAV_TO_VQ_JOIN_ANOTHER";

    @NotNull
    public static final String BOOKED_EXPERIENCE_NAV_TO_VQ_LEAVE_QUEUE = "BOOKED_EXPERIENCE_NAV_TO_VQ_LEAVE_QUEUE";

    @NotNull
    public static final String BOOKED_EXPERIENCE_NAV_TO_VQ_REDEEM = "BOOKED_EXPERIENCE_NAV_TO_VQ_REDEEM";

    @NotNull
    private static final String LOADER_TAG = "OrionBookedExperienceModalLoader";
    public Trace _nr_trace;

    /* JADX INFO: renamed from: adapter$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy adapter;
    private RecyclerView bookedExperienceModalRecyclerView;

    @Nullable
    private OrionVistaLoaderOverlay loaderOverlay;

    @Inject
    public MADimensionSpecTransformer<MADimensionSpec.MADimensionInPx> pixelDimensionTransformer;

    /* JADX INFO: renamed from: viewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy viewModel;

    @Inject
    public MAViewModelFactory<OrionBookedExperienceModalViewModel> viewModelFactory;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/booked_experiences/OrionBookedExperienceModalFragment$Companion;", "", "<init>", "()V", "LOADER_TAG", "", "newInstance", "Lcom/disney/wdpro/ma/orion/ui/booked_experiences/OrionBookedExperienceModalFragment;", "navData", "Lcom/disney/wdpro/ma/orion/ui/booked_experiences/config/OrionBookedExperienceModalNavData;", OrionBookedExperienceModalFragment.BOOKED_EXPERIENCE_NAV_SWITCH_TO_MY_DAY_TAB, OrionBookedExperienceModalFragment.BOOKED_EXPERIENCE_NAV_TO_FLEX_BOOKING_FLOW, OrionBookedExperienceModalFragment.BOOKED_EXPERIENCE_NAV_TO_ILL_PURCHASE_FLOW, OrionBookedExperienceModalFragment.BOOKED_EXPERIENCE_NAV_TO_FLEX_DETAILS, OrionBookedExperienceModalFragment.BOOKED_EXPERIENCE_NAV_TO_FLEX_MODS, OrionBookedExperienceModalFragment.BOOKED_EXPERIENCE_NAV_TO_ILL_MODS, OrionBookedExperienceModalFragment.BOOKED_EXPERIENCE_NAV_TO_FLEX_CANCEL, OrionBookedExperienceModalFragment.BOOKED_EXPERIENCE_NAV_TO_ILL_DETAILS, OrionBookedExperienceModalFragment.BOOKED_EXPERIENCE_NAV_TO_VQ_DETAILS, OrionBookedExperienceModalFragment.BOOKED_EXPERIENCE_NAV_TO_VQ_JOIN_ANOTHER, OrionBookedExperienceModalFragment.BOOKED_EXPERIENCE_NAV_TO_VQ_LEAVE_QUEUE, OrionBookedExperienceModalFragment.BOOKED_EXPERIENCE_NAV_TO_VQ_REDEEM, OrionBookedExperienceModalFragment.BOOKED_EXPERIENCE_NAV_TO_FLEX_REDEEM, OrionBookedExperienceModalFragment.BOOKED_EXPERIENCE_NAV_TO_ILL_REDEEM, "BOOKED_EXPERIENCE_NAV_DATA_KEY", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final OrionBookedExperienceModalFragment newInstance(@NotNull OrionBookedExperienceModalNavData navData) {
            Intrinsics.checkNotNullParameter(navData, "navData");
            OrionBookedExperienceModalFragment orionBookedExperienceModalFragment = new OrionBookedExperienceModalFragment();
            Bundle bundle = new Bundle();
            bundle.putParcelable(OrionBookedExperienceModalFragment.BOOKED_EXPERIENCE_NAV_DATA_KEY, navData);
            orionBookedExperienceModalFragment.setArguments(bundle);
            return orionBookedExperienceModalFragment;
        }

        private Companion() {
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.ma.orion.ui.booked_experiences.OrionBookedExperienceModalFragment$initViewModel$1, reason: invalid class name */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    static final /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function1<OrionBookedExperienceModalViewModel.OrionBookedExperienceScreenState, Unit> {
        AnonymousClass1(Object obj) {
            super(1, obj, OrionBookedExperienceModalFragment.class, "handleUiState", "handleUiState(Lcom/disney/wdpro/ma/orion/ui/booked_experiences/OrionBookedExperienceModalViewModel$OrionBookedExperienceScreenState;)V", 0);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public /* bridge */ /* synthetic */ Object invoke(Object obj) throws NoWhenBranchMatchedException {
            invoke((OrionBookedExperienceModalViewModel.OrionBookedExperienceScreenState) obj);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public final void invoke(OrionBookedExperienceModalViewModel.OrionBookedExperienceScreenState orionBookedExperienceScreenState) throws NoWhenBranchMatchedException {
            Intrinsics.checkNotNullParameter(orionBookedExperienceScreenState, "p0");
            ((OrionBookedExperienceModalFragment) ((CallableReference) this).receiver).handleUiState(orionBookedExperienceScreenState);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.ma.orion.ui.booked_experiences.OrionBookedExperienceModalFragment$initViewModel$2, reason: invalid class name */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    static final /* synthetic */ class AnonymousClass2 extends FunctionReferenceImpl implements Function1<OrionBookedExperienceModalViewModel.OrionBookedExperienceNavState, Unit> {
        AnonymousClass2(Object obj) {
            super(1, obj, OrionBookedExperienceModalFragment.class, "handleNavState", "handleNavState(Lcom/disney/wdpro/ma/orion/ui/booked_experiences/OrionBookedExperienceModalViewModel$OrionBookedExperienceNavState;)V", 0);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public /* bridge */ /* synthetic */ Object invoke(Object obj) throws NoWhenBranchMatchedException {
            invoke((OrionBookedExperienceModalViewModel.OrionBookedExperienceNavState) obj);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public final void invoke(OrionBookedExperienceModalViewModel.OrionBookedExperienceNavState orionBookedExperienceNavState) throws NoWhenBranchMatchedException {
            Intrinsics.checkNotNullParameter(orionBookedExperienceNavState, "p0");
            ((OrionBookedExperienceModalFragment) ((CallableReference) this).receiver).handleNavState(orionBookedExperienceNavState);
        }
    }

    public OrionBookedExperienceModalFragment() {
        Function0 function0 = new Function0() { // from class: com.disney.wdpro.ma.orion.ui.booked_experiences.a
            public final Object invoke() {
                return this.a.getViewModelFactory$orion_ui_release();
            }
        };
        final Function0<Fragment> function1 = new Function0<Fragment>() { // from class: com.disney.wdpro.ma.orion.ui.booked_experiences.OrionBookedExperienceModalFragment$special$$inlined$viewModels$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @NotNull
            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final Fragment m8invoke() {
                return this;
            }
        };
        final Lazy lazy = LazyKt.lazy(LazyThreadSafetyMode.NONE, new Function0<x1>() { // from class: com.disney.wdpro.ma.orion.ui.booked_experiences.OrionBookedExperienceModalFragment$special$$inlined$viewModels$default$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @NotNull
            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final x1 m9invoke() {
                return (x1) function1.invoke();
            }
        });
        final Function0 function2 = null;
        this.viewModel = s0.b(this, Reflection.getOrCreateKotlinClass(OrionBookedExperienceModalViewModel.class), new Function0<w1>() { // from class: com.disney.wdpro.ma.orion.ui.booked_experiences.OrionBookedExperienceModalFragment$special$$inlined$viewModels$default$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @NotNull
            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final w1 m10invoke() {
                return s0.a(lazy).getViewModelStore();
            }
        }, new Function0<z5.a>() { // from class: com.disney.wdpro.ma.orion.ui.booked_experiences.OrionBookedExperienceModalFragment$special$$inlined$viewModels$default$4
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
        this.adapter = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.ma.orion.ui.booked_experiences.b
            public final Object invoke() {
                return OrionBookedExperienceModalFragment.adapter_delegate$lambda$0(this.a);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final OrionBookedExperienceModalAdapter adapter_delegate$lambda$0(OrionBookedExperienceModalFragment orionBookedExperienceModalFragment) {
        return new OrionBookedExperienceModalAdapter(MapsKt.mutableMapOf(new Pair[]{TuplesKt.to(1004, new OrionBookedExperienceHeaderDelegateAdapter()), TuplesKt.to(1003, new OrionBookedExperienceOptionDelegateAdapter(orionBookedExperienceModalFragment.getPixelDimensionTransformer$orion_ui_release())), TuplesKt.to(Integer.valueOf(MAHorzLineDelegateAdapter.Companion.getVIEW_TYPE()), new MAHorzLineDelegateAdapter())}));
    }

    private final OrionBookedExperienceModalAdapter getAdapter() {
        return (OrionBookedExperienceModalAdapter) this.adapter.getValue();
    }

    private final OrionBookedExperienceModalViewModel getViewModel() {
        return (OrionBookedExperienceModalViewModel) this.viewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void handleNavState(OrionBookedExperienceModalViewModel.OrionBookedExperienceNavState state) throws NoWhenBranchMatchedException {
        if (Intrinsics.areEqual(state, OrionBookedExperienceModalViewModel.OrionBookedExperienceNavState.SwitchToMyDayView.INSTANCE)) {
            sendBackKey(BOOKED_EXPERIENCE_NAV_SWITCH_TO_MY_DAY_TAB);
            return;
        }
        if (state instanceof OrionBookedExperienceModalViewModel.OrionBookedExperienceNavState.NavigateToILLPurchaseFlow) {
            sendBackParcelableData(BOOKED_EXPERIENCE_NAV_TO_ILL_PURCHASE_FLOW, ((OrionBookedExperienceModalViewModel.OrionBookedExperienceNavState.NavigateToILLPurchaseFlow) state).getData());
            return;
        }
        if (state instanceof OrionBookedExperienceModalViewModel.OrionBookedExperienceNavState.NavigateToFlexBookingFlow) {
            sendBackParcelableData(BOOKED_EXPERIENCE_NAV_TO_FLEX_BOOKING_FLOW, ((OrionBookedExperienceModalViewModel.OrionBookedExperienceNavState.NavigateToFlexBookingFlow) state).getData());
            return;
        }
        if (state instanceof OrionBookedExperienceModalViewModel.OrionBookedExperienceNavState.NavigateToFlexDetails) {
            sendBackParcelableData(BOOKED_EXPERIENCE_NAV_TO_FLEX_DETAILS, ((OrionBookedExperienceModalViewModel.OrionBookedExperienceNavState.NavigateToFlexDetails) state).getData());
            return;
        }
        if (state instanceof OrionBookedExperienceModalViewModel.OrionBookedExperienceNavState.NavigateToFlexModFlow) {
            sendBackParcelableData(BOOKED_EXPERIENCE_NAV_TO_FLEX_MODS, ((OrionBookedExperienceModalViewModel.OrionBookedExperienceNavState.NavigateToFlexModFlow) state).getData());
            return;
        }
        if (state instanceof OrionBookedExperienceModalViewModel.OrionBookedExperienceNavState.NavigateToILLModFlow) {
            sendBackParcelableData(BOOKED_EXPERIENCE_NAV_TO_ILL_MODS, ((OrionBookedExperienceModalViewModel.OrionBookedExperienceNavState.NavigateToILLModFlow) state).getData());
            return;
        }
        if (state instanceof OrionBookedExperienceModalViewModel.OrionBookedExperienceNavState.NavigateToILLDetails) {
            sendBackParcelableData(BOOKED_EXPERIENCE_NAV_TO_ILL_DETAILS, ((OrionBookedExperienceModalViewModel.OrionBookedExperienceNavState.NavigateToILLDetails) state).getData());
            return;
        }
        if (state instanceof OrionBookedExperienceModalViewModel.OrionBookedExperienceNavState.NavigateToFlexCancel) {
            sendBackParcelableData(BOOKED_EXPERIENCE_NAV_TO_FLEX_CANCEL, ((OrionBookedExperienceModalViewModel.OrionBookedExperienceNavState.NavigateToFlexCancel) state).getData());
            return;
        }
        if (state instanceof OrionBookedExperienceModalViewModel.OrionBookedExperienceNavState.NavigateToVQDetails) {
            sendBackParcelableData(BOOKED_EXPERIENCE_NAV_TO_VQ_DETAILS, ((OrionBookedExperienceModalViewModel.OrionBookedExperienceNavState.NavigateToVQDetails) state).getData());
            return;
        }
        if (state instanceof OrionBookedExperienceModalViewModel.OrionBookedExperienceNavState.NavigateToVQJoinAnother) {
            sendBackParcelableData(BOOKED_EXPERIENCE_NAV_TO_VQ_JOIN_ANOTHER, ((OrionBookedExperienceModalViewModel.OrionBookedExperienceNavState.NavigateToVQJoinAnother) state).getData());
            return;
        }
        if (state instanceof OrionBookedExperienceModalViewModel.OrionBookedExperienceNavState.NavigateToVQLeaveQueue) {
            sendBackParcelableData(BOOKED_EXPERIENCE_NAV_TO_VQ_LEAVE_QUEUE, ((OrionBookedExperienceModalViewModel.OrionBookedExperienceNavState.NavigateToVQLeaveQueue) state).getData());
            return;
        }
        if (state instanceof OrionBookedExperienceModalViewModel.OrionBookedExperienceNavState.NavigateToVQRedeem) {
            sendBackParcelableData(BOOKED_EXPERIENCE_NAV_TO_VQ_REDEEM, ((OrionBookedExperienceModalViewModel.OrionBookedExperienceNavState.NavigateToVQRedeem) state).getData());
        } else if (state instanceof OrionBookedExperienceModalViewModel.OrionBookedExperienceNavState.NavigateToFlexRedeem) {
            sendBackParcelableData(BOOKED_EXPERIENCE_NAV_TO_FLEX_REDEEM, ((OrionBookedExperienceModalViewModel.OrionBookedExperienceNavState.NavigateToFlexRedeem) state).getData());
        } else {
            if (!(state instanceof OrionBookedExperienceModalViewModel.OrionBookedExperienceNavState.NavigateToILLRedeem)) {
                throw new NoWhenBranchMatchedException();
            }
            sendBackParcelableData(BOOKED_EXPERIENCE_NAV_TO_ILL_REDEEM, ((OrionBookedExperienceModalViewModel.OrionBookedExperienceNavState.NavigateToILLRedeem) state).getData());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void handleUiState(OrionBookedExperienceModalViewModel.OrionBookedExperienceScreenState state) throws NoWhenBranchMatchedException {
        View view = null;
        if (state instanceof OrionBookedExperienceModalViewModel.OrionBookedExperienceScreenState.DisplayOptions) {
            OrionVistaLoaderOverlay orionVistaLoaderOverlay = this.loaderOverlay;
            if (orionVistaLoaderOverlay != null) {
                OrionVistaLoaderOverlay.dismiss$default(orionVistaLoaderOverlay, false, 1, null);
            }
            View view2 = this.bookedExperienceModalRecyclerView;
            if (view2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bookedExperienceModalRecyclerView");
            } else {
                view = view2;
            }
            view.setVisibility(0);
            getAdapter().submitList(((OrionBookedExperienceModalViewModel.OrionBookedExperienceScreenState.DisplayOptions) state).getOptions());
            return;
        }
        if (state instanceof OrionBookedExperienceModalViewModel.OrionBookedExperienceScreenState.Loading) {
            View view3 = this.bookedExperienceModalRecyclerView;
            if (view3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bookedExperienceModalRecyclerView");
            } else {
                view = view3;
            }
            view.setVisibility(8);
            showLoading(((OrionBookedExperienceModalViewModel.OrionBookedExperienceScreenState.Loading) state).getMessage());
            return;
        }
        if (!Intrinsics.areEqual(state, OrionBookedExperienceModalViewModel.OrionBookedExperienceScreenState.ScreenContentError.INSTANCE)) {
            throw new NoWhenBranchMatchedException();
        }
        androidx.fragment.app.r activity = getActivity();
        if (activity != null) {
            activity.finish();
        }
    }

    private final void initDependencyInjection() {
        OrionBookedExperienceModalActivitySubcomponentProvider activity = getActivity();
        Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type com.disney.wdpro.ma.orion.ui.booked_experiences.di.OrionBookedExperienceModalActivitySubcomponentProvider");
        activity.orionBookedExperienceModalActivitySubcomponent().getBookedExperienceFragmentSubcomponentBuilder().bookedExperienceModule(new OrionBookedExperienceModalFragmentModule(this)).build().inject(this);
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

    private final void initViewModel(OrionBookedExperienceModalNavData navData) {
        getViewModel().getScreenState().observe(getViewLifecycleOwner(), new OrionBookedExperienceModalFragment$sam$androidx_lifecycle_Observer$0(new AnonymousClass1(this)));
        getViewModel().getNavState().observe(getViewLifecycleOwner(), new OrionBookedExperienceModalFragment$sam$androidx_lifecycle_Observer$0(new AnonymousClass2(this)));
        getViewModel().initialize(navData);
    }

    private final androidx.fragment.app.r sendBackKey(String key) {
        androidx.fragment.app.r activity = getActivity();
        if (activity == null) {
            return null;
        }
        activity.setResult(-1, new Intent().putExtra(key, true));
        activity.onBackPressed();
        return activity;
    }

    private final androidx.fragment.app.r sendBackParcelableData(String key, Parcelable data) {
        androidx.fragment.app.r activity = getActivity();
        if (activity == null) {
            return null;
        }
        activity.setResult(-1, new Intent().putExtra(key, data));
        activity.onBackPressed();
        return activity;
    }

    private final void showLoading(TextWithAccessibility message) {
        OrionVistaLoaderOverlay orionVistaLoaderOverlay = this.loaderOverlay;
        if (orionVistaLoaderOverlay != null) {
            OrionVistaLoaderOverlay.show$default(orionVistaLoaderOverlay, message, null, null, false, 14, null);
        }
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
    public final MAViewModelFactory<OrionBookedExperienceModalViewModel> getViewModelFactory$orion_ui_release() {
        MAViewModelFactory<OrionBookedExperienceModalViewModel> mAViewModelFactory = this.viewModelFactory;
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
            TraceMachine.enterMethod(this._nr_trace, "OrionBookedExperienceModalFragment#onCreateView", (ArrayList) null);
        } catch (NoSuchFieldError unused) {
            TraceMachine.enterMethod((Trace) null, "OrionBookedExperienceModalFragment#onCreateView", (ArrayList) null);
        }
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewInflate = inflater.inflate(R.layout.fragment_orion_booked_experience_modal, container, false);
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
        OrionBookedExperienceModalNavData orionBookedExperienceModalNavData;
        Parcelable parcelable;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        Bundle arguments = getArguments();
        OrionVistaLoaderOverlay orionVistaLoaderOverlay = null;
        if (arguments != null) {
            if (Build.VERSION.SDK_INT >= 33) {
                parcelable = (Parcelable) arguments.getParcelable(BOOKED_EXPERIENCE_NAV_DATA_KEY, OrionBookedExperienceModalNavData.class);
            } else {
                Parcelable parcelable2 = arguments.getParcelable(BOOKED_EXPERIENCE_NAV_DATA_KEY);
                if (!(parcelable2 instanceof OrionBookedExperienceModalNavData)) {
                    parcelable2 = null;
                }
                parcelable = (OrionBookedExperienceModalNavData) parcelable2;
            }
            orionBookedExperienceModalNavData = (OrionBookedExperienceModalNavData) parcelable;
        } else {
            orionBookedExperienceModalNavData = null;
        }
        if (orionBookedExperienceModalNavData == null) {
            throw new IllegalArgumentException("Required value was null.");
        }
        RecyclerView recyclerViewFindViewById = view.findViewById(R.id.bookedExperienceModalRecyclerView);
        Intrinsics.checkNotNullExpressionValue(recyclerViewFindViewById, "findViewById(...)");
        this.bookedExperienceModalRecyclerView = recyclerViewFindViewById;
        OrionVistaLoaderOverlay orionVistaLoaderOverlay2 = (OrionVistaLoaderOverlay) view.findViewById(R.id.loaderOverlay);
        if (orionVistaLoaderOverlay2 != null) {
            OrionVistaLoaderOverlay.configure$default(orionVistaLoaderOverlay2, LOADER_TAG, Reflection.getOrCreateKotlinClass(OrionBookedExperienceModalFragment.class).getSimpleName(), null, null, 12, null);
            orionVistaLoaderOverlay = orionVistaLoaderOverlay2;
        }
        this.loaderOverlay = orionVistaLoaderOverlay;
        initDependencyInjection();
        initViewModel(orionBookedExperienceModalNavData);
        initRecyclerView();
    }

    public final void setPixelDimensionTransformer$orion_ui_release(@NotNull MADimensionSpecTransformer<MADimensionSpec.MADimensionInPx> mADimensionSpecTransformer) {
        Intrinsics.checkNotNullParameter(mADimensionSpecTransformer, "<set-?>");
        this.pixelDimensionTransformer = mADimensionSpecTransformer;
    }

    public final void setViewModelFactory$orion_ui_release(@NotNull MAViewModelFactory<OrionBookedExperienceModalViewModel> mAViewModelFactory) {
        Intrinsics.checkNotNullParameter(mAViewModelFactory, "<set-?>");
        this.viewModelFactory = mAViewModelFactory;
    }
}
