package com.disney.wdpro.virtualqueue.core.fragments;

import android.content.Context;
import android.graphics.Color;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.text.SpannedString;
import android.text.style.StyleSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.u1;
import androidx.lifecycle.v1;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.aligator.DeepLinkNavigationEntry;
import com.disney.wdpro.facility.model.Facility;
import com.disney.wdpro.support.radial_spinner.VistaRadialLoader;
import com.disney.wdpro.support.widget.SnowballHeader;
import com.disney.wdpro.support.widget.pull_to_refresh.view.PtrBaseContainer;
import com.disney.wdpro.support.widget.pull_to_refresh.view.PtrDisneyContainer;
import com.disney.wdpro.virtualqueue.R;
import com.disney.wdpro.virtualqueue.core.VirtualQueueBaseFragment;
import com.disney.wdpro.virtualqueue.core.VirtualQueueConstants;
import com.disney.wdpro.virtualqueue.core.VirtualQueueStackActivity;
import com.disney.wdpro.virtualqueue.core.interfaces.ActivityActions;
import com.disney.wdpro.virtualqueue.core.interfaces.SelectQueueActions;
import com.disney.wdpro.virtualqueue.core.interfaces.VirtualQueueNavigationEntriesProvider;
import com.disney.wdpro.virtualqueue.core.manager.VirtualQueueAnalytics;
import com.disney.wdpro.virtualqueue.core.router.CreatePartyFragmentRouter;
import com.disney.wdpro.virtualqueue.core.viewmodels.HubLandingViewModel;
import com.disney.wdpro.virtualqueue.databinding.VqFragmentHubLandingBinding;
import com.disney.wdpro.virtualqueue.regions.VirtualQueueRegions;
import com.disney.wdpro.virtualqueue.service.model.Queue;
import com.disney.wdpro.virtualqueue.themer.VQStringType;
import com.disney.wdpro.virtualqueue.themer.VirtualQueueThemer;
import com.disney.wdpro.virtualqueue.ui.common.CommonExtensionsKt;
import com.disney.wdpro.virtualqueue.ui.common.FacilityUtils;
import com.disney.wdpro.virtualqueue.ui.common.FragmentViewBindingDelegate;
import com.disney.wdpro.virtualqueue.ui.common.FragmentViewBindingDelegateKt;
import com.disney.wdpro.virtualqueue.ui.common.PicassoUtils;
import com.disney.wdpro.virtualqueue.ui.common.VQPageType;
import com.disney.wdpro.virtualqueue.ui.select_queue.SelectQueueMainAdapter;
import com.disney.wdpro.virtualqueue.ui.sticky_headers.StickyHeadersItemDecoration;
import com.google.android.exoplayer2.C;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.google.android.gms.common.internal.ImagesContract;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes30.dex */
@Metadata(d1 = {"\u0000®\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u0000 |2\u00020\u00012\u00020\u00022\u00020\u0003:\u0001|B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\u0005J\u000f\u0010\b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\b\u0010\u0005J\u000f\u0010\t\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\u0005J\u000f\u0010\n\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\n\u0010\u0005J\u000f\u0010\u000b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000b\u0010\u0005J\u0019\u0010\u000e\u001a\u00020\u00062\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0017¢\u0006\u0004\b\u000e\u0010\u000fJ-\u0010\u0015\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0011\u001a\u00020\u00102\b\u0010\u0013\u001a\u0004\u0018\u00010\u00122\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b\u0015\u0010\u0016J!\u0010\u0018\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\u00142\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b\u0018\u0010\u0019J/\u0010!\u001a\u00020\u00062\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001c\u001a\u00020\u001a2\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010 \u001a\u00020\u001fH\u0016¢\u0006\u0004\b!\u0010\"J\u001f\u0010#\u001a\u00020\u00062\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010 \u001a\u00020\u001fH\u0016¢\u0006\u0004\b#\u0010$J\u000f\u0010%\u001a\u00020\u0006H\u0016¢\u0006\u0004\b%\u0010\u0005J\u0017\u0010&\u001a\u00020\u00062\u0006\u0010 \u001a\u00020\u001fH\u0016¢\u0006\u0004\b&\u0010'J'\u0010*\u001a\u00020\u00062\u0006\u0010(\u001a\u00020\u001f2\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010)\u001a\u00020\u001fH\u0016¢\u0006\u0004\b*\u0010+J\u000f\u0010,\u001a\u00020\u001aH\u0016¢\u0006\u0004\b,\u0010-R\"\u0010/\u001a\u00020.8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b/\u00100\u001a\u0004\b1\u00102\"\u0004\b3\u00104R\"\u00106\u001a\u0002058\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b6\u00107\u001a\u0004\b8\u00109\"\u0004\b:\u0010;R\"\u0010=\u001a\u00020<8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b=\u0010>\u001a\u0004\b?\u0010@\"\u0004\bA\u0010BR\"\u0010D\u001a\u00020C8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bD\u0010E\u001a\u0004\bF\u0010G\"\u0004\bH\u0010IR\"\u0010K\u001a\u00020J8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bK\u0010L\u001a\u0004\bM\u0010N\"\u0004\bO\u0010PR\u0016\u0010R\u001a\u00020Q8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bR\u0010SR\u0018\u0010T\u001a\u0004\u0018\u00010\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bT\u0010UR\u001c\u0010W\u001a\b\u0012\u0004\u0012\u00020\u001d0V8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bW\u0010XR\u0016\u0010Y\u001a\u00020\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bY\u0010UR\u0016\u0010Z\u001a\u00020\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bZ\u0010UR\u001d\u0010`\u001a\u0004\u0018\u00010[8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\\\u0010]\u001a\u0004\b^\u0010_R\"\u0010b\u001a\u00020a8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bb\u0010c\u001a\u0004\bd\u0010e\"\u0004\bf\u0010gR\"\u0010i\u001a\u00020h8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bi\u0010j\u001a\u0004\bk\u0010l\"\u0004\bm\u0010nR\"\u0010p\u001a\u00020o8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bp\u0010q\u001a\u0004\br\u0010s\"\u0004\bt\u0010uR\u001b\u0010{\u001a\u00020v8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bw\u0010x\u001a\u0004\by\u0010z¨\u0006}"}, d2 = {"Lcom/disney/wdpro/virtualqueue/core/fragments/HubLandingFragment;", "Lcom/disney/wdpro/virtualqueue/core/VirtualQueueBaseFragment;", "Lcom/disney/wdpro/virtualqueue/core/interfaces/SelectQueueActions;", "Lbn/a;", "<init>", "()V", "", "configureLoader", "showLoader", "hideLoader", "setupUI", "setupViewModel", "Landroid/os/Bundle;", "savedInstanceState", "onActivityCreated", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", TtmlNode.RUBY_CONTAINER, "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "", "isAnonymous", VirtualQueueConstants.SELECT_GUEST_IN_PARTY, "Lcom/disney/wdpro/virtualqueue/service/model/Queue;", VirtualQueueConstants.QUEUE_PARAM, "", "facilityId", "showCreateParty", "(ZZLcom/disney/wdpro/virtualqueue/service/model/Queue;Ljava/lang/String;)V", "showReviewDetails", "(Lcom/disney/wdpro/virtualqueue/service/model/Queue;Ljava/lang/String;)V", "showRequestEnableLocation", "showFinderDetails", "(Ljava/lang/String;)V", ImagesContract.URL, "park", "showHyperlink", "(Ljava/lang/String;Lcom/disney/wdpro/virtualqueue/service/model/Queue;Ljava/lang/String;)V", "onBackPressed", "()Z", "Lcom/disney/wdpro/virtualqueue/ui/common/PicassoUtils;", "picassoUtils", "Lcom/disney/wdpro/virtualqueue/ui/common/PicassoUtils;", "getPicassoUtils", "()Lcom/disney/wdpro/virtualqueue/ui/common/PicassoUtils;", "setPicassoUtils", "(Lcom/disney/wdpro/virtualqueue/ui/common/PicassoUtils;)V", "Lcom/disney/wdpro/virtualqueue/ui/common/FacilityUtils;", "facilityUtils", "Lcom/disney/wdpro/virtualqueue/ui/common/FacilityUtils;", "getFacilityUtils", "()Lcom/disney/wdpro/virtualqueue/ui/common/FacilityUtils;", "setFacilityUtils", "(Lcom/disney/wdpro/virtualqueue/ui/common/FacilityUtils;)V", "Lcom/disney/wdpro/virtualqueue/core/manager/VirtualQueueAnalytics;", "vqAnalytics", "Lcom/disney/wdpro/virtualqueue/core/manager/VirtualQueueAnalytics;", "getVqAnalytics", "()Lcom/disney/wdpro/virtualqueue/core/manager/VirtualQueueAnalytics;", "setVqAnalytics", "(Lcom/disney/wdpro/virtualqueue/core/manager/VirtualQueueAnalytics;)V", "Lcom/disney/wdpro/virtualqueue/regions/VirtualQueueRegions;", "vqRegions", "Lcom/disney/wdpro/virtualqueue/regions/VirtualQueueRegions;", "getVqRegions", "()Lcom/disney/wdpro/virtualqueue/regions/VirtualQueueRegions;", "setVqRegions", "(Lcom/disney/wdpro/virtualqueue/regions/VirtualQueueRegions;)V", "Lcom/disney/wdpro/virtualqueue/core/interfaces/VirtualQueueNavigationEntriesProvider;", "navigationEntriesProvider", "Lcom/disney/wdpro/virtualqueue/core/interfaces/VirtualQueueNavigationEntriesProvider;", "getNavigationEntriesProvider", "()Lcom/disney/wdpro/virtualqueue/core/interfaces/VirtualQueueNavigationEntriesProvider;", "setNavigationEntriesProvider", "(Lcom/disney/wdpro/virtualqueue/core/interfaces/VirtualQueueNavigationEntriesProvider;)V", "Lcom/disney/wdpro/virtualqueue/ui/select_queue/SelectQueueMainAdapter;", "adapter", "Lcom/disney/wdpro/virtualqueue/ui/select_queue/SelectQueueMainAdapter;", "selectedHubId", "Ljava/lang/String;", "", "totalQueuesLoaded", "Ljava/util/List;", "hubLocation", "loadedHubName", "Lcom/disney/wdpro/virtualqueue/databinding/VqFragmentHubLandingBinding;", "binding$delegate", "Lcom/disney/wdpro/virtualqueue/ui/common/FragmentViewBindingDelegate;", "getBinding", "()Lcom/disney/wdpro/virtualqueue/databinding/VqFragmentHubLandingBinding;", "binding", "Landroidx/lifecycle/u1$c;", "viewModelFactory", "Landroidx/lifecycle/u1$c;", "getViewModelFactory", "()Landroidx/lifecycle/u1$c;", "setViewModelFactory", "(Landroidx/lifecycle/u1$c;)V", "Lcom/disney/wdpro/virtualqueue/ui/select_queue/SelectQueueMainAdapter$Factory;", "selectQueueMainAdapterFactory", "Lcom/disney/wdpro/virtualqueue/ui/select_queue/SelectQueueMainAdapter$Factory;", "getSelectQueueMainAdapterFactory", "()Lcom/disney/wdpro/virtualqueue/ui/select_queue/SelectQueueMainAdapter$Factory;", "setSelectQueueMainAdapterFactory", "(Lcom/disney/wdpro/virtualqueue/ui/select_queue/SelectQueueMainAdapter$Factory;)V", "Lcom/disney/wdpro/virtualqueue/core/router/CreatePartyFragmentRouter;", "createPartyRouter", "Lcom/disney/wdpro/virtualqueue/core/router/CreatePartyFragmentRouter;", "getCreatePartyRouter", "()Lcom/disney/wdpro/virtualqueue/core/router/CreatePartyFragmentRouter;", "setCreatePartyRouter", "(Lcom/disney/wdpro/virtualqueue/core/router/CreatePartyFragmentRouter;)V", "Lcom/disney/wdpro/virtualqueue/core/viewmodels/HubLandingViewModel;", "viewModel$delegate", "Lkotlin/Lazy;", "getViewModel", "()Lcom/disney/wdpro/virtualqueue/core/viewmodels/HubLandingViewModel;", "viewModel", "Companion", "virtual-queue-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nHubLandingFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HubLandingFragment.kt\ncom/disney/wdpro/virtualqueue/core/fragments/HubLandingFragment\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 SpannableStringBuilder.kt\nandroidx/core/text/SpannableStringBuilderKt\n*L\n1#1,349:1\n1#2:350\n1563#3:351\n1634#3,3:352\n41#4,2:355\n87#4:357\n74#4,4:358\n43#4:362\n*S KotlinDebug\n*F\n+ 1 HubLandingFragment.kt\ncom/disney/wdpro/virtualqueue/core/fragments/HubLandingFragment\n*L\n200#1:351\n200#1:352,3\n258#1:355,2\n260#1:357\n260#1:358,4\n258#1:362\n*E\n"})
public final class HubLandingFragment extends VirtualQueueBaseFragment implements SelectQueueActions, bn.a {

