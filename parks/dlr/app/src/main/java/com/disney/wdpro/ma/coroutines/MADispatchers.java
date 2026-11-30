package com.disney.wdpro.ma.coroutines;

import com.google.ar.core.ImageMetadata;
import kotlin.Metadata;
import kotlinx.coroutines.l0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes5.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\b\bf\u0018\u00002\u00020\u0001R\u0014\u0010\u0005\u001a\u00020\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0007\u001a\u00020\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0004R\u0014\u0010\t\u001a\u00020\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\u0004¨\u0006\nÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/ma/coroutines/MADispatchers;", "", "Lkotlinx/coroutines/l0;", "getDefaultDispatcher", "()Lkotlinx/coroutines/l0;", "defaultDispatcher", "getIoDispatcher", "ioDispatcher", "getMainDispatcher", "mainDispatcher", "ma-kotlin-coroutines_release"}, k = ImageMetadata.COLOR_CORRECTION_TRANSFORM, mv = {ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_MODE}, xi = 48)
public interface MADispatchers {
    @NotNull
    l0 getDefaultDispatcher();

    @NotNull
    l0 getIoDispatcher();

    @NotNull
    l0 getMainDispatcher();
}
