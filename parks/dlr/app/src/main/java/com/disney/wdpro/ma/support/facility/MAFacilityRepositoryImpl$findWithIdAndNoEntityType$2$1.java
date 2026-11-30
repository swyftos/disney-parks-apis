package com.disney.wdpro.ma.support.facility;

import com.disney.wdpro.facility.model.Facility;
import com.disney.wdpro.ma.support.facility.model.MAFacility;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.i;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.r0;
import kotlinx.coroutines.w0;

/* JADX INFO: loaded from: dlr-dex\classes16.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "Lcom/disney/wdpro/ma/support/facility/model/MAFacility;", "<anonymous>", "(Lkotlinx/coroutines/p0;)Lcom/disney/wdpro/ma/support/facility/model/MAFacility;"}, k = 3, mv = {2, 2, 0})
@DebugMetadata(c = "com.disney.wdpro.ma.support.facility.MAFacilityRepositoryImpl$findWithIdAndNoEntityType$2$1", f = "MAFacilityRepositoryImpl.kt", i = {0, 0, 0, 1, 1, 1, 1}, l = {85, 86}, m = "invokeSuspend", n = {"$this$withContext", "tryWithAttraction", "tryWithEntertainment", "$this$withContext", "tryWithAttraction", "tryWithEntertainment", "attraction"}, s = {"L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$3"}, v = 1)
final class MAFacilityRepositoryImpl$findWithIdAndNoEntityType$2$1 extends SuspendLambda implements Function2<p0, Continuation<? super MAFacility>, Object> {
    final /* synthetic */ String $idBase;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    int label;
    final /* synthetic */ MAFacilityRepositoryImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    MAFacilityRepositoryImpl$findWithIdAndNoEntityType$2$1(MAFacilityRepositoryImpl mAFacilityRepositoryImpl, String str, Continuation<? super MAFacilityRepositoryImpl$findWithIdAndNoEntityType$2$1> continuation) {
        super(2, continuation);
        this.this$0 = mAFacilityRepositoryImpl;
        this.$idBase = str;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        MAFacilityRepositoryImpl$findWithIdAndNoEntityType$2$1 mAFacilityRepositoryImpl$findWithIdAndNoEntityType$2$1 = new MAFacilityRepositoryImpl$findWithIdAndNoEntityType$2$1(this.this$0, this.$idBase, continuation);
        mAFacilityRepositoryImpl$findWithIdAndNoEntityType$2$1.L$0 = obj;
        return mAFacilityRepositoryImpl$findWithIdAndNoEntityType$2$1;
    }

    /* JADX WARN: Code duplicated, block: B:20:0x009b  */
    /* JADX WARN: Code duplicated, block: B:22:0x00a6 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:23:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:25:0x00b3  */
    /* JADX WARN: Instruction removed from duplicated block: B:25:0x00b3, please report this as an issue */
    public final Object invokeSuspend(Object obj) {
        w0 w0VarB;
        w0 w0Var;
        Facility facility;
        Facility facility2;
        p0 p0Var = (p0) this.L$0;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            w0 w0VarB2 = i.b(p0Var, (CoroutineContext) null, (r0) null, new MAFacilityRepositoryImpl$findWithIdAndNoEntityType$2$1$tryWithAttraction$1(this.this$0, this.$idBase, null), 3, (Object) null);
            w0VarB = i.b(p0Var, (CoroutineContext) null, (r0) null, new MAFacilityRepositoryImpl$findWithIdAndNoEntityType$2$1$tryWithEntertainment$1(this.this$0, this.$idBase, null), 3, (Object) null);
            this.L$0 = SpillingKt.nullOutSpilledVariable(p0Var);
            this.L$1 = SpillingKt.nullOutSpilledVariable(w0VarB2);
            this.L$2 = w0VarB;
            this.label = 1;
            Object objAwait = w0VarB2.await(this);
            if (objAwait != coroutine_suspended) {
                w0Var = w0VarB2;
                obj = objAwait;
            }
            return coroutine_suspended;
        }
        if (i == 1) {
            w0VarB = (w0) this.L$2;
            w0Var = (w0) this.L$1;
            ResultKt.throwOnFailure(obj);
        } else {
            if (i != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            facility = (Facility) this.L$3;
            ResultKt.throwOnFailure(obj);
        }
        facility2 = (Facility) obj;
        if (facility != null) {
            return this.this$0.facilityTransformer.invoke(facility);
        }
        if (facility2 != null) {
            return this.this$0.facilityTransformer.invoke(facility2);
        }
        String str = this.$idBase;
        throw new IllegalArgumentException("No facility found with id " + str + "Attraction or " + str + "Entertainment");
        Facility facility3 = (Facility) obj;
        this.L$0 = SpillingKt.nullOutSpilledVariable(p0Var);
        this.L$1 = SpillingKt.nullOutSpilledVariable(w0Var);
        this.L$2 = SpillingKt.nullOutSpilledVariable(w0VarB);
        this.L$3 = facility3;
        this.label = 2;
        Object objAwait2 = w0VarB.await(this);
        if (objAwait2 != coroutine_suspended) {
            facility = facility3;
            obj = objAwait2;
            facility2 = (Facility) obj;
            if (facility != null) {
                return this.this$0.facilityTransformer.invoke(facility);
            }
            if (facility2 != null) {
                return this.this$0.facilityTransformer.invoke(facility2);
            }
            String str2 = this.$idBase;
            throw new IllegalArgumentException("No facility found with id " + str2 + "Attraction or " + str2 + "Entertainment");
        }
        return coroutine_suspended;
    }

    public final Object invoke(p0 p0Var, Continuation<? super MAFacility> continuation) {
        return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
    }
}
