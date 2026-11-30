package com.braze.storage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;

/* JADX INFO: loaded from: classes13.dex */
public final class c0 implements po0.i {
    public final /* synthetic */ po0.i a;
    public final /* synthetic */ k5.f.a b;
    public final /* synthetic */ Object c;

    public c0(po0.i iVar, k5.f.a aVar, Object obj) {
        this.a = iVar;
        this.b = aVar;
        this.c = obj;
    }

    public final Object collect(po0.j jVar, Continuation continuation) {
        Object objCollect = this.a.collect(new b0(jVar, this.b, this.c), continuation);
        return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
    }
}
