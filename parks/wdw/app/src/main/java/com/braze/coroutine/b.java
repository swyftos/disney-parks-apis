package com.braze.coroutine;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.p0;

/* JADX INFO: loaded from: classes13.dex */
public final class b extends SuspendLambda implements Function2 {
    public int a;
    public /* synthetic */ Object b;
    public final /* synthetic */ Number c;
    public final /* synthetic */ Function1 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(Number number, Function1 function1, Continuation continuation) {
        super(2, continuation);
        this.c = number;
        this.d = function1;
    }

    public final Continuation create(Object obj, Continuation continuation) {
        b bVar = new b(this.c, this.d, continuation);
        bVar.b = obj;
        return bVar;
    }

    public final Object invoke(Object obj, Object obj2) {
        return create((p0) obj, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x004c, code lost:
    
        if (r7.invoke(r6) == r0) goto L17;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r7) {
        /*
            r6 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r6.a
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L22
            if (r1 == r3) goto L1a
            if (r1 != r2) goto L12
            kotlin.ResultKt.throwOnFailure(r7)
            goto L4f
        L12:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L1a:
            java.lang.Object r1 = r6.b
            kotlinx.coroutines.p0 r1 = (kotlinx.coroutines.p0) r1
            kotlin.ResultKt.throwOnFailure(r7)
            goto L3b
        L22:
            kotlin.ResultKt.throwOnFailure(r7)
            java.lang.Object r7 = r6.b
            r1 = r7
            kotlinx.coroutines.p0 r1 = (kotlinx.coroutines.p0) r1
            java.lang.Number r7 = r6.c
            long r4 = r7.longValue()
            r6.b = r1
            r6.a = r3
            java.lang.Object r7 = kotlinx.coroutines.z0.b(r4, r6)
            if (r7 != r0) goto L3b
            goto L4e
        L3b:
            boolean r7 = kotlinx.coroutines.q0.i(r1)
            if (r7 == 0) goto L4f
            kotlin.jvm.functions.Function1 r7 = r6.d
            r1 = 0
            r6.b = r1
            r6.a = r2
            java.lang.Object r6 = r7.invoke(r6)
            if (r6 != r0) goto L4f
        L4e:
            return r0
        L4f:
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.braze.coroutine.b.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
