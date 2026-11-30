package com.braze.storage;

import com.braze.support.BrazeLogger;
import java.util.Map;
import java.util.Set;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class q extends SuspendLambda implements Function2 {
    public int a;
    public final /* synthetic */ DataStoreProvider b;
    public final /* synthetic */ Set c;
    public final /* synthetic */ Map d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(DataStoreProvider dataStoreProvider, Set set, Map map, Continuation continuation) {
        super(2, continuation);
        this.b = dataStoreProvider;
        this.c = set;
        this.d = map;
    }

    public static final String a(Map map, Set set) {
        return "Failed to perform batch update with updates:" + map + " and removals:" + set;
    }

    public final Continuation create(Object obj, Continuation continuation) {
        return new q(this.b, this.c, this.d, continuation);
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
            c5.i dataStore = this.b.getDataStore();
            p pVar = new p(this.c, this.d, null);
            this.a = 1;
            Object objA = g5.j.a(dataStore, pVar, this);
            return objA == coroutine_suspended ? coroutine_suspended : objA;
        } catch (Exception e) {
            BrazeLogger brazeLogger = BrazeLogger.INSTANCE;
            String tag = DataStoreProvider.INSTANCE.getTAG();
            BrazeLogger.Priority priority = BrazeLogger.Priority.E;
            final Map map = this.d;
            final Set set = this.c;
            BrazeLogger.brazelog$default(brazeLogger, tag, priority, (Throwable) e, false, new Function0() { // from class: vf.c4
                public final Object invoke() {
                    return com.braze.storage.q.a(map, set);
                }
            }, 8, (Object) null);
            return Unit.INSTANCE;
        }
    }
}
