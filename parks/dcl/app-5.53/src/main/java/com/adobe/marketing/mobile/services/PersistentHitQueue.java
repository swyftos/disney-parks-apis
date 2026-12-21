package com.adobe.marketing.mobile.services;

import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
public class PersistentHitQueue extends HitQueuing {
    private final AtomicBoolean isTaskScheduled;
    private final HitProcessing processor;
    private final DataQueue queue;
    private final ScheduledExecutorService scheduledExecutorService;
    private final AtomicBoolean suspended;

    public PersistentHitQueue(DataQueue dataQueue, HitProcessing hitProcessing) throws IllegalArgumentException {
        this(dataQueue, hitProcessing, Executors.newSingleThreadScheduledExecutor());
    }

    PersistentHitQueue(DataQueue dataQueue, HitProcessing hitProcessing, ScheduledExecutorService scheduledExecutorService) {
        this.suspended = new AtomicBoolean(true);
        this.isTaskScheduled = new AtomicBoolean(false);
        if (dataQueue == null || hitProcessing == null) {
            throw new IllegalArgumentException("Null value is not allowed in PersistentHitQueue Constructor.");
        }
        this.queue = dataQueue;
        this.processor = hitProcessing;
        this.scheduledExecutorService = scheduledExecutorService;
    }

    @Override // com.adobe.marketing.mobile.services.HitQueuing
    public boolean queue(DataEntity dataEntity) {
        boolean zAdd = this.queue.add(dataEntity);
        processNextHit();
        return zAdd;
    }

    @Override // com.adobe.marketing.mobile.services.HitQueuing
    public void beginProcessing() {
        this.suspended.set(false);
        processNextHit();
    }

    @Override // com.adobe.marketing.mobile.services.HitQueuing
    public void suspend() {
        this.suspended.set(true);
    }

    @Override // com.adobe.marketing.mobile.services.HitQueuing
    public void clear() {
        this.queue.clear();
    }

    @Override // com.adobe.marketing.mobile.services.HitQueuing
    public int count() {
        return this.queue.count();
    }

    @Override // com.adobe.marketing.mobile.services.HitQueuing
    public void close() {
        suspend();
        this.queue.close();
        this.scheduledExecutorService.shutdown();
    }

    private void processNextHit() {
        if (!this.suspended.get() && this.isTaskScheduled.compareAndSet(false, true)) {
            this.scheduledExecutorService.execute(new Runnable() { // from class: com.adobe.marketing.mobile.services.PersistentHitQueue$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    PersistentHitQueue.m388$r8$lambda$8oIkCsQ9bG8CGm2GVEXUuZor80(this.f$0);
                }
            });
        }
    }

    /* JADX INFO: renamed from: $r8$lambda$-8oIkCsQ9bG8CGm2GVEXUuZor80, reason: not valid java name */
    public static /* synthetic */ void m388$r8$lambda$8oIkCsQ9bG8CGm2GVEXUuZor80(final PersistentHitQueue persistentHitQueue) {
        final DataEntity dataEntityPeek = persistentHitQueue.queue.peek();
        if (dataEntityPeek == null) {
            persistentHitQueue.isTaskScheduled.set(false);
        } else {
            persistentHitQueue.processor.processHit(dataEntityPeek, new HitProcessingResult() { // from class: com.adobe.marketing.mobile.services.PersistentHitQueue$$ExternalSyntheticLambda2
                @Override // com.adobe.marketing.mobile.services.HitProcessingResult
                public final void complete(boolean z) {
                    PersistentHitQueue.$r8$lambda$oNNGj19xf3BGsdQm6aQQgLOQr_I(this.f$0, dataEntityPeek, z);
                }
            });
        }
    }

    public static /* synthetic */ void $r8$lambda$oNNGj19xf3BGsdQm6aQQgLOQr_I(final PersistentHitQueue persistentHitQueue, DataEntity dataEntity, boolean z) {
        if (z) {
            persistentHitQueue.queue.remove();
            persistentHitQueue.isTaskScheduled.set(false);
            persistentHitQueue.processNextHit();
        } else {
            persistentHitQueue.scheduledExecutorService.schedule(new Runnable() { // from class: com.adobe.marketing.mobile.services.PersistentHitQueue$$ExternalSyntheticLambda1
                @Override // java.lang.Runnable
                public final void run() {
                    PersistentHitQueue.m389$r8$lambda$WXRvmruT7DcQX76YFIz2SFUXS8(this.f$0);
                }
            }, persistentHitQueue.processor.retryInterval(dataEntity), TimeUnit.SECONDS);
        }
    }

    /* JADX INFO: renamed from: $r8$lambda$WXRv-mruT7DcQX76YFIz2SFUXS8, reason: not valid java name */
    public static /* synthetic */ void m389$r8$lambda$WXRvmruT7DcQX76YFIz2SFUXS8(PersistentHitQueue persistentHitQueue) {
        persistentHitQueue.isTaskScheduled.set(false);
        persistentHitQueue.processNextHit();
    }
}
