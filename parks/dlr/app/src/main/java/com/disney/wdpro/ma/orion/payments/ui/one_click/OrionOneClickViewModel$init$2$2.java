package com.disney.wdpro.ma.orion.payments.ui.one_click;

import com.disney.wdpro.ma.orion.domain.usecases.OrionPaymentGetGuestAuthTokenUseCase;
import com.disney.wdpro.ma.orion.payments.data.content.OrionOneClickPaymentScreenContent;
import com.disney.wdpro.ma.orion.payments.ui.OrionPaymentsSheetActivity;
import com.disney.wdpro.ma.support.analytics.slist.MAAnalyticsSList;
import com.disney.wdpro.ma.support.core.result.Result;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.p0;

/* JADX INFO: loaded from: dlr-dex\classes10.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", MAAnalyticsSList.EMPTY, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
@DebugMetadata(c = "com.disney.wdpro.ma.orion.payments.ui.one_click.OrionOneClickViewModel$init$2$2", f = "OrionOneClickViewModel.kt", i = {}, l = {342}, m = "invokeSuspend", n = {}, s = {}, v = 1)
@SourceDebugExtension({"SMAP\nOrionOneClickViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionOneClickViewModel.kt\ncom/disney/wdpro/ma/orion/payments/ui/one_click/OrionOneClickViewModel$init$2$2\n+ 2 Result.kt\ncom/disney/wdpro/ma/support/core/result/ResultKt\n*L\n1#1,808:1\n62#2,2:809\n71#2,2:811\n*S KotlinDebug\n*F\n+ 1 OrionOneClickViewModel.kt\ncom/disney/wdpro/ma/orion/payments/ui/one_click/OrionOneClickViewModel$init$2$2\n*L\n342#1:809,2\n353#1:811,2\n*E\n"})
final class OrionOneClickViewModel$init$2$2 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
    final /* synthetic */ OrionOneClickPaymentScreenContent $content;
    final /* synthetic */ OrionPaymentsSheetActivity.PaymentSheetConfiguration $paymentConfig;
    int label;
    final /* synthetic */ OrionOneClickViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    OrionOneClickViewModel$init$2$2(OrionOneClickViewModel orionOneClickViewModel, OrionOneClickPaymentScreenContent orionOneClickPaymentScreenContent, OrionPaymentsSheetActivity.PaymentSheetConfiguration paymentSheetConfiguration, Continuation<? super OrionOneClickViewModel$init$2$2> continuation) {
        super(2, continuation);
        this.this$0 = orionOneClickViewModel;
        this.$content = orionOneClickPaymentScreenContent;
        this.$paymentConfig = paymentSheetConfiguration;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new OrionOneClickViewModel$init$2$2(this.this$0, this.$content, this.$paymentConfig, continuation);
    }

    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            OrionPaymentGetGuestAuthTokenUseCase orionPaymentGetGuestAuthTokenUseCase = this.this$0.getGuestAuthToken;
            this.label = 1;
            obj = orionPaymentGetGuestAuthTokenUseCase.invoke(this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        Result.Success success = (Result) obj;
        OrionOneClickViewModel orionOneClickViewModel = this.this$0;
        OrionOneClickPaymentScreenContent orionOneClickPaymentScreenContent = this.$content;
        OrionPaymentsSheetActivity.PaymentSheetConfiguration paymentSheetConfiguration = this.$paymentConfig;
        if (success instanceof Result.Success) {
            orionOneClickViewModel._screenState.setValue(new OrionOneClickViewModel.ScreenState.LoadingPaymentInformation(orionOneClickPaymentScreenContent.getLoaderText(), new OrionOneClickViewModel.ScreenState.LoadingPaymentInformation.PaymentSessionData((String) success.getData(), paymentSheetConfiguration.getOrderInformation().getPaymentSession().getClientID(), paymentSheetConfiguration.getOrderInformation().getPaymentSession().getSessionToken(), paymentSheetConfiguration.getOrderInformation().getPaymentSession().getHmacToken(), paymentSheetConfiguration.getOrderInformation().getPaymentSession().getHmacVersion())));
        }
        OrionOneClickViewModel orionOneClickViewModel2 = this.this$0;
        if (success instanceof Result.Failure) {
            orionOneClickViewModel2.crashHelper.recordHandledException(new Exception(((Result.Failure) success).getException()));
            orionOneClickViewModel2.generateGeneralPaymentError();
        }
        return Unit.INSTANCE;
    }

    public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
        return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
    }
}
