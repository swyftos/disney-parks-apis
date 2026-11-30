package com.braze.dispatch;

import com.braze.Braze;
import com.braze.support.BrazeLogger;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.q0;
import kotlinx.coroutines.z0;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class e extends SuspendLambda implements Function2 {
    public long a;
    public int b;
    public /* synthetic */ Object c;
    public final /* synthetic */ f d;
    public final /* synthetic */ long e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(f fVar, long j, Continuation continuation) {
        super(2, continuation);
        this.d = fVar;
        this.e = j;
    }

    public static final String a() {
        return "Requesting data flush from automatic sync policy";
    }

    public final Continuation create(Object obj, Continuation continuation) {
        e eVar = new e(this.d, this.e, continuation);
        eVar.c = obj;
        return eVar;
    }

    public final Object invoke(Object obj, Object obj2) {
        return create((p0) obj, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:17:0x0059  */
    /* JADX WARN: Code duplicated, block: B:21:0x0087  */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0063, code lost:
    
        if (kotlinx.coroutines.z0.b(r3, r13) == r0) goto L19;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:18:0x0063 -> B:20:0x0066). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
        p0 p0Var;
        long j;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.b;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            p0Var = (p0) this.c;
            long j2 = this.d.g;
            long j3 = this.e;
            this.c = p0Var;
            this.a = j2;
            this.b = 1;
            if (z0.b(j3, this) != coroutine_suspended) {
                j = j2;
            }
            return coroutine_suspended;
        }
        if (i == 1) {
            j = this.a;
            p0Var = (p0) this.c;
            ResultKt.throwOnFailure(obj);
        } else {
            if (i != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            j = this.a;
            p0Var = (p0) this.c;
            ResultKt.throwOnFailure(obj);
        }
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, f.m, BrazeLogger.Priority.V, (Throwable) null, false, new Function0() { // from class: af.c
            public final Object invoke() {
                return com.braze.dispatch.e.a();
            }
        }, 12, (Object) null);
        Braze.INSTANCE.getInstance(this.d.a).requestImmediateDataFlush();
        if (q0.i(p0Var)) {
            return Unit.INSTANCE;
        }
        this.c = p0Var;
        this.a = j;
        this.b = 2;
        Braze.INSTANCE.getInstance(this.d.a).requestImmediateDataFlush();
        if (q0.i(p0Var)) {
            return Unit.INSTANCE;
        }
        this.c = p0Var;
        this.a = j;
        this.b = 2;
    }
}
