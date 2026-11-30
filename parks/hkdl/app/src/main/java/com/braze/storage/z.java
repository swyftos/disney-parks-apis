package com.braze.storage;

import com.braze.support.BrazeLogger;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class z extends SuspendLambda implements Function2 {
    public int a;
    public final /* synthetic */ DataStoreProvider b;
    public final /* synthetic */ g5.f.a c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z(DataStoreProvider dataStoreProvider, g5.f.a aVar, Continuation continuation) {
        super(2, continuation);
        this.b = dataStoreProvider;
        this.c = aVar;
    }

    public static final String a(g5.f.a aVar) {
        return "Checking if data store contains data for key: " + aVar.a() + ".";
    }

    public static final String b(g5.f.a aVar) {
        return "Failed to read data for key: " + aVar.a() + ". Using default value: false.";
    }

    public final Continuation create(Object obj, Continuation continuation) {
        return new z(this.b, this.c, continuation);
    }

    public final Object invoke(Object obj, Object obj2) {
        return new z(this.b, this.c, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.a;
        boolean z = false;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                BrazeLogger brazeLogger = BrazeLogger.INSTANCE;
                String tag = DataStoreProvider.INSTANCE.getTAG();
                BrazeLogger.Priority priority = BrazeLogger.Priority.V;
                final g5.f.a aVar = this.c;
                BrazeLogger.brazelog$default(brazeLogger, tag, priority, (Throwable) null, false, new Function0() { // from class: vf.x5
                    public final Object invoke() {
                        return com.braze.storage.z.a(aVar);
                    }
                }, 12, (Object) null);
                y yVar = new y(this.b.getDataStore().getData(), this.c);
                this.a = 1;
                obj = ln0.k.D(yVar, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            if (obj != null) {
                z = true;
            }
        } catch (Exception e) {
            BrazeLogger brazeLogger2 = BrazeLogger.INSTANCE;
            String tag2 = DataStoreProvider.INSTANCE.getTAG();
            BrazeLogger.Priority priority2 = BrazeLogger.Priority.E;
            final g5.f.a aVar2 = this.c;
            BrazeLogger.brazelog$default(brazeLogger2, tag2, priority2, (Throwable) e, false, new Function0() { // from class: vf.y5
                public final Object invoke() {
                    return com.braze.storage.z.b(aVar2);
                }
            }, 8, (Object) null);
        }
        return Boxing.boxBoolean(z);
    }
}
