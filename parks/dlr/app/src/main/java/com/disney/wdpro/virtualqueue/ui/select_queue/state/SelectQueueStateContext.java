package com.disney.wdpro.virtualqueue.ui.select_queue.state;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes28.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0005J\b\u0010\t\u001a\u0004\u0018\u00010\u0005R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/virtualqueue/ui/select_queue/state/SelectQueueStateContext;", "", "<init>", "()V", "selectQueueState", "Lcom/disney/wdpro/virtualqueue/ui/select_queue/state/SelectQueueState;", "setState", "", "state", "getState", "virtual-queue-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class SelectQueueStateContext {
    public static final int $stable = 8;

    @Nullable
    private SelectQueueState selectQueueState;

    @Nullable
    /* JADX INFO: renamed from: getState, reason: from getter */
    public final SelectQueueState getSelectQueueState() {
        return this.selectQueueState;
    }

    public final void setState(@NotNull SelectQueueState state) {
        Intrinsics.checkNotNullParameter(state, "state");
        this.selectQueueState = state;
    }
}