    @NotNull
    public static final String HEADER_TITLE = "headerTitle";
    private SelectQueueMainAdapter adapter;

    @Inject
    public CreatePartyFragmentRouter createPartyRouter;

    @Inject
    public FacilityUtils facilityUtils;

    @Inject
    public VirtualQueueNavigationEntriesProvider navigationEntriesProvider;

    @Inject
    public PicassoUtils picassoUtils;

    @Inject
    public SelectQueueMainAdapter.Factory selectQueueMainAdapterFactory;

    @Nullable
    private String selectedHubId;

    @Inject
    public u1.c viewModelFactory;

    @Inject
    public VirtualQueueAnalytics vqAnalytics;

    @Inject
    public VirtualQueueRegions vqRegions;
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties = {Reflection.property1(new PropertyReference1Impl(HubLandingFragment.class, "binding", "getBinding()Lcom/disney/wdpro/virtualqueue/databinding/VqFragmentHubLandingBinding;", 0))};

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    @NotNull
    private List<Queue> totalQueuesLoaded = CollectionsKt.emptyList();

    @NotNull
    private String hubLocation = "";

    @NotNull
    private String loadedHubName = "";

    /* JADX INFO: renamed from: binding$delegate, reason: from kotlin metadata */
    @NotNull
    private final FragmentViewBindingDelegate binding = FragmentViewBindingDelegateKt.viewBinding(this, HubLandingFragment$binding$2.INSTANCE);

