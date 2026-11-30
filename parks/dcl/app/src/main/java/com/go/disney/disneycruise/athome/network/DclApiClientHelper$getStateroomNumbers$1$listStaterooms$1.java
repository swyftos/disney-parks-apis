package com.go.disney.disneycruise.athome.network;

import com.go.disney.disneycruise.athome.model.reservation.ItemStateroom;
import com.go.disney.disneycruise.athome.repository.ItemStateroomsRepository;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import org.bouncycastle.asn1.eac.EACTags;

/* JADX INFO: compiled from: DclApiClientHelper.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "Lcom/go/disney/disneycruise/athome/model/reservation/ItemStateroom;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.go.disney.disneycruise.athome.network.DclApiClientHelper$getStateroomNumbers$1$listStaterooms$1", f = "DclApiClientHelper.kt", i = {}, l = {EACTags.CERTIFICATION_AUTHORITY_PUBLIC_KEY}, m = "invokeSuspend", n = {}, s = {})
final class DclApiClientHelper$getStateroomNumbers$1$listStaterooms$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super List<? extends ItemStateroom>>, Object> {
    int label;
    final /* synthetic */ DclApiClientHelper this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    DclApiClientHelper$getStateroomNumbers$1$listStaterooms$1(DclApiClientHelper dclApiClientHelper, Continuation<? super DclApiClientHelper$getStateroomNumbers$1$listStaterooms$1> continuation) {
        super(2, continuation);
        this.this$0 = dclApiClientHelper;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new DclApiClientHelper$getStateroomNumbers$1$listStaterooms$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super List<? extends ItemStateroom>> continuation) {
        return ((DclApiClientHelper$getStateroomNumbers$1$listStaterooms$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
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
        ItemStateroomsRepository itemStateroomsRepository = this.this$0.itemStateroomsRepository;
        this.label = 1;
        Object allStaterooms = itemStateroomsRepository.getAllStaterooms(this);
        return allStaterooms == coroutine_suspended ? coroutine_suspended : allStaterooms;
    }
}
