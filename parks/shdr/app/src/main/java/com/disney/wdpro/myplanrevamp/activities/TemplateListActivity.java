package com.disney.wdpro.myplanrevamp.activities;

import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.baidu.platform.comapi.map.MapController;
import com.disney.wdpro.aligator.IntentNavigationEntry;
import com.disney.wdpro.aligator.NavigationEntry;
import com.disney.wdpro.commons.BaseActivity;
import com.disney.wdpro.myplanrevamp.R;
import com.disney.wdpro.myplanrevamp.adapters.TemplateListAdapter;
import com.disney.wdpro.myplanrevamp.databinding.TemplateListLayoutBinding;
import com.disney.wdpro.myplanrevamp.fragments.TemplateFilterFragment;
import com.disney.wdpro.myplanrevamp.model.FontTheme;
import com.disney.wdpro.myplanrevamp.model.SectionInfo;
import com.disney.wdpro.myplanrevamp.model.TagFilter;
import com.disney.wdpro.myplanrevamp.model.TemplateInfo;
import com.disney.wdpro.myplanrevamp.page_param.TemplateFilterPageParam;
import com.disney.wdpro.myplanrevamp.tracking.MyPlanTrackingConstants;
import com.disney.wdpro.myplanrevamp.tracking.MyPlanTrackingHelper;
import com.disney.wdpro.myplanrevamp.utlis.ViewUtils;
import com.disney.wdpro.myplanrevamp.viewmodels.TemplateFilterViewModel;
import com.disney.wdpro.myplanrevamp.viewmodels.TemplateListViewModel;
import com.disney.wdpro.profile_ui.ui.anim.SlidingFromRightAnimation;
import com.disney.wdpro.support.adapter.ViewBindingBaseAdapter;
import com.disney.wdpro.support.util.ColorUtil;
import com.disney.wdpro.support.widget.pull_to_refresh.handler.PtrDefaultHandlerImpl;
import com.disney.wdpro.support.widget.pull_to_refresh.handler.PtrHandler;
import com.disney.wdpro.support.widget.pull_to_refresh.view.PtrBaseContainer;
import com.disney.wdpro.support.widget.pull_to_refresh.view.PtrMulanHeader;
import com.fort.andjni.JniLib0;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.sensorsdata.analytics.android.autotrack.aop.SensorsDataAutoTrackHelper;
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented;
import java.util.ArrayList;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@NBSInstrumented
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 42\u00020\u0001:\u00014B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001fH\u0014J\b\u0010 \u001a\u00020\u001dH\u0002J\b\u0010!\u001a\u00020\u001dH\u0002J\b\u0010\"\u001a\u00020\u001dH\u0002J\b\u0010#\u001a\u00020\u001dH\u0002J\u0012\u0010$\u001a\u00020\u001d2\b\u0010%\u001a\u0004\u0018\u00010\u0019H\u0002J\u001c\u0010&\u001a\u00020\u001d2\b\u0010'\u001a\u0004\u0018\u00010(2\b\u0010)\u001a\u0004\u0018\u00010(H\u0002J&\u0010*\u001a\u00020\u001d2\b\u0010+\u001a\u0004\u0018\u00010(2\b\u0010,\u001a\u0004\u0018\u00010(2\b\u0010-\u001a\u0004\u0018\u00010(H\u0002J\b\u0010.\u001a\u00020\u001dH\u0002J\u0010\u0010/\u001a\u00020\u001d2\u0006\u00100\u001a\u000201H\u0002J\b\u00102\u001a\u000203H\u0002R\u001e\u0010\u0004\u001a\u00020\u00058\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001e\u0010\n\u001a\u00020\u000b8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u000e\u0010\u0010\u001a\u00020\u0011X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0018\u001a\u0004\u0018\u00010\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001a\u001a\u0004\u0018\u00010\u001bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u00065"}, d2 = {"Lcom/disney/wdpro/myplanrevamp/activities/TemplateListActivity;", "Lcom/disney/wdpro/commons/BaseActivity;", "<init>", "()V", "viewModelFactory", "Landroidx/lifecycle/ViewModelProvider$Factory;", "getViewModelFactory", "()Landroidx/lifecycle/ViewModelProvider$Factory;", "setViewModelFactory", "(Landroidx/lifecycle/ViewModelProvider$Factory;)V", "myPlanTrackingHelper", "Lcom/disney/wdpro/myplanrevamp/tracking/MyPlanTrackingHelper;", "getMyPlanTrackingHelper", "()Lcom/disney/wdpro/myplanrevamp/tracking/MyPlanTrackingHelper;", "setMyPlanTrackingHelper", "(Lcom/disney/wdpro/myplanrevamp/tracking/MyPlanTrackingHelper;)V", "viewModel", "Lcom/disney/wdpro/myplanrevamp/viewmodels/TemplateListViewModel;", "filterViewModel", "Lcom/disney/wdpro/myplanrevamp/viewmodels/TemplateFilterViewModel;", "bindingView", "Lcom/disney/wdpro/myplanrevamp/databinding/TemplateListLayoutBinding;", "templateListAdapter", "Lcom/disney/wdpro/myplanrevamp/adapters/TemplateListAdapter;", "currentTemplateInfo", "Lcom/disney/wdpro/myplanrevamp/model/TemplateInfo;", "currentSelectedTagFilter", "Lcom/disney/wdpro/myplanrevamp/model/TagFilter;", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "initViewModel", "initView", "observeLiveData", "initRefreshLayout", "dataBindingView", "templateInfo", "initTitleBarTitleView", "pageTitleText", "", "titleColor", "initTitleBarFilterView", "filterText", "filterTextColor", "filterIconUrl", "showTemplateFilterFragment", "navigatorToTemplateDetailActivity", MapController.ITEM_LAYER_TAG, "Lcom/disney/wdpro/myplanrevamp/model/SectionInfo;", "getPullRefreshHandler", "Lcom/disney/wdpro/support/widget/pull_to_refresh/handler/PtrHandler;", "Companion", "shdr-myplan-revamp-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class TemplateListActivity extends BaseActivity {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private TemplateListLayoutBinding bindingView;
    private TagFilter currentSelectedTagFilter;
    private TemplateInfo currentTemplateInfo;
    private TemplateFilterViewModel filterViewModel;

    @Inject
    public MyPlanTrackingHelper myPlanTrackingHelper;
    private TemplateListAdapter templateListAdapter;
    private TemplateListViewModel viewModel;

    @Inject
    public ViewModelProvider.Factory viewModelFactory;

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/myplanrevamp/activities/TemplateListActivity$Companion;", "", "<init>", "()V", "createIntent", "Landroid/content/Intent;", "context", "Landroid/content/Context;", "planId", "", "shdr-myplan-revamp-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ Intent createIntent$default(Companion companion, Context context, String str, int i, Object obj) {
            if ((i & 2) != 0) {
                str = "";
            }
            return companion.createIntent(context, str);
        }

        public final synchronized Intent createIntent(Context context, String planId) {
            Intent intent;
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(planId, "planId");
            intent = new Intent(context, (Class<?>) TemplateListActivity.class);
            intent.putExtra("plan_id", planId);
            return intent;
        }
    }

    private final void dataBindingView(TemplateInfo templateInfo) {
        this.currentTemplateInfo = templateInfo;
        if (templateInfo != null) {
            int i = templateInfo.getFontTheme() == FontTheme.Dark ? R.drawable.back_icon_dark : R.drawable.back_icon_white;
            TemplateListLayoutBinding templateListLayoutBinding = this.bindingView;
            TemplateListLayoutBinding templateListLayoutBinding2 = null;
            if (templateListLayoutBinding == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bindingView");
                templateListLayoutBinding = null;
            }
            templateListLayoutBinding.titleBar.getBackIv().setImageResource(i);
            initTitleBarTitleView(templateInfo.getPageTitleText(), templateInfo.getFontStyleColorValue());
            initTitleBarFilterView(templateInfo.getFilterPageTitle(), templateInfo.getFilterColor(), templateInfo.getFilterIcon());
            ViewUtils viewUtils = ViewUtils.INSTANCE;
            TemplateListLayoutBinding templateListLayoutBinding3 = this.bindingView;
            if (templateListLayoutBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bindingView");
            } else {
                templateListLayoutBinding2 = templateListLayoutBinding3;
            }
            ConstraintLayout contentCl = templateListLayoutBinding2.contentCl;
            Intrinsics.checkNotNullExpressionValue(contentCl, "contentCl");
            ViewUtils.setGradientBackground$default(viewUtils, contentCl, templateInfo.getPageBgImageUrl(), templateInfo.getPageStartColor(), null, templateInfo.getPageEndColor(), templateInfo.getPageBgColorStyle(), 8, null);
        }
    }

    private final PtrHandler getPullRefreshHandler() {
        return new PtrHandler() { // from class: com.disney.wdpro.myplanrevamp.activities.TemplateListActivity.getPullRefreshHandler.1
            @Override // com.disney.wdpro.support.widget.pull_to_refresh.handler.PtrHandler
            public boolean checkCanDoRefresh(PtrBaseContainer frame, View content, View header) {
                Intrinsics.checkNotNullParameter(frame, "frame");
                Intrinsics.checkNotNullParameter(header, "header");
                if (content == null) {
                    return false;
                }
                return PtrDefaultHandlerImpl.checkContentCanBePulledDown(frame, content, header);
            }

            @Override // com.disney.wdpro.support.widget.pull_to_refresh.handler.PtrHandler
            public void onRefreshBegin(PtrBaseContainer frame) {
                Intrinsics.checkNotNullParameter(frame, "frame");
                TemplateListViewModel templateListViewModel = TemplateListActivity.this.viewModel;
                if (templateListViewModel == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    templateListViewModel = null;
                }
                templateListViewModel.callTemplateListService(true);
            }
        };
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void initRefreshLayout() {
        PtrMulanHeader ptrMulanHeader = new PtrMulanHeader(this);
        TemplateListLayoutBinding templateListLayoutBinding = this.bindingView;
        TemplateListLayoutBinding templateListLayoutBinding2 = null;
        if (templateListLayoutBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bindingView");
            templateListLayoutBinding = null;
        }
        templateListLayoutBinding.refreshLayout.setEnabled(true);
        TemplateListLayoutBinding templateListLayoutBinding3 = this.bindingView;
        if (templateListLayoutBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bindingView");
            templateListLayoutBinding3 = null;
        }
        templateListLayoutBinding3.refreshLayout.setPtrHandler(getPullRefreshHandler());
        TemplateListLayoutBinding templateListLayoutBinding4 = this.bindingView;
        if (templateListLayoutBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bindingView");
            templateListLayoutBinding4 = null;
        }
        templateListLayoutBinding4.refreshLayout.addPtrUIHandler(ptrMulanHeader);
        TemplateListLayoutBinding templateListLayoutBinding5 = this.bindingView;
        if (templateListLayoutBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bindingView");
        } else {
            templateListLayoutBinding2 = templateListLayoutBinding5;
        }
        templateListLayoutBinding2.refreshLayout.setHeaderView(ptrMulanHeader);
    }

    private final void initTitleBarFilterView(String filterText, String filterTextColor, String filterIconUrl) {
        TemplateListLayoutBinding templateListLayoutBinding = this.bindingView;
        TemplateListLayoutBinding templateListLayoutBinding2 = null;
        if (templateListLayoutBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bindingView");
            templateListLayoutBinding = null;
        }
        templateListLayoutBinding.titleBar.setRightText(filterText, filterTextColor);
        TemplateListLayoutBinding templateListLayoutBinding3 = this.bindingView;
        if (templateListLayoutBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bindingView");
        } else {
            templateListLayoutBinding2 = templateListLayoutBinding3;
        }
        templateListLayoutBinding2.titleBar.setRightIcon(filterIconUrl);
    }

    private final void initTitleBarTitleView(String pageTitleText, String titleColor) {
        if (pageTitleText == null || pageTitleText.length() == 0) {
            return;
        }
        TemplateListLayoutBinding templateListLayoutBinding = this.bindingView;
        TemplateListLayoutBinding templateListLayoutBinding2 = null;
        if (templateListLayoutBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bindingView");
            templateListLayoutBinding = null;
        }
        templateListLayoutBinding.titleBar.getTitleTv().setText(pageTitleText);
        TemplateListLayoutBinding templateListLayoutBinding3 = this.bindingView;
        if (templateListLayoutBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bindingView");
            templateListLayoutBinding3 = null;
        }
        templateListLayoutBinding3.titleBar.getTitleTv().setMaxLines(1);
        TemplateListLayoutBinding templateListLayoutBinding4 = this.bindingView;
        if (templateListLayoutBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bindingView");
            templateListLayoutBinding4 = null;
        }
        templateListLayoutBinding4.titleBar.getTitleTv().setEllipsize(TextUtils.TruncateAt.END);
        if (ColorUtil.INSTANCE.isValidColorFormat(titleColor)) {
            TemplateListLayoutBinding templateListLayoutBinding5 = this.bindingView;
            if (templateListLayoutBinding5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bindingView");
            } else {
                templateListLayoutBinding2 = templateListLayoutBinding5;
            }
            TextView titleTv = templateListLayoutBinding2.titleBar.getTitleTv();
            Intrinsics.checkNotNull(titleColor);
            titleTv.setTextColor(Color.parseColor(titleColor));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void initView() {
        initRefreshLayout();
        TemplateListLayoutBinding templateListLayoutBinding = this.bindingView;
        TemplateListLayoutBinding templateListLayoutBinding2 = null;
        if (templateListLayoutBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bindingView");
            templateListLayoutBinding = null;
        }
        templateListLayoutBinding.titleBar.getBackIv().setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.myplanrevamp.activities.TemplateListActivity$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                TemplateListActivity.initView$lambda$0(this.f$0, view);
            }
        });
        TemplateListLayoutBinding templateListLayoutBinding3 = this.bindingView;
        if (templateListLayoutBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bindingView");
            templateListLayoutBinding3 = null;
        }
        templateListLayoutBinding3.recyclerView.setLayoutManager(new LinearLayoutManager(this, 1, false));
        this.templateListAdapter = new TemplateListAdapter(this, new ArrayList());
        TemplateListLayoutBinding templateListLayoutBinding4 = this.bindingView;
        if (templateListLayoutBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bindingView");
            templateListLayoutBinding4 = null;
        }
        templateListLayoutBinding4.recyclerView.setAdapter(this.templateListAdapter);
        TemplateListLayoutBinding templateListLayoutBinding5 = this.bindingView;
        if (templateListLayoutBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bindingView");
            templateListLayoutBinding5 = null;
        }
        templateListLayoutBinding5.titleBar.setRightLayoutOnClickListener(new Function0() { // from class: com.disney.wdpro.myplanrevamp.activities.TemplateListActivity$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: invoke */
            public final Object mo3339invoke() {
                return TemplateListActivity.initView$lambda$1(this.f$0);
            }
        });
        TemplateListLayoutBinding templateListLayoutBinding6 = this.bindingView;
        if (templateListLayoutBinding6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bindingView");
        } else {
            templateListLayoutBinding2 = templateListLayoutBinding6;
        }
        templateListLayoutBinding2.loadFailedLayout.setRetryClickListener(new Function0() { // from class: com.disney.wdpro.myplanrevamp.activities.TemplateListActivity$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: invoke */
            public final Object mo3339invoke() {
                return TemplateListActivity.initView$lambda$2(this.f$0);
            }
        });
        TemplateListAdapter templateListAdapter = this.templateListAdapter;
        if (templateListAdapter != null) {
            templateListAdapter.setOnItemClickListener(new ViewBindingBaseAdapter.OnItemClickListener<SectionInfo>() { // from class: com.disney.wdpro.myplanrevamp.activities.TemplateListActivity.initView.4
                @Override // com.disney.wdpro.support.adapter.ViewBindingBaseAdapter.OnItemClickListener
                public void onItemClick(SectionInfo item, int position) {
                    Intrinsics.checkNotNullParameter(item, "item");
                    TemplateListActivity.this.navigatorToTemplateDetailActivity(item);
                }
            });
        }
        TemplateListAdapter templateListAdapter2 = this.templateListAdapter;
        if (templateListAdapter2 != null) {
            templateListAdapter2.setOnTagItemClickListener(new Function1() { // from class: com.disney.wdpro.myplanrevamp.activities.TemplateListActivity$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return TemplateListActivity.initView$lambda$3(this.f$0, (SectionInfo) obj);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    @SensorsDataInstrumented
    public static final void initView$lambda$0(TemplateListActivity templateListActivity, View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        templateListActivity.finish();
        SensorsDataAutoTrackHelper.trackViewOnClick(view);
        NBSActionInstrumentation.onClickEventExit();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit initView$lambda$1(TemplateListActivity templateListActivity) {
        templateListActivity.showTemplateFilterFragment();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit initView$lambda$2(TemplateListActivity templateListActivity) {
        TemplateListViewModel templateListViewModel = templateListActivity.viewModel;
        if (templateListViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            templateListViewModel = null;
        }
        TemplateListViewModel.callTemplateListService$default(templateListViewModel, false, 1, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit initView$lambda$3(TemplateListActivity templateListActivity, SectionInfo sectionInfo) {
        Intrinsics.checkNotNullParameter(sectionInfo, "sectionInfo");
        templateListActivity.navigatorToTemplateDetailActivity(sectionInfo);
        return Unit.INSTANCE;
    }

    private final void initViewModel() {
        this.viewModel = (TemplateListViewModel) ViewModelProviders.of(this, getViewModelFactory()).get(TemplateListViewModel.class);
        this.filterViewModel = (TemplateFilterViewModel) ViewModelProviders.of(this, getViewModelFactory()).get(TemplateFilterViewModel.class);
        Lifecycle lifecycle = getLifecycle();
        TemplateListViewModel templateListViewModel = this.viewModel;
        if (templateListViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            templateListViewModel = null;
        }
        lifecycle.addObserver(templateListViewModel);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public final void navigatorToTemplateDetailActivity(SectionInfo item) {
        String planTemplate = item.getPlanTemplate();
        if (planTemplate == null || planTemplate.length() == 0) {
            return;
        }
        getMyPlanTrackingHelper().trackingTemplateClickEvent(MyPlanTrackingConstants.TEMPLATE_LIST_PAGE_NAME, "template", item.getButtonCardTitle());
        this.navigator.navigateTo((NavigationEntry) ((IntentNavigationEntry.Builder) new IntentNavigationEntry.Builder(TemplateDetailActivity.INSTANCE.createIntent(this, item.getPlanTemplate(), getIntent().getStringExtra("plan_id"))).withAnimations(new SlidingFromRightAnimation())).clearTop().build());
    }

    private final void observeLiveData() {
        TemplateListViewModel templateListViewModel = this.viewModel;
        TemplateFilterViewModel templateFilterViewModel = null;
        if (templateListViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            templateListViewModel = null;
        }
        templateListViewModel.getTemplateInfo().observe(this, new TemplateListActivity$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.wdpro.myplanrevamp.activities.TemplateListActivity$$ExternalSyntheticLambda4
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return TemplateListActivity.observeLiveData$lambda$4(this.f$0, (TemplateInfo) obj);
            }
        }));
        TemplateListViewModel templateListViewModel2 = this.viewModel;
        if (templateListViewModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            templateListViewModel2 = null;
        }
        templateListViewModel2.getTemplateList().observe(this, new TemplateListActivity$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.wdpro.myplanrevamp.activities.TemplateListActivity$$ExternalSyntheticLambda5
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return TemplateListActivity.observeLiveData$lambda$5(this.f$0, (List) obj);
            }
        }));
        TemplateListViewModel templateListViewModel3 = this.viewModel;
        if (templateListViewModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            templateListViewModel3 = null;
        }
        templateListViewModel3.getShowLoadFailedView().observe(this, new TemplateListActivity$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.wdpro.myplanrevamp.activities.TemplateListActivity$$ExternalSyntheticLambda6
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return TemplateListActivity.observeLiveData$lambda$6(this.f$0, (Boolean) obj);
            }
        }));
        TemplateListViewModel templateListViewModel4 = this.viewModel;
        if (templateListViewModel4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            templateListViewModel4 = null;
        }
        templateListViewModel4.getNeedResetFilterList().observe(this, new TemplateListActivity$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.wdpro.myplanrevamp.activities.TemplateListActivity$$ExternalSyntheticLambda7
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return TemplateListActivity.observeLiveData$lambda$7(this.f$0, (Boolean) obj);
            }
        }));
        TemplateFilterViewModel templateFilterViewModel2 = this.filterViewModel;
        if (templateFilterViewModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("filterViewModel");
            templateFilterViewModel2 = null;
        }
        templateFilterViewModel2.getFilterComplete().observe(this, new TemplateListActivity$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.wdpro.myplanrevamp.activities.TemplateListActivity$$ExternalSyntheticLambda8
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return TemplateListActivity.observeLiveData$lambda$8(this.f$0, (TagFilter) obj);
            }
        }));
        TemplateFilterViewModel templateFilterViewModel3 = this.filterViewModel;
        if (templateFilterViewModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("filterViewModel");
        } else {
            templateFilterViewModel = templateFilterViewModel3;
        }
        templateFilterViewModel.getFilterReset().observe(this, new TemplateListActivity$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.wdpro.myplanrevamp.activities.TemplateListActivity$$ExternalSyntheticLambda9
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return TemplateListActivity.observeLiveData$lambda$9(this.f$0, (Unit) obj);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit observeLiveData$lambda$4(TemplateListActivity templateListActivity, TemplateInfo templateInfo) {
        TemplateListLayoutBinding templateListLayoutBinding = templateListActivity.bindingView;
        if (templateListLayoutBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bindingView");
            templateListLayoutBinding = null;
        }
        templateListLayoutBinding.refreshLayout.refreshComplete();
        templateListActivity.dataBindingView(templateInfo);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit observeLiveData$lambda$5(TemplateListActivity templateListActivity, List list) {
        TemplateListAdapter templateListAdapter;
        if (list != null && (templateListAdapter = templateListActivity.templateListAdapter) != null) {
            templateListAdapter.updateData(list);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit observeLiveData$lambda$6(TemplateListActivity templateListActivity, Boolean bool) {
        TemplateListLayoutBinding templateListLayoutBinding = templateListActivity.bindingView;
        if (templateListLayoutBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bindingView");
            templateListLayoutBinding = null;
        }
        templateListLayoutBinding.loadFailedLayout.setVisibility(bool.booleanValue() ? 0 : 8);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit observeLiveData$lambda$7(TemplateListActivity templateListActivity, Boolean bool) {
        if (bool.booleanValue()) {
            TemplateFilterViewModel templateFilterViewModel = templateListActivity.filterViewModel;
            if (templateFilterViewModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("filterViewModel");
                templateFilterViewModel = null;
            }
            templateFilterViewModel.setFilterReset();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit observeLiveData$lambda$8(TemplateListActivity templateListActivity, TagFilter tagFilter) {
        templateListActivity.currentSelectedTagFilter = tagFilter;
        TemplateListViewModel templateListViewModel = templateListActivity.viewModel;
        TemplateFilterViewModel templateFilterViewModel = null;
        if (templateListViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            templateListViewModel = null;
        }
        Intrinsics.checkNotNull(tagFilter);
        templateListViewModel.filterTemplateListByTagFilter(tagFilter);
        TemplateFilterViewModel templateFilterViewModel2 = templateListActivity.filterViewModel;
        if (templateFilterViewModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("filterViewModel");
        } else {
            templateFilterViewModel = templateFilterViewModel2;
        }
        templateFilterViewModel.selectedTagItem(tagFilter);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit observeLiveData$lambda$9(TemplateListActivity templateListActivity, Unit unit) {
        TemplateListViewModel templateListViewModel = null;
        templateListActivity.currentSelectedTagFilter = null;
        TemplateListViewModel templateListViewModel2 = templateListActivity.viewModel;
        if (templateListViewModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
        } else {
            templateListViewModel = templateListViewModel2;
        }
        templateListViewModel.resetTemplateListSort();
        return Unit.INSTANCE;
    }

    private final void showTemplateFilterFragment() {
        List listEmptyList;
        List<TagFilter> filterTags;
        TemplateInfo templateInfo = this.currentTemplateInfo;
        if (templateInfo == null) {
            return;
        }
        if (templateInfo == null || (filterTags = templateInfo.getFilterTags()) == null) {
            listEmptyList = CollectionsKt.emptyList();
        } else {
            List<TagFilter> list = filterTags;
            listEmptyList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            for (TagFilter tagFilter : list) {
                tagFilter.setSelected(this.currentSelectedTagFilter == tagFilter);
                listEmptyList.add(tagFilter);
            }
        }
        TemplateInfo templateInfo2 = this.currentTemplateInfo;
        String filterPageTitle = templateInfo2 != null ? templateInfo2.getFilterPageTitle() : null;
        TemplateInfo templateInfo3 = this.currentTemplateInfo;
        String filterResetButton = templateInfo3 != null ? templateInfo3.getFilterResetButton() : null;
        TemplateInfo templateInfo4 = this.currentTemplateInfo;
        TemplateFilterFragment.INSTANCE.showTemplateFilterFragment(this, new TemplateFilterPageParam(filterPageTitle, filterResetButton, templateInfo4 != null ? templateInfo4.getFilterDoneButton() : null, listEmptyList));
        MyPlanTrackingHelper.trackingTemplateClickEvent$default(getMyPlanTrackingHelper(), MyPlanTrackingConstants.TEMPLATE_LIST_PAGE_NAME, MyPlanTrackingConstants.TEMPLATE_LIST_FILTER_CAT_NAME, null, 4, null);
    }

    public final MyPlanTrackingHelper getMyPlanTrackingHelper() {
        MyPlanTrackingHelper myPlanTrackingHelper = this.myPlanTrackingHelper;
        if (myPlanTrackingHelper != null) {
            return myPlanTrackingHelper;
        }
        Intrinsics.throwUninitializedPropertyAccessException("myPlanTrackingHelper");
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

    @Override // com.disney.wdpro.commons.BaseActivity, androidx.fragment.app.FragmentActivity
    protected void onCreate(Bundle savedInstanceState) {
        JniLib0.cV(TemplateListActivity.class, this, savedInstanceState, 38);
    }

    public final void setMyPlanTrackingHelper(MyPlanTrackingHelper myPlanTrackingHelper) {
        Intrinsics.checkNotNullParameter(myPlanTrackingHelper, "<set-?>");
        this.myPlanTrackingHelper = myPlanTrackingHelper;
    }

    public final void setViewModelFactory(ViewModelProvider.Factory factory) {
        Intrinsics.checkNotNullParameter(factory, "<set-?>");
        this.viewModelFactory = factory;
    }
}
