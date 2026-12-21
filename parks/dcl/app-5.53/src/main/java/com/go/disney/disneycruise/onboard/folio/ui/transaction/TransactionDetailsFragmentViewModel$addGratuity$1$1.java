package com.go.disney.disneycruise.onboard.folio.ui.transaction;

import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.onboard.folio.data.FolioRepository;
import com.go.disney.disneycruise.onboard.folio.data.model.AddGratuityResponseState;
import com.go.disney.disneycruise.onboard.folio.data.model.AddGratuitySuccess;
import com.go.disney.disneycruise.onboard.folio.data.model.GratuityHalfStackContentData;
import com.go.disney.disneycruise.onboard.folio.utils.FolioConstants;
import com.go.disney.disneycruise.onboard.folio.utils.FolioUtils;
import com.go.disney.disneycruise.onboard.model.folio.AdditionalGratuity;
import com.go.disney.disneycruise.onboard.model.folio.FinancialInfo;
import com.go.disney.disneycruise.onboard.model.folio.Order;
import com.go.disney.disneycruise.onboard.model.folio.PurchaseDetails;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: TransactionDetailsFragmentViewModel.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
@DebugMetadata(c = "com.go.disney.disneycruise.onboard.folio.ui.transaction.TransactionDetailsFragmentViewModel$addGratuity$1$1", f = "TransactionDetailsFragmentViewModel.kt", i = {}, l = {474}, m = "invokeSuspend", n = {}, s = {})
final class TransactionDetailsFragmentViewModel$addGratuity$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Order $it;
    int label;
    final /* synthetic */ TransactionDetailsFragmentViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    TransactionDetailsFragmentViewModel$addGratuity$1$1(TransactionDetailsFragmentViewModel transactionDetailsFragmentViewModel, Order order, Continuation<? super TransactionDetailsFragmentViewModel$addGratuity$1$1> continuation) {
        super(2, continuation);
        this.this$0 = transactionDetailsFragmentViewModel;
        this.$it = order;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TransactionDetailsFragmentViewModel$addGratuity$1$1(this.this$0, this.$it, continuation);
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object obj) {
        TransactionDetailsFragmentViewModel$addGratuity$1$1 transactionDetailsFragmentViewModel$addGratuity$1$1;
        AdditionalGratuity additionalGratuity;
        Double amount;
        AdditionalGratuity additionalGratuity2;
        Double amount2;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        double dDoubleValue = FolioConstants.AMOUNT_ZERO;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            this.this$0.isSubmit = true;
            FolioRepository folioRepository = this.this$0.folioRepository;
            int id = this.$it.getId();
            String orderId = this.$it.getOrderId();
            String str = orderId == null ? "" : orderId;
            GratuityHalfStackContentData gratuityHalfStackContentData = this.this$0.gratuityHalfStackConfirmedContentData;
            double dDoubleValue2 = (gratuityHalfStackContentData == null || (additionalGratuity = gratuityHalfStackContentData.getAdditionalGratuity()) == null || (amount = additionalGratuity.getAmount()) == null) ? 0.0d : amount.doubleValue();
            String str2 = this.this$0.pinEntered;
            String str3 = str2 == null ? "" : str2;
            this.label = 1;
            transactionDetailsFragmentViewModel$addGratuity$1$1 = this;
            obj = folioRepository.addGratuity(id, str, dDoubleValue2, str3, transactionDetailsFragmentViewModel$addGratuity$1$1);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            transactionDetailsFragmentViewModel$addGratuity$1$1 = this;
        }
        AddGratuityResponseState addGratuityResponseState = (AddGratuityResponseState) obj;
        transactionDetailsFragmentViewModel$addGratuity$1$1.this$0._showHalfStackLoader.postValue(Boxing.boxBoolean(false));
        transactionDetailsFragmentViewModel$addGratuity$1$1.this$0.setConfirmPinFooterViewStateDefault();
        transactionDetailsFragmentViewModel$addGratuity$1$1.this$0._confirmPinErrorStates.postValue(addGratuityResponseState);
        if (Intrinsics.areEqual(addGratuityResponseState, AddGratuitySuccess.INSTANCE)) {
            TransactionDetailsFragmentViewModel transactionDetailsFragmentViewModel = transactionDetailsFragmentViewModel$addGratuity$1$1.this$0;
            FolioUtils folioUtils = FolioUtils.INSTANCE;
            PurchaseDetails purchaseDetails = transactionDetailsFragmentViewModel$addGratuity$1$1.$it.getPurchaseDetails();
            String strValueOf = String.valueOf(folioUtils.getAnalyticsAssetTime(purchaseDetails != null ? purchaseDetails.getServiceTime() : null));
            FinancialInfo financialInfo = transactionDetailsFragmentViewModel$addGratuity$1$1.$it.getFinancialInfo();
            if (financialInfo != null && (additionalGratuity2 = financialInfo.getAdditionalGratuity()) != null && (amount2 = additionalGratuity2.getAmount()) != null) {
                dDoubleValue = amount2.doubleValue();
            }
            transactionDetailsFragmentViewModel.trackActionCTASubmitSuccess$dcl_onboard_folio_release(strValueOf, Boxing.boxDouble(dDoubleValue));
        }
        return Unit.INSTANCE;
    }
}
