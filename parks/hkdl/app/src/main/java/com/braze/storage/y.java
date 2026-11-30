package com.braze.storage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class y implements ln0.i {
    public final /* synthetic */ ln0.i a;
    public final /* synthetic */ g5.f.a b;

    public y(ln0.i iVar, g5.f.a aVar) {
        this.a = iVar;
        this.b = aVar;
    }

    public final Object collect(ln0.j jVar, Continuation continuation) {
        Object objCollect = this.a.collect(new x(jVar, this.b), continuation);
        return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
    }
}
