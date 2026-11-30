package com.disney.wdpro.myplanrevamp.fragments;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.Button;
import android.widget.TextView;
import androidx.activity.ComponentActivity;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelProviders;
import androidx.lifecycle.viewmodel.CreationExtras;
import com.disney.wdpro.myplanrevamp.adapters.TemplateFilterListAdapter;
import com.disney.wdpro.myplanrevamp.databinding.TemplateFilterLayoutBinding;
import com.disney.wdpro.myplanrevamp.di.MyPlanRevampUIComponentProvider;
import com.disney.wdpro.myplanrevamp.model.TagFilter;
import com.disney.wdpro.myplanrevamp.page_param.TemplateFilterPageParam;
import com.disney.wdpro.myplanrevamp.viewmodels.TemplateFilterViewModel;
import com.disney.wdpro.support.R;
import com.google.android.flexbox.FlexboxLayoutManager;
import com.networkbench.agent.impl.fragmentadapt.FragmentTrackHelper;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.sensorsdata.analytics.android.autotrack.aop.SensorsDataAutoTrackHelper;
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented;
import com.squareup.otto.StickyEventBus;
import java.util.Collection;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@NBSInstrumented
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u0000 *2\u00020\u0001:\u0001*B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0012\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bH\u0016J$\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001f2\b\u0010 \u001a\u0004\u0018\u00010!2\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bH\u0016J\b\u0010\"\u001a\u00020\u0019H\u0016J\b\u0010#\u001a\u00020\u0019H\u0002J\u001a\u0010$\u001a\u00020\u00192\u0006\u0010%\u001a\u00020\u001d2\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bH\u0016J\b\u0010&\u001a\u00020\u0019H\u0002J\b\u0010'\u001a\u00020\u0019H\u0002J\b\u0010(\u001a\u00020\u0019H\u0002J\b\u0010)\u001a\u00020\u0019H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010\u0006\u001a\u00020\u00078\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001e\u0010\f\u001a\u00020\r8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u0017X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006+"}, d2 = {"Lcom/disney/wdpro/myplanrevamp/fragments/TemplateFilterFragment;", "Landroidx/fragment/app/DialogFragment;", "pageParam", "Lcom/disney/wdpro/myplanrevamp/page_param/TemplateFilterPageParam;", "<init>", "(Lcom/disney/wdpro/myplanrevamp/page_param/TemplateFilterPageParam;)V", "eventBus", "Lcom/squareup/otto/StickyEventBus;", "getEventBus", "()Lcom/squareup/otto/StickyEventBus;", "setEventBus", "(Lcom/squareup/otto/StickyEventBus;)V", "viewModelFactory", "Landroidx/lifecycle/ViewModelProvider$Factory;", "getViewModelFactory", "()Landroidx/lifecycle/ViewModelProvider$Factory;", "setViewModelFactory", "(Landroidx/lifecycle/ViewModelProvider$Factory;)V", "viewModel", "Lcom/disney/wdpro/myplanrevamp/viewmodels/TemplateFilterViewModel;", "bindingView", "Lcom/disney/wdpro/myplanrevamp/databinding/TemplateFilterLayoutBinding;", "templateFilterAdapter", "Lcom/disney/wdpro/myplanrevamp/adapters/TemplateFilterListAdapter;", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "onStart", "initViewModel", "onViewCreated", "view", "observeLiveData", "initView", "initClickListener", "setDialogAttributes", "Companion", "shdr-myplan-revamp-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class TemplateFilterFragment extends DialogFragment {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private TemplateFilterLayoutBinding bindingView;

    @Inject
    public StickyEventBus eventBus;
    private final TemplateFilterPageParam pageParam;
    private TemplateFilterListAdapter templateFilterAdapter;
    private TemplateFilterViewModel viewModel;

    @Inject
    public ViewModelProvider.Factory viewModelFactory;

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u0016\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/myplanrevamp/fragments/TemplateFilterFragment$Companion;", "", "<init>", "()V", "newInstance", "Lcom/disney/wdpro/myplanrevamp/fragments/TemplateFilterFragment;", "pageParam", "Lcom/disney/wdpro/myplanrevamp/page_param/TemplateFilterPageParam;", "showTemplateFilterFragment", "", "fragmentActivity", "Landroidx/fragment/app/FragmentActivity;", "shdr-myplan-revamp-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final synchronized TemplateFilterFragment newInstance(TemplateFilterPageParam pageParam) {
            Intrinsics.checkNotNullParameter(pageParam, "pageParam");
            return new TemplateFilterFragment(pageParam);
        }

        public final synchronized void showTemplateFilterFragment(FragmentActivity fragmentActivity, TemplateFilterPageParam pageParam) {
            Intrinsics.checkNotNullParameter(fragmentActivity, "fragmentActivity");
            Intrinsics.checkNotNullParameter(pageParam, "pageParam");
            newInstance(pageParam).show(fragmentActivity.getSupportFragmentManager(), TemplateFilterFragment.class.getName());
        }
    }

    public TemplateFilterFragment(TemplateFilterPageParam pageParam) {
        Intrinsics.checkNotNullParameter(pageParam, "pageParam");
        this.pageParam = pageParam;
    }

    private final void initClickListener() {
        TemplateFilterLayoutBinding templateFilterLayoutBinding = this.bindingView;
        TemplateFilterLayoutBinding templateFilterLayoutBinding2 = null;
        if (templateFilterLayoutBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bindingView");
            templateFilterLayoutBinding = null;
        }
        templateFilterLayoutBinding.closeIv.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.myplanrevamp.fragments.TemplateFilterFragment$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                TemplateFilterFragment.initClickListener$lambda$3(this.f$0, view);
            }
        });
        TemplateFilterLayoutBinding templateFilterLayoutBinding3 = this.bindingView;
        if (templateFilterLayoutBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bindingView");
            templateFilterLayoutBinding3 = null;
        }
        templateFilterLayoutBinding3.backView.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.myplanrevamp.fragments.TemplateFilterFragment$$ExternalSyntheticLambda2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                TemplateFilterFragment.initClickListener$lambda$4(this.f$0, view);
            }
        });
        TemplateFilterLayoutBinding templateFilterLayoutBinding4 = this.bindingView;
        if (templateFilterLayoutBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bindingView");
            templateFilterLayoutBinding4 = null;
        }
        templateFilterLayoutBinding4.filterReset.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.myplanrevamp.fragments.TemplateFilterFragment$$ExternalSyntheticLambda3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                TemplateFilterFragment.initClickListener$lambda$5(this.f$0, view);
            }
        });
        TemplateFilterLayoutBinding templateFilterLayoutBinding5 = this.bindingView;
        if (templateFilterLayoutBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bindingView");
        } else {
            templateFilterLayoutBinding2 = templateFilterLayoutBinding5;
        }
        templateFilterLayoutBinding2.filterComplete.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.myplanrevamp.fragments.TemplateFilterFragment$$ExternalSyntheticLambda4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                TemplateFilterFragment.initClickListener$lambda$6(this.f$0, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SensorsDataInstrumented
    public static final void initClickListener$lambda$3(TemplateFilterFragment templateFilterFragment, View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        templateFilterFragment.dismissAllowingStateLoss();
        SensorsDataAutoTrackHelper.trackViewOnClick(view);
        NBSActionInstrumentation.onClickEventExit();
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SensorsDataInstrumented
    public static final void initClickListener$lambda$4(TemplateFilterFragment templateFilterFragment, View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        templateFilterFragment.dismissAllowingStateLoss();
        SensorsDataAutoTrackHelper.trackViewOnClick(view);
        NBSActionInstrumentation.onClickEventExit();
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SensorsDataInstrumented
    public static final void initClickListener$lambda$5(TemplateFilterFragment templateFilterFragment, View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        TemplateFilterViewModel templateFilterViewModel = templateFilterFragment.viewModel;
        if (templateFilterViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            templateFilterViewModel = null;
        }
        templateFilterViewModel.setFilterReset();
        templateFilterFragment.dismissAllowingStateLoss();
        SensorsDataAutoTrackHelper.trackViewOnClick(view);
        NBSActionInstrumentation.onClickEventExit();
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SensorsDataInstrumented
    public static final void initClickListener$lambda$6(TemplateFilterFragment templateFilterFragment, View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        TemplateFilterViewModel templateFilterViewModel = templateFilterFragment.viewModel;
        if (templateFilterViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            templateFilterViewModel = null;
        }
        templateFilterViewModel.setFilterComplete();
        templateFilterFragment.dismissAllowingStateLoss();
        SensorsDataAutoTrackHelper.trackViewOnClick(view);
        NBSActionInstrumentation.onClickEventExit();
    }

    private final void initView() {
        TemplateFilterLayoutBinding templateFilterLayoutBinding = this.bindingView;
        TemplateFilterLayoutBinding templateFilterLayoutBinding2 = null;
        if (templateFilterLayoutBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bindingView");
            templateFilterLayoutBinding = null;
        }
        templateFilterLayoutBinding.bottomContentLl.setBackgroundColor(requireActivity().getColor(R.color.white));
        TemplateFilterLayoutBinding templateFilterLayoutBinding3 = this.bindingView;
        if (templateFilterLayoutBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bindingView");
            templateFilterLayoutBinding3 = null;
        }
        TextView textView = templateFilterLayoutBinding3.titleTv;
        String pageTitleStr = this.pageParam.getPageTitleStr();
        if (pageTitleStr == null) {
            pageTitleStr = "";
        }
        textView.setText(pageTitleStr);
        TemplateFilterLayoutBinding templateFilterLayoutBinding4 = this.bindingView;
        if (templateFilterLayoutBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bindingView");
            templateFilterLayoutBinding4 = null;
        }
        Button button = templateFilterLayoutBinding4.filterReset;
        String filterResetButton = this.pageParam.getFilterResetButton();
        if (filterResetButton == null) {
            filterResetButton = "";
        }
        button.setText(filterResetButton);
        TemplateFilterLayoutBinding templateFilterLayoutBinding5 = this.bindingView;
        if (templateFilterLayoutBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bindingView");
            templateFilterLayoutBinding5 = null;
        }
        Button button2 = templateFilterLayoutBinding5.filterComplete;
        String filterDoneButton = this.pageParam.getFilterDoneButton();
        button2.setText(filterDoneButton != null ? filterDoneButton : "");
        FlexboxLayoutManager flexboxLayoutManager = new FlexboxLayoutManager(requireContext());
        flexboxLayoutManager.setFlexWrap(1);
        flexboxLayoutManager.setFlexDirection(0);
        flexboxLayoutManager.setJustifyContent(0);
        TemplateFilterLayoutBinding templateFilterLayoutBinding6 = this.bindingView;
        if (templateFilterLayoutBinding6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bindingView");
            templateFilterLayoutBinding6 = null;
        }
        templateFilterLayoutBinding6.recyclerView.setLayoutManager(flexboxLayoutManager);
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        TemplateFilterListAdapter templateFilterListAdapter = new TemplateFilterListAdapter(contextRequireContext, CollectionsKt.toMutableList((Collection) this.pageParam.getTagFilterList()));
        this.templateFilterAdapter = templateFilterListAdapter;
        templateFilterListAdapter.setOnItemClickListener(new Function1() { // from class: com.disney.wdpro.myplanrevamp.fragments.TemplateFilterFragment$$ExternalSyntheticLambda5
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return TemplateFilterFragment.initView$lambda$2(this.f$0, (TagFilter) obj);
            }
        });
        TemplateFilterLayoutBinding templateFilterLayoutBinding7 = this.bindingView;
        if (templateFilterLayoutBinding7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bindingView");
        } else {
            templateFilterLayoutBinding2 = templateFilterLayoutBinding7;
        }
        templateFilterLayoutBinding2.recyclerView.setAdapter(this.templateFilterAdapter);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit initView$lambda$2(TemplateFilterFragment templateFilterFragment, TagFilter tagFilter) {
        Intrinsics.checkNotNullParameter(tagFilter, "tagFilter");
        TemplateFilterViewModel templateFilterViewModel = templateFilterFragment.viewModel;
        if (templateFilterViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            templateFilterViewModel = null;
        }
        templateFilterViewModel.selectedTagItem(tagFilter);
        return Unit.INSTANCE;
    }

    private final void initViewModel() {
        TemplateFilterViewModel templateFilterViewModel = (TemplateFilterViewModel) ViewModelProviders.of(requireActivity(), getViewModelFactory()).get(TemplateFilterViewModel.class);
        this.viewModel = templateFilterViewModel;
        TemplateFilterViewModel templateFilterViewModel2 = null;
        if (templateFilterViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            templateFilterViewModel = null;
        }
        templateFilterViewModel.initData(this.pageParam.getTagFilterList());
        Lifecycle lifecycle = getLifecycle();
        TemplateFilterViewModel templateFilterViewModel3 = this.viewModel;
        if (templateFilterViewModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
        } else {
            templateFilterViewModel2 = templateFilterViewModel3;
        }
        lifecycle.addObserver(templateFilterViewModel2);
    }

    private final void observeLiveData() {
        TemplateFilterViewModel templateFilterViewModel = this.viewModel;
        if (templateFilterViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            templateFilterViewModel = null;
        }
        templateFilterViewModel.getTemplateFilterList().observe(getViewLifecycleOwner(), new TemplateFilterFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.wdpro.myplanrevamp.fragments.TemplateFilterFragment$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return TemplateFilterFragment.observeLiveData$lambda$0(this.f$0, (List) obj);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit observeLiveData$lambda$0(TemplateFilterFragment templateFilterFragment, List list) {
        TemplateFilterListAdapter templateFilterListAdapter = templateFilterFragment.templateFilterAdapter;
        if (templateFilterListAdapter != null) {
            Intrinsics.checkNotNull(list);
            templateFilterListAdapter.updateData(list);
        }
        return Unit.INSTANCE;
    }

    private final void setDialogAttributes() {
        Window window;
        Window window2;
        Window window3;
        Window window4;
        Dialog dialog = getDialog();
        WindowManager.LayoutParams attributes = (dialog == null || (window4 = dialog.getWindow()) == null) ? null : window4.getAttributes();
        if (attributes != null) {
            attributes.gravity = 80;
        }
        if (attributes != null) {
            attributes.windowAnimations = com.disney.wdpro.facilityui.R.style.bottomFilter_animation;
        }
        Dialog dialog2 = getDialog();
        if (dialog2 != null && (window3 = dialog2.getWindow()) != null) {
            window3.setAttributes(attributes);
        }
        Dialog dialog3 = getDialog();
        if (dialog3 != null && (window2 = dialog3.getWindow()) != null) {
            window2.setBackgroundDrawable(new ColorDrawable(0));
        }
        Dialog dialog4 = getDialog();
        if (dialog4 != null && (window = dialog4.getWindow()) != null) {
            window.setLayout(-1, -1);
        }
        Dialog dialog5 = getDialog();
        if (dialog5 != null) {
            dialog5.setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: com.disney.wdpro.myplanrevamp.fragments.TemplateFilterFragment$$ExternalSyntheticLambda6
                @Override // android.content.DialogInterface.OnKeyListener
                public final boolean onKey(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
                    return TemplateFilterFragment.setDialogAttributes$lambda$7(this.f$0, dialogInterface, i, keyEvent);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean setDialogAttributes$lambda$7(TemplateFilterFragment templateFilterFragment, DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
        if (i != 4) {
            return false;
        }
        templateFilterFragment.dismissAllowingStateLoss();
        return true;
    }

    @Override // androidx.fragment.app.Fragment
    public /* bridge */ /* synthetic */ CreationExtras getDefaultViewModelCreationExtras() {
        return super.getDefaultViewModelCreationExtras();
    }

    public final StickyEventBus getEventBus() {
        StickyEventBus stickyEventBus = this.eventBus;
        if (stickyEventBus != null) {
            return stickyEventBus;
        }
        Intrinsics.throwUninitializedPropertyAccessException("eventBus");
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

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        Window window;
        Dialog dialog = getDialog();
        if (dialog != null && (window = dialog.getWindow()) != null) {
            window.requestFeature(1);
        }
        super.onCreate(savedInstanceState);
        ComponentActivity activity = getActivity();
        Object application = activity != null ? activity.getApplication() : null;
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.disney.wdpro.myplanrevamp.di.MyPlanRevampUIComponentProvider");
        ((MyPlanRevampUIComponentProvider) application).getMyPlanRevampUIComponent().inject(this);
        getEventBus().register(this);
        initViewModel();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        TemplateFilterLayoutBinding templateFilterLayoutBindingInflate = TemplateFilterLayoutBinding.inflate(inflater, container, false);
        this.bindingView = templateFilterLayoutBindingInflate;
        if (templateFilterLayoutBindingInflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bindingView");
            templateFilterLayoutBindingInflate = null;
        }
        ConstraintLayout root = templateFilterLayoutBindingInflate.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        NBSFragmentSession.fragmentOnCreateViewEnd(this);
        return root;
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

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStart() {
        NBSFragmentSession.fragmentStartBegin(this);
        super.onStart();
        setDialogAttributes();
        NBSFragmentSession.fragmentStartEnd(this);
    }

    @Override // androidx.fragment.app.Fragment
    @SensorsDataInstrumented
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        initView();
        initClickListener();
        observeLiveData();
        com.sensorsdata.analytics.android.autotrack.aop.FragmentTrackHelper.onFragmentViewCreated(this, view, savedInstanceState);
        FragmentTrackHelper.onFragmentViewCreated(this, view, savedInstanceState);
    }

    public final void setEventBus(StickyEventBus stickyEventBus) {
        Intrinsics.checkNotNullParameter(stickyEventBus, "<set-?>");
        this.eventBus = stickyEventBus;
    }

    @Override // androidx.fragment.app.Fragment
    @NBSInstrumented
    public void setUserVisibleHint(boolean z) {
        super.setUserVisibleHint(z);
        FragmentTrackHelper.trackFragmentSetUserVisibleHint(this, z);
    }

    public final void setViewModelFactory(ViewModelProvider.Factory factory) {
        Intrinsics.checkNotNullParameter(factory, "<set-?>");
        this.viewModelFactory = factory;
    }
}
