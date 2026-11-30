package com.disney.wdpro.park.tangram;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.activity.ComponentActivity;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.core.os.BundleKt;
import androidx.lifecycle.Observer;
import androidx.lifecycle.viewmodel.CreationExtras;
import androidx.recyclerview.widget.RecyclerView;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.disney.wdpro.park.ParkLibComponentProvider;
import com.disney.wdpro.park.analytics.ParkLibAnalyticsConstants;
import com.disney.wdpro.park.tangram.widget.ProgressBanner;
import com.disney.wdpro.park.tangram.widget.TabGroupCellWrapper;
import com.disney.wdpro.park.tangram.widget.TrisectionCellWrapper;
import com.disney.wdpro.park.tangram.widget.mycenter.MyCenterHeaderCell;
import com.disney.wdpro.park.tangram.widget.mycenter.MyCenterHeaderView;
import com.disney.wdpro.park.tangram.widget.park_hour.ParkHourCellWrapper;
import com.disney.wdpro.support.acp.ACPUtils;
import com.disney.wdpro.support.acp.model.GreyscaleModeSetting;
import com.disney.wdpro.support.util.ViewExtensionKt;
import com.disney.wdpro.support.widget.pull_to_refresh.handler.PtrDefaultHandlerImpl;
import com.disney.wdpro.support.widget.pull_to_refresh.handler.PtrHandler;
import com.disney.wdpro.support.widget.pull_to_refresh.view.PtrBaseContainer;
import com.disney.wdpro.support.widget.pull_to_refresh.view.PtrMulanHeader;
import com.disney.wdpro.tangram.config.viewModel.JobResult;
import com.disney.wdpro.tangram.config.viewModel.JobStatus;
import com.disney.wdpro.tangram.structure.card.CompositeCellCard;
import com.disney.wdpro.tangram_ui.R;
import com.disney.wdpro.tangram_ui.fragment.BaseDynamicFragment;
import com.disney.wdpro.tangram_ui.park_hour.view.ParkHourView;
import com.disney.wdpro.tangram_ui.progress_banner.view.ProgressBannerCellView;
import com.disney.wdpro.tangram_ui.tabGroup.TabGroupCellWrapperView;
import com.disney.wdpro.tangram_ui.trisectionGroup.TrisectionCellWrapperView;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@NBSInstrumented
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0016\u0018\u0000 02\u00020\u0001:\u00010B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013H\u0016J&\u0010\u0014\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u00192\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013H\u0016J\u001a\u0010\u001a\u001a\u00020\u00112\u0006\u0010\u001b\u001a\u00020\u00152\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013H\u0016J\b\u0010\u001c\u001a\u00020\u0011H\u0016J\b\u0010\u001d\u001a\u00020\u001eH\u0016J\b\u0010\u001f\u001a\u00020\u0011H\u0002J\b\u0010 \u001a\u00020\u0011H\u0016J\b\u0010!\u001a\u00020\u0011H\u0016J\u0010\u0010\"\u001a\u00020\u00112\u0006\u0010#\u001a\u00020\u0015H\u0002J\b\u0010$\u001a\u00020%H\u0002J\u001a\u0010&\u001a\u00020\u00112\u0006\u0010'\u001a\u00020(2\b\b\u0002\u0010)\u001a\u00020*H\u0002J\u0010\u0010+\u001a\u00020\u00112\u0006\u0010,\u001a\u00020(H\u0002J\u000e\u0010-\u001a\b\u0012\u0004\u0012\u00020/0.H\u0002R\u001e\u0010\u0004\u001a\u00020\u00058\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001a\u0010\n\u001a\u00020\u000bX\u0084.¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000f¨\u00061"}, d2 = {"Lcom/disney/wdpro/park/tangram/CommonDynamicFragment;", "Lcom/disney/wdpro/tangram_ui/fragment/BaseDynamicFragment;", "<init>", "()V", "acpUtils", "Lcom/disney/wdpro/support/acp/ACPUtils;", "getAcpUtils", "()Lcom/disney/wdpro/support/acp/ACPUtils;", "setAcpUtils", "(Lcom/disney/wdpro/support/acp/ACPUtils;)V", "refreshLayout", "Lcom/disney/wdpro/support/widget/pull_to_refresh/view/PtrBaseContainer;", "getRefreshLayout", "()Lcom/disney/wdpro/support/widget/pull_to_refresh/view/PtrBaseContainer;", "setRefreshLayout", "(Lcom/disney/wdpro/support/widget/pull_to_refresh/view/PtrBaseContainer;)V", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "onViewCreated", "view", "initComponent", "getAnalyticsPageName", "", "refreshPage", "addObserver", "refreshPageAsync", "initPageView", "root", "getRefreshPtrHandler", "Lcom/disney/wdpro/support/widget/pull_to_refresh/handler/PtrHandler;", "changeRefreshStatus", "isRefreshing", "", "delay", "", "setDynamicErrorLayoutVisible", MapBundleKey.MapObjKey.OBJ_SL_VISI, "getDataObserver", "Landroidx/lifecycle/Observer;", "Lcom/disney/wdpro/tangram/config/viewModel/JobResult;", "Companion", "park-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public class CommonDynamicFragment extends BaseDynamicFragment {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    @Inject
    public ACPUtils acpUtils;
    protected PtrBaseContainer refreshLayout;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/park/tangram/CommonDynamicFragment$Companion;", "", "<init>", "()V", "newInstance", "Lcom/disney/wdpro/park/tangram/CommonDynamicFragment;", "pageCategory", "", "park-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final CommonDynamicFragment newInstance(String pageCategory) {
            Intrinsics.checkNotNullParameter(pageCategory, "pageCategory");
            CommonDynamicFragment commonDynamicFragment = new CommonDynamicFragment();
            commonDynamicFragment.setArguments(BundleKt.bundleOf(TuplesKt.to("pageCategory", pageCategory)));
            commonDynamicFragment.setEnableReRefresh(true);
            return commonDynamicFragment;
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

    private final void changeRefreshStatus(boolean isRefreshing, long delay) {
        if (getEnableReRefresh()) {
            getRefreshLayout().postDelayed(new Runnable() { // from class: com.disney.wdpro.park.tangram.CommonDynamicFragment$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    CommonDynamicFragment.changeRefreshStatus$lambda$2(this.f$0);
                }
            }, delay);
        }
    }

    static /* synthetic */ void changeRefreshStatus$default(CommonDynamicFragment commonDynamicFragment, boolean z, long j, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: changeRefreshStatus");
        }
        if ((i & 2) != 0) {
            j = 1000;
        }
        commonDynamicFragment.changeRefreshStatus(z, j);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void changeRefreshStatus$lambda$2(CommonDynamicFragment commonDynamicFragment) {
        commonDynamicFragment.getRefreshLayout().refreshComplete();
    }

    private final Observer getDataObserver() {
        return new Observer() { // from class: com.disney.wdpro.park.tangram.CommonDynamicFragment$$ExternalSyntheticLambda1
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                CommonDynamicFragment.getDataObserver$lambda$3(this.f$0, (JobResult) obj);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void getDataObserver$lambda$3(CommonDynamicFragment commonDynamicFragment, JobResult it) {
        Intrinsics.checkNotNullParameter(it, "it");
        int i = WhenMappings.$EnumSwitchMapping$0[it.getJobStatus().ordinal()];
        if (i == 1) {
            commonDynamicFragment.getTangramViewModel().jobFail();
            changeRefreshStatus$default(commonDynamicFragment, false, 0L, 2, null);
            commonDynamicFragment.refreshPage();
        } else {
            if (i != 2) {
                return;
            }
            commonDynamicFragment.getTangramViewModel().jobSuccess();
            changeRefreshStatus$default(commonDynamicFragment, false, 0L, 2, null);
            commonDynamicFragment.trackPageView();
            commonDynamicFragment.refreshPage();
        }
    }

    private final PtrHandler getRefreshPtrHandler() {
        return new PtrHandler() { // from class: com.disney.wdpro.park.tangram.CommonDynamicFragment.getRefreshPtrHandler.1
            @Override // com.disney.wdpro.support.widget.pull_to_refresh.handler.PtrHandler
            public boolean checkCanDoRefresh(PtrBaseContainer frame, View content, View header) {
                Intrinsics.checkNotNullParameter(frame, "frame");
                Intrinsics.checkNotNullParameter(content, "content");
                Intrinsics.checkNotNullParameter(header, "header");
                return PtrDefaultHandlerImpl.checkContentCanBePulledDown(frame, content, header);
            }

            @Override // com.disney.wdpro.support.widget.pull_to_refresh.handler.PtrHandler
            public void onRefreshBegin(PtrBaseContainer frame) {
                Intrinsics.checkNotNullParameter(frame, "frame");
                if (CommonDynamicFragment.this.getPageCategory().length() == 0) {
                    CommonDynamicFragment.changeRefreshStatus$default(CommonDynamicFragment.this, false, 0L, 2, null);
                } else {
                    CommonDynamicFragment.this.refreshPageAsync();
                }
            }
        };
    }

    private final void initPageView(View root) {
        setRecyclerView((RecyclerView) root.findViewById(R.id.recycler_view));
        setRefreshLayout((PtrBaseContainer) root.findViewById(R.id.refresh_layout));
        setDynamicErrorLayout((LinearLayoutCompat) root.findViewById(R.id.view_dynamic_error_layout));
        PtrMulanHeader ptrMulanHeader = new PtrMulanHeader(requireContext());
        getRefreshLayout().setEnabled(getEnableReRefresh());
        getRefreshLayout().setPtrHandler(getRefreshPtrHandler());
        getRefreshLayout().addPtrUIHandler(ptrMulanHeader);
        getRefreshLayout().setHeaderView(ptrMulanHeader);
    }

    private final void refreshPage() {
        if (getEngine().refreshCurrentPage(getPageCategory())) {
            setDynamicErrorLayoutVisible(false);
        } else {
            setDynamicErrorLayoutVisible(true);
        }
    }

    private final void setDynamicErrorLayoutVisible(boolean visible) {
        if (visible) {
            getDynamicErrorLayout().setVisibility(0);
            getRefreshLayout().setVisibility(8);
        } else {
            getDynamicErrorLayout().setVisibility(8);
            getRefreshLayout().setVisibility(0);
        }
    }

    @Override // com.disney.wdpro.tangram_ui.fragment.BaseDynamicFragment
    public void addObserver() {
        if (getPageCategory().length() == 0) {
            return;
        }
        getTangramViewModel().getJobResultLiveData(getPageCategory()).observe(getViewLifecycleOwner(), getDataObserver());
    }

    public final ACPUtils getAcpUtils() {
        ACPUtils aCPUtils = this.acpUtils;
        if (aCPUtils != null) {
            return aCPUtils;
        }
        Intrinsics.throwUninitializedPropertyAccessException("acpUtils");
        return null;
    }

    @Override // com.disney.wdpro.tangram_ui.fragment.BaseDynamicFragment, com.disney.wdpro.commons.BaseFragment
    public String getAnalyticsPageName() {
        return ParkLibAnalyticsConstants.VALUE_CONTENT_DYNAMIC_PAGE;
    }

    @Override // com.disney.wdpro.tangram_ui.fragment.BaseDynamicFragment, com.disney.wdpro.commons.BaseFragment, androidx.fragment.app.Fragment
    public /* bridge */ /* synthetic */ CreationExtras getDefaultViewModelCreationExtras() {
        return super.getDefaultViewModelCreationExtras();
    }

    protected final PtrBaseContainer getRefreshLayout() {
        PtrBaseContainer ptrBaseContainer = this.refreshLayout;
        if (ptrBaseContainer != null) {
            return ptrBaseContainer;
        }
        Intrinsics.throwUninitializedPropertyAccessException("refreshLayout");
        return null;
    }

    @Override // com.disney.wdpro.tangram_ui.fragment.BaseDynamicFragment
    public void initComponent() {
        super.initComponent();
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

    @Override // com.disney.wdpro.tangram_ui.fragment.BaseDynamicFragment, com.disney.wdpro.commons.BaseFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ComponentActivity activity = getActivity();
        Object application = activity != null ? activity.getApplication() : null;
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.disney.wdpro.park.ParkLibComponentProvider");
        ((ParkLibComponentProvider) application).getParkLibComponent().inject(this);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewInflate = inflater.inflate(R.layout.fragment_base_dynamic, container, false);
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
        GreyscaleModeSetting greyscaleModeSetting = getAcpUtils().getGreyscaleModeSetting();
        if (greyscaleModeSetting == null || !greyscaleModeSetting.globalShowGrey()) {
            return;
        }
        GreyscaleModeSetting greyscaleModeSetting2 = getAcpUtils().getGreyscaleModeSetting();
        List<String> pages = greyscaleModeSetting2 != null ? greyscaleModeSetting2.getPages() : null;
        if (pages != null) {
            Iterator<T> it = pages.iterator();
            while (it.hasNext()) {
                if (StringsKt.contains((CharSequence) getPageCategory(), (CharSequence) it.next(), false)) {
                    ViewExtensionKt.setViewGreyscaleMode(getView());
                    return;
                }
            }
        }
    }

    @Override // com.disney.wdpro.tangram_ui.fragment.BaseDynamicFragment
    public void refreshPageAsync() {
        changeRefreshStatus(true, 0L);
        super.refreshPageAsync();
    }

    public final void setAcpUtils(ACPUtils aCPUtils) {
        Intrinsics.checkNotNullParameter(aCPUtils, "<set-?>");
        this.acpUtils = aCPUtils;
    }

    protected final void setRefreshLayout(PtrBaseContainer ptrBaseContainer) {
        Intrinsics.checkNotNullParameter(ptrBaseContainer, "<set-?>");
        this.refreshLayout = ptrBaseContainer;
    }
}
