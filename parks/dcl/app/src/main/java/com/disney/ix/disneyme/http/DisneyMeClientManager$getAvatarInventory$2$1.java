package com.disney.ix.disneyme.http;

import com.disney.ix.disneyme.core.domain.IxDisneyMeRepository;
import com.disney.ix.disneyme.core.models.item.Item;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowCollector;

/* JADX INFO: compiled from: DisneyMeClientManager.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
@DebugMetadata(c = "com.disney.ix.disneyme.http.DisneyMeClientManager$getAvatarInventory$2$1", f = "DisneyMeClientManager.kt", i = {}, l = {97, 97}, m = "invokeSuspend", n = {}, s = {})
final class DisneyMeClientManager$getAvatarInventory$2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Continuation<List<Item>> $continuation;
    int label;
    final /* synthetic */ DisneyMeClientManager this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    DisneyMeClientManager$getAvatarInventory$2$1(DisneyMeClientManager disneyMeClientManager, Continuation<? super List<Item>> continuation, Continuation<? super DisneyMeClientManager$getAvatarInventory$2$1> continuation2) {
        super(2, continuation2);
        this.this$0 = disneyMeClientManager;
        this.$continuation = continuation;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new DisneyMeClientManager$getAvatarInventory$2$1(this.this$0, this.$continuation, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((DisneyMeClientManager$getAvatarInventory$2$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0041, code lost:
    
        if (((kotlinx.coroutines.flow.Flow) r5).collect(r1, r4) == r0) goto L20;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                IxDisneyMeRepository ixDisneyMeRepository = this.this$0.repository;
                this.label = 1;
                obj = ixDisneyMeRepository.watchInventory(this);
                if (obj == coroutine_suspended) {
                }
                return coroutine_suspended;
            }
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
            final Continuation<List<Item>> continuation = this.$continuation;
            FlowCollector flowCollector = new FlowCollector() { // from class: com.disney.ix.disneyme.http.DisneyMeClientManager$getAvatarInventory$2$1.1
                @Override // kotlinx.coroutines.flow.FlowCollector
                public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation2) {
                    return emit((List<Item>) obj2, (Continuation<? super Unit>) continuation2);
                }

                public final Object emit(List<Item> list, Continuation<? super Unit> continuation2) {
                    continuation.resumeWith(Result.m7411constructorimpl(list));
                    return Unit.INSTANCE;
                }
            };
            this.label = 2;
        } catch (Exception e) {
            System.out.print((Object) e.getMessage());
            Continuation<List<Item>> continuation2 = this.$continuation;
            Result.Companion companion = Result.INSTANCE;
            continuation2.resumeWith(Result.m7411constructorimpl(CollectionsKt.emptyList()));
        }
    }
}
