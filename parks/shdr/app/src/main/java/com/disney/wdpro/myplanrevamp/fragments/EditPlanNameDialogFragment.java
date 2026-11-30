package com.disney.wdpro.myplanrevamp.fragments;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.TextView;
import androidx.activity.ComponentActivity;
import androidx.appcompat.widget.AppCompatEditText;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelProviders;
import androidx.lifecycle.viewmodel.CreationExtras;
import com.disney.wdpro.facilityui.R;
import com.disney.wdpro.myplanrevamp.databinding.EditPlanNameLayoutBinding;
import com.disney.wdpro.myplanrevamp.di.MyPlanRevampUIComponentProvider;
import com.disney.wdpro.myplanrevamp.model.NewPlanData;
import com.disney.wdpro.myplanrevamp.page_param.EditPlanPageParam;
import com.disney.wdpro.myplanrevamp.utlis.ButtonClickCallBack;
import com.disney.wdpro.myplanrevamp.utlis.ErrorCodeCallBackUtils;
import com.disney.wdpro.myplanrevamp.viewmodels.EditPlanInfoViewModel;
import com.disney.wdpro.myplanrevamp.viewmodels.MyPlanSharedViewModel;
import com.disney.wdpro.support.acp.ACPUtils;
import com.disney.wdpro.support.acp.model.EditPage;
import com.disney.wdpro.support.acp.model.EditPlanPageInfo;
import com.disney.wdpro.support.util.KeyboardUtil;
import com.disney.wdpro.support.views.MulanTextField;
import com.networkbench.agent.impl.fragmentadapt.FragmentTrackHelper;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.sensorsdata.analytics.android.autotrack.aop.SensorsDataAutoTrackHelper;
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented;
import com.squareup.otto.StickyEventBus;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@NBSInstrumented
@Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\u0018\u0000 >2\u00020\u0001:\u0001>B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0012\u0010\"\u001a\u00020#2\b\u0010$\u001a\u0004\u0018\u00010%H\u0016J$\u0010&\u001a\u00020'2\u0006\u0010(\u001a\u00020)2\b\u0010*\u001a\u0004\u0018\u00010+2\b\u0010$\u001a\u0004\u0018\u00010%H\u0016J\u001a\u0010,\u001a\u00020#2\u0006\u0010-\u001a\u00020'2\b\u0010$\u001a\u0004\u0018\u00010%H\u0016J\b\u0010.\u001a\u00020#H\u0016J\b\u0010/\u001a\u00020#H\u0016J\b\u00100\u001a\u00020#H\u0016J\b\u00101\u001a\u00020#H\u0002J\b\u00102\u001a\u00020#H\u0002J\b\u00103\u001a\u00020#H\u0002J\b\u00104\u001a\u00020#H\u0002J\b\u00105\u001a\u00020#H\u0002J\b\u00106\u001a\u00020#H\u0002J\"\u00107\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u000109\u0012\u0006\u0012\u0004\u0018\u000109082\b\u0010:\u001a\u0004\u0018\u000109H\u0002J\u0010\u0010;\u001a\u00020<2\u0006\u0010=\u001a\u000209H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010\u0006\u001a\u00020\u00078\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001e\u0010\f\u001a\u00020\r8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001e\u0010\u0012\u001a\u00020\u00138\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u001e\u0010\u0018\u001a\u00020\u00198\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\u000e\u0010\u001e\u001a\u00020\u001fX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020!X\u0082.¢\u0006\u0002\n\u0000¨\u0006?"}, d2 = {"Lcom/disney/wdpro/myplanrevamp/fragments/EditPlanNameDialogFragment;", "Landroidx/fragment/app/DialogFragment;", "pageParam", "Lcom/disney/wdpro/myplanrevamp/page_param/EditPlanPageParam;", "<init>", "(Lcom/disney/wdpro/myplanrevamp/page_param/EditPlanPageParam;)V", "eventBus", "Lcom/squareup/otto/StickyEventBus;", "getEventBus", "()Lcom/squareup/otto/StickyEventBus;", "setEventBus", "(Lcom/squareup/otto/StickyEventBus;)V", "viewModelFactory", "Landroidx/lifecycle/ViewModelProvider$Factory;", "getViewModelFactory", "()Landroidx/lifecycle/ViewModelProvider$Factory;", "setViewModelFactory", "(Landroidx/lifecycle/ViewModelProvider$Factory;)V", "acpUtils", "Lcom/disney/wdpro/support/acp/ACPUtils;", "getAcpUtils", "()Lcom/disney/wdpro/support/acp/ACPUtils;", "setAcpUtils", "(Lcom/disney/wdpro/support/acp/ACPUtils;)V", "sharedViewModel", "Lcom/disney/wdpro/myplanrevamp/viewmodels/MyPlanSharedViewModel;", "getSharedViewModel", "()Lcom/disney/wdpro/myplanrevamp/viewmodels/MyPlanSharedViewModel;", "setSharedViewModel", "(Lcom/disney/wdpro/myplanrevamp/viewmodels/MyPlanSharedViewModel;)V", "bindingView", "Lcom/disney/wdpro/myplanrevamp/databinding/EditPlanNameLayoutBinding;", "viewModel", "Lcom/disney/wdpro/myplanrevamp/viewmodels/EditPlanInfoViewModel;", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "onViewCreated", "view", "onStart", "onDestroy", "dismissAllowingStateLoss", "initView", "observeLiveData", "initViewModel", "showKeyboard", "setDialogAttributes", "initClickListener", "checkNewPlanName", "Lkotlin/Pair;", "", "planName", "containsSpecialCharacters", "", "input", "Companion", "shdr-myplan-revamp-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class EditPlanNameDialogFragment extends DialogFragment {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    @Inject
    public ACPUtils acpUtils;
    private EditPlanNameLayoutBinding bindingView;

    @Inject
    public StickyEventBus eventBus;
    private final EditPlanPageParam pageParam;

    @Inject
    public MyPlanSharedViewModel sharedViewModel;
    private EditPlanInfoViewModel viewModel;

    @Inject
    public ViewModelProvider.Factory viewModelFactory;

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u0016\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/myplanrevamp/fragments/EditPlanNameDialogFragment$Companion;", "", "<init>", "()V", "newInstance", "Lcom/disney/wdpro/myplanrevamp/fragments/EditPlanNameDialogFragment;", "pageParam", "Lcom/disney/wdpro/myplanrevamp/page_param/EditPlanPageParam;", "showEditPlanNameDialogFragment", "", "fragmentActivity", "Landroidx/fragment/app/FragmentActivity;", "shdr-myplan-revamp-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final synchronized EditPlanNameDialogFragment newInstance(EditPlanPageParam pageParam) {
            Intrinsics.checkNotNullParameter(pageParam, "pageParam");
            return new EditPlanNameDialogFragment(pageParam);
        }

        public final synchronized void showEditPlanNameDialogFragment(FragmentActivity fragmentActivity, EditPlanPageParam pageParam) {
            Intrinsics.checkNotNullParameter(fragmentActivity, "fragmentActivity");
            Intrinsics.checkNotNullParameter(pageParam, "pageParam");
            new EditPlanNameDialogFragment(pageParam).show(fragmentActivity.getSupportFragmentManager(), EditPlanNameDialogFragment.class.getName());
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.myplanrevamp.fragments.EditPlanNameDialogFragment$showKeyboard$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.myplanrevamp.fragments.EditPlanNameDialogFragment$showKeyboard$1", f = "EditPlanNameDialogFragment.kt", l = {142, 148}, m = "invokeSuspend")
    static final class AnonymousClass1 extends SuspendLambda implements Function2 {
        int label;

        AnonymousClass1(Continuation continuation) {
            super(2, continuation);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void invokeSuspend$lambda$0(EditPlanNameDialogFragment editPlanNameDialogFragment) {
            Rect rect = new Rect();
            EditPlanNameLayoutBinding editPlanNameLayoutBinding = editPlanNameDialogFragment.bindingView;
            EditPlanNameLayoutBinding editPlanNameLayoutBinding2 = null;
            if (editPlanNameLayoutBinding == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bindingView");
                editPlanNameLayoutBinding = null;
            }
            editPlanNameLayoutBinding.getRoot().getWindowVisibleDisplayFrame(rect);
            EditPlanNameLayoutBinding editPlanNameLayoutBinding3 = editPlanNameDialogFragment.bindingView;
            if (editPlanNameLayoutBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bindingView");
                editPlanNameLayoutBinding3 = null;
            }
            if (editPlanNameLayoutBinding3.getRoot().getHeight() - (rect.bottom - rect.top) == 0) {
                EditPlanNameLayoutBinding editPlanNameLayoutBinding4 = editPlanNameDialogFragment.bindingView;
                if (editPlanNameLayoutBinding4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("bindingView");
                } else {
                    editPlanNameLayoutBinding2 = editPlanNameLayoutBinding4;
                }
                editPlanNameLayoutBinding2.planNameTf.getInnerEditText().clearFocus();
            }
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return EditPlanNameDialogFragment.this.new AnonymousClass1(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:35:0x00b6, code lost:
        
            if (kotlinx.coroutines.DelayKt.delay(80, r8) == r0) goto L36;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r9) throws java.lang.Throwable {
            /*
                Method dump skipped, instruction units count: 237
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.disney.wdpro.myplanrevamp.fragments.EditPlanNameDialogFragment.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public EditPlanNameDialogFragment(EditPlanPageParam pageParam) {
        Intrinsics.checkNotNullParameter(pageParam, "pageParam");
        this.pageParam = pageParam;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Pair checkNewPlanName(String planName) {
        String planNameTooLongToast;
        EditPlanPageInfo editPlanPageInfo;
        String notSupportSpecialCharactersToast;
        EditPage editPage;
        EditPlanPageInfo editPlanPageInfo2;
        if (planName == null || planName.length() == 0) {
            return new Pair(null, null);
        }
        String str = "";
        if (planName.length() <= 15 || (editPage = getAcpUtils().getEditPage()) == null || (editPlanPageInfo2 = editPage.getEditPlanPageInfo()) == null || (planNameTooLongToast = editPlanPageInfo2.getPlanNameTooLongToast()) == null) {
            planNameTooLongToast = "";
        }
        if (containsSpecialCharacters(planName)) {
            EditPage editPage2 = getAcpUtils().getEditPage();
            if (editPage2 != null && (editPlanPageInfo = editPage2.getEditPlanPageInfo()) != null && (notSupportSpecialCharactersToast = editPlanPageInfo.getNotSupportSpecialCharactersToast()) != null) {
                str = notSupportSpecialCharactersToast;
            }
            planNameTooLongToast = str;
        }
        return new Pair(planNameTooLongToast, planName);
    }

    private final boolean containsSpecialCharacters(String input) {
        return new Regex("[^\\p{L}\\p{N}\\-_,，.!！?？(（）):;'{}\\u3000-\\u303F ]").containsMatchIn(input);
    }

    private final void initClickListener() {
        EditPlanNameLayoutBinding editPlanNameLayoutBinding = this.bindingView;
        EditPlanNameLayoutBinding editPlanNameLayoutBinding2 = null;
        if (editPlanNameLayoutBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bindingView");
            editPlanNameLayoutBinding = null;
        }
        editPlanNameLayoutBinding.shadowView.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.myplanrevamp.fragments.EditPlanNameDialogFragment$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                EditPlanNameDialogFragment.initClickListener$lambda$3(this.f$0, view);
            }
        });
        EditPlanNameLayoutBinding editPlanNameLayoutBinding3 = this.bindingView;
        if (editPlanNameLayoutBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bindingView");
            editPlanNameLayoutBinding3 = null;
        }
        editPlanNameLayoutBinding3.closeIv.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.myplanrevamp.fragments.EditPlanNameDialogFragment$$ExternalSyntheticLambda2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                EditPlanNameDialogFragment.initClickListener$lambda$4(this.f$0, view);
            }
        });
        EditPlanNameLayoutBinding editPlanNameLayoutBinding4 = this.bindingView;
        if (editPlanNameLayoutBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bindingView");
            editPlanNameLayoutBinding4 = null;
        }
        editPlanNameLayoutBinding4.planNameTf.addTextChangedListener(new TextWatcher() { // from class: com.disney.wdpro.myplanrevamp.fragments.EditPlanNameDialogFragment$initClickListener$$inlined$doOnTextChanged$1
            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable s) {
                Intrinsics.checkNotNullParameter(s, "s");
            }

            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence text, int start, int count, int after) {
                Intrinsics.checkNotNullParameter(text, "text");
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence text, int start, int before, int count) {
                Intrinsics.checkNotNullParameter(text, "text");
                Pair pairCheckNewPlanName = this.this$0.checkNewPlanName(StringsKt.trim(text.toString()).toString());
                EditPlanNameLayoutBinding editPlanNameLayoutBinding5 = this.this$0.bindingView;
                String str = null;
                if (editPlanNameLayoutBinding5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("bindingView");
                    editPlanNameLayoutBinding5 = null;
                }
                MulanTextField mulanTextField = editPlanNameLayoutBinding5.planNameTf;
                CharSequence charSequence = (CharSequence) pairCheckNewPlanName.getFirst();
                if (charSequence != null && charSequence.length() != 0) {
                    str = (String) pairCheckNewPlanName.getFirst();
                }
                mulanTextField.setErrorText(str);
            }
        });
        EditPlanNameLayoutBinding editPlanNameLayoutBinding5 = this.bindingView;
        if (editPlanNameLayoutBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bindingView");
            editPlanNameLayoutBinding5 = null;
        }
        editPlanNameLayoutBinding5.planNameTf.setOnTailingClickListener(new Function0() { // from class: com.disney.wdpro.myplanrevamp.fragments.EditPlanNameDialogFragment$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: invoke */
            public final Object mo3339invoke() {
                return EditPlanNameDialogFragment.initClickListener$lambda$6(this.f$0);
            }
        });
        EditPlanNameLayoutBinding editPlanNameLayoutBinding6 = this.bindingView;
        if (editPlanNameLayoutBinding6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bindingView");
        } else {
            editPlanNameLayoutBinding2 = editPlanNameLayoutBinding6;
        }
        editPlanNameLayoutBinding2.planNameTf.getInnerEditText().setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: com.disney.wdpro.myplanrevamp.fragments.EditPlanNameDialogFragment$$ExternalSyntheticLambda4
            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
                return EditPlanNameDialogFragment.initClickListener$lambda$7(textView, i, keyEvent);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SensorsDataInstrumented
    public static final void initClickListener$lambda$3(EditPlanNameDialogFragment editPlanNameDialogFragment, View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        editPlanNameDialogFragment.dismissAllowingStateLoss();
        SensorsDataAutoTrackHelper.trackViewOnClick(view);
        NBSActionInstrumentation.onClickEventExit();
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SensorsDataInstrumented
    public static final void initClickListener$lambda$4(EditPlanNameDialogFragment editPlanNameDialogFragment, View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        editPlanNameDialogFragment.dismissAllowingStateLoss();
        SensorsDataAutoTrackHelper.trackViewOnClick(view);
        NBSActionInstrumentation.onClickEventExit();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit initClickListener$lambda$6(EditPlanNameDialogFragment editPlanNameDialogFragment) {
        EditPlanNameLayoutBinding editPlanNameLayoutBinding = editPlanNameDialogFragment.bindingView;
        EditPlanInfoViewModel editPlanInfoViewModel = null;
        if (editPlanNameLayoutBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bindingView");
            editPlanNameLayoutBinding = null;
        }
        Pair pairCheckNewPlanName = editPlanNameDialogFragment.checkNewPlanName(StringsKt.trim(editPlanNameLayoutBinding.planNameTf.getText()).toString());
        CharSequence charSequence = (CharSequence) pairCheckNewPlanName.getSecond();
        if (charSequence != null && charSequence.length() != 0) {
            EditPlanInfoViewModel editPlanInfoViewModel2 = editPlanNameDialogFragment.viewModel;
            if (editPlanInfoViewModel2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            } else {
                editPlanInfoViewModel = editPlanInfoViewModel2;
            }
            editPlanInfoViewModel.callEditPlanNameService((String) pairCheckNewPlanName.getSecond());
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean initClickListener$lambda$7(TextView textView, int i, KeyEvent keyEvent) {
        return i == 6;
    }

    private final void initView() {
        String editPlanNameTitle;
        EditPlanPageInfo editPlanPageInfo;
        String planNameTitle;
        EditPlanPageInfo editPlanPageInfo2;
        EditPlanNameLayoutBinding editPlanNameLayoutBinding = this.bindingView;
        EditPlanNameLayoutBinding editPlanNameLayoutBinding2 = null;
        if (editPlanNameLayoutBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bindingView");
            editPlanNameLayoutBinding = null;
        }
        TextView textView = editPlanNameLayoutBinding.titleTv;
        EditPage editPage = getAcpUtils().getEditPage();
        String str = "";
        if (editPage == null || (editPlanPageInfo2 = editPage.getEditPlanPageInfo()) == null || (editPlanNameTitle = editPlanPageInfo2.getEditPlanNameTitle()) == null) {
            editPlanNameTitle = "";
        }
        textView.setText(editPlanNameTitle);
        EditPlanNameLayoutBinding editPlanNameLayoutBinding3 = this.bindingView;
        if (editPlanNameLayoutBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bindingView");
            editPlanNameLayoutBinding3 = null;
        }
        AppCompatEditText innerEditText = editPlanNameLayoutBinding3.planNameTf.getInnerEditText();
        String planName = this.pageParam.getPlanName();
        if (planName == null) {
            planName = "";
        }
        innerEditText.setText(planName);
        EditPlanNameLayoutBinding editPlanNameLayoutBinding4 = this.bindingView;
        if (editPlanNameLayoutBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bindingView");
            editPlanNameLayoutBinding4 = null;
        }
        editPlanNameLayoutBinding4.contentLl.setVisibility(8);
        EditPlanNameLayoutBinding editPlanNameLayoutBinding5 = this.bindingView;
        if (editPlanNameLayoutBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bindingView");
            editPlanNameLayoutBinding5 = null;
        }
        MulanTextField mulanTextField = editPlanNameLayoutBinding5.planNameTf;
        EditPage editPage2 = getAcpUtils().getEditPage();
        if (editPage2 != null && (editPlanPageInfo = editPage2.getEditPlanPageInfo()) != null && (planNameTitle = editPlanPageInfo.getPlanNameTitle()) != null) {
            str = planNameTitle;
        }
        mulanTextField.setLabelText(str);
        EditPlanNameLayoutBinding editPlanNameLayoutBinding6 = this.bindingView;
        if (editPlanNameLayoutBinding6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bindingView");
            editPlanNameLayoutBinding6 = null;
        }
        editPlanNameLayoutBinding6.planNameTf.getInnerEditText().setSingleLine();
        EditPlanNameLayoutBinding editPlanNameLayoutBinding7 = this.bindingView;
        if (editPlanNameLayoutBinding7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bindingView");
            editPlanNameLayoutBinding7 = null;
        }
        editPlanNameLayoutBinding7.planNameTf.getInnerEditText().setInputType(1);
        EditPlanNameLayoutBinding editPlanNameLayoutBinding8 = this.bindingView;
        if (editPlanNameLayoutBinding8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bindingView");
        } else {
            editPlanNameLayoutBinding2 = editPlanNameLayoutBinding8;
        }
        editPlanNameLayoutBinding2.planNameTf.getInnerEditText().setImeOptions(6);
    }

    private final void initViewModel() {
        EditPlanInfoViewModel editPlanInfoViewModel = (EditPlanInfoViewModel) ViewModelProviders.of(requireActivity(), getViewModelFactory()).get(EditPlanInfoViewModel.class);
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

    private final void observeLiveData() {
        EditPlanInfoViewModel editPlanInfoViewModel = this.viewModel;
        if (editPlanInfoViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            editPlanInfoViewModel = null;
        }
        editPlanInfoViewModel.getChangeEditErrorText().observe(getViewLifecycleOwner(), new EditPlanNameDialogFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.wdpro.myplanrevamp.fragments.EditPlanNameDialogFragment$$ExternalSyntheticLambda5
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return EditPlanNameDialogFragment.observeLiveData$lambda$0(this.f$0, (String) obj);
            }
        }));
        getSharedViewModel().getShowDialogForEditName().observe(getViewLifecycleOwner(), new EditPlanNameDialogFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.wdpro.myplanrevamp.fragments.EditPlanNameDialogFragment$$ExternalSyntheticLambda6
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return EditPlanNameDialogFragment.observeLiveData$lambda$1(this.f$0, (Boolean) obj);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit observeLiveData$lambda$0(EditPlanNameDialogFragment editPlanNameDialogFragment, String str) {
        EditPlanNameLayoutBinding editPlanNameLayoutBinding = editPlanNameDialogFragment.bindingView;
        if (editPlanNameLayoutBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bindingView");
            editPlanNameLayoutBinding = null;
        }
        editPlanNameLayoutBinding.planNameTf.setErrorText(str);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit observeLiveData$lambda$1(final EditPlanNameDialogFragment editPlanNameDialogFragment, Boolean bool) {
        if (!Intrinsics.areEqual(bool, Boolean.TRUE)) {
            return Unit.INSTANCE;
        }
        editPlanNameDialogFragment.getSharedViewModel().getShowDialogForEditName().setValue(Boolean.FALSE);
        ErrorCodeCallBackUtils errorCodeCallBackUtils = ErrorCodeCallBackUtils.INSTANCE;
        Context contextRequireContext = editPlanNameDialogFragment.requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        errorCodeCallBackUtils.showDialogErrorCodeForPlanDateHasBeforeCurrentDay(contextRequireContext, editPlanNameDialogFragment.getAcpUtils(), new ButtonClickCallBack() { // from class: com.disney.wdpro.myplanrevamp.fragments.EditPlanNameDialogFragment$observeLiveData$2$1
            @Override // com.disney.wdpro.myplanrevamp.utlis.ButtonClickCallBack
            public void clickPositiveButton() {
                this.this$0.getSharedViewModel().getNewPlanData().setValue(new NewPlanData("", "", ""));
                this.this$0.requireActivity().finish();
            }
        });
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
            dialog5.setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: com.disney.wdpro.myplanrevamp.fragments.EditPlanNameDialogFragment$$ExternalSyntheticLambda0
                @Override // android.content.DialogInterface.OnKeyListener
                public final boolean onKey(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
                    return EditPlanNameDialogFragment.setDialogAttributes$lambda$2(this.f$0, dialogInterface, i, keyEvent);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean setDialogAttributes$lambda$2(EditPlanNameDialogFragment editPlanNameDialogFragment, DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
        if (i != 4) {
            return false;
        }
        editPlanNameDialogFragment.dismissAllowingStateLoss();
        return true;
    }

    private final void showKeyboard() {
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), null, null, new AnonymousClass1(null), 3, null);
    }

    @Override // androidx.fragment.app.DialogFragment
    public void dismissAllowingStateLoss() {
        EditPlanNameLayoutBinding editPlanNameLayoutBinding = this.bindingView;
        if (editPlanNameLayoutBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bindingView");
            editPlanNameLayoutBinding = null;
        }
        KeyboardUtil.hideKeyboard(editPlanNameLayoutBinding.planNameTf.getInnerEditText());
        super.dismissAllowingStateLoss();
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
        EditPlanNameLayoutBinding editPlanNameLayoutBindingInflate = EditPlanNameLayoutBinding.inflate(inflater, container, false);
        this.bindingView = editPlanNameLayoutBindingInflate;
        if (editPlanNameLayoutBindingInflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bindingView");
            editPlanNameLayoutBindingInflate = null;
        }
        ConstraintLayout root = editPlanNameLayoutBindingInflate.getRoot();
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
        showKeyboard();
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

    public final void setSharedViewModel(MyPlanSharedViewModel myPlanSharedViewModel) {
        Intrinsics.checkNotNullParameter(myPlanSharedViewModel, "<set-?>");
        this.sharedViewModel = myPlanSharedViewModel;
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
