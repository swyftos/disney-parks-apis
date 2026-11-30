package com.disney.wdpro.virtualqueue.core;

import com.disney.wdpro.commons.n;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes28.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\t¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/virtualqueue/core/VirtualQueueDestinationProviderImpl;", "Lcom/disney/wdpro/virtualqueue/core/VirtualQueueDestinationProvider;", "Lcom/disney/wdpro/commons/n;", "parkAppConfiguration", "<init>", "(Lcom/disney/wdpro/commons/n;)V", "Lcom/disney/wdpro/virtualqueue/core/VirtualQueueDestinationProvider$VQDestination;", "getDestination", "()Lcom/disney/wdpro/virtualqueue/core/VirtualQueueDestinationProvider$VQDestination;", "Lcom/disney/wdpro/commons/n;", "virtual-queue-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class VirtualQueueDestinationProviderImpl implements VirtualQueueDestinationProvider {
    public static final int $stable = 8;

    @NotNull
    private final n parkAppConfiguration;

    @Inject
    public VirtualQueueDestinationProviderImpl(@NotNull n nVar) {
        Intrinsics.checkNotNullParameter(nVar, "parkAppConfiguration");
        this.parkAppConfiguration = nVar;
    }

    @Override // com.disney.wdpro.virtualqueue.core.VirtualQueueDestinationProvider
    @NotNull
    public VirtualQueueDestinationProvider.VQDestination getDestination() {
        String strH = this.parkAppConfiguration.h();
        if (Intrinsics.areEqual(strH, VirtualQueueConstants.WDW)) {
            return VirtualQueueDestinationProvider.VQDestination.WDW;
        }
        return Intrinsics.areEqual(strH, VirtualQueueConstants.DLR) ? VirtualQueueDestinationProvider.VQDestination.DLR : VirtualQueueDestinationProvider.VQDestination.DLR;
    }
}
