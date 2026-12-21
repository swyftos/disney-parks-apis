package com.go.disney.disneycruise.onboard.feature.paymentmethod.view;

import android.app.Application;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.payments.models.ProcessedCards;
import com.disney.wdpro.paymentsui.fragments.PaymentFragment;
import com.disney.wdpro.paymentsui.model.BasicCardDetails;
import com.disney.wdpro.paymentsui.model.DisplayCard;
import com.disney.wdpro.paymentsui.service.DpayAnalyticsService;
import com.go.disney.disneycruise.app.DclFragment;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.athome.utils.AnalyticsConstants;
import com.go.disney.disneycruise.common.view.RichTextView;
import com.go.disney.disneycruise.onboard.feature.R;
import com.go.disney.disneycruise.onboard.feature.paymentmethod.di.DclPaymentMethodComponent;
import com.go.disney.disneycruise.onboard.feature.paymentmethod.di.DclPaymentMethodComponentProvider;
import com.go.disney.disneycruise.onboard.feature.paymentmethod.viewmodels.PaymentMethodActivityViewModel;
import com.go.disney.disneycruise.onboard.feature.paymentmethod.viewmodels.PaymentMethodModifyViewModel;
import java.util.List;
import javax.inject.Inject;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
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

/* JADX INFO: compiled from: PaymentMethodModifyFragment.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 ;2\u00020\u0001:\u0001;B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017H\u0016J&\u0010\u0018\u001a\u0004\u0018\u00010\u00192\u0006\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001d2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017H\u0016J\u001a\u0010\u001e\u001a\u00020\u00152\u0006\u0010\u001f\u001a\u00020\u00192\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017H\u0016J\u0010\u0010 \u001a\u00020\u00152\u0006\u0010!\u001a\u00020\"H\u0002J\b\u0010#\u001a\u00020\u0015H\u0002J\b\u0010$\u001a\u00020\u0015H\u0002J\b\u0010%\u001a\u00020\u0015H\u0002J\u000e\u0010&\u001a\u00020\u00152\u0006\u0010'\u001a\u00020(J\u000e\u0010)\u001a\u00020\u00152\u0006\u0010*\u001a\u00020+J*\u0010,\u001a\u00020\u00152\u0006\u0010-\u001a\u00020+2\b\u0010.\u001a\u0004\u0018\u00010/2\b\u00100\u001a\u0004\u0018\u0001012\u0006\u00102\u001a\u00020+J\u001e\u00103\u001a\u00020\u00152\u0006\u00104\u001a\u00020+2\u000e\u0010.\u001a\n\u0012\u0004\u0012\u000206\u0018\u000105J\u0018\u00107\u001a\u00020\u00152\u0006\u00108\u001a\u00020+2\b\u00100\u001a\u0004\u0018\u000101J\u0006\u00109\u001a\u00020\u0015J\u0006\u0010:\u001a\u00020\u0015R\u001e\u0010\u0004\u001a\u00020\u00058\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u000e\u0010\n\u001a\u00020\u000bX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082.¢\u0006\u0002\n\u0000R\u001b\u0010\u000e\u001a\u00020\u000f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0010\u0010\u0011¨\u0006<"}, d2 = {"Lcom/go/disney/disneycruise/onboard/feature/paymentmethod/view/PaymentMethodModifyFragment;", "Lcom/go/disney/disneycruise/app/DclFragment;", "<init>", "()V", "viewModelFactory", "Landroidx/lifecycle/ViewModelProvider$Factory;", "getViewModelFactory", "()Landroidx/lifecycle/ViewModelProvider$Factory;", "setViewModelFactory", "(Landroidx/lifecycle/ViewModelProvider$Factory;)V", "paymentFragment", "Lcom/disney/wdpro/paymentsui/fragments/PaymentFragment;", "paymentMethodActivityViewModel", "Lcom/go/disney/disneycruise/onboard/feature/paymentmethod/viewmodels/PaymentMethodActivityViewModel;", "viewModel", "Lcom/go/disney/disneycruise/onboard/feature/paymentmethod/viewmodels/PaymentMethodModifyViewModel;", "getViewModel", "()Lcom/go/disney/disneycruise/onboard/feature/paymentmethod/viewmodels/PaymentMethodModifyViewModel;", "viewModel$delegate", "Lkotlin/Lazy;", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "onViewCreated", "view", "loadPaymentFragment", "viewState", "Lcom/go/disney/disneycruise/onboard/feature/paymentmethod/view/ModifyPaymentViewState;", "handlePageTitle", "handleSubTitle", "handlePaymentData", "onAppliedAmountChange", "card", "Lcom/disney/wdpro/paymentsui/model/DisplayCard;", "onCanModifyAmount", "canModify", "", "onCardsProcessed", "processed", "cards", "Lcom/disney/wdpro/payments/models/ProcessedCards;", AnalyticsConstants.WEB_FLOW_ERROR, "", "canRetry", "onReadyToProcess", "ready", "", "Lcom/disney/wdpro/paymentsui/model/BasicCardDetails;", "onSessionLoaded", "loaded", "sessionNeedsExtending", "onCameraRequest", "Companion", "dcl-onboard_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
@SourceDebugExtension({"SMAP\nPaymentMethodModifyFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PaymentMethodModifyFragment.kt\ncom/go/disney/disneycruise/onboard/feature/paymentmethod/view/PaymentMethodModifyFragment\n+ 2 ViewModelExtensions.kt\ncom/go/disney/disneycruise/common/ext/ViewModelExtensionsKt\n+ 3 ViewModelExtensions.kt\ncom/go/disney/disneycruise/common/ext/ViewModelExtensionsKt$getViewModel$1\n*L\n1#1,166:1\n11#2,3:167\n14#2:171\n11#3:170\n*S KotlinDebug\n*F\n+ 1 PaymentMethodModifyFragment.kt\ncom/go/disney/disneycruise/onboard/feature/paymentmethod/view/PaymentMethodModifyFragment\n*L\n42#1:167,3\n42#1:171\n42#1:170\n*E\n"})
public final class PaymentMethodModifyFragment extends DclFragment {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private PaymentFragment paymentFragment;
    private PaymentMethodActivityViewModel paymentMethodActivityViewModel;

    /* JADX INFO: renamed from: viewModel$delegate, reason: from kotlin metadata */
    private final Lazy viewModel = LazyKt.lazy(new Function0() { // from class: com.go.disney.disneycruise.onboard.feature.paymentmethod.view.PaymentMethodModifyFragment$$ExternalSyntheticLambda0
        public final Object invoke() {
            return PaymentMethodModifyFragment.viewModel_delegate$lambda$0(this.f$0);
        }
    });

    @Inject
    public ViewModelProvider.Factory viewModelFactory;

    public /* bridge */ /* synthetic */ void navigate(String str) {
        super.navigate(str);
    }

    public final void onAppliedAmountChange(DisplayCard card) {
        Intrinsics.checkNotNullParameter(card, "card");
    }

    public final void onCameraRequest() {
    }

    public final void onCanModifyAmount(boolean canModify) {
    }

    public final void onCardsProcessed(boolean processed, ProcessedCards cards, Throwable error, boolean canRetry) {
    }

    public final void onReadyToProcess(boolean ready, List<BasicCardDetails> cards) {
    }

    public final void onSessionLoaded(boolean loaded, Throwable error) {
    }

    public final void sessionNeedsExtending() {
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
    public final PaymentMethodModifyViewModel getViewModel() {
        return (PaymentMethodModifyViewModel) this.viewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final PaymentMethodModifyViewModel viewModel_delegate$lambda$0(PaymentMethodModifyFragment paymentMethodModifyFragment) {
        return (PaymentMethodModifyViewModel) ViewModelProviders.of(paymentMethodModifyFragment, paymentMethodModifyFragment.getViewModelFactory()).get(PaymentMethodModifyViewModel.class);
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
    }

    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return inflater.inflate(R.layout.view_payment_method_modify_fragment, container, false);
    }

    @Override // com.go.disney.disneycruise.app.DclFragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        handlePageTitle();
        handleSubTitle();
        handlePaymentData();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void loadPaymentFragment(ModifyPaymentViewState viewState) {
        try {
            if (viewState instanceof ModifyPaymentSuccess) {
                this.paymentFragment = PaymentFragment.Companion.newInstance$default(PaymentFragment.Companion, ((ModifyPaymentSuccess) viewState).getSessionToken(), ((ModifyPaymentSuccess) viewState).getPaymentClient(), ((ModifyPaymentSuccess) viewState).getAuthToken(), ((ModifyPaymentSuccess) viewState).getHmac(), ((ModifyPaymentSuccess) viewState).getUseLoader(), ((ModifyPaymentSuccess) viewState).getDisplayAsNested(), ((ModifyPaymentSuccess) viewState).getDisplayStyle(), ((ModifyPaymentSuccess) viewState).getFormOnly(), (String) null, (DpayAnalyticsService) null, false, (String) null, 3840, (Object) null);
                FragmentTransaction fragmentTransactionBeginTransaction = getChildFragmentManager().beginTransaction();
                int i = R.id.payment_fragment_container;
                Fragment fragment = this.paymentFragment;
                if (fragment == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("paymentFragment");
                    fragment = null;
                }
                fragmentTransactionBeginTransaction.replace(i, fragment).commit();
            }
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: renamed from: com.go.disney.disneycruise.onboard.feature.paymentmethod.view.PaymentMethodModifyFragment$handlePageTitle$1, reason: invalid class name */
    /* JADX INFO: compiled from: PaymentMethodModifyFragment.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    @DebugMetadata(c = "com.go.disney.disneycruise.onboard.feature.paymentmethod.view.PaymentMethodModifyFragment$handlePageTitle$1", f = "PaymentMethodModifyFragment.kt", i = {}, l = {101}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PaymentMethodModifyFragment.this.new AnonymousClass1(continuation);
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX INFO: renamed from: com.go.disney.disneycruise.onboard.feature.paymentmethod.view.PaymentMethodModifyFragment$handlePageTitle$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: PaymentMethodModifyFragment.kt */
        @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\u0010\u0000\u001a\u00020\u00012\u0018\u0010\u0002\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Lkotlin/Pair;", ""}, k = 3, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
        @DebugMetadata(c = "com.go.disney.disneycruise.onboard.feature.paymentmethod.view.PaymentMethodModifyFragment$handlePageTitle$1$1", f = "PaymentMethodModifyFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        static final class C00321 extends SuspendLambda implements Function2<Pair<? extends String, ? extends String>, Continuation<? super Unit>, Object> {
            /* synthetic */ Object L$0;
            int label;
            final /* synthetic */ PaymentMethodModifyFragment this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C00321(PaymentMethodModifyFragment paymentMethodModifyFragment, Continuation<? super C00321> continuation) {
                super(2, continuation);
                this.this$0 = paymentMethodModifyFragment;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                C00321 c00321 = new C00321(this.this$0, continuation);
                c00321.L$0 = obj;
                return c00321;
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
                Flow<Pair<String, String>> pageTitle = PaymentMethodModifyFragment.this.getViewModel().getPageTitle();
                C00321 c00321 = new C00321(PaymentMethodModifyFragment.this, null);
                this.label = 1;
                if (FlowKt.collectLatest(pageTitle, c00321, this) == coroutine_suspended) {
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
        LifecycleOwnerKt.getLifecycleScope(this).launchWhenCreated(new AnonymousClass1(null));
    }

    /* JADX INFO: renamed from: com.go.disney.disneycruise.onboard.feature.paymentmethod.view.PaymentMethodModifyFragment$handleSubTitle$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: PaymentMethodModifyFragment.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    @DebugMetadata(c = "com.go.disney.disneycruise.onboard.feature.paymentmethod.view.PaymentMethodModifyFragment$handleSubTitle$1", f = "PaymentMethodModifyFragment.kt", i = {}, l = {109}, m = "invokeSuspend", n = {}, s = {})
    static final class C06161 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        C06161(Continuation<? super C06161> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PaymentMethodModifyFragment.this.new C06161(continuation);
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX INFO: renamed from: com.go.disney.disneycruise.onboard.feature.paymentmethod.view.PaymentMethodModifyFragment$handleSubTitle$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: PaymentMethodModifyFragment.kt */
        @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n"}, d2 = {"<anonymous>", "", "it", ""}, k = 3, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
        @DebugMetadata(c = "com.go.disney.disneycruise.onboard.feature.paymentmethod.view.PaymentMethodModifyFragment$handleSubTitle$1$1", f = "PaymentMethodModifyFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        static final class C00341 extends SuspendLambda implements Function2<String, Continuation<? super Unit>, Object> {
            /* synthetic */ Object L$0;
            int label;
            final /* synthetic */ PaymentMethodModifyFragment this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C00341(PaymentMethodModifyFragment paymentMethodModifyFragment, Continuation<? super C00341> continuation) {
                super(2, continuation);
                this.this$0 = paymentMethodModifyFragment;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                C00341 c00341 = new C00341(this.this$0, continuation);
                c00341.L$0 = obj;
                return c00341;
            }

            public final Object invoke(String str, Continuation<? super Unit> continuation) {
                return create(str, continuation).invokeSuspend(Unit.INSTANCE);
            }

            public final Object invokeSuspend(Object obj) {
                RecyclerView recyclerView;
                int i;
                RichTextView richTextView;
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                String str = (String) this.L$0;
                View view = this.this$0.getView();
                if (view != null && (recyclerView = (RichTextView) view.findViewById(R.id.subtitle_view)) != null) {
                    if (str != null) {
                        View view2 = this.this$0.getView();
                        if (view2 != null && (richTextView = (RichTextView) view2.findViewById(R.id.subtitle_view)) != null) {
                            richTextView.setRichText(str);
                        }
                        i = 0;
                    } else {
                        i = 8;
                    }
                    recyclerView.setVisibility(i);
                }
                return Unit.INSTANCE;
            }
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Flow<String> subTitle = PaymentMethodModifyFragment.this.getViewModel().getSubTitle();
                C00341 c00341 = new C00341(PaymentMethodModifyFragment.this, null);
                this.label = 1;
                if (FlowKt.collectLatest(subTitle, c00341, this) == coroutine_suspended) {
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

    private final void handleSubTitle() {
        LifecycleOwnerKt.getLifecycleScope(this).launchWhenCreated(new C06161(null));
    }

    /* JADX INFO: renamed from: com.go.disney.disneycruise.onboard.feature.paymentmethod.view.PaymentMethodModifyFragment$handlePaymentData$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: PaymentMethodModifyFragment.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    @DebugMetadata(c = "com.go.disney.disneycruise.onboard.feature.paymentmethod.view.PaymentMethodModifyFragment$handlePaymentData$1", f = "PaymentMethodModifyFragment.kt", i = {}, l = {120}, m = "invokeSuspend", n = {}, s = {})
    static final class C06151 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        C06151(Continuation<? super C06151> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PaymentMethodModifyFragment.this.new C06151(continuation);
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX INFO: renamed from: com.go.disney.disneycruise.onboard.feature.paymentmethod.view.PaymentMethodModifyFragment$handlePaymentData$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: PaymentMethodModifyFragment.kt */
        @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Lcom/go/disney/disneycruise/onboard/feature/paymentmethod/view/ModifyPaymentViewState;"}, k = 3, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
        @DebugMetadata(c = "com.go.disney.disneycruise.onboard.feature.paymentmethod.view.PaymentMethodModifyFragment$handlePaymentData$1$1", f = "PaymentMethodModifyFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        static final class C00331 extends SuspendLambda implements Function2<ModifyPaymentViewState, Continuation<? super Unit>, Object> {
            /* synthetic */ Object L$0;
            int label;
            final /* synthetic */ PaymentMethodModifyFragment this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C00331(PaymentMethodModifyFragment paymentMethodModifyFragment, Continuation<? super C00331> continuation) {
                super(2, continuation);
                this.this$0 = paymentMethodModifyFragment;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                C00331 c00331 = new C00331(this.this$0, continuation);
                c00331.L$0 = obj;
                return c00331;
            }

            public final Object invoke(ModifyPaymentViewState modifyPaymentViewState, Continuation<? super Unit> continuation) {
                return create(modifyPaymentViewState, continuation).invokeSuspend(Unit.INSTANCE);
            }

            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                ModifyPaymentViewState modifyPaymentViewState = (ModifyPaymentViewState) this.L$0;
                if (modifyPaymentViewState != null) {
                    this.this$0.loadPaymentFragment(modifyPaymentViewState);
                }
                return Unit.INSTANCE;
            }
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Flow<ModifyPaymentViewState> modifyPaymentViewState = PaymentMethodModifyFragment.this.getViewModel().getModifyPaymentViewState();
                C00331 c00331 = new C00331(PaymentMethodModifyFragment.this, null);
                this.label = 1;
                if (FlowKt.collectLatest(modifyPaymentViewState, c00331, this) == coroutine_suspended) {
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

    private final void handlePaymentData() {
        LifecycleOwnerKt.getLifecycleScope(this).launchWhenCreated(new C06151(null));
    }

    /* JADX INFO: compiled from: PaymentMethodModifyFragment.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0004\u001a\u00020\u0005¨\u0006\u0006"}, d2 = {"Lcom/go/disney/disneycruise/onboard/feature/paymentmethod/view/PaymentMethodModifyFragment$Companion;", "", "<init>", "()V", "newInstance", "Lcom/go/disney/disneycruise/onboard/feature/paymentmethod/view/PaymentMethodModifyFragment;", "dcl-onboard_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final PaymentMethodModifyFragment newInstance() {
            return new PaymentMethodModifyFragment();
        }
    }
}
