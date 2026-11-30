package com.adobe.marketing.mobile.services;

import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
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
                    this.f$0.m152xb47f3412();
                }
            });
        }
    }

    /* JADX INFO: renamed from: lambda$processNextHit$2$com-adobe-marketing-mobile-services-PersistentHitQueue, reason: not valid java name */
    /* synthetic */ void m152xb47f3412() {
        final DataEntity dataEntityPeek = this.queue.peek();
        if (dataEntityPeek == null) {
            this.isTaskScheduled.set(false);
        } else {
            this.processor.processHit(dataEntityPeek, new HitProcessingResult() { // from class: com.adobe.marketing.mobile.services.PersistentHitQueue$$ExternalSyntheticLambda2
                @Override // com.adobe.marketing.mobile.services.HitProcessingResult
                public final void complete(boolean z) {
                    this.f$0.m151xb348e133(dataEntityPeek, z);
                }
            });
        }
    }

    /* JADX INFO: renamed from: lambda$processNextHit$1$com-adobe-marketing-mobile-services-PersistentHitQueue, reason: not valid java name */
    /* synthetic */ void m151xb348e133(DataEntity dataEntity, boolean z) {
        if (!z) {
            this.scheduledExecutorService.schedule(new Runnable() { // from class: com.adobe.marketing.mobile.services.PersistentHitQueue$$ExternalSyntheticLambda1
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.m150xb2128e54();
                }
            }, this.processor.retryInterval(dataEntity), TimeUnit.SECONDS);
        } else {
            this.queue.remove();
            this.isTaskScheduled.set(false);
            processNextHit();
        }
    }

    /* JADX INFO: renamed from: lambda$processNextHit$0$com-adobe-marketing-mobile-services-PersistentHitQueue, reason: not valid java name */
    /* synthetic */ void m150xb2128e54() {
        this.isTaskScheduled.set(false);
        processNextHit();
    }
}
