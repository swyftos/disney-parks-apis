package com.disney.wdpro.virtualqueue.ui.select_queue;

import android.content.Context;
import android.graphics.Typeface;
import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.text.style.AbsoluteSizeSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.facility.model.Facility;
import com.disney.wdpro.virtualqueue.R;
import com.disney.wdpro.virtualqueue.core.VirtualQueueConstants;
import com.disney.wdpro.virtualqueue.core.interfaces.QueueStateManagement;
import com.disney.wdpro.virtualqueue.core.interfaces.SelectQueueActions;
import com.disney.wdpro.virtualqueue.core.manager.VirtualQueueAnalytics;
import com.disney.wdpro.virtualqueue.databinding.VqSelectQueueItemBinding;
import com.disney.wdpro.virtualqueue.regions.VirtualQueueRegions;
import com.disney.wdpro.virtualqueue.service.model.Queue;
import com.disney.wdpro.virtualqueue.service.model.QueueDayPhase;
import com.disney.wdpro.virtualqueue.service.model.QueueGuestIdMode;
import com.disney.wdpro.virtualqueue.themer.VQIconType;
import com.disney.wdpro.virtualqueue.themer.VQImageUrlType;
import com.disney.wdpro.virtualqueue.themer.VQStringType;
import com.disney.wdpro.virtualqueue.themer.VirtualQueueThemer;
import com.disney.wdpro.virtualqueue.ui.common.AnimateRecyclerViewHolder;
import com.disney.wdpro.virtualqueue.ui.common.FacilityUtils;
import com.disney.wdpro.virtualqueue.ui.common.PicassoUtils;
import com.disney.wdpro.virtualqueue.ui.common.VQAlertType;
import com.disney.wdpro.virtualqueue.ui.select_queue.state.NonOperationalDayPhase;
import com.disney.wdpro.virtualqueue.ui.select_queue.state.QueueStateContainer;
import com.disney.wdpro.virtualqueue.ui.select_queue.state.SelectQueueStateContext;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import l4.h;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes30.dex */
@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0016\b\u0007\u0018\u0000 32\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u00044536BW\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u0012\u0006\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u001f\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001d\u001a\u00020\u001cH\u0002¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010#\u001a\u00020\u00022\u0006\u0010\"\u001a\u00020!H\u0016¢\u0006\u0004\b#\u0010$J\u001f\u0010'\u001a\u00020\u001e2\u0006\u0010%\u001a\u00020\u00022\u0006\u0010&\u001a\u00020\u0003H\u0016¢\u0006\u0004\b'\u0010(R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010)R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010*R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010+R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010,R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010-R\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010.R\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010/R\u0014\u0010\u0013\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u00100R\u0014\u0010\u0015\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u00101R\u0014\u0010\u0017\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u00102¨\u00067"}, d2 = {"Lcom/disney/wdpro/virtualqueue/ui/select_queue/SelectQueueCardAdapter;", "Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/virtualqueue/ui/select_queue/SelectQueueCardAdapter$SelectQueueCardViewHolder;", "Lcom/disney/wdpro/virtualqueue/ui/select_queue/SelectQueueCardAdapter$SelectQueueCardViewItem;", "Lcom/disney/wdpro/virtualqueue/core/interfaces/SelectQueueActions;", "actions", "Lcom/disney/wdpro/virtualqueue/themer/VirtualQueueThemer;", "vqThemer", "Lcom/disney/wdpro/virtualqueue/ui/common/PicassoUtils;", "picassoUtils", "Lcom/disney/wdpro/virtualqueue/ui/common/FacilityUtils;", "facilityUtils", "Lcom/disney/wdpro/virtualqueue/core/manager/VirtualQueueAnalytics;", "vqAnalytics", "Lcom/disney/wdpro/virtualqueue/regions/VirtualQueueRegions;", "vqRegions", "Landroid/content/Context;", "context", "Lcom/disney/wdpro/virtualqueue/ui/select_queue/state/SelectQueueStateContext;", "selectQueueStateContext", "Lcom/disney/wdpro/virtualqueue/ui/select_queue/SelectQueueCard;", "selectQueueCardImpl", "Lcom/disney/wdpro/virtualqueue/core/interfaces/QueueStateManagement;", "queueStateManagement", "<init>", "(Lcom/disney/wdpro/virtualqueue/core/interfaces/SelectQueueActions;Lcom/disney/wdpro/virtualqueue/themer/VirtualQueueThemer;Lcom/disney/wdpro/virtualqueue/ui/common/PicassoUtils;Lcom/disney/wdpro/virtualqueue/ui/common/FacilityUtils;Lcom/disney/wdpro/virtualqueue/core/manager/VirtualQueueAnalytics;Lcom/disney/wdpro/virtualqueue/regions/VirtualQueueRegions;Landroid/content/Context;Lcom/disney/wdpro/virtualqueue/ui/select_queue/state/SelectQueueStateContext;Lcom/disney/wdpro/virtualqueue/ui/select_queue/SelectQueueCard;Lcom/disney/wdpro/virtualqueue/core/interfaces/QueueStateManagement;)V", "Lcom/disney/wdpro/virtualqueue/databinding/VqSelectQueueItemBinding;", "binding", "", VirtualQueueConstants.CONTENT_ID, "", "showPausedStateContainer", "(Lcom/disney/wdpro/virtualqueue/databinding/VqSelectQueueItemBinding;Ljava/lang/String;)V", "Landroid/view/ViewGroup;", "parent", "onCreateViewHolder", "(Landroid/view/ViewGroup;)Lcom/disney/wdpro/virtualqueue/ui/select_queue/SelectQueueCardAdapter$SelectQueueCardViewHolder;", "holder", "item", "onBindViewHolder", "(Lcom/disney/wdpro/virtualqueue/ui/select_queue/SelectQueueCardAdapter$SelectQueueCardViewHolder;Lcom/disney/wdpro/virtualqueue/ui/select_queue/SelectQueueCardAdapter$SelectQueueCardViewItem;)V", "Lcom/disney/wdpro/virtualqueue/core/interfaces/SelectQueueActions;", "Lcom/disney/wdpro/virtualqueue/themer/VirtualQueueThemer;", "Lcom/disney/wdpro/virtualqueue/ui/common/PicassoUtils;", "Lcom/disney/wdpro/virtualqueue/ui/common/FacilityUtils;", "Lcom/disney/wdpro/virtualqueue/core/manager/VirtualQueueAnalytics;", "Lcom/disney/wdpro/virtualqueue/regions/VirtualQueueRegions;", "Landroid/content/Context;", "Lcom/disney/wdpro/virtualqueue/ui/select_queue/state/SelectQueueStateContext;", "Lcom/disney/wdpro/virtualqueue/ui/select_queue/SelectQueueCard;", "Lcom/disney/wdpro/virtualqueue/core/interfaces/QueueStateManagement;", "Companion", "SelectQueueCardViewItem", "SelectQueueCardViewHolder", "Factory", "virtual-queue-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSelectQueueCardAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SelectQueueCardAdapter.kt\ncom/disney/wdpro/virtualqueue/ui/select_queue/SelectQueueCardAdapter\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,533:1\n1#2:534\n*E\n"})
public final class SelectQueueCardAdapter implements com.disney.wdpro.commons.adapter.c<SelectQueueCardViewHolder, SelectQueueCardViewItem> {
    public static final int NO_GROUP_NUMBER_PROVIDED = -1;
    public static final int VIEW_TYPE = 13000;