    /* JADX INFO: renamed from: viewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy viewModel = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.virtualqueue.core.fragments.j
        public final Object invoke() {
            return HubLandingFragment.viewModel_delegate$lambda$0(this.a);
        }
    });

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tR\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/virtualqueue/core/fragments/HubLandingFragment$Companion;", "", "<init>", "()V", "HEADER_TITLE", "", "newInstance", "Lcom/disney/wdpro/virtualqueue/core/fragments/HubLandingFragment;", "data", "Landroid/os/Bundle;", "virtual-queue-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final HubLandingFragment newInstance(@Nullable Bundle data) {
            HubLandingFragment hubLandingFragment = new HubLandingFragment();
            hubLandingFragment.setArguments(data);
            return hubLandingFragment;
        }

        private Companion() {
        }
    }

    private final void configureLoader() {
        VistaRadialLoader vistaRadialLoader;
        VqFragmentHubLandingBinding binding = getBinding();
        if (binding == null || (vistaRadialLoader = binding.loader) == null) {
            return;
        }
        vistaRadialLoader.i(new com.disney.wdpro.support.radial_spinner.g((String) null, (com.disney.wdpro.support.radial_spinner.i) null, com.disney.wdpro.support.radial_spinner.h.MEDIUM, com.disney.wdpro.support.radial_spinner.f.STACKED, com.disney.wdpro.support.radial_spinner.d.LOTTIE, (Function0) null, (Function0) null, 99, (DefaultConstructorMarker) null), new com.disney.wdpro.support.radial_spinner.a("VqHubLandingLoader", Reflection.getOrCreateKotlinClass(HubLandingFragment.class).getSimpleName(), com.disney.wdpro.analytics.t.c.MA, com.disney.wdpro.analytics.t.b.FULL, (Map) null, 16, (DefaultConstructorMarker) null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final VqFragmentHubLandingBinding getBinding() {
        return (VqFragmentHubLandingBinding) this.binding.getValue((Fragment) this, $$delegatedProperties[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final HubLandingViewModel getViewModel() {
        return (HubLandingViewModel) this.viewModel.getValue();
    }

    private final void hideLoader() {
        FrameLayout frameLayout;
        VistaRadialLoader vistaRadialLoader;
        VqFragmentHubLandingBinding binding = getBinding();
        if (binding != null && (vistaRadialLoader = binding.loader) != null) {
            vistaRadialLoader.stop();
        }
        VqFragmentHubLandingBinding binding2 = getBinding();
        if (binding2 == null || (frameLayout = binding2.loaderOverlay) == null) {
            return;
        }
        frameLayout.setVisibility(8);
    }

    private final void setupUI() {
        PtrDisneyContainer ptrDisneyContainer;
        PtrDisneyContainer ptrDisneyContainer2;
        ImageView imageView;
        ImageView imageView2;
        RecyclerView recyclerView;
        RecyclerView recyclerView2;
        this.adapter = getSelectQueueMainAdapterFactory().create(this, this, null, getVqThemer(), getPicassoUtils(), getFacilityUtils(), getVqAnalytics(), getVqRegions());
        VqFragmentHubLandingBinding binding = getBinding();
        if (binding != null && (recyclerView2 = binding.queueList) != null) {
            SelectQueueMainAdapter selectQueueMainAdapter = this.adapter;
            if (selectQueueMainAdapter == null) {
                Intrinsics.throwUninitializedPropertyAccessException("adapter");
                selectQueueMainAdapter = null;
            }
            recyclerView2.setAdapter(selectQueueMainAdapter);
        }
        VqFragmentHubLandingBinding binding2 = getBinding();
        if (binding2 != null && (recyclerView = binding2.queueList) != null) {
            SelectQueueMainAdapter selectQueueMainAdapter2 = this.adapter;
            if (selectQueueMainAdapter2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("adapter");
                selectQueueMainAdapter2 = null;
            }
            recyclerView.addItemDecoration(new StickyHeadersItemDecoration(selectQueueMainAdapter2));
        }
        VqFragmentHubLandingBinding binding3 = getBinding();
        if (binding3 != null && (imageView2 = binding3.btnHubLandingBack) != null) {
            imageView2.sendAccessibilityEvent(C.DEFAULT_BUFFER_SEGMENT_SIZE);
        }
        VqFragmentHubLandingBinding binding4 = getBinding();
        if (binding4 != null && (imageView = binding4.btnHubLandingBack) != null) {
            CommonExtensionsKt.setOnDebouncedClickListener$default(imageView, 0, new Function0() { // from class: com.disney.wdpro.virtualqueue.core.fragments.m
                public final Object invoke() {
                    return HubLandingFragment.setupUI$lambda$0(this.a);
                }
            }, 1, null);
        }
        VqFragmentHubLandingBinding binding5 = getBinding();
        if (binding5 != null && (ptrDisneyContainer2 = binding5.pullToRefreshContainer) != null) {
            setupCommonPullToRefresh(ptrDisneyContainer2, "VqHubLandingPtrLoader");
        }
        VqFragmentHubLandingBinding binding6 = getBinding();
        if (binding6 == null || (ptrDisneyContainer = binding6.pullToRefreshContainer) == null) {
            return;
        }
        ptrDisneyContainer.setPtrHandler(new d90.b() { // from class: com.disney.wdpro.virtualqueue.core.fragments.HubLandingFragment.setupUI.3
            public /* bridge */ /* synthetic */ boolean checkCanDoRefresh(PtrBaseContainer ptrBaseContainer, View view, View view2) {
                return super.checkCanDoRefresh(ptrBaseContainer, view, view2);
            }

