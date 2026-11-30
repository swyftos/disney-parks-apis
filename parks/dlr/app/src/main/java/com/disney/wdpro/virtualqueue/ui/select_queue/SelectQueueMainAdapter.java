package com.disney.wdpro.virtualqueue.ui.select_queue;

import android.content.Context;
import android.view.ViewGroup;
import androidx.collection.m1;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.r;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.support.sticky_header.l;
import com.disney.wdpro.virtualqueue.core.VirtualQueueConstants;
import com.disney.wdpro.virtualqueue.core.interfaces.SelectHubActions;
import com.disney.wdpro.virtualqueue.core.interfaces.SelectQueueActions;
import com.disney.wdpro.virtualqueue.core.manager.VirtualQueueAnalytics;
import com.disney.wdpro.virtualqueue.couchbase.dto.model.CategoryData;
import com.disney.wdpro.virtualqueue.regions.VirtualQueueRegions;
import com.disney.wdpro.virtualqueue.service.model.Hub;
import com.disney.wdpro.virtualqueue.service.model.Queue;
import com.disney.wdpro.virtualqueue.themer.VQStringType;
import com.disney.wdpro.virtualqueue.themer.VirtualQueueThemer;
import com.disney.wdpro.virtualqueue.ui.common.AnimateRecyclerViewHolder;
import com.disney.wdpro.virtualqueue.ui.common.FacilityUtils;
import com.disney.wdpro.virtualqueue.ui.common.PicassoUtils;
import com.disney.wdpro.virtualqueue.ui.common.VirtualQueueSecretTapAdapter;
import com.disney.wdpro.virtualqueue.ui.select_queue.state.SelectQueueStateContext;
import com.disney.wdpro.virtualqueue.ui.sticky_headers.ViewTypeStickyHeaderDelegateAdapter;
import com.google.common.collect.n1;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes28.dex */
@Metadata(d1 = {"\u0000Ø\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u001e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\b\u0012\u0004\u0012\u00020\u00040\u0003:\u0002klB_\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\u0006\u0010\u0012\u001a\u00020\u0011\u0012\u0006\u0010\u0014\u001a\u00020\u0013\u0012\u0006\u0010\u0016\u001a\u00020\u0015\u0012\u0006\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b\u0019\u0010\u001aJ\u0019\u0010\u001e\u001a\u0004\u0018\u00010\u001d2\u0006\u0010\u001c\u001a\u00020\u001bH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010\"\u001a\u00020!2\u0006\u0010 \u001a\u00020\u001dH\u0002¢\u0006\u0004\b\"\u0010#J\u0017\u0010&\u001a\u00020%2\u0006\u0010$\u001a\u00020!H\u0002¢\u0006\u0004\b&\u0010'J_\u00103\u001a\u00020%2\u0010\b\u0002\u0010*\u001a\n\u0012\u0004\u0012\u00020)\u0018\u00010(2\u0010\b\u0002\u0010,\u001a\n\u0012\u0004\u0012\u00020)\u0018\u00010+2\f\u0010.\u001a\b\u0012\u0004\u0012\u00020-0(2\f\u00100\u001a\b\u0012\u0004\u0012\u00020/0(2\b\u00102\u001a\u0004\u0018\u0001012\u0006\u0010$\u001a\u00020!¢\u0006\u0004\b3\u00104J\u0017\u00106\u001a\u00020%2\b\b\u0002\u00105\u001a\u00020!¢\u0006\u0004\b6\u0010'J\u001f\u0010:\u001a\u00020\u00022\u0006\u00108\u001a\u0002072\u0006\u00109\u001a\u00020\u001bH\u0016¢\u0006\u0004\b:\u0010;J\u001f\u0010>\u001a\u00020%2\u0006\u0010<\u001a\u00020\u00022\u0006\u0010=\u001a\u00020\u001bH\u0016¢\u0006\u0004\b>\u0010?J\u001f\u0010A\u001a\u00020%2\u0006\u0010@\u001a\u00020\u00042\u0006\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\bA\u0010BJ\u001f\u0010C\u001a\u00020%2\u0006\u0010@\u001a\u00020\u00042\u0006\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\bC\u0010BJ\u000f\u0010D\u001a\u00020\u001bH\u0016¢\u0006\u0004\bD\u0010EJ\u000f\u0010F\u001a\u00020\u001bH\u0016¢\u0006\u0004\bF\u0010EJ\u0017\u0010G\u001a\u00020\u001b2\u0006\u0010=\u001a\u00020\u001bH\u0016¢\u0006\u0004\bG\u0010HJ\u0017\u0010I\u001a\u00020\u001b2\u0006\u0010=\u001a\u00020\u001bH\u0016¢\u0006\u0004\bI\u0010HJ\u0017\u0010J\u001a\u00020!2\u0006\u0010=\u001a\u00020\u001bH\u0016¢\u0006\u0004\bJ\u0010KR\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010LR\u0016\u0010\b\u001a\u0004\u0018\u00010\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010MR\u0016\u0010\n\u001a\u0004\u0018\u00010\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010NR\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010OR\u0014\u0010\u000e\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010PR\u0014\u0010\u0010\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010QR\u0014\u0010\u0012\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010RR\u0014\u0010\u0014\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010SR\u001c\u0010T\u001a\b\u0012\u0004\u0012\u00020\u001d0+8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bT\u0010UR\u0014\u0010W\u001a\u00020V8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bW\u0010XR\u001a\u0010[\u001a\b\u0012\u0004\u0012\u00020Z0Y8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b[\u0010\\R\u0014\u0010^\u001a\u00020]8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b^\u0010_R\u0016\u0010a\u001a\u00020`8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\ba\u0010bR\u0014\u0010d\u001a\u00020c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bd\u0010eR\u0014\u0010g\u001a\u00020f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bg\u0010hR\u001c\u0010j\u001a\b\u0012\u0004\u0012\u00020i0+8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bj\u0010U¨\u0006m"}, d2 = {"Lcom/disney/wdpro/virtualqueue/ui/select_queue/SelectQueueMainAdapter;", "Landroidx/recyclerview/widget/RecyclerView$h;", "Lcom/disney/wdpro/virtualqueue/ui/common/AnimateRecyclerViewHolder;", "Lcom/disney/wdpro/support/sticky_header/l;", "Landroidx/recyclerview/widget/RecyclerView$g0;", "Landroidx/fragment/app/Fragment;", "fragment", "Lcom/disney/wdpro/virtualqueue/core/interfaces/SelectQueueActions;", "queueActions", "Lcom/disney/wdpro/virtualqueue/core/interfaces/SelectHubActions;", "hubActions", "Lcom/disney/wdpro/virtualqueue/themer/VirtualQueueThemer;", "vqThemer", "Lcom/disney/wdpro/virtualqueue/ui/common/PicassoUtils;", "picassoUtils", "Lcom/disney/wdpro/virtualqueue/ui/common/FacilityUtils;", "facilityUtils", "Lcom/disney/wdpro/virtualqueue/core/manager/VirtualQueueAnalytics;", "vqAnalytics", "Lcom/disney/wdpro/virtualqueue/regions/VirtualQueueRegions;", "vqRegions", "Lcom/disney/wdpro/virtualqueue/ui/common/VirtualQueueSecretTapAdapter$Factory;", "secretTapAdapterFactory", "Lcom/disney/wdpro/virtualqueue/ui/select_queue/SelectQueueCardAdapter$Factory;", "selectQueueCardAdapterFactory", "<init>", "(Landroidx/fragment/app/Fragment;Lcom/disney/wdpro/virtualqueue/core/interfaces/SelectQueueActions;Lcom/disney/wdpro/virtualqueue/core/interfaces/SelectHubActions;Lcom/disney/wdpro/virtualqueue/themer/VirtualQueueThemer;Lcom/disney/wdpro/virtualqueue/ui/common/PicassoUtils;Lcom/disney/wdpro/virtualqueue/ui/common/FacilityUtils;Lcom/disney/wdpro/virtualqueue/core/manager/VirtualQueueAnalytics;Lcom/disney/wdpro/virtualqueue/regions/VirtualQueueRegions;Lcom/disney/wdpro/virtualqueue/ui/common/VirtualQueueSecretTapAdapter$Factory;Lcom/disney/wdpro/virtualqueue/ui/select_queue/SelectQueueCardAdapter$Factory;)V", "", "viewType", "Lcom/disney/wdpro/commons/adapter/g;", "getStickyHeaderItem", "(I)Lcom/disney/wdpro/commons/adapter/g;", "item", "", "isStickyHeader", "(Lcom/disney/wdpro/commons/adapter/g;)Z", "showCastAssistanceIcon", "", "updateList", "(Z)V", "", "Lcom/disney/wdpro/virtualqueue/couchbase/dto/model/CategoryData;", "categories", "", "hubCategories", "Lcom/disney/wdpro/virtualqueue/service/model/Queue;", "queues", "Lcom/disney/wdpro/virtualqueue/service/model/Hub;", "hubs", "", "selectedHubContentId", "setCategories", "(Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/lang/String;Z)V", "genericError", "setEmptyParkView", "Landroid/view/ViewGroup;", "parent", "type", "onCreateViewHolder", "(Landroid/view/ViewGroup;I)Lcom/disney/wdpro/virtualqueue/ui/common/AnimateRecyclerViewHolder;", "holder", "position", "onBindViewHolder", "(Lcom/disney/wdpro/virtualqueue/ui/common/AnimateRecyclerViewHolder;I)V", "viewHolder", "onBindStickyHeaderViewHolder", "(Landroidx/recyclerview/widget/RecyclerView$g0;I)V", "onBindHeaderViewHolder", "getItemCount", "()I", "getNextHeaderOffset", "getItemViewType", "(I)I", "getHeaderType", "isHeader", "(I)Z", "Landroidx/fragment/app/Fragment;", "Lcom/disney/wdpro/virtualqueue/core/interfaces/SelectQueueActions;", "Lcom/disney/wdpro/virtualqueue/core/interfaces/SelectHubActions;", "Lcom/disney/wdpro/virtualqueue/themer/VirtualQueueThemer;", "Lcom/disney/wdpro/virtualqueue/ui/common/PicassoUtils;", "Lcom/disney/wdpro/virtualqueue/ui/common/FacilityUtils;", "Lcom/disney/wdpro/virtualqueue/core/manager/VirtualQueueAnalytics;", "Lcom/disney/wdpro/virtualqueue/regions/VirtualQueueRegions;", "items", "Ljava/util/List;", "Lcom/disney/wdpro/virtualqueue/ui/select_queue/state/SelectQueueStateContext;", "selectQueueStateContent", "Lcom/disney/wdpro/virtualqueue/ui/select_queue/state/SelectQueueStateContext;", "Landroidx/collection/m1;", "", "delegateAdapters", "Landroidx/collection/m1;", "Lcom/disney/wdpro/virtualqueue/ui/select_queue/SelectQueueEmptyAdapter$SelectQueueEmptyViewItem;", "emptyViewItem", "Lcom/disney/wdpro/virtualqueue/ui/select_queue/SelectQueueEmptyAdapter$SelectQueueEmptyViewItem;", "Lcom/disney/wdpro/virtualqueue/ui/select_queue/SelectHubQueueEmptyAdapter$SelectHubQueueEmptyViewItem;", "emptyHubQueueItem", "Lcom/disney/wdpro/virtualqueue/ui/select_queue/SelectHubQueueEmptyAdapter$SelectHubQueueEmptyViewItem;", "Lcom/disney/wdpro/virtualqueue/ui/select_queue/SelectQueueDisclaimerAdapter$SelectQueueDisclaimerViewItem;", "disclaimerViewItem", "Lcom/disney/wdpro/virtualqueue/ui/select_queue/SelectQueueDisclaimerAdapter$SelectQueueDisclaimerViewItem;", "Lcom/disney/wdpro/virtualqueue/ui/common/VirtualQueueSecretTapAdapter$VirtualQueueSecretTapViewItem;", "virtualQueueSecretTapViewItem", "Lcom/disney/wdpro/virtualqueue/ui/common/VirtualQueueSecretTapAdapter$VirtualQueueSecretTapViewItem;", "Lcom/disney/wdpro/virtualqueue/ui/select_queue/SelectQueueMainAdapter$Bucket;", "categoryBuckets", "Bucket", "Factory", "virtual-queue-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSelectQueueMainAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SelectQueueMainAdapter.kt\ncom/disney/wdpro/virtualqueue/ui/select_queue/SelectQueueMainAdapter\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,298:1\n1011#2,2:299\n774#2:301\n865#2,2:302\n774#2:304\n865#2,2:305\n774#2:307\n865#2,2:308\n1869#2,2:311\n1869#2:313\n1869#2,2:314\n1870#2:316\n1#3:310\n*S KotlinDebug\n*F\n+ 1 SelectQueueMainAdapter.kt\ncom/disney/wdpro/virtualqueue/ui/select_queue/SelectQueueMainAdapter\n*L\n122#1:299,2\n124#1:301\n124#1:302,2\n138#1:304\n138#1:305,2\n139#1:307\n139#1:308,2\n158#1:311,2\n266#1:313\n268#1:314,2\n266#1:316\n*E\n"})
public final class SelectQueueMainAdapter extends RecyclerView.h<AnimateRecyclerViewHolder> implements l<RecyclerView.g0> {
    public static final int $stable = 8;

