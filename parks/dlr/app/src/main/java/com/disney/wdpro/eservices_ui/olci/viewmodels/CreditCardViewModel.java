package com.disney.wdpro.eservices_ui.olci.viewmodels;

import androidx.lifecycle.r1;
import androidx.lifecycle.s1;
import com.disney.wdpro.eservices_ui.key.domain.BluetoothController;
import com.disney.wdpro.eservices_ui.olci.data.PaymentManager;
import com.disney.wdpro.eservices_ui.olci.data.PaymentManagerImpl;
import com.disney.wdpro.eservices_ui.olci.data.dto.checkin.DpayScreenData;
import com.disney.wdpro.eservices_ui.olci.domain.repository.CreditCardRepository;
import com.disney.wdpro.eservices_ui.olci.ui.activities.DPayProcessBridge;
import com.disney.wdpro.eservices_ui.olci.ui.screens.model.OlciAddCreditCardError;
import com.disney.wdpro.eservices_ui.olci.ui.screens.model.OlciAddCreditCardState;
import com.disney.wdpro.eservices_ui.olci.utils.CCUtils;
import com.disney.wdpro.eservices_ui.olci.utils.OlciNewRelicUtils;
import com.disney.wdpro.paymentsui.constants.PaymentsAnalyticsEvent;
import com.disney.wdpro.paymentsui.model.BasicCardDetails;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CancellationException;
import javax.inject.Inject;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.f2;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.i;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.r0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import zm0.d0;
import zm0.h0;
import zm0.j;
import zm0.s0;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 22\u00020\u0001:\u00012B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J+\u0010\u000e\u001a\u00020\f2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0018\u0010\u0012\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\u0010H\u0082@¢\u0006\u0004\b\u0012\u0010\u0013J\u0018\u0010\u0016\u001a\u00020\f2\u0006\u0010\u0015\u001a\u00020\u0014H\u0082@¢\u0006\u0004\b\u0016\u0010\u0017J\u0015\u0010\u0018\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0018\u0010\u0019J3\u0010\u001c\u001a\u00020\f2\u0006\u0010\u001b\u001a\u00020\u001a2\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b¢\u0006\u0004\b\u001c\u0010\u001dJ\r\u0010\u001e\u001a\u00020\f¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00020\fH\u0014¢\u0006\u0004\b \u0010\u001fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010!R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\"R\u001a\u0010%\u001a\b\u0012\u0004\u0012\u00020$0#8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010&R\u001d\u0010(\u001a\b\u0012\u0004\u0012\u00020$0'8\u0006¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+R\u0018\u0010-\u001a\u0004\u0018\u00010,8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b-\u0010.R\u0018\u00100\u001a\u0004\u0018\u00010/8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u00101¨\u00063"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/viewmodels/CreditCardViewModel;", "Landroidx/lifecycle/r1;", "Lcom/disney/wdpro/eservices_ui/olci/domain/repository/CreditCardRepository;", "creditCardRepository", "Lcom/disney/wdpro/eservices_ui/olci/data/PaymentManager;", "paymentManager", "<init>", "(Lcom/disney/wdpro/eservices_ui/olci/domain/repository/CreditCardRepository;Lcom/disney/wdpro/eservices_ui/olci/data/PaymentManager;)V", "", "Lcom/disney/wdpro/paymentsui/model/BasicCardDetails;", "cards", "Lkotlin/Function0;", "", "onSaveSuccess", "onSuccessCardSave", "(Ljava/util/List;Lkotlin/jvm/functions/Function0;)V", "Lcom/disney/wdpro/eservices_ui/olci/ui/activities/DPayProcessBridge;", "dPayProcessBridge", "managePaymentEvents", "(Lcom/disney/wdpro/eservices_ui/olci/ui/activities/DPayProcessBridge;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/disney/wdpro/eservices_ui/olci/data/PaymentManagerImpl$PaymentEvent$OnCardsProcessed;", "event", "onCardsProcessed", "(Lcom/disney/wdpro/eservices_ui/olci/data/PaymentManagerImpl$PaymentEvent$OnCardsProcessed;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "startDPayFlow", "(Lcom/disney/wdpro/eservices_ui/olci/ui/activities/DPayProcessBridge;)V", "", "isReady", "onPaymentSave", "(ZLjava/util/List;Lkotlin/jvm/functions/Function0;)V", "dismissError", "()V", "onCleared", "Lcom/disney/wdpro/eservices_ui/olci/domain/repository/CreditCardRepository;", "Lcom/disney/wdpro/eservices_ui/olci/data/PaymentManager;", "Lzm0/d0;", "Lcom/disney/wdpro/eservices_ui/olci/ui/screens/model/OlciAddCreditCardState;", "_creditCardState", "Lzm0/d0;", "Lkotlinx/coroutines/flow/StateFlow;", "creditCardState", "Lkotlinx/coroutines/flow/StateFlow;", "getCreditCardState", "()Lkotlinx/coroutines/flow/StateFlow;", "Lkotlinx/coroutines/f2;", "job", "Lkotlinx/coroutines/f2;", "Lcom/disney/wdpro/paymentsui/constants/PaymentsAnalyticsEvent;", "userEvent", "Lcom/disney/wdpro/paymentsui/constants/PaymentsAnalyticsEvent;", "Companion", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCreditCardViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CreditCardViewModel.kt\ncom/disney/wdpro/eservices_ui/olci/viewmodels/CreditCardViewModel\n+ 2 StateFlow.kt\nkotlinx/coroutines/flow/StateFlowKt\n*L\n1#1,230:1\n230#2,5:231\n230#2,5:236\n230#2,5:241\n230#2,5:246\n230#2,5:251\n230#2,5:256\n230#2,5:261\n*S KotlinDebug\n*F\n+ 1 CreditCardViewModel.kt\ncom/disney/wdpro/eservices_ui/olci/viewmodels/CreditCardViewModel\n*L\n75#1:231,5\n85#1:236,5\n103#1:241,5\n166#1:246,5\n174#1:251,5\n189#1:256,5\n203#1:261,5\n*E\n"})
public final class CreditCardViewModel extends r1 {

    @NotNull
    public static final String AUTH_TOKEN = "authToken";

    @NotNull
    public static final String CLIENT_ID = "clientId";

    @NotNull
    public static final String DISPLAY_STYLE = "displayStyle";

    @NotNull
    public static final String DPAY_FRAGMENT_TAG = "DPAY_FRAGMENT";

    @NotNull
    public static final String FORM_ONLY = "formOnly";

    @NotNull
    public static final String HMAC_TOKEN = "hmacToken";

    @NotNull
    public static final String SESSION_TOKEN = "token";

    @NotNull
    public static final String USE_LOADER = "useLoader";

    @NotNull
    private final d0<OlciAddCreditCardState> _creditCardState;

    @NotNull
    private final CreditCardRepository creditCardRepository;

    @NotNull
    private final StateFlow<OlciAddCreditCardState> creditCardState;

    @Nullable
    private f2 job;

    @NotNull
    private final PaymentManager paymentManager;

    @Nullable
    private PaymentsAnalyticsEvent userEvent;
    public static final int $stable = 8;

    /* JADX INFO: renamed from: com.disney.wdpro.eservices_ui.olci.viewmodels.CreditCardViewModel$managePaymentEvents$1, reason: invalid class name */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.eservices_ui.olci.viewmodels.CreditCardViewModel", f = "CreditCardViewModel.kt", i = {0}, l = {114}, m = "managePaymentEvents", n = {"dPayProcessBridge"}, s = {"L$0"}, v = 1)
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= BluetoothController.ERROR;
            return CreditCardViewModel.this.managePaymentEvents(null, this);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.eservices_ui.olci.viewmodels.CreditCardViewModel$onCardsProcessed$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.eservices_ui.olci.viewmodels.CreditCardViewModel", f = "CreditCardViewModel.kt", i = {0}, l = {164}, m = "onCardsProcessed", n = {"event"}, s = {"L$0"}, v = 1)
    static final class C00281 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C00281(Continuation<? super C00281> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= BluetoothController.ERROR;
            return CreditCardViewModel.this.onCardsProcessed(null, this);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.eservices_ui.olci.viewmodels.CreditCardViewModel$startDPayFlow$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.eservices_ui.olci.viewmodels.CreditCardViewModel$startDPayFlow$1", f = "CreditCardViewModel.kt", i = {}, l = {45, 65}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    @SourceDebugExtension({"SMAP\nCreditCardViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CreditCardViewModel.kt\ncom/disney/wdpro/eservices_ui/olci/viewmodels/CreditCardViewModel$startDPayFlow$1\n+ 2 StateFlow.kt\nkotlinx/coroutines/flow/StateFlowKt\n*L\n1#1,230:1\n230#2,5:231\n230#2,5:236\n230#2,5:241\n*S KotlinDebug\n*F\n+ 1 CreditCardViewModel.kt\ncom/disney/wdpro/eservices_ui/olci/viewmodels/CreditCardViewModel$startDPayFlow$1\n*L\n38#1:231,5\n46#1:236,5\n58#1:241,5\n*E\n"})
    static final class C00291 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ DPayProcessBridge $dPayProcessBridge;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C00291(DPayProcessBridge dPayProcessBridge, Continuation<? super C00291> continuation) {
            super(2, continuation);
            this.$dPayProcessBridge = dPayProcessBridge;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return CreditCardViewModel.this.new C00291(this.$dPayProcessBridge, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:41:0x00d0, code lost:
        
            if (r14.managePaymentEvents(r1, r13) == r0) goto L42;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            Object value;
            Object objMo175fetchPaymentSessionIoAF18A;
            Object value2;
            Object value3;
            OlciAddCreditCardState olciAddCreditCardState;
            OlciAddCreditCardError olciAddCreditCardError;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i == 1) {
                    ResultKt.throwOnFailure(obj);
                    objMo175fetchPaymentSessionIoAF18A = ((Result) obj).unbox-impl();
                } else {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return Unit.INSTANCE;
            }
            ResultKt.throwOnFailure(obj);
            d0 d0Var = CreditCardViewModel.this._creditCardState;
            do {
                value = d0Var.getValue();
            } while (!d0Var.b(value, OlciAddCreditCardState.copy$default((OlciAddCreditCardState) value, true, false, null, OlciAddCreditCardError.NoError.INSTANCE, null, 20, null)));
            CreditCardRepository creditCardRepository = CreditCardViewModel.this.creditCardRepository;
            this.label = 1;
            objMo175fetchPaymentSessionIoAF18A = creditCardRepository.mo175fetchPaymentSessionIoAF18A(this);
            if (objMo175fetchPaymentSessionIoAF18A != coroutine_suspended) {
            }
            return coroutine_suspended;
            CreditCardViewModel creditCardViewModel = CreditCardViewModel.this;
            if (Result.isSuccess-impl(objMo175fetchPaymentSessionIoAF18A)) {
                DpayScreenData dpayScreenData = (DpayScreenData) objMo175fetchPaymentSessionIoAF18A;
                d0 d0Var2 = creditCardViewModel._creditCardState;
                do {
                    value3 = d0Var2.getValue();
                    olciAddCreditCardState = (OlciAddCreditCardState) value3;
                    olciAddCreditCardError = OlciAddCreditCardError.GeneralError.INSTANCE;
                    String exceptionDesc = dpayScreenData.getExceptionDesc();
                    if (!(!(exceptionDesc == null || exceptionDesc.length() == 0) || dpayScreenData.getPaymentSession() == null)) {
                        olciAddCreditCardError = null;
                    }
                    if (olciAddCreditCardError == null) {
                        olciAddCreditCardError = OlciAddCreditCardError.NoError.INSTANCE;
                    }
                } while (!d0Var2.b(value3, OlciAddCreditCardState.copy$default(olciAddCreditCardState, false, true, dpayScreenData, olciAddCreditCardError, null, 16, null)));
            }
            CreditCardViewModel creditCardViewModel2 = CreditCardViewModel.this;
            if (Result.exceptionOrNull-impl(objMo175fetchPaymentSessionIoAF18A) != null) {
                d0 d0Var3 = creditCardViewModel2._creditCardState;
                do {
                    value2 = d0Var3.getValue();
                } while (!d0Var3.b(value2, OlciAddCreditCardState.copy$default((OlciAddCreditCardState) value2, false, false, null, OlciAddCreditCardError.ErrorLibrarySession.INSTANCE, null, 22, null)));
            }
            CreditCardViewModel creditCardViewModel3 = CreditCardViewModel.this;
            DPayProcessBridge dPayProcessBridge = this.$dPayProcessBridge;
            this.label = 2;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Inject
    public CreditCardViewModel(@NotNull CreditCardRepository creditCardRepository, @NotNull PaymentManager paymentManager) {
        Intrinsics.checkNotNullParameter(creditCardRepository, "creditCardRepository");
        Intrinsics.checkNotNullParameter(paymentManager, "paymentManager");
        this.creditCardRepository = creditCardRepository;
        this.paymentManager = paymentManager;
        d0<OlciAddCreditCardState> d0VarA = s0.a(new OlciAddCreditCardState(false, false, null, null, null, 31, null));
        this._creditCardState = d0VarA;
        this.creditCardState = d0VarA;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object managePaymentEvents(final DPayProcessBridge dPayProcessBridge, Continuation<? super Unit> continuation) throws KotlinNothingValueException {
        AnonymousClass1 anonymousClass1;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            int i = anonymousClass1.label;
            if ((i & BluetoothController.ERROR) != 0) {
                anonymousClass1.label = i - BluetoothController.ERROR;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        Object obj = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = anonymousClass1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            h0<PaymentManagerImpl.PaymentEvent> paymentEvents = this.paymentManager.getPaymentEvents();
            j jVar = new j() { // from class: com.disney.wdpro.eservices_ui.olci.viewmodels.CreditCardViewModel.managePaymentEvents.2
                public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation2) {
                    return emit((PaymentManagerImpl.PaymentEvent) obj2, (Continuation<? super Unit>) continuation2);
                }

                /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
                public final Object emit(PaymentManagerImpl.PaymentEvent paymentEvent, Continuation<? super Unit> continuation2) throws NoWhenBranchMatchedException {
                    Object value;
                    Object value2;
                    Object value3;
                    if (paymentEvent instanceof PaymentManagerImpl.PaymentEvent.OnError) {
                        PaymentManagerImpl.PaymentEvent.OnError onError = (PaymentManagerImpl.PaymentEvent.OnError) paymentEvent;
                        if (onError.getError() != null) {
                            CreditCardViewModel.this.creditCardRepository.trackPaymentError(OlciNewRelicUtils.DPAY_GLOBAL_ERRROR, onError.getError().getLocalizedMessage());
                        }
                    } else if (paymentEvent instanceof PaymentManagerImpl.PaymentEvent.OnSessionLoaded) {
                        PaymentManagerImpl.PaymentEvent.OnSessionLoaded onSessionLoaded = (PaymentManagerImpl.PaymentEvent.OnSessionLoaded) paymentEvent;
                        if (onSessionLoaded.getLoaded() || onSessionLoaded.getError() == null) {
                            dPayProcessBridge.retainDPayFragmentDataSingleReload();
                        } else {
                            CreditCardViewModel.this.creditCardRepository.trackPaymentError(OlciNewRelicUtils.DPAY_SESSION_ERROR, onSessionLoaded.getError().getLocalizedMessage());
                            CreditCardViewModel.this.creditCardRepository.cleanPaymentSession();
                            d0 d0Var = CreditCardViewModel.this._creditCardState;
                            do {
                                value3 = d0Var.getValue();
                            } while (!d0Var.b(value3, OlciAddCreditCardState.copy$default((OlciAddCreditCardState) value3, false, false, null, OlciAddCreditCardError.ErrorLibrarySession.INSTANCE, null, 23, null)));
                        }
                    } else if (paymentEvent instanceof PaymentManagerImpl.PaymentEvent.OnReadyToProcess) {
                        d0 d0Var2 = CreditCardViewModel.this._creditCardState;
                        do {
                            value2 = d0Var2.getValue();
                        } while (!d0Var2.b(value2, OlciAddCreditCardState.copy$default((OlciAddCreditCardState) value2, false, false, null, null, (PaymentManagerImpl.PaymentEvent.OnReadyToProcess) paymentEvent, 15, null)));
                    } else {
                        if (paymentEvent instanceof PaymentManagerImpl.PaymentEvent.OnCardsProcessed) {
                            Object objOnCardsProcessed = CreditCardViewModel.this.onCardsProcessed((PaymentManagerImpl.PaymentEvent.OnCardsProcessed) paymentEvent, continuation2);
                            return objOnCardsProcessed == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objOnCardsProcessed : Unit.INSTANCE;
                        }
                        if (paymentEvent instanceof PaymentManagerImpl.PaymentEvent.OnUserEvent) {
                            CreditCardViewModel.this.userEvent = ((PaymentManagerImpl.PaymentEvent.OnUserEvent) paymentEvent).getEvent();
                        } else {
                            if (!(paymentEvent instanceof PaymentManagerImpl.PaymentEvent.NotFragmentFoundError)) {
                                throw new NoWhenBranchMatchedException();
                            }
                            d0 d0Var3 = CreditCardViewModel.this._creditCardState;
                            do {
                                value = d0Var3.getValue();
                            } while (!d0Var3.b(value, OlciAddCreditCardState.copy$default((OlciAddCreditCardState) value, false, false, null, OlciAddCreditCardError.ErrorDpayInstanceNotFound.INSTANCE, null, 23, null)));
                        }
                    }
                    return Unit.INSTANCE;
                }
            };
            anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(dPayProcessBridge);
            anonymousClass1.label = 1;
            if (paymentEvents.collect(jVar, anonymousClass1) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        throw new KotlinNothingValueException();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object onCardsProcessed(PaymentManagerImpl.PaymentEvent.OnCardsProcessed onCardsProcessed, Continuation<? super Unit> continuation) {
        C00281 c00281;
        Object value;
        Object value2;
        Map approved;
        Object objMo176fetchPaymentSessionDetailsIoAF18A;
        Object value3;
        Object value4;
        if (continuation instanceof C00281) {
            c00281 = (C00281) continuation;
            int i = c00281.label;
            if ((i & BluetoothController.ERROR) != 0) {
                c00281.label = i - BluetoothController.ERROR;
            } else {
                c00281 = new C00281(continuation);
            }
        } else {
            c00281 = new C00281(continuation);
        }
        Object obj = c00281.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c00281.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            if (onCardsProcessed.getCards() == null || onCardsProcessed.getError() != null) {
                if (!onCardsProcessed.getProcessed() && onCardsProcessed.getError() != null) {
                    this.creditCardRepository.trackPaymentError(OlciNewRelicUtils.DPAY_CARD_ERROR, onCardsProcessed.getError().getLocalizedMessage());
                    this.creditCardRepository.disableCardStep();
                    d0<OlciAddCreditCardState> d0Var = this._creditCardState;
                    do {
                        value = d0Var.getValue();
                    } while (!d0Var.b(value, OlciAddCreditCardState.copy$default((OlciAddCreditCardState) value, false, true, null, OlciAddCreditCardError.ErrorProcessCard.INSTANCE, null, 20, null)));
                }
            } else if (onCardsProcessed.getProcessed() && (approved = onCardsProcessed.getCards().getApproved()) != null && (!approved.isEmpty())) {
                CreditCardRepository creditCardRepository = this.creditCardRepository;
                c00281.L$0 = SpillingKt.nullOutSpilledVariable(onCardsProcessed);
                c00281.label = 1;
                objMo176fetchPaymentSessionDetailsIoAF18A = creditCardRepository.mo176fetchPaymentSessionDetailsIoAF18A(c00281);
                if (objMo176fetchPaymentSessionDetailsIoAF18A == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                this.creditCardRepository.trackPaymentError(OlciNewRelicUtils.DPAY_CARD_ERROR, onCardsProcessed.getCards().getSuggestedErrorKey());
                this.creditCardRepository.disableCardStep();
                d0<OlciAddCreditCardState> d0Var2 = this._creditCardState;
                do {
                    value2 = d0Var2.getValue();
                } while (!d0Var2.b(value2, OlciAddCreditCardState.copy$default((OlciAddCreditCardState) value2, false, true, null, OlciAddCreditCardError.ErrorProcessCard.INSTANCE, null, 20, null)));
            }
            return Unit.INSTANCE;
        }
        if (i2 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        objMo176fetchPaymentSessionDetailsIoAF18A = ((Result) obj).unbox-impl();
        if (Result.isSuccess-impl(objMo176fetchPaymentSessionDetailsIoAF18A)) {
            if (((Boolean) objMo176fetchPaymentSessionDetailsIoAF18A).booleanValue()) {
                d0<OlciAddCreditCardState> d0Var3 = this._creditCardState;
                do {
                    value4 = d0Var3.getValue();
                } while (!d0Var3.b(value4, OlciAddCreditCardState.copy$default((OlciAddCreditCardState) value4, false, false, null, OlciAddCreditCardError.CardProcessSuccess.INSTANCE, null, 22, null)));
            } else {
                this.creditCardRepository.disableCardStep();
                d0<OlciAddCreditCardState> d0Var4 = this._creditCardState;
                do {
                    value3 = d0Var4.getValue();
                } while (!d0Var4.b(value3, OlciAddCreditCardState.copy$default((OlciAddCreditCardState) value3, false, true, null, OlciAddCreditCardError.ErrorProcessCard.INSTANCE, null, 20, null)));
            }
        }
        Result.box-impl(objMo176fetchPaymentSessionDetailsIoAF18A);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onPaymentSave$lambda$0(Function0 function0) {
        function0.invoke();
        return Unit.INSTANCE;
    }

    private final void onSuccessCardSave(List<BasicCardDetails> cards, Function0<Unit> onSaveSuccess) {
        Object value;
        if (cards.isEmpty()) {
            this.creditCardRepository.removeCard();
        } else {
            this.creditCardRepository.saveCard(CCUtils.convertBasicCardDetails(cards.get(0)));
        }
        d0<OlciAddCreditCardState> d0Var = this._creditCardState;
        do {
            value = d0Var.getValue();
        } while (!d0Var.b(value, OlciAddCreditCardState.copy$default((OlciAddCreditCardState) value, false, false, null, OlciAddCreditCardError.CardSaveSuccess.INSTANCE, null, 21, null)));
        onSaveSuccess.invoke();
    }

    public final void dismissError() {
        Object value;
        d0<OlciAddCreditCardState> d0Var = this._creditCardState;
        do {
            value = d0Var.getValue();
        } while (!d0Var.b(value, OlciAddCreditCardState.copy$default((OlciAddCreditCardState) value, false, false, null, OlciAddCreditCardError.NoError.INSTANCE, null, 22, null)));
    }

    @NotNull
    public final StateFlow<OlciAddCreditCardState> getCreditCardState() {
        return this.creditCardState;
    }

    protected void onCleared() {
        f2 f2Var = this.job;
        if (f2Var != null) {
            f2.a.b(f2Var, (CancellationException) null, 1, (Object) null);
        }
        super.onCleared();
    }

    public final void onPaymentSave(boolean isReady, @Nullable List<BasicCardDetails> cards, @NotNull final Function0<Unit> onSaveSuccess) {
        Object value;
        Intrinsics.checkNotNullParameter(onSaveSuccess, "onSaveSuccess");
        if (((OlciAddCreditCardState) this.creditCardState.getValue()).isClickEnabled()) {
            if (isReady) {
                if (cards == null) {
                    cards = CollectionsKt.emptyList();
                }
                onSuccessCardSave(cards, new Function0() { // from class: com.disney.wdpro.eservices_ui.olci.viewmodels.a
                    public final Object invoke() {
                        return CreditCardViewModel.onPaymentSave$lambda$0(onSaveSuccess);
                    }
                });
            } else {
                if (isReady) {
                    return;
                }
                d0<OlciAddCreditCardState> d0Var = this._creditCardState;
                do {
                    value = d0Var.getValue();
                } while (!d0Var.b(value, OlciAddCreditCardState.copy$default((OlciAddCreditCardState) value, false, true, null, OlciAddCreditCardError.CardInputInvalid.INSTANCE, null, 21, null)));
            }
        }
    }

    public final void startDPayFlow(@NotNull DPayProcessBridge dPayProcessBridge) {
        Intrinsics.checkNotNullParameter(dPayProcessBridge, "dPayProcessBridge");
        f2 f2Var = this.job;
        if (f2Var != null) {
            f2.a.b(f2Var, (CancellationException) null, 1, (Object) null);
        }
        this.job = i.d(s1.a(this), (CoroutineContext) null, (r0) null, new C00291(dPayProcessBridge, null), 3, (Object) null);
    }
}
