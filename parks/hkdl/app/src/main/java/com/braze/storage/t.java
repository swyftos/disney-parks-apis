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
public final class t extends SuspendLambda implements Function2 {
    public int a;
    public final /* synthetic */ DataStoreProvider b;
    public final /* synthetic */ g5.f.a c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(DataStoreProvider dataStoreProvider, g5.f.a aVar, Continuation continuation) {
        super(2, continuation);
        this.b = dataStoreProvider;
        this.c = aVar;
    }

    public static final String a(g5.f.a aVar) {
        return "Clearing all data for key: " + aVar + ".";
    }

    public static final String b(g5.f.a aVar) {
        return "Failed to clear data for key: " + aVar + ".";
    }

    public final Continuation create(Object obj, Continuation continuation) {
        return new t(this.b, this.c, continuation);
    }

    public final Object invoke(Object obj, Object obj2) {
        return new t(this.b, this.c, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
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
            final g5.f.a aVar = this.c;
            BrazeLogger.brazelog$default(brazeLogger, tag, priority, (Throwable) null, false, new Function0() { // from class: vf.w4
                public final Object invoke() {
                    return com.braze.storage.t.a(aVar);
                }
            }, 12, (Object) null);
            c5.i dataStore = this.b.getDataStore();
            s sVar = new s(this.c, null);
            this.a = 1;
            Object objA = g5.j.a(dataStore, sVar, this);
            return objA == coroutine_suspended ? coroutine_suspended : objA;
        } catch (Exception e) {
            BrazeLogger brazeLogger2 = BrazeLogger.INSTANCE;
            String tag2 = DataStoreProvider.INSTANCE.getTAG();
            BrazeLogger.Priority priority2 = BrazeLogger.Priority.E;
            final g5.f.a aVar2 = this.c;
            BrazeLogger.brazelog$default(brazeLogger2, tag2, priority2, (Throwable) e, false, new Function0() { // from class: vf.x4
                public final Object invoke() {
                    return com.braze.storage.t.b(aVar2);
                }
            }, 8, (Object) null);
            return Unit.INSTANCE;
        }
    }
}
