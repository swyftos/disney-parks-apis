package com.go.disney.disneycruise.onboard.feature.paymentmethod.view;

import android.app.Application;
import android.os.Bundle;
import android.view.View;
import androidx.appcompat.app.AlertDialog;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelProviders;
import com.disney.wdpro.R;
import com.disney.wdpro.aligator.NavigationEntry;
import com.disney.wdpro.commons.adapter.DelegateAdapter;
import com.go.disney.disneycruise.app.DclBaseRecyclerViewFragment;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.common.adapter.AccordionListViewDA;
import com.go.disney.disneycruise.common.adapter.ListItemDividerDA;
import com.go.disney.disneycruise.common.adapter.RichTextViewDA;
import com.go.disney.disneycruise.common.ext.KotlinExtensionsKt;
import com.go.disney.disneycruise.common.model.AccordionViewState;
import com.go.disney.disneycruise.common.model.AlertMessageModel;
import com.go.disney.disneycruise.common.model.AssemblyButtonModel;
import com.go.disney.disneycruise.onboard.feature.paymentmethod.di.DclPaymentMethodComponent;
import com.go.disney.disneycruise.onboard.feature.paymentmethod.di.DclPaymentMethodComponentProvider;
import com.go.disney.disneycruise.onboard.feature.paymentmethod.viewmodels.PaymentMethodActivityViewModel;
import com.go.disney.disneycruise.onboard.feature.paymentmethod.viewmodels.PaymentMethodFAQViewModel;
import com.go.disney.disneycruise.widget.AccordionViewStateListener;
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
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

