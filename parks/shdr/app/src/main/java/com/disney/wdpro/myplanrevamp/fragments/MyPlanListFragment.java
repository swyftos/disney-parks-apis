package com.disney.wdpro.myplanrevamp.fragments;

import android.content.Context;
import android.graphics.Canvas;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.activity.ComponentActivity;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelProviders;
import androidx.lifecycle.viewmodel.CreationExtras;
import androidx.recyclerview.widget.DefaultItemAnimator;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.ItemTouchHelper;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.BaseFragment;
import com.disney.wdpro.myplanrevamp.R;
import com.disney.wdpro.myplanrevamp.adapters.BaseItemHolder;
import com.disney.wdpro.myplanrevamp.adapters.MyPlanMapListAdapter;
import com.disney.wdpro.myplanrevamp.databinding.MyplanListFramentLayoutBinding;
import com.disney.wdpro.myplanrevamp.di.MyPlanRevampUIComponentProvider;
import com.disney.wdpro.myplanrevamp.utlis.ParkHoursUtils;
import com.disney.wdpro.myplanrevamp.viewmodels.MyPlanMapListViewModel;
import com.disney.wdpro.support.acp.ACPUtils;
import com.disney.wdpro.support.acp.model.FinderConfiguration;
import com.disney.wdpro.support.acp.model.MyPlanListPage;
import com.disney.wdpro.support.views.SlideRecyclerView;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@NBSInstrumented
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\u0018\u0000 )2\u00020\u0001:\u0001)B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bH\u0016J$\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001f2\b\u0010 \u001a\u0004\u0018\u00010!2\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bH\u0016J\u001a\u0010\"\u001a\u00020\u00192\u0006\u0010#\u001a\u00020\u001d2\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bH\u0016J\b\u0010$\u001a\u00020%H\u0016J\b\u0010&\u001a\u00020\u0019H\u0002J\b\u0010'\u001a\u00020\u0019H\u0002J\b\u0010(\u001a\u00020\u0019H\u0002R\u001e\u0010\u0004\u001a\u00020\u00058\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001e\u0010\n\u001a\u00020\u000b8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u000e\u0010\u0010\u001a\u00020\u0011X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u0017X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006*"}, d2 = {"Lcom/disney/wdpro/myplanrevamp/fragments/MyPlanListFragment;", "Lcom/disney/wdpro/commons/BaseFragment;", "<init>", "()V", "viewModelFactory", "Landroidx/lifecycle/ViewModelProvider$Factory;", "getViewModelFactory", "()Landroidx/lifecycle/ViewModelProvider$Factory;", "setViewModelFactory", "(Landroidx/lifecycle/ViewModelProvider$Factory;)V", "acpUtils", "Lcom/disney/wdpro/support/acp/ACPUtils;", "getAcpUtils", "()Lcom/disney/wdpro/support/acp/ACPUtils;", "setAcpUtils", "(Lcom/disney/wdpro/support/acp/ACPUtils;)V", "binding", "Lcom/disney/wdpro/myplanrevamp/databinding/MyplanListFramentLayoutBinding;", "mapListViewModel", "Lcom/disney/wdpro/myplanrevamp/viewmodels/MyPlanMapListViewModel;", "myPlanMapListAdapter", "Lcom/disney/wdpro/myplanrevamp/adapters/MyPlanMapListAdapter;", "itemTouchHelper", "Landroidx/recyclerview/widget/ItemTouchHelper;", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "onViewCreated", "view", "getAnalyticsPageName", "", "observeLiveData", "initView", "initItemTouchHelper", "Companion", "shdr-myplan-revamp-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class MyPlanListFragment extends BaseFragment {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    @Inject
    public ACPUtils acpUtils;
    private MyplanListFramentLayoutBinding binding;
    private ItemTouchHelper itemTouchHelper;
    private MyPlanMapListViewModel mapListViewModel;
    private MyPlanMapListAdapter myPlanMapListAdapter;

    @Inject
    public ViewModelProvider.Factory viewModelFactory;

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0004\u001a\u00020\u0005¨\u0006\u0006"}, d2 = {"Lcom/disney/wdpro/myplanrevamp/fragments/MyPlanListFragment$Companion;", "", "<init>", "()V", "newInstance", "Lcom/disney/wdpro/myplanrevamp/fragments/MyPlanListFragment;", "shdr-myplan-revamp-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final synchronized MyPlanListFragment newInstance() {
            return new MyPlanListFragment(null);
        }
    }

    private MyPlanListFragment() {
    }

    public /* synthetic */ MyPlanListFragment(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private final void initItemTouchHelper() {
        ItemTouchHelper itemTouchHelper = new ItemTouchHelper(new ItemTouchHelper.SimpleCallback() { // from class: com.disney.wdpro.myplanrevamp.fragments.MyPlanListFragment.initItemTouchHelper.1
            private RecyclerView.ViewHolder dragViewHolder;
            private boolean isDragging;
            private float originalHeight;
            private float originalWidth;
            private int startPosition;

            {
                super(3, 0);
                this.startPosition = -1;
            }

            @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
            public void clearView(RecyclerView recyclerView, RecyclerView.ViewHolder viewHolder) {
                Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
                Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
                super.clearView(recyclerView, viewHolder);
                viewHolder.itemView.setScaleX(1.0f);
                viewHolder.itemView.setScaleY(1.0f);
                this.isDragging = false;
                int adapterPosition = viewHolder.getAdapterPosition();
                MyPlanMapListViewModel myPlanMapListViewModel = MyPlanListFragment.this.mapListViewModel;
                MyPlanMapListAdapter myPlanMapListAdapter = null;
                if (myPlanMapListViewModel == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mapListViewModel");
                    myPlanMapListViewModel = null;
                }
                myPlanMapListViewModel.moveItemDone(this.startPosition, adapterPosition);
                MyPlanMapListAdapter myPlanMapListAdapter2 = MyPlanListFragment.this.myPlanMapListAdapter;
                if (myPlanMapListAdapter2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("myPlanMapListAdapter");
                } else {
                    myPlanMapListAdapter = myPlanMapListAdapter2;
                }
                myPlanMapListAdapter.notifyDataSetChanged();
                this.startPosition = -1;
            }

            @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
            public boolean isLongPressDragEnabled() {
                return false;
            }

            @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
            public void onChildDraw(Canvas c, RecyclerView recyclerView, RecyclerView.ViewHolder viewHolder, float dX, float dY, int actionState, boolean isCurrentlyActive) {
                Intrinsics.checkNotNullParameter(c, "c");
                Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
                Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
                if (actionState == 2) {
                    View itemView = viewHolder.itemView;
                    Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
                    if (!this.isDragging) {
                        this.originalWidth = itemView.getWidth();
                        this.originalHeight = itemView.getHeight();
                        this.isDragging = true;
                    }
                    itemView.setScaleX(0.9f);
                    itemView.setScaleY(0.9f);
                }
                super.onChildDraw(c, recyclerView, viewHolder, dX, dY, actionState, isCurrentlyActive);
            }

            @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
            public boolean onMove(RecyclerView recyclerView, RecyclerView.ViewHolder viewHolder, RecyclerView.ViewHolder target) {
                Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
                Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
                Intrinsics.checkNotNullParameter(target, "target");
                int adapterPosition = viewHolder.getAdapterPosition();
                int adapterPosition2 = target.getAdapterPosition();
                if (this.startPosition == -1) {
                    this.startPosition = viewHolder.getAdapterPosition();
                }
                MyPlanMapListAdapter myPlanMapListAdapter = MyPlanListFragment.this.myPlanMapListAdapter;
                MyPlanMapListAdapter myPlanMapListAdapter2 = null;
                if (myPlanMapListAdapter == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("myPlanMapListAdapter");
                    myPlanMapListAdapter = null;
                }
                if (adapterPosition >= myPlanMapListAdapter.getItemCount() - 1) {
                    return false;
                }
                MyPlanMapListAdapter myPlanMapListAdapter3 = MyPlanListFragment.this.myPlanMapListAdapter;
                if (myPlanMapListAdapter3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("myPlanMapListAdapter");
                    myPlanMapListAdapter3 = null;
                }
                if (adapterPosition2 >= myPlanMapListAdapter3.getItemCount() - 1) {
                    return false;
                }
                MyPlanMapListAdapter myPlanMapListAdapter4 = MyPlanListFragment.this.myPlanMapListAdapter;
                if (myPlanMapListAdapter4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("myPlanMapListAdapter");
                } else {
                    myPlanMapListAdapter2 = myPlanMapListAdapter4;
                }
                myPlanMapListAdapter2.moveItem(adapterPosition, adapterPosition2);
                return true;
            }

            @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
            public void onSelectedChanged(RecyclerView.ViewHolder viewHolder, int actionState) {
                BaseItemHolder baseItemHolder;
                super.onSelectedChanged(viewHolder, actionState);
                if (viewHolder != null) {
                    this.dragViewHolder = viewHolder;
                }
                if (this.startPosition == -1) {
                    Integer numValueOf = viewHolder != null ? Integer.valueOf(viewHolder.getAdapterPosition()) : null;
                    Intrinsics.checkNotNull(numValueOf);
                    this.startPosition = numValueOf.intValue();
                }
                if (actionState == 0) {
                    RecyclerView.ViewHolder viewHolder2 = this.dragViewHolder;
                    baseItemHolder = viewHolder2 instanceof BaseItemHolder ? (BaseItemHolder) viewHolder2 : null;
                    if (baseItemHolder != null) {
                        baseItemHolder.showSortViews();
                        return;
                    }
                    return;
                }
                if (actionState != 2) {
                    return;
                }
                baseItemHolder = viewHolder instanceof BaseItemHolder ? (BaseItemHolder) viewHolder : null;
                if (baseItemHolder != null) {
                    baseItemHolder.hideSortViews();
                }
            }

            @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
            public void onSwiped(RecyclerView.ViewHolder viewHolder, int direction) {
                Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
            }
        });
        this.itemTouchHelper = itemTouchHelper;
        MyplanListFramentLayoutBinding myplanListFramentLayoutBinding = this.binding;
        if (myplanListFramentLayoutBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            myplanListFramentLayoutBinding = null;
        }
        itemTouchHelper.attachToRecyclerView(myplanListFramentLayoutBinding.recyclerView);
    }

    private final void initView() {
        String openPark;
        String mapListDragHintText;
        ParkHoursUtils parkHoursUtils = ParkHoursUtils.INSTANCE;
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        String openParkHourTime = parkHoursUtils.getOpenParkHourTime(contextRequireContext);
        MyplanListFramentLayoutBinding myplanListFramentLayoutBinding = this.binding;
        MyplanListFramentLayoutBinding myplanListFramentLayoutBinding2 = null;
        if (myplanListFramentLayoutBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            myplanListFramentLayoutBinding = null;
        }
        TextView textView = myplanListFramentLayoutBinding.openHourTv;
        if (openParkHourTime.length() == 0) {
            openParkHourTime = requireContext().getString(R.string.default_park_hours_display);
            Intrinsics.checkNotNullExpressionValue(openParkHourTime, "getString(...)");
        }
        textView.setText(openParkHourTime);
        MyplanListFramentLayoutBinding myplanListFramentLayoutBinding3 = this.binding;
        if (myplanListFramentLayoutBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            myplanListFramentLayoutBinding3 = null;
        }
        TextView textView2 = myplanListFramentLayoutBinding3.parkTv;
        MyPlanListPage myPlanListPage = getAcpUtils().getMyPlanListPage();
        String str = "";
        if (myPlanListPage == null || (openPark = myPlanListPage.getOpenPark()) == null) {
            openPark = "";
        }
        textView2.setText(openPark);
        MyplanListFramentLayoutBinding myplanListFramentLayoutBinding4 = this.binding;
        if (myplanListFramentLayoutBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            myplanListFramentLayoutBinding4 = null;
        }
        TextView textView3 = myplanListFramentLayoutBinding4.hintTv;
        FinderConfiguration finderConfiguration = getAcpUtils().getFinderConfiguration();
        if (finderConfiguration != null && (mapListDragHintText = finderConfiguration.getMapListDragHintText()) != null) {
            str = mapListDragHintText;
        }
        textView3.setText(str);
        Context contextRequireContext2 = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext2, "requireContext(...)");
        this.myPlanMapListAdapter = new MyPlanMapListAdapter(contextRequireContext2, getAcpUtils(), new Function1() { // from class: com.disney.wdpro.myplanrevamp.fragments.MyPlanListFragment$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return MyPlanListFragment.initView$lambda$2(this.f$0, (RecyclerView.ViewHolder) obj);
            }
        });
        MyplanListFramentLayoutBinding myplanListFramentLayoutBinding5 = this.binding;
        if (myplanListFramentLayoutBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            myplanListFramentLayoutBinding5 = null;
        }
        myplanListFramentLayoutBinding5.recyclerView.setLayoutManager(new GridLayoutManager(getContext(), 1));
        MyplanListFramentLayoutBinding myplanListFramentLayoutBinding6 = this.binding;
        if (myplanListFramentLayoutBinding6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            myplanListFramentLayoutBinding6 = null;
        }
        SlideRecyclerView slideRecyclerView = myplanListFramentLayoutBinding6.recyclerView;
        MyPlanMapListAdapter myPlanMapListAdapter = this.myPlanMapListAdapter;
        if (myPlanMapListAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("myPlanMapListAdapter");
            myPlanMapListAdapter = null;
        }
        slideRecyclerView.setAdapter(myPlanMapListAdapter);
        MyplanListFramentLayoutBinding myplanListFramentLayoutBinding7 = this.binding;
        if (myplanListFramentLayoutBinding7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            myplanListFramentLayoutBinding7 = null;
        }
        myplanListFramentLayoutBinding7.recyclerView.setItemAnimator(new DefaultItemAnimator());
        MyplanListFramentLayoutBinding myplanListFramentLayoutBinding8 = this.binding;
        if (myplanListFramentLayoutBinding8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            myplanListFramentLayoutBinding2 = myplanListFramentLayoutBinding8;
        }
        myplanListFramentLayoutBinding2.recyclerView.setEnableSlide(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit initView$lambda$2(MyPlanListFragment myPlanListFragment, RecyclerView.ViewHolder viewHolder) {
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        ItemTouchHelper itemTouchHelper = myPlanListFragment.itemTouchHelper;
        if (itemTouchHelper != null) {
            itemTouchHelper.startDrag(viewHolder);
        }
        return Unit.INSTANCE;
    }

    private final void observeLiveData() {
        MyPlanMapListViewModel myPlanMapListViewModel = this.mapListViewModel;
        if (myPlanMapListViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mapListViewModel");
            myPlanMapListViewModel = null;
        }
        myPlanMapListViewModel.getPlanItemList().observe(getViewLifecycleOwner(), new MyPlanListFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.wdpro.myplanrevamp.fragments.MyPlanListFragment$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return MyPlanListFragment.observeLiveData$lambda$0(this.f$0, (List) obj);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit observeLiveData$lambda$0(MyPlanListFragment myPlanListFragment, List list) {
        MyPlanMapListAdapter myPlanMapListAdapter = myPlanListFragment.myPlanMapListAdapter;
        if (myPlanMapListAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("myPlanMapListAdapter");
            myPlanMapListAdapter = null;
        }
        myPlanMapListAdapter.updateData(list);
        return Unit.INSTANCE;
    }

    public final ACPUtils getAcpUtils() {
        ACPUtils aCPUtils = this.acpUtils;
        if (aCPUtils != null) {
            return aCPUtils;
        }
        Intrinsics.throwUninitializedPropertyAccessException("acpUtils");
        return null;
    }

    @Override // com.disney.wdpro.commons.BaseFragment
    public String getAnalyticsPageName() {
        return "";
    }

    @Override // com.disney.wdpro.commons.BaseFragment, androidx.fragment.app.Fragment
    public /* bridge */ /* synthetic */ CreationExtras getDefaultViewModelCreationExtras() {
        return super.getDefaultViewModelCreationExtras();
    }

    public final ViewModelProvider.Factory getViewModelFactory() {
        ViewModelProvider.Factory factory = this.viewModelFactory;
        if (factory != null) {
            return factory;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModelFactory");
        return null;
    }

    @Override // com.disney.wdpro.commons.BaseFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ComponentActivity activity = getActivity();
        Object application = activity != null ? activity.getApplication() : null;
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.disney.wdpro.myplanrevamp.di.MyPlanRevampUIComponentProvider");
        ((MyPlanRevampUIComponentProvider) application).getMyPlanRevampUIComponent().inject(this);
        this.mapListViewModel = (MyPlanMapListViewModel) ViewModelProviders.of(requireActivity(), getViewModelFactory()).get(MyPlanMapListViewModel.class);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        MyplanListFramentLayoutBinding myplanListFramentLayoutBindingInflate = MyplanListFramentLayoutBinding.inflate(inflater, container, false);
        this.binding = myplanListFramentLayoutBindingInflate;
        if (myplanListFramentLayoutBindingInflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            myplanListFramentLayoutBindingInflate = null;
        }
        ConstraintLayout root = myplanListFramentLayoutBindingInflate.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        NBSFragmentSession.fragmentOnCreateViewEnd(this);
        return root;
    }

    @Override // com.disney.wdpro.commons.BaseFragment, androidx.fragment.app.Fragment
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

    @Override // com.disney.wdpro.commons.BaseFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        initView();
        initItemTouchHelper();
        observeLiveData();
    }

    public final void setAcpUtils(ACPUtils aCPUtils) {
        Intrinsics.checkNotNullParameter(aCPUtils, "<set-?>");
        this.acpUtils = aCPUtils;
    }

    public final void setViewModelFactory(ViewModelProvider.Factory factory) {
        Intrinsics.checkNotNullParameter(factory, "<set-?>");
        this.viewModelFactory = factory;
    }
}
