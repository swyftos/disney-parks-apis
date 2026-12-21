package com.go.disney.disneycruise.onboard.feature.paymentmethod.view;

import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import androidx.appcompat.app.AlertDialog;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelProviders;
import com.disney.wdpro.R;
import com.disney.wdpro.aligator.NavigationEntry;
import com.disney.wdpro.commons.adapter.DelegateAdapter;
import com.go.disney.disneycruise.app.DclBaseRecyclerViewFragment;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.common.adapter.BlankSpaceDelegate;
import com.go.disney.disneycruise.common.adapter.CommonTitleViewDA;
import com.go.disney.disneycruise.common.adapter.InfoTitleWithListViewDA;
import com.go.disney.disneycruise.common.adapter.ListItemDividerDA;
import com.go.disney.disneycruise.common.adapter.PaymentInformationCardViewDA;
import com.go.disney.disneycruise.common.adapter.PaymentMethodCtaDA;
import com.go.disney.disneycruise.common.adapter.RichTextViewDA;
import com.go.disney.disneycruise.common.adapter.listeners.DelegateClickEventListener;
import com.go.disney.disneycruise.common.ext.KotlinExtensionsKt;
import com.go.disney.disneycruise.common.model.AlertMessageModel;
import com.go.disney.disneycruise.common.model.Analytics;
import com.go.disney.disneycruise.common.model.AssemblyButtonModel;
import com.go.disney.disneycruise.data.model.ReportPrefs;
import com.go.disney.disneycruise.onboard.analytics.OnBoardMetricsAnalyticsConstants;
import com.go.disney.disneycruise.onboard.feature.paymentmethod.di.DclPaymentMethodComponent;
import com.go.disney.disneycruise.onboard.feature.paymentmethod.di.DclPaymentMethodComponentProvider;
import com.go.disney.disneycruise.onboard.feature.paymentmethod.viewmodels.PaymentMethodActivityViewModel;
import com.go.disney.disneycruise.onboard.feature.paymentmethod.viewmodels.PaymentMethodViewModel;
import com.go.disney.disneycruise.onboard.pin.ui.PinHalfStackFragment;
import com.go.disney.disneycruise.onboard.pin.ui.PinHalfStackListener;
import com.go.disney.disneycruise.pinentry.model.PinHalfStackData;
import com.go.disney.disneycruise.widget.ContentLoadingDialog;
import com.go.disney.disneycruise.widget.OnHyperlinkClickListener;
import java.util.HashMap;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.MainCoroutineDispatcher;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

