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
import android.widget.TextView;
import androidx.activity.ComponentActivity;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelProviders;
import androidx.lifecycle.viewmodel.CreationExtras;
import com.disney.wdpro.facilityui.R;
import com.disney.wdpro.myplanrevamp.adapters.MyPlanSetReminderAdapter;
import com.disney.wdpro.myplanrevamp.constants.ToastCopyCase;
import com.disney.wdpro.myplanrevamp.databinding.MyplanSetReminderLayoutBinding;
import com.disney.wdpro.myplanrevamp.di.MyPlanRevampUIComponentProvider;
import com.disney.wdpro.myplanrevamp.model.MyPlanReminderModel;
import com.disney.wdpro.myplanrevamp.viewmodels.MyPlanSetReminderViewModel;
import com.disney.wdpro.myplanrevamp.viewmodels.MyPlanSharedViewModel;
import com.disney.wdpro.support.acp.ACPUtils;
import com.disney.wdpro.support.acp.model.ReminderSettingConfig;
import com.disney.wdpro.support.dialog.MulanBanner;
import com.google.android.material.button.MaterialButton;
import com.networkbench.agent.impl.fragmentadapt.FragmentTrackHelper;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.sensorsdata.analytics.android.autotrack.aop.SensorsDataAutoTrackHelper;
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented;
import com.squareup.otto.StickyEventBus;
import java.util.ArrayList;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@NBSInstrumented
@Metadata(d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 B2\u00020\u0001:\u0001BB\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0012\u0010%\u001a\u00020&2\b\u0010'\u001a\u0004\u0018\u00010(H\u0016J$\u0010)\u001a\u00020*2\u0006\u0010+\u001a\u00020,2\b\u0010-\u001a\u0004\u0018\u00010.2\b\u0010'\u001a\u0004\u0018\u00010(H\u0016J\u001a\u0010/\u001a\u00020&2\u0006\u00100\u001a\u00020*2\b\u0010'\u001a\u0004\u0018\u00010(H\u0016J\b\u00101\u001a\u00020&H\u0002J\b\u00102\u001a\u00020&H\u0002J\b\u00103\u001a\u00020&H\u0002J\b\u00104\u001a\u00020&H\u0002J\b\u00105\u001a\u00020&H\u0016J\b\u00106\u001a\u00020&H\u0016J\u0010\u00107\u001a\u00020&2\u0006\u00108\u001a\u000209H\u0002J\b\u0010:\u001a\u00020&H\u0002J\u0018\u0010;\u001a\u00020&2\u0006\u0010<\u001a\u00020=2\u0006\u0010>\u001a\u00020?H\u0002J\u0010\u0010@\u001a\u00020&2\u0006\u0010A\u001a\u000209H\u0002R\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010\u0007\u001a\u00020\b8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001e\u0010\r\u001a\u00020\u000e8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001e\u0010\u0013\u001a\u00020\u00148\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u001e\u0010\u0019\u001a\u00020\u001a8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\u000e\u0010\u001f\u001a\u00020 X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\"X\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010#\u001a\u0004\u0018\u00010$X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006C"}, d2 = {"Lcom/disney/wdpro/myplanrevamp/fragments/MyPlanSetReminderFragment;", "Landroidx/fragment/app/DialogFragment;", "reminderList", "", "Lcom/disney/wdpro/myplanrevamp/model/MyPlanReminderModel;", "<init>", "(Ljava/util/List;)V", "eventBus", "Lcom/squareup/otto/StickyEventBus;", "getEventBus", "()Lcom/squareup/otto/StickyEventBus;", "setEventBus", "(Lcom/squareup/otto/StickyEventBus;)V", "viewModelFactory", "Landroidx/lifecycle/ViewModelProvider$Factory;", "getViewModelFactory", "()Landroidx/lifecycle/ViewModelProvider$Factory;", "setViewModelFactory", "(Landroidx/lifecycle/ViewModelProvider$Factory;)V", "acpUtils", "Lcom/disney/wdpro/support/acp/ACPUtils;", "getAcpUtils", "()Lcom/disney/wdpro/support/acp/ACPUtils;", "setAcpUtils", "(Lcom/disney/wdpro/support/acp/ACPUtils;)V", "myPlanSharedViewModel", "Lcom/disney/wdpro/myplanrevamp/viewmodels/MyPlanSharedViewModel;", "getMyPlanSharedViewModel", "()Lcom/disney/wdpro/myplanrevamp/viewmodels/MyPlanSharedViewModel;", "setMyPlanSharedViewModel", "(Lcom/disney/wdpro/myplanrevamp/viewmodels/MyPlanSharedViewModel;)V", "viewModel", "Lcom/disney/wdpro/myplanrevamp/viewmodels/MyPlanSetReminderViewModel;", "bindingView", "Lcom/disney/wdpro/myplanrevamp/databinding/MyplanSetReminderLayoutBinding;", "myPlanSetReminderAdapter", "Lcom/disney/wdpro/myplanrevamp/adapters/MyPlanSetReminderAdapter;", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "onViewCreated", "view", "initViewModel", "initView", "initClickListener", "observeLiveData", "onStart", "onDestroy", "dismissAllowingStateLoss", "isRefreshReminderBanner", "", "setDialogAttributes", "showReminderToast", "message", "", "bannerType", "Lcom/disney/wdpro/support/dialog/MulanBanner$BannerType;", "setReminderBtnStatus", "isEnabled", "Companion", "shdr-myplan-revamp-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class MyPlanSetReminderFragment extends DialogFragment {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    @Inject
    public ACPUtils acpUtils;
    private MyplanSetReminderLayoutBinding bindingView;

    @Inject
    public StickyEventBus eventBus;
    private MyPlanSetReminderAdapter myPlanSetReminderAdapter;

    @Inject
    public MyPlanSharedViewModel myPlanSharedViewModel;
    private final List<MyPlanReminderModel> reminderList;
    private MyPlanSetReminderViewModel viewModel;

    @Inject
    public ViewModelProvider.Factory viewModelFactory;

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007J\u001c\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¨\u0006\r"}, d2 = {"Lcom/disney/wdpro/myplanrevamp/fragments/MyPlanSetReminderFragment$Companion;", "", "<init>", "()V", "newInstance", "Lcom/disney/wdpro/myplanrevamp/fragments/MyPlanSetReminderFragment;", "reminderList", "", "Lcom/disney/wdpro/myplanrevamp/model/MyPlanReminderModel;", "showSetReminderFragment", "", "fragmentActivity", "Landroidx/fragment/app/FragmentActivity;", "shdr-myplan-revamp-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final synchronized MyPlanSetReminderFragment newInstance(List<MyPlanReminderModel> reminderList) {
            Intrinsics.checkNotNullParameter(reminderList, "reminderList");
            return new MyPlanSetReminderFragment(reminderList);
        }

        public final synchronized void showSetReminderFragment(FragmentActivity fragmentActivity, List<MyPlanReminderModel> reminderList) {
            Intrinsics.checkNotNullParameter(fragmentActivity, "fragmentActivity");
            Intrinsics.checkNotNullParameter(reminderList, "reminderList");
            newInstance(reminderList).show(fragmentActivity.getSupportFragmentManager(), MyPlanSetReminderFragment.class.getName());
        }
    }

    public MyPlanSetReminderFragment(List<MyPlanReminderModel> reminderList) {
        Intrinsics.checkNotNullParameter(reminderList, "reminderList");
        this.reminderList = reminderList;
    }

    private final void dismissAllowingStateLoss(boolean isRefreshReminderBanner) {
        getMyPlanSharedViewModel().getIsRefreshPlanListTopBanner().setValue(Boolean.valueOf(isRefreshReminderBanner));
        dismissAllowingStateLoss();
    }

    private final void initClickListener() {
        MyplanSetReminderLayoutBinding myplanSetReminderLayoutBinding = this.bindingView;
        MyplanSetReminderLayoutBinding myplanSetReminderLayoutBinding2 = null;
        if (myplanSetReminderLayoutBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bindingView");
            myplanSetReminderLayoutBinding = null;
        }
        myplanSetReminderLayoutBinding.closeIv.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.myplanrevamp.fragments.MyPlanSetReminderFragment$$ExternalSyntheticLambda5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MyPlanSetReminderFragment.initClickListener$lambda$0(this.f$0, view);
            }
        });
        MyplanSetReminderLayoutBinding myplanSetReminderLayoutBinding3 = this.bindingView;
        if (myplanSetReminderLayoutBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bindingView");
            myplanSetReminderLayoutBinding3 = null;
        }
        myplanSetReminderLayoutBinding3.shadowView.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.myplanrevamp.fragments.MyPlanSetReminderFragment$$ExternalSyntheticLambda6
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MyPlanSetReminderFragment.initClickListener$lambda$1(this.f$0, view);
            }
        });
        MyplanSetReminderLayoutBinding myplanSetReminderLayoutBinding4 = this.bindingView;
        if (myplanSetReminderLayoutBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bindingView");
        } else {
            myplanSetReminderLayoutBinding2 = myplanSetReminderLayoutBinding4;
        }
        myplanSetReminderLayoutBinding2.setReminderBtn.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.myplanrevamp.fragments.MyPlanSetReminderFragment$$ExternalSyntheticLambda7
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MyPlanSetReminderFragment.initClickListener$lambda$2(this.f$0, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SensorsDataInstrumented
    public static final void initClickListener$lambda$0(MyPlanSetReminderFragment myPlanSetReminderFragment, View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        myPlanSetReminderFragment.dismissAllowingStateLoss(false);
        SensorsDataAutoTrackHelper.trackViewOnClick(view);
        NBSActionInstrumentation.onClickEventExit();
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SensorsDataInstrumented
    public static final void initClickListener$lambda$1(MyPlanSetReminderFragment myPlanSetReminderFragment, View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        myPlanSetReminderFragment.dismissAllowingStateLoss(false);
        SensorsDataAutoTrackHelper.trackViewOnClick(view);
        NBSActionInstrumentation.onClickEventExit();
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SensorsDataInstrumented
    public static final void initClickListener$lambda$2(MyPlanSetReminderFragment myPlanSetReminderFragment, View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        MyPlanSetReminderViewModel myPlanSetReminderViewModel = myPlanSetReminderFragment.viewModel;
        if (myPlanSetReminderViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            myPlanSetReminderViewModel = null;
        }
        myPlanSetReminderViewModel.handleSaveReminder();
        SensorsDataAutoTrackHelper.trackViewOnClick(view);
        NBSActionInstrumentation.onClickEventExit();
    }

    private final void initView() {
        String pageTitle;
        String settingBtnText;
        MyplanSetReminderLayoutBinding myplanSetReminderLayoutBinding = this.bindingView;
        MyplanSetReminderLayoutBinding myplanSetReminderLayoutBinding2 = null;
        if (myplanSetReminderLayoutBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bindingView");
            myplanSetReminderLayoutBinding = null;
        }
        TextView textView = myplanSetReminderLayoutBinding.reminderTitleTv;
        ReminderSettingConfig myPlanShowTimeReminderConfig = getAcpUtils().getMyPlanShowTimeReminderConfig();
        String str = "";
        if (myPlanShowTimeReminderConfig == null || (pageTitle = myPlanShowTimeReminderConfig.getPageTitle()) == null) {
            pageTitle = "";
        }
        textView.setText(pageTitle);
        MyplanSetReminderLayoutBinding myplanSetReminderLayoutBinding3 = this.bindingView;
        if (myplanSetReminderLayoutBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bindingView");
            myplanSetReminderLayoutBinding3 = null;
        }
        MaterialButton materialButton = myplanSetReminderLayoutBinding3.setReminderBtn;
        ReminderSettingConfig myPlanShowTimeReminderConfig2 = getAcpUtils().getMyPlanShowTimeReminderConfig();
        if (myPlanShowTimeReminderConfig2 != null && (settingBtnText = myPlanShowTimeReminderConfig2.getSettingBtnText()) != null) {
            str = settingBtnText;
        }
        materialButton.setText(str);
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        ACPUtils acpUtils = getAcpUtils();
        MyPlanSetReminderViewModel myPlanSetReminderViewModel = this.viewModel;
        if (myPlanSetReminderViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            myPlanSetReminderViewModel = null;
        }
        this.myPlanSetReminderAdapter = new MyPlanSetReminderAdapter(contextRequireContext, acpUtils, myPlanSetReminderViewModel, new ArrayList());
        MyplanSetReminderLayoutBinding myplanSetReminderLayoutBinding4 = this.bindingView;
        if (myplanSetReminderLayoutBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bindingView");
        } else {
            myplanSetReminderLayoutBinding2 = myplanSetReminderLayoutBinding4;
        }
        myplanSetReminderLayoutBinding2.recyclerView.setAdapter(this.myPlanSetReminderAdapter);
    }

    private final void initViewModel() {
        this.viewModel = (MyPlanSetReminderViewModel) ViewModelProviders.of(requireActivity(), getViewModelFactory()).get(MyPlanSetReminderViewModel.class);
        Lifecycle lifecycle = getLifecycle();
        MyPlanSetReminderViewModel myPlanSetReminderViewModel = this.viewModel;
        MyPlanSetReminderViewModel myPlanSetReminderViewModel2 = null;
        if (myPlanSetReminderViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            myPlanSetReminderViewModel = null;
        }
        lifecycle.addObserver(myPlanSetReminderViewModel);
        MyPlanSetReminderViewModel myPlanSetReminderViewModel3 = this.viewModel;
        if (myPlanSetReminderViewModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
        } else {
            myPlanSetReminderViewModel2 = myPlanSetReminderViewModel3;
        }
        myPlanSetReminderViewModel2.refreshPlanReminderList(this.reminderList);
    }

    private final void observeLiveData() {
        MyPlanSetReminderViewModel myPlanSetReminderViewModel = this.viewModel;
        MyPlanSetReminderViewModel myPlanSetReminderViewModel2 = null;
        if (myPlanSetReminderViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            myPlanSetReminderViewModel = null;
        }
        myPlanSetReminderViewModel.getPlanReminderList().observe(getViewLifecycleOwner(), new MyPlanSetReminderFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.wdpro.myplanrevamp.fragments.MyPlanSetReminderFragment$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return MyPlanSetReminderFragment.observeLiveData$lambda$3(this.f$0, (List) obj);
            }
        }));
        MyPlanSetReminderViewModel myPlanSetReminderViewModel3 = this.viewModel;
        if (myPlanSetReminderViewModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            myPlanSetReminderViewModel3 = null;
        }
        myPlanSetReminderViewModel3.getShowToast().observe(getViewLifecycleOwner(), new MyPlanSetReminderFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.wdpro.myplanrevamp.fragments.MyPlanSetReminderFragment$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return MyPlanSetReminderFragment.observeLiveData$lambda$4(this.f$0, (ToastCopyCase) obj);
            }
        }));
        MyPlanSetReminderViewModel myPlanSetReminderViewModel4 = this.viewModel;
        if (myPlanSetReminderViewModel4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            myPlanSetReminderViewModel4 = null;
        }
        myPlanSetReminderViewModel4.getUpdateSetReminderBtnStatus().observe(getViewLifecycleOwner(), new MyPlanSetReminderFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.wdpro.myplanrevamp.fragments.MyPlanSetReminderFragment$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return MyPlanSetReminderFragment.observeLiveData$lambda$5(this.f$0, (Boolean) obj);
            }
        }));
        MyPlanSetReminderViewModel myPlanSetReminderViewModel5 = this.viewModel;
        if (myPlanSetReminderViewModel5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
        } else {
            myPlanSetReminderViewModel2 = myPlanSetReminderViewModel5;
        }
        myPlanSetReminderViewModel2.getIsSetReminderSuccess().observe(getViewLifecycleOwner(), new MyPlanSetReminderFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.wdpro.myplanrevamp.fragments.MyPlanSetReminderFragment$$ExternalSyntheticLambda4
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return MyPlanSetReminderFragment.observeLiveData$lambda$6(this.f$0, (Boolean) obj);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit observeLiveData$lambda$3(MyPlanSetReminderFragment myPlanSetReminderFragment, List list) {
        MyPlanSetReminderAdapter myPlanSetReminderAdapter = myPlanSetReminderFragment.myPlanSetReminderAdapter;
        if (myPlanSetReminderAdapter != null) {
            Intrinsics.checkNotNull(list);
            myPlanSetReminderAdapter.refreshData(list);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit observeLiveData$lambda$4(MyPlanSetReminderFragment myPlanSetReminderFragment, ToastCopyCase toastCopyCase) {
        if (toastCopyCase != null) {
            myPlanSetReminderFragment.showReminderToast(toastCopyCase.getMessage(), toastCopyCase.getBannerType());
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit observeLiveData$lambda$5(MyPlanSetReminderFragment myPlanSetReminderFragment, Boolean bool) {
        Intrinsics.checkNotNull(bool);
        myPlanSetReminderFragment.setReminderBtnStatus(bool.booleanValue());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit observeLiveData$lambda$6(MyPlanSetReminderFragment myPlanSetReminderFragment, Boolean bool) {
        if (bool.booleanValue()) {
            Intrinsics.checkNotNull(bool);
            myPlanSetReminderFragment.dismissAllowingStateLoss(bool.booleanValue());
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
            attributes.windowAnimations = R.style.bottomFilter_animation;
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
            dialog5.setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: com.disney.wdpro.myplanrevamp.fragments.MyPlanSetReminderFragment$$ExternalSyntheticLambda0
                @Override // android.content.DialogInterface.OnKeyListener
                public final boolean onKey(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
                    return MyPlanSetReminderFragment.setDialogAttributes$lambda$7(this.f$0, dialogInterface, i, keyEvent);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean setDialogAttributes$lambda$7(MyPlanSetReminderFragment myPlanSetReminderFragment, DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
        if (i != 4) {
            return false;
        }
        myPlanSetReminderFragment.dismissAllowingStateLoss(false);
        return true;
    }

    private final void setReminderBtnStatus(boolean isEnabled) {
        MyplanSetReminderLayoutBinding myplanSetReminderLayoutBinding = this.bindingView;
        if (myplanSetReminderLayoutBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bindingView");
            myplanSetReminderLayoutBinding = null;
        }
        myplanSetReminderLayoutBinding.setReminderBtn.setEnabled(isEnabled);
    }

    private final void showReminderToast(String message, MulanBanner.BannerType bannerType) {
        MulanBanner.from(message, getActivity()).setBannerType(bannerType).setAutoCancelTime(3000).withMessageMultiLine().show();
    }

    public final ACPUtils getAcpUtils() {
        ACPUtils aCPUtils = this.acpUtils;
        if (aCPUtils != null) {
            return aCPUtils;
        }
        Intrinsics.throwUninitializedPropertyAccessException("acpUtils");
        return null;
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

    public final MyPlanSharedViewModel getMyPlanSharedViewModel() {
        MyPlanSharedViewModel myPlanSharedViewModel = this.myPlanSharedViewModel;
        if (myPlanSharedViewModel != null) {
            return myPlanSharedViewModel;
        }
        Intrinsics.throwUninitializedPropertyAccessException("myPlanSharedViewModel");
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
        MyplanSetReminderLayoutBinding myplanSetReminderLayoutBindingInflate = MyplanSetReminderLayoutBinding.inflate(inflater, container, false);
        this.bindingView = myplanSetReminderLayoutBindingInflate;
        if (myplanSetReminderLayoutBindingInflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bindingView");
            myplanSetReminderLayoutBindingInflate = null;
        }
        ConstraintLayout root = myplanSetReminderLayoutBindingInflate.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        NBSFragmentSession.fragmentOnCreateViewEnd(this);
        return root;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        getEventBus().unregister(this);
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

    public final void setAcpUtils(ACPUtils aCPUtils) {
        Intrinsics.checkNotNullParameter(aCPUtils, "<set-?>");
        this.acpUtils = aCPUtils;
    }

    public final void setEventBus(StickyEventBus stickyEventBus) {
        Intrinsics.checkNotNullParameter(stickyEventBus, "<set-?>");
        this.eventBus = stickyEventBus;
    }

    public final void setMyPlanSharedViewModel(MyPlanSharedViewModel myPlanSharedViewModel) {
        Intrinsics.checkNotNullParameter(myPlanSharedViewModel, "<set-?>");
        this.myPlanSharedViewModel = myPlanSharedViewModel;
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
