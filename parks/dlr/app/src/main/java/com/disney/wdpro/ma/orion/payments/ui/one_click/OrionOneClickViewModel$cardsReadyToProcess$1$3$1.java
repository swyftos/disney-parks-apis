package com.disney.wdpro.ma.orion.payments.ui.one_click;

import com.disney.wdpro.ma.orion.payments.data.content.OrionOneClickPaymentScreenContent;
import com.disney.wdpro.ma.orion.payments.ui.OrionPaymentsSheetActivity;
import com.disney.wdpro.ma.orion.payments.ui.navigation.GuestContactInformation;
import com.disney.wdpro.ma.orion.payments.ui.navigation.PaymentCardInformation;
import com.disney.wdpro.ma.orion.payments.ui.one_click.analytics.OrionPaymentAnalyticsConstants;
import com.disney.wdpro.ma.orion.payments.ui.one_click.factory.OrionOneClickScreenStateFactoryProvider;
import com.disney.wdpro.ma.support.analytics.slist.MAAnalyticsSList;
import com.disney.wdpro.ma.support.core.result.Result;
import com.disney.wdpro.paymentsui.model.BasicCardDetails;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.g1;
import kotlinx.coroutines.l0;
import kotlinx.coroutines.p0;

/* JADX INFO: loaded from: dlr-dex\classes10.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", MAAnalyticsSList.EMPTY, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
@DebugMetadata(c = "com.disney.wdpro.ma.orion.payments.ui.one_click.OrionOneClickViewModel$cardsReadyToProcess$1$3$1", f = "OrionOneClickViewModel.kt", i = {2}, l = {487, 500, 501}, m = "invokeSuspend", n = {"email"}, s = {"L$0"}, v = 1)
final class OrionOneClickViewModel$cardsReadyToProcess$1$3$1 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
    final /* synthetic */ BasicCardDetails $card;
    final /* synthetic */ OrionOneClickPaymentScreenContent $content;
    Object L$0;
    int label;
    final /* synthetic */ OrionOneClickViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    OrionOneClickViewModel$cardsReadyToProcess$1$3$1(OrionOneClickViewModel orionOneClickViewModel, OrionOneClickPaymentScreenContent orionOneClickPaymentScreenContent, BasicCardDetails basicCardDetails, Continuation<? super OrionOneClickViewModel$cardsReadyToProcess$1$3$1> continuation) {
        super(2, continuation);
        this.this$0 = orionOneClickViewModel;
        this.$content = orionOneClickPaymentScreenContent;
        this.$card = basicCardDetails;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new OrionOneClickViewModel$cardsReadyToProcess$1$3$1(this.this$0, this.$content, this.$card, continuation);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:36:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:40:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:43:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:44:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:47:0x00cc A[Catch: Exception -> 0x018e, TryCatch #0 {Exception -> 0x018e, blocks: (B:8:0x001a, B:41:0x00ba, B:45:0x00c6, B:47:0x00cc, B:49:0x00d4, B:51:0x00e4, B:53:0x00ec, B:55:0x00fb, B:57:0x0102, B:59:0x0125, B:60:0x0184, B:12:0x0029, B:34:0x0098, B:37:0x00a3, B:31:0x0082), top: B:67:0x000e }] */
    /* JADX WARN: Code duplicated, block: B:49:0x00d4 A[Catch: Exception -> 0x018e, TryCatch #0 {Exception -> 0x018e, blocks: (B:8:0x001a, B:41:0x00ba, B:45:0x00c6, B:47:0x00cc, B:49:0x00d4, B:51:0x00e4, B:53:0x00ec, B:55:0x00fb, B:57:0x0102, B:59:0x0125, B:60:0x0184, B:12:0x0029, B:34:0x0098, B:37:0x00a3, B:31:0x0082), top: B:67:0x000e }] */
    /* JADX WARN: Code duplicated, block: B:51:0x00e4 A[Catch: Exception -> 0x018e, TryCatch #0 {Exception -> 0x018e, blocks: (B:8:0x001a, B:41:0x00ba, B:45:0x00c6, B:47:0x00cc, B:49:0x00d4, B:51:0x00e4, B:53:0x00ec, B:55:0x00fb, B:57:0x0102, B:59:0x0125, B:60:0x0184, B:12:0x0029, B:34:0x0098, B:37:0x00a3, B:31:0x0082), top: B:67:0x000e }] */
    /* JADX WARN: Code duplicated, block: B:52:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:55:0x00fb A[Catch: Exception -> 0x018e, TryCatch #0 {Exception -> 0x018e, blocks: (B:8:0x001a, B:41:0x00ba, B:45:0x00c6, B:47:0x00cc, B:49:0x00d4, B:51:0x00e4, B:53:0x00ec, B:55:0x00fb, B:57:0x0102, B:59:0x0125, B:60:0x0184, B:12:0x0029, B:34:0x0098, B:37:0x00a3, B:31:0x0082), top: B:67:0x000e }] */
    /* JADX WARN: Code duplicated, block: B:56:0x0101  */
    /* JADX WARN: Code duplicated, block: B:59:0x0125 A[Catch: Exception -> 0x018e, TryCatch #0 {Exception -> 0x018e, blocks: (B:8:0x001a, B:41:0x00ba, B:45:0x00c6, B:47:0x00cc, B:49:0x00d4, B:51:0x00e4, B:53:0x00ec, B:55:0x00fb, B:57:0x0102, B:59:0x0125, B:60:0x0184, B:12:0x0029, B:34:0x0098, B:37:0x00a3, B:31:0x0082), top: B:67:0x000e }] */
    public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
        OrionOneClickViewModel orionOneClickViewModel;
        Object objG;
        Location location;
        Object objG2;
        String str;
        Object objG3;
        String str2;
        String str3;
        Location location2;
        Location location3;
        OrionPaymentsSheetActivity.PaymentSheetConfiguration paymentSheetConfiguration;
        OrionOneClickViewModel.ScreenState screenStateCreateScreenState;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        String str4 = MAAnalyticsSList.EMPTY;
        OrionPaymentsSheetActivity.PaymentSheetConfiguration paymentSheetConfiguration2 = null;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                orionOneClickViewModel = this.this$0;
                l0 l0VarB = g1.b();
                OrionOneClickViewModel$cardsReadyToProcess$1$3$1$addressValidationResult$1 orionOneClickViewModel$cardsReadyToProcess$1$3$1$addressValidationResult$1 = new OrionOneClickViewModel$cardsReadyToProcess$1$3$1$addressValidationResult$1(this.this$0, this.$card, null);
                this.L$0 = orionOneClickViewModel;
                this.label = 1;
                objG = kotlinx.coroutines.i.g(l0VarB, orionOneClickViewModel$cardsReadyToProcess$1$3$1$addressValidationResult$1, this);
                if (objG != coroutine_suspended) {
                }
                return coroutine_suspended;
            }
            if (i == 1) {
                orionOneClickViewModel = (OrionOneClickViewModel) this.L$0;
                ResultKt.throwOnFailure(obj);
                objG = obj;
            } else {
                if (i == 2) {
                    ResultKt.throwOnFailure(obj);
                    objG2 = obj;
                    str = (String) com.disney.wdpro.ma.support.core.result.ResultKt.getData((Result) objG2);
                    if (str == null) {
                        str = MAAnalyticsSList.EMPTY;
                    }
                    l0 l0VarB2 = g1.b();
                    OrionOneClickViewModel$cardsReadyToProcess$1$3$1$phoneNumber$1 orionOneClickViewModel$cardsReadyToProcess$1$3$1$phoneNumber$1 = new OrionOneClickViewModel$cardsReadyToProcess$1$3$1$phoneNumber$1(this.this$0, null);
                    this.L$0 = str;
                    this.label = 3;
                    objG3 = kotlinx.coroutines.i.g(l0VarB2, orionOneClickViewModel$cardsReadyToProcess$1$3$1$phoneNumber$1, this);
                    if (objG3 != coroutine_suspended) {
                        str2 = str;
                    }
                    return coroutine_suspended;
                }
                if (i != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                str2 = (String) this.L$0;
                ResultKt.throwOnFailure(obj);
                objG3 = obj;
            }
            str3 = (String) com.disney.wdpro.ma.support.core.result.ResultKt.getData((Result) objG3);
            if (str3 == null) {
                str4 = str3;
            }
            if (str2.length() == 0) {
                this.this$0.emitGeneralError();
                return Unit.INSTANCE;
            }
            OrionOneClickScreenStateFactoryProvider orionOneClickScreenStateFactoryProvider = this.this$0.screenStateFactoryProvider;
            location2 = this.this$0.location;
            if (location2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException(OrionPaymentAnalyticsConstants.LOCATION_KEY);
                location3 = null;
            } else {
                location3 = location2;
            }
            OrionOneClickPaymentScreenContent orionOneClickPaymentScreenContent = this.$content;
            OrionOneClickScreenStateFactoryProvider.ScreenConfig.GuestContactInformation guestContactInformation = new OrionOneClickScreenStateFactoryProvider.ScreenConfig.GuestContactInformation(str2, str4);
            paymentSheetConfiguration = this.this$0.paymentConfiguration;
            if (paymentSheetConfiguration == null) {
                Intrinsics.throwUninitializedPropertyAccessException("paymentConfiguration");
            } else {
                paymentSheetConfiguration2 = paymentSheetConfiguration;
            }
            screenStateCreateScreenState = orionOneClickScreenStateFactoryProvider.provide(new OrionOneClickScreenStateFactoryProvider.ScreenConfig(location3, orionOneClickPaymentScreenContent, guestContactInformation, paymentSheetConfiguration2.getOrderInformation(), this.$card, new OrionOneClickViewModel$cardsReadyToProcess$1$3$1$screenStateFactory$1(this.this$0), new OrionOneClickViewModel$cardsReadyToProcess$1$3$1$screenStateFactory$2(this.this$0))).createScreenState();
            if (screenStateCreateScreenState instanceof OrionOneClickViewModel.ScreenState.LoadedState) {
                this.this$0.cardInformation = new PaymentCardInformation(((OrionOneClickViewModel.ScreenState.LoadedState) screenStateCreateScreenState).getCardSection().getCardOnFile().getIcon(), ((OrionOneClickViewModel.ScreenState.LoadedState) screenStateCreateScreenState).getCardSection().getCardOnFile().getText().getAccessibilityText(), ((OrionOneClickViewModel.ScreenState.LoadedState) screenStateCreateScreenState).getCardSection().getCardIssuer());
                this.this$0.guestInformation = new GuestContactInformation(((OrionOneClickViewModel.ScreenState.LoadedState) screenStateCreateScreenState).getContactInformation().getEmail().getText(), ((OrionOneClickViewModel.ScreenState.LoadedState) screenStateCreateScreenState).getContactInformation().getPhone().getText());
            }
            this.this$0._screenState.setValue(screenStateCreateScreenState);
            return Unit.INSTANCE;
            Result.Success success = (Result) objG;
            if (success instanceof Result.Success) {
                location = ((Boolean) success.getData()).booleanValue() ? Location.ONTARIO : Location.OTHER;
            } else {
                if (!(success instanceof Result.Failure)) {
                    throw new NoWhenBranchMatchedException();
                }
                this.this$0.emitGeneralError();
                location = null;
            }
            if (location == null) {
                return Unit.INSTANCE;
            }
            orionOneClickViewModel.location = location;
            l0 l0VarB3 = g1.b();
            OrionOneClickViewModel$cardsReadyToProcess$1$3$1$email$1 orionOneClickViewModel$cardsReadyToProcess$1$3$1$email$1 = new OrionOneClickViewModel$cardsReadyToProcess$1$3$1$email$1(this.this$0, null);
            this.L$0 = null;
            this.label = 2;
            objG2 = kotlinx.coroutines.i.g(l0VarB3, orionOneClickViewModel$cardsReadyToProcess$1$3$1$email$1, this);
            if (objG2 != coroutine_suspended) {
                str = (String) com.disney.wdpro.ma.support.core.result.ResultKt.getData((Result) objG2);
                if (str == null) {
                    str = MAAnalyticsSList.EMPTY;
                }
                l0 l0VarB4 = g1.b();
                OrionOneClickViewModel$cardsReadyToProcess$1$3$1$phoneNumber$1 orionOneClickViewModel$cardsReadyToProcess$1$3$1$phoneNumber$2 = new OrionOneClickViewModel$cardsReadyToProcess$1$3$1$phoneNumber$1(this.this$0, null);
                this.L$0 = str;
                this.label = 3;
                objG3 = kotlinx.coroutines.i.g(l0VarB4, orionOneClickViewModel$cardsReadyToProcess$1$3$1$phoneNumber$2, this);
                if (objG3 != coroutine_suspended) {
                    str2 = str;
                    str3 = (String) com.disney.wdpro.ma.support.core.result.ResultKt.getData((Result) objG3);
                    if (str3 == null) {
                        str4 = str3;
                    }
                    if (str2.length() == 0) {
                        this.this$0.emitGeneralError();
                        return Unit.INSTANCE;
                    }
                    OrionOneClickScreenStateFactoryProvider orionOneClickScreenStateFactoryProvider2 = this.this$0.screenStateFactoryProvider;
                    location2 = this.this$0.location;
                    if (location2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException(OrionPaymentAnalyticsConstants.LOCATION_KEY);
                        location3 = null;
                    } else {
                        location3 = location2;
                    }
                    OrionOneClickPaymentScreenContent orionOneClickPaymentScreenContent2 = this.$content;
                    OrionOneClickScreenStateFactoryProvider.ScreenConfig.GuestContactInformation guestContactInformation2 = new OrionOneClickScreenStateFactoryProvider.ScreenConfig.GuestContactInformation(str2, str4);
                    paymentSheetConfiguration = this.this$0.paymentConfiguration;
                    if (paymentSheetConfiguration == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("paymentConfiguration");
                    } else {
                        paymentSheetConfiguration2 = paymentSheetConfiguration;
                    }
                    screenStateCreateScreenState = orionOneClickScreenStateFactoryProvider2.provide(new OrionOneClickScreenStateFactoryProvider.ScreenConfig(location3, orionOneClickPaymentScreenContent2, guestContactInformation2, paymentSheetConfiguration2.getOrderInformation(), this.$card, new OrionOneClickViewModel$cardsReadyToProcess$1$3$1$screenStateFactory$1(this.this$0), new OrionOneClickViewModel$cardsReadyToProcess$1$3$1$screenStateFactory$2(this.this$0))).createScreenState();
                    if (screenStateCreateScreenState instanceof OrionOneClickViewModel.ScreenState.LoadedState) {
                        this.this$0.cardInformation = new PaymentCardInformation(((OrionOneClickViewModel.ScreenState.LoadedState) screenStateCreateScreenState).getCardSection().getCardOnFile().getIcon(), ((OrionOneClickViewModel.ScreenState.LoadedState) screenStateCreateScreenState).getCardSection().getCardOnFile().getText().getAccessibilityText(), ((OrionOneClickViewModel.ScreenState.LoadedState) screenStateCreateScreenState).getCardSection().getCardIssuer());
                        this.this$0.guestInformation = new GuestContactInformation(((OrionOneClickViewModel.ScreenState.LoadedState) screenStateCreateScreenState).getContactInformation().getEmail().getText(), ((OrionOneClickViewModel.ScreenState.LoadedState) screenStateCreateScreenState).getContactInformation().getPhone().getText());
                    }
                    this.this$0._screenState.setValue(screenStateCreateScreenState);
                    return Unit.INSTANCE;
                }
            }
            return coroutine_suspended;
        } catch (Exception unused) {
            this.this$0.emitGeneralError();
        }
    }

    public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
        return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
    }
}