/* JADX INFO: compiled from: PaymentMethodFragment.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000\u0084\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 =2\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004:\u0001=B\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u0012\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001eH\u0016J\u001a\u0010\u001f\u001a\u00020\u001c2\u0006\u0010 \u001a\u00020!2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001eH\u0016J\b\u0010\"\u001a\u00020\u001cH\u0016J\b\u0010#\u001a\u00020\u001cH\u0002J\b\u0010$\u001a\u00020\u001cH\u0002J\u001c\u0010%\u001a\u0016\u0012\u0004\u0012\u00020'\u0012\f\u0012\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030(0&H\u0016J\b\u0010)\u001a\u00020\u001cH\u0002J\b\u0010*\u001a\u00020\u001cH\u0016J\b\u0010+\u001a\u00020\u001cH\u0002J\b\u0010,\u001a\u00020\u001cH\u0002J\u001a\u0010-\u001a\u00020\u001c2\u0006\u0010.\u001a\u00020'2\b\u0010/\u001a\u0004\u0018\u000100H\u0016J\u0010\u00101\u001a\u00020\u001c2\u0006\u0010/\u001a\u000202H\u0002J\u0012\u00103\u001a\u00020\u001c2\b\u00104\u001a\u0004\u0018\u000105H\u0016J\u0010\u00106\u001a\u00020\u001c2\u0006\u00107\u001a\u000208H\u0002J\u0010\u00109\u001a\u00020\u001c2\u0006\u0010:\u001a\u000202H\u0016J\b\u0010;\u001a\u00020\u001cH\u0016J\b\u0010<\u001a\u00020\u001cH\u0016R\u001e\u0010\u0007\u001a\u00020\b8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u0010\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\u000f\u001a\u00020\u00108BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0012R\u000e\u0010\u0015\u001a\u00020\u0016X\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0018X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u001aX\u0082.¢\u0006\u0002\n\u0000¨\u0006>"}, d2 = {"Lcom/go/disney/disneycruise/onboard/feature/paymentmethod/view/PaymentMethodFragment;", "Lcom/go/disney/disneycruise/app/DclBaseRecyclerViewFragment;", "Lcom/go/disney/disneycruise/common/adapter/listeners/DelegateClickEventListener;", "Lcom/go/disney/disneycruise/widget/OnHyperlinkClickListener;", "Lcom/go/disney/disneycruise/onboard/pin/ui/PinHalfStackListener;", "<init>", "()V", "viewModelFactory", "Landroidx/lifecycle/ViewModelProvider$Factory;", "getViewModelFactory", "()Landroidx/lifecycle/ViewModelProvider$Factory;", "setViewModelFactory", "(Landroidx/lifecycle/ViewModelProvider$Factory;)V", "contentLoadingDialog", "Lcom/go/disney/disneycruise/widget/ContentLoadingDialog;", "viewModel", "Lcom/go/disney/disneycruise/onboard/feature/paymentmethod/viewmodels/PaymentMethodViewModel;", "getViewModel", "()Lcom/go/disney/disneycruise/onboard/feature/paymentmethod/viewmodels/PaymentMethodViewModel;", "viewModel$delegate", "Lkotlin/Lazy;", "paymentMethodActivityViewModel", "Lcom/go/disney/disneycruise/onboard/feature/paymentmethod/viewmodels/PaymentMethodActivityViewModel;", "alertDialog", "Landroidx/appcompat/app/AlertDialog;", "pinHalfStackFragment", "Lcom/go/disney/disneycruise/onboard/pin/ui/PinHalfStackFragment;", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "onViewCreated", "view", "Landroid/view/View;", "onDestroy", "handleAlert", "handleNavigation", "getDaMap", "", "", "Lcom/disney/wdpro/commons/adapter/DelegateAdapter;", "handlePaymentMethodScreen", "onErrorBannerRetry", "handlePinHalfStack", "handlePageTitle", "onClickEvent", "actionEventId", OnBoardMetricsAnalyticsConstants.ACTION, "", "handleButtonAction", "Lcom/go/disney/disneycruise/common/model/AssemblyButtonModel;", "onHyperlinkClicked", "url", "", "showAlert", "alertMessageModel", "Lcom/go/disney/disneycruise/common/model/AlertMessageModel;", "onHelpClicked", "buttonModel", "onPinAuthSuccess", "showGuestServiceAlertOnPinAuthError", "Companion", "dcl-onboard_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
@SourceDebugExtension({"SMAP\nPaymentMethodFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PaymentMethodFragment.kt\ncom/go/disney/disneycruise/onboard/feature/paymentmethod/view/PaymentMethodFragment\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 ViewModelExtensions.kt\ncom/go/disney/disneycruise/common/ext/ViewModelExtensionsKt\n+ 4 ViewModelExtensions.kt\ncom/go/disney/disneycruise/common/ext/ViewModelExtensionsKt$getViewModel$1\n*L\n1#1,248:1\n1#2:249\n11#3,3:250\n14#3:254\n11#4:253\n*S KotlinDebug\n*F\n+ 1 PaymentMethodFragment.kt\ncom/go/disney/disneycruise/onboard/feature/paymentmethod/view/PaymentMethodFragment\n*L\n62#1:250,3\n62#1:254\n62#1:253\n*E\n"})
public final class PaymentMethodFragment extends DclBaseRecyclerViewFragment implements DelegateClickEventListener, OnHyperlinkClickListener, PinHalfStackListener {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private AlertDialog alertDialog;
    private ContentLoadingDialog contentLoadingDialog;
    private PaymentMethodActivityViewModel paymentMethodActivityViewModel;
    private PinHalfStackFragment pinHalfStackFragment;

    /* JADX INFO: renamed from: viewModel$delegate, reason: from kotlin metadata */
    private final Lazy viewModel = LazyKt.lazy(new Function0() { // from class: com.go.disney.disneycruise.onboard.feature.paymentmethod.view.PaymentMethodFragment$$ExternalSyntheticLambda1
        public final Object invoke() {
            return PaymentMethodFragment.viewModel_delegate$lambda$0(this.f$0);
        }
    });

    @Inject
    public ViewModelProvider.Factory viewModelFactory;

    public /* bridge */ /* synthetic */ void navigate(String str) {
        super.navigate(str);
    }

    public final ViewModelProvider.Factory getViewModelFactory() {
        ViewModelProvider.Factory factory = this.viewModelFactory;
        if (factory != null) {
            return factory;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModelFactory");
        return null;
    }

    public final void setViewModelFactory(ViewModelProvider.Factory factory) {
        Intrinsics.checkNotNullParameter(factory, "<set-?>");
        this.viewModelFactory = factory;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final PaymentMethodViewModel getViewModel() {
        return (PaymentMethodViewModel) this.viewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final PaymentMethodViewModel viewModel_delegate$lambda$0(PaymentMethodFragment paymentMethodFragment) {
        return (PaymentMethodViewModel) ViewModelProviders.of(paymentMethodFragment, paymentMethodFragment.getViewModelFactory()).get(PaymentMethodViewModel.class);
    }

    @Override // com.go.disney.disneycruise.app.DclFragment
    public void onCreate(Bundle savedInstanceState) {
        DclPaymentMethodComponent dclPaymentMethodComponentProvideDclPaymentMethodComponent;
        super.onCreate(savedInstanceState);
        FragmentActivity activity = getActivity();
        Application application = activity != null ? activity.getApplication() : null;
        DclPaymentMethodComponentProvider dclPaymentMethodComponentProvider = application instanceof DclPaymentMethodComponentProvider ? (DclPaymentMethodComponentProvider) application : null;
        if (dclPaymentMethodComponentProvider != null && (dclPaymentMethodComponentProvideDclPaymentMethodComponent = dclPaymentMethodComponentProvider.provideDclPaymentMethodComponent()) != null) {
            dclPaymentMethodComponentProvideDclPaymentMethodComponent.inject(this);
        }
        FragmentActivity activity2 = getActivity();
        if (activity2 != null) {
            this.paymentMethodActivityViewModel = (PaymentMethodActivityViewModel) new ViewModelProvider(activity2).get(PaymentMethodActivityViewModel.class);
        }
        Context context = getContext();
        if (context != null) {
            this.contentLoadingDialog = new ContentLoadingDialog(context);
        }
    }

    @Override // com.go.disney.disneycruise.app.DclBaseRecyclerViewFragment, com.go.disney.disneycruise.app.DclFragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        handlePaymentMethodScreen();
        handlePageTitle();
        handlePinHalfStack();
        handleNavigation();
        handleAlert();
    }

    @Override // com.go.disney.disneycruise.app.DclFragment
    public void onDestroy() {
        super.onDestroy();
        getViewModel().trackDismissAction();
    }

    /* JADX INFO: renamed from: com.go.disney.disneycruise.onboard.feature.paymentmethod.view.PaymentMethodFragment$handleAlert$1, reason: invalid class name */
    /* JADX INFO: compiled from: PaymentMethodFragment.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    @DebugMetadata(c = "com.go.disney.disneycruise.onboard.feature.paymentmethod.view.PaymentMethodFragment$handleAlert$1", f = "PaymentMethodFragment.kt", i = {}, l = {99}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PaymentMethodFragment.this.new AnonymousClass1(continuation);
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX INFO: renamed from: com.go.disney.disneycruise.onboard.feature.paymentmethod.view.PaymentMethodFragment$handleAlert$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: PaymentMethodFragment.kt */
        @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Lcom/go/disney/disneycruise/common/model/AlertMessageModel;"}, k = 3, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
        @DebugMetadata(c = "com.go.disney.disneycruise.onboard.feature.paymentmethod.view.PaymentMethodFragment$handleAlert$1$1", f = "PaymentMethodFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        static final class C00261 extends SuspendLambda implements Function2<AlertMessageModel, Continuation<? super Unit>, Object> {
            /* synthetic */ Object L$0;
            int label;
            final /* synthetic */ PaymentMethodFragment this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C00261(PaymentMethodFragment paymentMethodFragment, Continuation<? super C00261> continuation) {
                super(2, continuation);
                this.this$0 = paymentMethodFragment;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                C00261 c00261 = new C00261(this.this$0, continuation);
                c00261.L$0 = obj;
                return c00261;
            }

            public final Object invoke(AlertMessageModel alertMessageModel, Continuation<? super Unit> continuation) {
                return create(alertMessageModel, continuation).invokeSuspend(Unit.INSTANCE);
            }

            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                AlertMessageModel alertMessageModel = (AlertMessageModel) this.L$0;
                if (alertMessageModel != null) {
                    PaymentMethodFragment paymentMethodFragment = this.this$0;
                    paymentMethodFragment.showAlert(alertMessageModel);
                    paymentMethodFragment.getViewModel().resetAlert();
                }
                return Unit.INSTANCE;
            }
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Flow<AlertMessageModel> alertMessageLiveData = PaymentMethodFragment.this.getViewModel().getAlertMessageLiveData();
                C00261 c00261 = new C00261(PaymentMethodFragment.this, null);
                this.label = 1;
                if (FlowKt.collectLatest(alertMessageLiveData, c00261, this) == coroutine_suspended) {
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

    private final void handleAlert() {
        LifecycleOwnerKt.getLifecycleScope(this).launchWhenCreated(new AnonymousClass1(null));
    }

    /* JADX INFO: renamed from: com.go.disney.disneycruise.onboard.feature.paymentmethod.view.PaymentMethodFragment$handleNavigation$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: PaymentMethodFragment.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    @DebugMetadata(c = "com.go.disney.disneycruise.onboard.feature.paymentmethod.view.PaymentMethodFragment$handleNavigation$1", f = "PaymentMethodFragment.kt", i = {}, l = {110}, m = "invokeSuspend", n = {}, s = {})
    static final class C06111 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        C06111(Continuation<? super C06111> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PaymentMethodFragment.this.new C06111(continuation);
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX INFO: renamed from: com.go.disney.disneycruise.onboard.feature.paymentmethod.view.PaymentMethodFragment$handleNavigation$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: PaymentMethodFragment.kt */
        @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Lcom/disney/wdpro/aligator/NavigationEntry;"}, k = 3, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
        @DebugMetadata(c = "com.go.disney.disneycruise.onboard.feature.paymentmethod.view.PaymentMethodFragment$handleNavigation$1$1", f = "PaymentMethodFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        static final class C00271 extends SuspendLambda implements Function2<NavigationEntry<?>, Continuation<? super Unit>, Object> {
            /* synthetic */ Object L$0;
            int label;
            final /* synthetic */ PaymentMethodFragment this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C00271(PaymentMethodFragment paymentMethodFragment, Continuation<? super C00271> continuation) {
                super(2, continuation);
                this.this$0 = paymentMethodFragment;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                C00271 c00271 = new C00271(this.this$0, continuation);
                c00271.L$0 = obj;
                return c00271;
            }

            public final Object invoke(NavigationEntry<?> navigationEntry, Continuation<? super Unit> continuation) {
                return create(navigationEntry, continuation).invokeSuspend(Unit.INSTANCE);
            }

            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                NavigationEntry navigationEntry = (NavigationEntry) this.L$0;
                if (navigationEntry != null) {
                    PaymentMethodFragment paymentMethodFragment = this.this$0;
                    paymentMethodFragment.navigate(null, navigationEntry);
                    paymentMethodFragment.getViewModel().resetNavigation();
                }
                return Unit.INSTANCE;
            }
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Flow<NavigationEntry<?>> navigationListener = PaymentMethodFragment.this.getViewModel().getNavigationListener();
                C00271 c00271 = new C00271(PaymentMethodFragment.this, null);
                this.label = 1;
                if (FlowKt.collectLatest(navigationListener, c00271, this) == coroutine_suspended) {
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

    private final void handleNavigation() {
        LifecycleOwnerKt.getLifecycleScope(this).launchWhenCreated(new C06111(null));
    }

    @Override // com.go.disney.disneycruise.app.DclBaseRecyclerViewFragment
    public Map<Integer, DelegateAdapter<?, ?>> getDaMap() {
        HashMap map = new HashMap();
        map.put(160, new PaymentInformationCardViewDA());
        map.put(161, new PaymentMethodCtaDA(this));
        map.put(108, new CommonTitleViewDA());
        map.put(118, new BlankSpaceDelegate());
        map.put(158, new RichTextViewDA(this, null, 2, null));
        map.put(166, new InfoTitleWithListViewDA(this));
        map.put(103, new ListItemDividerDA());
        return map;
    }

    /* JADX INFO: renamed from: com.go.disney.disneycruise.onboard.feature.paymentmethod.view.PaymentMethodFragment$handlePaymentMethodScreen$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: PaymentMethodFragment.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    @DebugMetadata(c = "com.go.disney.disneycruise.onboard.feature.paymentmethod.view.PaymentMethodFragment$handlePaymentMethodScreen$1", f = "PaymentMethodFragment.kt", i = {}, l = {136}, m = "invokeSuspend", n = {}, s = {})
    static final class C06131 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        C06131(Continuation<? super C06131> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PaymentMethodFragment.this.new C06131(continuation);
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX INFO: renamed from: com.go.disney.disneycruise.onboard.feature.paymentmethod.view.PaymentMethodFragment$handlePaymentMethodScreen$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: PaymentMethodFragment.kt */
        @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Lcom/go/disney/disneycruise/onboard/feature/paymentmethod/view/PaymentMethodViewState;"}, k = 3, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
        @DebugMetadata(c = "com.go.disney.disneycruise.onboard.feature.paymentmethod.view.PaymentMethodFragment$handlePaymentMethodScreen$1$1", f = "PaymentMethodFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        static final class C00291 extends SuspendLambda implements Function2<PaymentMethodViewState, Continuation<? super Unit>, Object> {
            /* synthetic */ Object L$0;
            int label;
            final /* synthetic */ PaymentMethodFragment this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C00291(PaymentMethodFragment paymentMethodFragment, Continuation<? super C00291> continuation) {
                super(2, continuation);
                this.this$0 = paymentMethodFragment;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                C00291 c00291 = new C00291(this.this$0, continuation);
                c00291.L$0 = obj;
                return c00291;
            }

            public final Object invoke(PaymentMethodViewState paymentMethodViewState, Continuation<? super Unit> continuation) {
                return create(paymentMethodViewState, continuation).invokeSuspend(Unit.INSTANCE);
            }

            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                PaymentMethodViewState paymentMethodViewState = (PaymentMethodViewState) this.L$0;
                if (paymentMethodViewState instanceof PaymentMethodLoading) {
                    ContentLoadingDialog contentLoadingDialog = this.this$0.contentLoadingDialog;
                    if (contentLoadingDialog != null) {
                        contentLoadingDialog.show();
                    }
                } else if (paymentMethodViewState instanceof PaymentMethodSuccess) {
                    this.this$0.hideServiceErrorBanner();
                    ContentLoadingDialog contentLoadingDialog2 = this.this$0.contentLoadingDialog;
                    if (contentLoadingDialog2 != null) {
                        contentLoadingDialog2.dismiss();
                    }
                    this.this$0.getAdapter().setItemsAndNotify(((PaymentMethodSuccess) paymentMethodViewState).getRms());
                } else if (paymentMethodViewState instanceof PaymentMethodError) {
                    ContentLoadingDialog contentLoadingDialog3 = this.this$0.contentLoadingDialog;
                    if (contentLoadingDialog3 != null) {
                        contentLoadingDialog3.dismiss();
                    }
                    this.this$0.showGeneralServiceErrorBanner(true, new ReportPrefs(true, null));
                    PaymentMethodError paymentMethodError = (PaymentMethodError) paymentMethodViewState;
                    String message = paymentMethodError.getMessage();
                    this.this$0.setPageError(paymentMethodError.getIcon(), message, Boxing.boxInt(R.dimen.margin_xxxlarge));
                }
                return Unit.INSTANCE;
            }
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Flow<PaymentMethodViewState> paymentMethodViewState = PaymentMethodFragment.this.getViewModel().getPaymentMethodViewState();
                C00291 c00291 = new C00291(PaymentMethodFragment.this, null);
                this.label = 1;
                if (FlowKt.collectLatest(paymentMethodViewState, c00291, this) == coroutine_suspended) {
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

    private final void handlePaymentMethodScreen() {
        LifecycleOwnerKt.getLifecycleScope(this).launchWhenCreated(new C06131(null));
    }

    @Override // com.go.disney.disneycruise.app.DclFragment, com.go.disney.disneycruise.widget.ErrorBanner.OnInteractionListener
    public void onErrorBannerRetry() {
        getViewModel().retryPaymentMethod();
    }

    /* JADX INFO: renamed from: com.go.disney.disneycruise.onboard.feature.paymentmethod.view.PaymentMethodFragment$handlePinHalfStack$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: PaymentMethodFragment.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    @DebugMetadata(c = "com.go.disney.disneycruise.onboard.feature.paymentmethod.view.PaymentMethodFragment$handlePinHalfStack$1", f = "PaymentMethodFragment.kt", i = {}, l = {167}, m = "invokeSuspend", n = {}, s = {})
    static final class C06141 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        C06141(Continuation<? super C06141> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PaymentMethodFragment.this.new C06141(continuation);
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX INFO: renamed from: com.go.disney.disneycruise.onboard.feature.paymentmethod.view.PaymentMethodFragment$handlePinHalfStack$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: PaymentMethodFragment.kt */
        @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Lcom/go/disney/disneycruise/pinentry/model/PinHalfStackData;"}, k = 3, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
        @DebugMetadata(c = "com.go.disney.disneycruise.onboard.feature.paymentmethod.view.PaymentMethodFragment$handlePinHalfStack$1$1", f = "PaymentMethodFragment.kt", i = {}, l = {169}, m = "invokeSuspend", n = {}, s = {})
        static final class C00301 extends SuspendLambda implements Function2<PinHalfStackData, Continuation<? super Unit>, Object> {
            /* synthetic */ Object L$0;
            int label;
            final /* synthetic */ PaymentMethodFragment this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C00301(PaymentMethodFragment paymentMethodFragment, Continuation<? super C00301> continuation) {
                super(2, continuation);
                this.this$0 = paymentMethodFragment;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                C00301 c00301 = new C00301(this.this$0, continuation);
                c00301.L$0 = obj;
                return c00301;
            }

            public final Object invoke(PinHalfStackData pinHalfStackData, Continuation<? super Unit> continuation) {
                return create(pinHalfStackData, continuation).invokeSuspend(Unit.INSTANCE);
            }

            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    PinHalfStackData pinHalfStackData = (PinHalfStackData) this.L$0;
                    this.this$0.pinHalfStackFragment = PinHalfStackFragment.INSTANCE.newInstance(pinHalfStackData);
                    MainCoroutineDispatcher main = Dispatchers.getMain();
                    C00311 c00311 = new C00311(this.this$0, null);
                    this.label = 1;
                    if (BuildersKt.withContext(main, c00311, this) == coroutine_suspended) {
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

            /* JADX INFO: renamed from: com.go.disney.disneycruise.onboard.feature.paymentmethod.view.PaymentMethodFragment$handlePinHalfStack$1$1$1, reason: invalid class name and collision with other inner class name */
            /* JADX INFO: compiled from: PaymentMethodFragment.kt */
            @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
            @DebugMetadata(c = "com.go.disney.disneycruise.onboard.feature.paymentmethod.view.PaymentMethodFragment$handlePinHalfStack$1$1$1", f = "PaymentMethodFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
            static final class C00311 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                int label;
                final /* synthetic */ PaymentMethodFragment this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                C00311(PaymentMethodFragment paymentMethodFragment, Continuation<? super C00311> continuation) {
                    super(2, continuation);
                    this.this$0 = paymentMethodFragment;
                }

                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new C00311(this.this$0, continuation);
                }

                public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                    return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
                }

                public final Object invokeSuspend(Object obj) {
                    IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    if (this.label == 0) {
                        ResultKt.throwOnFailure(obj);
                        DialogFragment dialogFragment = this.this$0.pinHalfStackFragment;
                        if (dialogFragment == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("pinHalfStackFragment");
                            dialogFragment = null;
                        }
                        dialogFragment.show(this.this$0.getChildFragmentManager(), Reflection.getOrCreateKotlinClass(PaymentMethodFragment.class).getSimpleName());
                        return Unit.INSTANCE;
                    }
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            }
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Flow<PinHalfStackData> pinHalfStackData = PaymentMethodFragment.this.getViewModel().getPinHalfStackData();
                C00301 c00301 = new C00301(PaymentMethodFragment.this, null);
                this.label = 1;
                if (FlowKt.collectLatest(pinHalfStackData, c00301, this) == coroutine_suspended) {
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

    private final void handlePinHalfStack() {
        LifecycleOwnerKt.getLifecycleScope(this).launchWhenCreated(new C06141(null));
    }

    /* JADX INFO: renamed from: com.go.disney.disneycruise.onboard.feature.paymentmethod.view.PaymentMethodFragment$handlePageTitle$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: PaymentMethodFragment.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    @DebugMetadata(c = "com.go.disney.disneycruise.onboard.feature.paymentmethod.view.PaymentMethodFragment$handlePageTitle$1", f = "PaymentMethodFragment.kt", i = {}, l = {181}, m = "invokeSuspend", n = {}, s = {})
    static final class C06121 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        C06121(Continuation<? super C06121> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PaymentMethodFragment.this.new C06121(continuation);
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX INFO: renamed from: com.go.disney.disneycruise.onboard.feature.paymentmethod.view.PaymentMethodFragment$handlePageTitle$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: PaymentMethodFragment.kt */
        @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\u0010\u0000\u001a\u00020\u00012\u0018\u0010\u0002\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Lkotlin/Pair;", ""}, k = 3, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
        @DebugMetadata(c = "com.go.disney.disneycruise.onboard.feature.paymentmethod.view.PaymentMethodFragment$handlePageTitle$1$1", f = "PaymentMethodFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        static final class C00281 extends SuspendLambda implements Function2<Pair<? extends String, ? extends String>, Continuation<? super Unit>, Object> {
            /* synthetic */ Object L$0;
            int label;
            final /* synthetic */ PaymentMethodFragment this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C00281(PaymentMethodFragment paymentMethodFragment, Continuation<? super C00281> continuation) {
                super(2, continuation);
                this.this$0 = paymentMethodFragment;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                C00281 c00281 = new C00281(this.this$0, continuation);
                c00281.L$0 = obj;
                return c00281;
            }

            public final Object invoke(Pair<String, String> pair, Continuation<? super Unit> continuation) {
                return create(pair, continuation).invokeSuspend(Unit.INSTANCE);
            }

            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label == 0) {
                    ResultKt.throwOnFailure(obj);
                    Pair<String, String> pair = (Pair) this.L$0;
                    PaymentMethodActivityViewModel paymentMethodActivityViewModel = this.this$0.paymentMethodActivityViewModel;
                    if (paymentMethodActivityViewModel == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("paymentMethodActivityViewModel");
                        paymentMethodActivityViewModel = null;
                    }
                    paymentMethodActivityViewModel.setPageTitle(pair);
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Flow<Pair<String, String>> pageTitle = PaymentMethodFragment.this.getViewModel().getPageTitle();
                C00281 c00281 = new C00281(PaymentMethodFragment.this, null);
                this.label = 1;
                if (FlowKt.collectLatest(pageTitle, c00281, this) == coroutine_suspended) {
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

    private final void handlePageTitle() {
        LifecycleOwnerKt.getLifecycleScope(this).launchWhenCreated(new C06121(null));
    }

    @Override // com.go.disney.disneycruise.common.adapter.listeners.DelegateClickEventListener, com.go.disney.disneycruise.common.adapter.listeners.DelegateCarouselEventListener
    public void onClickEvent(int actionEventId, Object action) {
        if (actionEventId == 1106) {
            if (action instanceof AssemblyButtonModel) {
                getViewModel().trackAction(((AssemblyButtonModel) action).getMobileAnalytics());
            }
            getViewModel().postCardInfoAlert();
        } else if (action instanceof AssemblyButtonModel) {
            AssemblyButtonModel assemblyButtonModel = (AssemblyButtonModel) action;
            getViewModel().trackAction(assemblyButtonModel.getMobileAnalytics());
            handleButtonAction(assemblyButtonModel);
        }
    }

    private final void handleButtonAction(AssemblyButtonModel action) {
        String action2 = action.getAction();
        if (action2 != null) {
            getViewModel().onNewUrl(action2);
        }
    }

    @Override // com.go.disney.disneycruise.widget.OnHyperlinkClickListener
    public void onHyperlinkClicked(String url) {
        getViewModel().onHyperlinkClicked(url);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showAlert(final AlertMessageModel alertMessageModel) {
        this.alertDialog = KotlinExtensionsKt.showAlertMessage(this, alertMessageModel, new Function1() { // from class: com.go.disney.disneycruise.onboard.feature.paymentmethod.view.PaymentMethodFragment$$ExternalSyntheticLambda0
            public final Object invoke(Object obj) {
                return PaymentMethodFragment.showAlert$lambda$6$lambda$5(this.f$0, alertMessageModel, ((Integer) obj).intValue());
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit showAlert$lambda$6$lambda$5(PaymentMethodFragment paymentMethodFragment, AlertMessageModel alertMessageModel, int i) {
        AssemblyButtonModel assemblyButtonModel;
        AssemblyButtonModel assemblyButtonModel2;
        String action;
        AssemblyButtonModel assemblyButtonModel3;
        AssemblyButtonModel assemblyButtonModel4;
        Analytics mobileAnalytics = null;
        id = null;
        String id = null;
        mobileAnalytics = null;
        if (i == -2) {
            PaymentMethodViewModel viewModel = paymentMethodFragment.getViewModel();
            Map<String, AssemblyButtonModel> buttons = alertMessageModel.getButtons();
            if (buttons != null && (assemblyButtonModel = buttons.get("ctaCancelButton")) != null) {
                mobileAnalytics = assemblyButtonModel.getMobileAnalytics();
            }
            viewModel.trackAction(mobileAnalytics);
            AlertDialog alertDialog = paymentMethodFragment.alertDialog;
            if (alertDialog != null) {
                alertDialog.dismiss();
            }
        } else if (i == -1) {
            PaymentMethodViewModel viewModel2 = paymentMethodFragment.getViewModel();
            Map<String, AssemblyButtonModel> buttons2 = alertMessageModel.getButtons();
            viewModel2.trackAction((buttons2 == null || (assemblyButtonModel4 = buttons2.get("ctaConfirmButton")) == null) ? null : assemblyButtonModel4.getMobileAnalytics());
            Map<String, AssemblyButtonModel> buttons3 = alertMessageModel.getButtons();
            if (buttons3 != null && (assemblyButtonModel3 = buttons3.get("ctaConfirmButton")) != null) {
                id = assemblyButtonModel3.getId();
            }
            if (Intrinsics.areEqual(id, "changePaymentConfirm")) {
                paymentMethodFragment.getViewModel().onPinScreenRequest();
            } else {
                Map<String, AssemblyButtonModel> buttons4 = alertMessageModel.getButtons();
                if (buttons4 != null && (assemblyButtonModel2 = buttons4.get("ctaConfirmButton")) != null && (action = assemblyButtonModel2.getAction()) != null) {
                    paymentMethodFragment.getViewModel().onNewUrl(action);
                }
            }
        }
        return Unit.INSTANCE;
    }

    @Override // com.go.disney.disneycruise.onboard.pin.ui.PinHalfStackListener
    public void onHelpClicked(AssemblyButtonModel buttonModel) {
        Intrinsics.checkNotNullParameter(buttonModel, "buttonModel");
        String action = buttonModel.getAction();
        if (action != null) {
            onHyperlinkClicked(action);
        }
    }

    @Override // com.go.disney.disneycruise.onboard.pin.ui.PinHalfStackListener
    public void onPinAuthSuccess() {
        PinHalfStackFragment pinHalfStackFragment = this.pinHalfStackFragment;
        if (pinHalfStackFragment == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pinHalfStackFragment");
            pinHalfStackFragment = null;
        }
        pinHalfStackFragment.dismiss();
        getViewModel().pinAuthSuccess();
    }

    @Override // com.go.disney.disneycruise.onboard.pin.ui.PinHalfStackListener
    public void showGuestServiceAlertOnPinAuthError() {
        getViewModel().postGuestServiceAlert();
    }

    /* JADX INFO: compiled from: PaymentMethodFragment.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0004\u001a\u00020\u0005¨\u0006\u0006"}, d2 = {"Lcom/go/disney/disneycruise/onboard/feature/paymentmethod/view/PaymentMethodFragment$Companion;", "", "<init>", "()V", "newInstance", "Lcom/go/disney/disneycruise/onboard/feature/paymentmethod/view/PaymentMethodFragment;", "dcl-onboard_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final PaymentMethodFragment newInstance() {
            return new PaymentMethodFragment();
        }
    }
}
