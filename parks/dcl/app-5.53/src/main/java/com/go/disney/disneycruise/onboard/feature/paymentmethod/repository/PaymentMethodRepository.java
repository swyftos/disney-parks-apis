package com.go.disney.disneycruise.onboard.feature.paymentmethod.repository;

import androidx.lifecycle.FlowLiveDataConversions;
import androidx.lifecycle.MutableLiveData;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.common.model.GenericPageModel;
import com.go.disney.disneycruise.onboard.data.assemblyservice.AssemblyServiceApiClient;
import com.go.disney.disneycruise.onboard.feature.paymentmethod.di.PaymentMethodScope;
import com.go.disney.disneycruise.onboard.listeners.DclApplicationGlobalActionListener;
import com.go.disney.disneycruise.onboard.model.paymentmethod.PaymentMethodScreenModel;
import com.go.disney.disneycruise.onboard.model.paymentmethod.ResponsePaymentMethodModel;
import com.newrelic.agent.android.NewRelic;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.MainCoroutineDispatcher;
import kotlinx.coroutines.flow.Flow;
import retrofit2.Response;

/* JADX INFO: compiled from: PaymentMethodRepository.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@PaymentMethodScope
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000e\u0010 \u001a\u00020!H\u0086@¢\u0006\u0002\u0010\"J\b\u0010#\u001a\u00020!H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\r\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u000e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u000f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0010\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00110\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0019\u0010\u0012\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\u0013¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0019\u0010\u0016\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\u0013¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0015R\u0019\u0010\u0018\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\u0013¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0015R\u0019\u0010\u001a\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\u0013¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0015R\u0019\u0010\u001c\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\u0013¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0015R\u0019\u0010\u001e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00110\u0013¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0015¨\u0006$"}, d2 = {"Lcom/go/disney/disneycruise/onboard/feature/paymentmethod/repository/PaymentMethodRepository;", "", "assemblyServiceApiClient", "Lcom/go/disney/disneycruise/onboard/data/assemblyservice/AssemblyServiceApiClient;", "dclApplicationGlobalActionListener", "Lcom/go/disney/disneycruise/onboard/listeners/DclApplicationGlobalActionListener;", "<init>", "(Lcom/go/disney/disneycruise/onboard/data/assemblyservice/AssemblyServiceApiClient;Lcom/go/disney/disneycruise/onboard/listeners/DclApplicationGlobalActionListener;)V", "_paymentMethodScreenFlow", "Landroidx/lifecycle/MutableLiveData;", "Lcom/go/disney/disneycruise/onboard/model/paymentmethod/PaymentMethodScreenModel;", "_modifyPaymentScreenFlow", "Lcom/go/disney/disneycruise/common/model/GenericPageModel;", "_chargingPrivilegesScreenFlow", "_faqScreenFlow", "_payForScreenFlow", "_paymentMethodErrorState", "Lcom/go/disney/disneycruise/onboard/feature/paymentmethod/repository/PaymentMethodErrorState;", "paymentMethodScreenFlow", "Lkotlinx/coroutines/flow/Flow;", "getPaymentMethodScreenFlow", "()Lkotlinx/coroutines/flow/Flow;", "modifyPaymentScreenFlow", "getModifyPaymentScreenFlow", "chargingPrivilegesScreenFlow", "getChargingPrivilegesScreenFlow", "faqScreenFlow", "getFaqScreenFlow", "payForScreenFlow", "getPayForScreenFlow", "paymentMethodErrorState", "getPaymentMethodErrorState", "fetchPaymentsMethod", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "clearAppData", "dcl-onboard_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final class PaymentMethodRepository {
    private final MutableLiveData<GenericPageModel> _chargingPrivilegesScreenFlow;
    private final MutableLiveData<GenericPageModel> _faqScreenFlow;
    private final MutableLiveData<GenericPageModel> _modifyPaymentScreenFlow;
    private final MutableLiveData<GenericPageModel> _payForScreenFlow;
    private final MutableLiveData<PaymentMethodErrorState> _paymentMethodErrorState;
    private final MutableLiveData<PaymentMethodScreenModel> _paymentMethodScreenFlow;
    private final AssemblyServiceApiClient assemblyServiceApiClient;
    private final Flow<GenericPageModel> chargingPrivilegesScreenFlow;
    private final DclApplicationGlobalActionListener dclApplicationGlobalActionListener;
    private final Flow<GenericPageModel> faqScreenFlow;
    private final Flow<GenericPageModel> modifyPaymentScreenFlow;
    private final Flow<GenericPageModel> payForScreenFlow;
    private final Flow<PaymentMethodErrorState> paymentMethodErrorState;
    private final Flow<PaymentMethodScreenModel> paymentMethodScreenFlow;

    /* JADX INFO: renamed from: com.go.disney.disneycruise.onboard.feature.paymentmethod.repository.PaymentMethodRepository$fetchPaymentsMethod$1, reason: invalid class name */
    /* JADX INFO: compiled from: PaymentMethodRepository.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    @DebugMetadata(c = "com.go.disney.disneycruise.onboard.feature.paymentmethod.repository.PaymentMethodRepository", f = "PaymentMethodRepository.kt", i = {0, 1}, l = {53, 73}, m = "fetchPaymentsMethod", n = {"this", "this"}, s = {"L$0", "L$0"})
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return PaymentMethodRepository.this.fetchPaymentsMethod(this);
        }
    }

    @Inject
    public PaymentMethodRepository(AssemblyServiceApiClient assemblyServiceApiClient, DclApplicationGlobalActionListener dclApplicationGlobalActionListener) {
        Intrinsics.checkNotNullParameter(assemblyServiceApiClient, "assemblyServiceApiClient");
        Intrinsics.checkNotNullParameter(dclApplicationGlobalActionListener, "dclApplicationGlobalActionListener");
        this.assemblyServiceApiClient = assemblyServiceApiClient;
        this.dclApplicationGlobalActionListener = dclApplicationGlobalActionListener;
        MutableLiveData<PaymentMethodScreenModel> mutableLiveData = new MutableLiveData<>((Object) null);
        this._paymentMethodScreenFlow = mutableLiveData;
        MutableLiveData<GenericPageModel> mutableLiveData2 = new MutableLiveData<>((Object) null);
        this._modifyPaymentScreenFlow = mutableLiveData2;
        MutableLiveData<GenericPageModel> mutableLiveData3 = new MutableLiveData<>((Object) null);
        this._chargingPrivilegesScreenFlow = mutableLiveData3;
        MutableLiveData<GenericPageModel> mutableLiveData4 = new MutableLiveData<>((Object) null);
        this._faqScreenFlow = mutableLiveData4;
        MutableLiveData<GenericPageModel> mutableLiveData5 = new MutableLiveData<>((Object) null);
        this._payForScreenFlow = mutableLiveData5;
        MutableLiveData<PaymentMethodErrorState> mutableLiveData6 = new MutableLiveData<>((Object) null);
        this._paymentMethodErrorState = mutableLiveData6;
        this.paymentMethodScreenFlow = FlowLiveDataConversions.asFlow(mutableLiveData);
        this.modifyPaymentScreenFlow = FlowLiveDataConversions.asFlow(mutableLiveData2);
        this.chargingPrivilegesScreenFlow = FlowLiveDataConversions.asFlow(mutableLiveData3);
        this.faqScreenFlow = FlowLiveDataConversions.asFlow(mutableLiveData4);
        this.payForScreenFlow = FlowLiveDataConversions.asFlow(mutableLiveData5);
        this.paymentMethodErrorState = FlowLiveDataConversions.asFlow(mutableLiveData6);
    }

    public final Flow<PaymentMethodScreenModel> getPaymentMethodScreenFlow() {
        return this.paymentMethodScreenFlow;
    }

    public final Flow<GenericPageModel> getModifyPaymentScreenFlow() {
        return this.modifyPaymentScreenFlow;
    }

    public final Flow<GenericPageModel> getChargingPrivilegesScreenFlow() {
        return this.chargingPrivilegesScreenFlow;
    }

    public final Flow<GenericPageModel> getFaqScreenFlow() {
        return this.faqScreenFlow;
    }

    public final Flow<GenericPageModel> getPayForScreenFlow() {
        return this.payForScreenFlow;
    }

    public final Flow<PaymentMethodErrorState> getPaymentMethodErrorState() {
        return this.paymentMethodErrorState;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x00e8, code lost:
    
        if (kotlinx.coroutines.BuildersKt.withContext(r7, r2, r0) == r1) goto L46;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object fetchPaymentsMethod(Continuation<? super Unit> continuation) {
        AnonymousClass1 anonymousClass1;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            int i = anonymousClass1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        Object paymentMethod = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = anonymousClass1.label;
        try {
            if (i2 == 0) {
                ResultKt.throwOnFailure(paymentMethod);
                this._paymentMethodScreenFlow.setValue((Object) null);
                this._paymentMethodErrorState.setValue((Object) null);
                AssemblyServiceApiClient assemblyServiceApiClient = this.assemblyServiceApiClient;
                anonymousClass1.L$0 = this;
                anonymousClass1.label = 1;
                paymentMethod = assemblyServiceApiClient.getPaymentMethod(anonymousClass1);
                if (paymentMethod == coroutine_suspended) {
                }
                return coroutine_suspended;
            }
            if (i2 == 1) {
                this = (PaymentMethodRepository) anonymousClass1.L$0;
                ResultKt.throwOnFailure(paymentMethod);
            } else {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(paymentMethod);
            }
            return Unit.INSTANCE;
            Response response = (Response) paymentMethod;
            if (response.isSuccessful()) {
                ResponsePaymentMethodModel responsePaymentMethodModel = (ResponsePaymentMethodModel) response.body();
                if (responsePaymentMethodModel != null) {
                    PaymentMethodScreenModel paymentMethodScreen = responsePaymentMethodModel.getPaymentMethodScreen();
                    if (paymentMethodScreen != null) {
                        this._paymentMethodScreenFlow.setValue(paymentMethodScreen);
                    } else {
                        this._paymentMethodErrorState.setValue(UnknownError.INSTANCE);
                    }
                    this._modifyPaymentScreenFlow.setValue(responsePaymentMethodModel.getModifyPaymentScreen());
                    this._chargingPrivilegesScreenFlow.setValue(responsePaymentMethodModel.getChargingPrivilegesScreen());
                    this._faqScreenFlow.setValue(responsePaymentMethodModel.getFaqScreen());
                    this._payForScreenFlow.setValue(responsePaymentMethodModel.getPayForScreen());
                }
            } else {
                int iCode = response.code();
                if (iCode == 401) {
                    MainCoroutineDispatcher main = Dispatchers.getMain();
                    AnonymousClass3 anonymousClass3 = this.new AnonymousClass3(null);
                    anonymousClass1.L$0 = this;
                    anonymousClass1.label = 2;
                } else if (iCode == 403) {
                    this._paymentMethodErrorState.setValue(new ForbiddenError(null, null, 3, null));
                } else if (iCode == 500) {
                    this._paymentMethodErrorState.setValue(new InternalServerError(null, null, 3, null));
                } else {
                    this._paymentMethodErrorState.setValue(UnknownError.INSTANCE);
                }
            }
        } catch (Exception e) {
            this._paymentMethodErrorState.setValue(UnknownError.INSTANCE);
            NewRelic.recordHandledException(e);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.go.disney.disneycruise.onboard.feature.paymentmethod.repository.PaymentMethodRepository$fetchPaymentsMethod$3, reason: invalid class name */
    /* JADX INFO: compiled from: PaymentMethodRepository.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    @DebugMetadata(c = "com.go.disney.disneycruise.onboard.feature.paymentmethod.repository.PaymentMethodRepository$fetchPaymentsMethod$3", f = "PaymentMethodRepository.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass3(Continuation<? super AnonymousClass3> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PaymentMethodRepository.this.new AnonymousClass3(continuation);
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                PaymentMethodRepository.this.clearAppData();
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void clearAppData() {
        this.dclApplicationGlobalActionListener.clearAppData();
    }
}