/* JADX INFO: compiled from: PaymentMethodFAQFragment.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 /2\u00020\u00012\u00020\u00022\u00020\u0003:\u0001/B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0012\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019H\u0016J\u001a\u0010\u001a\u001a\u00020\u00172\u0006\u0010\u001b\u001a\u00020\u001c2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019H\u0016J\b\u0010\u001d\u001a\u00020\u0017H\u0002J\b\u0010\u001e\u001a\u00020\u0017H\u0002J\u001c\u0010\u001f\u001a\u0016\u0012\u0004\u0012\u00020!\u0012\f\u0012\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\"0 H\u0016J\b\u0010#\u001a\u00020\u0017H\u0002J\b\u0010$\u001a\u00020\u0017H\u0002J\u0010\u0010%\u001a\u00020\u00172\u0006\u0010&\u001a\u00020'H\u0002J\u0012\u0010(\u001a\u00020\u00172\b\u0010)\u001a\u0004\u0018\u00010*H\u0016J\u0010\u0010+\u001a\u00020\u00172\u0006\u0010,\u001a\u00020-H\u0016J\b\u0010.\u001a\u00020\u0017H\u0016R\u001e\u0010\u0006\u001a\u00020\u00078\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u000e\u0010\f\u001a\u00020\rX\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\u0010\u001a\u00020\u00118BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0012\u0010\u0013¨\u00060"}, d2 = {"Lcom/go/disney/disneycruise/onboard/feature/paymentmethod/view/PaymentMethodFAQFragment;", "Lcom/go/disney/disneycruise/app/DclBaseRecyclerViewFragment;", "Lcom/go/disney/disneycruise/widget/OnHyperlinkClickListener;", "Lcom/go/disney/disneycruise/widget/AccordionViewStateListener;", "<init>", "()V", "viewModelFactory", "Landroidx/lifecycle/ViewModelProvider$Factory;", "getViewModelFactory", "()Landroidx/lifecycle/ViewModelProvider$Factory;", "setViewModelFactory", "(Landroidx/lifecycle/ViewModelProvider$Factory;)V", "paymentMethodActivityViewModel", "Lcom/go/disney/disneycruise/onboard/feature/paymentmethod/viewmodels/PaymentMethodActivityViewModel;", "alertDialog", "Landroidx/appcompat/app/AlertDialog;", "viewModel", "Lcom/go/disney/disneycruise/onboard/feature/paymentmethod/viewmodels/PaymentMethodFAQViewModel;", "getViewModel", "()Lcom/go/disney/disneycruise/onboard/feature/paymentmethod/viewmodels/PaymentMethodFAQViewModel;", "viewModel$delegate", "Lkotlin/Lazy;", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "onViewCreated", "view", "Landroid/view/View;", "handleAlert", "handleNavigation", "getDaMap", "", "", "Lcom/disney/wdpro/commons/adapter/DelegateAdapter;", "handleFAQScreen", "handlePageTitle", "showAlert", "alertMessageModel", "Lcom/go/disney/disneycruise/common/model/AlertMessageModel;", "onHyperlinkClicked", "url", "", "onToggle", "accordionViewState", "Lcom/go/disney/disneycruise/common/model/AccordionViewState;", "onDestroy", "Companion", "dcl-onboard_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
@SourceDebugExtension({"SMAP\nPaymentMethodFAQFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PaymentMethodFAQFragment.kt\ncom/go/disney/disneycruise/onboard/feature/paymentmethod/view/PaymentMethodFAQFragment\n+ 2 ViewModelExtensions.kt\ncom/go/disney/disneycruise/common/ext/ViewModelExtensionsKt\n+ 3 ViewModelExtensions.kt\ncom/go/disney/disneycruise/common/ext/ViewModelExtensionsKt$getViewModel$1\n*L\n1#1,166:1\n11#2,3:167\n14#2:171\n11#3:170\n*S KotlinDebug\n*F\n+ 1 PaymentMethodFAQFragment.kt\ncom/go/disney/disneycruise/onboard/feature/paymentmethod/view/PaymentMethodFAQFragment\n*L\n47#1:167,3\n47#1:171\n47#1:170\n*E\n"})
public final class PaymentMethodFAQFragment extends DclBaseRecyclerViewFragment implements OnHyperlinkClickListener, AccordionViewStateListener {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private AlertDialog alertDialog;
    private PaymentMethodActivityViewModel paymentMethodActivityViewModel;

    /* JADX INFO: renamed from: viewModel$delegate, reason: from kotlin metadata */
    private final Lazy viewModel = LazyKt.lazy(new Function0() { // from class: com.go.disney.disneycruise.onboard.feature.paymentmethod.view.PaymentMethodFAQFragment$$ExternalSyntheticLambda1
        public final Object invoke() {
            return PaymentMethodFAQFragment.viewModel_delegate$lambda$0(this.f$0);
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
    public final PaymentMethodFAQViewModel getViewModel() {
        return (PaymentMethodFAQViewModel) this.viewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final PaymentMethodFAQViewModel viewModel_delegate$lambda$0(PaymentMethodFAQFragment paymentMethodFAQFragment) {
        return (PaymentMethodFAQViewModel) ViewModelProviders.of(paymentMethodFAQFragment, paymentMethodFAQFragment.getViewModelFactory()).get(PaymentMethodFAQViewModel.class);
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

    @Override // com.go.disney.disneycruise.app.DclBaseRecyclerViewFragment, com.go.disney.disneycruise.app.DclFragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        handleFAQScreen();
        handlePageTitle();
        handleAlert();
        handleNavigation();
    }

    /* JADX INFO: renamed from: com.go.disney.disneycruise.onboard.feature.paymentmethod.view.PaymentMethodFAQFragment$handleAlert$1, reason: invalid class name */
    /* JADX INFO: compiled from: PaymentMethodFAQFragment.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    @DebugMetadata(c = "com.go.disney.disneycruise.onboard.feature.paymentmethod.view.PaymentMethodFAQFragment$handleAlert$1", f = "PaymentMethodFAQFragment.kt", i = {}, l = {70}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PaymentMethodFAQFragment.this.new AnonymousClass1(continuation);
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX INFO: renamed from: com.go.disney.disneycruise.onboard.feature.paymentmethod.view.PaymentMethodFAQFragment$handleAlert$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: PaymentMethodFAQFragment.kt */
        @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Lcom/go/disney/disneycruise/common/model/AlertMessageModel;"}, k = 3, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
        @DebugMetadata(c = "com.go.disney.disneycruise.onboard.feature.paymentmethod.view.PaymentMethodFAQFragment$handleAlert$1$1", f = "PaymentMethodFAQFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        static final class C00221 extends SuspendLambda implements Function2<AlertMessageModel, Continuation<? super Unit>, Object> {
            /* synthetic */ Object L$0;
            int label;
            final /* synthetic */ PaymentMethodFAQFragment this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C00221(PaymentMethodFAQFragment paymentMethodFAQFragment, Continuation<? super C00221> continuation) {
                super(2, continuation);
                this.this$0 = paymentMethodFAQFragment;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                C00221 c00221 = new C00221(this.this$0, continuation);
                c00221.L$0 = obj;
                return c00221;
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
                    PaymentMethodFAQFragment paymentMethodFAQFragment = this.this$0;
                    paymentMethodFAQFragment.showAlert(alertMessageModel);
                    paymentMethodFAQFragment.getViewModel().resetAlert();
                }
                return Unit.INSTANCE;
            }
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Flow<AlertMessageModel> alertMessageLiveData = PaymentMethodFAQFragment.this.getViewModel().getAlertMessageLiveData();
                C00221 c00221 = new C00221(PaymentMethodFAQFragment.this, null);
                this.label = 1;
                if (FlowKt.collectLatest(alertMessageLiveData, c00221, this) == coroutine_suspended) {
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

    /* JADX INFO: renamed from: com.go.disney.disneycruise.onboard.feature.paymentmethod.view.PaymentMethodFAQFragment$handleNavigation$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: PaymentMethodFAQFragment.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    @DebugMetadata(c = "com.go.disney.disneycruise.onboard.feature.paymentmethod.view.PaymentMethodFAQFragment$handleNavigation$1", f = "PaymentMethodFAQFragment.kt", i = {}, l = {81}, m = "invokeSuspend", n = {}, s = {})
    static final class C06091 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        C06091(Continuation<? super C06091> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PaymentMethodFAQFragment.this.new C06091(continuation);
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX INFO: renamed from: com.go.disney.disneycruise.onboard.feature.paymentmethod.view.PaymentMethodFAQFragment$handleNavigation$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: PaymentMethodFAQFragment.kt */
        @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Lcom/disney/wdpro/aligator/NavigationEntry;"}, k = 3, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
        @DebugMetadata(c = "com.go.disney.disneycruise.onboard.feature.paymentmethod.view.PaymentMethodFAQFragment$handleNavigation$1$1", f = "PaymentMethodFAQFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        static final class C00241 extends SuspendLambda implements Function2<NavigationEntry<?>, Continuation<? super Unit>, Object> {
            /* synthetic */ Object L$0;
            int label;
            final /* synthetic */ PaymentMethodFAQFragment this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C00241(PaymentMethodFAQFragment paymentMethodFAQFragment, Continuation<? super C00241> continuation) {
                super(2, continuation);
                this.this$0 = paymentMethodFAQFragment;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                C00241 c00241 = new C00241(this.this$0, continuation);
                c00241.L$0 = obj;
                return c00241;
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
                    PaymentMethodFAQFragment paymentMethodFAQFragment = this.this$0;
                    paymentMethodFAQFragment.navigate(null, navigationEntry);
                    paymentMethodFAQFragment.getViewModel().resetNavigation();
                }
                return Unit.INSTANCE;
            }
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Flow<NavigationEntry<?>> navigationListener = PaymentMethodFAQFragment.this.getViewModel().getNavigationListener();
                C00241 c00241 = new C00241(PaymentMethodFAQFragment.this, null);
                this.label = 1;
                if (FlowKt.collectLatest(navigationListener, c00241, this) == coroutine_suspended) {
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
        LifecycleOwnerKt.getLifecycleScope(this).launchWhenCreated(new C06091(null));
    }

    @Override // com.go.disney.disneycruise.app.DclBaseRecyclerViewFragment
    public Map<Integer, DelegateAdapter<?, ?>> getDaMap() {
        HashMap map = new HashMap();
        map.put(158, new RichTextViewDA(this, null, 2, null));
        map.put(159, new AccordionListViewDA(this, this));
        map.put(103, new ListItemDividerDA());
        return map;
    }

    /* JADX INFO: renamed from: com.go.disney.disneycruise.onboard.feature.paymentmethod.view.PaymentMethodFAQFragment$handleFAQScreen$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: PaymentMethodFAQFragment.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    @DebugMetadata(c = "com.go.disney.disneycruise.onboard.feature.paymentmethod.view.PaymentMethodFAQFragment$handleFAQScreen$1", f = "PaymentMethodFAQFragment.kt", i = {}, l = {100}, m = "invokeSuspend", n = {}, s = {})
    static final class C06081 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        C06081(Continuation<? super C06081> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PaymentMethodFAQFragment.this.new C06081(continuation);
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX INFO: renamed from: com.go.disney.disneycruise.onboard.feature.paymentmethod.view.PaymentMethodFAQFragment$handleFAQScreen$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: PaymentMethodFAQFragment.kt */
        @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Lcom/go/disney/disneycruise/onboard/feature/paymentmethod/view/PaymentMethodViewState;"}, k = 3, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
        @DebugMetadata(c = "com.go.disney.disneycruise.onboard.feature.paymentmethod.view.PaymentMethodFAQFragment$handleFAQScreen$1$1", f = "PaymentMethodFAQFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        static final class C00231 extends SuspendLambda implements Function2<PaymentMethodViewState, Continuation<? super Unit>, Object> {
            /* synthetic */ Object L$0;
            int label;
            final /* synthetic */ PaymentMethodFAQFragment this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C00231(PaymentMethodFAQFragment paymentMethodFAQFragment, Continuation<? super C00231> continuation) {
                super(2, continuation);
                this.this$0 = paymentMethodFAQFragment;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                C00231 c00231 = new C00231(this.this$0, continuation);
                c00231.L$0 = obj;
                return c00231;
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
                Flow<PaymentMethodViewState> faqScreenViewState = PaymentMethodFAQFragment.this.getViewModel().getFaqScreenViewState();
                C00231 c00231 = new C00231(PaymentMethodFAQFragment.this, null);
                this.label = 1;
                if (FlowKt.collectLatest(faqScreenViewState, c00231, this) == coroutine_suspended) {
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

    private final void handleFAQScreen() {
        LifecycleOwnerKt.getLifecycleScope(this).launchWhenCreated(new C06081(null));
    }

    /* JADX INFO: renamed from: com.go.disney.disneycruise.onboard.feature.paymentmethod.view.PaymentMethodFAQFragment$handlePageTitle$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: PaymentMethodFAQFragment.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    @DebugMetadata(c = "com.go.disney.disneycruise.onboard.feature.paymentmethod.view.PaymentMethodFAQFragment$handlePageTitle$1", f = "PaymentMethodFAQFragment.kt", i = {}, l = {122}, m = "invokeSuspend", n = {}, s = {})
    static final class C06101 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        C06101(Continuation<? super C06101> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PaymentMethodFAQFragment.this.new C06101(continuation);
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX INFO: renamed from: com.go.disney.disneycruise.onboard.feature.paymentmethod.view.PaymentMethodFAQFragment$handlePageTitle$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: PaymentMethodFAQFragment.kt */
        @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\u0010\u0000\u001a\u00020\u00012\u0018\u0010\u0002\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Lkotlin/Pair;", ""}, k = 3, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
        @DebugMetadata(c = "com.go.disney.disneycruise.onboard.feature.paymentmethod.view.PaymentMethodFAQFragment$handlePageTitle$1$1", f = "PaymentMethodFAQFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        static final class C00251 extends SuspendLambda implements Function2<Pair<? extends String, ? extends String>, Continuation<? super Unit>, Object> {
            /* synthetic */ Object L$0;
            int label;
            final /* synthetic */ PaymentMethodFAQFragment this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C00251(PaymentMethodFAQFragment paymentMethodFAQFragment, Continuation<? super C00251> continuation) {
                super(2, continuation);
                this.this$0 = paymentMethodFAQFragment;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                C00251 c00251 = new C00251(this.this$0, continuation);
                c00251.L$0 = obj;
                return c00251;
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
                Flow<Pair<String, String>> pageTitle = PaymentMethodFAQFragment.this.getViewModel().getPageTitle();
                C00251 c00251 = new C00251(PaymentMethodFAQFragment.this, null);
                this.label = 1;
                if (FlowKt.collectLatest(pageTitle, c00251, this) == coroutine_suspended) {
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
        LifecycleOwnerKt.getLifecycleScope(this).launchWhenCreated(new C06101(null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showAlert(final AlertMessageModel alertMessageModel) {
        this.alertDialog = KotlinExtensionsKt.showAlertMessage(this, alertMessageModel, new Function1() { // from class: com.go.disney.disneycruise.onboard.feature.paymentmethod.view.PaymentMethodFAQFragment$$ExternalSyntheticLambda0
            public final Object invoke(Object obj) {
                return PaymentMethodFAQFragment.showAlert$lambda$4$lambda$3(alertMessageModel, this, ((Integer) obj).intValue());
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit showAlert$lambda$4$lambda$3(AlertMessageModel alertMessageModel, PaymentMethodFAQFragment paymentMethodFAQFragment, int i) {
        Map<String, AssemblyButtonModel> buttons;
        AssemblyButtonModel assemblyButtonModel;
        String action;
        if (i == -2) {
            AlertDialog alertDialog = paymentMethodFAQFragment.alertDialog;
            if (alertDialog != null) {
                alertDialog.dismiss();
            }
        } else if (i == -1 && (buttons = alertMessageModel.getButtons()) != null && (assemblyButtonModel = buttons.get("ctaConfirmButton")) != null && (action = assemblyButtonModel.getAction()) != null) {
            paymentMethodFAQFragment.getViewModel().onNewUrl(action);
        }
        return Unit.INSTANCE;
    }

    @Override // com.go.disney.disneycruise.widget.OnHyperlinkClickListener
    public void onHyperlinkClicked(String url) {
        getViewModel().onHyperlinkClicked(url);
        getViewModel().trackInlineCTAAction();
    }

    @Override // com.go.disney.disneycruise.widget.AccordionViewStateListener
    public void onToggle(AccordionViewState accordionViewState) {
        Intrinsics.checkNotNullParameter(accordionViewState, "accordionViewState");
        getViewModel().onToggleAccordionView(accordionViewState);
    }

    @Override // com.go.disney.disneycruise.app.DclFragment
    public void onDestroy() {
        super.onDestroy();
        getViewModel().trackDismissAnalytics();
    }

    /* JADX INFO: compiled from: PaymentMethodFAQFragment.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0004\u001a\u00020\u0005¨\u0006\u0006"}, d2 = {"Lcom/go/disney/disneycruise/onboard/feature/paymentmethod/view/PaymentMethodFAQFragment$Companion;", "", "<init>", "()V", "newInstance", "Lcom/go/disney/disneycruise/onboard/feature/paymentmethod/view/PaymentMethodFAQFragment;", "dcl-onboard_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final PaymentMethodFAQFragment newInstance() {
            return new PaymentMethodFAQFragment();
        }
    }
}
