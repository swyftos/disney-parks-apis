package com.disney.wdpro.ma.coroutines;

import kotlin.Metadata;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: compiled from: MADispatchers.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0007\u001a\u00020\u00048VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/ma/coroutines/MAKotlinCoroutinesDispatchers;", "Lcom/disney/wdpro/ma/coroutines/MADispatchers;", "<init>", "()V", "Lkotlinx/coroutines/CoroutineDispatcher;", "getIoDispatcher", "()Lkotlinx/coroutines/CoroutineDispatcher;", "ioDispatcher", "ma-kotlin-coroutines_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class MAKotlinCoroutinesDispatchers implements MADispatchers {
    @Override // com.disney.wdpro.ma.coroutines.MADispatchers
    public CoroutineDispatcher getIoDispatcher() {
        return Dispatchers.getIO();
    }
}
