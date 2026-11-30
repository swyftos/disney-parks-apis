package com.braze.storage;

import androidx.recyclerview.widget.LinearLayoutManager;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class b0 implements ln0.j {
    public final /* synthetic */ ln0.j a;
    public final /* synthetic */ g5.f.a b;
    public final /* synthetic */ Object c;

    public b0(ln0.j jVar, g5.f.a aVar, Object obj) {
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
            if ((i & LinearLayoutManager.INVALID_OFFSET) != 0) {
                a0Var.b = i - LinearLayoutManager.INVALID_OFFSET;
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
            ln0.j jVar = this.a;
            Object objC = ((g5.f) obj).c(this.b);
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
