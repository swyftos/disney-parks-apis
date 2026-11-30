package com.disney.wdpro.ma.orion.pam.payments.ui.one_click;

import androidx.lifecycle.s1;
import com.disney.wdpro.ma.orion.domain.repositories.new_relic.OrionPamNewRelicReporter;
import com.disney.wdpro.ma.orion.domain.repositories.planning.UltimateAndPamPurchaseOrdersCheckoutUseCase;
import com.disney.wdpro.ma.orion.domain.repositories.planning.model.PlanningCheckoutResponseDomainModel;
import com.disney.wdpro.ma.orion.domain.usecases.OrionPaymentGetGuestAuthTokenUseCase;
import com.disney.wdpro.ma.orion.pam.payments.data.content.OrionPamOneClickPaymentScreenContent;
import com.disney.wdpro.ma.orion.pam.payments.ui.OrionPamPaymentsSheetActivity;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.disney.wdpro.ma.support.core.result.Result;
import com.disney.wdpro.my_plans_ui.BuildConfig;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.g1;
import kotlinx.coroutines.l0;
import kotlinx.coroutines.p0;
import zm0.d0;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
@DebugMetadata(c = "com.disney.wdpro.ma.orion.pam.payments.ui.one_click.OrionPamOneClickViewModel$init$1$3", f = "OrionPamOneClickViewModel.kt", i = {}, l = {361}, m = "invokeSuspend", n = {}, s = {}, v = 1)
final class OrionPamOneClickViewModel$init$1$3 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
    final /* synthetic */ OrionPamOneClickPaymentScreenContent $content;
    final /* synthetic */ OrionPamPaymentsSheetActivity.PaymentSheetConfiguration $paymentConfig;
    int label;
    final /* synthetic */ OrionPamOneClickViewModel this$0;

    /* JADX INFO: renamed from: com.disney.wdpro.ma.orion.pam.payments.ui.one_click.OrionPamOneClickViewModel$init$1$3$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.ma.orion.pam.payments.ui.one_click.OrionPamOneClickViewModel$init$1$3$1", f = "OrionPamOneClickViewModel.kt", i = {1, 1, 1, 1}, l = {363, 367}, m = "invokeSuspend", n = {"$this$onSuccess$iv", "token", "$i$f$onSuccess", "$i$a$-onSuccess-OrionPamOneClickViewModel$init$1$3$1$1"}, s = {"L$0", "L$3", "I$0", "I$1"}, v = 1)
    @SourceDebugExtension({"SMAP\nOrionPamOneClickViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionPamOneClickViewModel.kt\ncom/disney/wdpro/ma/orion/pam/payments/ui/one_click/OrionPamOneClickViewModel$init$1$3$1\n+ 2 Result.kt\ncom/disney/wdpro/ma/support/core/result/ResultKt\n*L\n1#1,967:1\n62#2:968\n62#2,2:969\n71#2,2:971\n63#2:973\n71#2,2:974\n*S KotlinDebug\n*F\n+ 1 OrionPamOneClickViewModel.kt\ncom/disney/wdpro/ma/orion/pam/payments/ui/one_click/OrionPamOneClickViewModel$init$1$3$1\n*L\n363#1:968\n375#1:969,2\n394#1:971,2\n363#1:973\n399#1:974,2\n*E\n"})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ OrionPamOneClickPaymentScreenContent $content;
        final /* synthetic */ OrionPamPaymentsSheetActivity.PaymentSheetConfiguration $paymentConfig;
        int I$0;
        int I$1;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        final /* synthetic */ OrionPamOneClickViewModel this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(OrionPamOneClickViewModel orionPamOneClickViewModel, OrionPamPaymentsSheetActivity.PaymentSheetConfiguration paymentSheetConfiguration, OrionPamOneClickPaymentScreenContent orionPamOneClickPaymentScreenContent, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = orionPamOneClickViewModel;
            this.$paymentConfig = paymentSheetConfiguration;
            this.$content = orionPamOneClickPaymentScreenContent;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.this$0, this.$paymentConfig, this.$content, continuation);
        }

        /* JADX WARN: Code duplicated, block: B:25:0x009f  */
        /* JADX WARN: Code duplicated, block: B:27:0x00fb  */
        /* JADX WARN: Code duplicated, block: B:31:0x010b  */
        /* JADX WARN: Code duplicated, block: B:35:0x012a  */
        public final Object invokeSuspend(Object obj) {
            Result result;
            OrionPamOneClickViewModel orionPamOneClickViewModel;
            OrionPamOneClickPaymentScreenContent orionPamOneClickPaymentScreenContent;
            String str;
            OrionPamOneClickViewModel orionPamOneClickViewModel2;
            Result.Success success;
            OrionPamOneClickViewModel.ScreenState.LoadingPaymentInformation.PaymentSessionData paymentSessionData;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                OrionPaymentGetGuestAuthTokenUseCase orionPaymentGetGuestAuthTokenUseCase = this.this$0.getGuestAuthToken;
                this.label = 1;
                obj = orionPaymentGetGuestAuthTokenUseCase.invoke(this);
                if (obj != coroutine_suspended) {
                }
                return coroutine_suspended;
            }
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                String str2 = (String) this.L$3;
                OrionPamOneClickPaymentScreenContent orionPamOneClickPaymentScreenContent2 = (OrionPamOneClickPaymentScreenContent) this.L$2;
                OrionPamOneClickViewModel orionPamOneClickViewModel3 = (OrionPamOneClickViewModel) this.L$1;
                result = (Result) this.L$0;
                ResultKt.throwOnFailure(obj);
                orionPamOneClickPaymentScreenContent = orionPamOneClickPaymentScreenContent2;
                orionPamOneClickViewModel = orionPamOneClickViewModel3;
                str = str2;
            }
            Result result2 = result;
            success = (Result) obj;
            if (success instanceof Result.Success) {
                PlanningCheckoutResponseDomainModel planningCheckoutResponseDomainModel = (PlanningCheckoutResponseDomainModel) success.getData();
                Objects.toString(planningCheckoutResponseDomainModel);
                Objects.toString(planningCheckoutResponseDomainModel.getPaymentSession());
                orionPamOneClickViewModel.orderInformation = planningCheckoutResponseDomainModel.getOrder();
                orionPamOneClickViewModel.paymentSessionData = new OrionPamOneClickViewModel.ScreenState.LoadingPaymentInformation.PaymentSessionData(str, planningCheckoutResponseDomainModel.getPaymentSession().getClientId(), planningCheckoutResponseDomainModel.getPaymentSession().getSessionToken(), planningCheckoutResponseDomainModel.getPaymentSession().getHmacToken(), String.valueOf(planningCheckoutResponseDomainModel.getPaymentSession().getHmacVersion()));
                d0 d0Var = orionPamOneClickViewModel._screenState;
                TextWithAccessibility loaderText = orionPamOneClickPaymentScreenContent.getLoaderText();
                paymentSessionData = orionPamOneClickViewModel.paymentSessionData;
                if (paymentSessionData == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("paymentSessionData");
                    paymentSessionData = null;
                }
                orionPamOneClickViewModel.emitInViewModelScope(d0Var, new OrionPamOneClickViewModel.ScreenState.LoadingPaymentInformation(loaderText, paymentSessionData));
            }
            if (success instanceof Result.Failure) {
                Exception exception = ((Result.Failure) success).getException();
                Objects.toString(exception);
                orionPamOneClickViewModel.crashHelper.recordHandledException(new Exception(exception));
                orionPamOneClickViewModel.generateGeneralPaymentError();
            }
            result = result2;
            orionPamOneClickViewModel2 = this.this$0;
            if (result instanceof Result.Failure) {
                Exception exception2 = ((Result.Failure) result).getException();
                Objects.toString(exception2);
                orionPamOneClickViewModel2.crashHelper.recordHandledException(new Exception(exception2));
                orionPamOneClickViewModel2.generateGeneralPaymentError();
            }
            return Unit.INSTANCE;
            result = (Result) obj;
            OrionPamPaymentsSheetActivity.PaymentSheetConfiguration paymentSheetConfiguration = this.$paymentConfig;
            OrionPamOneClickViewModel orionPamOneClickViewModel4 = this.this$0;
            OrionPamOneClickPaymentScreenContent orionPamOneClickPaymentScreenContent3 = this.$content;
            if (result instanceof Result.Success) {
                String str3 = (String) ((Result.Success) result).getData();
                paymentSheetConfiguration.getOrderId();
                UltimateAndPamPurchaseOrdersCheckoutUseCase ultimateAndPamPurchaseOrdersCheckoutUseCase = orionPamOneClickViewModel4.purchaseOrdersCheckoutUseCase;
                String orderId = paymentSheetConfiguration.getOrderId();
                String orderId2 = paymentSheetConfiguration.getOrderId();
                String userSwid = orionPamOneClickViewModel4.authenticationManager.getUserSwid();
                if (userSwid == null) {
                    userSwid = BuildConfig.VERSION_NAME;
                }
                OrionPamNewRelicReporter.ReportData reportData = new OrionPamNewRelicReporter.ReportData(orderId2, userSwid);
                p0 p0VarA = s1.a(orionPamOneClickViewModel4);
                this.L$0 = result;
                this.L$1 = orionPamOneClickViewModel4;
                this.L$2 = orionPamOneClickPaymentScreenContent3;
                this.L$3 = str3;
                this.I$0 = 0;
                this.I$1 = 0;
                this.label = 2;
                obj = ultimateAndPamPurchaseOrdersCheckoutUseCase.initialize(orderId, reportData, p0VarA, this);
                if (obj != coroutine_suspended) {
                    orionPamOneClickViewModel = orionPamOneClickViewModel4;
                    orionPamOneClickPaymentScreenContent = orionPamOneClickPaymentScreenContent3;
                    str = str3;
                    Result result3 = result;
                    success = (Result) obj;
                    if (success instanceof Result.Success) {
                        PlanningCheckoutResponseDomainModel planningCheckoutResponseDomainModel2 = (PlanningCheckoutResponseDomainModel) success.getData();
                        Objects.toString(planningCheckoutResponseDomainModel2);
                        Objects.toString(planningCheckoutResponseDomainModel2.getPaymentSession());
                        orionPamOneClickViewModel.orderInformation = planningCheckoutResponseDomainModel2.getOrder();
                        orionPamOneClickViewModel.paymentSessionData = new OrionPamOneClickViewModel.ScreenState.LoadingPaymentInformation.PaymentSessionData(str, planningCheckoutResponseDomainModel2.getPaymentSession().getClientId(), planningCheckoutResponseDomainModel2.getPaymentSession().getSessionToken(), planningCheckoutResponseDomainModel2.getPaymentSession().getHmacToken(), String.valueOf(planningCheckoutResponseDomainModel2.getPaymentSession().getHmacVersion()));
                        d0 d0Var2 = orionPamOneClickViewModel._screenState;
                        TextWithAccessibility loaderText2 = orionPamOneClickPaymentScreenContent.getLoaderText();
                        paymentSessionData = orionPamOneClickViewModel.paymentSessionData;
                        if (paymentSessionData == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("paymentSessionData");
                            paymentSessionData = null;
                        }
                        orionPamOneClickViewModel.emitInViewModelScope(d0Var2, new OrionPamOneClickViewModel.ScreenState.LoadingPaymentInformation(loaderText2, paymentSessionData));
                    }
                    if (success instanceof Result.Failure) {
                        Exception exception3 = ((Result.Failure) success).getException();
                        Objects.toString(exception3);
                        orionPamOneClickViewModel.crashHelper.recordHandledException(new Exception(exception3));
                        orionPamOneClickViewModel.generateGeneralPaymentError();
                    }
                    result = result3;
                }
                return coroutine_suspended;
            }
            orionPamOneClickViewModel2 = this.this$0;
            if (result instanceof Result.Failure) {
                Exception exception4 = ((Result.Failure) result).getException();
                Objects.toString(exception4);
                orionPamOneClickViewModel2.crashHelper.recordHandledException(new Exception(exception4));
                orionPamOneClickViewModel2.generateGeneralPaymentError();
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    OrionPamOneClickViewModel$init$1$3(OrionPamOneClickViewModel orionPamOneClickViewModel, OrionPamPaymentsSheetActivity.PaymentSheetConfiguration paymentSheetConfiguration, OrionPamOneClickPaymentScreenContent orionPamOneClickPaymentScreenContent, Continuation<? super OrionPamOneClickViewModel$init$1$3> continuation) {
        super(2, continuation);
        this.this$0 = orionPamOneClickViewModel;
        this.$paymentConfig = paymentSheetConfiguration;
        this.$content = orionPamOneClickPaymentScreenContent;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new OrionPamOneClickViewModel$init$1$3(this.this$0, this.$paymentConfig, this.$content, continuation);
    }

    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            l0 l0VarB = g1.b();
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, this.$paymentConfig, this.$content, null);
            this.label = 1;
            if (kotlinx.coroutines.i.g(l0VarB, anonymousClass1, this) == coroutine_suspended) {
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

    public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
        return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
    }
}
