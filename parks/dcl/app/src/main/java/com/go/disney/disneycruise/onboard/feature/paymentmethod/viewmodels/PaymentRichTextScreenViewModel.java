package com.go.disney.disneycruise.onboard.feature.paymentmethod.viewmodels;

import androidx.lifecycle.FlowLiveDataConversions;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import com.disney.wdpro.commons.adapter.RecyclerViewType;
import com.go.disney.disneycruise.R$dimen;
import com.go.disney.disneycruise.R$string;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.common.adapter.RichTextViewRM;
import com.go.disney.disneycruise.common.model.Analytics;
import com.go.disney.disneycruise.common.model.ContentModel;
import com.go.disney.disneycruise.common.model.GenericPageModel;
import com.go.disney.disneycruise.onboard.feature.paymentmethod.analytics.PaymentContentPageAnalytics;
import com.go.disney.disneycruise.onboard.feature.paymentmethod.repository.PaymentMethodRepository;
import com.go.disney.disneycruise.onboard.feature.paymentmethod.view.PaymentMethodError;
import com.go.disney.disneycruise.onboard.feature.paymentmethod.view.PaymentMethodSuccess;
import com.go.disney.disneycruise.onboard.feature.paymentmethod.view.PaymentMethodViewState;
import com.go.disney.disneycruise.onboard.model.paymentmethod.PaymentMethodScreenModel;
import com.go.disney.disneycruise.util.ResourceProvider;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

