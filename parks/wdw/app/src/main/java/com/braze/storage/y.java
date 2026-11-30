package com.braze.storage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;

/* JADX INFO: loaded from: classes13.dex */
public final class y implements po0.i {
    public final /* synthetic */ po0.i a;
    public final /* synthetic */ k5.f.a b;

    public y(po0.i iVar, k5.f.a aVar) {
        this.a = iVar;
        this.b = aVar;
    }

    public final Object collect(po0.j jVar, Continuation continuation) {
        Object objCollect = this.a.collect(new x(jVar, this.b), continuation);
        return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
    }
}
