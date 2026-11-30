package com.disney.wdpro.virtualqueue.ui.select_queue.state;

import android.content.Context;
import com.disney.wdpro.facility.model.Facility;
import com.disney.wdpro.transportation.car_finder_ui.util.AESDecryptionHandler;
import com.disney.wdpro.virtualqueue.core.VirtualQueueConstants;
import com.disney.wdpro.virtualqueue.core.interfaces.SelectQueueActions;
import com.disney.wdpro.virtualqueue.core.manager.VirtualQueueAnalytics;
import com.disney.wdpro.virtualqueue.service.model.Queue;
import com.disney.wdpro.virtualqueue.themer.VirtualQueueThemer;
import com.disney.wdpro.virtualqueue.ui.common.FacilityUtils;
import com.disney.wdpro.virtualqueue.ui.common.PicassoUtils;
import com.disney.wdpro.virtualqueue.ui.select_queue.SelectQueueCardAdapter;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes28.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001BQ\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u0011\u0012\u0006\u0010\u0012\u001a\u00020\u0013¢\u0006\u0004\b\u0014\u0010\u0015J\t\u0010(\u001a\u00020\u0003HÆ\u0003J\t\u0010)\u001a\u00020\u0005HÆ\u0003J\t\u0010*\u001a\u00020\u0007HÆ\u0003J\u000b\u0010+\u001a\u0004\u0018\u00010\tHÆ\u0003J\t\u0010,\u001a\u00020\u000bHÆ\u0003J\t\u0010-\u001a\u00020\rHÆ\u0003J\t\u0010.\u001a\u00020\u000fHÆ\u0003J\t\u0010/\u001a\u00020\u0011HÆ\u0003J\t\u00100\u001a\u00020\u0013HÆ\u0003Je\u00101\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\u00112\b\b\u0002\u0010\u0012\u001a\u00020\u0013HÆ\u0001J\u0013\u00102\u001a\u0002032\b\u00104\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00105\u001a\u000206HÖ\u0001J\t\u00107\u001a\u000208HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0011\u0010\u000e\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R\u0011\u0010\u0010\u001a\u00020\u0011¢\u0006\b\n\u0000\u001a\u0004\b$\u0010%R\u0011\u0010\u0012\u001a\u00020\u0013¢\u0006\b\n\u0000\u001a\u0004\b&\u0010'¨\u00069"}, d2 = {"Lcom/disney/wdpro/virtualqueue/ui/select_queue/state/QueueStateContainer;", "", "holder", "Lcom/disney/wdpro/virtualqueue/ui/select_queue/SelectQueueCardAdapter$SelectQueueCardViewHolder;", VirtualQueueConstants.QUEUE_PARAM, "Lcom/disney/wdpro/virtualqueue/service/model/Queue;", "vqAnalytics", "Lcom/disney/wdpro/virtualqueue/core/manager/VirtualQueueAnalytics;", "facility", "Lcom/disney/wdpro/facility/model/Facility;", "vqThemer", "Lcom/disney/wdpro/virtualqueue/themer/VirtualQueueThemer;", "facilityUtils", "Lcom/disney/wdpro/virtualqueue/ui/common/FacilityUtils;", "picassoUtils", "Lcom/disney/wdpro/virtualqueue/ui/common/PicassoUtils;", "actions", "Lcom/disney/wdpro/virtualqueue/core/interfaces/SelectQueueActions;", "context", "Landroid/content/Context;", "<init>", "(Lcom/disney/wdpro/virtualqueue/ui/select_queue/SelectQueueCardAdapter$SelectQueueCardViewHolder;Lcom/disney/wdpro/virtualqueue/service/model/Queue;Lcom/disney/wdpro/virtualqueue/core/manager/VirtualQueueAnalytics;Lcom/disney/wdpro/facility/model/Facility;Lcom/disney/wdpro/virtualqueue/themer/VirtualQueueThemer;Lcom/disney/wdpro/virtualqueue/ui/common/FacilityUtils;Lcom/disney/wdpro/virtualqueue/ui/common/PicassoUtils;Lcom/disney/wdpro/virtualqueue/core/interfaces/SelectQueueActions;Landroid/content/Context;)V", "getHolder", "()Lcom/disney/wdpro/virtualqueue/ui/select_queue/SelectQueueCardAdapter$SelectQueueCardViewHolder;", "getQueue", "()Lcom/disney/wdpro/virtualqueue/service/model/Queue;", "getVqAnalytics", "()Lcom/disney/wdpro/virtualqueue/core/manager/VirtualQueueAnalytics;", "getFacility", "()Lcom/disney/wdpro/facility/model/Facility;", "getVqThemer", "()Lcom/disney/wdpro/virtualqueue/themer/VirtualQueueThemer;", "getFacilityUtils", "()Lcom/disney/wdpro/virtualqueue/ui/common/FacilityUtils;", "getPicassoUtils", "()Lcom/disney/wdpro/virtualqueue/ui/common/PicassoUtils;", "getActions", "()Lcom/disney/wdpro/virtualqueue/core/interfaces/SelectQueueActions;", "getContext", "()Landroid/content/Context;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "", "other", "hashCode", "", "toString", "", "virtual-queue-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class QueueStateContainer {
    public static final int $stable = 8;

    @NotNull
    private final SelectQueueActions actions;

    @NotNull
    private final Context context;

    @Nullable
    private final Facility facility;

    @NotNull
    private final FacilityUtils facilityUtils;

    @NotNull
    private final SelectQueueCardAdapter.SelectQueueCardViewHolder holder;

    @NotNull
    private final PicassoUtils picassoUtils;

    @NotNull
    private final Queue queue;

    @NotNull
    private final VirtualQueueAnalytics vqAnalytics;

    @NotNull
    private final VirtualQueueThemer vqThemer;

    public QueueStateContainer(@NotNull SelectQueueCardAdapter.SelectQueueCardViewHolder selectQueueCardViewHolder, @NotNull Queue queue, @NotNull VirtualQueueAnalytics virtualQueueAnalytics, @Nullable Facility facility, @NotNull VirtualQueueThemer virtualQueueThemer, @NotNull FacilityUtils facilityUtils, @NotNull PicassoUtils picassoUtils, @NotNull SelectQueueActions selectQueueActions, @NotNull Context context) {
        Intrinsics.checkNotNullParameter(selectQueueCardViewHolder, "holder");
        Intrinsics.checkNotNullParameter(queue, VirtualQueueConstants.QUEUE_PARAM);
        Intrinsics.checkNotNullParameter(virtualQueueAnalytics, "vqAnalytics");
        Intrinsics.checkNotNullParameter(virtualQueueThemer, "vqThemer");
        Intrinsics.checkNotNullParameter(facilityUtils, "facilityUtils");
        Intrinsics.checkNotNullParameter(picassoUtils, "picassoUtils");
        Intrinsics.checkNotNullParameter(selectQueueActions, "actions");
        Intrinsics.checkNotNullParameter(context, "context");
        this.holder = selectQueueCardViewHolder;
        this.queue = queue;
        this.vqAnalytics = virtualQueueAnalytics;
        this.facility = facility;
        this.vqThemer = virtualQueueThemer;
        this.facilityUtils = facilityUtils;
        this.picassoUtils = picassoUtils;
        this.actions = selectQueueActions;
        this.context = context;
    }

    public static /* synthetic */ QueueStateContainer copy$default(QueueStateContainer queueStateContainer, SelectQueueCardAdapter.SelectQueueCardViewHolder selectQueueCardViewHolder, Queue queue, VirtualQueueAnalytics virtualQueueAnalytics, Facility facility, VirtualQueueThemer virtualQueueThemer, FacilityUtils facilityUtils, PicassoUtils picassoUtils, SelectQueueActions selectQueueActions, Context context, int i, Object obj) {
        if ((i & 1) != 0) {
            selectQueueCardViewHolder = queueStateContainer.holder;
        }
        if ((i & 2) != 0) {
            queue = queueStateContainer.queue;
        }
        if ((i & 4) != 0) {
            virtualQueueAnalytics = queueStateContainer.vqAnalytics;
        }
        if ((i & 8) != 0) {
            facility = queueStateContainer.facility;
        }
        if ((i & 16) != 0) {
            virtualQueueThemer = queueStateContainer.vqThemer;
        }
        if ((i & 32) != 0) {
            facilityUtils = queueStateContainer.facilityUtils;
        }
        if ((i & 64) != 0) {
            picassoUtils = queueStateContainer.picassoUtils;
        }
        if ((i & AESDecryptionHandler.AUTHENTICATION_TAG_LENGTH) != 0) {
            selectQueueActions = queueStateContainer.actions;
        }
        if ((i & 256) != 0) {
            context = queueStateContainer.context;
        }
        SelectQueueActions selectQueueActions2 = selectQueueActions;
        Context context2 = context;
        FacilityUtils facilityUtils2 = facilityUtils;
        PicassoUtils picassoUtils2 = picassoUtils;
        VirtualQueueThemer virtualQueueThemer2 = virtualQueueThemer;
        VirtualQueueAnalytics virtualQueueAnalytics2 = virtualQueueAnalytics;
        return queueStateContainer.copy(selectQueueCardViewHolder, queue, virtualQueueAnalytics2, facility, virtualQueueThemer2, facilityUtils2, picassoUtils2, selectQueueActions2, context2);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final SelectQueueCardAdapter.SelectQueueCardViewHolder getHolder() {
        return this.holder;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Queue getQueue() {
        return this.queue;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final VirtualQueueAnalytics getVqAnalytics() {
        return this.vqAnalytics;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Facility getFacility() {
        return this.facility;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final VirtualQueueThemer getVqThemer() {
        return this.vqThemer;
    }

    @NotNull
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final FacilityUtils getFacilityUtils() {
        return this.facilityUtils;
    }

    @NotNull
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final PicassoUtils getPicassoUtils() {
        return this.picassoUtils;
    }

    @NotNull
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final SelectQueueActions getActions() {
        return this.actions;
    }

    @NotNull
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final Context getContext() {
        return this.context;
    }

    @NotNull
    public final QueueStateContainer copy(@NotNull SelectQueueCardAdapter.SelectQueueCardViewHolder holder, @NotNull Queue queue, @NotNull VirtualQueueAnalytics vqAnalytics, @Nullable Facility facility, @NotNull VirtualQueueThemer vqThemer, @NotNull FacilityUtils facilityUtils, @NotNull PicassoUtils picassoUtils, @NotNull SelectQueueActions actions, @NotNull Context context) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(queue, VirtualQueueConstants.QUEUE_PARAM);
        Intrinsics.checkNotNullParameter(vqAnalytics, "vqAnalytics");
        Intrinsics.checkNotNullParameter(vqThemer, "vqThemer");
        Intrinsics.checkNotNullParameter(facilityUtils, "facilityUtils");
        Intrinsics.checkNotNullParameter(picassoUtils, "picassoUtils");
        Intrinsics.checkNotNullParameter(actions, "actions");
        Intrinsics.checkNotNullParameter(context, "context");
        return new QueueStateContainer(holder, queue, vqAnalytics, facility, vqThemer, facilityUtils, picassoUtils, actions, context);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof QueueStateContainer)) {
            return false;
        }
        QueueStateContainer queueStateContainer = (QueueStateContainer) other;
        return Intrinsics.areEqual(this.holder, queueStateContainer.holder) && Intrinsics.areEqual(this.queue, queueStateContainer.queue) && Intrinsics.areEqual(this.vqAnalytics, queueStateContainer.vqAnalytics) && Intrinsics.areEqual(this.facility, queueStateContainer.facility) && Intrinsics.areEqual(this.vqThemer, queueStateContainer.vqThemer) && Intrinsics.areEqual(this.facilityUtils, queueStateContainer.facilityUtils) && Intrinsics.areEqual(this.picassoUtils, queueStateContainer.picassoUtils) && Intrinsics.areEqual(this.actions, queueStateContainer.actions) && Intrinsics.areEqual(this.context, queueStateContainer.context);
    }

    @NotNull
    public final SelectQueueActions getActions() {
        return this.actions;
    }

    @NotNull
    public final Context getContext() {
        return this.context;
    }

    @Nullable
    public final Facility getFacility() {
        return this.facility;
    }

    @NotNull
    public final FacilityUtils getFacilityUtils() {
        return this.facilityUtils;
    }

    @NotNull
    public final SelectQueueCardAdapter.SelectQueueCardViewHolder getHolder() {
        return this.holder;
    }

    @NotNull
    public final PicassoUtils getPicassoUtils() {
        return this.picassoUtils;
    }

    @NotNull
    public final Queue getQueue() {
        return this.queue;
    }

    @NotNull
    public final VirtualQueueAnalytics getVqAnalytics() {
        return this.vqAnalytics;
    }

    @NotNull
    public final VirtualQueueThemer getVqThemer() {
        return this.vqThemer;
    }

    public int hashCode() {
        int iHashCode = ((((this.holder.hashCode() * 31) + this.queue.hashCode()) * 31) + this.vqAnalytics.hashCode()) * 31;
        Facility facility = this.facility;
        return ((((((((((iHashCode + (facility == null ? 0 : facility.hashCode())) * 31) + this.vqThemer.hashCode()) * 31) + this.facilityUtils.hashCode()) * 31) + this.picassoUtils.hashCode()) * 31) + this.actions.hashCode()) * 31) + this.context.hashCode();
    }

    @NotNull
    public String toString() {
        return "QueueStateContainer(holder=" + this.holder + ", queue=" + this.queue + ", vqAnalytics=" + this.vqAnalytics + ", facility=" + this.facility + ", vqThemer=" + this.vqThemer + ", facilityUtils=" + this.facilityUtils + ", picassoUtils=" + this.picassoUtils + ", actions=" + this.actions + ", context=" + this.context + ")";
    }
}