    @NotNull
    private final SelectQueueActions actions;

    @NotNull
    private final Context context;

    @NotNull
    private final FacilityUtils facilityUtils;

    @NotNull
    private final PicassoUtils picassoUtils;

    @NotNull
    private final QueueStateManagement queueStateManagement;

    @NotNull
    private final SelectQueueCard selectQueueCardImpl;

    @NotNull
    private final SelectQueueStateContext selectQueueStateContext;

    @NotNull
    private final VirtualQueueAnalytics vqAnalytics;

    @NotNull
    private final VirtualQueueRegions vqRegions;

    @NotNull
    private final VirtualQueueThemer vqThemer;
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007JF\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0019R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001a"}, d2 = {"Lcom/disney/wdpro/virtualqueue/ui/select_queue/SelectQueueCardAdapter$Factory;", "", "selectQueueCardImpl", "Lcom/disney/wdpro/virtualqueue/ui/select_queue/SelectQueueCard;", "queueStateManagement", "Lcom/disney/wdpro/virtualqueue/core/interfaces/QueueStateManagement;", "<init>", "(Lcom/disney/wdpro/virtualqueue/ui/select_queue/SelectQueueCard;Lcom/disney/wdpro/virtualqueue/core/interfaces/QueueStateManagement;)V", "create", "Lcom/disney/wdpro/virtualqueue/ui/select_queue/SelectQueueCardAdapter;", "actions", "Lcom/disney/wdpro/virtualqueue/core/interfaces/SelectQueueActions;", "vqThemer", "Lcom/disney/wdpro/virtualqueue/themer/VirtualQueueThemer;", "picassoUtils", "Lcom/disney/wdpro/virtualqueue/ui/common/PicassoUtils;", "facilityUtils", "Lcom/disney/wdpro/virtualqueue/ui/common/FacilityUtils;", "vqAnalytics", "Lcom/disney/wdpro/virtualqueue/core/manager/VirtualQueueAnalytics;", "vqRegions", "Lcom/disney/wdpro/virtualqueue/regions/VirtualQueueRegions;", "context", "Landroid/content/Context;", "selectQueueStateContext", "Lcom/disney/wdpro/virtualqueue/ui/select_queue/state/SelectQueueStateContext;", "virtual-queue-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Factory {
        public static final int $stable = 0;

        @NotNull
        private final QueueStateManagement queueStateManagement;

        @NotNull
        private final SelectQueueCard selectQueueCardImpl;

        @Inject
        public Factory(@NotNull SelectQueueCard selectQueueCard, @NotNull QueueStateManagement queueStateManagement) {
            Intrinsics.checkNotNullParameter(selectQueueCard, "selectQueueCardImpl");
            Intrinsics.checkNotNullParameter(queueStateManagement, "queueStateManagement");
            this.selectQueueCardImpl = selectQueueCard;
            this.queueStateManagement = queueStateManagement;
        }

        @NotNull
        public final SelectQueueCardAdapter create(@NotNull SelectQueueActions actions, @NotNull VirtualQueueThemer vqThemer, @NotNull PicassoUtils picassoUtils, @NotNull FacilityUtils facilityUtils, @NotNull VirtualQueueAnalytics vqAnalytics, @NotNull VirtualQueueRegions vqRegions, @NotNull Context context, @NotNull SelectQueueStateContext selectQueueStateContext) {
            Intrinsics.checkNotNullParameter(actions, "actions");
            Intrinsics.checkNotNullParameter(vqThemer, "vqThemer");
            Intrinsics.checkNotNullParameter(picassoUtils, "picassoUtils");
            Intrinsics.checkNotNullParameter(facilityUtils, "facilityUtils");
            Intrinsics.checkNotNullParameter(vqAnalytics, "vqAnalytics");
            Intrinsics.checkNotNullParameter(vqRegions, "vqRegions");
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(selectQueueStateContext, "selectQueueStateContext");
            return new SelectQueueCardAdapter(actions, vqThemer, picassoUtils, facilityUtils, vqAnalytics, vqRegions, context, selectQueueStateContext, this.selectQueueCardImpl, this.queueStateManagement);
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/virtualqueue/ui/select_queue/SelectQueueCardAdapter$SelectQueueCardViewHolder;", "Lcom/disney/wdpro/virtualqueue/ui/common/AnimateRecyclerViewHolder;", "binding", "Lcom/disney/wdpro/virtualqueue/databinding/VqSelectQueueItemBinding;", "<init>", "(Lcom/disney/wdpro/virtualqueue/databinding/VqSelectQueueItemBinding;)V", "getBinding", "()Lcom/disney/wdpro/virtualqueue/databinding/VqSelectQueueItemBinding;", "virtual-queue-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class SelectQueueCardViewHolder extends AnimateRecyclerViewHolder {
        public static final int $stable = 8;

        @NotNull
        private final VqSelectQueueItemBinding binding;

        /* JADX WARN: Illegal instructions before constructor call */
        public SelectQueueCardViewHolder(@NotNull VqSelectQueueItemBinding vqSelectQueueItemBinding) {
            Intrinsics.checkNotNullParameter(vqSelectQueueItemBinding, "binding");
            LinearLayout root = vqSelectQueueItemBinding.getRoot();
            Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
            super(root);
            this.binding = vqSelectQueueItemBinding;
        }

        @NotNull
        public final VqSelectQueueItemBinding getBinding() {
            return this.binding;
        }
    }

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\t\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/virtualqueue/ui/select_queue/SelectQueueCardAdapter$SelectQueueCardViewItem;", "Lcom/disney/wdpro/commons/adapter/g;", "Lcom/disney/wdpro/virtualqueue/service/model/Queue;", VirtualQueueConstants.QUEUE_PARAM, "<init>", "(Lcom/disney/wdpro/virtualqueue/service/model/Queue;)V", "", "getViewType", "()I", "Lcom/disney/wdpro/virtualqueue/service/model/Queue;", "getQueue", "()Lcom/disney/wdpro/virtualqueue/service/model/Queue;", "virtual-queue-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class SelectQueueCardViewItem implements g {
        public static final int $stable = 8;

        @NotNull
        private final Queue queue;

        public SelectQueueCardViewItem(@NotNull Queue queue) {
            Intrinsics.checkNotNullParameter(queue, VirtualQueueConstants.QUEUE_PARAM);
            this.queue = queue;
        }

        @NotNull
        public final Queue getQueue() {
            return this.queue;
        }

        public int getViewType() {
            return 13000;
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[QueueGuestIdMode.values().length];
            try {
                iArr[QueueGuestIdMode.IDENTIFIED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public SelectQueueCardAdapter(@NotNull SelectQueueActions selectQueueActions, @NotNull VirtualQueueThemer virtualQueueThemer, @NotNull PicassoUtils picassoUtils, @NotNull FacilityUtils facilityUtils, @NotNull VirtualQueueAnalytics virtualQueueAnalytics, @NotNull VirtualQueueRegions virtualQueueRegions, @NotNull Context context, @NotNull SelectQueueStateContext selectQueueStateContext, @NotNull SelectQueueCard selectQueueCard, @NotNull QueueStateManagement queueStateManagement) {
        Intrinsics.checkNotNullParameter(selectQueueActions, "actions");
        Intrinsics.checkNotNullParameter(virtualQueueThemer, "vqThemer");
        Intrinsics.checkNotNullParameter(picassoUtils, "picassoUtils");
        Intrinsics.checkNotNullParameter(facilityUtils, "facilityUtils");
        Intrinsics.checkNotNullParameter(virtualQueueAnalytics, "vqAnalytics");
        Intrinsics.checkNotNullParameter(virtualQueueRegions, "vqRegions");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(selectQueueStateContext, "selectQueueStateContext");
        Intrinsics.checkNotNullParameter(selectQueueCard, "selectQueueCardImpl");
        Intrinsics.checkNotNullParameter(queueStateManagement, "queueStateManagement");
        this.actions = selectQueueActions;
        this.vqThemer = virtualQueueThemer;
        this.picassoUtils = picassoUtils;
        this.facilityUtils = facilityUtils;
        this.vqAnalytics = virtualQueueAnalytics;
        this.vqRegions = virtualQueueRegions;
        this.context = context;
        this.selectQueueStateContext = selectQueueStateContext;
        this.selectQueueCardImpl = selectQueueCard;
        this.queueStateManagement = queueStateManagement;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onBindViewHolder$lambda$5$0(SelectQueueCardAdapter selectQueueCardAdapter, Queue queue, String str, View view) {
        selectQueueCardAdapter.actions.showHyperlink(VirtualQueueThemer.getString$default(selectQueueCardAdapter.vqThemer, VQStringType.NonAttractionInfoLinkUrl, queue.getContentId(), false, 4, null), queue, str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onBindViewHolder$lambda$5$1(SelectQueueCardAdapter selectQueueCardAdapter, Queue queue, String str, View view) {
        selectQueueCardAdapter.actions.showHyperlink(VirtualQueueThemer.getString$default(selectQueueCardAdapter.vqThemer, VQStringType.NonAttractionInfoLinkUrl, queue.getContentId(), false, 4, null), queue, str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onBindViewHolder$lambda$6$1(Queue queue, SelectQueueCardAdapter selectQueueCardAdapter, String str, View view) {
        if (WhenMappings.$EnumSwitchMapping$0[queue.getGuestIdMode().ordinal()] != 1) {
            selectQueueCardAdapter.actions.showCreateParty(true, true, queue, str);
        } else if (queue.getIsPlanningPartyPreselectionEnabled()) {
            selectQueueCardAdapter.actions.showReviewDetails(queue, str);
        } else {
            selectQueueCardAdapter.actions.showCreateParty(false, true, queue, str);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onBindViewHolder$lambda$6$2(SelectQueueCardAdapter selectQueueCardAdapter, View view) {
        selectQueueCardAdapter.actions.showRequestEnableLocation();
    }

    private final void showPausedStateContainer(VqSelectQueueItemBinding binding, String contentId) {
        String string$default;
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        VirtualQueueThemer virtualQueueThemer = this.vqThemer;
        if ((this.vqRegions.getRegionsUnknown() ? virtualQueueThemer : null) == null || (string$default = VirtualQueueThemer.getString$default(virtualQueueThemer, VQStringType.SelectQueueEnableLocationDetail, contentId, false, 4, null)) == null) {
            string$default = VirtualQueueThemer.getString$default(virtualQueueThemer, VQStringType.SelectQueueNotInRegionDetail, contentId, false, 4, null);
        }
        objectRef.element = string$default;
        binding.pauseIcon.setText(VirtualQueueThemer.getPeptasiaIcon$default(this.vqThemer, VQIconType.SelectQueueEnableLocationIcon, null, 2, null));
        binding.pausedMessage.setText((CharSequence) objectRef.element);
        ConstraintLayout constraintLayout = binding.pausedStateContainer;
        constraintLayout.setContentDescription(VirtualQueueThemer.getString$default(this.vqThemer, VQStringType.SelectQueueImportantAccessibility, MapsKt.mapOf(TuplesKt.to(VirtualQueueConstants.ALERT_MESSAGE, binding.pausedMessage.getText().toString())), contentId, false, 8, null));
        constraintLayout.setVisibility(0);
    }

    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, g gVar, List list) {
        super.onBindViewHolder(g0Var, gVar, list);
    }

    @NotNull
    public SelectQueueCardViewHolder onCreateViewHolder(@NotNull ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        VqSelectQueueItemBinding vqSelectQueueItemBindingInflate = VqSelectQueueItemBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
        Intrinsics.checkNotNullExpressionValue(vqSelectQueueItemBindingInflate, "inflate(...)");
        return new SelectQueueCardViewHolder(vqSelectQueueItemBindingInflate);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public void onBindViewHolder(@NotNull SelectQueueCardViewHolder holder, @NotNull SelectQueueCardViewItem item) throws NoWhenBranchMatchedException {
        String listImageUrl;
        int i;
        int i2;
        int i3;
        int i4;
        String string$default;
        String string$default2;
        String string$default3;
        String string$default4;
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        final Queue queue = item.getQueue();
        String imageUrl = this.vqThemer.getImageUrl(VQImageUrlType.SelectQueueThumbUrl, queue.getContentId());
        Facility facility = this.facilityUtils.getFacility(queue.getExternalDefinitionId());
        if (facility == null || (listImageUrl = facility.getListImageUrl()) == null) {
            listImageUrl = "";
        }
        String str = listImageUrl;
        Spanned peptasiaIcon = this.vqThemer.getPeptasiaIcon(VQIconType.SelectQueueThumbIcon, queue.getContentId());
        if (!queue.getIsAcceptingJoins() && !queue.getIsAcceptingPartyCreation() && queue.getDayPhase() == QueueDayPhase.NON_OPERATIONAL) {
            NonOperationalDayPhase nonOperationalDayPhase = new NonOperationalDayPhase();
            nonOperationalDayPhase.setSelectQueueState(this.selectQueueStateContext);
            nonOperationalDayPhase.setupNonOperationLayout(new QueueStateContainer(holder, queue, this.vqAnalytics, facility, this.vqThemer, this.facilityUtils, this.picassoUtils, this.actions, this.context));
            return;
        }
        VqSelectQueueItemBinding binding = holder.getBinding();
        binding.queueName.setText(queue.getName());
        if (imageUrl.length() > 0) {
            PicassoUtils picassoUtils = this.picassoUtils;
            ImageView imageView = binding.queueImage;
            Intrinsics.checkNotNullExpressionValue(imageView, "queueImage");
            PicassoUtils.loadImage$default(picassoUtils, imageUrl, imageView, new PicassoUtils.CircleTransform(), binding.queueImagePlaceHolder, null, 16, null);
            binding.queueImage.setVisibility(0);
            binding.queueIcon.setVisibility(8);
            i = 8;
            i2 = 0;
        } else if (str.length() > 0) {
            PicassoUtils picassoUtils2 = this.picassoUtils;
            ImageView imageView2 = binding.queueImage;
            Intrinsics.checkNotNullExpressionValue(imageView2, "queueImage");
            i = 8;
            i2 = 0;
            PicassoUtils.loadImage$default(picassoUtils2, str, imageView2, new PicassoUtils.CircleTransform(), binding.queueImagePlaceHolder, null, 16, null);
            binding.queueImage.setVisibility(0);
            binding.queueIcon.setVisibility(8);
        } else {
            i = 8;
            i2 = 0;
            if (peptasiaIcon.length() > 0) {
                binding.queueIcon.setText(peptasiaIcon);
                binding.queueImage.setVisibility(8);
                binding.queueIcon.setVisibility(0);
            }
        }
        Unit unit = Unit.INSTANCE;
        final String string$default5 = VirtualQueueThemer.getString$default(this.vqThemer, VQStringType.NonAttractionPark, queue.getContentId(), false, 4, null);
        String string$default6 = VirtualQueueThemer.getString$default(this.vqThemer, VQStringType.NonAttractionLocatedAt, queue.getContentId(), false, 4, null);
        String string$default7 = VirtualQueueThemer.getString$default(this.vqThemer, VQStringType.NonAttractionSubpark, queue.getContentId(), false, 4, null);
        VqSelectQueueItemBinding binding2 = holder.getBinding();
        if (StringsKt.isBlank(string$default7)) {
            binding2.subParkContainter.setVisibility(i);
        } else {
            binding2.subParkContainter.setVisibility(i2);
            binding2.locatedAtText.setText(string$default6);
            binding2.queueSubPark.setText(string$default7);
        }
        String string$default8 = VirtualQueueThemer.getString$default(this.vqThemer, VQStringType.NonAttractionHeight, queue.getContentId(), false, 4, null);
        if (Intrinsics.areEqual(string$default8, VirtualQueueConstants.NO_HEIGHT)) {
            binding2.heightRestrictions.setVisibility(i);
        } else if (string$default8.length() > 0) {
            binding2.heightRestrictions.setText(string$default8);
        } else {
            binding2.heightRestrictions.setContentDescription(SelectQueueUtils.INSTANCE.setupHeightRestrictions(facility, queue, holder, this.vqThemer));
        }
        int currentArrivingGroupStart = queue.getCurrentArrivingGroupStart();
        int currentArrivingGroupEnd = queue.getCurrentArrivingGroupEnd();
        VqSelectQueueItemBinding binding3 = holder.getBinding();
        if (currentArrivingGroupStart != -1 && currentArrivingGroupEnd != -1 && queue.getDayPhase() == QueueDayPhase.IN_USE) {
            int i5 = (currentArrivingGroupStart == 0 && currentArrivingGroupEnd == 0) ? 1 : i2;
            int i6 = (i5 != 0 || currentArrivingGroupStart == currentArrivingGroupEnd) ? i2 : 1;
            boolean showDowntimeAlert = queue.getShowDowntimeAlert();
            if (i5 != 0 || showDowntimeAlert || i6 != 0) {
                string$default3 = VirtualQueueThemer.getString$default(this.vqThemer, VQStringType.SelectQueueAdmittingGroups, queue.getContentId(), false, 4, null);
            } else {
                string$default3 = VirtualQueueThemer.getString$default(this.vqThemer, VQStringType.SelectQueueAdmittingGroup, queue.getContentId(), false, 4, null);
            }
            binding3.nowBoardingLabel.setText(string$default3);
            if (showDowntimeAlert) {
                string$default4 = VirtualQueueThemer.getString$default(this.vqThemer, VQStringType.SelectQueueDowntimeBoarding, queue.getContentId(), false, 4, null);
            } else if (i5 != 0) {
                string$default4 = VirtualQueueThemer.getString$default(this.vqThemer, VQStringType.SelectQueueAdmittingGroupBlank, queue.getContentId(), false, 4, null);
            } else if (i6 != 0) {
                string$default4 = VirtualQueueThemer.getString$default(this.vqThemer, VQStringType.SelectQueueAdmittingGroupRange, MapsKt.mapOf(new Pair[]{TuplesKt.to("number1", queue.getCurrentArrivingGroupStartDisplayName()), TuplesKt.to("number2", queue.getCurrentArrivingGroupEndDisplayName())}), queue.getContentId(), false, 8, null);
            } else {
                string$default4 = VirtualQueueThemer.getString$default(this.vqThemer, VQStringType.SelectQueueAdmittingGroupSingle, MapsKt.mapOf(TuplesKt.to("number1", queue.getCurrentArrivingGroupStartDisplayName())), queue.getContentId(), false, 8, null);
            }
            binding3.nowBoarding.setText(string$default4);
            binding3.nowBoardingLabel.setVisibility(i2);
            binding3.nowBoarding.setVisibility(i2);
            binding3.nowBoardingContainter.setVisibility(i2);
        } else {
            binding3.nowBoardingLabel.setVisibility(i);
            binding3.nowBoarding.setVisibility(i);
        }
        int waitTimeMin = queue.getWaitTimeMin();
        int waitTimeMax = queue.getWaitTimeMax();
        VqSelectQueueItemBinding binding4 = holder.getBinding();
        if (waitTimeMin != 0 && waitTimeMax != 0 && queue.getIsAcceptingJoins()) {
            binding4.estimatedWaitContainter.setVisibility(i2);
            binding4.estimatedWaitLabel.setVisibility(i2);
            binding4.estimatedWait.setVisibility(i2);
            binding4.estimatedWaitLabel.setText(VirtualQueueThemer.getString$default(this.vqThemer, VQStringType.SelectQueueProjectedWait, queue.getContentId(), false, 4, null));
            if (waitTimeMin == waitTimeMax) {
                string$default2 = VirtualQueueThemer.getString$default(this.vqThemer, VQStringType.SelectQueueProjectedWaitSingle, MapsKt.mapOf(TuplesKt.to("time", String.valueOf(waitTimeMin))), queue.getContentId(), false, 8, null);
            } else {
                string$default2 = VirtualQueueThemer.getString$default(this.vqThemer, VQStringType.SelectQueueProjectedWaitRange, MapsKt.mapOf(new Pair[]{TuplesKt.to("minTime", String.valueOf(waitTimeMin)), TuplesKt.to("maxTime", String.valueOf(waitTimeMax))}), queue.getContentId(), false, 8, null);
            }
            binding4.estimatedWait.setText(string$default2);
        } else {
            binding4.estimatedWaitLabel.setVisibility(i);
            binding4.estimatedWait.setVisibility(i);
        }
        final String externalDefinitionId = queue.getExternalDefinitionId();
        VqSelectQueueItemBinding binding5 = holder.getBinding();
        if (!StringsKt.isBlank(queue.getNextScheduledOpenTime()) && !queue.getIsAcceptingJoins()) {
            String displayableTime = this.facilityUtils.formatDisplayableTime(queue.getNextScheduledOpenTime());
            String string$default9 = VirtualQueueThemer.getString$default(this.vqThemer, VQStringType.SelectQueueNextQueueOpens, queue.getContentId(), false, 4, null);
            binding5.nextQueueOpenContainter.setVisibility(i2);
            binding5.nextQueueOpenTimeLabel.setText(string$default9);
            binding5.nextQueueOpenTime.setText(displayableTime);
            this.vqAnalytics.trackSelectQueuesAlerts(queue, externalDefinitionId, displayableTime, VQAlertType.PAUSED);
        } else {
            binding5.nextQueueOpenContainter.setVisibility(i);
        }
        VqSelectQueueItemBinding binding6 = holder.getBinding();
        String string$default10 = VirtualQueueThemer.getString$default(this.vqThemer, VQStringType.NonAttractionInfoLinkText, queue.getContentId(), false, 4, null);
        Spanned peptasiaIcon$default = VirtualQueueThemer.getPeptasiaIcon$default(this.vqThemer, VQIconType.CommonChevronIcon, null, 2, null);
        Typeface typefaceH = h.h(this.context, R.font.peptasia);
        Typeface typefaceH2 = h.h(this.context, R.font.twdc_font_heavy);
        if (typefaceH != null && typefaceH2 != null) {
            i3 = 1;
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            spannableStringBuilder.append(string$default10, new com.disney.wdpro.support.ftue.b(typefaceH2), 33).append((CharSequence) VirtualQueueConstants.SPACE).append(peptasiaIcon$default, new com.disney.wdpro.support.ftue.b(typefaceH), 33);
            spannableStringBuilder.setSpan(new AbsoluteSizeSpan(this.context.getResources().getDimensionPixelSize(R.dimen.vq_peptasia_11)), spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 34);
            binding6.hyperlink.setText(spannableStringBuilder);
        } else {
            i3 = 1;
            binding6.hyperlink.setText(string$default10);
        }
        if (StringsKt.isBlank(string$default10)) {
            binding6.hyperlink.setVisibility(i);
        }
        if (!queue.getIsAcceptingJoins() && !queue.getIsAcceptingPartyCreation()) {
            binding6.joinButton.setVisibility(i);
            binding6.shareLocationButton.setVisibility(i);
            if (!StringsKt.isBlank(string$default10)) {
                binding6.hyperlink.setVisibility(i2);
                binding6.hyperlink.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.virtualqueue.ui.select_queue.c
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        SelectQueueCardAdapter.onBindViewHolder$lambda$5$1(this.a, queue, string$default5, view);
                    }
                });
            }
            if (this.queueStateManagement.isQueueOnPause(queue)) {
                binding6.pauseIcon.setText(this.vqThemer.getPeptasiaIcon(VQIconType.SelectQueueUnavailableIcon, queue.getContentId()));
                String queueStatusMessage = this.selectQueueCardImpl.getQueueStatusMessage(queue, this.vqThemer);
                binding6.pausedMessage.setText(queueStatusMessage);
                binding6.pausedStateContainer.setContentDescription(VirtualQueueThemer.getString$default(this.vqThemer, VQStringType.SelectQueueImportantAccessibility, MapsKt.mapOf(TuplesKt.to(VirtualQueueConstants.ALERT_MESSAGE, binding6.pausedMessage.getText().toString())), queue.getContentId(), false, 8, null));
                binding6.pausedStateContainer.setVisibility(i2);
                this.vqAnalytics.trackSelectQueuesAlerts(queue, externalDefinitionId, queueStatusMessage, VQAlertType.PAUSED);
            } else {
                binding6.pausedStateContainer.setVisibility(i);
            }
            if (queue.getDayPhase() != QueueDayPhase.END_OF_DAY) {
                if (!queue.getRequiredCurrentGeoRegionIds().isEmpty() && CollectionsKt.intersect(queue.getRequiredCurrentGeoRegionIds(), CollectionsKt.toSet(this.vqRegions.getRegions())).isEmpty()) {
                    if (this.vqRegions.isLocationEnabled() && this.vqRegions.isLocationPermissionGranted()) {
                        binding6.shareLocationButton.setVisibility(i);
                        binding6.pauseIcon.setText(VirtualQueueThemer.getPeptasiaIcon$default(this.vqThemer, VQIconType.SelectQueueNotInRegionIcon, null, 2, null));
                        if (this.vqRegions.getRegionsUnknown()) {
                            string$default = VirtualQueueThemer.getString$default(this.vqThemer, VQStringType.SelectQueueNoLocationDetail, queue.getContentId(), false, 4, null);
                        } else {
                            string$default = VirtualQueueThemer.getString$default(this.vqThemer, VQStringType.SelectQueueNotInRegionDetail, queue.getContentId(), false, 4, null);
                        }
                        binding6.pausedMessage.setText(string$default);
                        binding6.pausedStateContainer.setContentDescription(VirtualQueueThemer.getString$default(this.vqThemer, VQStringType.SelectQueueImportantAccessibility, MapsKt.mapOf(TuplesKt.to(VirtualQueueConstants.ALERT_MESSAGE, binding6.pausedMessage.getText().toString())), queue.getContentId(), false, 8, null));
                        binding6.pausedStateContainer.setVisibility(i2);
                    } else {
                        binding6.shareLocationButton.setVisibility(i2);
                        binding6.shareLocationButton.setText(VirtualQueueThemer.getString$default(this.vqThemer, VQStringType.SelectQueueEnableLocationCta, queue.getContentId(), false, 4, null));
                        binding6.pauseIcon.setText(VirtualQueueThemer.getPeptasiaIcon$default(this.vqThemer, VQIconType.SelectQueueEnableLocationIcon, null, 2, null));
                        String string$default11 = VirtualQueueThemer.getString$default(this.vqThemer, VQStringType.SelectQueueEnableLocationDetail, queue.getContentId(), false, 4, null);
                        binding6.pausedMessage.setText(string$default11);
                        binding6.pausedStateContainer.setContentDescription(VirtualQueueThemer.getString$default(this.vqThemer, VQStringType.SelectQueueImportantAccessibility, MapsKt.mapOf(TuplesKt.to(VirtualQueueConstants.ALERT_MESSAGE, binding6.pausedMessage.getText().toString())), queue.getContentId(), false, 8, null));
                        binding6.pausedStateContainer.setVisibility(i2);
                        this.vqAnalytics.trackSelectQueuesAlerts(queue, externalDefinitionId, string$default11, VQAlertType.SHARELOCATION);
                        i4 = i2;
                    }
                } else {
                    binding6.shareLocationButton.setVisibility(i);
                }
            } else {
                binding6.shareLocationButton.setVisibility(i);
                binding6.pauseIcon.setText(this.vqThemer.getPeptasiaIcon(VQIconType.SelectQueueUnavailableIcon, queue.getContentId()));
                String queueStatusMessage2 = this.selectQueueCardImpl.getQueueStatusMessage(queue, this.vqThemer);
                binding6.pausedMessage.setText(queueStatusMessage2);
                binding6.pausedStateContainer.setContentDescription(VirtualQueueThemer.getString$default(this.vqThemer, VQStringType.SelectQueueImportantAccessibility, MapsKt.mapOf(TuplesKt.to(VirtualQueueConstants.ALERT_MESSAGE, binding6.pausedMessage.getText().toString())), queue.getContentId(), false, 8, null));
                binding6.pausedStateContainer.setVisibility(i2);
                this.vqAnalytics.trackSelectQueuesAlerts(queue, externalDefinitionId, queueStatusMessage2, VQAlertType.PAUSED);
            }
            i4 = i3;
        } else {
            if (queue.getIsAcceptingJoins()) {
                String string$default12 = VirtualQueueThemer.getString$default(this.vqThemer, VQStringType.SelectQueueJoinCta, queue.getContentId(), false, 4, null);
                binding6.joinButton.setText(string$default12);
                binding6.joinButton.setContentDescription(string$default12 + VirtualQueueConstants.SPACE + queue.getName());
            } else {
                String string$default13 = VirtualQueueThemer.getString$default(this.vqThemer, VQStringType.SelectQueuePartyCreationCta, queue.getContentId(), false, 4, null);
                binding6.joinButton.setText(string$default13);
                binding6.joinButton.setContentDescription(string$default13 + VirtualQueueConstants.SPACE + queue.getName());
            }
            binding6.joinButton.setVisibility(i2);
            binding6.pausedStateContainer.setVisibility(i);
            if (!StringsKt.isBlank(string$default10)) {
                binding6.hyperlink.setVisibility(i2);
                binding6.hyperlink.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.virtualqueue.ui.select_queue.b
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        SelectQueueCardAdapter.onBindViewHolder$lambda$5$0(this.a, queue, string$default5, view);
                    }
                });
            }
            if (queue.getRequiredCurrentGeoRegionIds().isEmpty() || !CollectionsKt.intersect(queue.getRequiredCurrentGeoRegionIds(), CollectionsKt.toSet(this.vqRegions.getRegions())).isEmpty()) {
                binding6.joinButton.setVisibility(i2);
                binding6.shareLocationButton.setVisibility(i);
            } else if (this.vqRegions.isLocationEnabled() && this.vqRegions.isLocationPermissionGranted()) {
                binding6.joinButton.setVisibility(i);
                binding6.shareLocationButton.setVisibility(i);
                binding6.pauseIcon.setText(VirtualQueueThemer.getPeptasiaIcon$default(this.vqThemer, VQIconType.SelectQueueNotInRegionIcon, null, 2, null));
                String geoWarningMessage = this.selectQueueCardImpl.getGeoWarningMessage(this.vqRegions, queue, this.vqThemer);
                binding6.pausedMessage.setText(geoWarningMessage);
                binding6.pausedStateContainer.setContentDescription(VirtualQueueThemer.getString$default(this.vqThemer, VQStringType.SelectQueueImportantAccessibility, MapsKt.mapOf(TuplesKt.to(VirtualQueueConstants.ALERT_MESSAGE, binding6.pausedMessage.getText().toString())), queue.getContentId(), false, 8, null));
                binding6.pausedStateContainer.setVisibility(i2);
                this.vqAnalytics.trackSelectQueuesAlerts(queue, externalDefinitionId, geoWarningMessage, VQAlertType.NOTINLOCATION);
            } else {
                binding6.joinButton.setVisibility(i);
                binding6.shareLocationButton.setVisibility(i2);
                binding6.shareLocationButton.setText(VirtualQueueThemer.getString$default(this.vqThemer, VQStringType.SelectQueueEnableLocationCta, null, false, 6, null));
                binding6.pauseIcon.setText(VirtualQueueThemer.getPeptasiaIcon$default(this.vqThemer, VQIconType.SelectQueueEnableLocationIcon, null, 2, null));
                String string$default14 = VirtualQueueThemer.getString$default(this.vqThemer, VQStringType.SelectQueueEnableLocationDetail, null, false, 6, null);
                binding6.pausedMessage.setText(string$default14);
                binding6.pausedStateContainer.setContentDescription(VirtualQueueThemer.getString$default(this.vqThemer, VQStringType.SelectQueueImportantAccessibility, MapsKt.mapOf(TuplesKt.to(VirtualQueueConstants.ALERT_MESSAGE, binding6.pausedMessage.getText().toString())), queue.getContentId(), false, 8, null));
                binding6.pausedStateContainer.setVisibility(i2);
                this.vqAnalytics.trackSelectQueuesAlerts(queue, externalDefinitionId, string$default14, VQAlertType.SHARELOCATION);
                i4 = i2;
            }
            i4 = i3;
        }
        VqSelectQueueItemBinding binding7 = holder.getBinding();
        if (i4 == 0) {
            binding7.howToEnter.setVisibility(i);
            Button button = binding7.shareLocationButton;
            button.setVisibility(i2);
            button.setText(VirtualQueueThemer.getString$default(this.vqThemer, VQStringType.SelectQueueEnableLocationCta, null, false, 6, null));
            showPausedStateContainer(binding7, queue.getContentId());
        } else if (!StringsKt.isBlank(queue.getHowToEnterMessage())) {
            String string$default15 = VirtualQueueThemer.getString$default(this.vqThemer, VQStringType.SelectQueueHowToEnterTitle, queue.getContentId(), false, 4, null);
            binding7.howToEnter.setVisibility(i2);
            binding7.howToEnterTitle.setText(string$default15);
            binding7.howToEnterDetail.setText(queue.getHowToEnterMessage());
            binding7.howToEnter.setContentDescription(string$default15 + VirtualQueueConstants.SPACE + queue.getHowToEnterMessage());
        } else {
            binding7.howToEnter.setVisibility(i);
        }
        binding7.joinButton.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.virtualqueue.ui.select_queue.d
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SelectQueueCardAdapter.onBindViewHolder$lambda$6$1(queue, this, externalDefinitionId, view);
            }
        });
        binding7.shareLocationButton.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.virtualqueue.ui.select_queue.e
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SelectQueueCardAdapter.onBindViewHolder$lambda$6$2(this.a, view);
            }
        });
    }
}
