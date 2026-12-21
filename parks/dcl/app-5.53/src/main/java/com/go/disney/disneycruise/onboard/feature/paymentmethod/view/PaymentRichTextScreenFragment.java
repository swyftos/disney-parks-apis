package com.go.disney.disneycruise.onboard.feature.paymentmethod.view;

import android.content.ComponentCallbacks2;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelProviders;
import com.disney.wdpro.R;
import com.disney.wdpro.commons.adapter.DelegateAdapter;
import com.go.disney.disneycruise.app.DclBaseRecyclerViewFragment;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.common.adapter.RichTextViewDA;
import com.go.disney.disneycruise.onboard.feature.paymentmethod.di.DclPaymentMethodComponent;
import com.go.disney.disneycruise.onboard.feature.paymentmethod.di.DclPaymentMethodComponentProvider;
import com.go.disney.disneycruise.onboard.feature.paymentmethod.viewmodels.PaymentMethodActivityViewModel;
import com.go.disney.disneycruise.onboard.feature.paymentmethod.viewmodels.PaymentRichTextScreenViewModel;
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
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

/* JADX INFO: compiled from: PaymentRichTextScreenFragment.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0007\u0018\u0000 $2\u00020\u00012\u00020\u0002:\u0001$B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0012\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016H\u0016J\u001a\u0010\u0017\u001a\u00020\u00142\u0006\u0010\u0018\u001a\u00020\u00192\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016H\u0016J\u001c\u0010\u001a\u001a\u0016\u0012\u0004\u0012\u00020\u001c\u0012\f\u0012\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u001d0\u001bH\u0016J\b\u0010\u001e\u001a\u00020\u0014H\u0002J\b\u0010\u001f\u001a\u00020\u0014H\u0002J\b\u0010 \u001a\u00020\u0014H\u0016J\u0012\u0010!\u001a\u00020\u00142\b\u0010\"\u001a\u0004\u0018\u00010#H\u0016R\u001e\u0010\u0005\u001a\u00020\u00068\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u000e\u0010\u000b\u001a\u00020\fX\u0082.¢\u0006\u0002\n\u0000R\u001b\u0010\r\u001a\u00020\u000e8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u000f\u0010\u0010¨\u0006%"}, d2 = {"Lcom/go/disney/disneycruise/onboard/feature/paymentmethod/view/PaymentRichTextScreenFragment;", "Lcom/go/disney/disneycruise/app/DclBaseRecyclerViewFragment;", "Lcom/go/disney/disneycruise/widget/OnHyperlinkClickListener;", "<init>", "()V", "viewModelFactory", "Landroidx/lifecycle/ViewModelProvider$Factory;", "getViewModelFactory", "()Landroidx/lifecycle/ViewModelProvider$Factory;", "setViewModelFactory", "(Landroidx/lifecycle/ViewModelProvider$Factory;)V", "paymentMethodActivityViewModel", "Lcom/go/disney/disneycruise/onboard/feature/paymentmethod/viewmodels/PaymentMethodActivityViewModel;", "viewModel", "Lcom/go/disney/disneycruise/onboard/feature/paymentmethod/viewmodels/PaymentRichTextScreenViewModel;", "getViewModel", "()Lcom/go/disney/disneycruise/onboard/feature/paymentmethod/viewmodels/PaymentRichTextScreenViewModel;", "viewModel$delegate", "Lkotlin/Lazy;", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "onViewCreated", "view", "Landroid/view/View;", "getDaMap", "", "", "Lcom/disney/wdpro/commons/adapter/DelegateAdapter;", "handleRichTextScreenMethod", "handlePageTitle", "onDestroy", "onHyperlinkClicked", "url", "", "Companion", "dcl-onboard_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
@SourceDebugExtension({"SMAP\nPaymentRichTextScreenFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PaymentRichTextScreenFragment.kt\ncom/go/disney/disneycruise/onboard/feature/paymentmethod/view/PaymentRichTextScreenFragment\n+ 2 ViewModelExtensions.kt\ncom/go/disney/disneycruise/common/ext/ViewModelExtensionsKt\n+ 3 ViewModelExtensions.kt\ncom/go/disney/disneycruise/common/ext/ViewModelExtensionsKt$getViewModel$1\n*L\n1#1,115:1\n11#2,3:116\n14#2:120\n11#3:119\n*S KotlinDebug\n*F\n+ 1 PaymentRichTextScreenFragment.kt\ncom/go/disney/disneycruise/onboard/feature/paymentmethod/view/PaymentRichTextScreenFragment\n*L\n36#1:116,3\n36#1:120\n36#1:119\n*E\n"})
public final class PaymentRichTextScreenFragment extends DclBaseRecyclerViewFragment implements OnHyperlinkClickListener {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final String PATH = "path";
    private PaymentMethodActivityViewModel paymentMethodActivityViewModel;

    /* JADX INFO: renamed from: viewModel$delegate, reason: from kotlin metadata */
    private final Lazy viewModel = LazyKt.lazy(new Function0() { // from class: com.go.disney.disneycruise.onboard.feature.paymentmethod.view.PaymentRichTextScreenFragment$$ExternalSyntheticLambda0
        public final Object invoke() {
            return PaymentRichTextScreenFragment.viewModel_delegate$lambda$0(this.f$0);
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
    public final PaymentRichTextScreenViewModel getViewModel() {
        return (PaymentRichTextScreenViewModel) this.viewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final PaymentRichTextScreenViewModel viewModel_delegate$lambda$0(PaymentRichTextScreenFragment paymentRichTextScreenFragment) {
        return (PaymentRichTextScreenViewModel) ViewModelProviders.of(paymentRichTextScreenFragment, paymentRichTextScreenFragment.getViewModelFactory()).get(PaymentRichTextScreenViewModel.class);
    }

    @Override // com.go.disney.disneycruise.app.DclFragment
    public void onCreate(Bundle savedInstanceState) {
        DclPaymentMethodComponent dclPaymentMethodComponentProvideDclPaymentMethodComponent;
        super.onCreate(savedInstanceState);
        FragmentActivity activity = getActivity();
        ComponentCallbacks2 application = activity != null ? activity.getApplication() : null;
        DclPaymentMethodComponentProvider dclPaymentMethodComponentProvider = application instanceof DclPaymentMethodComponentProvider ? (DclPaymentMethodComponentProvider) application : null;
        if (dclPaymentMethodComponentProvider != null && (dclPaymentMethodComponentProvideDclPaymentMethodComponent = dclPaymentMethodComponentProvider.provideDclPaymentMethodComponent()) != null) {
            dclPaymentMethodComponentProvideDclPaymentMethodComponent.inject(this);
        }
        FragmentActivity activity2 = getActivity();
        if (activity2 != null) {
            this.paymentMethodActivityViewModel = (PaymentMethodActivityViewModel) new ViewModelProvider(activity2).get(PaymentMethodActivityViewModel.class);
        }
        PaymentRichTextScreenViewModel viewModel = getViewModel();
        Bundle arguments = getArguments();
        viewModel.setPageType(arguments != null ? arguments.getString(PATH) : null);
    }

    @Override // com.go.disney.disneycruise.app.DclBaseRecyclerViewFragment, com.go.disney.disneycruise.app.DclFragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        handleRichTextScreenMethod();
        handlePageTitle();
    }

    @Override // com.go.disney.disneycruise.app.DclBaseRecyclerViewFragment
    public Map<Integer, DelegateAdapter<?, ?>> getDaMap() {
        HashMap map = new HashMap();
        map.put(158, new RichTextViewDA(this, null, 2, null));
        return map;
    }

    /* JADX INFO: renamed from: com.go.disney.disneycruise.onboard.feature.paymentmethod.view.PaymentRichTextScreenFragment$handleRichTextScreenMethod$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: PaymentRichTextScreenFragment.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    @DebugMetadata(c = "com.go.disney.disneycruise.onboard.feature.paymentmethod.view.PaymentRichTextScreenFragment$handleRichTextScreenMethod$1", f = "PaymentRichTextScreenFragment.kt", i = {}, l = {64}, m = "invokeSuspend", n = {}, s = {})
    static final class C06171 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        C06171(Continuation<? super C06171> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PaymentRichTextScreenFragment.this.new C06171(continuation);
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX INFO: renamed from: com.go.disney.disneycruise.onboard.feature.paymentmethod.view.PaymentRichTextScreenFragment$handleRichTextScreenMethod$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: PaymentRichTextScreenFragment.kt */
        @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Lcom/go/disney/disneycruise/onboard/feature/paymentmethod/view/PaymentMethodViewState;"}, k = 3, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
        @DebugMetadata(c = "com.go.disney.disneycruise.onboard.feature.paymentmethod.view.PaymentRichTextScreenFragment$handleRichTextScreenMethod$1$1", f = "PaymentRichTextScreenFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        static final class C00361 extends SuspendLambda implements Function2<PaymentMethodViewState, Continuation<? super Unit>, Object> {
            /* synthetic */ Object L$0;
            int label;
            final /* synthetic */ PaymentRichTextScreenFragment this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C00361(PaymentRichTextScreenFragment paymentRichTextScreenFragment, Continuation<? super C00361> continuation) {
                super(2, continuation);
                this.this$0 = paymentRichTextScreenFragment;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                C00361 c00361 = new C00361(this.this$0, continuation);
                c00361.L$0 = obj;
                return c00361;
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
                if (paymentMethodViewState instanceof PaymentMethodSuccess) {
                    this.this$0.getAdapter().setItemsAndNotify(((PaymentMethodSuccess) paymentMethodViewState).getRms());
                } else if (paymentMethodViewState instanceof PaymentMethodError) {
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
                Flow<PaymentMethodViewState> richTextViewState = PaymentRichTextScreenFragment.this.getViewModel().getRichTextViewState();
                C00361 c00361 = new C00361(PaymentRichTextScreenFragment.this, null);
                this.label = 1;
                if (FlowKt.collectLatest(richTextViewState, c00361, this) == coroutine_suspended) {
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

    private final void handleRichTextScreenMethod() {
        LifecycleOwnerKt.getLifecycleScope(this).launchWhenCreated(new C06171(null));
    }

    /* JADX INFO: renamed from: com.go.disney.disneycruise.onboard.feature.paymentmethod.view.PaymentRichTextScreenFragment$handlePageTitle$1, reason: invalid class name */
    /* JADX INFO: compiled from: PaymentRichTextScreenFragment.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    @DebugMetadata(c = "com.go.disney.disneycruise.onboard.feature.paymentmethod.view.PaymentRichTextScreenFragment$handlePageTitle$1", f = "PaymentRichTextScreenFragment.kt", i = {}, l = {86}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PaymentRichTextScreenFragment.this.new AnonymousClass1(continuation);
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX INFO: renamed from: com.go.disney.disneycruise.onboard.feature.paymentmethod.view.PaymentRichTextScreenFragment$handlePageTitle$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: PaymentRichTextScreenFragment.kt */
        @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\u0010\u0000\u001a\u00020\u00012\u0018\u0010\u0002\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Lkotlin/Pair;", ""}, k = 3, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
        @DebugMetadata(c = "com.go.disney.disneycruise.onboard.feature.paymentmethod.view.PaymentRichTextScreenFragment$handlePageTitle$1$1", f = "PaymentRichTextScreenFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        static final class C00351 extends SuspendLambda implements Function2<Pair<? extends String, ? extends String>, Continuation<? super Unit>, Object> {
            /* synthetic */ Object L$0;
            int label;
            final /* synthetic */ PaymentRichTextScreenFragment this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C00351(PaymentRichTextScreenFragment paymentRichTextScreenFragment, Continuation<? super C00351> continuation) {
                super(2, continuation);
                this.this$0 = paymentRichTextScreenFragment;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                C00351 c00351 = new C00351(this.this$0, continuation);
                c00351.L$0 = obj;
                return c00351;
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
                Flow<Pair<String, String>> pageTitle = PaymentRichTextScreenFragment.this.getViewModel().getPageTitle();
                C00351 c00351 = new C00351(PaymentRichTextScreenFragment.this, null);
                this.label = 1;
                if (FlowKt.collectLatest(pageTitle, c00351, this) == coroutine_suspended) {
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

    @Override // com.go.disney.disneycruise.app.DclFragment
    public void onDestroy() {
        super.onDestroy();
        getViewModel().trackDismissAnalytics();
    }

    @Override // com.go.disney.disneycruise.widget.OnHyperlinkClickListener
    public void onHyperlinkClicked(String url) {
        getViewModel().trackInlineCTAAction();
    }

    /* JADX INFO: compiled from: PaymentRichTextScreenFragment.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lcom/go/disney/disneycruise/onboard/feature/paymentmethod/view/PaymentRichTextScreenFragment$Companion;", "", "<init>", "()V", "PATH", "", "newInstance", "Lcom/go/disney/disneycruise/onboard/feature/paymentmethod/view/PaymentRichTextScreenFragment;", PaymentRichTextScreenFragment.PATH, "dcl-onboard_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final PaymentRichTextScreenFragment newInstance(String path) {
            Intrinsics.checkNotNullParameter(path, PaymentRichTextScreenFragment.PATH);
            PaymentRichTextScreenFragment paymentRichTextScreenFragment = new PaymentRichTextScreenFragment();
            Bundle bundle = new Bundle();
            bundle.putString(PaymentRichTextScreenFragment.PATH, path);
            paymentRichTextScreenFragment.setArguments(bundle);
            return paymentRichTextScreenFragment;
        }
    }
}
