package com.braze.storage;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public final class x implements zm0.j {
    public final /* synthetic */ zm0.j a;
    public final /* synthetic */ k5.f.a b;

    public x(zm0.j jVar, k5.f.a aVar) {
        this.a = jVar;
        this.b = aVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object emit(Object obj, Continuation continuation) {
        w wVar;
        if (continuation instanceof w) {
            wVar = (w) continuation;
            int i = wVar.b;
            if ((i & Integer.MIN_VALUE) != 0) {
                wVar.b = i - Integer.MIN_VALUE;
            } else {
                wVar = new w(this, continuation);
            }
        } else {
            wVar = new w(this, continuation);
        }
        Object obj2 = wVar.a;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = wVar.b;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj2);
            zm0.j jVar = this.a;
            Object objC = ((k5.f) obj).c(this.b);
            wVar.b = 1;
            if (jVar.emit(objC, wVar) == coroutine_suspended) {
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
