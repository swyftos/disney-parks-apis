package com.disney.wdpro.ma.coroutines;

import com.google.ar.core.ImageMetadata;
import kotlin.Metadata;
import kotlinx.coroutines.g1;
import kotlinx.coroutines.l0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes5.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0007\u001a\u00020\u00048VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\t\u001a\u00020\u00048VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\u0006R\u0014\u0010\u000b\u001a\u00020\u00048VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u0006¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/ma/coroutines/MAKotlinCoroutinesDispatchers;", "Lcom/disney/wdpro/ma/coroutines/MADispatchers;", "<init>", "()V", "Lkotlinx/coroutines/l0;", "getDefaultDispatcher", "()Lkotlinx/coroutines/l0;", "defaultDispatcher", "getIoDispatcher", "ioDispatcher", "getMainDispatcher", "mainDispatcher", "ma-kotlin-coroutines_release"}, k = ImageMetadata.COLOR_CORRECTION_TRANSFORM, mv = {ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_MODE}, xi = 48)
public final class MAKotlinCoroutinesDispatchers implements MADispatchers {
    @Override // com.disney.wdpro.ma.coroutines.MADispatchers
    @NotNull
    public l0 getDefaultDispatcher() {
        return g1.a();
    }

    @Override // com.disney.wdpro.ma.coroutines.MADispatchers
    @NotNull
    public l0 getIoDispatcher() {
        return g1.b();
    }

    @Override // com.disney.wdpro.ma.coroutines.MADispatchers
    @NotNull
    public l0 getMainDispatcher() {
        return g1.c();
    }
}
