package com.go.disney.disneycruise.athome.viewmodel;

import com.go.disney.disneycruise.athome.hybrid.plugin.AuthTokenStore;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: OlciViewModel.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.go.disney.disneycruise.athome.viewmodel.OlciViewModel$makePassportTokenCall$1$accessToken$1", f = "OlciViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class OlciViewModel$makePassportTokenCall$1$accessToken$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super String>, Object> {
    final /* synthetic */ AuthTokenStore $authTokenStore;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    OlciViewModel$makePassportTokenCall$1$accessToken$1(AuthTokenStore authTokenStore, Continuation<? super OlciViewModel$makePassportTokenCall$1$accessToken$1> continuation) {
        super(2, continuation);
        this.$authTokenStore = authTokenStore;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new OlciViewModel$makePassportTokenCall$1$accessToken$1(this.$authTokenStore, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super String> continuation) {
        return ((OlciViewModel$makePassportTokenCall$1$accessToken$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        return this.$authTokenStore.getAccessToken();
    }
}
