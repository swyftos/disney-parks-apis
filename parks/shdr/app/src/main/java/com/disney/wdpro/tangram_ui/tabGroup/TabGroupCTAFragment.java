package com.disney.wdpro.tangram_ui.tabGroup;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.view.ViewGroupKt;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.viewmodel.CreationExtras;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.tangram.config.model.BaseData;
import com.disney.wdpro.tangram.core.service.ServiceManager;
import com.disney.wdpro.tangram.support.ClickEventsSupport;
import com.disney.wdpro.tangram.support.TrackEventsSupport;
import com.disney.wdpro.tangram_ui.R;
import com.networkbench.agent.impl.fragmentadapt.FragmentTrackHelper;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@NBSInstrumented
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \u00152\u00020\u0001:\u0001\u0015B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J&\u0010\r\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014H\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/tangram_ui/tabGroup/TabGroupCTAFragment;", "Landroidx/fragment/app/Fragment;", "<init>", "()V", "tabGroupRecycleView", "Landroidx/recyclerview/widget/RecyclerView;", "tabGroupRecycleAdapter", "Lcom/disney/wdpro/tangram_ui/tabGroup/TabGroupCTAAdapter;", "ctaModelList", "", "Lcom/disney/wdpro/tangram/config/model/BaseData;", "serviceManager", "Lcom/disney/wdpro/tangram/core/service/ServiceManager;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "Companion", "tangram-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class TabGroupCTAFragment extends Fragment {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private List<BaseData> ctaModelList;
    private ServiceManager serviceManager;
    private TabGroupCTAAdapter tabGroupRecycleAdapter;
    private RecyclerView tabGroupRecycleView;

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J \u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/tangram_ui/tabGroup/TabGroupCTAFragment$Companion;", "", "<init>", "()V", "newInstance", "Lcom/disney/wdpro/tangram_ui/tabGroup/TabGroupCTAFragment;", "serviceManager", "Lcom/disney/wdpro/tangram/core/service/ServiceManager;", "models", "", "Lcom/disney/wdpro/tangram/config/model/BaseData;", "tangram-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final TabGroupCTAFragment newInstance(ServiceManager serviceManager, List<BaseData> models) {
            TabGroupCTAFragment tabGroupCTAFragment = new TabGroupCTAFragment();
            tabGroupCTAFragment.serviceManager = serviceManager;
            tabGroupCTAFragment.ctaModelList = models;
            return tabGroupCTAFragment;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public /* bridge */ /* synthetic */ CreationExtras getDefaultViewModelCreationExtras() {
        return super.getDefaultViewModelCreationExtras();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewInflate = inflater.inflate(R.layout.view_tab_group_cta_fragment, container, false);
        this.tabGroupRecycleView = (RecyclerView) viewInflate.findViewById(R.id.tabGroupRecycleView);
        TabGroupCTAAdapter tabGroupCTAAdapter = new TabGroupCTAAdapter();
        this.tabGroupRecycleAdapter = tabGroupCTAAdapter;
        tabGroupCTAAdapter.setModels(this.ctaModelList);
        TabGroupCTAAdapter tabGroupCTAAdapter2 = this.tabGroupRecycleAdapter;
        if (tabGroupCTAAdapter2 != null) {
            tabGroupCTAAdapter2.setOnItemClickListener(new TabGroupCTAAdapter.TabGroupCTAItemClickListener() { // from class: com.disney.wdpro.tangram_ui.tabGroup.TabGroupCTAFragment.onCreateView.1
                @Override // com.disney.wdpro.tangram_ui.tabGroup.TabGroupCTAAdapter.TabGroupCTAItemClickListener
                public void itemOnClick(int position, BaseData baseData) {
                    ServiceManager serviceManager = TabGroupCTAFragment.this.serviceManager;
                    RecyclerView recyclerView = null;
                    TrackEventsSupport trackEventsSupport = serviceManager != null ? (TrackEventsSupport) serviceManager.getService(TrackEventsSupport.class) : null;
                    ServiceManager serviceManager2 = TabGroupCTAFragment.this.serviceManager;
                    ClickEventsSupport clickEventsSupport = serviceManager2 != null ? (ClickEventsSupport) serviceManager2.getService(ClickEventsSupport.class) : null;
                    if (trackEventsSupport != null) {
                        RecyclerView recyclerView2 = TabGroupCTAFragment.this.tabGroupRecycleView;
                        if (recyclerView2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("tabGroupRecycleView");
                            recyclerView2 = null;
                        }
                        trackEventsSupport.onTracking(ViewGroupKt.get(recyclerView2, position), baseData, TrackEventsSupport.TrackType.ACTION);
                    }
                    if (clickEventsSupport != null) {
                        RecyclerView recyclerView3 = TabGroupCTAFragment.this.tabGroupRecycleView;
                        if (recyclerView3 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("tabGroupRecycleView");
                        } else {
                            recyclerView = recyclerView3;
                        }
                        clickEventsSupport.onClicking(ViewGroupKt.get(recyclerView, position), baseData, R.id.tabGroupRecycleView);
                    }
                }
            });
        }
        RecyclerView recyclerView = this.tabGroupRecycleView;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tabGroupRecycleView");
            recyclerView = null;
        }
        recyclerView.setAdapter(this.tabGroupRecycleAdapter);
        NBSFragmentSession.fragmentOnCreateViewEnd(this);
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    @NBSInstrumented
    public void onHiddenChanged(boolean z) {
        super.onHiddenChanged(z);
        FragmentTrackHelper.trackOnHiddenChanged(this, z);
    }

    @Override // androidx.fragment.app.Fragment
    @NBSInstrumented
    public void onPause() {
        super.onPause();
        FragmentTrackHelper.trackFragmentPause(this);
    }

    @Override // androidx.fragment.app.Fragment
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

    @Override // androidx.fragment.app.Fragment
    @NBSInstrumented
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        FragmentTrackHelper.onFragmentViewCreated(this, view, bundle);
    }

    @Override // androidx.fragment.app.Fragment
    @NBSInstrumented
    public void setUserVisibleHint(boolean z) {
        super.setUserVisibleHint(z);
        FragmentTrackHelper.trackFragmentSetUserVisibleHint(this, z);
    }
}
