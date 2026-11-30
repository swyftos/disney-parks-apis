package com.disney.wdpro.myplanrevamp.fragments;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.activity.ComponentActivity;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelProviders;
import androidx.lifecycle.viewmodel.CreationExtras;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.LinearSmoothScroller;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.aligator.IntentNavigationEntry;
import com.disney.wdpro.commons.BaseFragment;
import com.disney.wdpro.commons.navigation.NavigationExecutor;
import com.disney.wdpro.facility.dao.ScheduleDAO;
import com.disney.wdpro.facilityui.activities.FinderDetailsActivity;
import com.disney.wdpro.facilityui.business.FacilityLocationRule;
import com.disney.wdpro.facilityui.model.FinderItem;
import com.disney.wdpro.myplanrevamp.MyPlanRevampNavigationEntriesProvider;
import com.disney.wdpro.myplanrevamp.activities.AddedSuccessOrFail;
import com.disney.wdpro.myplanrevamp.activities.MyPlanCalenderDismissCallback;
import com.disney.wdpro.myplanrevamp.adapters.AddMyPlanCategoryAdapter;
import com.disney.wdpro.myplanrevamp.adapters.AddMyPlanFacilityListAdapter;
import com.disney.wdpro.myplanrevamp.constants.MyPlanConstants;
import com.disney.wdpro.myplanrevamp.constants.ToastCopyCase;
import com.disney.wdpro.myplanrevamp.databinding.AddMyplanListLayoutBinding;
import com.disney.wdpro.myplanrevamp.decoration.MyPlanListItemDecoration;
import com.disney.wdpro.myplanrevamp.di.MyPlanRevampUIComponentProvider;
import com.disney.wdpro.myplanrevamp.model.AddInterestedFinderItemModel;
import com.disney.wdpro.myplanrevamp.model.GroupBean;
import com.disney.wdpro.myplanrevamp.model.NewPlanData;
import com.disney.wdpro.myplanrevamp.page_param.AddMyPlanListParam;
import com.disney.wdpro.myplanrevamp.tracking.MyPlanTrackingConstants;
import com.disney.wdpro.myplanrevamp.tracking.MyPlanTrackingHelper;
import com.disney.wdpro.myplanrevamp.utlis.ButtonClickCallBack;
import com.disney.wdpro.myplanrevamp.utlis.ErrorCodeCallBackUtils;
import com.disney.wdpro.myplanrevamp.utlis.ViewUtils;
import com.disney.wdpro.myplanrevamp.viewmodels.AddMyPlanListViewModel;
import com.disney.wdpro.myplanrevamp.viewmodels.MyPlanSearchViewModel;
import com.disney.wdpro.myplanrevamp.viewmodels.MyPlanSharedViewModel;
import com.disney.wdpro.profile_ui.ui.anim.SlidingFromRightAnimation;
import com.disney.wdpro.support.acp.ACPUtils;
import com.disney.wdpro.support.acp.model.AddListPageConfig;
import com.disney.wdpro.support.acp.model.CalendarPage;
import com.disney.wdpro.support.adapter.ViewBindingBaseAdapter;
import com.disney.wdpro.support.dialog.MulanBanner;
import com.disney.wdpro.support.exception.ExceptionHandler;
import com.google.android.material.textview.MaterialTextView;
import com.google.common.collect.ArrayListMultimap;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.sensorsdata.analytics.android.autotrack.aop.SensorsDataAutoTrackHelper;
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@NBSInstrumented
@Metadata(d1 = {"\u0000Ó\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001C\u0018\u0000 g2\u00020\u0001:\u0001gB\u001d\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\b\u0010F\u001a\u00020GH\u0016J\u0012\u0010H\u001a\u00020I2\b\u0010J\u001a\u0004\u0018\u00010KH\u0016J&\u0010L\u001a\u0004\u0018\u00010M2\u0006\u0010N\u001a\u00020O2\b\u0010P\u001a\u0004\u0018\u00010Q2\b\u0010J\u001a\u0004\u0018\u00010KH\u0016J\u001a\u0010R\u001a\u00020I2\u0006\u0010S\u001a\u00020M2\b\u0010J\u001a\u0004\u0018\u00010KH\u0016J\b\u0010T\u001a\u00020IH\u0002J\b\u0010U\u001a\u00020IH\u0002J\u0016\u0010V\u001a\u00020I2\f\u0010W\u001a\b\u0012\u0004\u0012\u00020Y0XH\u0002J\u0018\u0010Z\u001a\u00020I2\u0006\u0010[\u001a\u00020\\2\u0006\u0010]\u001a\u00020?H\u0002J\"\u0010^\u001a\u00020I2\u0006\u0010_\u001a\u00020`2\u0006\u0010a\u001a\u00020b2\b\u0010c\u001a\u0004\u0018\u00010GH\u0002J\"\u0010d\u001a\u00020e2\u0006\u0010_\u001a\u00020`2\u0006\u0010a\u001a\u00020b2\b\u0010c\u001a\u0004\u0018\u00010GH\u0002J\b\u0010f\u001a\u00020IH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010\b\u001a\u00020\t8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u001e\u0010\u000e\u001a\u00020\u000f8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u001e\u0010\u0014\u001a\u00020\u00158\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\u001e\u0010\u001a\u001a\u00020\u001b8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\u001e\u0010 \u001a\u00020!8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R\u001e\u0010&\u001a\u00020'8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R\u001e\u0010,\u001a\u00020-8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b.\u0010/\"\u0004\b0\u00101R\u000e\u00102\u001a\u000203X\u0082.¢\u0006\u0002\n\u0000R\u000e\u00104\u001a\u000205X\u0082.¢\u0006\u0002\n\u0000R\u000e\u00106\u001a\u000207X\u0082.¢\u0006\u0002\n\u0000R\u0010\u00108\u001a\u0004\u0018\u000109X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010:\u001a\u0004\u0018\u00010;X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010<\u001a\u0004\u0018\u00010=X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010>\u001a\u00020?8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b@\u0010AR\u0014\u0010B\u001a\u00020C8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bD\u0010E¨\u0006h"}, d2 = {"Lcom/disney/wdpro/myplanrevamp/fragments/AddMyPlanListFragment;", "Lcom/disney/wdpro/commons/BaseFragment;", "addMyPlanListParam", "Lcom/disney/wdpro/myplanrevamp/page_param/AddMyPlanListParam;", "calenderDismissCallback", "Lcom/disney/wdpro/myplanrevamp/activities/MyPlanCalenderDismissCallback;", "<init>", "(Lcom/disney/wdpro/myplanrevamp/page_param/AddMyPlanListParam;Lcom/disney/wdpro/myplanrevamp/activities/MyPlanCalenderDismissCallback;)V", "viewModelFactory", "Landroidx/lifecycle/ViewModelProvider$Factory;", "getViewModelFactory", "()Landroidx/lifecycle/ViewModelProvider$Factory;", "setViewModelFactory", "(Landroidx/lifecycle/ViewModelProvider$Factory;)V", "facilityLocationRule", "Lcom/disney/wdpro/facilityui/business/FacilityLocationRule;", "getFacilityLocationRule", "()Lcom/disney/wdpro/facilityui/business/FacilityLocationRule;", "setFacilityLocationRule", "(Lcom/disney/wdpro/facilityui/business/FacilityLocationRule;)V", "acpUtils", "Lcom/disney/wdpro/support/acp/ACPUtils;", "getAcpUtils", "()Lcom/disney/wdpro/support/acp/ACPUtils;", "setAcpUtils", "(Lcom/disney/wdpro/support/acp/ACPUtils;)V", "scheduleDAO", "Lcom/disney/wdpro/facility/dao/ScheduleDAO;", "getScheduleDAO", "()Lcom/disney/wdpro/facility/dao/ScheduleDAO;", "setScheduleDAO", "(Lcom/disney/wdpro/facility/dao/ScheduleDAO;)V", "sharedViewModel", "Lcom/disney/wdpro/myplanrevamp/viewmodels/MyPlanSharedViewModel;", "getSharedViewModel", "()Lcom/disney/wdpro/myplanrevamp/viewmodels/MyPlanSharedViewModel;", "setSharedViewModel", "(Lcom/disney/wdpro/myplanrevamp/viewmodels/MyPlanSharedViewModel;)V", "myPlanRevampNavigationEntriesProvider", "Lcom/disney/wdpro/myplanrevamp/MyPlanRevampNavigationEntriesProvider;", "getMyPlanRevampNavigationEntriesProvider", "()Lcom/disney/wdpro/myplanrevamp/MyPlanRevampNavigationEntriesProvider;", "setMyPlanRevampNavigationEntriesProvider", "(Lcom/disney/wdpro/myplanrevamp/MyPlanRevampNavigationEntriesProvider;)V", "myPlanTrackingHelper", "Lcom/disney/wdpro/myplanrevamp/tracking/MyPlanTrackingHelper;", "getMyPlanTrackingHelper", "()Lcom/disney/wdpro/myplanrevamp/tracking/MyPlanTrackingHelper;", "setMyPlanTrackingHelper", "(Lcom/disney/wdpro/myplanrevamp/tracking/MyPlanTrackingHelper;)V", "viewModel", "Lcom/disney/wdpro/myplanrevamp/viewmodels/AddMyPlanListViewModel;", "searchViewModel", "Lcom/disney/wdpro/myplanrevamp/viewmodels/MyPlanSearchViewModel;", "bindingView", "Lcom/disney/wdpro/myplanrevamp/databinding/AddMyplanListLayoutBinding;", "categoryAdapter", "Lcom/disney/wdpro/myplanrevamp/adapters/AddMyPlanCategoryAdapter;", "facilityListAdapter", "Lcom/disney/wdpro/myplanrevamp/adapters/AddMyPlanFacilityListAdapter;", "listItemDecoration", "Lcom/disney/wdpro/myplanrevamp/decoration/MyPlanListItemDecoration;", "maximumAddLimit", "", "getMaximumAddLimit", "()I", "smoothScroller", "com/disney/wdpro/myplanrevamp/fragments/AddMyPlanListFragment$smoothScroller$1", "getSmoothScroller", "()Lcom/disney/wdpro/myplanrevamp/fragments/AddMyPlanListFragment$smoothScroller$1;", "getAnalyticsPageName", "", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "onViewCreated", "view", "observeLiveData", "initView", "onRefreshInterestedList", "interestedFacilityList", "", "Lcom/disney/wdpro/myplanrevamp/model/AddInterestedFinderItemModel;", "setAddBtnStatus", "isEnabled", "", "addTotal", "navigatorToFinderDetailActivity", "context", "Landroid/content/Context;", "finderItem", "Lcom/disney/wdpro/facilityui/model/FinderItem;", "dummyType", "buildFinderDetailIntentNavigationEntry", "Lcom/disney/wdpro/aligator/IntentNavigationEntry;", "navigatorToMyPlanPage", "Companion", "shdr-myplan-revamp-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class AddMyPlanListFragment extends BaseFragment {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    @Inject
    public ACPUtils acpUtils;
    private final AddMyPlanListParam addMyPlanListParam;
    private AddMyplanListLayoutBinding bindingView;
    private final MyPlanCalenderDismissCallback calenderDismissCallback;
    private AddMyPlanCategoryAdapter categoryAdapter;
    private AddMyPlanFacilityListAdapter facilityListAdapter;

    @Inject
    public FacilityLocationRule facilityLocationRule;
    private MyPlanListItemDecoration listItemDecoration;

    @Inject
    public MyPlanRevampNavigationEntriesProvider myPlanRevampNavigationEntriesProvider;

    @Inject
    public MyPlanTrackingHelper myPlanTrackingHelper;

    @Inject
    public ScheduleDAO scheduleDAO;
    private MyPlanSearchViewModel searchViewModel;

    @Inject
    public MyPlanSharedViewModel sharedViewModel;
    private AddMyPlanListViewModel viewModel;

    @Inject
    public ViewModelProvider.Factory viewModelFactory;

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\t¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/myplanrevamp/fragments/AddMyPlanListFragment$Companion;", "", "<init>", "()V", "newInstance", "Lcom/disney/wdpro/myplanrevamp/fragments/AddMyPlanListFragment;", "addMyPlanListParam", "Lcom/disney/wdpro/myplanrevamp/page_param/AddMyPlanListParam;", "calenderDismissCallback", "Lcom/disney/wdpro/myplanrevamp/activities/MyPlanCalenderDismissCallback;", "shdr-myplan-revamp-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final synchronized AddMyPlanListFragment newInstance(AddMyPlanListParam addMyPlanListParam, MyPlanCalenderDismissCallback calenderDismissCallback) {
            Intrinsics.checkNotNullParameter(addMyPlanListParam, "addMyPlanListParam");
            return new AddMyPlanListFragment(addMyPlanListParam, calenderDismissCallback, null);
        }
    }

    private AddMyPlanListFragment(AddMyPlanListParam addMyPlanListParam, MyPlanCalenderDismissCallback myPlanCalenderDismissCallback) {
        this.addMyPlanListParam = addMyPlanListParam;
        this.calenderDismissCallback = myPlanCalenderDismissCallback;
    }

    /* synthetic */ AddMyPlanListFragment(AddMyPlanListParam addMyPlanListParam, MyPlanCalenderDismissCallback myPlanCalenderDismissCallback, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(addMyPlanListParam, (i & 2) != 0 ? null : myPlanCalenderDismissCallback);
    }

    public /* synthetic */ AddMyPlanListFragment(AddMyPlanListParam addMyPlanListParam, MyPlanCalenderDismissCallback myPlanCalenderDismissCallback, DefaultConstructorMarker defaultConstructorMarker) {
        this(addMyPlanListParam, myPlanCalenderDismissCallback);
    }

    private final IntentNavigationEntry buildFinderDetailIntentNavigationEntry(Context context, FinderItem finderItem, String dummyType) {
        IntentNavigationEntry intentNavigationEntryBuild = ((IntentNavigationEntry.Builder) new IntentNavigationEntry.Builder(FinderDetailsActivity.createDummyTypeIntentForFacility(context, finderItem, dummyType, null, null, false)).withAnimations(new SlidingFromRightAnimation())).build();
        Intrinsics.checkNotNullExpressionValue(intentNavigationEntryBuild, "build(...)");
        return intentNavigationEntryBuild;
    }

    private final int getMaximumAddLimit() {
        Integer itemCountLimit;
        AddListPageConfig addListPageConfig = getAcpUtils().getAddListPageConfig();
        if (addListPageConfig == null || (itemCountLimit = addListPageConfig.getItemCountLimit()) == null) {
            return 30;
        }
        return itemCountLimit.intValue();
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [com.disney.wdpro.myplanrevamp.fragments.AddMyPlanListFragment$smoothScroller$1] */
    private final AddMyPlanListFragment$smoothScroller$1 getSmoothScroller() {
        final Context context = getContext();
        return new LinearSmoothScroller(context) { // from class: com.disney.wdpro.myplanrevamp.fragments.AddMyPlanListFragment$smoothScroller$1
            @Override // androidx.recyclerview.widget.LinearSmoothScroller
            protected float calculateSpeedPerPixel(DisplayMetrics displayMetrics) {
                return 0.05f;
            }

            @Override // androidx.recyclerview.widget.LinearSmoothScroller
            protected int getVerticalSnapPreference() {
                return -1;
            }
        };
    }

    private final void initView() {
        String myPlanAddListPageName;
        AddMyplanListLayoutBinding addMyplanListLayoutBinding = this.bindingView;
        AddMyplanListLayoutBinding addMyplanListLayoutBinding2 = null;
        if (addMyplanListLayoutBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bindingView");
            addMyplanListLayoutBinding = null;
        }
        MaterialTextView materialTextView = addMyplanListLayoutBinding.titleBar.titleText;
        AddListPageConfig addListPageConfig = getAcpUtils().getAddListPageConfig();
        if (addListPageConfig == null || (myPlanAddListPageName = addListPageConfig.getMyPlanAddListPageName()) == null) {
            myPlanAddListPageName = "";
        }
        materialTextView.setText(myPlanAddListPageName);
        AddMyplanListLayoutBinding addMyplanListLayoutBinding3 = this.bindingView;
        if (addMyplanListLayoutBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bindingView");
            addMyplanListLayoutBinding3 = null;
        }
        addMyplanListLayoutBinding3.titleBar.backIv.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.myplanrevamp.fragments.AddMyPlanListFragment$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AddMyPlanListFragment.initView$lambda$14(this.f$0, view);
            }
        });
        AddMyplanListLayoutBinding addMyplanListLayoutBinding4 = this.bindingView;
        if (addMyplanListLayoutBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bindingView");
            addMyplanListLayoutBinding4 = null;
        }
        addMyplanListLayoutBinding4.titleBar.searchIv.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.myplanrevamp.fragments.AddMyPlanListFragment$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AddMyPlanListFragment.initView$lambda$15(this.f$0, view);
            }
        });
        AddMyplanListLayoutBinding addMyplanListLayoutBinding5 = this.bindingView;
        if (addMyplanListLayoutBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bindingView");
            addMyplanListLayoutBinding5 = null;
        }
        addMyplanListLayoutBinding5.loadFailedLayout.setRetryClickListener(new Function0() { // from class: com.disney.wdpro.myplanrevamp.fragments.AddMyPlanListFragment$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: invoke */
            public final Object mo3339invoke() {
                return AddMyPlanListFragment.initView$lambda$16(this.f$0);
            }
        });
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        this.categoryAdapter = new AddMyPlanCategoryAdapter(contextRequireContext, new ArrayList());
        AddMyplanListLayoutBinding addMyplanListLayoutBinding6 = this.bindingView;
        if (addMyplanListLayoutBinding6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bindingView");
            addMyplanListLayoutBinding6 = null;
        }
        addMyplanListLayoutBinding6.groupRecyclerView.setLayoutManager(new LinearLayoutManager(getContext(), 1, false));
        AddMyplanListLayoutBinding addMyplanListLayoutBinding7 = this.bindingView;
        if (addMyplanListLayoutBinding7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bindingView");
            addMyplanListLayoutBinding7 = null;
        }
        addMyplanListLayoutBinding7.groupRecyclerView.setAdapter(this.categoryAdapter);
        Context contextRequireContext2 = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext2, "requireContext(...)");
        this.facilityListAdapter = new AddMyPlanFacilityListAdapter(contextRequireContext2, getMaximumAddLimit(), getFacilityLocationRule(), new ArrayList());
        AddMyplanListLayoutBinding addMyplanListLayoutBinding8 = this.bindingView;
        if (addMyplanListLayoutBinding8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bindingView");
            addMyplanListLayoutBinding8 = null;
        }
        addMyplanListLayoutBinding8.facilityRecyclerView.setLayoutManager(new LinearLayoutManager(getContext(), 1, false));
        AddMyplanListLayoutBinding addMyplanListLayoutBinding9 = this.bindingView;
        if (addMyplanListLayoutBinding9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bindingView");
            addMyplanListLayoutBinding9 = null;
        }
        addMyplanListLayoutBinding9.facilityRecyclerView.setAdapter(this.facilityListAdapter);
        AddMyPlanCategoryAdapter addMyPlanCategoryAdapter = this.categoryAdapter;
        if (addMyPlanCategoryAdapter != null) {
            addMyPlanCategoryAdapter.setOnItemClickListener(new ViewBindingBaseAdapter.OnItemClickListener<GroupBean>() { // from class: com.disney.wdpro.myplanrevamp.fragments.AddMyPlanListFragment.initView.4
                @Override // com.disney.wdpro.support.adapter.ViewBindingBaseAdapter.OnItemClickListener
                public void onItemClick(GroupBean item, int position) {
                    Intrinsics.checkNotNullParameter(item, "item");
                    AddMyPlanListViewModel addMyPlanListViewModel = AddMyPlanListFragment.this.viewModel;
                    AddMyPlanListViewModel addMyPlanListViewModel2 = null;
                    if (addMyPlanListViewModel == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                        addMyPlanListViewModel = null;
                    }
                    addMyPlanListViewModel.setSelectedCategoryStatus(item);
                    AddMyPlanListViewModel addMyPlanListViewModel3 = AddMyPlanListFragment.this.viewModel;
                    if (addMyPlanListViewModel3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                        addMyPlanListViewModel3 = null;
                    }
                    addMyPlanListViewModel3.setGroupListScrollPosition(item);
                    AddMyPlanListViewModel addMyPlanListViewModel4 = AddMyPlanListFragment.this.viewModel;
                    if (addMyPlanListViewModel4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    } else {
                        addMyPlanListViewModel2 = addMyPlanListViewModel4;
                    }
                    addMyPlanListViewModel2.setFacilityListScrollPosition(item);
                    MyPlanTrackingHelper myPlanTrackingHelper = AddMyPlanListFragment.this.getMyPlanTrackingHelper();
                    String id = item.getId();
                    if (id == null) {
                        id = "";
                    }
                    MyPlanTrackingHelper.trackingAddWishItemClickEvent$default(myPlanTrackingHelper, MyPlanTrackingConstants.WISH_ITEM_PAGE_NAME, id, item.getId(), null, 8, null);
                }
            });
        }
        AddMyPlanFacilityListAdapter addMyPlanFacilityListAdapter = this.facilityListAdapter;
        if (addMyPlanFacilityListAdapter != null) {
            addMyPlanFacilityListAdapter.setOnCheckBoxListener(new AddMyPlanFacilityListAdapter.OnCheckBoxListener() { // from class: com.disney.wdpro.myplanrevamp.fragments.AddMyPlanListFragment.initView.5
                @Override // com.disney.wdpro.myplanrevamp.adapters.AddMyPlanFacilityListAdapter.OnCheckBoxListener
                public void onCheckItem(AddInterestedFinderItemModel item) {
                    Intrinsics.checkNotNullParameter(item, "item");
                    AddMyPlanListViewModel addMyPlanListViewModel = AddMyPlanListFragment.this.viewModel;
                    if (addMyPlanListViewModel == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                        addMyPlanListViewModel = null;
                    }
                    addMyPlanListViewModel.setSelectedInterestedFacility(item);
                }
            });
        }
        AddMyPlanFacilityListAdapter addMyPlanFacilityListAdapter2 = this.facilityListAdapter;
        if (addMyPlanFacilityListAdapter2 != null) {
            addMyPlanFacilityListAdapter2.setOnItemClickListener(new ViewBindingBaseAdapter.OnItemClickListener<AddInterestedFinderItemModel>() { // from class: com.disney.wdpro.myplanrevamp.fragments.AddMyPlanListFragment.initView.6
                @Override // com.disney.wdpro.support.adapter.ViewBindingBaseAdapter.OnItemClickListener
                public void onItemClick(AddInterestedFinderItemModel item, int position) {
                    Intrinsics.checkNotNullParameter(item, "item");
                    AddMyPlanListFragment addMyPlanListFragment = AddMyPlanListFragment.this;
                    Context contextRequireContext3 = addMyPlanListFragment.requireContext();
                    Intrinsics.checkNotNullExpressionValue(contextRequireContext3, "requireContext(...)");
                    addMyPlanListFragment.navigatorToFinderDetailActivity(contextRequireContext3, item.getFinderItem(), item.getFinderItem().getType().getType());
                }
            });
        }
        AddMyplanListLayoutBinding addMyplanListLayoutBinding10 = this.bindingView;
        if (addMyplanListLayoutBinding10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bindingView");
            addMyplanListLayoutBinding10 = null;
        }
        addMyplanListLayoutBinding10.addBtn.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.myplanrevamp.fragments.AddMyPlanListFragment$$ExternalSyntheticLambda3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AddMyPlanListFragment.initView$lambda$17(this.f$0, view);
            }
        });
        AddMyplanListLayoutBinding addMyplanListLayoutBinding11 = this.bindingView;
        if (addMyplanListLayoutBinding11 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bindingView");
            addMyplanListLayoutBinding11 = null;
        }
        RecyclerView.LayoutManager layoutManager = addMyplanListLayoutBinding11.facilityRecyclerView.getLayoutManager();
        Intrinsics.checkNotNull(layoutManager, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
        final LinearLayoutManager linearLayoutManager = (LinearLayoutManager) layoutManager;
        AddMyplanListLayoutBinding addMyplanListLayoutBinding12 = this.bindingView;
        if (addMyplanListLayoutBinding12 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bindingView");
        } else {
            addMyplanListLayoutBinding2 = addMyplanListLayoutBinding12;
        }
        addMyplanListLayoutBinding2.facilityRecyclerView.addOnScrollListener(new RecyclerView.OnScrollListener() { // from class: com.disney.wdpro.myplanrevamp.fragments.AddMyPlanListFragment.initView.8
            @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
            public void onScrollStateChanged(RecyclerView recyclerView, int newState) {
                Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
                super.onScrollStateChanged(recyclerView, newState);
                if (newState == 0) {
                    int iFindFirstVisibleItemPosition = linearLayoutManager.findFirstVisibleItemPosition();
                    AddMyPlanListViewModel addMyPlanListViewModel = this.viewModel;
                    if (addMyPlanListViewModel == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                        addMyPlanListViewModel = null;
                    }
                    addMyPlanListViewModel.updateFacilityListFirstVisibleItemPosition(iFindFirstVisibleItemPosition);
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SensorsDataInstrumented
    public static final void initView$lambda$14(AddMyPlanListFragment addMyPlanListFragment, View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        addMyPlanListFragment.requireActivity().finish();
        SensorsDataAutoTrackHelper.trackViewOnClick(view);
        NBSActionInstrumentation.onClickEventExit();
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SensorsDataInstrumented
    public static final void initView$lambda$15(AddMyPlanListFragment addMyPlanListFragment, View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        MyPlanSearchViewModel myPlanSearchViewModel = addMyPlanListFragment.searchViewModel;
        AddMyPlanListViewModel addMyPlanListViewModel = null;
        if (myPlanSearchViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("searchViewModel");
            myPlanSearchViewModel = null;
        }
        AddMyPlanListViewModel addMyPlanListViewModel2 = addMyPlanListFragment.viewModel;
        if (addMyPlanListViewModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
        } else {
            addMyPlanListViewModel = addMyPlanListViewModel2;
        }
        myPlanSearchViewModel.setShowSearchFragment(addMyPlanListViewModel.fetchCheckedFacilityIds(), addMyPlanListFragment.addMyPlanListParam.getAddedFacilityIds());
        MyPlanTrackingHelper.trackingAddWishItemClickEvent$default(addMyPlanListFragment.getMyPlanTrackingHelper(), MyPlanTrackingConstants.WISH_ITEM_PAGE_NAME, "search", null, null, 12, null);
        SensorsDataAutoTrackHelper.trackViewOnClick(view);
        NBSActionInstrumentation.onClickEventExit();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit initView$lambda$16(AddMyPlanListFragment addMyPlanListFragment) {
        AddMyPlanListViewModel addMyPlanListViewModel = addMyPlanListFragment.viewModel;
        if (addMyPlanListViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            addMyPlanListViewModel = null;
        }
        addMyPlanListViewModel.refreshData();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SensorsDataInstrumented
    public static final void initView$lambda$17(AddMyPlanListFragment addMyPlanListFragment, View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        AddMyPlanListViewModel addMyPlanListViewModel = addMyPlanListFragment.viewModel;
        if (addMyPlanListViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            addMyPlanListViewModel = null;
        }
        addMyPlanListViewModel.addButtonClickEvent();
        SensorsDataAutoTrackHelper.trackViewOnClick(view);
        NBSActionInstrumentation.onClickEventExit();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void navigatorToFinderDetailActivity(Context context, FinderItem finderItem, String dummyType) {
        ComponentActivity activity = getActivity();
        Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type com.disney.wdpro.commons.navigation.NavigationExecutor");
        ((NavigationExecutor) activity).navigate(null, buildFinderDetailIntentNavigationEntry(context, finderItem, dummyType));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void navigatorToMyPlanPage() {
        try {
            ComponentActivity activity = getActivity();
            Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type com.disney.wdpro.commons.navigation.NavigationExecutor");
            ((NavigationExecutor) activity).navigate(null, getMyPlanRevampNavigationEntriesProvider().getDeepLinkNavigationEntry(MyPlanConstants.MYPLAN_PAGE_DEEPLINK));
            requireActivity().finish();
        } catch (Exception e) {
            ExceptionHandler.normal(e).handleException();
        }
    }

    private final void observeLiveData() {
        MyPlanSearchViewModel myPlanSearchViewModel = this.searchViewModel;
        AddMyPlanListViewModel addMyPlanListViewModel = null;
        if (myPlanSearchViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("searchViewModel");
            myPlanSearchViewModel = null;
        }
        myPlanSearchViewModel.getUpdateAddListItemCheckedStatus().observe(getViewLifecycleOwner(), new AddMyPlanListFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.wdpro.myplanrevamp.fragments.AddMyPlanListFragment$$ExternalSyntheticLambda4
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return AddMyPlanListFragment.observeLiveData$lambda$0(this.f$0, (FinderItem) obj);
            }
        }));
        AddMyPlanListViewModel addMyPlanListViewModel2 = this.viewModel;
        if (addMyPlanListViewModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            addMyPlanListViewModel2 = null;
        }
        addMyPlanListViewModel2.getCategoryList().observe(getViewLifecycleOwner(), new AddMyPlanListFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.wdpro.myplanrevamp.fragments.AddMyPlanListFragment$$ExternalSyntheticLambda8
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return AddMyPlanListFragment.observeLiveData$lambda$1(this.f$0, (List) obj);
            }
        }));
        AddMyPlanListViewModel addMyPlanListViewModel3 = this.viewModel;
        if (addMyPlanListViewModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            addMyPlanListViewModel3 = null;
        }
        addMyPlanListViewModel3.getInterestedFacilityList().observe(getViewLifecycleOwner(), new AddMyPlanListFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.wdpro.myplanrevamp.fragments.AddMyPlanListFragment$$ExternalSyntheticLambda9
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return AddMyPlanListFragment.observeLiveData$lambda$2(this.f$0, (List) obj);
            }
        }));
        AddMyPlanListViewModel addMyPlanListViewModel4 = this.viewModel;
        if (addMyPlanListViewModel4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            addMyPlanListViewModel4 = null;
        }
        addMyPlanListViewModel4.getUpdateAddBtnStatus().observe(getViewLifecycleOwner(), new AddMyPlanListFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.wdpro.myplanrevamp.fragments.AddMyPlanListFragment$$ExternalSyntheticLambda10
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return AddMyPlanListFragment.observeLiveData$lambda$3(this.f$0, (Pair) obj);
            }
        }));
        AddMyPlanListViewModel addMyPlanListViewModel5 = this.viewModel;
        if (addMyPlanListViewModel5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            addMyPlanListViewModel5 = null;
        }
        addMyPlanListViewModel5.getFacilityFacets().observe(getViewLifecycleOwner(), new AddMyPlanListFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.wdpro.myplanrevamp.fragments.AddMyPlanListFragment$$ExternalSyntheticLambda11
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return AddMyPlanListFragment.observeLiveData$lambda$4(this.f$0, (ArrayListMultimap) obj);
            }
        }));
        AddMyPlanListViewModel addMyPlanListViewModel6 = this.viewModel;
        if (addMyPlanListViewModel6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            addMyPlanListViewModel6 = null;
        }
        addMyPlanListViewModel6.getGroupListScrollPosition().observe(getViewLifecycleOwner(), new AddMyPlanListFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.wdpro.myplanrevamp.fragments.AddMyPlanListFragment$$ExternalSyntheticLambda12
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return AddMyPlanListFragment.observeLiveData$lambda$5(this.f$0, (Integer) obj);
            }
        }));
        AddMyPlanListViewModel addMyPlanListViewModel7 = this.viewModel;
        if (addMyPlanListViewModel7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            addMyPlanListViewModel7 = null;
        }
        addMyPlanListViewModel7.getFacilityListScrollPosition().observe(getViewLifecycleOwner(), new AddMyPlanListFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.wdpro.myplanrevamp.fragments.AddMyPlanListFragment$$ExternalSyntheticLambda13
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return AddMyPlanListFragment.observeLiveData$lambda$7(this.f$0, (Integer) obj);
            }
        }));
        AddMyPlanListViewModel addMyPlanListViewModel8 = this.viewModel;
        if (addMyPlanListViewModel8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            addMyPlanListViewModel8 = null;
        }
        addMyPlanListViewModel8.getMaximumAddLimitToast().observe(getViewLifecycleOwner(), new AddMyPlanListFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.wdpro.myplanrevamp.fragments.AddMyPlanListFragment$$ExternalSyntheticLambda14
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return AddMyPlanListFragment.observeLiveData$lambda$8(this.f$0, (Unit) obj);
            }
        }));
        AddMyPlanListViewModel addMyPlanListViewModel9 = this.viewModel;
        if (addMyPlanListViewModel9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            addMyPlanListViewModel9 = null;
        }
        addMyPlanListViewModel9.getCreateMyPlanCallback().observe(getViewLifecycleOwner(), new AddMyPlanListFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.wdpro.myplanrevamp.fragments.AddMyPlanListFragment$$ExternalSyntheticLambda15
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return AddMyPlanListFragment.observeLiveData$lambda$9(this.f$0, (String) obj);
            }
        }));
        AddMyPlanListViewModel addMyPlanListViewModel10 = this.viewModel;
        if (addMyPlanListViewModel10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            addMyPlanListViewModel10 = null;
        }
        addMyPlanListViewModel10.getAddedMyPlanCallback().observe(getViewLifecycleOwner(), new AddMyPlanListFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.wdpro.myplanrevamp.fragments.AddMyPlanListFragment$$ExternalSyntheticLambda16
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return AddMyPlanListFragment.observeLiveData$lambda$10(this.f$0, (AddedSuccessOrFail) obj);
            }
        }));
        AddMyPlanListViewModel addMyPlanListViewModel11 = this.viewModel;
        if (addMyPlanListViewModel11 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            addMyPlanListViewModel11 = null;
        }
        addMyPlanListViewModel11.getShowDialog().observe(getViewLifecycleOwner(), new AddMyPlanListFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.wdpro.myplanrevamp.fragments.AddMyPlanListFragment$$ExternalSyntheticLambda5
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return AddMyPlanListFragment.observeLiveData$lambda$11(this.f$0, (Boolean) obj);
            }
        }));
        AddMyPlanListViewModel addMyPlanListViewModel12 = this.viewModel;
        if (addMyPlanListViewModel12 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
        } else {
            addMyPlanListViewModel = addMyPlanListViewModel12;
        }
        addMyPlanListViewModel.getShowToast().observe(getViewLifecycleOwner(), new AddMyPlanListFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.wdpro.myplanrevamp.fragments.AddMyPlanListFragment$$ExternalSyntheticLambda6
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return AddMyPlanListFragment.observeLiveData$lambda$12(this.f$0, (ToastCopyCase) obj);
            }
        }));
        getSharedViewModel().getShowLoadFailedView().observe(getViewLifecycleOwner(), new AddMyPlanListFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.wdpro.myplanrevamp.fragments.AddMyPlanListFragment$$ExternalSyntheticLambda7
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return AddMyPlanListFragment.observeLiveData$lambda$13(this.f$0, (Boolean) obj);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit observeLiveData$lambda$0(AddMyPlanListFragment addMyPlanListFragment, FinderItem finderItem) {
        AddMyPlanListViewModel addMyPlanListViewModel = addMyPlanListFragment.viewModel;
        if (addMyPlanListViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            addMyPlanListViewModel = null;
        }
        Intrinsics.checkNotNull(finderItem);
        addMyPlanListViewModel.updateAddListSelectedStatus(finderItem);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit observeLiveData$lambda$1(AddMyPlanListFragment addMyPlanListFragment, List list) {
        AddMyPlanCategoryAdapter addMyPlanCategoryAdapter = addMyPlanListFragment.categoryAdapter;
        if (addMyPlanCategoryAdapter != null) {
            Intrinsics.checkNotNull(list);
            addMyPlanCategoryAdapter.updateData(list);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit observeLiveData$lambda$10(AddMyPlanListFragment addMyPlanListFragment, AddedSuccessOrFail addedSuccessOrFail) {
        MyPlanCalenderDismissCallback myPlanCalenderDismissCallback = addMyPlanListFragment.calenderDismissCallback;
        if (myPlanCalenderDismissCallback != null) {
            Intrinsics.checkNotNull(addedSuccessOrFail);
            myPlanCalenderDismissCallback.addedCallback(addedSuccessOrFail);
        }
        addMyPlanListFragment.requireActivity().finish();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit observeLiveData$lambda$11(final AddMyPlanListFragment addMyPlanListFragment, Boolean bool) {
        if (!Intrinsics.areEqual(bool, Boolean.TRUE)) {
            return Unit.INSTANCE;
        }
        ErrorCodeCallBackUtils errorCodeCallBackUtils = ErrorCodeCallBackUtils.INSTANCE;
        Context contextRequireContext = addMyPlanListFragment.requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        errorCodeCallBackUtils.showDialogErrorCodeForPlanDateHasBeforeCurrentDay(contextRequireContext, addMyPlanListFragment.getAcpUtils(), new ButtonClickCallBack() { // from class: com.disney.wdpro.myplanrevamp.fragments.AddMyPlanListFragment$observeLiveData$11$1
            @Override // com.disney.wdpro.myplanrevamp.utlis.ButtonClickCallBack
            public void clickPositiveButton() {
                this.this$0.getSharedViewModel().getNewPlanData().setValue(new NewPlanData("", "", ""));
                this.this$0.navigatorToMyPlanPage();
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit observeLiveData$lambda$12(AddMyPlanListFragment addMyPlanListFragment, ToastCopyCase toastCopyCase) {
        if (toastCopyCase == null) {
            return Unit.INSTANCE;
        }
        ViewUtils viewUtils = ViewUtils.INSTANCE;
        FragmentActivity fragmentActivityRequireActivity = addMyPlanListFragment.requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        viewUtils.showToast(fragmentActivityRequireActivity, toastCopyCase);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit observeLiveData$lambda$13(AddMyPlanListFragment addMyPlanListFragment, Boolean bool) {
        AddMyplanListLayoutBinding addMyplanListLayoutBinding = addMyPlanListFragment.bindingView;
        if (addMyplanListLayoutBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bindingView");
            addMyplanListLayoutBinding = null;
        }
        addMyplanListLayoutBinding.loadFailedLayout.setVisibility(bool.booleanValue() ? 0 : 8);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit observeLiveData$lambda$2(AddMyPlanListFragment addMyPlanListFragment, List list) {
        Intrinsics.checkNotNull(list);
        addMyPlanListFragment.onRefreshInterestedList(list);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit observeLiveData$lambda$3(AddMyPlanListFragment addMyPlanListFragment, Pair pair) {
        boolean zBooleanValue = ((Boolean) pair.getFirst()).booleanValue();
        int iIntValue = ((Number) pair.getSecond()).intValue();
        int size = addMyPlanListFragment.addMyPlanListParam.getAddedFacilityIds().size();
        addMyPlanListFragment.setAddBtnStatus(zBooleanValue, iIntValue);
        AddMyPlanFacilityListAdapter addMyPlanFacilityListAdapter = addMyPlanListFragment.facilityListAdapter;
        if (addMyPlanFacilityListAdapter != null) {
            addMyPlanFacilityListAdapter.setCheckTotal(size + iIntValue);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit observeLiveData$lambda$4(AddMyPlanListFragment addMyPlanListFragment, ArrayListMultimap arrayListMultimap) {
        AddMyPlanFacilityListAdapter addMyPlanFacilityListAdapter = addMyPlanListFragment.facilityListAdapter;
        if (addMyPlanFacilityListAdapter != null) {
            Intrinsics.checkNotNull(arrayListMultimap);
            addMyPlanFacilityListAdapter.setFacets(arrayListMultimap);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit observeLiveData$lambda$5(AddMyPlanListFragment addMyPlanListFragment, Integer num) {
        AddMyplanListLayoutBinding addMyplanListLayoutBinding = addMyPlanListFragment.bindingView;
        if (addMyplanListLayoutBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bindingView");
            addMyplanListLayoutBinding = null;
        }
        RecyclerView.LayoutManager layoutManager = addMyplanListLayoutBinding.groupRecyclerView.getLayoutManager();
        Intrinsics.checkNotNull(layoutManager, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
        Intrinsics.checkNotNull(num);
        ((LinearLayoutManager) layoutManager).scrollToPosition(num.intValue());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit observeLiveData$lambda$7(AddMyPlanListFragment addMyPlanListFragment, Integer num) {
        AddMyplanListLayoutBinding addMyplanListLayoutBinding = addMyPlanListFragment.bindingView;
        if (addMyplanListLayoutBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bindingView");
            addMyplanListLayoutBinding = null;
        }
        RecyclerView.LayoutManager layoutManager = addMyplanListLayoutBinding.facilityRecyclerView.getLayoutManager();
        Intrinsics.checkNotNull(layoutManager, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
        AddMyPlanListFragment$smoothScroller$1 smoothScroller = addMyPlanListFragment.getSmoothScroller();
        smoothScroller.setTargetPosition(num.intValue());
        ((LinearLayoutManager) layoutManager).startSmoothScroll(smoothScroller);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit observeLiveData$lambda$8(AddMyPlanListFragment addMyPlanListFragment, Unit unit) {
        String addLimitToast;
        ViewUtils viewUtils = ViewUtils.INSTANCE;
        FragmentActivity fragmentActivityRequireActivity = addMyPlanListFragment.requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        AddListPageConfig addListPageConfig = addMyPlanListFragment.getAcpUtils().getAddListPageConfig();
        if (addListPageConfig == null || (addLimitToast = addListPageConfig.getAddLimitToast()) == null) {
            addLimitToast = "";
        }
        ViewUtils.showToast$default(viewUtils, fragmentActivityRequireActivity, addLimitToast, MulanBanner.BannerType.ERROR, false, 8, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit observeLiveData$lambda$9(AddMyPlanListFragment addMyPlanListFragment, String str) {
        String createPlanFailedToast;
        if (TextUtils.isEmpty(str)) {
            ViewUtils viewUtils = ViewUtils.INSTANCE;
            FragmentActivity fragmentActivityRequireActivity = addMyPlanListFragment.requireActivity();
            Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
            CalendarPage calendarPage = addMyPlanListFragment.getAcpUtils().getCalendarPage();
            if (calendarPage == null || (createPlanFailedToast = calendarPage.getCreatePlanFailedToast()) == null) {
                createPlanFailedToast = "";
            }
            ViewUtils.showToast$default(viewUtils, fragmentActivityRequireActivity, createPlanFailedToast, MulanBanner.BannerType.ERROR, false, 8, null);
        } else {
            addMyPlanListFragment.requireActivity().finish();
            MyPlanCalenderDismissCallback myPlanCalenderDismissCallback = addMyPlanListFragment.calenderDismissCallback;
            if (myPlanCalenderDismissCallback != null) {
                myPlanCalenderDismissCallback.dismiss();
            }
            addMyPlanListFragment.getSharedViewModel().getNewPlanData().setValue(new NewPlanData(str, addMyPlanListFragment.addMyPlanListParam.getPlanDate(), MyPlanConstants.SHOW_SUCCESS_TOAST));
        }
        return Unit.INSTANCE;
    }

    private final void onRefreshInterestedList(List<AddInterestedFinderItemModel> interestedFacilityList) {
        MyPlanListItemDecoration myPlanListItemDecoration = this.listItemDecoration;
        AddMyplanListLayoutBinding addMyplanListLayoutBinding = null;
        if (myPlanListItemDecoration != null) {
            AddMyplanListLayoutBinding addMyplanListLayoutBinding2 = this.bindingView;
            if (addMyplanListLayoutBinding2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bindingView");
                addMyplanListLayoutBinding2 = null;
            }
            addMyplanListLayoutBinding2.facilityRecyclerView.removeItemDecoration(myPlanListItemDecoration);
        }
        MyPlanListItemDecoration myPlanListItemDecorationCreate = new MyPlanListItemDecoration.Builder(getContext()).create(interestedFacilityList);
        this.listItemDecoration = myPlanListItemDecorationCreate;
        if (myPlanListItemDecorationCreate != null) {
            AddMyplanListLayoutBinding addMyplanListLayoutBinding3 = this.bindingView;
            if (addMyplanListLayoutBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bindingView");
            } else {
                addMyplanListLayoutBinding = addMyplanListLayoutBinding3;
            }
            addMyplanListLayoutBinding.facilityRecyclerView.addItemDecoration(myPlanListItemDecorationCreate);
            AddMyPlanFacilityListAdapter addMyPlanFacilityListAdapter = this.facilityListAdapter;
            if (addMyPlanFacilityListAdapter != null) {
                addMyPlanFacilityListAdapter.updateData(interestedFacilityList);
            }
        }
    }

    private final void setAddBtnStatus(boolean isEnabled, int addTotal) {
        String addBtnCopy;
        String str;
        AddListPageConfig addListPageConfig = getAcpUtils().getAddListPageConfig();
        if (addListPageConfig == null || (addBtnCopy = addListPageConfig.getAddBtnCopy()) == null) {
            addBtnCopy = "";
        }
        if (isEnabled) {
            if (Intrinsics.areEqual(Locale.getDefault().getLanguage(), "zh")) {
                str = "（" + addTotal + "）";
            } else {
                str = "(" + addTotal + ")";
            }
            addBtnCopy = addBtnCopy + str;
        }
        AddMyplanListLayoutBinding addMyplanListLayoutBinding = this.bindingView;
        AddMyplanListLayoutBinding addMyplanListLayoutBinding2 = null;
        if (addMyplanListLayoutBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bindingView");
            addMyplanListLayoutBinding = null;
        }
        addMyplanListLayoutBinding.addBtn.setText(addBtnCopy);
        AddMyplanListLayoutBinding addMyplanListLayoutBinding3 = this.bindingView;
        if (addMyplanListLayoutBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bindingView");
        } else {
            addMyplanListLayoutBinding2 = addMyplanListLayoutBinding3;
        }
        addMyplanListLayoutBinding2.addBtn.setEnabled(isEnabled);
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

    public final FacilityLocationRule getFacilityLocationRule() {
        FacilityLocationRule facilityLocationRule = this.facilityLocationRule;
        if (facilityLocationRule != null) {
            return facilityLocationRule;
        }
        Intrinsics.throwUninitializedPropertyAccessException("facilityLocationRule");
        return null;
    }

    public final MyPlanRevampNavigationEntriesProvider getMyPlanRevampNavigationEntriesProvider() {
        MyPlanRevampNavigationEntriesProvider myPlanRevampNavigationEntriesProvider = this.myPlanRevampNavigationEntriesProvider;
        if (myPlanRevampNavigationEntriesProvider != null) {
            return myPlanRevampNavigationEntriesProvider;
        }
        Intrinsics.throwUninitializedPropertyAccessException("myPlanRevampNavigationEntriesProvider");
        return null;
    }

    public final MyPlanTrackingHelper getMyPlanTrackingHelper() {
        MyPlanTrackingHelper myPlanTrackingHelper = this.myPlanTrackingHelper;
        if (myPlanTrackingHelper != null) {
            return myPlanTrackingHelper;
        }
        Intrinsics.throwUninitializedPropertyAccessException("myPlanTrackingHelper");
        return null;
    }

    public final ScheduleDAO getScheduleDAO() {
        ScheduleDAO scheduleDAO = this.scheduleDAO;
        if (scheduleDAO != null) {
            return scheduleDAO;
        }
        Intrinsics.throwUninitializedPropertyAccessException("scheduleDAO");
        return null;
    }

    public final MyPlanSharedViewModel getSharedViewModel() {
        MyPlanSharedViewModel myPlanSharedViewModel = this.sharedViewModel;
        if (myPlanSharedViewModel != null) {
            return myPlanSharedViewModel;
        }
        Intrinsics.throwUninitializedPropertyAccessException("sharedViewModel");
        return null;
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
        AddMyPlanListViewModel addMyPlanListViewModel = null;
        Object application = activity != null ? activity.getApplication() : null;
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.disney.wdpro.myplanrevamp.di.MyPlanRevampUIComponentProvider");
        ((MyPlanRevampUIComponentProvider) application).getMyPlanRevampUIComponent().inject(this);
        this.viewModel = (AddMyPlanListViewModel) ViewModelProviders.of(requireActivity(), getViewModelFactory()).get(AddMyPlanListViewModel.class);
        this.searchViewModel = (MyPlanSearchViewModel) ViewModelProviders.of(requireActivity(), getViewModelFactory()).get(MyPlanSearchViewModel.class);
        AddMyPlanListViewModel addMyPlanListViewModel2 = this.viewModel;
        if (addMyPlanListViewModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            addMyPlanListViewModel2 = null;
        }
        addMyPlanListViewModel2.initAddMyPlanListParam(this.addMyPlanListParam);
        Lifecycle lifecycle = getLifecycle();
        AddMyPlanListViewModel addMyPlanListViewModel3 = this.viewModel;
        if (addMyPlanListViewModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
        } else {
            addMyPlanListViewModel = addMyPlanListViewModel3;
        }
        lifecycle.addObserver(addMyPlanListViewModel);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        AddMyplanListLayoutBinding addMyplanListLayoutBindingInflate = AddMyplanListLayoutBinding.inflate(inflater, container, false);
        this.bindingView = addMyplanListLayoutBindingInflate;
        if (addMyplanListLayoutBindingInflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bindingView");
            addMyplanListLayoutBindingInflate = null;
        }
        ConstraintLayout root = addMyplanListLayoutBindingInflate.getRoot();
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
        observeLiveData();
        getMyPlanTrackingHelper().trackingPageViewEvent("page_view", MyPlanTrackingConstants.WISH_ITEM_PAGE_NAME);
    }

    public final void setAcpUtils(ACPUtils aCPUtils) {
        Intrinsics.checkNotNullParameter(aCPUtils, "<set-?>");
        this.acpUtils = aCPUtils;
    }

    public final void setFacilityLocationRule(FacilityLocationRule facilityLocationRule) {
        Intrinsics.checkNotNullParameter(facilityLocationRule, "<set-?>");
        this.facilityLocationRule = facilityLocationRule;
    }

    public final void setMyPlanRevampNavigationEntriesProvider(MyPlanRevampNavigationEntriesProvider myPlanRevampNavigationEntriesProvider) {
        Intrinsics.checkNotNullParameter(myPlanRevampNavigationEntriesProvider, "<set-?>");
        this.myPlanRevampNavigationEntriesProvider = myPlanRevampNavigationEntriesProvider;
    }

    public final void setMyPlanTrackingHelper(MyPlanTrackingHelper myPlanTrackingHelper) {
        Intrinsics.checkNotNullParameter(myPlanTrackingHelper, "<set-?>");
        this.myPlanTrackingHelper = myPlanTrackingHelper;
    }

    public final void setScheduleDAO(ScheduleDAO scheduleDAO) {
        Intrinsics.checkNotNullParameter(scheduleDAO, "<set-?>");
        this.scheduleDAO = scheduleDAO;
    }

    public final void setSharedViewModel(MyPlanSharedViewModel myPlanSharedViewModel) {
        Intrinsics.checkNotNullParameter(myPlanSharedViewModel, "<set-?>");
        this.sharedViewModel = myPlanSharedViewModel;
    }

    public final void setViewModelFactory(ViewModelProvider.Factory factory) {
        Intrinsics.checkNotNullParameter(factory, "<set-?>");
        this.viewModelFactory = factory;
    }
}
