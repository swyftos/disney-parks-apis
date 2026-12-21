package com.disney.wdpro.mblecore.data.manager;

import com.disney.wdpro.mblecore.data.storage.TokenDao;
import com.disney.wdpro.mblecore.data.storage.TokenDatabase;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: MbleDataManagerImpl.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/disney/wdpro/mblecore/data/storage/TokenDao;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.disney.wdpro.mblecore.data.manager.MbleDataManagerImpl$getTokenDao$token$1", f = "MbleDataManagerImpl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
final class MbleDataManagerImpl$getTokenDao$token$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super TokenDao>, Object> {
    int label;
    final /* synthetic */ MbleDataManagerImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    MbleDataManagerImpl$getTokenDao$token$1(MbleDataManagerImpl mbleDataManagerImpl, Continuation<? super MbleDataManagerImpl$getTokenDao$token$1> continuation) {
        super(2, continuation);
        this.this$0 = mbleDataManagerImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MbleDataManagerImpl$getTokenDao$token$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super TokenDao> continuation) {
        return ((MbleDataManagerImpl$getTokenDao$token$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        return TokenDatabase.INSTANCE.getInstance(this.this$0.getContext()).tokenDao();
    }
}
