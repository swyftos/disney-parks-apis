package com.braze.storage;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public final class b0 implements zm0.j {
    public final /* synthetic */ zm0.j a;
    public final /* synthetic */ k5.f.a b;
    public final /* synthetic */ Object c;

    public b0(zm0.j jVar, k5.f.a aVar, Object obj) {
        this.a = jVar;
        this.b = aVar;
        this.c = obj;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object emit(Object obj, Continuation continuation) {
        a0 a0Var;
        if (continuation instanceof a0) {
            a0Var = (a0) continuation;
            int i = a0Var.b;
            if ((i & Integer.MIN_VALUE) != 0) {
                a0Var.b = i - Integer.MIN_VALUE;
            } else {
                a0Var = new a0(this, continuation);
            }
        } else {
            a0Var = new a0(this, continuation);
        }
        Object obj2 = a0Var.a;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = a0Var.b;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj2);
            zm0.j jVar = this.a;
            Object objC = ((k5.f) obj).c(this.b);
            if (objC == null) {
                objC = this.c;
            }
            a0Var.b = 1;
            if (jVar.emit(objC, a0Var) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj2);
        }
        return Unit.INSTANCE;
    }
}
