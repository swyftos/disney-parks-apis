package com.braze.communication.dust;

import java.io.BufferedReader;
import kn0.v;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.g1;
import kotlinx.coroutines.l0;
import kotlinx.coroutines.q0;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class e extends SuspendLambda implements Function2 {
    public int a;
    public /* synthetic */ Object b;
    public final /* synthetic */ BufferedReader c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(BufferedReader bufferedReader, Continuation continuation) {
        super(2, continuation);
        this.c = bufferedReader;
    }

    public final Continuation create(Object obj, Continuation continuation) {
        e eVar = new e(this.c, continuation);
        eVar.b = obj;
        return eVar;
    }

    public final Object invoke(Object obj, Object obj2) {
        e eVar = new e(this.c, (Continuation) obj2);
        eVar.b = (v) obj;
        return eVar.invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object obj) {
        v vVar;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.a;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            vVar = (v) this.b;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            vVar = (v) this.b;
            ResultKt.throwOnFailure(obj);
        }
        while (q0.i(vVar)) {
            l0 l0VarB = g1.b();
            d dVar = new d(this.c, vVar, null);
            this.b = vVar;
            this.a = 1;
            if (kotlinx.coroutines.i.g(l0VarB, dVar, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
