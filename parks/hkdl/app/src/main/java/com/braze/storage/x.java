package com.braze.storage;

import androidx.recyclerview.widget.LinearLayoutManager;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class x implements ln0.j {
    public final /* synthetic */ ln0.j a;
    public final /* synthetic */ g5.f.a b;

    public x(ln0.j jVar, g5.f.a aVar) {
        this.a = jVar;
        this.b = aVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object emit(Object obj, Continuation continuation) {
        w wVar;
        if (continuation instanceof w) {
            wVar = (w) continuation;
            int i = wVar.b;
            if ((i & LinearLayoutManager.INVALID_OFFSET) != 0) {
                wVar.b = i - LinearLayoutManager.INVALID_OFFSET;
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
            ln0.j jVar = this.a;
            Object objC = ((g5.f) obj).c(this.b);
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