    @NotNull
    private List<Bucket> categoryBuckets;

    @NotNull
    private final m1<Object> delegateAdapters;

    @NotNull
    private final SelectQueueDisclaimerAdapter.SelectQueueDisclaimerViewItem disclaimerViewItem;

    @NotNull
    private SelectHubQueueEmptyAdapter.SelectHubQueueEmptyViewItem emptyHubQueueItem;

    @NotNull
    private final SelectQueueEmptyAdapter.SelectQueueEmptyViewItem emptyViewItem;

    @NotNull
    private final FacilityUtils facilityUtils;

    @NotNull
    private final Fragment fragment;

    @Nullable
    private final SelectHubActions hubActions;

    @NotNull
    private List<g> items;

    @NotNull
    private final PicassoUtils picassoUtils;

    @Nullable
    private final SelectQueueActions queueActions;

    @NotNull
    private final SelectQueueStateContext selectQueueStateContent;

    @NotNull
    private final VirtualQueueSecretTapAdapter.VirtualQueueSecretTapViewItem virtualQueueSecretTapViewItem;

    @NotNull
    private final VirtualQueueAnalytics vqAnalytics;

    @NotNull
    private final VirtualQueueRegions vqRegions;

    @NotNull
    private final VirtualQueueThemer vqThemer;

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R(\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0011\u001a\u00020\u00108\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/virtualqueue/ui/select_queue/SelectQueueMainAdapter$Bucket;", "", "Lcom/disney/wdpro/virtualqueue/couchbase/dto/model/CategoryData;", "category", "", "i", "<init>", "(Lcom/disney/wdpro/virtualqueue/couchbase/dto/model/CategoryData;I)V", "", "Lcom/disney/wdpro/commons/adapter/g;", "items", "Ljava/util/List;", "getItems", "()Ljava/util/List;", "setItems", "(Ljava/util/List;)V", "Lcom/disney/wdpro/virtualqueue/ui/select_queue/SelectQueueCategoryHeaderAdapter$SelectQueueCategoryHeaderViewItem;", "headerItem", "Lcom/disney/wdpro/virtualqueue/ui/select_queue/SelectQueueCategoryHeaderAdapter$SelectQueueCategoryHeaderViewItem;", "getHeaderItem", "()Lcom/disney/wdpro/virtualqueue/ui/select_queue/SelectQueueCategoryHeaderAdapter$SelectQueueCategoryHeaderViewItem;", "virtual-queue-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final class Bucket {

        @NotNull
        private final SelectQueueCategoryHeaderAdapter.SelectQueueCategoryHeaderViewItem headerItem;

        @NotNull
        private List<g> items;

        public Bucket(@NotNull CategoryData categoryData, int i) {
            Intrinsics.checkNotNullParameter(categoryData, "category");
            this.items = new ArrayList();
            int i2 = i + VirtualQueueConstants.SELECT_QUEUE_CATEGORY_VIEW_TYPE;
            String title = categoryData.getTitle();
            this.headerItem = new SelectQueueCategoryHeaderAdapter.SelectQueueCategoryHeaderViewItem(i2, title == null ? "" : title);
        }

        @NotNull
        public final SelectQueueCategoryHeaderAdapter.SelectQueueCategoryHeaderViewItem getHeaderItem() {
            return this.headerItem;
        }

        @NotNull
        public final List<g> getItems() {
            return this.items;
        }

        public final void setItems(@NotNull List<g> list) {
            Intrinsics.checkNotNullParameter(list, "<set-?>");
            this.items = list;
        }
    }

    @Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007JN\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0019R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001a"}, d2 = {"Lcom/disney/wdpro/virtualqueue/ui/select_queue/SelectQueueMainAdapter$Factory;", "", "secretTapAdapterFactory", "Lcom/disney/wdpro/virtualqueue/ui/common/VirtualQueueSecretTapAdapter$Factory;", "selectQueueCardAdapterFactory", "Lcom/disney/wdpro/virtualqueue/ui/select_queue/SelectQueueCardAdapter$Factory;", "<init>", "(Lcom/disney/wdpro/virtualqueue/ui/common/VirtualQueueSecretTapAdapter$Factory;Lcom/disney/wdpro/virtualqueue/ui/select_queue/SelectQueueCardAdapter$Factory;)V", "create", "Lcom/disney/wdpro/virtualqueue/ui/select_queue/SelectQueueMainAdapter;", "fragment", "Landroidx/fragment/app/Fragment;", "queueActions", "Lcom/disney/wdpro/virtualqueue/core/interfaces/SelectQueueActions;", "hubActions", "Lcom/disney/wdpro/virtualqueue/core/interfaces/SelectHubActions;", "vqThemer", "Lcom/disney/wdpro/virtualqueue/themer/VirtualQueueThemer;", "picassoUtils", "Lcom/disney/wdpro/virtualqueue/ui/common/PicassoUtils;", "facilityUtils", "Lcom/disney/wdpro/virtualqueue/ui/common/FacilityUtils;", "vqAnalytics", "Lcom/disney/wdpro/virtualqueue/core/manager/VirtualQueueAnalytics;", "vqRegions", "Lcom/disney/wdpro/virtualqueue/regions/VirtualQueueRegions;", "virtual-queue-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Factory {
        public static final int $stable = 8;

        @NotNull
        private final VirtualQueueSecretTapAdapter.Factory secretTapAdapterFactory;

        @NotNull
        private final SelectQueueCardAdapter.Factory selectQueueCardAdapterFactory;

        @Inject
        public Factory(@NotNull VirtualQueueSecretTapAdapter.Factory factory, @NotNull SelectQueueCardAdapter.Factory factory2) {
            Intrinsics.checkNotNullParameter(factory, "secretTapAdapterFactory");
            Intrinsics.checkNotNullParameter(factory2, "selectQueueCardAdapterFactory");
            this.secretTapAdapterFactory = factory;
            this.selectQueueCardAdapterFactory = factory2;
        }

        public static /* synthetic */ SelectQueueMainAdapter create$default(Factory factory, Fragment fragment, SelectQueueActions selectQueueActions, SelectHubActions selectHubActions, VirtualQueueThemer virtualQueueThemer, PicassoUtils picassoUtils, FacilityUtils facilityUtils, VirtualQueueAnalytics virtualQueueAnalytics, VirtualQueueRegions virtualQueueRegions, int i, Object obj) {
            if ((i & 2) != 0) {
                selectQueueActions = null;
            }
            if ((i & 4) != 0) {
                selectHubActions = null;
            }
            return factory.create(fragment, selectQueueActions, selectHubActions, virtualQueueThemer, picassoUtils, facilityUtils, virtualQueueAnalytics, virtualQueueRegions);
        }

        @NotNull
        public final SelectQueueMainAdapter create(@NotNull Fragment fragment, @Nullable SelectQueueActions queueActions, @Nullable SelectHubActions hubActions, @NotNull VirtualQueueThemer vqThemer, @NotNull PicassoUtils picassoUtils, @NotNull FacilityUtils facilityUtils, @NotNull VirtualQueueAnalytics vqAnalytics, @NotNull VirtualQueueRegions vqRegions) {
            Intrinsics.checkNotNullParameter(fragment, "fragment");
            Intrinsics.checkNotNullParameter(vqThemer, "vqThemer");
            Intrinsics.checkNotNullParameter(picassoUtils, "picassoUtils");
            Intrinsics.checkNotNullParameter(facilityUtils, "facilityUtils");
            Intrinsics.checkNotNullParameter(vqAnalytics, "vqAnalytics");
            Intrinsics.checkNotNullParameter(vqRegions, "vqRegions");
            return new SelectQueueMainAdapter(fragment, queueActions, hubActions, vqThemer, picassoUtils, facilityUtils, vqAnalytics, vqRegions, this.secretTapAdapterFactory, this.selectQueueCardAdapterFactory);
        }
    }

    public SelectQueueMainAdapter(@NotNull Fragment fragment, @Nullable SelectQueueActions selectQueueActions, @Nullable SelectHubActions selectHubActions, @NotNull VirtualQueueThemer virtualQueueThemer, @NotNull PicassoUtils picassoUtils, @NotNull FacilityUtils facilityUtils, @NotNull VirtualQueueAnalytics virtualQueueAnalytics, @NotNull VirtualQueueRegions virtualQueueRegions, @NotNull VirtualQueueSecretTapAdapter.Factory factory, @NotNull SelectQueueCardAdapter.Factory factory2) {
        VirtualQueueThemer virtualQueueThemer2;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(virtualQueueThemer, "vqThemer");
        Intrinsics.checkNotNullParameter(picassoUtils, "picassoUtils");
        Intrinsics.checkNotNullParameter(facilityUtils, "facilityUtils");
        Intrinsics.checkNotNullParameter(virtualQueueAnalytics, "vqAnalytics");
        Intrinsics.checkNotNullParameter(virtualQueueRegions, "vqRegions");
        Intrinsics.checkNotNullParameter(factory, "secretTapAdapterFactory");
        Intrinsics.checkNotNullParameter(factory2, "selectQueueCardAdapterFactory");
        this.fragment = fragment;
        this.queueActions = selectQueueActions;
        this.hubActions = selectHubActions;
        this.vqThemer = virtualQueueThemer;
        this.picassoUtils = picassoUtils;
        this.facilityUtils = facilityUtils;
        this.vqAnalytics = virtualQueueAnalytics;
        this.vqRegions = virtualQueueRegions;
        ArrayList arrayListI = n1.i();
        Intrinsics.checkNotNullExpressionValue(arrayListI, "newArrayList(...)");
        this.items = arrayListI;
        SelectQueueStateContext selectQueueStateContext = new SelectQueueStateContext();
        this.selectQueueStateContent = selectQueueStateContext;
        m1<Object> m1Var = new m1<>(0, 1, (DefaultConstructorMarker) null);
        this.delegateAdapters = m1Var;
        Context contextRequireContext = fragment.requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        SelectQueueEmptyAdapter.SelectQueueEmptyViewItem selectQueueEmptyViewItem = new SelectQueueEmptyAdapter.SelectQueueEmptyViewItem(contextRequireContext);
        this.emptyViewItem = selectQueueEmptyViewItem;
        Context contextRequireContext2 = fragment.requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext2, "requireContext(...)");
        this.emptyHubQueueItem = new SelectHubQueueEmptyAdapter.SelectHubQueueEmptyViewItem(contextRequireContext2, "");
        Context contextRequireContext3 = fragment.requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext3, "requireContext(...)");
        SelectQueueDisclaimerAdapter.SelectQueueDisclaimerViewItem selectQueueDisclaimerViewItem = new SelectQueueDisclaimerAdapter.SelectQueueDisclaimerViewItem(contextRequireContext3);
        this.disclaimerViewItem = selectQueueDisclaimerViewItem;
        VirtualQueueSecretTapAdapter.VirtualQueueSecretTapViewItem virtualQueueSecretTapViewItem = new VirtualQueueSecretTapAdapter.VirtualQueueSecretTapViewItem();
        this.virtualQueueSecretTapViewItem = virtualQueueSecretTapViewItem;
        ArrayList arrayListI2 = n1.i();
        Intrinsics.checkNotNullExpressionValue(arrayListI2, "newArrayList(...)");
        this.categoryBuckets = arrayListI2;
        m1Var.k(selectQueueEmptyViewItem.getViewType(), new SelectQueueEmptyAdapter(virtualQueueThemer));
        m1Var.k(this.emptyHubQueueItem.getViewType(), new SelectHubQueueEmptyAdapter());
        m1Var.k(virtualQueueSecretTapViewItem.getViewType(), factory.create(fragment));
        if (selectQueueActions != null) {
            r rVarRequireActivity = fragment.requireActivity();
            Intrinsics.checkNotNullExpressionValue(rVarRequireActivity, "requireActivity(...)");
            m1Var.k(13000, factory2.create(selectQueueActions, virtualQueueThemer, picassoUtils, facilityUtils, virtualQueueAnalytics, virtualQueueRegions, rVarRequireActivity, selectQueueStateContext));
        }
        if (selectHubActions != null) {
            r rVarRequireActivity2 = fragment.requireActivity();
            Intrinsics.checkNotNullExpressionValue(rVarRequireActivity2, "requireActivity(...)");
            virtualQueueThemer2 = virtualQueueThemer;
            m1Var.k(13004, new SelectHubCardAdapter(selectHubActions, virtualQueueThemer2, virtualQueueAnalytics, picassoUtils, facilityUtils, rVarRequireActivity2));
        } else {
            virtualQueueThemer2 = virtualQueueThemer;
        }
        m1Var.k(selectQueueDisclaimerViewItem.getViewType(), new SelectQueueDisclaimerAdapter(virtualQueueThemer2));
    }

    private final g getStickyHeaderItem(int viewType) {
        for (Bucket bucket : this.categoryBuckets) {
            if (viewType == bucket.getHeaderItem().getViewType()) {
                return bucket.getHeaderItem();
            }
        }
        return null;
    }

    private final boolean isStickyHeader(g item) {
        Iterator<Bucket> it = this.categoryBuckets.iterator();
        while (it.hasNext()) {
            if (Intrinsics.areEqual(item, it.next().getHeaderItem())) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void setCategories$default(SelectQueueMainAdapter selectQueueMainAdapter, List list, List list2, List list3, List list4, String str, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            list = null;
        }
        if ((i & 2) != 0) {
            list2 = null;
        }
        selectQueueMainAdapter.setCategories(list, list2, list3, list4, str, z);
    }

    public static /* synthetic */ void setEmptyParkView$default(SelectQueueMainAdapter selectQueueMainAdapter, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        selectQueueMainAdapter.setEmptyParkView(z);
    }

    private final void updateList(boolean showCastAssistanceIcon) {
        for (Bucket bucket : this.categoryBuckets) {
            this.items.add(bucket.getHeaderItem());
            Iterator<T> it = bucket.getItems().iterator();
            while (it.hasNext()) {
                this.items.add((g) it.next());
            }
        }
        if (!StringsKt.isBlank(VirtualQueueThemer.getString$default(this.vqThemer, VQStringType.HowToVisitDisclaimer, null, false, 6, null))) {
            List<g> list = this.items;
            Context contextRequireContext = this.fragment.requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
            list.add(new SelectQueueDisclaimerAdapter.SelectQueueDisclaimerViewItem(contextRequireContext));
        }
        if (showCastAssistanceIcon) {
            this.items.add(this.virtualQueueSecretTapViewItem);
        }
    }

    public int getHeaderType(int position) {
        g gVar = this.items.get(position);
        if (isStickyHeader(gVar)) {
            return gVar.getViewType();
        }
        return -1;
    }

    public int getItemCount() {
        return this.items.size();
    }

    public int getItemViewType(int position) {
        return this.items.get(position).getViewType();
    }

    public int getNextHeaderOffset() {
        return getNextHeaderOffset();
    }

    public boolean isHeader(int position) {
        return isStickyHeader(this.items.get(position));
    }

    public void onBindHeaderViewHolder(@NotNull RecyclerView.g0 viewHolder, int viewType) {
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        g stickyHeaderItem = getStickyHeaderItem(viewType);
        if (stickyHeaderItem != null) {
            Object objE = this.delegateAdapters.e(stickyHeaderItem.getViewType());
            Intrinsics.checkNotNull(objE, "null cannot be cast to non-null type com.disney.wdpro.virtualqueue.ui.sticky_headers.ViewTypeStickyHeaderDelegateAdapter<androidx.recyclerview.widget.RecyclerView.ViewHolder, com.disney.wdpro.commons.adapter.RecyclerViewType>");
            ((ViewTypeStickyHeaderDelegateAdapter) objE).onBindViewHolder(viewHolder, stickyHeaderItem);
        }
    }

    public void onBindStickyHeaderViewHolder(@NotNull RecyclerView.g0 viewHolder, int viewType) {
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        g stickyHeaderItem = getStickyHeaderItem(viewType);
        if (stickyHeaderItem != null) {
            Object objE = this.delegateAdapters.e(stickyHeaderItem.getViewType());
            Intrinsics.checkNotNull(objE, "null cannot be cast to non-null type com.disney.wdpro.virtualqueue.ui.sticky_headers.ViewTypeStickyHeaderDelegateAdapter<androidx.recyclerview.widget.RecyclerView.ViewHolder, com.disney.wdpro.commons.adapter.RecyclerViewType>");
            ((ViewTypeStickyHeaderDelegateAdapter) objE).onBindStickyHeaderViewHolder(viewHolder, stickyHeaderItem);
        }
    }

    public final void setCategories(@Nullable List<CategoryData> categories, @Nullable List<CategoryData> hubCategories, @NotNull List<Queue> queues, @NotNull List<Hub> hubs, @Nullable String selectedHubContentId, boolean showCastAssistanceIcon) {
        String str;
        Bucket bucket;
        List<g> items;
        List<g> items2;
        Intrinsics.checkNotNullParameter(queues, "queues");
        Intrinsics.checkNotNullParameter(hubs, "hubs");
        this.items.clear();
        this.categoryBuckets.clear();
        if (selectedHubContentId == null || !queues.isEmpty()) {
            str = selectedHubContentId;
        } else {
            str = selectedHubContentId;
            String string$default = VirtualQueueThemer.getString$default(this.vqThemer, VQStringType.HubNoQueuesDetail, str, false, 4, null);
            Context contextRequireContext = this.fragment.requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
            SelectHubQueueEmptyAdapter.SelectHubQueueEmptyViewItem selectHubQueueEmptyViewItem = new SelectHubQueueEmptyAdapter.SelectHubQueueEmptyViewItem(contextRequireContext, string$default);
            this.emptyHubQueueItem = selectHubQueueEmptyViewItem;
            this.items.add(selectHubQueueEmptyViewItem);
        }
        if (queues.isEmpty() && hubs.isEmpty() && str == null) {
            this.items.add(this.emptyViewItem);
        } else {
            int i = 0;
            if (hubCategories != null) {
                if (hubCategories.size() > 1) {
                    CollectionsKt.sortWith(hubCategories, new Comparator() { // from class: com.disney.wdpro.virtualqueue.ui.select_queue.SelectQueueMainAdapter$setCategories$lambda$1$$inlined$sortBy$1
                        /* JADX WARN: Multi-variable type inference failed */
                        @Override // java.util.Comparator
                        public final int compare(T t, T t2) {
                            return ComparisonsKt.compareValues(((CategoryData) t).getTitle(), ((CategoryData) t2).getTitle());
                        }
                    });
                }
                int i2 = 0;
                for (CategoryData categoryData : hubCategories) {
                    int i3 = i2 + 1;
                    ArrayList arrayList = new ArrayList();
                    for (Object obj : hubs) {
                        if (Intrinsics.areEqual(((Hub) obj).getCategoryContentId(), categoryData.getCategoryContentId())) {
                            arrayList.add(obj);
                        }
                    }
                    if (!arrayList.isEmpty()) {
                        this.delegateAdapters.k(i2 + VirtualQueueConstants.SELECT_QUEUE_CATEGORY_VIEW_TYPE, new SelectQueueCategoryHeaderAdapter());
                        Bucket bucket2 = new Bucket(categoryData, i2);
                        Iterator it = CollectionsKt.sortedWith(arrayList, new Comparator() { // from class: com.disney.wdpro.virtualqueue.ui.select_queue.SelectQueueMainAdapter$setCategories$lambda$1$$inlined$compareBy$1
                            /* JADX WARN: Multi-variable type inference failed */
                            @Override // java.util.Comparator
                            public final int compare(T t, T t2) {
                                return ComparisonsKt.compareValues(((Hub) t).getName(), ((Hub) t2).getName());
                            }
                        }).iterator();
                        while (it.hasNext()) {
                            bucket2.getItems().add(new SelectHubCardAdapter.SelectHubCardViewItem((Hub) it.next()));
                        }
                        this.categoryBuckets.add(bucket2);
                    }
                    i2 = i3;
                }
            }
            if (categories != null) {
                for (CategoryData categoryData2 : categories) {
                    int i4 = i + 1;
                    ArrayList arrayList2 = new ArrayList();
                    for (Object obj2 : queues) {
                        if (Intrinsics.areEqual(((Queue) obj2).getCategoryContentId(), categoryData2.getCategoryContentId())) {
                            arrayList2.add(obj2);
                        }
                    }
                    ArrayList arrayList3 = new ArrayList();
                    for (Object obj3 : hubs) {
                        if (Intrinsics.areEqual(((Hub) obj3).getCategoryContentId(), categoryData2.getCategoryContentId())) {
                            arrayList3.add(obj3);
                        }
                    }
                    if (arrayList3.isEmpty() && arrayList2.isEmpty()) {
                        bucket = null;
                    } else {
                        this.delegateAdapters.k(i + VirtualQueueConstants.SELECT_QUEUE_CATEGORY_VIEW_TYPE, new SelectQueueCategoryHeaderAdapter());
                        bucket = new Bucket(categoryData2, i);
                    }
                    if (!arrayList3.isEmpty()) {
                        for (Hub hub : CollectionsKt.sortedWith(arrayList3, new Comparator() { // from class: com.disney.wdpro.virtualqueue.ui.select_queue.SelectQueueMainAdapter$setCategories$lambda$2$$inlined$compareBy$1
                            /* JADX WARN: Multi-variable type inference failed */
                            @Override // java.util.Comparator
                            public final int compare(T t, T t2) {
                                return ComparisonsKt.compareValues(((Hub) t).getName(), ((Hub) t2).getName());
                            }
                        })) {
                            if (bucket != null && (items2 = bucket.getItems()) != null) {
                                items2.add(new SelectHubCardAdapter.SelectHubCardViewItem(hub));
                            }
                        }
                    }
                    if (!arrayList2.isEmpty()) {
                        for (Queue queue : CollectionsKt.sortedWith(arrayList2, new Comparator() { // from class: com.disney.wdpro.virtualqueue.ui.select_queue.SelectQueueMainAdapter$setCategories$lambda$2$$inlined$compareBy$2
                            /* JADX WARN: Multi-variable type inference failed */
                            @Override // java.util.Comparator
                            public final int compare(T t, T t2) {
                                return ComparisonsKt.compareValues(((Queue) t).getName(), ((Queue) t2).getName());
                            }
                        })) {
                            if (bucket != null && (items = bucket.getItems()) != null) {
                                items.add(new SelectQueueCardAdapter.SelectQueueCardViewItem(queue));
                            }
                        }
                    }
                    if (bucket != null) {
                        this.categoryBuckets.add(bucket);
                    }
                    i = i4;
                }
            } else {
                Iterator<T> it2 = queues.iterator();
                while (it2.hasNext()) {
                    this.items.add(new SelectQueueCardAdapter.SelectQueueCardViewItem((Queue) it2.next()));
                }
            }
            if (!this.categoryBuckets.isEmpty() || !hubs.isEmpty()) {
                updateList(showCastAssistanceIcon);
            } else if (this.items.size() == 0) {
                this.items.add(this.emptyViewItem);
            }
        }
        notifyDataSetChanged();
    }

    public final void setEmptyParkView(boolean genericError) {
        List<g> list = this.items;
        list.clear();
        list.add(this.emptyViewItem);
        if (!genericError) {
            list = null;
        }
        if (list != null) {
            list.add(this.virtualQueueSecretTapViewItem);
        }
        notifyDataSetChanged();
    }

    public void onBindViewHolder(@NotNull AnimateRecyclerViewHolder holder, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        g gVar = this.items.get(position);
        holder.setAnimate(true);
        Object objE = this.delegateAdapters.e(gVar.getViewType());
        Intrinsics.checkNotNull(objE, "null cannot be cast to non-null type com.disney.wdpro.commons.adapter.DelegateAdapter<com.disney.wdpro.virtualqueue.ui.common.AnimateRecyclerViewHolder, com.disney.wdpro.commons.adapter.RecyclerViewType>");
        ((com.disney.wdpro.commons.adapter.c) objE).onBindViewHolder(holder, gVar);
    }

    @NotNull
    public AnimateRecyclerViewHolder onCreateViewHolder(@NotNull ViewGroup parent, int type) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Object objE = this.delegateAdapters.e(type);
        Intrinsics.checkNotNull(objE, "null cannot be cast to non-null type com.disney.wdpro.commons.adapter.DelegateAdapter<com.disney.wdpro.virtualqueue.ui.common.AnimateRecyclerViewHolder, com.disney.wdpro.commons.adapter.RecyclerViewType>");
        RecyclerView.g0 g0VarOnCreateViewHolder = ((com.disney.wdpro.commons.adapter.c) objE).onCreateViewHolder(parent);
        Intrinsics.checkNotNullExpressionValue(g0VarOnCreateViewHolder, "onCreateViewHolder(...)");
        return (AnimateRecyclerViewHolder) g0VarOnCreateViewHolder;
    }

    public /* synthetic */ SelectQueueMainAdapter(Fragment fragment, SelectQueueActions selectQueueActions, SelectHubActions selectHubActions, VirtualQueueThemer virtualQueueThemer, PicassoUtils picassoUtils, FacilityUtils facilityUtils, VirtualQueueAnalytics virtualQueueAnalytics, VirtualQueueRegions virtualQueueRegions, VirtualQueueSecretTapAdapter.Factory factory, SelectQueueCardAdapter.Factory factory2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(fragment, (i & 2) != 0 ? null : selectQueueActions, (i & 4) != 0 ? null : selectHubActions, virtualQueueThemer, picassoUtils, facilityUtils, virtualQueueAnalytics, virtualQueueRegions, factory, factory2);
    }
}
