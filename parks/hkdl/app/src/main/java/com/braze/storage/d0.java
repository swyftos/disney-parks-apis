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
public final class d0 extends SuspendLambda implements Function2 {
    public int a;
    public final /* synthetic */ DataStoreProvider b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ g5.f.a d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d0(DataStoreProvider dataStoreProvider, Object obj, g5.f.a aVar, Continuation continuation) {
        super(2, continuation);
        this.b = dataStoreProvider;
        this.c = obj;
        this.d = aVar;
    }

    public static final String a(g5.f.a aVar) {
        return "Reading data for key: " + aVar.a() + ".";
    }

    public final Continuation create(Object obj, Continuation continuation) {
        return new d0(this.b, this.c, this.d, continuation);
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
            final g5.f.a aVar = this.d;
            BrazeLogger.brazelog$default(brazeLogger, tag, priority, (Throwable) null, false, new Function0() { // from class: vf.e2
                public final Object invoke() {
                    return com.braze.storage.d0.a(aVar);
                }
            }, 12, (Object) null);
            c0 c0Var = new c0(this.b.getDataStore().getData(), this.d, this.c);
            this.a = 1;
            Object objB = ln0.k.B(c0Var, this);
            return objB == coroutine_suspended ? coroutine_suspended : objB;
        } catch (Exception e) {
            BrazeLogger brazeLogger2 = BrazeLogger.INSTANCE;
            String tag2 = DataStoreProvider.INSTANCE.getTAG();
            BrazeLogger.Priority priority2 = BrazeLogger.Priority.E;
            final g5.f.a aVar2 = this.d;
            final Object obj2 = this.c;
            BrazeLogger.brazelog$default(brazeLogger2, tag2, priority2, (Throwable) e, false, new Function0() { // from class: vf.f2
                public final Object invoke() {
                    return com.braze.storage.d0.a(aVar2, obj2);
                }
            }, 8, (Object) null);
            return this.c;
        }
    }

    public static final String a(g5.f.a aVar, Object obj) {
        return "Failed to read data for key: " + aVar.a() + ". Using default value: " + obj + ".";
    }
}
