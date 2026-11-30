package com.disney.wdpro.eservices_ui.olci.ui.screens;

import com.disney.wdpro.eservices_ui.olci.data.dto.checkin.DpayScreenData;
import com.disney.wdpro.eservices_ui.olci.data.dto.content.CreditCardDetailView;
import com.disney.wdpro.eservices_ui.olci.data.dto.content.CreditCardErrors;
import com.disney.wdpro.eservices_ui.olci.ui.screens.model.OlciAddCreditCardError;
import com.disney.wdpro.eservices_ui.olci.ui.screens.model.OlciAddCreditCardState;
import com.disney.wdpro.eservices_ui.olci.viewmodels.CreditCardViewModel;
import i1.cf;
import i1.ke;
import i1.te;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
@DebugMetadata(c = "com.disney.wdpro.eservices_ui.olci.ui.screens.CheckInCreditCardScreenKt$CreditCardScreen$5$1$2$1", f = "CheckInCreditCardScreen.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
final class CheckInCreditCardScreenKt$CreditCardScreen$5$1$2$1 extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
    final /* synthetic */ n1.v4<OlciAddCreditCardState> $creditCardState$delegate;
    final /* synthetic */ CreditCardViewModel $dPayViewModel;
    final /* synthetic */ kotlinx.coroutines.p0 $scope;
    final /* synthetic */ te $snackbarHostState;
    int label;

    /* JADX INFO: renamed from: com.disney.wdpro.eservices_ui.olci.ui.screens.CheckInCreditCardScreenKt$CreditCardScreen$5$1$2$1$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.eservices_ui.olci.ui.screens.CheckInCreditCardScreenKt$CreditCardScreen$5$1$2$1$1", f = "CheckInCreditCardScreen.kt", i = {}, l = {179}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ n1.v4<OlciAddCreditCardState> $creditCardState$delegate;
        final /* synthetic */ CreditCardViewModel $dPayViewModel;
        final /* synthetic */ te $snackbarHostState;
        int label;

        /* JADX INFO: renamed from: com.disney.wdpro.eservices_ui.olci.ui.screens.CheckInCreditCardScreenKt$CreditCardScreen$5$1$2$1$1$WhenMappings */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        public static final /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[cf.values().length];
                try {
                    iArr[cf.Dismissed.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(te teVar, CreditCardViewModel creditCardViewModel, n1.v4<OlciAddCreditCardState> v4Var, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$snackbarHostState = teVar;
            this.$dPayViewModel = creditCardViewModel;
            this.$creditCardState$delegate = v4Var;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$snackbarHostState, this.$dPayViewModel, this.$creditCardState$delegate, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            AnonymousClass1 anonymousClass1;
            CreditCardDetailView paymentStaticContent;
            CreditCardErrors errors;
            CreditCardDetailView paymentStaticContent2;
            CreditCardErrors errors2;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                DpayScreenData dPayScreenData = CheckInCreditCardScreenKt.CreditCardScreen$lambda$0(this.$creditCardState$delegate).getDPayScreenData();
                String genericMessageError = null;
                String genericTitleError = (dPayScreenData == null || (paymentStaticContent2 = dPayScreenData.getPaymentStaticContent()) == null || (errors2 = paymentStaticContent2.getErrors()) == null) ? null : errors2.getGenericTitleError();
                String str = genericTitleError == null ? "" : genericTitleError;
                DpayScreenData dPayScreenData2 = CheckInCreditCardScreenKt.CreditCardScreen$lambda$0(this.$creditCardState$delegate).getDPayScreenData();
                if (dPayScreenData2 != null && (paymentStaticContent = dPayScreenData2.getPaymentStaticContent()) != null && (errors = paymentStaticContent.getErrors()) != null) {
                    genericMessageError = errors.getGenericMessageError();
                }
                String str2 = genericMessageError == null ? "" : genericMessageError;
                ke keVar = ke.Indefinite;
                te teVar = this.$snackbarHostState;
                this.label = 1;
                anonymousClass1 = this;
                obj = te.f(teVar, str2, str, false, keVar, anonymousClass1, 4, (Object) null);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                anonymousClass1 = this;
            }
            if (WhenMappings.$EnumSwitchMapping$0[((cf) obj).ordinal()] == 1) {
                anonymousClass1.$dPayViewModel.dismissError();
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    CheckInCreditCardScreenKt$CreditCardScreen$5$1$2$1(kotlinx.coroutines.p0 p0Var, CreditCardViewModel creditCardViewModel, n1.v4<OlciAddCreditCardState> v4Var, te teVar, Continuation<? super CheckInCreditCardScreenKt$CreditCardScreen$5$1$2$1> continuation) {
        super(2, continuation);
        this.$scope = p0Var;
        this.$dPayViewModel = creditCardViewModel;
        this.$creditCardState$delegate = v4Var;
        this.$snackbarHostState = teVar;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new CheckInCreditCardScreenKt$CreditCardScreen$5$1$2$1(this.$scope, this.$dPayViewModel, this.$creditCardState$delegate, this.$snackbarHostState, continuation);
    }

    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        if (CheckInCreditCardScreenKt.CreditCardScreen$lambda$0(this.$creditCardState$delegate).getDPayErrors() instanceof OlciAddCreditCardError.CardInputInvalid) {
            kotlinx.coroutines.i.d(this.$scope, (CoroutineContext) null, (kotlinx.coroutines.r0) null, new AnonymousClass1(this.$snackbarHostState, this.$dPayViewModel, this.$creditCardState$delegate, null), 3, (Object) null);
            this.$dPayViewModel.dismissError();
        }
        return Unit.INSTANCE;
    }

    public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
        return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
    }
}
