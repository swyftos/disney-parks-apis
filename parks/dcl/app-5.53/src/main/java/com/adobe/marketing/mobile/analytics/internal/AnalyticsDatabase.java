package com.adobe.marketing.mobile.analytics.internal;

import com.adobe.marketing.mobile.assurance.internal.AssuranceConstants;
import com.adobe.marketing.mobile.services.DataEntity;
import com.adobe.marketing.mobile.services.DataQueue;
import com.adobe.marketing.mobile.services.HitProcessing;
import com.adobe.marketing.mobile.services.HitQueuing;
import com.adobe.marketing.mobile.services.Log;
import com.adobe.marketing.mobile.services.PersistentHitQueue;
import com.adobe.marketing.mobile.services.ServiceProvider;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: AnalyticsDatabase.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\t\n\u0002\b\t\b\u0000\u0018\u0000 ,2\u00020\u0001:\u0002,-B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J$\u0010\u0012\u001a\u00020\u00132\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00010\b2\u0006\u0010\u0014\u001a\u00020\u0013H\u0002J\u000e\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0018J\r\u0010\u0019\u001a\u00020\u001aH\u0000¢\u0006\u0002\b\u001bJ\u0006\u0010\u001c\u001a\u00020\u0010J\u000e\u0010\u001d\u001a\u00020\u00162\u0006\u0010\u001e\u001a\u00020\u0010J$\u0010\u001f\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00182\u0014\u0010 \u001a\u0010\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u0001\u0018\u00010\bJ\b\u0010!\u001a\u00020\u0016H\u0002J-\u0010\"\u001a\u00020\u00162\u0006\u0010#\u001a\u00020\t2\u0006\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020\t2\u0006\u0010'\u001a\u00020\u0010H\u0000¢\u0006\u0002\b(J\u0006\u0010)\u001a\u00020\u0016J\u000e\u0010*\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0018J\b\u0010+\u001a\u00020\u0010H\u0002R\u001a\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006."}, d2 = {"Lcom/adobe/marketing/mobile/analytics/internal/AnalyticsDatabase;", "", "processor", "Lcom/adobe/marketing/mobile/services/HitProcessing;", "analyticsState", "Lcom/adobe/marketing/mobile/analytics/internal/AnalyticsState;", "(Lcom/adobe/marketing/mobile/services/HitProcessing;Lcom/adobe/marketing/mobile/analytics/internal/AnalyticsState;)V", "additionalData", "", "", "hitQueue", "Lcom/adobe/marketing/mobile/services/HitQueuing;", "mainQueue", "Lcom/adobe/marketing/mobile/services/DataQueue;", "reorderQueue", "waitingForLifecycle", "", "waitingForReferrer", "appendAdditionalData", "Lcom/adobe/marketing/mobile/services/DataEntity;", "dataEntity", "cancelWaitForAdditionalData", "", "dataType", "Lcom/adobe/marketing/mobile/analytics/internal/AnalyticsDatabase$DataType;", "getQueueSize", "", "getQueueSize$analytics_phoneRelease", "isHitWaiting", "kick", "ignoreBatchLimit", "kickWithAdditionalData", "data", "moveHitsFromReorderQueue", "queue", AssuranceConstants.AssuranceEventKeys.PAYLOAD, "timestampSec", "", "eventIdentifier", "isBackdateHit", "queue$analytics_phoneRelease", "reset", "waitForAdditionalData", "waitingForAdditionalData", "Companion", "DataType", "analytics_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
@SourceDebugExtension({"SMAP\nAnalyticsDatabase.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AnalyticsDatabase.kt\ncom/adobe/marketing/mobile/analytics/internal/AnalyticsDatabase\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,353:1\n1855#2,2:354\n1#3:356\n*S KotlinDebug\n*F\n+ 1 AnalyticsDatabase.kt\ncom/adobe/marketing/mobile/analytics/internal/AnalyticsDatabase\n*L\n105#1:354,2\n*E\n"})
public final class AnalyticsDatabase {
    private static final String CLASS_NAME = "AnalyticsDatabase";
    private Map<String, ? extends Object> additionalData;
    private final AnalyticsState analyticsState;
    private final HitQueuing hitQueue;
    private final DataQueue mainQueue;
    private final HitProcessing processor;
    private final DataQueue reorderQueue;
    private boolean waitingForLifecycle;
    private boolean waitingForReferrer;

    /* JADX INFO: compiled from: AnalyticsDatabase.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0080\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004¨\u0006\u0005"}, d2 = {"Lcom/adobe/marketing/mobile/analytics/internal/AnalyticsDatabase$DataType;", "", "(Ljava/lang/String;I)V", "REFERRER", "LIFECYCLE", "analytics_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public enum DataType {
        REFERRER,
        LIFECYCLE
    }

    /* JADX INFO: compiled from: AnalyticsDatabase.kt */
    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[DataType.values().length];
            try {
                iArr[DataType.REFERRER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[DataType.LIFECYCLE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public AnalyticsDatabase(HitProcessing hitProcessing, AnalyticsState analyticsState) {
        Intrinsics.checkNotNullParameter(hitProcessing, "processor");
        Intrinsics.checkNotNullParameter(analyticsState, "analyticsState");
        this.processor = hitProcessing;
        this.analyticsState = analyticsState;
        this.additionalData = MapsKt.emptyMap();
        DataQueue dataQueue = ServiceProvider.getInstance().getDataQueueService().getDataQueue("com.adobe.module.analytics");
        DataQueue dataQueue2 = ServiceProvider.getInstance().getDataQueueService().getDataQueue(AnalyticsConstants.REORDER_QUEUE_NAME);
        Intrinsics.checkNotNullExpressionValue(dataQueue, "mainDataQueue");
        this.mainQueue = dataQueue;
        Intrinsics.checkNotNullExpressionValue(dataQueue2, "reorderDataQueue");
        this.reorderQueue = dataQueue2;
        this.hitQueue = new PersistentHitQueue(dataQueue, hitProcessing);
        moveHitsFromReorderQueue();
    }

    private final void moveHitsFromReorderQueue() {
        int iCount = this.reorderQueue.count();
        if (iCount <= 0) {
            Log.trace("Analytics", CLASS_NAME, "moveHitsFromReorderQueue - No hits in reorder queue", new Object[0]);
            return;
        }
        Log.trace("Analytics", CLASS_NAME, "moveHitsFromReorderQueue - Moving queued hits " + iCount + " from reorder queue -> main queue", new Object[0]);
        List<DataEntity> listPeek = this.reorderQueue.peek(iCount);
        if (listPeek != null) {
            Iterator<T> it = listPeek.iterator();
            while (it.hasNext()) {
                this.mainQueue.add((DataEntity) it.next());
            }
        }
        this.reorderQueue.clear();
    }

    public final void queue$analytics_phoneRelease(String payload, long timestampSec, String eventIdentifier, boolean isBackdateHit) {
        Intrinsics.checkNotNullParameter(payload, AssuranceConstants.AssuranceEventKeys.PAYLOAD);
        Intrinsics.checkNotNullParameter(eventIdentifier, "eventIdentifier");
        Log.debug("Analytics", CLASS_NAME, "queueHit - " + payload + " isBackdateHit:" + isBackdateHit, new Object[0]);
        String data = new AnalyticsHit(payload, timestampSec, eventIdentifier).toDataEntity$analytics_phoneRelease().getData();
        if (data == null) {
            Log.debug("Analytics", CLASS_NAME, "queueHit - Dropping Analytics hit, failed to encode AnalyticsHit", new Object[0]);
            return;
        }
        DataEntity dataEntity = new DataEntity(data);
        if (isBackdateHit) {
            if (waitingForAdditionalData()) {
                Log.debug("Analytics", CLASS_NAME, "queueHit - Queueing backdated hit", new Object[0]);
                this.mainQueue.add(dataEntity);
            } else {
                Log.debug("Analytics", CLASS_NAME, "queueHit - Dropping backdate hit, as processing has begun for this current session", new Object[0]);
            }
        } else if (waitingForAdditionalData()) {
            Log.debug("Analytics", CLASS_NAME, "queueHit - Queueing hit in reorder queue as a previous hit is waiting for additional data", new Object[0]);
            this.reorderQueue.add(dataEntity);
        } else {
            Log.debug("Analytics", CLASS_NAME, "queueHit - Queueing hit in main queue", new Object[0]);
            this.mainQueue.add(dataEntity);
        }
        kick(false);
    }

    public final void kick(boolean ignoreBatchLimit) {
        Log.trace("Analytics", CLASS_NAME, "Kick - ignoreBatchLimit " + ignoreBatchLimit + '.', new Object[0]);
        if (!this.analyticsState.isAnalyticsConfigured()) {
            Log.trace("Analytics", CLASS_NAME, "Kick - Failed to kick database hits (Analytics is not configured).", new Object[0]);
            return;
        }
        if (!this.analyticsState.isOptIn()) {
            Log.trace("Analytics", CLASS_NAME, "Kick - Failed to kick database hits (Privacy status is not opted-in).", new Object[0]);
            return;
        }
        int iCount = this.mainQueue.count();
        if (!this.analyticsState.getIsOfflineTrackingEnabled() || iCount > this.analyticsState.getBatchLimit() || ignoreBatchLimit) {
            Log.trace("Analytics", CLASS_NAME, "Kick - Begin processing database hits", new Object[0]);
            this.hitQueue.beginProcessing();
        }
    }

    public final void reset() {
        this.hitQueue.suspend();
        this.mainQueue.clear();
        this.reorderQueue.clear();
        this.additionalData = MapsKt.emptyMap();
        this.waitingForLifecycle = false;
        this.waitingForReferrer = false;
    }

    public final void cancelWaitForAdditionalData(DataType dataType) {
        Intrinsics.checkNotNullParameter(dataType, "dataType");
        Log.debug("Analytics", CLASS_NAME, "cancelWaitForAdditionalData - " + dataType, new Object[0]);
        kickWithAdditionalData(dataType, null);
    }

    public final void waitForAdditionalData(DataType dataType) {
        Intrinsics.checkNotNullParameter(dataType, "dataType");
        Log.debug("Analytics", CLASS_NAME, "waitForAdditionalData - " + dataType, new Object[0]);
        int i = WhenMappings.$EnumSwitchMapping$0[dataType.ordinal()];
        if (i == 1) {
            this.waitingForReferrer = true;
        } else {
            if (i != 2) {
                return;
            }
            this.waitingForLifecycle = true;
        }
    }

    public final boolean isHitWaiting() {
        return this.reorderQueue.count() > 0;
    }

    public final void kickWithAdditionalData(DataType dataType, Map<String, ? extends Object> data) {
        DataEntity dataEntityPeek;
        Intrinsics.checkNotNullParameter(dataType, "dataType");
        if (waitingForAdditionalData()) {
            Log.debug("Analytics", CLASS_NAME, "KickWithAdditionalData - " + dataType + " - " + data, new Object[0]);
            int i = WhenMappings.$EnumSwitchMapping$0[dataType.ordinal()];
            if (i == 1) {
                this.waitingForReferrer = false;
            } else if (i == 2) {
                this.waitingForLifecycle = false;
            }
            if (data != null) {
                this.additionalData = MapsKt.plus(this.additionalData, data);
            }
            if (!waitingForAdditionalData()) {
                Log.debug("Analytics", CLASS_NAME, "KickWithAdditionalData - done waiting for additional data", new Object[0]);
                if (isHitWaiting() && (dataEntityPeek = this.reorderQueue.peek()) != null) {
                    this.mainQueue.add(appendAdditionalData(this.additionalData, dataEntityPeek));
                    this.reorderQueue.remove();
                }
                moveHitsFromReorderQueue();
                this.additionalData = MapsKt.emptyMap();
            }
            kick(false);
        }
    }

    private final DataEntity appendAdditionalData(Map<String, ? extends Object> additionalData, DataEntity dataEntity) {
        AnalyticsHit analyticsHitFrom$analytics_phoneRelease = AnalyticsHit.INSTANCE.from$analytics_phoneRelease(dataEntity);
        Intrinsics.checkNotNull(additionalData, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.String>");
        String strAppendContextData = ContextDataUtil.appendContextData(additionalData, analyticsHitFrom$analytics_phoneRelease.getPayload());
        Intrinsics.checkNotNullExpressionValue(strAppendContextData, AssuranceConstants.AssuranceEventKeys.PAYLOAD);
        return new DataEntity(new AnalyticsHit(strAppendContextData, analyticsHitFrom$analytics_phoneRelease.getTimestampSec(), analyticsHitFrom$analytics_phoneRelease.getEventIdentifier()).toDataEntity$analytics_phoneRelease().getData());
    }

    private final boolean waitingForAdditionalData() {
        return this.waitingForReferrer || this.waitingForLifecycle;
    }

    public final int getQueueSize$analytics_phoneRelease() {
        return this.mainQueue.count() + this.reorderQueue.count();
    }
}
