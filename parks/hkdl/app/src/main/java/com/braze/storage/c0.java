package com.braze.storage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class c0 implements ln0.i {
    public final /* synthetic */ ln0.i a;
    public final /* synthetic */ g5.f.a b;
    public final /* synthetic */ Object c;

    public c0(ln0.i iVar, g5.f.a aVar, Object obj) {
        this.a = iVar;
        this.b = aVar;
        this.c = obj;
    }

    public final Object collect(ln0.j jVar, Continuation continuation) {
        Object objCollect = this.a.collect(new b0(jVar, this.b, this.c), continuation);
        return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
    }
}