            public void onRefreshBegin(PtrBaseContainer frame) {
                PtrDisneyContainer ptrDisneyContainer3;
                Intrinsics.checkNotNullParameter(frame, "frame");
                VqFragmentHubLandingBinding binding7 = HubLandingFragment.this.getBinding();
                if (binding7 != null && (ptrDisneyContainer3 = binding7.pullToRefreshContainer) != null) {
                    ptrDisneyContainer3.setEnabled(false);
                }
                HubLandingViewModel.loadSelectedHubQueues$default(HubLandingFragment.this.getViewModel(), null, 1, null);
            }

            public void onRefreshFinish() {
                VqFragmentHubLandingBinding binding7;
                PtrDisneyContainer ptrDisneyContainer3;
                if (!CommonExtensionsKt.isSafe(HubLandingFragment.this) || (binding7 = HubLandingFragment.this.getBinding()) == null || (ptrDisneyContainer3 = binding7.pullToRefreshContainer) == null) {
                    return;
                }
                ptrDisneyContainer3.setEnabled(true);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setupUI$lambda$0(HubLandingFragment hubLandingFragment) {
        hubLandingFragment.getViewModel().onBackPressed(hubLandingFragment.getArguments());
        hubLandingFragment.getVqAnalytics().trackHubBackPress(hubLandingFragment.loadedHubName, hubLandingFragment.hubLocation);
        return Unit.INSTANCE;
    }

    private final void setupViewModel() {
        getViewModel().getState().observe(getViewLifecycleOwner(), new HubLandingFragmentKt$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.wdpro.virtualqueue.core.fragments.k
            public final Object invoke(Object obj) {
                return HubLandingFragment.setupViewModel$lambda$0(this.a, (HubLandingViewModel.UiState) obj);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit setupViewModel$lambda$0(final HubLandingFragment hubLandingFragment, HubLandingViewModel.UiState uiState) throws NoWhenBranchMatchedException {
        TextView textView;
        TextView textView2;
        TextView textView3;
        TextView textView4;
        TextView textView5;
        TextView textView6;
        TextView textView7;
        TextView textView8;
        TextView textView9;
        TextView textView10;
        TextView textView11;
        View view;
        TextView textView12;
        TextView textView13;
        TextView textView14;
        TextView textView15;
        ImageView imageView;
        TextView textView16;
        TextView textView17;
        ImageView imageView2;
        ImageView imageView3;
        ConstraintLayout constraintLayout;
        SelectQueueMainAdapter selectQueueMainAdapter;
        PtrDisneyContainer ptrDisneyContainer;
        PtrDisneyContainer ptrDisneyContainer2;
        if (Intrinsics.areEqual(uiState, HubLandingViewModel.UiState.LoadingQueue.INSTANCE)) {
            hubLandingFragment.showLoader();
        } else {
            if (Intrinsics.areEqual(uiState, HubLandingViewModel.UiState.NavigateBack.INSTANCE)) {
                SnowballHeader header = hubLandingFragment.getActivityActions().getHeader();
                if (header != null) {
                    header.setVisibility(0);
                }
                VirtualQueueStackActivity activity = hubLandingFragment.getActivity();
                VirtualQueueStackActivity virtualQueueStackActivity = activity instanceof VirtualQueueStackActivity ? activity : null;
                if (virtualQueueStackActivity != null) {
                    virtualQueueStackActivity.onBackPressed();
                }
            } else if (uiState instanceof HubLandingViewModel.UiState.Error) {
                hubLandingFragment.hideLoader();
                VqFragmentHubLandingBinding binding = hubLandingFragment.getBinding();
                if (binding != null && (ptrDisneyContainer2 = binding.pullToRefreshContainer) != null) {
                    ptrDisneyContainer2.refreshComplete();
                }
                hubLandingFragment.showDefaultGenericErrorMessage(true);
            } else {
                if (uiState instanceof HubLandingViewModel.UiState.LoadQueuesSucceed) {
                    hubLandingFragment.hideLoader();
                    VqFragmentHubLandingBinding binding2 = hubLandingFragment.getBinding();
                    if (binding2 != null && (ptrDisneyContainer = binding2.pullToRefreshContainer) != null) {
                        ptrDisneyContainer.refreshComplete();
                    }
                    HubLandingViewModel.UiState.LoadQueuesSucceed loadQueuesSucceed = (HubLandingViewModel.UiState.LoadQueuesSucceed) uiState;
                    List<Queue> queuesLoaded = loadQueuesSucceed.getQueuesLoaded();
                    ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(queuesLoaded, 10));
                    Iterator<T> it = queuesLoaded.iterator();
                    while (it.hasNext()) {
                        arrayList.add(((Queue) it.next()).getContentId());
                    }
                    List<String> mutableList = CollectionsKt.toMutableList(arrayList);
                    String selectedHubContentId = loadQueuesSucceed.getSelectedHubContentId();
                    mutableList.add(selectedHubContentId != null ? selectedHubContentId : "");
                    hubLandingFragment.getVqThemer().refreshDocuments(mutableList);
                    SelectQueueMainAdapter selectQueueMainAdapter2 = hubLandingFragment.adapter;
                    if (selectQueueMainAdapter2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("adapter");
                        selectQueueMainAdapter = null;
                    } else {
                        selectQueueMainAdapter = selectQueueMainAdapter2;
                    }
                    SelectQueueMainAdapter.setCategories$default(selectQueueMainAdapter, null, null, loadQueuesSucceed.getQueuesLoaded(), CollectionsKt.emptyList(), loadQueuesSucceed.getSelectedHubContentId(), false, 2, null);
                    hubLandingFragment.totalQueuesLoaded = loadQueuesSucceed.getQueuesLoaded();
                    hubLandingFragment.getViewModel().loadHubDetails();
                } else if (uiState instanceof HubLandingViewModel.UiState.OpenCompletionDeeplink) {
                    hubLandingFragment.getActivityActions().navigateTo(new DeepLinkNavigationEntry.b(((HubLandingViewModel.UiState.OpenCompletionDeeplink) uiState).getDeeplink()).l().k());
                } else if (uiState instanceof HubLandingViewModel.UiState.DisplayGradientBackground) {
                    VqFragmentHubLandingBinding binding3 = hubLandingFragment.getBinding();
                    if (binding3 != null && (constraintLayout = binding3.parentHubLanding) != null) {
                        CommonExtensionsKt.setGradientBackground(constraintLayout, ((HubLandingViewModel.UiState.DisplayGradientBackground) uiState).getColors());
                    }
                    VqFragmentHubLandingBinding binding4 = hubLandingFragment.getBinding();
                    if (binding4 != null && (imageView3 = binding4.imageBackground) != null) {
                        imageView3.setVisibility(8);
                    }
                } else if (uiState instanceof HubLandingViewModel.UiState.DisplayImageBackground) {
                    VqFragmentHubLandingBinding binding5 = hubLandingFragment.getBinding();
                    if (binding5 != null && (imageView2 = binding5.imageBackground) != null) {
                        Context contextRequireContext = hubLandingFragment.requireContext();
                        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
                        PicassoUtils.loadImage$default(new PicassoUtils(contextRequireContext), ((HubLandingViewModel.UiState.DisplayImageBackground) uiState).getImageUrl(), imageView2, null, null, null, 28, null);
                    }
                } else {
                    if (!(uiState instanceof HubLandingViewModel.UiState.DisplayHubDetails)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    VqFragmentHubLandingBinding binding6 = hubLandingFragment.getBinding();
                    if (binding6 != null && (textView17 = binding6.txtHubTitle) != null) {
                        textView17.setText(((HubLandingViewModel.UiState.DisplayHubDetails) uiState).getHub().getName());
                    }
                    HubLandingViewModel.UiState.DisplayHubDetails displayHubDetails = (HubLandingViewModel.UiState.DisplayHubDetails) uiState;
                    String disclaimer = displayHubDetails.getHub().getDisclaimer();
                    if (disclaimer == null || !(!StringsKt.isBlank(disclaimer))) {
                        disclaimer = null;
                    }
                    if (disclaimer != null) {
                        VqFragmentHubLandingBinding binding7 = hubLandingFragment.getBinding();
                        if (binding7 != null && (textView16 = binding7.disclaimerText) != null) {
                            textView16.setVisibility(0);
                            textView16.setText(displayHubDetails.getHub().getDisclaimer());
                        }
                    } else {
                        VqFragmentHubLandingBinding binding8 = hubLandingFragment.getBinding();
                        if (binding8 != null && (textView = binding8.disclaimerText) != null) {
                            textView.setVisibility(8);
                        }
                    }
                    VqFragmentHubLandingBinding binding9 = hubLandingFragment.getBinding();
                    if (binding9 != null && (imageView = binding9.btnHubLandingBack) != null) {
                        VirtualQueueThemer vqThemer = hubLandingFragment.getVqThemer();
                        VQStringType vQStringType = VQStringType.HubBackButtonAccessibility;
                        String contentId = displayHubDetails.getHub().getContentId();
                        if (contentId == null) {
                            contentId = "";
                        }
                        imageView.setContentDescription(VirtualQueueThemer.getString$default(vqThemer, vQStringType, contentId, false, 4, null));
                    }
                    String string$default = VirtualQueueThemer.getString$default(hubLandingFragment.getVqThemer(), VQStringType.CommonPTRTitleAccessibility, null, false, 6, null);
                    String string$default2 = VirtualQueueThemer.getString$default(hubLandingFragment.getVqThemer(), VQStringType.CommonHeadingAccessibility, MapsKt.mapOf(TuplesKt.to(HEADER_TITLE, displayHubDetails.getHub().getName())), null, false, 12, null);
                    VqFragmentHubLandingBinding binding10 = hubLandingFragment.getBinding();
                    if (binding10 != null && (textView15 = binding10.txtHubTitle) != null) {
                        textView15.setContentDescription(string$default2 + ", " + string$default);
                    }
                    VqFragmentHubLandingBinding binding11 = hubLandingFragment.getBinding();
                    if (binding11 != null && (textView14 = binding11.txtHubTitle) != null) {
                        VirtualQueueThemer vqThemer2 = hubLandingFragment.getVqThemer();
                        VQStringType vQStringType2 = VQStringType.HubHeaderColor;
                        String contentId2 = displayHubDetails.getHub().getContentId();
                        if (contentId2 == null) {
                            contentId2 = "";
                        }
                        textView14.setTextColor(Color.parseColor(VirtualQueueThemer.getString$default(vqThemer2, vQStringType2, contentId2, false, 4, null)));
                    }
                    if (displayHubDetails.getDescription().length() == 0 && displayHubDetails.getSubParkLocation().length() == 0) {
                        VqFragmentHubLandingBinding binding12 = hubLandingFragment.getBinding();
                        if (binding12 != null && (textView13 = binding12.hubQueueLocation) != null) {
                            textView13.setVisibility(8);
                        }
                        VqFragmentHubLandingBinding binding13 = hubLandingFragment.getBinding();
                        if (binding13 != null && (textView12 = binding13.hubQueueDescription) != null) {
                            textView12.setVisibility(8);
                        }
                        VqFragmentHubLandingBinding binding14 = hubLandingFragment.getBinding();
                        if (binding14 != null && (view = binding14.hubDivider) != null) {
                            view.setVisibility(8);
                        }
                    } else {
                        if (displayHubDetails.getDescription().length() > 0) {
                            VqFragmentHubLandingBinding binding15 = hubLandingFragment.getBinding();
                            if (binding15 != null && (textView7 = binding15.hubQueueDescription) != null) {
                                textView7.setVisibility(0);
                            }
                            VqFragmentHubLandingBinding binding16 = hubLandingFragment.getBinding();
                            if (binding16 != null && (textView6 = binding16.hubQueueDescription) != null) {
                                textView6.setText(displayHubDetails.getDescription());
                            }
                        } else {
                            VqFragmentHubLandingBinding binding17 = hubLandingFragment.getBinding();
                            if (binding17 != null && (textView2 = binding17.hubQueueDescription) != null) {
                                textView2.setVisibility(8);
                            }
                        }
                        VirtualQueueThemer vqThemer3 = hubLandingFragment.getVqThemer();
                        VQStringType vQStringType3 = VQStringType.HubLocatedAt;
                        String contentId3 = displayHubDetails.getHub().getContentId();
                        String string$default3 = VirtualQueueThemer.getString$default(vqThemer3, vQStringType3, contentId3 == null ? "" : contentId3, false, 4, null);
                        if (displayHubDetails.getSubParkLocation().length() > 0) {
                            hubLandingFragment.hubLocation = displayHubDetails.getSubParkLocation();
                            hubLandingFragment.loadedHubName = displayHubDetails.getHub().getName();
                            VqFragmentHubLandingBinding binding18 = hubLandingFragment.getBinding();
                            if (binding18 != null && (textView5 = binding18.hubQueueLocation) != null) {
                                textView5.setVisibility(0);
                            }
                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                            spannableStringBuilder.append((CharSequence) string$default3).append((CharSequence) VirtualQueueConstants.SPACE);
                            StyleSpan styleSpan = new StyleSpan(1);
                            int length = spannableStringBuilder.length();
                            spannableStringBuilder.append((CharSequence) displayHubDetails.getSubParkLocation());
                            spannableStringBuilder.setSpan(styleSpan, length, spannableStringBuilder.length(), 17);
                            SpannedString spannedString = new SpannedString(spannableStringBuilder);
                            VqFragmentHubLandingBinding binding19 = hubLandingFragment.getBinding();
                            if (binding19 != null && (textView4 = binding19.hubQueueLocation) != null) {
                                textView4.setText(spannedString);
                            }
                        } else {
                            VqFragmentHubLandingBinding binding20 = hubLandingFragment.getBinding();
                            if (binding20 != null && (textView3 = binding20.hubQueueLocation) != null) {
                                textView3.setVisibility(8);
                            }
                        }
                    }
                    VirtualQueueThemer vqThemer4 = hubLandingFragment.getVqThemer();
                    VQStringType vQStringType4 = VQStringType.HubInfoLinkText;
                    String contentId4 = displayHubDetails.getHub().getContentId();
                    String string$default4 = VirtualQueueThemer.getString$default(vqThemer4, vQStringType4, contentId4 == null ? "" : contentId4, false, 4, null);
                    VirtualQueueThemer vqThemer5 = hubLandingFragment.getVqThemer();
                    VQStringType vQStringType5 = VQStringType.HubInfoLinkUrl;
                    String contentId5 = displayHubDetails.getHub().getContentId();
                    if (contentId5 == null) {
                        contentId5 = "";
                    }
                    final String string$default5 = VirtualQueueThemer.getString$default(vqThemer5, vQStringType5, contentId5, false, 4, null);
                    if (string$default4.length() <= 0 || string$default5.length() <= 0) {
                        VqFragmentHubLandingBinding binding21 = hubLandingFragment.getBinding();
                        if (binding21 != null && (textView8 = binding21.hubInfoLink) != null) {
                            textView8.setVisibility(8);
                        }
                    } else {
                        VqFragmentHubLandingBinding binding22 = hubLandingFragment.getBinding();
                        if (binding22 != null && (textView11 = binding22.hubInfoLink) != null) {
                            textView11.setVisibility(0);
                        }
                        VqFragmentHubLandingBinding binding23 = hubLandingFragment.getBinding();
                        if (binding23 != null && (textView10 = binding23.hubInfoLink) != null) {
                            textView10.setText(string$default4);
                        }
                        VqFragmentHubLandingBinding binding24 = hubLandingFragment.getBinding();
                        if (binding24 != null && (textView9 = binding24.hubInfoLink) != null) {
                            CommonExtensionsKt.setOnDebouncedClickListener$default(textView9, 0, new Function0() { // from class: com.disney.wdpro.virtualqueue.core.fragments.l
                                public final Object invoke() {
                                    return HubLandingFragment.setupViewModel$lambda$0$6(this.a, string$default5);
                                }
                            }, 1, null);
                        }
                    }
                    Facility facility = hubLandingFragment.getFacilityUtils().getFacility(displayHubDetails.getHub().getTabContentId());
                    VirtualQueueAnalytics vqAnalytics = hubLandingFragment.getVqAnalytics();
                    String simpleName = HubLandingFragment.class.getSimpleName();
                    Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
                    vqAnalytics.trackHubLoadOnLandingScreen(simpleName, hubLandingFragment.totalQueuesLoaded, facility != null ? CommonExtensionsKt.parkName(facility) : null, displayHubDetails.getHub(), displayHubDetails.getSubParkLocation());
                }
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setupViewModel$lambda$0$6(HubLandingFragment hubLandingFragment, String str) {
        hubLandingFragment.showHyperlink(str);
        return Unit.INSTANCE;
    }

    private final void showLoader() {
        VistaRadialLoader vistaRadialLoader;
        FrameLayout frameLayout;
        VqFragmentHubLandingBinding binding = getBinding();
        if (binding != null && (frameLayout = binding.loaderOverlay) != null) {
            frameLayout.setVisibility(0);
        }
        VqFragmentHubLandingBinding binding2 = getBinding();
        if (binding2 == null || (vistaRadialLoader = binding2.loader) == null) {
            return;
        }
        vistaRadialLoader.u();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final HubLandingViewModel viewModel_delegate$lambda$0(HubLandingFragment hubLandingFragment) {
        return (HubLandingViewModel) v1.d(hubLandingFragment, hubLandingFragment.getViewModelFactory()).a(HubLandingViewModel.class);
    }

    @NotNull
    public final CreatePartyFragmentRouter getCreatePartyRouter() {
        CreatePartyFragmentRouter createPartyFragmentRouter = this.createPartyRouter;
        if (createPartyFragmentRouter != null) {
            return createPartyFragmentRouter;
        }
        Intrinsics.throwUninitializedPropertyAccessException("createPartyRouter");
        return null;
    }

    @NotNull
    public final FacilityUtils getFacilityUtils() {
        FacilityUtils facilityUtils = this.facilityUtils;
        if (facilityUtils != null) {
            return facilityUtils;
        }
        Intrinsics.throwUninitializedPropertyAccessException("facilityUtils");
        return null;
    }

    @NotNull
    public final VirtualQueueNavigationEntriesProvider getNavigationEntriesProvider() {
        VirtualQueueNavigationEntriesProvider virtualQueueNavigationEntriesProvider = this.navigationEntriesProvider;
        if (virtualQueueNavigationEntriesProvider != null) {
            return virtualQueueNavigationEntriesProvider;
        }
        Intrinsics.throwUninitializedPropertyAccessException("navigationEntriesProvider");
        return null;
    }

    @NotNull
    public final PicassoUtils getPicassoUtils() {
        PicassoUtils picassoUtils = this.picassoUtils;
        if (picassoUtils != null) {
            return picassoUtils;
        }
        Intrinsics.throwUninitializedPropertyAccessException("picassoUtils");
        return null;
    }

    @NotNull
    public final SelectQueueMainAdapter.Factory getSelectQueueMainAdapterFactory() {
        SelectQueueMainAdapter.Factory factory = this.selectQueueMainAdapterFactory;
        if (factory != null) {
            return factory;
        }
        Intrinsics.throwUninitializedPropertyAccessException("selectQueueMainAdapterFactory");
        return null;
    }

    @NotNull
    public final u1.c getViewModelFactory() {
        u1.c cVar = this.viewModelFactory;
        if (cVar != null) {
            return cVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModelFactory");
        return null;
    }

    @NotNull
    public final VirtualQueueAnalytics getVqAnalytics() {
        VirtualQueueAnalytics virtualQueueAnalytics = this.vqAnalytics;
        if (virtualQueueAnalytics != null) {
            return virtualQueueAnalytics;
        }
        Intrinsics.throwUninitializedPropertyAccessException("vqAnalytics");
        return null;
    }

    @NotNull
    public final VirtualQueueRegions getVqRegions() {
        VirtualQueueRegions virtualQueueRegions = this.vqRegions;
        if (virtualQueueRegions != null) {
            return virtualQueueRegions;
        }
        Intrinsics.throwUninitializedPropertyAccessException("vqRegions");
        return null;
    }

    @Deprecated(message = "Deprecated in Java")
    public void onActivityCreated(@Nullable Bundle savedInstanceState) {
        super/*androidx.fragment.app.Fragment*/.onActivityCreated(savedInstanceState);
        SnowballHeader header = getActivityActions().getHeader();
        if (header != null) {
            header.setVisibility(8);
        }
    }

    public boolean onBackPressed() {
        SnowballHeader header = getActivityActions().getHeader();
        if (header != null) {
            header.setVisibility(0);
        }
        return false;
    }

    @Override // com.disney.wdpro.virtualqueue.core.VirtualQueueBaseFragment
    @Nullable
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return inflater.inflate(R.layout.vq_fragment_hub_landing, container, false);
    }

    public void onViewCreated(@NotNull View view, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super/*androidx.fragment.app.Fragment*/.onViewCreated(view, savedInstanceState);
        configureLoader();
        setupUI();
        setupViewModel();
        Bundle arguments = getArguments();
        this.selectedHubId = arguments != null ? arguments.getString(VirtualQueueConstants.HUB_ID_PARAM) : null;
        HubLandingViewModel viewModel = getViewModel();
        String str = this.selectedHubId;
        if (str == null) {
            str = "";
        }
        viewModel.loadSelectedHubQueues(str);
    }

    public final void setCreatePartyRouter(@NotNull CreatePartyFragmentRouter createPartyFragmentRouter) {
        Intrinsics.checkNotNullParameter(createPartyFragmentRouter, "<set-?>");
        this.createPartyRouter = createPartyFragmentRouter;
    }

    public final void setFacilityUtils(@NotNull FacilityUtils facilityUtils) {
        Intrinsics.checkNotNullParameter(facilityUtils, "<set-?>");
        this.facilityUtils = facilityUtils;
    }

    public final void setNavigationEntriesProvider(@NotNull VirtualQueueNavigationEntriesProvider virtualQueueNavigationEntriesProvider) {
        Intrinsics.checkNotNullParameter(virtualQueueNavigationEntriesProvider, "<set-?>");
        this.navigationEntriesProvider = virtualQueueNavigationEntriesProvider;
    }

    public final void setPicassoUtils(@NotNull PicassoUtils picassoUtils) {
        Intrinsics.checkNotNullParameter(picassoUtils, "<set-?>");
        this.picassoUtils = picassoUtils;
    }

    public final void setSelectQueueMainAdapterFactory(@NotNull SelectQueueMainAdapter.Factory factory) {
        Intrinsics.checkNotNullParameter(factory, "<set-?>");
        this.selectQueueMainAdapterFactory = factory;
    }

    public final void setViewModelFactory(@NotNull u1.c cVar) {
        Intrinsics.checkNotNullParameter(cVar, "<set-?>");
        this.viewModelFactory = cVar;
    }

    public final void setVqAnalytics(@NotNull VirtualQueueAnalytics virtualQueueAnalytics) {
        Intrinsics.checkNotNullParameter(virtualQueueAnalytics, "<set-?>");
        this.vqAnalytics = virtualQueueAnalytics;
    }

    public final void setVqRegions(@NotNull VirtualQueueRegions virtualQueueRegions) {
        Intrinsics.checkNotNullParameter(virtualQueueRegions, "<set-?>");
        this.vqRegions = virtualQueueRegions;
    }

    @Override // com.disney.wdpro.virtualqueue.core.interfaces.SelectQueueActions
    public void showCreateParty(boolean isAnonymous, boolean selectGuestInParty, @NotNull Queue queue, @NotNull String facilityId) {
        String string;
        Intrinsics.checkNotNullParameter(queue, VirtualQueueConstants.QUEUE_PARAM);
        Intrinsics.checkNotNullParameter(facilityId, "facilityId");
        getVqAnalytics().trackSelectQueuesJoinFromHub(queue, facilityId);
        Bundle bundle = new Bundle();
        bundle.putString(VirtualQueueConstants.QUEUE_ID_PARAM, queue.getQueueId());
        bundle.putBoolean(VirtualQueueConstants.HUB_LANDING, true);
        Bundle arguments = getArguments();
        if (arguments != null && (string = arguments.getString("completionDeepLink")) != null) {
            bundle.putString("completionDeepLink", string);
        }
        ActivityActions.navigateTo$default(getActivityActions(), getCreatePartyRouter().getCreatePartyFragment(bundle, isAnonymous, false, selectGuestInParty), new com.disney.wdpro.support.anim.g(), false, false, false, 28, null);
    }

    @Override // com.disney.wdpro.virtualqueue.core.interfaces.SelectQueueActions
    public void showFinderDetails(@NotNull String facilityId) {
        Intrinsics.checkNotNullParameter(facilityId, "facilityId");
        ActivityActions activityActions = getActivityActions();
        VirtualQueueNavigationEntriesProvider navigationEntriesProvider = getNavigationEntriesProvider();
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        activityActions.navigateTo(navigationEntriesProvider.getFinderDetailEntry(contextRequireContext, facilityId, true));
    }

    @Override // com.disney.wdpro.virtualqueue.core.interfaces.SelectQueueActions
    public void showHyperlink(@NotNull String url, @NotNull Queue queue, @NotNull String park) {
        Intrinsics.checkNotNullParameter(url, ImagesContract.URL);
        Intrinsics.checkNotNullParameter(queue, VirtualQueueConstants.QUEUE_PARAM);
        Intrinsics.checkNotNullParameter(park, "park");
        super.showHyperlink(url);
        getVqAnalytics().trackHyperlinkClick(VQPageType.SELECTQUEUE, queue, park, true);
    }

    @Override // com.disney.wdpro.virtualqueue.core.interfaces.SelectQueueActions
    public void showRequestEnableLocation() {
        getActivityActions().requestEnableLocation();
    }

    @Override // com.disney.wdpro.virtualqueue.core.interfaces.SelectQueueActions
    public void showReviewDetails(@NotNull Queue queue, @NotNull String facilityId) {
        String string;
        Intrinsics.checkNotNullParameter(queue, VirtualQueueConstants.QUEUE_PARAM);
        Intrinsics.checkNotNullParameter(facilityId, "facilityId");
        getVqAnalytics().trackSelectQueuesJoinFromHub(queue, facilityId);
        Bundle bundle = new Bundle();
        bundle.putString(VirtualQueueConstants.QUEUE_ID_PARAM, queue.getQueueId());
        bundle.putBoolean(VirtualQueueConstants.HUB_LANDING, true);
        Bundle arguments = getArguments();
        if (arguments != null && (string = arguments.getString("completionDeepLink")) != null) {
            bundle.putString("completionDeepLink", string);
        }
        ActivityActions.navigateTo$default(getActivityActions(), ReviewDetailsFragment.INSTANCE.newInstance(bundle), new com.disney.wdpro.support.anim.g(), false, false, false, 28, null);
    }
}
