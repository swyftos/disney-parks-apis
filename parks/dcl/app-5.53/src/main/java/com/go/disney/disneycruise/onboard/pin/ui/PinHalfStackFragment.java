package com.go.disney.disneycruise.onboard.pin.ui;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.os.Handler;
import android.view.KeyEvent;
import android.view.View;
import android.widget.RelativeLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelProviders;
import com.disney.wdpro.R;
import com.disney.wdpro.support.util.KeyboardUtil;
import com.go.disney.disneycruise.R$id;
import com.go.disney.disneycruise.R$string;
import com.go.disney.disneycruise.R$style;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.common.adapter.ButtonsLayoutViewRM;
import com.go.disney.disneycruise.common.adapter.PurchasePinViewRM;
import com.go.disney.disneycruise.common.model.Analytics;
import com.go.disney.disneycruise.common.model.AssemblyButtonModel;
import com.go.disney.disneycruise.common.model.PurchasePinModel;
import com.go.disney.disneycruise.common.model.PurchasePinViewState;
import com.go.disney.disneycruise.common.model.RoundedButtonActionModel;
import com.go.disney.disneycruise.common.model.RoundedButtonModel;
import com.go.disney.disneycruise.common.model.RoundedButtonViewState;
import com.go.disney.disneycruise.halfstack.HalfStackDialogFragment;
import com.go.disney.disneycruise.halfstack.adapter.delegates.HalfStackListener;
import com.go.disney.disneycruise.onboard.analytics.AnalyticsConstants;
import com.go.disney.disneycruise.onboard.pin.data.model.ForbiddenError;
import com.go.disney.disneycruise.onboard.pin.data.model.InternalServerError;
import com.go.disney.disneycruise.onboard.pin.data.model.LockedError;
import com.go.disney.disneycruise.onboard.pin.data.model.NotFoundError;
import com.go.disney.disneycruise.onboard.pin.data.model.PinHalfStackErrorState;
import com.go.disney.disneycruise.onboard.pin.data.model.UnknownError;
import com.go.disney.disneycruise.onboard.pin.di.DclOnBoardPinComponentProvider;
import com.go.disney.disneycruise.onboard.pin.ui.view.Loading;
import com.go.disney.disneycruise.onboard.pin.ui.view.PinError;
import com.go.disney.disneycruise.onboard.pin.ui.view.PinHalfViewState;
import com.go.disney.disneycruise.onboard.pin.ui.view.PinSuccess;
import com.go.disney.disneycruise.onboard.pin.ui.viewmodel.PinHalfStackViewModel;
import com.go.disney.disneycruise.pinentry.model.PinHalfStackData;
import com.go.disney.disneycruise.util.AccessibilityUtils;
import com.go.disney.disneycruise.util.PinHalfStackUIUtils;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

