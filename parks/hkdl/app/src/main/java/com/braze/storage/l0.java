package com.braze.storage;

import com.braze.support.BrazeLogger;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class l0 extends SuspendLambda implements Function2 {
    public int a;
    public final /* synthetic */ DataStoreProvider b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ g5.f.a d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l0(DataStoreProvider dataStoreProvider, Object obj, g5.f.a aVar, Continuation continuation) {
        super(2, continuation);
        this.b = dataStoreProvider;
        this.c = obj;
        this.d = aVar;
    }

    public static final String a(Object obj, g5.f.a aVar) {
        return "Writing data:" + obj + " for key: " + aVar.a() + ".";
    }

    public static final String b(Object obj, g5.f.a aVar) {
        return "Failed to write data:" + obj + " for key: " + aVar.a() + ".";
    }

    public final Continuation create(Object obj, Continuation continuation) {
        return new l0(this.b, this.c, this.d, continuation);
    }

    public final Object invoke(Object obj, Object obj2) {
        return create((kotlinx.coroutines.p0) obj, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.a;
        try {
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            ResultKt.throwOnFailure(obj);
            BrazeLogger brazeLogger = BrazeLogger.INSTANCE;
            String tag = DataStoreProvider.INSTANCE.getTAG();
            BrazeLogger.Priority priority = BrazeLogger.Priority.V;
            final Object obj2 = this.c;
            final g5.f.a aVar = this.d;
            BrazeLogger.brazelog$default(brazeLogger, tag, priority, (Throwable) null, false, new Function0() { // from class: vf.k3
                public final Object invoke() {
                    return com.braze.storage.l0.a(obj2, aVar);
                }
            }, 12, (Object) null);
            c5.i dataStore = this.b.getDataStore();
            k0 k0Var = new k0(this.d, this.c, null);
            this.a = 1;
            Object objA = g5.j.a(dataStore, k0Var, this);
            return objA == coroutine_suspended ? coroutine_suspended : objA;
        } catch (Exception e) {
            BrazeLogger brazeLogger2 = BrazeLogger.INSTANCE;
            String tag2 = DataStoreProvider.INSTANCE.getTAG();
            BrazeLogger.Priority priority2 = BrazeLogger.Priority.E;
            final Object obj3 = this.c;
            final g5.f.a aVar2 = this.d;
            BrazeLogger.brazelog$default(brazeLogger2, tag2, priority2, (Throwable) e, false, new Function0() { // from class: vf.l3
                public final Object invoke() {
                    return com.braze.storage.l0.b(obj3, aVar2);
                }
            }, 8, (Object) null);
            return Unit.INSTANCE;
        }
    }
}
