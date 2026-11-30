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
public final class v extends SuspendLambda implements Function2 {
    public int a;
    public final /* synthetic */ DataStoreProvider b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v(DataStoreProvider dataStoreProvider, Continuation continuation) {
        super(2, continuation);
        this.b = dataStoreProvider;
    }

    public static final String a() {
        return "Clearing all data in file.";
    }

    public static final String b() {
        return "Failed to clear all data in file.";
    }

    public final Continuation create(Object obj, Continuation continuation) {
        return new v(this.b, continuation);
    }

    public final Object invoke(Object obj, Object obj2) {
        return new v(this.b, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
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
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, DataStoreProvider.INSTANCE.getTAG(), BrazeLogger.Priority.V, (Throwable) null, false, new Function0() { // from class: vf.m5
                public final Object invoke() {
                    return com.braze.storage.v.a();
                }
            }, 12, (Object) null);
            c5.i dataStore = this.b.getDataStore();
            u uVar = new u(null);
            this.a = 1;
            Object objA = g5.j.a(dataStore, uVar, this);
            return objA == coroutine_suspended ? coroutine_suspended : objA;
        } catch (Exception e) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, DataStoreProvider.INSTANCE.getTAG(), BrazeLogger.Priority.E, (Throwable) e, false, new Function0() { // from class: vf.n5
                public final Object invoke() {
                    return com.braze.storage.v.b();
                }
            }, 8, (Object) null);
            return Unit.INSTANCE;
        }
    }
}
