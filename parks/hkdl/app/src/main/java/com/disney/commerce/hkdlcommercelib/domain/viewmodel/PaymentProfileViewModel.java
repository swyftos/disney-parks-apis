package com.disney.commerce.hkdlcommercelib.domain.viewmodel;

import android.app.Application;
import androidx.lifecycle.r1;
import androidx.lifecycle.u1;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.commerce.hkdlcommercelib.constants.PaymentProfileError;
import com.disney.commerce.hkdlcommercelib.di.HKDLCommerceComponentProvider;
import com.disney.commerce.hkdlcommercelib.features.checkout.payment.PaymentProfileUseCase;
import com.disney.hkdlcore.data.model.PaymentProfileResponse;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.i;
import kotlinx.coroutines.l0;
import kotlinx.coroutines.p0;
import ln0.d0;
import ln0.s0;
import t5.c;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 \u00172\u00020\u0001:\u0001\u0017B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\"\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0086@¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\rR\u001c\u0010\u0010\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000f0\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u001f\u0010\u0013\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000f0\u00128\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0018"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/domain/viewmodel/PaymentProfileViewModel;", "Landroidx/lifecycle/r1;", "Lcom/disney/commerce/hkdlcommercelib/features/checkout/payment/PaymentProfileUseCase;", "paymentProfileUseCase", "<init>", "(Lcom/disney/commerce/hkdlcommercelib/features/checkout/payment/PaymentProfileUseCase;)V", "Lkotlinx/coroutines/l0;", "dispatcher", C4Constants.LogDomain.DEFAULT, "paymentProfileId", C4Constants.LogDomain.DEFAULT, "invalidatePaymentDataSource", "(Lkotlinx/coroutines/l0;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/disney/commerce/hkdlcommercelib/features/checkout/payment/PaymentProfileUseCase;", "Lln0/d0;", "Lcom/disney/hkdlcore/data/model/PaymentProfileResponse;", "_paymentProfileResponse", "Lln0/d0;", "Lkotlinx/coroutines/flow/StateFlow;", "paymentProfileResponse", "Lkotlinx/coroutines/flow/StateFlow;", "getPaymentProfileResponse", "()Lkotlinx/coroutines/flow/StateFlow;", "Companion", "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@SourceDebugExtension({"SMAP\nPaymentProfileViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PaymentProfileViewModel.kt\ncom/disney/commerce/hkdlcommercelib/domain/viewmodel/PaymentProfileViewModel\n+ 2 InitializerViewModelFactory.kt\nandroidx/lifecycle/viewmodel/InitializerViewModelFactoryKt\n*L\n1#1,73:1\n32#2:74\n69#2,2:75\n*S KotlinDebug\n*F\n+ 1 PaymentProfileViewModel.kt\ncom/disney/commerce/hkdlcommercelib/domain/viewmodel/PaymentProfileViewModel\n*L\n24#1:74\n25#1:75,2\n*E\n"})
public final class PaymentProfileViewModel extends r1 {
    private static final u1.c Factory;
    private final d0<PaymentProfileResponse> _paymentProfileResponse;
    private final StateFlow<PaymentProfileResponse> paymentProfileResponse;
    private final PaymentProfileUseCase paymentProfileUseCase;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/domain/viewmodel/PaymentProfileViewModel$Companion;", C4Constants.LogDomain.DEFAULT, "<init>", "()V", "Landroidx/lifecycle/u1$c;", "Factory", "Landroidx/lifecycle/u1$c;", "getFactory", "()Landroidx/lifecycle/u1$c;", "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final u1.c getFactory() {
            return PaymentProfileViewModel.Factory;
        }

        private Companion() {
        }
    }

    /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.domain.viewmodel.PaymentProfileViewModel$invalidatePaymentDataSource$2, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.domain.viewmodel.PaymentProfileViewModel$invalidatePaymentDataSource$2", f = "PaymentProfileViewModel.kt", i = {0, 0, 0, 1, 1, 1, 1}, l = {59, 64}, m = "invokeSuspend", n = {"$this$withContext", "$this$invokeSuspend_u24lambda_u240", "$i$a$-runCatching-PaymentProfileViewModel$invalidatePaymentDataSource$2$paymentProfileByProfileId$1", "$this$withContext", "paymentProfileByProfileId", "$this$invokeSuspend_u24lambda_u241", "$i$a$-runCatching-PaymentProfileViewModel$invalidatePaymentDataSource$2$1"}, s = {"L$0", "L$1", "I$0", "L$0", "L$1", "L$2", "I$0"}, v = 1)
    static final class AnonymousClass2 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $paymentProfileId;
        int I$0;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(String str, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$paymentProfileId = str;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass2 anonymousClass2 = PaymentProfileViewModel.this.new AnonymousClass2(this.$paymentProfileId, continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        /* JADX WARN: Code duplicated, block: B:50:0x00d1  */
        /* JADX WARN: Code duplicated, block: B:52:0x00dd  */
        /* JADX WARN: Code restructure failed: missing block: B:39:0x00b0, code lost:
        
            if (r9 == r2) goto L40;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) throws PaymentProfileError {
            Object obj2;
            Object obj3;
            PaymentProfileResponse paymentProfileResponse;
            p0 p0Var = (p0) this.L$0;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                try {
                    if (i != 0) {
                        if (i == 1) {
                            ResultKt.throwOnFailure(obj);
                        } else {
                            if (i != 2) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            ResultKt.throwOnFailure(obj);
                        }
                        obj3 = Result.constructor-impl((PaymentProfileResponse) obj);
                        paymentProfileResponse = (PaymentProfileResponse) (Result.isFailure-impl(obj3) ? null : obj3);
                        if (paymentProfileResponse != null) {
                            throw new PaymentProfileError(new Throwable("missing payment profile"), null, null, 6, null);
                        }
                        PaymentProfileViewModel.this._paymentProfileResponse.setValue(paymentProfileResponse);
                        return Unit.INSTANCE;
                    }
                    ResultKt.throwOnFailure(obj);
                    if (PaymentProfileViewModel.this._paymentProfileResponse.getValue() != null) {
                        return Unit.INSTANCE;
                    }
                    String str = this.$paymentProfileId;
                    PaymentProfileViewModel paymentProfileViewModel = PaymentProfileViewModel.this;
                    Result.Companion companion = Result.Companion;
                    if (str == null) {
                        throw new Exception("missing paymentProfileId");
                    }
                    PaymentProfileUseCase paymentProfileUseCase = paymentProfileViewModel.paymentProfileUseCase;
                    this.L$0 = p0Var;
                    this.L$1 = SpillingKt.nullOutSpilledVariable(p0Var);
                    this.I$0 = 0;
                    this.label = 1;
                    obj = paymentProfileUseCase.getPaymentProfileById(str, this);
                    if (obj == coroutine_suspended) {
                    }
                    return coroutine_suspended;
                    obj2 = Result.constructor-impl((PaymentProfileResponse) obj);
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.Companion;
                    obj3 = Result.constructor-impl(ResultKt.createFailure(th));
                }
            } catch (Throwable th2) {
                Result.Companion companion3 = Result.Companion;
                obj2 = Result.constructor-impl(ResultKt.createFailure(th2));
            }
            if (Result.isFailure-impl(obj2)) {
                obj2 = null;
            }
            paymentProfileResponse = (PaymentProfileResponse) obj2;
            if (paymentProfileResponse == null) {
                PaymentProfileUseCase paymentProfileUseCase2 = PaymentProfileViewModel.this.paymentProfileUseCase;
                this.L$0 = SpillingKt.nullOutSpilledVariable(p0Var);
                this.L$1 = SpillingKt.nullOutSpilledVariable(paymentProfileResponse);
                this.L$2 = SpillingKt.nullOutSpilledVariable(p0Var);
                this.I$0 = 0;
                this.label = 2;
                obj = paymentProfileUseCase2.getPaymentProfileById("default", this);
            }
            if (paymentProfileResponse != null) {
                throw new PaymentProfileError(new Throwable("missing payment profile"), null, null, 6, null);
            }
            PaymentProfileViewModel.this._paymentProfileResponse.setValue(paymentProfileResponse);
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    static {
        c cVar = new c();
        cVar.a(Reflection.getOrCreateKotlinClass(PaymentProfileViewModel.class), new Function1() { // from class: com.disney.commerce.hkdlcommercelib.domain.viewmodel.a
            public final Object invoke(Object obj) {
                return PaymentProfileViewModel.Factory$lambda$0$0((t5.a) obj);
            }
        });
        Factory = cVar.b();
    }

    @Inject
    public PaymentProfileViewModel(PaymentProfileUseCase paymentProfileUseCase) {
        Intrinsics.checkNotNullParameter(paymentProfileUseCase, "paymentProfileUseCase");
        this.paymentProfileUseCase = paymentProfileUseCase;
        d0<PaymentProfileResponse> d0VarA = s0.a((Object) null);
        this._paymentProfileResponse = d0VarA;
        this.paymentProfileResponse = d0VarA;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final PaymentProfileViewModel Factory$lambda$0$0(t5.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "$this$initializer");
        Object objA = aVar.a(u1.a.e);
        if (objA == null) {
            throw new IllegalStateException("Required value was null.");
        }
        Object applicationContext = ((Application) objA).getApplicationContext();
        Intrinsics.checkNotNull(applicationContext, "null cannot be cast to non-null type com.disney.commerce.hkdlcommercelib.di.HKDLCommerceComponentProvider");
        return new PaymentProfileViewModel(((HKDLCommerceComponentProvider) applicationContext).getHKDLCommerceComponent().getCommerceResourceManager().getPaymentProfileUseCase());
    }

    public final StateFlow<PaymentProfileResponse> getPaymentProfileResponse() {
        return this.paymentProfileResponse;
    }

    public final Object invalidatePaymentDataSource(l0 l0Var, String str, Continuation<? super Unit> continuation) {
        Object objG = i.g(l0Var, new AnonymousClass2(str, null), continuation);
        return objG == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objG : Unit.INSTANCE;
    }
}
