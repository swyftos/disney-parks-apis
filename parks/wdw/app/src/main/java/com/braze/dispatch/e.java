package com.braze.dispatch;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.p0;

/* JADX INFO: loaded from: classes13.dex */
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
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r14) throws kotlin.NoWhenBranchMatchedException {
        /*
            r13 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r13.b
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L2a
            if (r1 == r3) goto L20
            if (r1 != r2) goto L18
            long r3 = r13.a
            java.lang.Object r1 = r13.c
            kotlinx.coroutines.p0 r1 = (kotlinx.coroutines.p0) r1
            kotlin.ResultKt.throwOnFailure(r14)
            goto L66
        L18:
            java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
            java.lang.String r14 = "call to 'resume' before 'invoke' with coroutine"
            r13.<init>(r14)
            throw r13
        L20:
            long r3 = r13.a
            java.lang.Object r1 = r13.c
            kotlinx.coroutines.p0 r1 = (kotlinx.coroutines.p0) r1
            kotlin.ResultKt.throwOnFailure(r14)
            goto L46
        L2a:
            kotlin.ResultKt.throwOnFailure(r14)
            java.lang.Object r14 = r13.c
            r1 = r14
            kotlinx.coroutines.p0 r1 = (kotlinx.coroutines.p0) r1
            com.braze.dispatch.f r14 = r13.d
            long r4 = r14.g
            long r6 = r13.e
            r13.c = r1
            r13.a = r4
            r13.b = r3
            java.lang.Object r14 = kotlinx.coroutines.z0.b(r6, r13)
            if (r14 != r0) goto L45
            goto L65
        L45:
            r3 = r4
        L46:
            com.braze.Braze$Companion r14 = com.braze.Braze.INSTANCE
            com.braze.dispatch.f r5 = r13.d
            android.content.Context r5 = r5.a
            com.braze.Braze r14 = r14.getInstance(r5)
            r14.requestImmediateDataFlush()
        L53:
            boolean r14 = kotlinx.coroutines.q0.i(r1)
            if (r14 == 0) goto L87
            r13.c = r1
            r13.a = r3
            r13.b = r2
            java.lang.Object r14 = kotlinx.coroutines.z0.b(r3, r13)
            if (r14 != r0) goto L66
        L65:
            return r0
        L66:
            com.braze.support.BrazeLogger r5 = com.braze.support.BrazeLogger.INSTANCE
            java.lang.String r6 = com.braze.dispatch.f.m
            com.braze.support.BrazeLogger$Priority r7 = com.braze.support.BrazeLogger.Priority.V
            ff.c r10 = new ff.c
            r10.<init>()
            r11 = 12
            r12 = 0
            r8 = 0
            r9 = 0
            com.braze.support.BrazeLogger.brazelog$default(r5, r6, r7, r8, r9, r10, r11, r12)
            com.braze.Braze$Companion r14 = com.braze.Braze.INSTANCE
            com.braze.dispatch.f r5 = r13.d
            android.content.Context r5 = r5.a
            com.braze.Braze r14 = r14.getInstance(r5)
            r14.requestImmediateDataFlush()
            goto L53
        L87:
            kotlin.Unit r13 = kotlin.Unit.INSTANCE
            return r13
        */
        throw new UnsupportedOperationException("Method not decompiled: com.braze.dispatch.e.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