/* JADX INFO: compiled from: PinHalfStackFragment.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0007\u0018\u0000 :2\u00020\u00012\u00020\u00022\u00020\u0003:\u0001:B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0012\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017H\u0016J\u0012\u0010\u0018\u001a\u00020\u00192\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017H\u0016J\u001a\u0010\u001a\u001a\u00020\u00152\u0006\u0010\u001b\u001a\u00020\u001c2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017H\u0016J\b\u0010\u001d\u001a\u00020\u0015H\u0002J\u0010\u0010\u001e\u001a\u00020\u00152\u0006\u0010\u001f\u001a\u00020 H\u0002J\b\u0010!\u001a\u00020\u0015H\u0016J\u0010\u0010\"\u001a\u00020\u00152\u0006\u0010#\u001a\u00020$H\u0016J\b\u0010%\u001a\u00020\u0015H\u0016J\u0018\u0010&\u001a\u00020\u00152\u0006\u0010'\u001a\u00020(2\u0006\u0010)\u001a\u00020$H\u0002J+\u0010*\u001a\u00020\u00152\b\u0010+\u001a\u0004\u0018\u00010,2\b\u0010-\u001a\u0004\u0018\u00010,2\b\u0010.\u001a\u0004\u0018\u00010$H\u0002¢\u0006\u0002\u0010/J\u0006\u00100\u001a\u00020\u0015J\u0012\u00101\u001a\u00020\u00152\b\u00102\u001a\u0004\u0018\u00010,H\u0002J\b\u00103\u001a\u00020\u0015H\u0002J\b\u00104\u001a\u00020\u0015H\u0002J\u0012\u00105\u001a\u00020\u00152\b\u00106\u001a\u0004\u0018\u000107H\u0016J\b\u00108\u001a\u00020\u0015H\u0016J\b\u00109\u001a\u00020\u0015H\u0016R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\f\u001a\u00020\r8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u000e\u0010\u000fR\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006;"}, d2 = {"Lcom/go/disney/disneycruise/onboard/pin/ui/PinHalfStackFragment;", "Lcom/go/disney/disneycruise/halfstack/HalfStackDialogFragment;", "Lcom/disney/wdpro/support/util/KeyboardUtil$OnKeyboardVisibilityChangedListener;", "Lcom/go/disney/disneycruise/halfstack/adapter/delegates/HalfStackListener;", "<init>", "()V", "viewModelFactory", "Landroidx/lifecycle/ViewModelProvider$Factory;", "keyboardUtils", "Lcom/disney/wdpro/support/util/KeyboardUtil;", "interactionListener", "Lcom/go/disney/disneycruise/onboard/pin/ui/PinHalfStackListener;", "viewModel", "Lcom/go/disney/disneycruise/onboard/pin/ui/viewmodel/PinHalfStackViewModel;", "getViewModel", "()Lcom/go/disney/disneycruise/onboard/pin/ui/viewmodel/PinHalfStackViewModel;", "viewModel$delegate", "Lkotlin/Lazy;", "onKeyListener", "Landroid/content/DialogInterface$OnKeyListener;", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "onCreateDialog", "Landroid/app/Dialog;", "onViewCreated", "view", "Landroid/view/View;", "handlePinViewState", "handlePinErrorState", "errorState", "Lcom/go/disney/disneycruise/onboard/pin/data/model/PinHalfStackErrorState;", "showNetworkErrorBanner", "onKeyboardVisibilityChanged", "isVisible", "", "onDestroy", "updateFooterCta", "buttonIndex", "", "isEnabled", "updateContentView", "pinText", "", "errorText", "isLocalError", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;)V", "showLoaderWheel", "hideLoaderWheel", "pin", "onBackgroundClick", "onBackButtonClick", "onItemClicked", "item", "", "onDismissHalfStack", "onSaveInstanceStateHalfStack", "Companion", "dcl-onboard-pin_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
@SourceDebugExtension({"SMAP\nPinHalfStackFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PinHalfStackFragment.kt\ncom/go/disney/disneycruise/onboard/pin/ui/PinHalfStackFragment\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 ViewModelExtensions.kt\ncom/go/disney/disneycruise/common/ext/ViewModelExtensionsKt\n+ 5 ViewModelExtensions.kt\ncom/go/disney/disneycruise/common/ext/ViewModelExtensionsKt$getViewModel$1\n*L\n1#1,322:1\n1#2:323\n808#3,11:324\n808#3,11:335\n11#4,3:346\n14#4:350\n11#5:349\n*S KotlinDebug\n*F\n+ 1 PinHalfStackFragment.kt\ncom/go/disney/disneycruise/onboard/pin/ui/PinHalfStackFragment\n*L\n217#1:324,11\n226#1:335,11\n62#1:346,3\n62#1:350\n62#1:349\n*E\n"})
public final class PinHalfStackFragment extends HalfStackDialogFragment implements KeyboardUtil.OnKeyboardVisibilityChangedListener, HalfStackListener {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final long DIALOG_ON_KEY_LISTENER_ATTACH_DELAY = 500;
    private PinHalfStackListener interactionListener;
    private KeyboardUtil keyboardUtils;
    private ViewModelProvider.Factory viewModelFactory;

    /* JADX INFO: renamed from: viewModel$delegate, reason: from kotlin metadata */
    private final Lazy viewModel = LazyKt.lazy(new Function0() { // from class: com.go.disney.disneycruise.onboard.pin.ui.PinHalfStackFragment$$ExternalSyntheticLambda2
        public final Object invoke() {
            return PinHalfStackFragment.viewModel_delegate$lambda$0(this.f$0);
        }
    });
    private final DialogInterface.OnKeyListener onKeyListener = new DialogInterface.OnKeyListener() { // from class: com.go.disney.disneycruise.onboard.pin.ui.PinHalfStackFragment$$ExternalSyntheticLambda3
        @Override // android.content.DialogInterface.OnKeyListener
        public final boolean onKey(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
            return PinHalfStackFragment.onKeyListener$lambda$1(this.f$0, dialogInterface, i, keyEvent);
        }
    };

    @Override // com.go.disney.disneycruise.halfstack.adapter.delegates.HalfStackListener
    public void onDismissHalfStack() {
    }

    @Override // com.go.disney.disneycruise.halfstack.adapter.delegates.HalfStackListener
    public void onSaveInstanceStateHalfStack() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final PinHalfStackViewModel getViewModel() {
        return (PinHalfStackViewModel) this.viewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final PinHalfStackViewModel viewModel_delegate$lambda$0(PinHalfStackFragment pinHalfStackFragment) {
        ViewModelProvider.Factory factory = pinHalfStackFragment.viewModelFactory;
        if (factory == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModelFactory");
            factory = null;
        }
        return (PinHalfStackViewModel) ViewModelProviders.of(pinHalfStackFragment, factory).get(PinHalfStackViewModel.class);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean onKeyListener$lambda$1(PinHalfStackFragment pinHalfStackFragment, DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
        if (i != 4) {
            return true;
        }
        pinHalfStackFragment.onBackButtonClick();
        return true;
    }

    @Override // com.go.disney.disneycruise.halfstack.HalfStackDialogFragment
    public void onCreate(Bundle savedInstanceState) throws IllegalAccessException {
        PinHalfStackListener pinHalfStackListener;
        super.onCreate(savedInstanceState);
        if (getParentFragment() instanceof PinHalfStackListener) {
            Fragment parentFragment = getParentFragment();
            Intrinsics.checkNotNull(parentFragment, "null cannot be cast to non-null type com.go.disney.disneycruise.onboard.pin.ui.PinHalfStackListener");
            pinHalfStackListener = (PinHalfStackListener) parentFragment;
        } else if (getActivity() instanceof PinHalfStackListener) {
            FragmentActivity activity = getActivity();
            Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type com.go.disney.disneycruise.onboard.pin.ui.PinHalfStackListener");
            pinHalfStackListener = (PinHalfStackListener) activity;
        } else {
            pinHalfStackListener = null;
        }
        this.interactionListener = pinHalfStackListener;
        FragmentActivity activity2 = getActivity();
        Object application = activity2 != null ? activity2.getApplication() : null;
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.go.disney.disneycruise.onboard.pin.di.DclOnBoardPinComponentProvider");
        this.viewModelFactory = ((DclOnBoardPinComponentProvider) application).getDclOnboardPinComponent().provideDclOnboardPinViewModelFactory();
    }

    @Override // com.go.disney.disneycruise.halfstack.HalfStackDialogFragment
    public Dialog onCreateDialog(Bundle savedInstanceState) {
        FragmentActivity activity = getActivity();
        if (activity != null) {
            KeyboardUtil keyboardUtil = new KeyboardUtil(activity, this);
            keyboardUtil.register();
            this.keyboardUtils = keyboardUtil;
        }
        BottomSheetDialog bottomSheetDialogOnCreateDialog = super.onCreateDialog(savedInstanceState);
        Intrinsics.checkNotNull(bottomSheetDialogOnCreateDialog, "null cannot be cast to non-null type com.google.android.material.bottomsheet.BottomSheetDialog");
        BottomSheetDialog bottomSheetDialog = bottomSheetDialogOnCreateDialog;
        bottomSheetDialog.setOnShowListener(new DialogInterface.OnShowListener() { // from class: com.go.disney.disneycruise.onboard.pin.ui.PinHalfStackFragment$$ExternalSyntheticLambda4
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                PinHalfStackFragment.onCreateDialog$lambda$6$lambda$5(this.f$0, dialogInterface);
            }
        });
        bottomSheetDialog.setOnKeyListener(this.onKeyListener);
        return bottomSheetDialog;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreateDialog$lambda$6$lambda$5(final PinHalfStackFragment pinHalfStackFragment, DialogInterface dialogInterface) {
        Intrinsics.checkNotNull(dialogInterface, "null cannot be cast to non-null type com.google.android.material.bottomsheet.BottomSheetDialog");
        View viewFindViewById = ((BottomSheetDialog) dialogInterface).findViewById(R.id.touch_outside);
        if (viewFindViewById != null) {
            viewFindViewById.setOnClickListener(new View.OnClickListener() { // from class: com.go.disney.disneycruise.onboard.pin.ui.PinHalfStackFragment$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.f$0.onBackgroundClick();
                }
            });
        }
    }

    @Override // com.go.disney.disneycruise.halfstack.HalfStackDialogFragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        view.getRootView().setImportantForAccessibility(2);
        RelativeLayout relativeLayout = (RelativeLayout) view.findViewById(R$id.actionSheetContainer);
        if (relativeLayout != null) {
            relativeLayout.setImportantForAccessibility(2);
        }
        handlePinViewState();
    }

    /* JADX INFO: renamed from: com.go.disney.disneycruise.onboard.pin.ui.PinHalfStackFragment$handlePinViewState$1, reason: invalid class name */
    /* JADX INFO: compiled from: PinHalfStackFragment.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    @DebugMetadata(c = "com.go.disney.disneycruise.onboard.pin.ui.PinHalfStackFragment$handlePinViewState$1", f = "PinHalfStackFragment.kt", i = {}, l = {109}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PinHalfStackFragment.this.new AnonymousClass1(continuation);
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX INFO: renamed from: com.go.disney.disneycruise.onboard.pin.ui.PinHalfStackFragment$handlePinViewState$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: PinHalfStackFragment.kt */
        @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "state", "Lcom/go/disney/disneycruise/onboard/pin/ui/view/PinHalfViewState;"}, k = 3, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
        @DebugMetadata(c = "com.go.disney.disneycruise.onboard.pin.ui.PinHalfStackFragment$handlePinViewState$1$1", f = "PinHalfStackFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        static final class C00481 extends SuspendLambda implements Function2<PinHalfViewState, Continuation<? super Unit>, Object> {
            /* synthetic */ Object L$0;
            int label;
            final /* synthetic */ PinHalfStackFragment this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C00481(PinHalfStackFragment pinHalfStackFragment, Continuation<? super C00481> continuation) {
                super(2, continuation);
                this.this$0 = pinHalfStackFragment;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                C00481 c00481 = new C00481(this.this$0, continuation);
                c00481.L$0 = obj;
                return c00481;
            }

            public final Object invoke(PinHalfViewState pinHalfViewState, Continuation<? super Unit> continuation) {
                return create(pinHalfViewState, continuation).invokeSuspend(Unit.INSTANCE);
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
            public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                PinHalfViewState pinHalfViewState = (PinHalfViewState) this.L$0;
                if (Intrinsics.areEqual(pinHalfViewState, Loading.INSTANCE)) {
                    this.this$0.showLoaderWheel();
                } else if (pinHalfViewState instanceof PinSuccess) {
                    this.this$0.hideLoaderWheel(((PinSuccess) pinHalfViewState).getPin());
                    PinHalfStackListener pinHalfStackListener = this.this$0.interactionListener;
                    if (pinHalfStackListener != null) {
                        pinHalfStackListener.onPinAuthSuccess();
                    }
                } else if (pinHalfViewState instanceof PinError) {
                    PinError pinError = (PinError) pinHalfViewState;
                    this.this$0.hideLoaderWheel(pinError.getErrorState().getPin());
                    this.this$0.handlePinErrorState(pinError.getErrorState());
                }
                return Unit.INSTANCE;
            }
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Flow<PinHalfViewState> pinViewState = PinHalfStackFragment.this.getViewModel().getPinViewState();
                C00481 c00481 = new C00481(PinHalfStackFragment.this, null);
                this.label = 1;
                if (FlowKt.collectLatest(pinViewState, c00481, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    private final void handlePinViewState() {
        LifecycleOwnerKt.getLifecycleScope(this).launchWhenCreated(new AnonymousClass1(null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void handlePinErrorState(PinHalfStackErrorState errorState) throws NoWhenBranchMatchedException {
        if (errorState instanceof ForbiddenError) {
            updateContentView(((ForbiddenError) errorState).getPin(), getString(R$string.error_enter_valid_pin_number), Boolean.TRUE);
            getViewModel().trackAction(new Analytics(null, "", AnalyticsConstants.PIN_HALF_STACK_INVALID_PIN, MapsKt.mapOf(TuplesKt.to("link.category=", AnalyticsConstants.PAYMENT_METHOD_ACTION))));
            return;
        }
        if (errorState instanceof LockedError) {
            updateContentView(((LockedError) errorState).getPin(), getString(R$string.error_too_many_attempts), Boolean.TRUE);
            getViewModel().trackAction(new Analytics(null, "", AnalyticsConstants.PIN_HALF_STACK_ACCOUNT_LOCKED, MapsKt.mapOf(TuplesKt.to("link.category=", AnalyticsConstants.PAYMENT_METHOD_ACTION))));
            PinHalfStackListener pinHalfStackListener = this.interactionListener;
            if (pinHalfStackListener != null) {
                pinHalfStackListener.showGuestServiceAlertOnPinAuthError();
                return;
            }
            return;
        }
        if (!(errorState instanceof NotFoundError) && !(errorState instanceof InternalServerError) && !(errorState instanceof UnknownError)) {
            throw new NoWhenBranchMatchedException();
        }
        showServiceErrorBanner(null, getString(R$string.general_service_message_error));
        updateContentView(errorState.getPin(), getString(R$string.error_enter_valid_pin_number), Boolean.TRUE);
        getViewModel().trackAction(new Analytics(null, "", AnalyticsConstants.PIN_HALF_STACK_SERVICE_ERROR, MapsKt.mapOf(TuplesKt.to("link.category=", AnalyticsConstants.PAYMENT_METHOD_ACTION))));
    }

    @Override // com.go.disney.disneycruise.halfstack.HalfStackDialogFragment
    public void showNetworkErrorBanner() {
        super.showNetworkErrorBanner();
        getViewModel().trackAction(new Analytics(null, "", AnalyticsConstants.PIN_HALF_STACK_CONNECTION_ERROR, MapsKt.mapOf(TuplesKt.to("link.category=", AnalyticsConstants.PAYMENT_METHOD_ACTION))));
    }

    public void onKeyboardVisibilityChanged(boolean isVisible) {
        if (isVisible) {
            Dialog dialog = getDialog();
            if (dialog != null) {
                dialog.setOnKeyListener(null);
                return;
            }
            return;
        }
        new Handler().postDelayed(new Runnable() { // from class: com.go.disney.disneycruise.onboard.pin.ui.PinHalfStackFragment$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                PinHalfStackFragment.onKeyboardVisibilityChanged$lambda$7(this.f$0);
            }
        }, 500L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onKeyboardVisibilityChanged$lambda$7(PinHalfStackFragment pinHalfStackFragment) {
        Dialog dialog = pinHalfStackFragment.getDialog();
        if (dialog != null) {
            dialog.setOnKeyListener(pinHalfStackFragment.onKeyListener);
        }
    }

    public void onDestroy() {
        super/*androidx.fragment.app.Fragment*/.onDestroy();
        KeyboardUtil keyboardUtil = this.keyboardUtils;
        if (keyboardUtil != null) {
            keyboardUtil.unregister();
        }
    }

    private final void updateFooterCta(int buttonIndex, boolean isEnabled) {
        List<RoundedButtonViewState> buttonStates;
        List items = getAdapterFooter().getItems();
        Intrinsics.checkNotNullExpressionValue(items, "getItems(...)");
        ArrayList arrayList = new ArrayList();
        for (Object obj : items) {
            if (obj instanceof ButtonsLayoutViewRM) {
                arrayList.add(obj);
            }
        }
        ButtonsLayoutViewRM buttonsLayoutViewRM = (ButtonsLayoutViewRM) CollectionsKt.firstOrNull(arrayList);
        RoundedButtonViewState roundedButtonViewState = (buttonsLayoutViewRM == null || (buttonStates = buttonsLayoutViewRM.getButtonStates()) == null) ? null : buttonStates.get(buttonIndex);
        RoundedButtonModel roundedButtonModel = roundedButtonViewState instanceof RoundedButtonModel ? (RoundedButtonModel) roundedButtonViewState : null;
        if (roundedButtonModel != null) {
            roundedButtonModel.setEnabled(isEnabled);
        }
        getAdapterFooter().notifyItemChanged(getAdapterFooter().getItems().indexOf(buttonsLayoutViewRM));
    }

    private final void updateContentView(String pinText, String errorText, Boolean isLocalError) {
        List items = getAdapterContent().getItems();
        Intrinsics.checkNotNullExpressionValue(items, "getItems(...)");
        ArrayList arrayList = new ArrayList();
        for (Object obj : items) {
            if (obj instanceof PurchasePinViewRM) {
                arrayList.add(obj);
            }
        }
        PurchasePinViewRM purchasePinViewRM = (PurchasePinViewRM) CollectionsKt.firstOrNull(arrayList);
        PurchasePinViewState purchasePinViewState = purchasePinViewRM != null ? purchasePinViewRM.getPurchasePinViewState() : null;
        PurchasePinModel purchasePinModel = purchasePinViewState instanceof PurchasePinModel ? (PurchasePinModel) purchasePinViewState : null;
        if (purchasePinModel != null) {
            purchasePinModel.setPinText(pinText);
        }
        if (purchasePinModel != null) {
            purchasePinModel.setErrorText(errorText);
        }
        if (purchasePinModel != null) {
            purchasePinModel.setLocalError(isLocalError);
        }
        getAdapterContent().notifyItemChanged(getAdapterContent().getItems().indexOf(purchasePinViewRM));
        if (errorText != null) {
            AccessibilityUtils accessibilityUtils = AccessibilityUtils.INSTANCE;
            Context contextRequireContext = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
            accessibilityUtils.sendAnnouncementEvent(contextRequireContext, errorText);
        }
    }

    public final void showLoaderWheel() {
        updateFooterCta(1, false);
        updateFooterCta(0, false);
        showLoader(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void hideLoaderWheel(String pin) {
        updateFooterCta(1, true);
        updateFooterCta(0, PinHalfStackUIUtils.INSTANCE.isValidPinEntered(pin));
        hideLoader();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onBackgroundClick() {
        dismiss();
    }

    private final void onBackButtonClick() {
        dismiss();
    }

    @Override // com.go.disney.disneycruise.halfstack.adapter.delegates.HalfStackListener
    public void onItemClicked(Object item) {
        if (item instanceof RoundedButtonActionModel) {
            RoundedButtonActionModel roundedButtonActionModel = (RoundedButtonActionModel) item;
            AssemblyButtonModel assemblyButtonModel = (AssemblyButtonModel) roundedButtonActionModel.getActionData();
            Analytics mobileAnalytics = assemblyButtonModel != null ? assemblyButtonModel.getMobileAnalytics() : null;
            if (roundedButtonActionModel.getActionButtonPosition() == 0) {
                dismiss();
            } else if (roundedButtonActionModel.getActionData() instanceof AssemblyButtonModel) {
                getViewModel().onConfirmClicked();
            }
            getViewModel().trackAction(mobileAnalytics);
            return;
        }
        if (item instanceof PurchasePinModel) {
            PurchasePinModel purchasePinModel = (PurchasePinModel) item;
            if (Intrinsics.areEqual(purchasePinModel.getIsUserInput(), Boolean.TRUE)) {
                getViewModel().setPinEntered(purchasePinModel.getPinText());
                updateFooterCta(1, PinHalfStackUIUtils.INSTANCE.isValidPinEntered(purchasePinModel.getPinText()));
                return;
            }
            return;
        }
        if (item instanceof AssemblyButtonModel) {
            AssemblyButtonModel assemblyButtonModel2 = (AssemblyButtonModel) item;
            if (Intrinsics.areEqual(assemblyButtonModel2.getId(), "pinHelpButton")) {
                PinHalfStackListener pinHalfStackListener = this.interactionListener;
                if (pinHalfStackListener != null) {
                    pinHalfStackListener.onHelpClicked(assemblyButtonModel2);
                }
                getViewModel().trackAction(assemblyButtonModel2.getMobileAnalytics());
            }
        }
    }

    /* JADX INFO: compiled from: PinHalfStackFragment.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\tR\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/go/disney/disneycruise/onboard/pin/ui/PinHalfStackFragment$Companion;", "", "<init>", "()V", "DIALOG_ON_KEY_LISTENER_ATTACH_DELAY", "", "newInstance", "Lcom/go/disney/disneycruise/onboard/pin/ui/PinHalfStackFragment;", "pinHalfStackData", "Lcom/go/disney/disneycruise/pinentry/model/PinHalfStackData;", "dcl-onboard-pin_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public static /* synthetic */ PinHalfStackFragment newInstance$default(Companion companion, PinHalfStackData pinHalfStackData, int i, Object obj) {
            if ((i & 1) != 0) {
                pinHalfStackData = null;
            }
            return companion.newInstance(pinHalfStackData);
        }

        public final PinHalfStackFragment newInstance(PinHalfStackData pinHalfStackData) {
            PinHalfStackFragment pinHalfStackFragment = new PinHalfStackFragment();
            Bundle bundle = new Bundle();
            bundle.putSerializable(HalfStackDialogFragment.ACTION_SHEET_DTO, PinHalfStackUIUtils.INSTANCE.getHalfStackDto(pinHalfStackData));
            bundle.putInt(HalfStackDialogFragment.ACTION_SHEET_THEME, R$style.DefaultHalfStackDialogTheme_PinHalfStackStyle);
            bundle.putBoolean(HalfStackDialogFragment.FIXED_CONTENT_ENABLED, true);
            bundle.putBoolean(HalfStackDialogFragment.CHECK_MINIMUM_ITEM_COUNT, false);
            bundle.putInt(HalfStackDialogFragment.HALF_STACK_BOTTOM_PADDING, R.dimen.zero_dimen);
            pinHalfStackFragment.setCancelable(false);
            pinHalfStackFragment.setArguments(bundle);
            return pinHalfStackFragment;
        }
    }
}
