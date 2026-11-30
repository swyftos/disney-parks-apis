package com.disney.wdpro.virtualqueue.core.di;

import com.disney.wdpro.virtualqueue.core.VirtualQueueFoundationActivity;
import com.disney.wdpro.virtualqueue.core.VirtualQueueStackActivity;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes28.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H'J\b\u0010\u0006\u001a\u00020\u0007H'¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/virtualqueue/core/di/VQUIAbstractModule;", "", "<init>", "()V", "contributeVirtualQueueStackActivity", "Lcom/disney/wdpro/virtualqueue/core/VirtualQueueStackActivity;", "contributeVirtualQueueFoundationActivity", "Lcom/disney/wdpro/virtualqueue/core/VirtualQueueFoundationActivity;", "virtual-queue-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class VQUIAbstractModule {
    public static final int $stable = 0;

    @NotNull
    public abstract VirtualQueueFoundationActivity contributeVirtualQueueFoundationActivity();

    @NotNull
    public abstract VirtualQueueStackActivity contributeVirtualQueueStackActivity();
}
