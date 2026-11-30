package com.disney.wdpro.virtualqueue.core.di.module;

import com.disney.wdpro.virtualqueue.core.fragments.DetailFragment;
import com.disney.wdpro.virtualqueue.core.fragments.MyQueuesFragment;
import com.disney.wdpro.virtualqueue.core.fragments.PeekViewModalFragment;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes28.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H'J\b\u0010\u0006\u001a\u00020\u0007H'J\b\u0010\b\u001a\u00020\tH'¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/virtualqueue/core/di/module/VirtualQueueFoundationActivityModule;", "", "<init>", "()V", "contributeMyQueuesFragment", "Lcom/disney/wdpro/virtualqueue/core/fragments/MyQueuesFragment;", "contributePeekViewModalFragment", "Lcom/disney/wdpro/virtualqueue/core/fragments/PeekViewModalFragment;", "contributeDetailFragment", "Lcom/disney/wdpro/virtualqueue/core/fragments/DetailFragment;", "virtual-queue-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class VirtualQueueFoundationActivityModule {
    public static final int $stable = 0;

    @NotNull
    public abstract DetailFragment contributeDetailFragment();

    @NotNull
    public abstract MyQueuesFragment contributeMyQueuesFragment();

    @NotNull
    public abstract PeekViewModalFragment contributePeekViewModalFragment();
}