/* JADX INFO: compiled from: PaymentRichTextScreenViewModel.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\b\u0007\u0018\u00002\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\b\u0010\u001a\u001a\u00020\u001bH\u0002J\b\u0010\u001c\u001a\u00020\u001bH\u0002J\b\u0010\u001d\u001a\u00020\u001bH\u0002J\u0018\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020 0\u001f2\b\u0010!\u001a\u0004\u0018\u00010\"H\u0002J\u0018\u0010#\u001a\b\u0012\u0004\u0012\u00020 0\u001f2\b\u0010$\u001a\u0004\u0018\u00010\"H\u0002J\u0016\u0010%\u001a\b\u0012\u0004\u0012\u00020 0\u001f2\u0006\u0010&\u001a\u00020\"H\u0002J\u0010\u0010'\u001a\u00020\u001b2\b\u0010(\u001a\u0004\u0018\u00010\rJ\u0010\u0010)\u001a\u00020\u001b2\b\u0010*\u001a\u0004\u0018\u00010\u0010J\u0010\u0010+\u001a\u00020\u001b2\b\u0010,\u001a\u0004\u0018\u00010\u0010J\u0006\u0010-\u001a\u00020\u001bJ\u0006\u0010.\u001a\u00020\u001bR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R&\u0010\n\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0006\u0012\u0004\u0018\u00010\r\u0012\u0006\u0012\u0004\u0018\u00010\r\u0018\u00010\f0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u000e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\r0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00130\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R)\u0010\u0014\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0006\u0012\u0004\u0018\u00010\r\u0012\u0006\u0012\u0004\u0018\u00010\r\u0018\u00010\f0\u0015¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00130\u0015¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0017¨\u0006/"}, d2 = {"Lcom/go/disney/disneycruise/onboard/feature/paymentmethod/viewmodels/PaymentRichTextScreenViewModel;", "Landroidx/lifecycle/ViewModel;", "repository", "Lcom/go/disney/disneycruise/onboard/feature/paymentmethod/repository/PaymentMethodRepository;", "paymentContentPageAnalytics", "Lcom/go/disney/disneycruise/onboard/feature/paymentmethod/analytics/PaymentContentPageAnalytics;", "resourceProvider", "Lcom/go/disney/disneycruise/util/ResourceProvider;", "<init>", "(Lcom/go/disney/disneycruise/onboard/feature/paymentmethod/repository/PaymentMethodRepository;Lcom/go/disney/disneycruise/onboard/feature/paymentmethod/analytics/PaymentContentPageAnalytics;Lcom/go/disney/disneycruise/util/ResourceProvider;)V", "_pageTitle", "Landroidx/lifecycle/MutableLiveData;", "Lkotlin/Pair;", "", "_pageType", "dismissAnalytics", "Lcom/go/disney/disneycruise/common/model/Analytics;", "inlineCTAAnalytics", "_richTextViewState", "Lcom/go/disney/disneycruise/onboard/feature/paymentmethod/view/PaymentMethodViewState;", "pageTitle", "Lkotlinx/coroutines/flow/Flow;", "getPageTitle", "()Lkotlinx/coroutines/flow/Flow;", "richTextViewState", "getRichTextViewState", "getPaymentRichTextScreen", "", "setRtvErrorState", "getPaymentInfoAnalyticsDataPoint", "buildChargingPrivilegesScreen", "", "Lcom/disney/wdpro/commons/adapter/RecyclerViewType;", "chargingPrivilegesScreen", "Lcom/go/disney/disneycruise/common/model/GenericPageModel;", "buildPayForScreen", "payForScreen", "getRichTextScreenRm", "richTextScreen", "setPageType", "pageType", "trackState", "mobileAnalytics", "trackAction", "analytics", "trackDismissAnalytics", "trackInlineCTAAction", "dcl-onboard_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PaymentRichTextScreenViewModel extends ViewModel {
    private final MutableLiveData<Pair<String, String>> _pageTitle;
    private final MutableLiveData<String> _pageType;
    private final MutableLiveData<PaymentMethodViewState> _richTextViewState;
    private Analytics dismissAnalytics;
    private Analytics inlineCTAAnalytics;
    private final Flow<Pair<String, String>> pageTitle;
    private final PaymentContentPageAnalytics paymentContentPageAnalytics;
    private final PaymentMethodRepository repository;
    private final ResourceProvider resourceProvider;
    private final Flow<PaymentMethodViewState> richTextViewState;

    @Inject
    public PaymentRichTextScreenViewModel(PaymentMethodRepository repository, PaymentContentPageAnalytics paymentContentPageAnalytics, ResourceProvider resourceProvider) {
        Intrinsics.checkNotNullParameter(repository, "repository");
        Intrinsics.checkNotNullParameter(paymentContentPageAnalytics, "paymentContentPageAnalytics");
        Intrinsics.checkNotNullParameter(resourceProvider, "resourceProvider");
        this.repository = repository;
        this.paymentContentPageAnalytics = paymentContentPageAnalytics;
        this.resourceProvider = resourceProvider;
        MutableLiveData<Pair<String, String>> mutableLiveData = new MutableLiveData<>(null);
        this._pageTitle = mutableLiveData;
        this._pageType = new MutableLiveData<>(null);
        MutableLiveData<PaymentMethodViewState> mutableLiveData2 = new MutableLiveData<>();
        this._richTextViewState = mutableLiveData2;
        this.pageTitle = FlowLiveDataConversions.asFlow(mutableLiveData);
        this.richTextViewState = FlowLiveDataConversions.asFlow(mutableLiveData2);
        getPaymentRichTextScreen();
        getPaymentInfoAnalyticsDataPoint();
    }

    public final Flow<Pair<String, String>> getPageTitle() {
        return this.pageTitle;
    }

    public final Flow<PaymentMethodViewState> getRichTextViewState() {
        return this.richTextViewState;
    }

    /* JADX INFO: renamed from: com.go.disney.disneycruise.onboard.feature.paymentmethod.viewmodels.PaymentRichTextScreenViewModel$getPaymentRichTextScreen$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: PaymentRichTextScreenViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.go.disney.disneycruise.onboard.feature.paymentmethod.viewmodels.PaymentRichTextScreenViewModel$getPaymentRichTextScreen$1", f = "PaymentRichTextScreenViewModel.kt", i = {}, l = {DelegateType.PAST_VOYAGE_HEADER}, m = "invokeSuspend", n = {}, s = {})
    static final class C14221 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        C14221(Continuation<? super C14221> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PaymentRichTextScreenViewModel.this.new C14221(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C14221) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX INFO: renamed from: com.go.disney.disneycruise.onboard.feature.paymentmethod.viewmodels.PaymentRichTextScreenViewModel$getPaymentRichTextScreen$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: PaymentRichTextScreenViewModel.kt */
        @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n"}, d2 = {"<anonymous>", "", "it", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "com.go.disney.disneycruise.onboard.feature.paymentmethod.viewmodels.PaymentRichTextScreenViewModel$getPaymentRichTextScreen$1$1", f = "PaymentRichTextScreenViewModel.kt", i = {}, l = {51, 58}, m = "invokeSuspend", n = {}, s = {})
        static final class C01851 extends SuspendLambda implements Function2<String, Continuation<? super Unit>, Object> {
            /* synthetic */ Object L$0;
            int label;
            final /* synthetic */ PaymentRichTextScreenViewModel this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C01851(PaymentRichTextScreenViewModel paymentRichTextScreenViewModel, Continuation<? super C01851> continuation) {
                super(2, continuation);
                this.this$0 = paymentRichTextScreenViewModel;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                C01851 c01851 = new C01851(this.this$0, continuation);
                c01851.L$0 = obj;
                return c01851;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(String str, Continuation<? super Unit> continuation) {
                return ((C01851) create(str, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            /* JADX WARN: Code restructure failed: missing block: B:13:0x0042, code lost:
            
                if (kotlinx.coroutines.flow.FlowKt.collectLatest(r6, r2, r5) == r0) goto L17;
             */
            /* JADX WARN: Code restructure failed: missing block: B:16:0x005c, code lost:
            
                if (kotlinx.coroutines.flow.FlowKt.collectLatest(r6, r3, r5) == r0) goto L17;
             */
            /* JADX WARN: Code restructure failed: missing block: B:17:0x005e, code lost:
            
                return r0;
             */
            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    if (Intrinsics.areEqual((String) this.L$0, "more/my_account/payment-method/pay-for")) {
                        Flow<GenericPageModel> payForScreenFlow = this.this$0.repository.getPayForScreenFlow();
                        C01861 c01861 = new C01861(this.this$0, null);
                        this.label = 1;
                    } else {
                        Flow<GenericPageModel> chargingPrivilegesScreenFlow = this.this$0.repository.getChargingPrivilegesScreenFlow();
                        AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.this$0, null);
                        this.label = 2;
                    }
                } else {
                    if (i != 1 && i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: com.go.disney.disneycruise.onboard.feature.paymentmethod.viewmodels.PaymentRichTextScreenViewModel$getPaymentRichTextScreen$1$1$1, reason: invalid class name and collision with other inner class name */
            /* JADX INFO: compiled from: PaymentRichTextScreenViewModel.kt */
            @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n"}, d2 = {"<anonymous>", "", "payForScreen", "Lcom/go/disney/disneycruise/common/model/GenericPageModel;"}, k = 3, mv = {2, 1, 0}, xi = 48)
            @DebugMetadata(c = "com.go.disney.disneycruise.onboard.feature.paymentmethod.viewmodels.PaymentRichTextScreenViewModel$getPaymentRichTextScreen$1$1$1", f = "PaymentRichTextScreenViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
            static final class C01861 extends SuspendLambda implements Function2<GenericPageModel, Continuation<? super Unit>, Object> {
                /* synthetic */ Object L$0;
                int label;
                final /* synthetic */ PaymentRichTextScreenViewModel this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                C01861(PaymentRichTextScreenViewModel paymentRichTextScreenViewModel, Continuation<? super C01861> continuation) {
                    super(2, continuation);
                    this.this$0 = paymentRichTextScreenViewModel;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    C01861 c01861 = new C01861(this.this$0, continuation);
                    c01861.L$0 = obj;
                    return c01861;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(GenericPageModel genericPageModel, Continuation<? super Unit> continuation) {
                    return ((C01861) create(genericPageModel, continuation)).invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    if (this.label != 0) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    GenericPageModel genericPageModel = (GenericPageModel) this.L$0;
                    if (genericPageModel == null) {
                        this.this$0.setRtvErrorState();
                    } else {
                        PaymentRichTextScreenViewModel paymentRichTextScreenViewModel = this.this$0;
                        paymentRichTextScreenViewModel._richTextViewState.setValue(new PaymentMethodSuccess(paymentRichTextScreenViewModel.buildPayForScreen(genericPageModel)));
                    }
                    return Unit.INSTANCE;
                }
            }

            /* JADX INFO: renamed from: com.go.disney.disneycruise.onboard.feature.paymentmethod.viewmodels.PaymentRichTextScreenViewModel$getPaymentRichTextScreen$1$1$2, reason: invalid class name */
            /* JADX INFO: compiled from: PaymentRichTextScreenViewModel.kt */
            @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n"}, d2 = {"<anonymous>", "", "chargingPrivilegesScreen", "Lcom/go/disney/disneycruise/common/model/GenericPageModel;"}, k = 3, mv = {2, 1, 0}, xi = 48)
            @DebugMetadata(c = "com.go.disney.disneycruise.onboard.feature.paymentmethod.viewmodels.PaymentRichTextScreenViewModel$getPaymentRichTextScreen$1$1$2", f = "PaymentRichTextScreenViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
            static final class AnonymousClass2 extends SuspendLambda implements Function2<GenericPageModel, Continuation<? super Unit>, Object> {
                /* synthetic */ Object L$0;
                int label;
                final /* synthetic */ PaymentRichTextScreenViewModel this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                AnonymousClass2(PaymentRichTextScreenViewModel paymentRichTextScreenViewModel, Continuation<? super AnonymousClass2> continuation) {
                    super(2, continuation);
                    this.this$0 = paymentRichTextScreenViewModel;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.this$0, continuation);
                    anonymousClass2.L$0 = obj;
                    return anonymousClass2;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(GenericPageModel genericPageModel, Continuation<? super Unit> continuation) {
                    return ((AnonymousClass2) create(genericPageModel, continuation)).invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    if (this.label != 0) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    GenericPageModel genericPageModel = (GenericPageModel) this.L$0;
                    if (genericPageModel == null) {
                        this.this$0.setRtvErrorState();
                    } else {
                        PaymentRichTextScreenViewModel paymentRichTextScreenViewModel = this.this$0;
                        paymentRichTextScreenViewModel._richTextViewState.setValue(new PaymentMethodSuccess(paymentRichTextScreenViewModel.buildChargingPrivilegesScreen(genericPageModel)));
                    }
                    return Unit.INSTANCE;
                }
            }
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Flow flowAsFlow = FlowLiveDataConversions.asFlow(PaymentRichTextScreenViewModel.this._pageType);
                C01851 c01851 = new C01851(PaymentRichTextScreenViewModel.this, null);
                this.label = 1;
                if (FlowKt.collectLatest(flowAsFlow, c01851, this) == coroutine_suspended) {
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

    private final void getPaymentRichTextScreen() {
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new C14221(null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setRtvErrorState() {
        this._richTextViewState.setValue(new PaymentMethodError(ResourceProvider.getString$default(this.resourceProvider, R$string.common_page_load_error_message, null, 2, null), ResourceProvider.getString$default(this.resourceProvider, R$string.warning_icon, null, 2, null)));
    }

    /* JADX INFO: renamed from: com.go.disney.disneycruise.onboard.feature.paymentmethod.viewmodels.PaymentRichTextScreenViewModel$getPaymentInfoAnalyticsDataPoint$1, reason: invalid class name */
    /* JADX INFO: compiled from: PaymentRichTextScreenViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.go.disney.disneycruise.onboard.feature.paymentmethod.viewmodels.PaymentRichTextScreenViewModel$getPaymentInfoAnalyticsDataPoint$1", f = "PaymentRichTextScreenViewModel.kt", i = {}, l = {79}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PaymentRichTextScreenViewModel.this.new AnonymousClass1(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX INFO: renamed from: com.go.disney.disneycruise.onboard.feature.paymentmethod.viewmodels.PaymentRichTextScreenViewModel$getPaymentInfoAnalyticsDataPoint$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: PaymentRichTextScreenViewModel.kt */
        @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n"}, d2 = {"<anonymous>", "", "paymentMethodScreenAnalytics", "Lcom/go/disney/disneycruise/onboard/model/paymentmethod/PaymentMethodScreenModel;"}, k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "com.go.disney.disneycruise.onboard.feature.paymentmethod.viewmodels.PaymentRichTextScreenViewModel$getPaymentInfoAnalyticsDataPoint$1$1", f = "PaymentRichTextScreenViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        static final class C01841 extends SuspendLambda implements Function2<PaymentMethodScreenModel, Continuation<? super Unit>, Object> {
            /* synthetic */ Object L$0;
            int label;
            final /* synthetic */ PaymentRichTextScreenViewModel this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C01841(PaymentRichTextScreenViewModel paymentRichTextScreenViewModel, Continuation<? super C01841> continuation) {
                super(2, continuation);
                this.this$0 = paymentRichTextScreenViewModel;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                C01841 c01841 = new C01841(this.this$0, continuation);
                c01841.L$0 = obj;
                return c01841;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(PaymentMethodScreenModel paymentMethodScreenModel, Continuation<? super Unit> continuation) {
                return ((C01841) create(paymentMethodScreenModel, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                PaymentMethodScreenModel paymentMethodScreenModel = (PaymentMethodScreenModel) this.L$0;
                if (paymentMethodScreenModel != null) {
                    PaymentRichTextScreenViewModel paymentRichTextScreenViewModel = this.this$0;
                    Map<String, Analytics> functionalAnalytics = paymentMethodScreenModel.getFunctionalAnalytics();
                    paymentRichTextScreenViewModel.inlineCTAAnalytics = functionalAnalytics != null ? functionalAnalytics.get("inlineCTAAction") : null;
                }
                return Unit.INSTANCE;
            }
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Flow<PaymentMethodScreenModel> paymentMethodScreenFlow = PaymentRichTextScreenViewModel.this.repository.getPaymentMethodScreenFlow();
                C01841 c01841 = new C01841(PaymentRichTextScreenViewModel.this, null);
                this.label = 1;
                if (FlowKt.collectLatest(paymentMethodScreenFlow, c01841, this) == coroutine_suspended) {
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

    private final void getPaymentInfoAnalyticsDataPoint() {
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new AnonymousClass1(null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final List<RecyclerViewType> buildChargingPrivilegesScreen(GenericPageModel chargingPrivilegesScreen) {
        ContentModel content;
        String title;
        String title2;
        if (chargingPrivilegesScreen != null && (content = chargingPrivilegesScreen.getContent()) != null && (title = content.getTitle()) != null) {
            MutableLiveData<Pair<String, String>> mutableLiveData = this._pageTitle;
            ContentModel contentAccessibility = chargingPrivilegesScreen.getContentAccessibility();
            if (contentAccessibility == null || (title2 = contentAccessibility.getTitle()) == null) {
                title2 = title;
            }
            mutableLiveData.setValue(new Pair<>(title, title2));
            this.dismissAnalytics = chargingPrivilegesScreen.getDismissAnalytics();
            trackState(chargingPrivilegesScreen.getStateAnalytics());
            return getRichTextScreenRm(chargingPrivilegesScreen);
        }
        return CollectionsKt.emptyList();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final List<RecyclerViewType> buildPayForScreen(GenericPageModel payForScreen) {
        ContentModel content;
        String title;
        String title2;
        if (payForScreen != null && (content = payForScreen.getContent()) != null && (title = content.getTitle()) != null) {
            MutableLiveData<Pair<String, String>> mutableLiveData = this._pageTitle;
            ContentModel contentAccessibility = payForScreen.getContentAccessibility();
            if (contentAccessibility == null || (title2 = contentAccessibility.getTitle()) == null) {
                title2 = title;
            }
            mutableLiveData.setValue(new Pair<>(title, title2));
            this.dismissAnalytics = payForScreen.getDismissAnalytics();
            trackState(payForScreen.getStateAnalytics());
            return getRichTextScreenRm(payForScreen);
        }
        return CollectionsKt.emptyList();
    }

    private final List<RecyclerViewType> getRichTextScreenRm(GenericPageModel richTextScreen) {
        ContentModel content = richTextScreen.getContent();
        return CollectionsKt.listOf(new RichTextViewRM(content != null ? content.getSubtitle() : null, Integer.valueOf(R$dimen.margin16), Integer.valueOf(R$dimen.margin24), Integer.valueOf(com.disney.wdpro.R$dimen.margin_2), null, 16, null));
    }

    public final void setPageType(String pageType) {
        this._pageType.setValue(pageType);
    }

    public final void trackState(Analytics mobileAnalytics) {
        this.paymentContentPageAnalytics.trackState(mobileAnalytics);
    }

    public final void trackAction(Analytics analytics) {
        this.paymentContentPageAnalytics.trackAction(analytics);
    }

    public final void trackDismissAnalytics() {
        this.paymentContentPageAnalytics.trackAction(this.dismissAnalytics);
    }

    public final void trackInlineCTAAction() {
        this.paymentContentPageAnalytics.trackAction(this.inlineCTAAnalytics);
    }
}
