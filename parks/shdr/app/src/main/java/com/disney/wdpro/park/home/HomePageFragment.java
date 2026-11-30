package com.disney.wdpro.park.home;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.activity.ComponentActivity;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.core.os.BundleKt;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.Observer;
import androidx.lifecycle.viewmodel.CreationExtras;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.analytics.AnalyticsHelper;
import com.disney.wdpro.commons.utils.SharedPreferenceUtility;
import com.disney.wdpro.park.analytics.ParkLibAnalyticsConstants;
import com.disney.wdpro.park.tangram.widget.ProgressBanner;
import com.disney.wdpro.park.tangram.widget.TabGroupCellWrapper;
import com.disney.wdpro.park.tangram.widget.TrisectionCellWrapper;
import com.disney.wdpro.park.tangram.widget.mycenter.MyCenterHeaderCell;
import com.disney.wdpro.park.tangram.widget.mycenter.MyCenterHeaderView;
import com.disney.wdpro.park.tangram.widget.park_hour.ParkHourCellWrapper;
import com.disney.wdpro.tangram.config.model.BaseData;
import com.disney.wdpro.tangram.config.model.RouteData;
import com.disney.wdpro.tangram.config.viewModel.JobResult;
import com.disney.wdpro.tangram.config.viewModel.JobStatus;
import com.disney.wdpro.tangram.config.viewModel.TangramViewModel;
import com.disney.wdpro.tangram.structure.card.CompositeCellCard;
import com.disney.wdpro.tangram_ui.R;
import com.disney.wdpro.tangram_ui.SecondFloorRefreshLayout;
import com.disney.wdpro.tangram_ui.fragment.BaseDynamicFragment;
import com.disney.wdpro.tangram_ui.park_hour.view.ParkHourView;
import com.disney.wdpro.tangram_ui.progress_banner.view.ProgressBannerCellView;
import com.disney.wdpro.tangram_ui.second_floor.SecondFloorCompositeCell;
import com.disney.wdpro.tangram_ui.tabGroup.TabGroupCellWrapperView;
import com.disney.wdpro.tangram_ui.trisectionGroup.TrisectionCellWrapperView;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CompletableDeferred;
import kotlinx.coroutines.CompletableDeferredKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@NBSInstrumented
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000  2\u00020\u0001:\u0001 B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J&\u0010\f\u001a\u0004\u0018\u00010\r2\u0006\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013H\u0016J\u001a\u0010\u0014\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\r2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013H\u0016J\b\u0010\u0016\u001a\u00020\bH\u0016J\u0010\u0010\u0017\u001a\u00020\b2\u0006\u0010\u0018\u001a\u00020\rH\u0002J\b\u0010\u0019\u001a\u00020\u001aH\u0016J\b\u0010\u001b\u001a\u00020\bH\u0016J\u000e\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001dH\u0002J\u0006\u0010\u001f\u001a\u00020\bR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082.¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006!"}, d2 = {"Lcom/disney/wdpro/park/home/HomePageFragment;", "Lcom/disney/wdpro/tangram_ui/fragment/BaseDynamicFragment;", "<init>", "()V", "refreshLayout", "Lcom/disney/wdpro/tangram_ui/SecondFloorRefreshLayout;", "baseDataReady", "Lkotlinx/coroutines/CompletableDeferred;", "", "refreshFinished", "routeData", "Lcom/disney/wdpro/tangram/config/model/RouteData;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onViewCreated", "view", "initComponent", "initPageView", "root", "getAnalyticsPageName", "", "addObserver", "getDataObserver", "Landroidx/lifecycle/Observer;", "Lcom/disney/wdpro/tangram/config/viewModel/JobResult;", "autoPullDown", "Companion", "park-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class HomePageFragment extends BaseDynamicFragment {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final String LAST_PULL_UP_TIME = "last_pull_up_time";
    private final CompletableDeferred baseDataReady = CompletableDeferredKt.CompletableDeferred$default(null, 1, null);
    private final CompletableDeferred refreshFinished = CompletableDeferredKt.CompletableDeferred$default(null, 1, null);
    private SecondFloorRefreshLayout refreshLayout;
    private RouteData routeData;

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lcom/disney/wdpro/park/home/HomePageFragment$Companion;", "", "<init>", "()V", "LAST_PULL_UP_TIME", "", "newInstance", "Lcom/disney/wdpro/park/home/HomePageFragment;", "pageCategory", "park-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final HomePageFragment newInstance(String pageCategory) {
            Intrinsics.checkNotNullParameter(pageCategory, "pageCategory");
            HomePageFragment homePageFragment = new HomePageFragment();
            homePageFragment.setArguments(BundleKt.bundleOf(TuplesKt.to("pageCategory", pageCategory)));
            homePageFragment.setEnableReRefresh(true);
            return homePageFragment;
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[JobStatus.values().length];
            try {
                iArr[JobStatus.FAIL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[JobStatus.SUCCESS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.park.home.HomePageFragment$autoPullDown$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.park.home.HomePageFragment$autoPullDown$1", f = "HomePageFragment.kt", l = {186, 187, 188}, m = "invokeSuspend")
    static final class AnonymousClass1 extends SuspendLambda implements Function2 {
        int label;

        AnonymousClass1(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return HomePageFragment.this.new AnonymousClass1(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:19:0x004f, code lost:
        
            if (kotlinx.coroutines.DelayKt.delay(400, r5) == r0) goto L20;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r6) throws java.lang.Throwable {
            /*
                r5 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r5.label
                r2 = 3
                r3 = 2
                r4 = 1
                if (r1 == 0) goto L26
                if (r1 == r4) goto L22
                if (r1 == r3) goto L1e
                if (r1 != r2) goto L15
                kotlin.ResultKt.throwOnFailure(r6)
                goto L52
            L15:
                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                r5.<init>(r6)
                throw r5
            L1e:
                kotlin.ResultKt.throwOnFailure(r6)
                goto L47
            L22:
                kotlin.ResultKt.throwOnFailure(r6)
                goto L38
            L26:
                kotlin.ResultKt.throwOnFailure(r6)
                com.disney.wdpro.park.home.HomePageFragment r6 = com.disney.wdpro.park.home.HomePageFragment.this
                kotlinx.coroutines.CompletableDeferred r6 = com.disney.wdpro.park.home.HomePageFragment.access$getBaseDataReady$p(r6)
                r5.label = r4
                java.lang.Object r6 = r6.await(r5)
                if (r6 != r0) goto L38
                goto L51
            L38:
                com.disney.wdpro.park.home.HomePageFragment r6 = com.disney.wdpro.park.home.HomePageFragment.this
                kotlinx.coroutines.CompletableDeferred r6 = com.disney.wdpro.park.home.HomePageFragment.access$getRefreshFinished$p(r6)
                r5.label = r3
                java.lang.Object r6 = r6.await(r5)
                if (r6 != r0) goto L47
                goto L51
            L47:
                r5.label = r2
                r1 = 400(0x190, double:1.976E-321)
                java.lang.Object r6 = kotlinx.coroutines.DelayKt.delay(r1, r5)
                if (r6 != r0) goto L52
            L51:
                return r0
            L52:
                com.disney.wdpro.park.home.HomePageFragment r5 = com.disney.wdpro.park.home.HomePageFragment.this
                com.disney.wdpro.tangram_ui.SecondFloorRefreshLayout r5 = com.disney.wdpro.park.home.HomePageFragment.access$getRefreshLayout$p(r5)
                if (r5 != 0) goto L61
                java.lang.String r5 = "refreshLayout"
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r5)
                r5 = 0
            L61:
                r5.openSecondFloorPreview()
                kotlin.Unit r5 = kotlin.Unit.INSTANCE
                return r5
            */
            throw new UnsupportedOperationException("Method not decompiled: com.disney.wdpro.park.home.HomePageFragment.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    private final Observer getDataObserver() {
        return new Observer() { // from class: com.disney.wdpro.park.home.HomePageFragment$$ExternalSyntheticLambda0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                HomePageFragment.getDataObserver$lambda$5(this.f$0, (JobResult) obj);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void getDataObserver$lambda$5(HomePageFragment homePageFragment, JobResult it) {
        Intrinsics.checkNotNullParameter(it, "it");
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(homePageFragment), null, null, new HomePageFragment$getDataObserver$dataObserver$1$1(homePageFragment, null), 3, null);
        int i = WhenMappings.$EnumSwitchMapping$0[it.getJobStatus().ordinal()];
        if (i == 1) {
            homePageFragment.getTangramViewModel().jobFail();
        } else {
            if (i != 2) {
                return;
            }
            homePageFragment.getTangramViewModel().jobSuccess();
            homePageFragment.trackPageView();
            homePageFragment.getEngine().refreshCurrentPage(homePageFragment.getPageCategory());
        }
    }

    private final void initPageView(View root) {
        setRecyclerView((RecyclerView) root.findViewById(R.id.recycler_view));
        this.refreshLayout = (SecondFloorRefreshLayout) root.findViewById(R.id.refresh_layout);
        setDynamicErrorLayout((LinearLayoutCompat) root.findViewById(R.id.view_dynamic_error_layout));
        final SecondFloorRefreshLayout secondFloorRefreshLayout = this.refreshLayout;
        if (secondFloorRefreshLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("refreshLayout");
            secondFloorRefreshLayout = null;
        }
        secondFloorRefreshLayout.setOnRefreshListener(new Function0() { // from class: com.disney.wdpro.park.home.HomePageFragment$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: invoke */
            public final Object mo3339invoke() {
                return HomePageFragment.initPageView$lambda$4$lambda$2(this.f$0);
            }
        });
        secondFloorRefreshLayout.setOnSecondFloorListener(new Function0() { // from class: com.disney.wdpro.park.home.HomePageFragment$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: invoke */
            public final Object mo3339invoke() {
                return HomePageFragment.initPageView$lambda$4$lambda$3(this.f$0, secondFloorRefreshLayout);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit initPageView$lambda$4$lambda$2(HomePageFragment homePageFragment) {
        homePageFragment.refreshPageAsync();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit initPageView$lambda$4$lambda$3(HomePageFragment homePageFragment, SecondFloorRefreshLayout secondFloorRefreshLayout) {
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(homePageFragment), null, null, new HomePageFragment$initPageView$1$2$1(homePageFragment, secondFloorRefreshLayout, null), 3, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onViewCreated$lambda$1(HomePageFragment homePageFragment, BaseData baseData) {
        homePageFragment.routeData = baseData.getRouter();
        SecondFloorRefreshLayout secondFloorRefreshLayout = homePageFragment.refreshLayout;
        if (secondFloorRefreshLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("refreshLayout");
            secondFloorRefreshLayout = null;
        }
        Intrinsics.checkNotNull(baseData);
        AnalyticsHelper analyticsHelper = homePageFragment.analyticsHelper;
        Intrinsics.checkNotNullExpressionValue(analyticsHelper, "analyticsHelper");
        secondFloorRefreshLayout.setBaseData(baseData, analyticsHelper);
        homePageFragment.baseDataReady.complete(Unit.INSTANCE);
    }

    @Override // com.disney.wdpro.tangram_ui.fragment.BaseDynamicFragment
    public void addObserver() {
        super.addObserver();
        if (getPageCategory().length() == 0) {
            return;
        }
        getTangramViewModel().getJobResultLiveData(TangramViewModel.REFRESH_ALL_PAGE_KEY).observe(getViewLifecycleOwner(), getDataObserver());
        getTangramViewModel().getJobResultLiveData(getPageCategory()).observe(getViewLifecycleOwner(), getDataObserver());
    }

    public final void autoPullDown() {
        ComponentActivity activity = getActivity();
        if (activity == null) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - SharedPreferenceUtility.getLong(activity, LAST_PULL_UP_TIME, 0L) >= TimeUnit.DAYS.toMillis(1L)) {
            SharedPreferenceUtility.putLong(activity, LAST_PULL_UP_TIME, jCurrentTimeMillis);
            BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), null, null, new AnonymousClass1(null), 3, null);
        }
    }

    @Override // com.disney.wdpro.tangram_ui.fragment.BaseDynamicFragment, com.disney.wdpro.commons.BaseFragment
    public String getAnalyticsPageName() {
        return ParkLibAnalyticsConstants.VALUE_CONTENT_DYNAMIC_PAGE;
    }

    @Override // com.disney.wdpro.tangram_ui.fragment.BaseDynamicFragment, com.disney.wdpro.commons.BaseFragment, androidx.fragment.app.Fragment
    public /* bridge */ /* synthetic */ CreationExtras getDefaultViewModelCreationExtras() {
        return super.getDefaultViewModelCreationExtras();
    }

    @Override // com.disney.wdpro.tangram_ui.fragment.BaseDynamicFragment
    public void initComponent() {
        super.initComponent();
        getBuilder().registerCard("Second Floor Section", CompositeCellCard.class);
        getBuilder().registerCell("Second Floor Section_T_CELL_COMPOSITE", SecondFloorCompositeCell.class, View.class);
        getBuilder().registerCard("Combined View", CompositeCellCard.class);
        getBuilder().registerCell("Combined View_T_CELL_COMPOSITE", TabGroupCellWrapper.class, TabGroupCellWrapperView.class);
        getBuilder().registerCard("Trisection Structure Left", CompositeCellCard.class);
        getBuilder().registerCell("Trisection Structure Left_T_CELL_COMPOSITE", TrisectionCellWrapper.class, TrisectionCellWrapperView.class);
        getBuilder().registerCard("Progress Banner", CompositeCellCard.class);
        getBuilder().registerCell("Progress Banner_T_CELL_COMPOSITE", ProgressBanner.class, ProgressBannerCellView.class);
        getBuilder().registerCard("Customized My Center Header", CompositeCellCard.class);
        getBuilder().registerCell("Customized My Center Header_T_CELL_COMPOSITE", MyCenterHeaderCell.class, MyCenterHeaderView.class);
        getBuilder().registerCard("Park Hours", CompositeCellCard.class);
        getBuilder().registerCell("Park Hours_T_CELL_COMPOSITE", ParkHourCellWrapper.class, ParkHourView.class);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewInflate = inflater.inflate(com.disney.wdpro.park.R.layout.fragment_home_page, container, false);
        Intrinsics.checkNotNull(viewInflate);
        initPageView(viewInflate);
        NBSFragmentSession.fragmentOnCreateViewEnd(this);
        return viewInflate;
    }

    @Override // com.disney.wdpro.tangram_ui.fragment.BaseDynamicFragment, com.disney.wdpro.commons.BaseFragment, androidx.fragment.app.Fragment
    public void onResume() {
        NBSFragmentSession.fragmentResumeBegin(this);
        super.onResume();
        NBSFragmentSession.fragmentResumeEnd(this);
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        NBSFragmentSession.fragmentStartBegin(this);
        super.onStart();
        NBSFragmentSession.fragmentStartEnd(this);
    }

    @Override // com.disney.wdpro.tangram_ui.fragment.BaseDynamicFragment, com.disney.wdpro.commons.BaseFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        getTangramViewModel().getBaseData().observe(getViewLifecycleOwner(), new Observer() { // from class: com.disney.wdpro.park.home.HomePageFragment$$ExternalSyntheticLambda1
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                HomePageFragment.onViewCreated$lambda$1(this.f$0, (BaseData) obj);
            }
        });
    }
}
