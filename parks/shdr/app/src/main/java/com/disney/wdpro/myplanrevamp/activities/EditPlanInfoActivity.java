package com.disney.wdpro.myplanrevamp.activities;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelProviders;
import com.disney.wdpro.aligator.IntentNavigationEntry;
import com.disney.wdpro.commons.BaseActivity;
import com.disney.wdpro.myplanrevamp.MyPlanRevampNavigationEntriesProvider;
import com.disney.wdpro.myplanrevamp.constants.DialogCopyCase;
import com.disney.wdpro.myplanrevamp.constants.MyPlanConstants;
import com.disney.wdpro.myplanrevamp.constants.ToastCopyCase;
import com.disney.wdpro.myplanrevamp.databinding.EditPlanLayoutBinding;
import com.disney.wdpro.myplanrevamp.fragments.EditPlanNameDialogFragment;
import com.disney.wdpro.myplanrevamp.fragments.MyPlanCalenderFragment;
import com.disney.wdpro.myplanrevamp.model.ChangePlanData;
import com.disney.wdpro.myplanrevamp.model.NewPlanData;
import com.disney.wdpro.myplanrevamp.page_param.EditPlanPageParam;
import com.disney.wdpro.myplanrevamp.utlis.ButtonClickCallBack;
import com.disney.wdpro.myplanrevamp.utlis.ErrorCodeCallBackUtils;
import com.disney.wdpro.myplanrevamp.utlis.ErrorCodeMessageUtils;
import com.disney.wdpro.myplanrevamp.utlis.ViewUtils;
import com.disney.wdpro.myplanrevamp.viewmodels.EditPlanInfoViewModel;
import com.disney.wdpro.myplanrevamp.viewmodels.MyPlanSharedViewModel;
import com.disney.wdpro.profile_ui.ui.anim.SlidingUpAnimation;
import com.disney.wdpro.support.acp.ACPUtils;
import com.disney.wdpro.support.acp.model.EditPage;
import com.disney.wdpro.support.acp.model.EditPlanDateConfig;
import com.disney.wdpro.support.acp.model.EditPlanPageInfo;
import com.disney.wdpro.support.dialog.MulanBanner;
import com.disney.wdpro.support.dialog.MulanStyleDialog;
import com.disney.wdpro.support.util.ViewExtensionKt;
import com.fort.andjni.JniLib0;
import com.google.android.material.textview.MaterialTextView;
import com.mobile.auth.gatewayauth.Constant;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.sensorsdata.analytics.android.autotrack.aop.SensorsDataAutoTrackHelper;
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented;
import java.io.Serializable;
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
@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 82\u00020\u0001:\u00018B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010$\u001a\u00020%2\b\u0010&\u001a\u0004\u0018\u00010'H\u0014J\"\u0010(\u001a\u00020%2\u0006\u0010)\u001a\u00020*2\u0006\u0010+\u001a\u00020*2\b\u0010,\u001a\u0004\u0018\u00010-H\u0014J\b\u0010.\u001a\u00020%H\u0002J\b\u0010/\u001a\u00020%H\u0002J\b\u00100\u001a\u00020%H\u0002J\b\u00101\u001a\u00020%H\u0002J\b\u00102\u001a\u00020%H\u0002J\u0018\u00103\u001a\u00020%2\u0006\u00104\u001a\u0002052\u0006\u00106\u001a\u000207H\u0002R\u001e\u0010\u0004\u001a\u00020\u00058\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001e\u0010\n\u001a\u00020\u000b8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001e\u0010\u0010\u001a\u00020\u00118\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u001e\u0010\u0016\u001a\u00020\u00178\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\u000e\u0010\u001c\u001a\u00020\u001dX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u001fX\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010 \u001a\u0004\u0018\u00010!X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\"\u001a\u0004\u0018\u00010#X\u0082\u000e¢\u0006\u0002\n\u0000¨\u00069"}, d2 = {"Lcom/disney/wdpro/myplanrevamp/activities/EditPlanInfoActivity;", "Lcom/disney/wdpro/commons/BaseActivity;", "<init>", "()V", "viewModelFactory", "Landroidx/lifecycle/ViewModelProvider$Factory;", "getViewModelFactory", "()Landroidx/lifecycle/ViewModelProvider$Factory;", "setViewModelFactory", "(Landroidx/lifecycle/ViewModelProvider$Factory;)V", "myPlanRevampNavigationEntriesProvider", "Lcom/disney/wdpro/myplanrevamp/MyPlanRevampNavigationEntriesProvider;", "getMyPlanRevampNavigationEntriesProvider", "()Lcom/disney/wdpro/myplanrevamp/MyPlanRevampNavigationEntriesProvider;", "setMyPlanRevampNavigationEntriesProvider", "(Lcom/disney/wdpro/myplanrevamp/MyPlanRevampNavigationEntriesProvider;)V", "acpUtils", "Lcom/disney/wdpro/support/acp/ACPUtils;", "getAcpUtils", "()Lcom/disney/wdpro/support/acp/ACPUtils;", "setAcpUtils", "(Lcom/disney/wdpro/support/acp/ACPUtils;)V", "sharedViewModel", "Lcom/disney/wdpro/myplanrevamp/viewmodels/MyPlanSharedViewModel;", "getSharedViewModel", "()Lcom/disney/wdpro/myplanrevamp/viewmodels/MyPlanSharedViewModel;", "setSharedViewModel", "(Lcom/disney/wdpro/myplanrevamp/viewmodels/MyPlanSharedViewModel;)V", "bindingView", "Lcom/disney/wdpro/myplanrevamp/databinding/EditPlanLayoutBinding;", "viewModel", "Lcom/disney/wdpro/myplanrevamp/viewmodels/EditPlanInfoViewModel;", "pageParam", "Lcom/disney/wdpro/myplanrevamp/page_param/EditPlanPageParam;", "editPlanNameDialogFragment", "Lcom/disney/wdpro/myplanrevamp/fragments/EditPlanNameDialogFragment;", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "onActivityResult", Constant.LOGIN_ACTIVITY_REQUEST_CODE, "", com.unionpay.tsmservice.mini.data.Constant.KEY_RESULT_CODE, "data", "Landroid/content/Intent;", "observeLiveData", "initViewModel", "initView", "showEditPlanNameDialog", "navigateToMyPlanCalenderPage", "showDialog", "deletable", "", "dialogCopyCase", "Lcom/disney/wdpro/myplanrevamp/constants/DialogCopyCase;", "Companion", "shdr-myplan-revamp-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class EditPlanInfoActivity extends BaseActivity {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final String EDIT_PLAN_PARAM = "edit_plan_param";
    public static final int ERROR_CODE_CHANGE_DATE = 100;
    public static final String ERROR_CODE_CHANGE_DATE_KEY = "error_code_change_date_key";
    public static final int SUCCESS_CODE_TODAY_CHANGE_DATE = 101;

    @Inject
    public ACPUtils acpUtils;
    private EditPlanLayoutBinding bindingView;
    private EditPlanNameDialogFragment editPlanNameDialogFragment;

    @Inject
    public MyPlanRevampNavigationEntriesProvider myPlanRevampNavigationEntriesProvider;
    private EditPlanPageParam pageParam;

    @Inject
    public MyPlanSharedViewModel sharedViewModel;
    private EditPlanInfoViewModel viewModel;

    @Inject
    public ViewModelProvider.Factory viewModelFactory;

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fR\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/myplanrevamp/activities/EditPlanInfoActivity$Companion;", "", "<init>", "()V", "EDIT_PLAN_PARAM", "", "ERROR_CODE_CHANGE_DATE", "", "SUCCESS_CODE_TODAY_CHANGE_DATE", "ERROR_CODE_CHANGE_DATE_KEY", "createIntent", "Landroid/content/Intent;", "context", "Landroid/content/Context;", "pageParam", "Lcom/disney/wdpro/myplanrevamp/page_param/EditPlanPageParam;", "shdr-myplan-revamp-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final synchronized Intent createIntent(Context context, EditPlanPageParam pageParam) {
            Intent intent;
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(pageParam, "pageParam");
            intent = new Intent(context, (Class<?>) EditPlanInfoActivity.class);
            intent.putExtra(EditPlanInfoActivity.EDIT_PLAN_PARAM, pageParam);
            return intent;
        }
    }

    private final void initView() {
        String title;
        String planDateTitle;
        String planNameTitle;
        String deleteButtonTitle;
        String planDateText;
        String planName;
        EditPlanPageInfo editPlanPageInfo;
        EditPlanPageInfo editPlanPageInfo2;
        EditPlanPageInfo editPlanPageInfo3;
        EditPlanPageInfo editPlanPageInfo4;
        EditPlanLayoutBinding editPlanLayoutBinding = this.bindingView;
        EditPlanLayoutBinding editPlanLayoutBinding2 = null;
        if (editPlanLayoutBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bindingView");
            editPlanLayoutBinding = null;
        }
        editPlanLayoutBinding.titleBar.getMatchBottomDivider().setVisibility(0);
        EditPlanLayoutBinding editPlanLayoutBinding3 = this.bindingView;
        if (editPlanLayoutBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bindingView");
            editPlanLayoutBinding3 = null;
        }
        TextView titleTv = editPlanLayoutBinding3.titleBar.getTitleTv();
        EditPage editPage = getAcpUtils().getEditPage();
        String str = "";
        if (editPage == null || (editPlanPageInfo4 = editPage.getEditPlanPageInfo()) == null || (title = editPlanPageInfo4.getTitle()) == null) {
            title = "";
        }
        titleTv.setText(title);
        EditPlanLayoutBinding editPlanLayoutBinding4 = this.bindingView;
        if (editPlanLayoutBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bindingView");
            editPlanLayoutBinding4 = null;
        }
        MaterialTextView materialTextView = editPlanLayoutBinding4.planDateKeyTv;
        EditPage editPage2 = getAcpUtils().getEditPage();
        if (editPage2 == null || (editPlanPageInfo3 = editPage2.getEditPlanPageInfo()) == null || (planDateTitle = editPlanPageInfo3.getPlanDateTitle()) == null) {
            planDateTitle = "";
        }
        materialTextView.setText(planDateTitle);
        EditPlanLayoutBinding editPlanLayoutBinding5 = this.bindingView;
        if (editPlanLayoutBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bindingView");
            editPlanLayoutBinding5 = null;
        }
        MaterialTextView materialTextView2 = editPlanLayoutBinding5.planNameKeyTv;
        EditPage editPage3 = getAcpUtils().getEditPage();
        if (editPage3 == null || (editPlanPageInfo2 = editPage3.getEditPlanPageInfo()) == null || (planNameTitle = editPlanPageInfo2.getPlanNameTitle()) == null) {
            planNameTitle = "";
        }
        materialTextView2.setText(planNameTitle);
        EditPlanLayoutBinding editPlanLayoutBinding6 = this.bindingView;
        if (editPlanLayoutBinding6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bindingView");
            editPlanLayoutBinding6 = null;
        }
        MaterialTextView materialTextView3 = editPlanLayoutBinding6.deletePlanTv;
        EditPage editPage4 = getAcpUtils().getEditPage();
        if (editPage4 == null || (editPlanPageInfo = editPage4.getEditPlanPageInfo()) == null || (deleteButtonTitle = editPlanPageInfo.getDeleteButtonTitle()) == null) {
            deleteButtonTitle = "";
        }
        materialTextView3.setText(deleteButtonTitle);
        EditPlanLayoutBinding editPlanLayoutBinding7 = this.bindingView;
        if (editPlanLayoutBinding7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bindingView");
            editPlanLayoutBinding7 = null;
        }
        MaterialTextView materialTextView4 = editPlanLayoutBinding7.planDateValueTv;
        EditPlanPageParam editPlanPageParam = this.pageParam;
        if (editPlanPageParam == null || (planDateText = editPlanPageParam.getPlanDateText()) == null) {
            planDateText = "";
        }
        materialTextView4.setText(planDateText);
        EditPlanLayoutBinding editPlanLayoutBinding8 = this.bindingView;
        if (editPlanLayoutBinding8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bindingView");
            editPlanLayoutBinding8 = null;
        }
        MaterialTextView materialTextView5 = editPlanLayoutBinding8.planNameValueTv;
        EditPlanPageParam editPlanPageParam2 = this.pageParam;
        if (editPlanPageParam2 != null && (planName = editPlanPageParam2.getPlanName()) != null) {
            str = planName;
        }
        materialTextView5.setText(str);
        EditPlanLayoutBinding editPlanLayoutBinding9 = this.bindingView;
        if (editPlanLayoutBinding9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bindingView");
            editPlanLayoutBinding9 = null;
        }
        editPlanLayoutBinding9.titleBar.getBackIv().setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.myplanrevamp.activities.EditPlanInfoActivity$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                EditPlanInfoActivity.initView$lambda$8(this.f$0, view);
            }
        });
        EditPlanLayoutBinding editPlanLayoutBinding10 = this.bindingView;
        if (editPlanLayoutBinding10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bindingView");
            editPlanLayoutBinding10 = null;
        }
        ConstraintLayout planDateCl = editPlanLayoutBinding10.planDateCl;
        Intrinsics.checkNotNullExpressionValue(planDateCl, "planDateCl");
        ViewExtensionKt.setDebouncedOnClickListener$default(planDateCl, 0L, new Function0() { // from class: com.disney.wdpro.myplanrevamp.activities.EditPlanInfoActivity$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: invoke */
            public final Object mo3339invoke() {
                return EditPlanInfoActivity.initView$lambda$9(this.f$0);
            }
        }, 1, null);
        EditPlanLayoutBinding editPlanLayoutBinding11 = this.bindingView;
        if (editPlanLayoutBinding11 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bindingView");
            editPlanLayoutBinding11 = null;
        }
        editPlanLayoutBinding11.planNameCl.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.myplanrevamp.activities.EditPlanInfoActivity$$ExternalSyntheticLambda2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                EditPlanInfoActivity.initView$lambda$10(this.f$0, view);
            }
        });
        EditPlanLayoutBinding editPlanLayoutBinding12 = this.bindingView;
        if (editPlanLayoutBinding12 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bindingView");
        } else {
            editPlanLayoutBinding2 = editPlanLayoutBinding12;
        }
        editPlanLayoutBinding2.deletePlanTv.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.myplanrevamp.activities.EditPlanInfoActivity$$ExternalSyntheticLambda3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                EditPlanInfoActivity.initView$lambda$11(this.f$0, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SensorsDataInstrumented
    public static final void initView$lambda$10(EditPlanInfoActivity editPlanInfoActivity, View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        editPlanInfoActivity.showEditPlanNameDialog();
        SensorsDataAutoTrackHelper.trackViewOnClick(view);
        NBSActionInstrumentation.onClickEventExit();
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SensorsDataInstrumented
    public static final void initView$lambda$11(EditPlanInfoActivity editPlanInfoActivity, View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        EditPlanInfoViewModel editPlanInfoViewModel = editPlanInfoActivity.viewModel;
        if (editPlanInfoViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            editPlanInfoViewModel = null;
        }
        editPlanInfoViewModel.handelDeletePlanTask();
        SensorsDataAutoTrackHelper.trackViewOnClick(view);
        NBSActionInstrumentation.onClickEventExit();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    @SensorsDataInstrumented
    public static final void initView$lambda$8(EditPlanInfoActivity editPlanInfoActivity, View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        editPlanInfoActivity.finish();
        SensorsDataAutoTrackHelper.trackViewOnClick(view);
        NBSActionInstrumentation.onClickEventExit();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit initView$lambda$9(EditPlanInfoActivity editPlanInfoActivity) {
        EditPlanPageParam editPlanPageParam = editPlanInfoActivity.pageParam;
        if (editPlanPageParam != null ? Intrinsics.areEqual(editPlanPageParam.getCanChangeDate(), Boolean.TRUE) : false) {
            editPlanInfoActivity.navigateToMyPlanCalenderPage();
        } else {
            EditPlanInfoViewModel editPlanInfoViewModel = editPlanInfoActivity.viewModel;
            if (editPlanInfoViewModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                editPlanInfoViewModel = null;
            }
            editPlanInfoViewModel.showCannotChangeDateDialog();
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void initViewModel() {
        Serializable serializableExtra = getIntent().getSerializableExtra(EDIT_PLAN_PARAM);
        Intrinsics.checkNotNull(serializableExtra, "null cannot be cast to non-null type com.disney.wdpro.myplanrevamp.page_param.EditPlanPageParam");
        this.pageParam = (EditPlanPageParam) serializableExtra;
        EditPlanInfoViewModel editPlanInfoViewModel = (EditPlanInfoViewModel) ViewModelProviders.of(this, getViewModelFactory()).get(EditPlanInfoViewModel.class);
        this.viewModel = editPlanInfoViewModel;
        EditPlanInfoViewModel editPlanInfoViewModel2 = null;
        if (editPlanInfoViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            editPlanInfoViewModel = null;
        }
        editPlanInfoViewModel.initData(this.pageParam);
        Lifecycle lifecycle = getLifecycle();
        EditPlanInfoViewModel editPlanInfoViewModel3 = this.viewModel;
        if (editPlanInfoViewModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
        } else {
            editPlanInfoViewModel2 = editPlanInfoViewModel3;
        }
        lifecycle.addObserver(editPlanInfoViewModel2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void navigateToMyPlanCalenderPage() {
        String planDate;
        String planId;
        if (!isUserLoggedIn()) {
            navigate(null, getMyPlanRevampNavigationEntriesProvider().getHybridLoginNavigationEntry(null));
            return;
        }
        MyPlanCalenderActivity.Companion companion = MyPlanCalenderActivity.INSTANCE;
        EditPlanPageParam editPlanPageParam = this.pageParam;
        if (editPlanPageParam == null || (planDate = editPlanPageParam.getPlanDate()) == null) {
            planDate = "";
        }
        EditPlanPageParam editPlanPageParam2 = this.pageParam;
        navigate(null, ((IntentNavigationEntry.Builder) new IntentNavigationEntry.Builder(MyPlanCalenderActivity.Companion.createIntent$default(companion, this, planDate, MyPlanCalenderFragment.ENTRY_FROM_TYPE_EDIT_PLAY_INFO, (editPlanPageParam2 == null || (planId = editPlanPageParam2.getPlanId()) == null) ? "" : planId, null, null, 48, null)).withAnimations(new SlidingUpAnimation())).withRequestCode(100).clearTop().build());
    }

    private final void observeLiveData() {
        EditPlanInfoViewModel editPlanInfoViewModel = this.viewModel;
        EditPlanInfoViewModel editPlanInfoViewModel2 = null;
        if (editPlanInfoViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            editPlanInfoViewModel = null;
        }
        editPlanInfoViewModel.getShowToast().observe(this, new EditPlanInfoActivity$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.wdpro.myplanrevamp.activities.EditPlanInfoActivity$$ExternalSyntheticLambda4
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return EditPlanInfoActivity.observeLiveData$lambda$0(this.f$0, (Pair) obj);
            }
        }));
        getSharedViewModel().getShowDialogForDeletePlan().observe(this, new EditPlanInfoActivity$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.wdpro.myplanrevamp.activities.EditPlanInfoActivity$$ExternalSyntheticLambda5
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return EditPlanInfoActivity.observeLiveData$lambda$1(this.f$0, (Boolean) obj);
            }
        }));
        EditPlanInfoViewModel editPlanInfoViewModel3 = this.viewModel;
        if (editPlanInfoViewModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            editPlanInfoViewModel3 = null;
        }
        editPlanInfoViewModel3.getShowHintDialog().observe(this, new EditPlanInfoActivity$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.wdpro.myplanrevamp.activities.EditPlanInfoActivity$$ExternalSyntheticLambda6
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return EditPlanInfoActivity.observeLiveData$lambda$2(this.f$0, (Pair) obj);
            }
        }));
        EditPlanInfoViewModel editPlanInfoViewModel4 = this.viewModel;
        if (editPlanInfoViewModel4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            editPlanInfoViewModel4 = null;
        }
        editPlanInfoViewModel4.getNeedFinish().observe(this, new EditPlanInfoActivity$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.wdpro.myplanrevamp.activities.EditPlanInfoActivity$$ExternalSyntheticLambda7
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return EditPlanInfoActivity.observeLiveData$lambda$3(this.f$0, (Unit) obj);
            }
        }));
        EditPlanInfoViewModel editPlanInfoViewModel5 = this.viewModel;
        if (editPlanInfoViewModel5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            editPlanInfoViewModel5 = null;
        }
        editPlanInfoViewModel5.getDeletePlanStatus().observe(this, new EditPlanInfoActivity$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.wdpro.myplanrevamp.activities.EditPlanInfoActivity$$ExternalSyntheticLambda8
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return EditPlanInfoActivity.observeLiveData$lambda$4(this.f$0, (Pair) obj);
            }
        }));
        EditPlanInfoViewModel editPlanInfoViewModel6 = this.viewModel;
        if (editPlanInfoViewModel6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
        } else {
            editPlanInfoViewModel2 = editPlanInfoViewModel6;
        }
        editPlanInfoViewModel2.getShowPlanEndDialog().observe(this, new EditPlanInfoActivity$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.wdpro.myplanrevamp.activities.EditPlanInfoActivity$$ExternalSyntheticLambda9
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return EditPlanInfoActivity.observeLiveData$lambda$5(this.f$0, (DialogCopyCase) obj);
            }
        }));
        getSharedViewModel().getChangePlanData().observe(this, new EditPlanInfoActivity$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.wdpro.myplanrevamp.activities.EditPlanInfoActivity$$ExternalSyntheticLambda10
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return EditPlanInfoActivity.observeLiveData$lambda$7(this.f$0, (ChangePlanData) obj);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit observeLiveData$lambda$0(EditPlanInfoActivity editPlanInfoActivity, Pair pair) {
        ToastCopyCase toastCopyCase = (ToastCopyCase) pair.getSecond();
        if (toastCopyCase == null) {
            return Unit.INSTANCE;
        }
        String str = (String) pair.getFirst();
        EditPlanNameDialogFragment editPlanNameDialogFragment = editPlanInfoActivity.editPlanNameDialogFragment;
        if (editPlanNameDialogFragment != null) {
            editPlanNameDialogFragment.dismissAllowingStateLoss();
        }
        ViewUtils.INSTANCE.showToast(editPlanInfoActivity, toastCopyCase);
        if (str != null && str.length() != 0) {
            EditPlanPageParam editPlanPageParam = editPlanInfoActivity.pageParam;
            if (editPlanPageParam != null) {
                editPlanPageParam.setPlanName(str);
            }
            EditPlanLayoutBinding editPlanLayoutBinding = editPlanInfoActivity.bindingView;
            if (editPlanLayoutBinding == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bindingView");
                editPlanLayoutBinding = null;
            }
            editPlanLayoutBinding.planNameValueTv.setText(str);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit observeLiveData$lambda$1(final EditPlanInfoActivity editPlanInfoActivity, Boolean bool) {
        if (!Intrinsics.areEqual(bool, Boolean.TRUE)) {
            return Unit.INSTANCE;
        }
        editPlanInfoActivity.getSharedViewModel().getShowDialogForDeletePlan().setValue(Boolean.FALSE);
        ErrorCodeCallBackUtils.INSTANCE.showDialogErrorCodeForPlanDateHasBeforeCurrentDay(editPlanInfoActivity, editPlanInfoActivity.getAcpUtils(), new ButtonClickCallBack() { // from class: com.disney.wdpro.myplanrevamp.activities.EditPlanInfoActivity$observeLiveData$2$1
            @Override // com.disney.wdpro.myplanrevamp.utlis.ButtonClickCallBack
            public void clickPositiveButton() {
                this.this$0.getSharedViewModel().getNewPlanData().setValue(new NewPlanData("", "", ""));
                this.this$0.finish();
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit observeLiveData$lambda$2(EditPlanInfoActivity editPlanInfoActivity, Pair pair) {
        editPlanInfoActivity.showDialog(((Boolean) pair.getFirst()).booleanValue(), (DialogCopyCase) pair.getSecond());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit observeLiveData$lambda$3(EditPlanInfoActivity editPlanInfoActivity, Unit unit) {
        editPlanInfoActivity.finish();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit observeLiveData$lambda$4(EditPlanInfoActivity editPlanInfoActivity, Pair pair) {
        if (((Boolean) pair.getFirst()).booleanValue()) {
            editPlanInfoActivity.finish();
            editPlanInfoActivity.getSharedViewModel().getDeletePlanSuccessShowToast().setValue(pair.getSecond());
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit observeLiveData$lambda$5(EditPlanInfoActivity editPlanInfoActivity, DialogCopyCase dialogCopyCase) {
        editPlanInfoActivity.getSharedViewModel().getShowPlanEndDialog().setValue(dialogCopyCase);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit observeLiveData$lambda$7(EditPlanInfoActivity editPlanInfoActivity, ChangePlanData changePlanData) {
        if (changePlanData != null) {
            EditPlanLayoutBinding editPlanLayoutBinding = editPlanInfoActivity.bindingView;
            EditPlanInfoViewModel editPlanInfoViewModel = null;
            if (editPlanLayoutBinding == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bindingView");
                editPlanLayoutBinding = null;
            }
            MaterialTextView materialTextView = editPlanLayoutBinding.planDateValueTv;
            String planDateText = changePlanData.getPlanDateText();
            if (planDateText == null) {
                planDateText = "";
            }
            materialTextView.setText(planDateText);
            EditPlanLayoutBinding editPlanLayoutBinding2 = editPlanInfoActivity.bindingView;
            if (editPlanLayoutBinding2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bindingView");
                editPlanLayoutBinding2 = null;
            }
            MaterialTextView materialTextView2 = editPlanLayoutBinding2.planNameValueTv;
            String name = changePlanData.getName();
            if (name == null) {
                name = "";
            }
            materialTextView2.setText(name);
            ViewUtils viewUtils = ViewUtils.INSTANCE;
            String planInfoUpdatedToast = editPlanInfoActivity.getAcpUtils().getEditPage().getPlanInfoUpdatedToast();
            viewUtils.showToast(editPlanInfoActivity, new ToastCopyCase(planInfoUpdatedToast == null ? "" : planInfoUpdatedToast, MulanBanner.BannerType.SUCCESS, false, false, 12, null));
            editPlanInfoActivity.getSharedViewModel().getChangePlanData().setValue(null);
            EditPlanPageParam editPlanPageParam = editPlanInfoActivity.pageParam;
            if (editPlanPageParam != null) {
                editPlanPageParam.setPlanId(changePlanData.getPlanId());
            }
            if (editPlanPageParam != null) {
                editPlanPageParam.setPlanDate(changePlanData.getPlanDate());
            }
            if (editPlanPageParam != null) {
                editPlanPageParam.setCanChangeDate(changePlanData.getCanChangeDate());
            }
            if (editPlanPageParam != null) {
                editPlanPageParam.setCanDeletePlan(changePlanData.getCanDeletePlan());
            }
            EditPlanInfoViewModel editPlanInfoViewModel2 = editPlanInfoActivity.viewModel;
            if (editPlanInfoViewModel2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            } else {
                editPlanInfoViewModel = editPlanInfoViewModel2;
            }
            editPlanInfoViewModel.initData(editPlanInfoActivity.pageParam);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void showDialog(final boolean deletable, DialogCopyCase dialogCopyCase) {
        ViewUtils.INSTANCE.showDialog(this, dialogCopyCase, new MulanStyleDialog.ClickButtonListener() { // from class: com.disney.wdpro.myplanrevamp.activities.EditPlanInfoActivity.showDialog.1
            @Override // com.disney.wdpro.support.dialog.MulanStyleDialog.ClickButtonListener
            public void onCancelTextClick() {
            }

            @Override // com.disney.wdpro.support.dialog.MulanStyleDialog.ClickButtonListener
            public void onNegativeButtonClick() {
            }

            @Override // com.disney.wdpro.support.dialog.MulanStyleDialog.ClickButtonListener
            public void onPositiveButtonClick() {
                if (deletable) {
                    EditPlanInfoViewModel editPlanInfoViewModel = this.viewModel;
                    if (editPlanInfoViewModel == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                        editPlanInfoViewModel = null;
                    }
                    editPlanInfoViewModel.callDeletePlanService();
                }
            }
        });
    }

    private final void showEditPlanNameDialog() {
        EditPlanPageParam editPlanPageParam = this.pageParam;
        if (editPlanPageParam != null) {
            EditPlanNameDialogFragment editPlanNameDialogFragmentNewInstance = EditPlanNameDialogFragment.INSTANCE.newInstance(editPlanPageParam);
            this.editPlanNameDialogFragment = editPlanNameDialogFragmentNewInstance;
            if (editPlanNameDialogFragmentNewInstance != null) {
                editPlanNameDialogFragmentNewInstance.show(getSupportFragmentManager(), EditPlanNameDialogFragment.class.getName());
            }
        }
    }

    public final ACPUtils getAcpUtils() {
        ACPUtils aCPUtils = this.acpUtils;
        if (aCPUtils != null) {
            return aCPUtils;
        }
        Intrinsics.throwUninitializedPropertyAccessException("acpUtils");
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

    /* JADX WARN: Code duplicated, block: B:38:0x0080  */
    /* JADX WARN: Code duplicated, block: B:39:0x0082 A[PHI: r9
  0x0082: PHI (r9v6 java.lang.String) = (r9v4 java.lang.String), (r9v7 java.lang.String) binds: [B:45:0x009b, B:37:0x007e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.commons.BaseActivity, androidx.fragment.app.FragmentActivity
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        String planInfoUpdateFailedToast;
        String str;
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 100) {
            if (resultCode != 100) {
                if (resultCode != 101) {
                    return;
                }
                String planInfoUpdatedToast = getAcpUtils().getEditPage().getPlanInfoUpdatedToast();
                ViewUtils.INSTANCE.showToast(this, new ToastCopyCase(planInfoUpdatedToast == null ? "" : planInfoUpdatedToast, MulanBanner.BannerType.SUCCESS, false, false, 12, null));
                return;
            }
            String stringExtra = data != null ? data.getStringExtra(ERROR_CODE_CHANGE_DATE_KEY) : null;
            if (stringExtra == null) {
                stringExtra = "";
            }
            int iHashCode = stringExtra.hashCode();
            if (iHashCode != -91599425) {
                if (iHashCode == -91599398 ? stringExtra.equals(ErrorCodeMessageUtils.CHANGE_DATE_MAXIMUM_LIMIT) : iHashCode == -91599367 && stringExtra.equals(ErrorCodeMessageUtils.PLAN_MERGE_EXCEED_MAX_LIMIT_CODE)) {
                    EditPlanDateConfig editPlanDateConfig = getAcpUtils().getEditPage().getEditPlanDateConfig();
                    planInfoUpdateFailedToast = editPlanDateConfig != null ? editPlanDateConfig.getMaximumLimitErrorToast() : null;
                    if (planInfoUpdateFailedToast == null) {
                        str = "";
                    } else {
                        str = planInfoUpdateFailedToast;
                    }
                }
                ViewUtils.INSTANCE.showToast(this, new ToastCopyCase(str, MulanBanner.BannerType.ERROR, false, false, 12, null));
            }
            if (stringExtra.equals(ErrorCodeMessageUtils.DELETE_PLAN_PLAN_NOT_EXIST_CODE)) {
                getSharedViewModel().getNewPlanData().setValue(new NewPlanData("", "", MyPlanConstants.SHOW_PLAN_NOT_EXIST_TOAST));
                finish();
                return;
            }
            EditPage editPage = getAcpUtils().getEditPage();
            planInfoUpdateFailedToast = editPage != null ? editPage.getPlanInfoUpdateFailedToast() : null;
            if (planInfoUpdateFailedToast == null) {
                str = "";
            } else {
                str = planInfoUpdateFailedToast;
            }
            ViewUtils.INSTANCE.showToast(this, new ToastCopyCase(str, MulanBanner.BannerType.ERROR, false, false, 12, null));
        }
    }

    @Override // com.disney.wdpro.commons.BaseActivity, androidx.fragment.app.FragmentActivity
    protected void onCreate(Bundle savedInstanceState) {
        JniLib0.cV(EditPlanInfoActivity.class, this, savedInstanceState, 33);
    }

    public final void setAcpUtils(ACPUtils aCPUtils) {
        Intrinsics.checkNotNullParameter(aCPUtils, "<set-?>");
        this.acpUtils = aCPUtils;
    }

    public final void setMyPlanRevampNavigationEntriesProvider(MyPlanRevampNavigationEntriesProvider myPlanRevampNavigationEntriesProvider) {
        Intrinsics.checkNotNullParameter(myPlanRevampNavigationEntriesProvider, "<set-?>");
        this.myPlanRevampNavigationEntriesProvider = myPlanRevampNavigationEntriesProvider;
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
