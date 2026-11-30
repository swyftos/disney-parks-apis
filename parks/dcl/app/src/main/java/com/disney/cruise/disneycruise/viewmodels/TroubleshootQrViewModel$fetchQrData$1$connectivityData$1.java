package com.disney.cruise.disneycruise.viewmodels;

import com.disney.cruise.disneycruise.model.TroubleShootQrConnectivityData;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: TroubleshootQrViewModel.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/disney/cruise/disneycruise/model/TroubleShootQrConnectivityData;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.disney.cruise.disneycruise.viewmodels.TroubleshootQrViewModel$fetchQrData$1$connectivityData$1", f = "TroubleshootQrViewModel.kt", i = {}, l = {70}, m = "invokeSuspend", n = {}, s = {})
final class TroubleshootQrViewModel$fetchQrData$1$connectivityData$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super TroubleShootQrConnectivityData>, Object> {
    final /* synthetic */ String $networkName;
    int label;
    final /* synthetic */ TroubleshootQrViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    TroubleshootQrViewModel$fetchQrData$1$connectivityData$1(TroubleshootQrViewModel troubleshootQrViewModel, String str, Continuation<? super TroubleshootQrViewModel$fetchQrData$1$connectivityData$1> continuation) {
        super(2, continuation);
        this.this$0 = troubleshootQrViewModel;
        this.$networkName = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TroubleshootQrViewModel$fetchQrData$1$connectivityData$1(this.this$0, this.$networkName, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super TroubleShootQrConnectivityData> continuation) {
        return ((TroubleshootQrViewModel$fetchQrData$1$connectivityData$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return obj;
        }
        ResultKt.throwOnFailure(obj);
        TroubleshootQrViewModel troubleshootQrViewModel = this.this$0;
        String str = this.$networkName;
        CoroutineDispatcher coroutineDispatcher = troubleshootQrViewModel.defaultDispatcher;
        this.label = 1;
        Object connectivityData = troubleshootQrViewModel.getConnectivityData(str, coroutineDispatcher, this);
        return connectivityData == coroutine_suspended ? coroutine_suspended : connectivityData;
    }
}
