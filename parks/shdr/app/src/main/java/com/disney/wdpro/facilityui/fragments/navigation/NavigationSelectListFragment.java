package com.disney.wdpro.facilityui.fragments.navigation;

import android.content.Context;
import android.graphics.Rect;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.activity.ComponentActivity;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelProviders;
import androidx.lifecycle.viewmodel.CreationExtras;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.BaseFragment;
import com.disney.wdpro.facilityui.FacilityUIComponentProvider;
import com.disney.wdpro.facilityui.R;
import com.disney.wdpro.facilityui.adapters.NavigationAdapter;
import com.disney.wdpro.facilityui.adapters.NavigationSelectListAdapter;
import com.disney.wdpro.facilityui.analytics.FinderAnalyticsConstants;
import com.disney.wdpro.facilityui.analytics.FinderNaviAnalyticsTracker;
import com.disney.wdpro.facilityui.databinding.FragmentNavigationSelectListBinding;
import com.disney.wdpro.facilityui.databinding.ViewNavigationNoDataErrorLayoutBinding;
import com.disney.wdpro.facilityui.databinding.ViewNavigationSelectTitleLayoutBinding;
import com.disney.wdpro.facilityui.model.NavigationRecycleViewData;
import com.disney.wdpro.facilityui.model.NavigationRecycleViewDataKt;
import com.disney.wdpro.facilityui.util.FinderUtils;
import com.disney.wdpro.facilityui.util.NavigationSelectTypeEnum;
import com.disney.wdpro.facilityui.viewmodels.NavigationInputState;
import com.disney.wdpro.facilityui.viewmodels.NavigationPage;
import com.disney.wdpro.facilityui.viewmodels.NavigationViewModel;
import com.disney.wdpro.support.views.WrapContentLinearLayoutManager;
import com.google.android.material.textview.MaterialTextView;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.sensorsdata.analytics.android.autotrack.aop.SensorsDataAutoTrackHelper;
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import org.bouncycastle.crypto.params.Ed448PrivateKeyParameters;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@NBSInstrumented
@Metadata(d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 42\u00020\u0001:\u00014B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001dH\u0016J\u0010\u0010\u001e\u001a\u00020\u001b2\u0006\u0010\u001f\u001a\u00020 H\u0016J&\u0010!\u001a\u0004\u0018\u00010\"2\u0006\u0010#\u001a\u00020$2\b\u0010%\u001a\u0004\u0018\u00010&2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001dH\u0016J\u001a\u0010'\u001a\u00020\u001b2\u0006\u0010(\u001a\u00020\"2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001dH\u0016J\b\u0010)\u001a\u00020\u001bH\u0016J\b\u0010*\u001a\u00020+H\u0016J\b\u0010,\u001a\u00020\u001bH\u0002J\b\u0010-\u001a\u00020\u001bH\u0002J\b\u0010.\u001a\u00020\u001bH\u0002J\b\u0010/\u001a\u00020\u001bH\u0002J\u0016\u00100\u001a\u00020\u001b2\f\u00101\u001a\b\u0012\u0004\u0012\u00020302H\u0002R\u001e\u0010\u0004\u001a\u00020\u00058\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001e\u0010\n\u001a\u00020\u000b8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u000e\u0010\u0010\u001a\u00020\u0011X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0017X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0019X\u0082.¢\u0006\u0002\n\u0000¨\u00065"}, d2 = {"Lcom/disney/wdpro/facilityui/fragments/navigation/NavigationSelectListFragment;", "Lcom/disney/wdpro/commons/BaseFragment;", "<init>", "()V", "viewModelFactory", "Landroidx/lifecycle/ViewModelProvider$Factory;", "getViewModelFactory", "()Landroidx/lifecycle/ViewModelProvider$Factory;", "setViewModelFactory", "(Landroidx/lifecycle/ViewModelProvider$Factory;)V", "naviAnalyticsTracker", "Lcom/disney/wdpro/facilityui/analytics/FinderNaviAnalyticsTracker;", "getNaviAnalyticsTracker", "()Lcom/disney/wdpro/facilityui/analytics/FinderNaviAnalyticsTracker;", "setNaviAnalyticsTracker", "(Lcom/disney/wdpro/facilityui/analytics/FinderNaviAnalyticsTracker;)V", "recycleViewAdapter", "Lcom/disney/wdpro/facilityui/adapters/NavigationAdapter;", "navigationViewModel", "Lcom/disney/wdpro/facilityui/viewmodels/NavigationViewModel;", "viewBinding", "Lcom/disney/wdpro/facilityui/databinding/FragmentNavigationSelectListBinding;", "navigationSelectTitleLayoutBinding", "Lcom/disney/wdpro/facilityui/databinding/ViewNavigationSelectTitleLayoutBinding;", "navigationNoDataErrorLayoutBinding", "Lcom/disney/wdpro/facilityui/databinding/ViewNavigationNoDataErrorLayoutBinding;", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "onAttach", "context", "Landroid/content/Context;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "onViewCreated", "view", "onResume", "getAnalyticsPageName", "", "initUIComponents", "initView", "initNoDataLayout", "initOnClick", "initRecyclerView", "data", "", "Lcom/disney/wdpro/facilityui/model/NavigationRecycleViewData;", "Companion", "facility-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class NavigationSelectListFragment extends BaseFragment {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    @Inject
    public FinderNaviAnalyticsTracker naviAnalyticsTracker;
    private ViewNavigationNoDataErrorLayoutBinding navigationNoDataErrorLayoutBinding;
    private ViewNavigationSelectTitleLayoutBinding navigationSelectTitleLayoutBinding;
    private NavigationViewModel navigationViewModel;
    private NavigationAdapter recycleViewAdapter;
    private FragmentNavigationSelectListBinding viewBinding;

    @Inject
    public ViewModelProvider.Factory viewModelFactory;

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0004\u001a\u00020\u0005¨\u0006\u0006"}, d2 = {"Lcom/disney/wdpro/facilityui/fragments/navigation/NavigationSelectListFragment$Companion;", "", "<init>", "()V", "newInstance", "Lcom/disney/wdpro/facilityui/fragments/navigation/NavigationSelectListFragment;", "facility-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final NavigationSelectListFragment newInstance() {
            return new NavigationSelectListFragment();
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.facilityui.fragments.navigation.NavigationSelectListFragment$initView$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.facilityui.fragments.navigation.NavigationSelectListFragment$initView$1", f = "NavigationSelectListFragment.kt", l = {Ed448PrivateKeyParameters.SIGNATURE_SIZE}, m = "invokeSuspend")
    static final class AnonymousClass1 extends SuspendLambda implements Function2 {
        int label;

        AnonymousClass1(Continuation continuation) {
            super(2, continuation);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void invokeSuspend$lambda$0(NavigationSelectListFragment navigationSelectListFragment, List list) {
            List list2 = list;
            if (list2 == null || list2.isEmpty()) {
                navigationSelectListFragment.initNoDataLayout();
            } else {
                navigationSelectListFragment.initRecyclerView(list);
            }
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return NavigationSelectListFragment.this.new AnonymousClass1(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                if (DelayKt.delay(200L, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            NavigationViewModel navigationViewModel = NavigationSelectListFragment.this.navigationViewModel;
            NavigationViewModel navigationViewModel2 = null;
            if (navigationViewModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("navigationViewModel");
                navigationViewModel = null;
            }
            LiveData recycleViewData = navigationViewModel.getRecycleViewData();
            LifecycleOwner viewLifecycleOwner = NavigationSelectListFragment.this.getViewLifecycleOwner();
            final NavigationSelectListFragment navigationSelectListFragment = NavigationSelectListFragment.this;
            recycleViewData.observe(viewLifecycleOwner, new Observer() { // from class: com.disney.wdpro.facilityui.fragments.navigation.NavigationSelectListFragment$initView$1$$ExternalSyntheticLambda0
                @Override // androidx.lifecycle.Observer
                public final void onChanged(Object obj2) {
                    NavigationSelectListFragment.AnonymousClass1.invokeSuspend$lambda$0(navigationSelectListFragment, (List) obj2);
                }
            });
            FinderNaviAnalyticsTracker naviAnalyticsTracker = NavigationSelectListFragment.this.getNaviAnalyticsTracker();
            NavigationViewModel navigationViewModel3 = NavigationSelectListFragment.this.navigationViewModel;
            if (navigationViewModel3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("navigationViewModel");
                navigationViewModel3 = null;
            }
            String currentKeyword = navigationViewModel3.getCurrentKeyword();
            NavigationViewModel navigationViewModel4 = NavigationSelectListFragment.this.navigationViewModel;
            if (navigationViewModel4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("navigationViewModel");
            } else {
                navigationViewModel2 = navigationViewModel4;
            }
            List list = (List) navigationViewModel2.getRecycleViewData().getValue();
            naviAnalyticsTracker.trackMapRouteSearchResult(currentKeyword, list != null ? list.size() : 0);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void initNoDataLayout() {
        NavigationViewModel navigationViewModel = this.navigationViewModel;
        FragmentNavigationSelectListBinding fragmentNavigationSelectListBinding = null;
        if (navigationViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("navigationViewModel");
            navigationViewModel = null;
        }
        String currentKeyword = navigationViewModel.getCurrentKeyword();
        String string = getResources().getString(R.string.navigation_location_can_not_find, currentKeyword);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(string);
        int iIndexOf$default = StringsKt.indexOf$default((CharSequence) string, currentKeyword, 0, true, 2, (Object) null);
        spannableStringBuilder.setSpan(new ForegroundColorSpan(getResources().getColor(R.color.navigation_blue_color)), iIndexOf$default, currentKeyword.length() + iIndexOf$default, 18);
        ViewNavigationNoDataErrorLayoutBinding viewNavigationNoDataErrorLayoutBinding = this.navigationNoDataErrorLayoutBinding;
        if (viewNavigationNoDataErrorLayoutBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("navigationNoDataErrorLayoutBinding");
            viewNavigationNoDataErrorLayoutBinding = null;
        }
        viewNavigationNoDataErrorLayoutBinding.locationErrorText.setText(spannableStringBuilder);
        ViewNavigationSelectTitleLayoutBinding viewNavigationSelectTitleLayoutBinding = this.navigationSelectTitleLayoutBinding;
        if (viewNavigationSelectTitleLayoutBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("navigationSelectTitleLayoutBinding");
            viewNavigationSelectTitleLayoutBinding = null;
        }
        viewNavigationSelectTitleLayoutBinding.selectTitle.setText(getString(R.string.navigation_select_list_not_result));
        FragmentNavigationSelectListBinding fragmentNavigationSelectListBinding2 = this.viewBinding;
        if (fragmentNavigationSelectListBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
            fragmentNavigationSelectListBinding2 = null;
        }
        fragmentNavigationSelectListBinding2.noDataErrorLayout.getRoot().setVisibility(0);
        FragmentNavigationSelectListBinding fragmentNavigationSelectListBinding3 = this.viewBinding;
        if (fragmentNavigationSelectListBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
        } else {
            fragmentNavigationSelectListBinding = fragmentNavigationSelectListBinding3;
        }
        fragmentNavigationSelectListBinding.selectListRecycleView.setVisibility(4);
    }

    private final void initOnClick() {
        ViewNavigationSelectTitleLayoutBinding viewNavigationSelectTitleLayoutBinding = this.navigationSelectTitleLayoutBinding;
        ViewNavigationNoDataErrorLayoutBinding viewNavigationNoDataErrorLayoutBinding = null;
        if (viewNavigationSelectTitleLayoutBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("navigationSelectTitleLayoutBinding");
            viewNavigationSelectTitleLayoutBinding = null;
        }
        viewNavigationSelectTitleLayoutBinding.selectCloseBtn.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.facilityui.fragments.navigation.NavigationSelectListFragment$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                NavigationSelectListFragment.initOnClick$lambda$0(this.f$0, view);
            }
        });
        ViewNavigationNoDataErrorLayoutBinding viewNavigationNoDataErrorLayoutBinding2 = this.navigationNoDataErrorLayoutBinding;
        if (viewNavigationNoDataErrorLayoutBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("navigationNoDataErrorLayoutBinding");
        } else {
            viewNavigationNoDataErrorLayoutBinding = viewNavigationNoDataErrorLayoutBinding2;
        }
        viewNavigationNoDataErrorLayoutBinding.selectRetry.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.facilityui.fragments.navigation.NavigationSelectListFragment$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                NavigationSelectListFragment.initOnClick$lambda$1(this.f$0, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SensorsDataInstrumented
    public static final void initOnClick$lambda$0(NavigationSelectListFragment navigationSelectListFragment, View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        NavigationViewModel navigationViewModel = navigationSelectListFragment.navigationViewModel;
        if (navigationViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("navigationViewModel");
            navigationViewModel = null;
        }
        navigationViewModel.navigateTo(NavigationPage.Select);
        SensorsDataAutoTrackHelper.trackViewOnClick(view);
        NBSActionInstrumentation.onClickEventExit();
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SensorsDataInstrumented
    public static final void initOnClick$lambda$1(NavigationSelectListFragment navigationSelectListFragment, View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        NavigationViewModel navigationViewModel = navigationSelectListFragment.navigationViewModel;
        if (navigationViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("navigationViewModel");
            navigationViewModel = null;
        }
        navigationViewModel.navigateTo(NavigationPage.Select);
        SensorsDataAutoTrackHelper.trackViewOnClick(view);
        NBSActionInstrumentation.onClickEventExit();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void initRecyclerView(final List<? extends NavigationRecycleViewData> data) {
        NavigationViewModel navigationViewModel = this.navigationViewModel;
        FragmentNavigationSelectListBinding fragmentNavigationSelectListBinding = null;
        if (navigationViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("navigationViewModel");
            navigationViewModel = null;
        }
        this.recycleViewAdapter = new NavigationSelectListAdapter(navigationViewModel, new Function1() { // from class: com.disney.wdpro.facilityui.fragments.navigation.NavigationSelectListFragment$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return NavigationSelectListFragment.initRecyclerView$lambda$3(this.f$0, (NavigationRecycleViewData) obj);
            }
        }, null, 4, null);
        RecyclerView.ItemDecoration itemDecoration = new RecyclerView.ItemDecoration() { // from class: com.disney.wdpro.facilityui.fragments.navigation.NavigationSelectListFragment$initRecyclerView$itemDecoration$1
            @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
            public void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.State state) {
                Intrinsics.checkNotNullParameter(outRect, "outRect");
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(parent, "parent");
                Intrinsics.checkNotNullParameter(state, "state");
                super.getItemOffsets(outRect, view, parent, state);
                Object tag = view.getTag(R.id.navigation_list_item_tag);
                Intrinsics.checkNotNull(tag, "null cannot be cast to non-null type kotlin.Int");
                int iIntValue = ((Integer) tag).intValue();
                if (iIntValue == 0) {
                    FinderUtils finderUtils = FinderUtils.INSTANCE;
                    Context contextRequireContext = this.this$0.requireContext();
                    Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
                    outRect.top = finderUtils.dipToPx(contextRequireContext, 6.0f);
                    return;
                }
                if (iIntValue == data.size() - 1) {
                    FinderUtils finderUtils2 = FinderUtils.INSTANCE;
                    Context contextRequireContext2 = this.this$0.requireContext();
                    Intrinsics.checkNotNullExpressionValue(contextRequireContext2, "requireContext(...)");
                    outRect.bottom = finderUtils2.dipToPx(contextRequireContext2, 6.0f);
                }
            }
        };
        FragmentNavigationSelectListBinding fragmentNavigationSelectListBinding2 = this.viewBinding;
        if (fragmentNavigationSelectListBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
            fragmentNavigationSelectListBinding2 = null;
        }
        fragmentNavigationSelectListBinding2.selectListRecycleView.setLayoutManager(new WrapContentLinearLayoutManager(requireContext()));
        FragmentNavigationSelectListBinding fragmentNavigationSelectListBinding3 = this.viewBinding;
        if (fragmentNavigationSelectListBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
            fragmentNavigationSelectListBinding3 = null;
        }
        fragmentNavigationSelectListBinding3.selectListRecycleView.addItemDecoration(itemDecoration);
        FragmentNavigationSelectListBinding fragmentNavigationSelectListBinding4 = this.viewBinding;
        if (fragmentNavigationSelectListBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
            fragmentNavigationSelectListBinding4 = null;
        }
        RecyclerView recyclerView = fragmentNavigationSelectListBinding4.selectListRecycleView;
        NavigationAdapter navigationAdapter = this.recycleViewAdapter;
        if (navigationAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recycleViewAdapter");
            navigationAdapter = null;
        }
        recyclerView.setAdapter(navigationAdapter);
        NavigationAdapter navigationAdapter2 = this.recycleViewAdapter;
        if (navigationAdapter2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recycleViewAdapter");
            navigationAdapter2 = null;
        }
        navigationAdapter2.submitList(data, new Runnable() { // from class: com.disney.wdpro.facilityui.fragments.navigation.NavigationSelectListFragment$$ExternalSyntheticLambda3
            @Override // java.lang.Runnable
            public final void run() {
                NavigationSelectListFragment.initRecyclerView$lambda$4(this.f$0);
            }
        });
        FragmentNavigationSelectListBinding fragmentNavigationSelectListBinding5 = this.viewBinding;
        if (fragmentNavigationSelectListBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
            fragmentNavigationSelectListBinding5 = null;
        }
        fragmentNavigationSelectListBinding5.selectListRecycleView.setVisibility(0);
        FragmentNavigationSelectListBinding fragmentNavigationSelectListBinding6 = this.viewBinding;
        if (fragmentNavigationSelectListBinding6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
        } else {
            fragmentNavigationSelectListBinding = fragmentNavigationSelectListBinding6;
        }
        fragmentNavigationSelectListBinding.noDataErrorLayout.getRoot().setVisibility(4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit initRecyclerView$lambda$3(NavigationSelectListFragment navigationSelectListFragment, NavigationRecycleViewData it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if ((it instanceof NavigationRecycleViewData.MyLocationData) && !((NavigationRecycleViewData.MyLocationData) it).isInPark()) {
            return Unit.INSTANCE;
        }
        NavigationSelectBean navigationSelectBean = NavigationRecycleViewDataKt.toNavigationSelectBean(it);
        NavigationViewModel navigationViewModel = navigationSelectListFragment.navigationViewModel;
        NavigationViewModel navigationViewModel2 = null;
        if (navigationViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("navigationViewModel");
            navigationViewModel = null;
        }
        Object value = navigationViewModel.getInputState().getValue();
        Intrinsics.checkNotNull(value);
        NavigationInputState navigationInputState = (NavigationInputState) value;
        NavigationViewModel navigationViewModel3 = navigationSelectListFragment.navigationViewModel;
        if (navigationViewModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("navigationViewModel");
            navigationViewModel3 = null;
        }
        NavigationInputState navigationInputStateCopy$default = navigationViewModel3.getSelectType() == NavigationSelectTypeEnum.START ? NavigationInputState.copy$default(navigationInputState, navigationSelectBean, null, 2, null) : NavigationInputState.copy$default(navigationInputState, null, navigationSelectBean, 1, null);
        NavigationViewModel navigationViewModel4 = navigationSelectListFragment.navigationViewModel;
        if (navigationViewModel4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("navigationViewModel");
            navigationViewModel4 = null;
        }
        navigationViewModel4.onNewInputNavigationSelect(navigationInputStateCopy$default);
        NavigationViewModel navigationViewModel5 = navigationSelectListFragment.navigationViewModel;
        if (navigationViewModel5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("navigationViewModel");
        } else {
            navigationViewModel2 = navigationViewModel5;
        }
        navigationViewModel2.navigateTo(NavigationPage.Map);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initRecyclerView$lambda$4(NavigationSelectListFragment navigationSelectListFragment) {
        NavigationAdapter navigationAdapter = navigationSelectListFragment.recycleViewAdapter;
        FragmentNavigationSelectListBinding fragmentNavigationSelectListBinding = null;
        if (navigationAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recycleViewAdapter");
            navigationAdapter = null;
        }
        List<Object> currentList = navigationAdapter.getCurrentList();
        Intrinsics.checkNotNullExpressionValue(currentList, "getCurrentList(...)");
        if (currentList.isEmpty()) {
            return;
        }
        try {
            FragmentNavigationSelectListBinding fragmentNavigationSelectListBinding2 = navigationSelectListFragment.viewBinding;
            if (fragmentNavigationSelectListBinding2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
            } else {
                fragmentNavigationSelectListBinding = fragmentNavigationSelectListBinding2;
            }
            fragmentNavigationSelectListBinding.selectListRecycleView.scrollToPosition(0);
        } catch (Exception unused) {
        }
    }

    private final void initUIComponents() {
        initView();
        initOnClick();
    }

    private final void initView() {
        ViewNavigationSelectTitleLayoutBinding viewNavigationSelectTitleLayoutBinding = this.navigationSelectTitleLayoutBinding;
        if (viewNavigationSelectTitleLayoutBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("navigationSelectTitleLayoutBinding");
            viewNavigationSelectTitleLayoutBinding = null;
        }
        MaterialTextView materialTextView = viewNavigationSelectTitleLayoutBinding.selectTitle;
        NavigationViewModel navigationViewModel = this.navigationViewModel;
        if (navigationViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("navigationViewModel");
            navigationViewModel = null;
        }
        materialTextView.setText(navigationViewModel.getSelectType() == NavigationSelectTypeEnum.START ? getString(R.string.navigation_choose_a_start_point) : getString(R.string.navigation_choose_a_destination));
        LifecycleOwnerKt.getLifecycleScope(this).launchWhenStarted(new AnonymousClass1(null));
    }

    @Override // com.disney.wdpro.commons.BaseFragment
    public String getAnalyticsPageName() {
        return "ignore";
    }

    @Override // com.disney.wdpro.commons.BaseFragment, androidx.fragment.app.Fragment
    public /* bridge */ /* synthetic */ CreationExtras getDefaultViewModelCreationExtras() {
        return super.getDefaultViewModelCreationExtras();
    }

    public final FinderNaviAnalyticsTracker getNaviAnalyticsTracker() {
        FinderNaviAnalyticsTracker finderNaviAnalyticsTracker = this.naviAnalyticsTracker;
        if (finderNaviAnalyticsTracker != null) {
            return finderNaviAnalyticsTracker;
        }
        Intrinsics.throwUninitializedPropertyAccessException("naviAnalyticsTracker");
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
    public void onAttach(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.onAttach(context);
        Object applicationContext = context.getApplicationContext();
        Intrinsics.checkNotNull(applicationContext, "null cannot be cast to non-null type com.disney.wdpro.facilityui.FacilityUIComponentProvider");
        ((FacilityUIComponentProvider) applicationContext).getFacilityUiComponent().inject(this);
    }

    @Override // com.disney.wdpro.commons.BaseFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ComponentActivity activity = getActivity();
        Object application = activity != null ? activity.getApplication() : null;
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.disney.wdpro.facilityui.FacilityUIComponentProvider");
        ((FacilityUIComponentProvider) application).getFacilityUiComponent().inject(this);
        this.navigationViewModel = (NavigationViewModel) ViewModelProviders.of(requireActivity(), getViewModelFactory()).get(NavigationViewModel.class);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        FragmentNavigationSelectListBinding fragmentNavigationSelectListBindingInflate = FragmentNavigationSelectListBinding.inflate(inflater);
        this.viewBinding = fragmentNavigationSelectListBindingInflate;
        FragmentNavigationSelectListBinding fragmentNavigationSelectListBinding = null;
        if (fragmentNavigationSelectListBindingInflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
            fragmentNavigationSelectListBindingInflate = null;
        }
        this.navigationSelectTitleLayoutBinding = ViewNavigationSelectTitleLayoutBinding.bind(fragmentNavigationSelectListBindingInflate.headerInclude.getRoot());
        FragmentNavigationSelectListBinding fragmentNavigationSelectListBinding2 = this.viewBinding;
        if (fragmentNavigationSelectListBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
            fragmentNavigationSelectListBinding2 = null;
        }
        this.navigationNoDataErrorLayoutBinding = ViewNavigationNoDataErrorLayoutBinding.bind(fragmentNavigationSelectListBinding2.noDataErrorLayout.getRoot());
        FragmentNavigationSelectListBinding fragmentNavigationSelectListBinding3 = this.viewBinding;
        if (fragmentNavigationSelectListBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
        } else {
            fragmentNavigationSelectListBinding = fragmentNavigationSelectListBinding3;
        }
        LinearLayoutCompat root = fragmentNavigationSelectListBinding.getRoot();
        NBSFragmentSession.fragmentOnCreateViewEnd(this);
        return root;
    }

    @Override // com.disney.wdpro.commons.BaseFragment, androidx.fragment.app.Fragment
    public void onResume() {
        NBSFragmentSession.fragmentResumeBegin(this);
        super.onResume();
        getNaviAnalyticsTracker().trackMapRoutePageView(FinderAnalyticsConstants.FINDER_NAVI_CONTENT_SELECT_LIST_FRAGMENT);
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
        initUIComponents();
    }

    public final void setNaviAnalyticsTracker(FinderNaviAnalyticsTracker finderNaviAnalyticsTracker) {
        Intrinsics.checkNotNullParameter(finderNaviAnalyticsTracker, "<set-?>");
        this.naviAnalyticsTracker = finderNaviAnalyticsTracker;
    }

    public final void setViewModelFactory(ViewModelProvider.Factory factory) {
        Intrinsics.checkNotNullParameter(factory, "<set-?>");
        this.viewModelFactory = factory;
    }
}
