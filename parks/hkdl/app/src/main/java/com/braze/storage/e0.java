package com.braze.storage;

import com.braze.support.BrazeLogger;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class e0 extends SuspendLambda implements Function2 {
    public int a;
    public final /* synthetic */ DataStoreProvider b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e0(DataStoreProvider dataStoreProvider, Continuation continuation) {
        super(2, continuation);
        this.b = dataStoreProvider;
    }

    public static final String a() {
        return "Reading all data from DataStore.";
    }

    public static final String b() {
        return "Failed to read all data from DataStore";
    }

    public final Continuation create(Object obj, Continuation continuation) {
        return new e0(this.b, continuation);
    }

    public final Object invoke(Object obj, Object obj2) {
        return new e0(this.b, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.a;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, DataStoreProvider.INSTANCE.getTAG(), BrazeLogger.Priority.V, (Throwable) null, false, new Function0() { // from class: vf.g2
                    public final Object invoke() {
                        return com.braze.storage.e0.a();
                    }
                }, 12, (Object) null);
                ln0.i data = this.b.getDataStore().getData();
                this.a = 1;
                obj = ln0.k.B(data, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return ((g5.f) obj).a();
        } catch (Exception e) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, DataStoreProvider.INSTANCE.getTAG(), BrazeLogger.Priority.E, (Throwable) e, false, new Function0() { // from class: vf.h2
                public final Object invoke() {
                    return com.braze.storage.e0.b();
                }
            }, 8, (Object) null);
            return MapsKt.emptyMap();
        }
    }
}
