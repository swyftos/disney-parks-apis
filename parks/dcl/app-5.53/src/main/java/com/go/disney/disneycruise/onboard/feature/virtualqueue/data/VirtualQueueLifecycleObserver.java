package com.go.disney.disneycruise.onboard.feature.virtualqueue.data;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleObserver;
import androidx.lifecycle.OnLifecycleEvent;
import androidx.lifecycle.ProcessLifecycleOwner;
import com.disney.wdpro.dlog.DLog;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.onboard.feature.virtualqueue.data.repository.VirtualQueueRepository;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: VirtualQueueLifecycleObserver.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\r\u001a\u00020\u000eH\u0007J\b\u0010\u000f\u001a\u00020\u000eH\u0007J\b\u0010\u0010\u001a\u00020\u000eH\u0007J\b\u0010\u0011\u001a\u00020\u000eH\u0002R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u001a\u0010\b\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\n\"\u0004\b\u000b\u0010\f¨\u0006\u0012"}, d2 = {"Lcom/go/disney/disneycruise/onboard/feature/virtualqueue/data/VirtualQueueLifecycleObserver;", "Landroidx/lifecycle/LifecycleObserver;", "virtualQueueRepository", "Lcom/go/disney/disneycruise/onboard/feature/virtualqueue/data/repository/VirtualQueueRepository;", "<init>", "(Lcom/go/disney/disneycruise/onboard/feature/virtualqueue/data/repository/VirtualQueueRepository;)V", "getVirtualQueueRepository", "()Lcom/go/disney/disneycruise/onboard/feature/virtualqueue/data/repository/VirtualQueueRepository;", "isForeground", "", "()Z", "setForeground", "(Z)V", "onAppForegrounded", "", "onAppBackgrounded", "onAppPaused", "resetCardCounterAnimation", "dcl-onboard_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final class VirtualQueueLifecycleObserver implements LifecycleObserver {
    private boolean isForeground;
    private final VirtualQueueRepository virtualQueueRepository;

    public VirtualQueueLifecycleObserver(VirtualQueueRepository virtualQueueRepository) {
        Intrinsics.checkNotNullParameter(virtualQueueRepository, "virtualQueueRepository");
        this.virtualQueueRepository = virtualQueueRepository;
        ProcessLifecycleOwner.Companion.get().getLifecycle().addObserver(this);
    }

    public final VirtualQueueRepository getVirtualQueueRepository() {
        return this.virtualQueueRepository;
    }

    /* JADX INFO: renamed from: isForeground, reason: from getter */
    public final boolean getIsForeground() {
        return this.isForeground;
    }

    public final void setForeground(boolean z) {
        this.isForeground = z;
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_START)
    public final void onAppForegrounded() {
        DLog.d("App in foreground", new Object[0]);
        this.isForeground = true;
        this.virtualQueueRepository.resetLoadingState();
        this.virtualQueueRepository.refreshExpiredQueues();
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_STOP)
    public final void onAppBackgrounded() {
        DLog.d("App in background", new Object[0]);
        this.isForeground = false;
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_PAUSE)
    public final void onAppPaused() {
        resetCardCounterAnimation();
    }

    private final void resetCardCounterAnimation() {
        this.virtualQueueRepository.resetCardCounterAnimation();
    }
}
