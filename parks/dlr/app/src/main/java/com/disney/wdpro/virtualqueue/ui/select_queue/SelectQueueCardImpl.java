package com.disney.wdpro.virtualqueue.ui.select_queue;

import com.disney.wdpro.virtualqueue.core.VirtualQueueConstants;
import com.disney.wdpro.virtualqueue.regions.VirtualQueueRegions;
import com.disney.wdpro.virtualqueue.service.model.Queue;
import com.disney.wdpro.virtualqueue.service.model.QueueDayPhase;
import com.disney.wdpro.virtualqueue.themer.VQStringType;
import com.disney.wdpro.virtualqueue.themer.VirtualQueueThemer;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes28.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016J \u0010\n\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016¨\u0006\r"}, d2 = {"Lcom/disney/wdpro/virtualqueue/ui/select_queue/SelectQueueCardImpl;", "Lcom/disney/wdpro/virtualqueue/ui/select_queue/SelectQueueCard;", "<init>", "()V", "getQueueStatusMessage", "", VirtualQueueConstants.QUEUE_PARAM, "Lcom/disney/wdpro/virtualqueue/service/model/Queue;", "vqThemer", "Lcom/disney/wdpro/virtualqueue/themer/VirtualQueueThemer;", "getGeoWarningMessage", "vqRegions", "Lcom/disney/wdpro/virtualqueue/regions/VirtualQueueRegions;", "virtual-queue-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSelectQueueCardImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SelectQueueCardImpl.kt\ncom/disney/wdpro/virtualqueue/ui/select_queue/SelectQueueCardImpl\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,50:1\n1#2:51\n*E\n"})
public final class SelectQueueCardImpl implements SelectQueueCard {
    public static final int $stable = 0;

    @Inject
    public SelectQueueCardImpl() {
    }

    @Override // com.disney.wdpro.virtualqueue.ui.select_queue.SelectQueueCard
    @NotNull
    public String getGeoWarningMessage(@NotNull VirtualQueueRegions vqRegions, @NotNull Queue queue, @NotNull VirtualQueueThemer vqThemer) {
        VirtualQueueThemer virtualQueueThemer;
        Intrinsics.checkNotNullParameter(vqRegions, "vqRegions");
        Intrinsics.checkNotNullParameter(queue, VirtualQueueConstants.QUEUE_PARAM);
        Intrinsics.checkNotNullParameter(vqThemer, "vqThemer");
        if (!vqRegions.getRegionsUnknown()) {
            vqRegions = null;
        }
        if (vqRegions != null) {
            virtualQueueThemer = vqThemer;
            String string$default = VirtualQueueThemer.getString$default(virtualQueueThemer, VQStringType.SelectQueueNoLocationDetail, queue.getContentId(), false, 4, null);
            if (string$default != null) {
                return string$default;
            }
        } else {
            virtualQueueThemer = vqThemer;
        }
        return VirtualQueueThemer.getString$default(virtualQueueThemer, VQStringType.SelectQueueNotInRegionDetail, queue.getContentId(), false, 4, null);
    }

    @Override // com.disney.wdpro.virtualqueue.ui.select_queue.SelectQueueCard
    @NotNull
    public String getQueueStatusMessage(@NotNull Queue queue, @NotNull VirtualQueueThemer vqThemer) {
        Intrinsics.checkNotNullParameter(queue, VirtualQueueConstants.QUEUE_PARAM);
        Intrinsics.checkNotNullParameter(vqThemer, "vqThemer");
        return (queue.getIsAcceptingJoins() || queue.getDayPhase() != QueueDayPhase.END_OF_DAY) ? VirtualQueueThemer.getString$default(vqThemer, VQStringType.SelectQueueQueueUnavailableMessage, queue.getContentId(), false, 4, null) : VirtualQueueThemer.getString$default(vqThemer, VQStringType.SelectQueueClosedForTheDay, queue.getContentId(), false, 4, null);
    }
}
