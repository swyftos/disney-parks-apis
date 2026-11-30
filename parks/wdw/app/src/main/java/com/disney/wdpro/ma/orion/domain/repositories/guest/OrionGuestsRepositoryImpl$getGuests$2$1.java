package com.disney.wdpro.ma.orion.domain.repositories.guest;

import com.disney.wdpro.ma.orion.domain.repositories.guest.model.OrionGuests;
import com.disney.wdpro.ma.orion.domain.repositories.model.common.OrionProductType;
import com.disney.wdpro.ma.support.core.result.Result;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.p0;

/* JADX INFO: loaded from: classes10.dex */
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
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r9) throws kotlin.NoWhenBranchMatchedException {
        /*
            r8 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r8.label
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L1e
            if (r1 == r3) goto L1a
            if (r1 != r2) goto L12
            kotlin.ResultKt.throwOnFailure(r9)
            goto L5b
        L12:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L1a:
            kotlin.ResultKt.throwOnFailure(r9)
            goto L34
        L1e:
            kotlin.ResultKt.throwOnFailure(r9)
            boolean r9 = r8.$useItineraryCache
            if (r9 == 0) goto L44
            java.lang.String r9 = r8.$originalFacilityId
            if (r9 == 0) goto L37
            com.disney.wdpro.ma.orion.domain.repositories.guest.OrionGuestsRepositoryImpl r1 = r8.this$0
            r8.label = r3
            java.lang.Object r9 = com.disney.wdpro.ma.orion.domain.repositories.guest.OrionGuestsRepositoryImpl.access$getGuestsFromItinCache(r1, r9, r8)
            if (r9 != r0) goto L34
            goto L5a
        L34:
            com.disney.wdpro.ma.support.core.result.Result r9 = (com.disney.wdpro.ma.support.core.result.Result) r9
            return r9
        L37:
            com.disney.wdpro.ma.support.core.result.Result$Failure r8 = new com.disney.wdpro.ma.support.core.result.Result$Failure
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r0 = "No facility ID passed to getGuests for itin cache lookup"
            r9.<init>(r0)
            r8.<init>(r9)
            return r8
        L44:
            com.disney.wdpro.ma.orion.domain.repositories.guest.OrionGuestsRepositoryImpl r1 = r8.this$0
            r9 = r2
            java.lang.String r2 = r8.$experienceId
            java.lang.String r3 = r8.$parkId
            java.lang.String r4 = r8.$productId
            com.disney.wdpro.ma.orion.domain.repositories.model.common.OrionProductType r5 = r8.$productType
            boolean r6 = r8.$forceCacheUpdate
            r8.label = r9
            r7 = r8
            java.lang.Object r9 = com.disney.wdpro.ma.orion.domain.repositories.guest.OrionGuestsRepositoryImpl.access$getGuestsFromService(r1, r2, r3, r4, r5, r6, r7)
            if (r9 != r0) goto L5b
        L5a:
            return r0
        L5b:
            com.disney.wdpro.ma.support.core.result.Result r9 = (com.disney.wdpro.ma.support.core.result.Result) r9
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.disney.wdpro.ma.orion.domain.repositories.guest.OrionGuestsRepositoryImpl$getGuests$2$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    public final Object invoke(p0 p0Var, Continuation<? super Result<OrionGuests>> continuation) {
        return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
    }
}
