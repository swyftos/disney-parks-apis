package com.disney.wdpro.ma.orion.domain.repositories.guest;

import com.disney.wdpro.ma.orion.domain.repositories.guest.model.OrionGuests;
import com.disney.wdpro.ma.orion.domain.repositories.model.common.OrionProductType;
import com.disney.wdpro.ma.support.core.result.Result;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.p0;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkotlinx/coroutines/p0;", "Lcom/disney/wdpro/ma/support/core/result/Result;", "Lcom/disney/wdpro/ma/orion/domain/repositories/guest/model/OrionGuests;", "<anonymous>", "(Lkotlinx/coroutines/p0;)Lcom/disney/wdpro/ma/support/core/result/Result;"}, k = 3, mv = {2, 2, 0})
@DebugMetadata(c = "com.disney.wdpro.ma.orion.domain.repositories.guest.OrionGuestsRepositoryImpl$getGuests$2$1", f = "OrionGuestsRepository.kt", i = {}, l = {59, 66}, m = "invokeSuspend", n = {}, s = {}, v = 1)
final class OrionGuestsRepositoryImpl$getGuests$2$1 extends SuspendLambda implements Function2<p0, Continuation<? super Result<? extends OrionGuests>>, Object> {
    final /* synthetic */ String $experienceId;
    final /* synthetic */ boolean $forceCacheUpdate;
    final /* synthetic */ String $originalFacilityId;
    final /* synthetic */ String $parkId;
    final /* synthetic */ String $productId;
    final /* synthetic */ OrionProductType $productType;
    final /* synthetic */ boolean $useItineraryCache;
    int label;
    final /* synthetic */ OrionGuestsRepositoryImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    OrionGuestsRepositoryImpl$getGuests$2$1(boolean z, String str, OrionGuestsRepositoryImpl orionGuestsRepositoryImpl, String str2, String str3, String str4, OrionProductType orionProductType, boolean z2, Continuation<? super OrionGuestsRepositoryImpl$getGuests$2$1> continuation) {
        super(2, continuation);
        this.$useItineraryCache = z;
        this.$originalFacilityId = str;
        this.this$0 = orionGuestsRepositoryImpl;
        this.$experienceId = str2;
        this.$parkId = str3;
        this.$productId = str4;
        this.$productType = orionProductType;
        this.$forceCacheUpdate = z2;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new OrionGuestsRepositoryImpl$getGuests$2$1(this.$useItineraryCache, this.$originalFacilityId, this.this$0, this.$experienceId, this.$parkId, this.$productId, this.$productType, this.$forceCacheUpdate, continuation);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0031, code lost:
    
        if (r9 == r0) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0058, code lost:
    
        if (r9 == r0) goto L23;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
                return (Result) obj;
            }
            if (i != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return (Result) obj;
        }
        ResultKt.throwOnFailure(obj);
        if (this.$useItineraryCache) {
            String str = this.$originalFacilityId;
            if (str == null) {
                return new Result.Failure(new IllegalStateException("No facility ID passed to getGuests for itin cache lookup"));
            }
            OrionGuestsRepositoryImpl orionGuestsRepositoryImpl = this.this$0;
            this.label = 1;
            obj = orionGuestsRepositoryImpl.getGuestsFromItinCache(str, this);
        } else {
            OrionGuestsRepositoryImpl orionGuestsRepositoryImpl2 = this.this$0;
            String str2 = this.$experienceId;
            String str3 = this.$parkId;
            String str4 = this.$productId;
            OrionProductType orionProductType = this.$productType;
            boolean z = this.$forceCacheUpdate;
            this.label = 2;
            obj = orionGuestsRepositoryImpl2.getGuestsFromService(str2, str3, str4, orionProductType, z, this);
        }
        return coroutine_suspended;
    }

    public final Object invoke(p0 p0Var, Continuation<? super Result<OrionGuests>> continuation) {
        return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
    }
}
