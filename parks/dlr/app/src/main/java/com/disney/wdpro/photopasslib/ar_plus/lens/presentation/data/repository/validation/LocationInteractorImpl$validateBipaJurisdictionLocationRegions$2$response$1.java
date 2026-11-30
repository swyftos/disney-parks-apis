package com.disney.wdpro.photopasslib.ar_plus.lens.presentation.data.repository.validation;

import com.disney.wdpro.photopasscommons.ext.m;
import com.disney.wdpro.photopasslib.ar_plus.lens.presentation.ARPlusLocationServicesManager;
import java.util.Set;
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

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkotlinx/coroutines/p0;", "Lcom/disney/wdpro/photopasscommons/ext/m;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)Lcom/disney/wdpro/photopasscommons/ext/m;"}, k = 3, mv = {2, 2, 0})
@DebugMetadata(c = "com.disney.wdpro.photopasslib.ar_plus.lens.presentation.data.repository.validation.LocationInteractorImpl$validateBipaJurisdictionLocationRegions$2$response$1", f = "LocationInteractorImpl.kt", i = {}, l = {35}, m = "invokeSuspend", n = {}, s = {}, v = 1)
final class LocationInteractorImpl$validateBipaJurisdictionLocationRegions$2$response$1 extends SuspendLambda implements Function2<p0, Continuation<? super m<? extends Boolean>>, Object> {
    final /* synthetic */ Set<String> $bipaRestrictedLocationRegions;
    int label;
    final /* synthetic */ LocationInteractorImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    LocationInteractorImpl$validateBipaJurisdictionLocationRegions$2$response$1(LocationInteractorImpl locationInteractorImpl, Set<String> set, Continuation<? super LocationInteractorImpl$validateBipaJurisdictionLocationRegions$2$response$1> continuation) {
        super(2, continuation);
        this.this$0 = locationInteractorImpl;
        this.$bipaRestrictedLocationRegions = set;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new LocationInteractorImpl$validateBipaJurisdictionLocationRegions$2$response$1(this.this$0, this.$bipaRestrictedLocationRegions, continuation);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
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
        ARPlusLocationServicesManager aRPlusLocationServicesManager = this.this$0.arPlusLocationServicesManager;
        Set<String> set = this.$bipaRestrictedLocationRegions;
        this.label = 1;
        Object objGuestIsWithin = aRPlusLocationServicesManager.guestIsWithin(set, this);
        return objGuestIsWithin == coroutine_suspended ? coroutine_suspended : objGuestIsWithin;
    }

    public final Object invoke(p0 p0Var, Continuation<? super m<Boolean>> continuation) {
        return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
    }
}
